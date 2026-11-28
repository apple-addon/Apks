package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import ie.C19143A;
import ie.C19146a;
import ie.C19148c;
import ie.C19150e;
import ie.C19151f;
import ie.C19167v;
import ie.C19170y;
import ie.C19171z;
import ie.ExecutorC19145C;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import kg.C19945f;
import p001A0.C0012g;
import p118F9.C1361g;
import p289Ng.InterfaceC3998h;
import p331Pg.InterfaceC4662b;
import p352Qg.AbstractC4800k;
import p352Qg.InterfaceC4796g;
import p452Ve.AbstractC7201k;
import p452Ve.C7204n;
import p452Ve.InterfaceC7192b;
import p493Xg.InterfaceC7844g;
import p544a5.ExecutorC8417i;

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
    private final C19945f app;
    private final InterfaceC4796g firebaseInstallations;
    private final InterfaceC4662b<InterfaceC3998h> heartbeatInfo;
    private final Metadata metadata;
    private final C19148c rpc;
    private final InterfaceC4662b<InterfaceC7844g> userAgentPublisher;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GmsRpc(C19945f c19945f, Metadata metadata, InterfaceC4662b<InterfaceC7844g> interfaceC4662b, InterfaceC4662b<InterfaceC3998h> interfaceC4662b2, InterfaceC4796g interfaceC4796g) {
        this(c19945f, metadata, new C19148c(c19945f.f64510a), interfaceC4662b, interfaceC4662b2, interfaceC4796g);
        c19945f.m26416a();
    }

    private static String base64UrlSafe(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private AbstractC7201k<String> extractResponseWhenComplete(AbstractC7201k<Bundle> abstractC7201k) {
        return abstractC7201k.mo9668h(new ExecutorC8417i(), new InterfaceC7192b() { // from class: com.google.firebase.messaging.l
            @Override // p452Ve.InterfaceC7192b
            /* JADX INFO: renamed from: c */
            public final Object mo45c(AbstractC7201k abstractC7201k2) {
                return this.f57061a.lambda$extractResponseWhenComplete$0(abstractC7201k2);
            }
        });
    }

    private String getHashedFirebaseAppName() {
        C19945f c19945f = this.app;
        c19945f.m26416a();
        try {
            return base64UrlSafe(MessageDigest.getInstance("SHA-1").digest(c19945f.f64511b.getBytes()));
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
    public /* synthetic */ String lambda$extractResponseWhenComplete$0(AbstractC7201k abstractC7201k) throws Exception {
        return handleResponse((Bundle) abstractC7201k.mo9672l());
    }

    private void setDefaultAttributesToBundle(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        InterfaceC3998h.a aVarMo6072b;
        bundle.putString(EXTRA_SCOPE, str2);
        bundle.putString(EXTRA_SENDER, str);
        bundle.putString(EXTRA_SUBTYPE, str);
        C19945f c19945f = this.app;
        c19945f.m26416a();
        bundle.putString(PARAM_GMP_APP_ID, c19945f.f64512c.f64524b);
        bundle.putString(PARAM_GMS_VER, Integer.toString(this.metadata.getGmsVersionCode()));
        bundle.putString(PARAM_OS_VER, Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString(PARAM_APP_VER_CODE, this.metadata.getAppVersionCode());
        bundle.putString(PARAM_APP_VER_NAME, this.metadata.getAppVersionName());
        bundle.putString(PARAM_FIREBASE_APP_NAME_HASH, getHashedFirebaseAppName());
        try {
            String strMo7066a = ((AbstractC4800k) C7204n.m9689a(this.firebaseInstallations.getToken())).mo7066a();
            if (!TextUtils.isEmpty(strMo7066a)) {
                bundle.putString(PARAM_FIS_AUTH_TOKEN, strMo7066a);
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        bundle.putString(PARAM_INSTANCE_ID, (String) C7204n.m9689a(this.firebaseInstallations.getId()));
        bundle.putString(PARAM_CLIENT_VER, "fcm-24.1.0");
        InterfaceC3998h interfaceC3998h = this.heartbeatInfo.get();
        InterfaceC7844g interfaceC7844g = this.userAgentPublisher.get();
        if (interfaceC3998h == null || interfaceC7844g == null || (aVarMo6072b = interfaceC3998h.mo6072b()) == InterfaceC3998h.a.NONE) {
            return;
        }
        bundle.putString(PARAM_HEARTBEAT_CODE, Integer.toString(aVarMo6072b.m6074a()));
        bundle.putString(PARAM_USER_AGENT, interfaceC7844g.getUserAgent());
    }

    private AbstractC7201k<Bundle> startRpc(String str, String str2, Bundle bundle) {
        int i10;
        try {
            setDefaultAttributesToBundle(str, str2, bundle);
            C19148c c19148c = this.rpc;
            C19143A c19143a = c19148c.f61363c;
            int iM25381a = c19143a.m25381a();
            ExecutorC19145C executorC19145C = ExecutorC19145C.f61354a;
            if (iM25381a < 12000000) {
                return c19143a.m25382b() != 0 ? c19148c.m25383a(bundle).mo9669i(executorC19145C, new C0012g(c19148c, bundle)) : C7204n.m9692d(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            C19171z c19171zM25392a = C19171z.m25392a(c19148c.f61362b);
            synchronized (c19171zM25392a) {
                i10 = c19171zM25392a.f61407d;
                c19171zM25392a.f61407d = i10 + 1;
            }
            return c19171zM25392a.m25393b(new C19170y(i10, 1, bundle)).mo9668h(executorC19145C, C19150e.f61368a);
        } catch (InterruptedException | ExecutionException e10) {
            return C7204n.m9692d(e10);
        }
    }

    public AbstractC7201k<?> deleteToken() {
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.app), SCOPE_ALL, C1361g.m2291d(EXTRA_DELETE, "1")));
    }

    public AbstractC7201k<C19146a> getProxyNotificationData() {
        int i10;
        C19148c c19148c = this.rpc;
        if (c19148c.f61363c.m25381a() < 241100000) {
            return C7204n.m9692d(new IOException(ERROR_SERVICE_NOT_AVAILABLE));
        }
        C19171z c19171zM25392a = C19171z.m25392a(c19148c.f61362b);
        Bundle bundle = Bundle.EMPTY;
        synchronized (c19171zM25392a) {
            i10 = c19171zM25392a.f61407d;
            c19171zM25392a.f61407d = i10 + 1;
        }
        return c19171zM25392a.m25393b(new C19170y(i10, 5, bundle)).mo9668h(ExecutorC19145C.f61354a, C19151f.f61369a);
    }

    public AbstractC7201k<String> getToken() {
        return extractResponseWhenComplete(startRpc(Metadata.getDefaultSenderId(this.app), SCOPE_ALL, new Bundle()));
    }

    public AbstractC7201k<Void> setRetainProxiedNotifications(boolean z10) {
        int i10;
        C19148c c19148c = this.rpc;
        if (c19148c.f61363c.m25381a() < 241100000) {
            return C7204n.m9692d(new IOException(ERROR_SERVICE_NOT_AVAILABLE));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z10);
        C19171z c19171zM25392a = C19171z.m25392a(c19148c.f61362b);
        synchronized (c19171zM25392a) {
            i10 = c19171zM25392a.f61407d;
            c19171zM25392a.f61407d = i10 + 1;
        }
        return c19171zM25392a.m25393b(new C19167v(i10, 4, bundle));
    }

    public AbstractC7201k<?> subscribeToTopic(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_TOPIC, TOPIC_PREFIX + str2);
        return extractResponseWhenComplete(startRpc(str, TOPIC_PREFIX + str2, bundle));
    }

    public AbstractC7201k<?> unsubscribeFromTopic(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_TOPIC, TOPIC_PREFIX + str2);
        bundle.putString(EXTRA_DELETE, "1");
        return extractResponseWhenComplete(startRpc(str, TOPIC_PREFIX + str2, bundle));
    }

    public GmsRpc(C19945f c19945f, Metadata metadata, C19148c c19148c, InterfaceC4662b<InterfaceC7844g> interfaceC4662b, InterfaceC4662b<InterfaceC3998h> interfaceC4662b2, InterfaceC4796g interfaceC4796g) {
        this.app = c19945f;
        this.metadata = metadata;
        this.rpc = c19148c;
        this.userAgentPublisher = interfaceC4662b;
        this.heartbeatInfo = interfaceC4662b2;
        this.firebaseInstallations = interfaceC4796g;
    }
}
