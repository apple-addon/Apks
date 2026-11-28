package com.google.firebase.messaging;

import Ve.InterfaceC2599b;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import p186ie.A;
import p186ie.C;
import p186ie.C5063a;
import p186ie.C5065c;
import p186ie.v;
import p186ie.y;
import p186ie.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class GmsRpc {
    static final String CMD_RST = "RST";
    static final String CMD_RST_FULL = "RST_FULL";
    static final String CMD_SYNC = "SYNC";
    static final String ERROR_INSTANCE_ID_RESET = "INSTANCE_ID_RESET";
    static final String ERROR_INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
    static final String ERROR_INTERNAL_SERVER_ERROR_ALT = "InternalServerError";
    static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    private static final String EXTRA_DELETE = "delete";
    private static final String EXTRA_ERROR = "error";
    private static final String EXTRA_IID_OPERATION = "iid-operation";
    private static final String EXTRA_REGISTRATION_ID = "registration_id";
    private static final String EXTRA_SCOPE = "scope";
    private static final String EXTRA_SENDER = "sender";
    private static final String EXTRA_SUBTYPE = "subtype";
    private static final String EXTRA_TOPIC = "gcm.topic";
    private static final String EXTRA_UNREGISTERED = "unregistered";
    static final String FIREBASE_IID_HEARTBEAT_TAG = "fire-iid";
    private static final String PARAM_APP_VER_CODE = "app_ver";
    private static final String PARAM_APP_VER_NAME = "app_ver_name";
    private static final String PARAM_CLIENT_VER = "cliv";
    private static final String PARAM_FIREBASE_APP_NAME_HASH = "firebase-app-name-hash";
    private static final String PARAM_FIS_AUTH_TOKEN = "Goog-Firebase-Installations-Auth";
    private static final String PARAM_GMP_APP_ID = "gmp_app_id";
    private static final String PARAM_GMS_VER = "gmsv";
    private static final String PARAM_HEARTBEAT_CODE = "Firebase-Client-Log-Type";
    private static final String PARAM_INSTANCE_ID = "appid";
    private static final String PARAM_OS_VER = "osv";
    private static final String PARAM_USER_AGENT = "Firebase-Client";
    private static final String SCOPE_ALL = "*";
    static final String TAG = "FirebaseMessaging";
    static final String TOO_MANY_SUBSCRIBERS = "TOO_MANY_SUBSCRIBERS";
    private static final String TOPIC_PREFIX = "/topics/";
    private final p229kg.f app;
    private final Qg.g firebaseInstallations;
    private final Pg.b<Ng.h> heartbeatInfo;
    private final Metadata metadata;
    private final C5065c rpc;
    private final Pg.b<Xg.g> userAgentPublisher;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GmsRpc(p229kg.f fVar, Metadata metadata, Pg.b<Xg.g> bVar, Pg.b<Ng.h> bVar2, Qg.g gVar) {
        this(fVar, metadata, new C5065c(fVar.f62893a), bVar, bVar2, gVar);
        fVar.a();
    }

    private static String base64UrlSafe(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Ve.k<String> extractResponseWhenComplete(Ve.k<Bundle> kVar) {
        return kVar.h(new p007a5.i(), new InterfaceC2599b() { // from class: com.google.firebase.messaging.l
            @Override // Ve.InterfaceC2599b
            public final Object c(Ve.k kVar2) {
                return this.f55586a.lambda$extractResponseWhenComplete$0(kVar2);
            }
        });
    }

    private String getHashedFirebaseAppName() {
        p229kg.f fVar = this.app;
        fVar.a();
        try {
            return base64UrlSafe(MessageDigest.getInstance("SHA-1").digest(fVar.f62894b.getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String handleResponse(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException(ERROR_SERVICE_NOT_AVAILABLE);
        }
        String string = bundle.getString(EXTRA_REGISTRATION_ID);
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString(EXTRA_UNREGISTERED);
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if (CMD_RST.equals(string3)) {
            throw new IOException(ERROR_INSTANCE_ID_RESET);
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        bundle.toString();
        new Throwable();
        throw new IOException(ERROR_SERVICE_NOT_AVAILABLE);
    }

    public static boolean isErrorMessageForRetryableError(String str) {
        return ERROR_SERVICE_NOT_AVAILABLE.equals(str) || ERROR_INTERNAL_SERVER_ERROR.equals(str) || ERROR_INTERNAL_SERVER_ERROR_ALT.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$extractResponseWhenComplete$0(Ve.k kVar) throws Exception {
        return handleResponse((Bundle) kVar.l());
    }

    private void setDefaultAttributesToBundle(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        Ng.h.a aVarB;
        bundle.putString(EXTRA_SCOPE, str2);
        bundle.putString(EXTRA_SENDER, str);
        bundle.putString(EXTRA_SUBTYPE, str);
        p229kg.f fVar = this.app;
        fVar.a();
        bundle.putString(PARAM_GMP_APP_ID, fVar.f62895c.f62907b);
        bundle.putString(PARAM_GMS_VER, Integer.toString(this.metadata.getGmsVersionCode()));
        bundle.putString(PARAM_OS_VER, Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString(PARAM_APP_VER_CODE, this.metadata.getAppVersionCode());
        bundle.putString(PARAM_APP_VER_NAME, this.metadata.getAppVersionName());
        bundle.putString(PARAM_FIREBASE_APP_NAME_HASH, getHashedFirebaseAppName());
        try {
            String strA = ((Qg.k) Ve.n.a(this.firebaseInstallations.getToken())).a();
            if (!TextUtils.isEmpty(strA)) {
                bundle.putString(PARAM_FIS_AUTH_TOKEN, strA);
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        bundle.putString(PARAM_INSTANCE_ID, (String) Ve.n.a(this.firebaseInstallations.getId()));
        bundle.putString(PARAM_CLIENT_VER, "fcm-24.1.0");
        Ng.h hVar = this.heartbeatInfo.get();
        Xg.g gVar = this.userAgentPublisher.get();
        if (hVar == null || gVar == null || (aVarB = hVar.b()) == Ng.h.a.NONE) {
            return;
        }
        bundle.putString(PARAM_HEARTBEAT_CODE, Integer.toString(aVarB.a()));
        bundle.putString(PARAM_USER_AGENT, gVar.getUserAgent());
    }

    private Ve.k<Bundle> startRpc(String str, String str2, Bundle bundle) {
        int i10;
        try {
            setDefaultAttributesToBundle(str, str2, bundle);
            C5065c c5065c = this.rpc;
            A a10 = c5065c.f59795c;
            int iA = a10.a();
            C c10 = C.f59786a;
            if (iA < 12000000) {
                return a10.b() != 0 ? c5065c.a(bundle).i(c10, new A0.g(c5065c, bundle)) : Ve.n.d(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            z zVarA = z.a(c5065c.f59794b);
            synchronized (zVarA) {
                i10 = zVarA.f59839d;
                zVarA.f59839d = i10 + 1;
            }
            return zVarA.b(new y(i10, 1, bundle)).h(c10, p186ie.e.f59800a);
        } catch (InterruptedException | ExecutionException e10) {
            return Ve.n.d(e10);
        }
    }

    public Ve.k<?> deleteToken() {
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.app), SCOPE_ALL, F9.g.d(EXTRA_DELETE, "1")));
    }

    public Ve.k<C5063a> getProxyNotificationData() {
        int i10;
        C5065c c5065c = this.rpc;
        if (c5065c.f59795c.a() < 241100000) {
            return Ve.n.d(new IOException(ERROR_SERVICE_NOT_AVAILABLE));
        }
        z zVarA = z.a(c5065c.f59794b);
        Bundle bundle = Bundle.EMPTY;
        synchronized (zVarA) {
            i10 = zVarA.f59839d;
            zVarA.f59839d = i10 + 1;
        }
        return zVarA.b(new y(i10, 5, bundle)).h(C.f59786a, p186ie.f.f59801a);
    }

    public Ve.k<String> getToken() {
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.app), SCOPE_ALL, new Bundle()));
    }

    public Ve.k<Void> setRetainProxiedNotifications(boolean z10) {
        int i10;
        C5065c c5065c = this.rpc;
        if (c5065c.f59795c.a() < 241100000) {
            return Ve.n.d(new IOException(ERROR_SERVICE_NOT_AVAILABLE));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z10);
        z zVarA = z.a(c5065c.f59794b);
        synchronized (zVarA) {
            i10 = zVarA.f59839d;
            zVarA.f59839d = i10 + 1;
        }
        return zVarA.b(new v(i10, 4, bundle));
    }

    public Ve.k<?> subscribeToTopic(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_TOPIC, TOPIC_PREFIX + str2);
        return extractResponseWhenComplete(startRpc(str, TOPIC_PREFIX + str2, bundle));
    }

    public Ve.k<?> unsubscribeFromTopic(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_TOPIC, TOPIC_PREFIX + str2);
        bundle.putString(EXTRA_DELETE, "1");
        return extractResponseWhenComplete(startRpc(str, TOPIC_PREFIX + str2, bundle));
    }

    public GmsRpc(p229kg.f fVar, Metadata metadata, C5065c c5065c, Pg.b<Xg.g> bVar, Pg.b<Ng.h> bVar2, Qg.g gVar) {
        this.app = fVar;
        this.metadata = metadata;
        this.rpc = c5065c;
        this.userAgentPublisher = bVar;
        this.heartbeatInfo = bVar2;
        this.firebaseInstallations = gVar;
    }
}
