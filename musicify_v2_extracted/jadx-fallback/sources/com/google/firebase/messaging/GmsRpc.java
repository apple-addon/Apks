package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class GmsRpc {
    static final java.lang.String CMD_RST = "RST";
    static final java.lang.String CMD_RST_FULL = "RST_FULL";
    static final java.lang.String CMD_SYNC = "SYNC";
    static final java.lang.String ERROR_INSTANCE_ID_RESET = "INSTANCE_ID_RESET";
    static final java.lang.String ERROR_INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
    static final java.lang.String ERROR_INTERNAL_SERVER_ERROR_ALT = "InternalServerError";
    static final java.lang.String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    private static final java.lang.String EXTRA_DELETE = "delete";
    private static final java.lang.String EXTRA_ERROR = "error";
    private static final java.lang.String EXTRA_IID_OPERATION = "iid-operation";
    private static final java.lang.String EXTRA_REGISTRATION_ID = "registration_id";
    private static final java.lang.String EXTRA_SCOPE = "scope";
    private static final java.lang.String EXTRA_SENDER = "sender";
    private static final java.lang.String EXTRA_SUBTYPE = "subtype";
    private static final java.lang.String EXTRA_TOPIC = "gcm.topic";
    private static final java.lang.String EXTRA_UNREGISTERED = "unregistered";
    static final java.lang.String FIREBASE_IID_HEARTBEAT_TAG = "fire-iid";
    private static final java.lang.String PARAM_APP_VER_CODE = "app_ver";
    private static final java.lang.String PARAM_APP_VER_NAME = "app_ver_name";
    private static final java.lang.String PARAM_CLIENT_VER = "cliv";
    private static final java.lang.String PARAM_FIREBASE_APP_NAME_HASH = "firebase-app-name-hash";
    private static final java.lang.String PARAM_FIS_AUTH_TOKEN = "Goog-Firebase-Installations-Auth";
    private static final java.lang.String PARAM_GMP_APP_ID = "gmp_app_id";
    private static final java.lang.String PARAM_GMS_VER = "gmsv";
    private static final java.lang.String PARAM_HEARTBEAT_CODE = "Firebase-Client-Log-Type";
    private static final java.lang.String PARAM_INSTANCE_ID = "appid";
    private static final java.lang.String PARAM_OS_VER = "osv";
    private static final java.lang.String PARAM_USER_AGENT = "Firebase-Client";
    private static final java.lang.String SCOPE_ALL = "*";
    static final java.lang.String TAG = "FirebaseMessaging";
    static final java.lang.String TOO_MANY_SUBSCRIBERS = "TOO_MANY_SUBSCRIBERS";
    private static final java.lang.String TOPIC_PREFIX = "/topics/";
    private final p229kg.f app;
    private final Qg.g firebaseInstallations;
    private final Pg.b<Ng.h> heartbeatInfo;
    private final com.google.firebase.messaging.Metadata metadata;
    private final p186ie.C5065c rpc;
    private final Pg.b<Xg.g> userAgentPublisher;

    public GmsRpc(p229kg.f r8, com.google.firebase.messaging.Metadata r9, Pg.b<Xg.g> r10, Pg.b<Ng.h> r11, Qg.g r12) {
            r7 = this;
            ie.c r3 = new ie.c
            r8.a()
            android.content.Context r0 = r8.f62893a
            r3.<init>(r0)
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public GmsRpc(p229kg.f r1, com.google.firebase.messaging.Metadata r2, p186ie.C5065c r3, Pg.b<Xg.g> r4, Pg.b<Ng.h> r5, Qg.g r6) {
            r0 = this;
            r0.<init>()
            r0.app = r1
            r0.metadata = r2
            r0.rpc = r3
            r0.userAgentPublisher = r4
            r0.heartbeatInfo = r5
            r0.firebaseInstallations = r6
            return
    }

    public static /* synthetic */ java.lang.String a(com.google.firebase.messaging.GmsRpc r0, Ve.k r1) {
            java.lang.String r0 = r0.lambda$extractResponseWhenComplete$0(r1)
            return r0
    }

    private static java.lang.String base64UrlSafe(byte[] r1) {
            r0 = 11
            java.lang.String r1 = android.util.Base64.encodeToString(r1, r0)
            return r1
    }

    private Ve.k<java.lang.String> extractResponseWhenComplete(Ve.k<android.os.Bundle> r3) {
            r2 = this;
            a5.i r0 = new a5.i
            r0.<init>()
            com.google.firebase.messaging.l r1 = new com.google.firebase.messaging.l
            r1.<init>(r2)
            Ve.k r2 = r3.h(r0, r1)
            return r2
    }

    private java.lang.String getHashedFirebaseAppName() {
            r1 = this;
            kg.f r1 = r1.app
            r1.a()
            java.lang.String r1 = r1.f62894b
            java.lang.String r0 = "SHA-1"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L1a
            byte[] r1 = r1.getBytes()     // Catch: java.security.NoSuchAlgorithmException -> L1a
            byte[] r1 = r0.digest(r1)     // Catch: java.security.NoSuchAlgorithmException -> L1a
            java.lang.String r1 = base64UrlSafe(r1)     // Catch: java.security.NoSuchAlgorithmException -> L1a
            return r1
        L1a:
            java.lang.String r1 = "[HASH-ERROR]"
            return r1
    }

    private java.lang.String handleResponse(android.os.Bundle r3) throws java.io.IOException {
            r2 = this;
            java.lang.String r2 = "SERVICE_NOT_AVAILABLE"
            if (r3 == 0) goto L42
            java.lang.String r0 = "registration_id"
            java.lang.String r0 = r3.getString(r0)
            if (r0 == 0) goto Ld
            return r0
        Ld:
            java.lang.String r0 = "unregistered"
            java.lang.String r0 = r3.getString(r0)
            if (r0 == 0) goto L16
            return r0
        L16:
            java.lang.String r0 = "error"
            java.lang.String r0 = r3.getString(r0)
            java.lang.String r1 = "RST"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L3a
            if (r0 == 0) goto L2c
            java.io.IOException r2 = new java.io.IOException
            r2.<init>(r0)
            throw r2
        L2c:
            r3.toString()
            java.lang.Throwable r3 = new java.lang.Throwable
            r3.<init>()
            java.io.IOException r3 = new java.io.IOException
            r3.<init>(r2)
            throw r3
        L3a:
            java.io.IOException r2 = new java.io.IOException
            java.lang.String r3 = "INSTANCE_ID_RESET"
            r2.<init>(r3)
            throw r2
        L42:
            java.io.IOException r3 = new java.io.IOException
            r3.<init>(r2)
            throw r3
    }

    public static boolean isErrorMessageForRetryableError(java.lang.String r1) {
            java.lang.String r0 = "SERVICE_NOT_AVAILABLE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "INTERNAL_SERVER_ERROR"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "InternalServerError"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L19
            goto L1b
        L19:
            r1 = 0
            return r1
        L1b:
            r1 = 1
            return r1
    }

    private /* synthetic */ java.lang.String lambda$extractResponseWhenComplete$0(Ve.k r1) throws java.lang.Exception {
            r0 = this;
            java.lang.Object r1 = r1.l()
            android.os.Bundle r1 = (android.os.Bundle) r1
            java.lang.String r0 = r0.handleResponse(r1)
            return r0
    }

    private void setDefaultAttributesToBundle(java.lang.String r2, java.lang.String r3, android.os.Bundle r4) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
            r1 = this;
            java.lang.String r0 = "scope"
            r4.putString(r0, r3)
            java.lang.String r3 = "sender"
            r4.putString(r3, r2)
            java.lang.String r3 = "subtype"
            r4.putString(r3, r2)
            kg.f r2 = r1.app
            r2.a()
            kg.g r2 = r2.f62895c
            java.lang.String r2 = r2.f62907b
            java.lang.String r3 = "gmp_app_id"
            r4.putString(r3, r2)
            com.google.firebase.messaging.Metadata r2 = r1.metadata
            int r2 = r2.getGmsVersionCode()
            java.lang.String r2 = java.lang.Integer.toString(r2)
            java.lang.String r3 = "gmsv"
            r4.putString(r3, r2)
            int r2 = android.os.Build.VERSION.SDK_INT
            java.lang.String r2 = java.lang.Integer.toString(r2)
            java.lang.String r3 = "osv"
            r4.putString(r3, r2)
            com.google.firebase.messaging.Metadata r2 = r1.metadata
            java.lang.String r2 = r2.getAppVersionCode()
            java.lang.String r3 = "app_ver"
            r4.putString(r3, r2)
            com.google.firebase.messaging.Metadata r2 = r1.metadata
            java.lang.String r2 = r2.getAppVersionName()
            java.lang.String r3 = "app_ver_name"
            r4.putString(r3, r2)
            java.lang.String r2 = "firebase-app-name-hash"
            java.lang.String r3 = r1.getHashedFirebaseAppName()
            r4.putString(r2, r3)
            Qg.g r2 = r1.firebaseInstallations     // Catch: java.lang.Throwable -> L71
            Ve.F r2 = r2.getToken()     // Catch: java.lang.Throwable -> L71
            java.lang.Object r2 = Ve.n.a(r2)     // Catch: java.lang.Throwable -> L71
            Qg.k r2 = (Qg.k) r2     // Catch: java.lang.Throwable -> L71
            java.lang.String r2 = r2.a()     // Catch: java.lang.Throwable -> L71
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L71
            if (r3 != 0) goto L71
            java.lang.String r3 = "Goog-Firebase-Installations-Auth"
            r4.putString(r3, r2)     // Catch: java.lang.Throwable -> L71
        L71:
            Qg.g r2 = r1.firebaseInstallations
            Ve.F r2 = r2.getId()
            java.lang.Object r2 = Ve.n.a(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "appid"
            r4.putString(r3, r2)
            java.lang.String r2 = "cliv"
            java.lang.String r3 = "fcm-24.1.0"
            r4.putString(r2, r3)
            Pg.b<Ng.h> r2 = r1.heartbeatInfo
            java.lang.Object r2 = r2.get()
            Ng.h r2 = (Ng.h) r2
            Pg.b<Xg.g> r1 = r1.userAgentPublisher
            java.lang.Object r1 = r1.get()
            Xg.g r1 = (Xg.g) r1
            if (r2 == 0) goto Lbb
            if (r1 == 0) goto Lbb
            Ng.h$a r2 = r2.b()
            Ng.h$a r3 = Ng.h.a.NONE
            if (r2 == r3) goto Lbb
            int r2 = r2.a()
            java.lang.String r2 = java.lang.Integer.toString(r2)
            java.lang.String r3 = "Firebase-Client-Log-Type"
            r4.putString(r3, r2)
            java.lang.String r2 = "Firebase-Client"
            java.lang.String r1 = r1.getUserAgent()
            r4.putString(r2, r1)
        Lbb:
            return
    }

    private Ve.k<android.os.Bundle> startRpc(java.lang.String r3, java.lang.String r4, android.os.Bundle r5) {
            r2 = this;
            r2.setDefaultAttributesToBundle(r3, r4, r5)     // Catch: java.lang.Throwable -> L54
            ie.c r2 = r2.rpc
            ie.A r3 = r2.f59795c
            int r4 = r3.a()
            ie.C r0 = p186ie.C.f59786a
            r1 = 12000000(0xb71b00, float:1.6815582E-38)
            if (r4 >= r1) goto L32
            int r3 = r3.b()
            if (r3 == 0) goto L26
            Ve.F r3 = r2.a(r5)
            A0.g r4 = new A0.g
            r4.<init>(r2, r5)
            Ve.k r2 = r3.i(r0, r4)
            return r2
        L26:
            java.io.IOException r2 = new java.io.IOException
            java.lang.String r3 = "MISSING_INSTANCEID_SERVICE"
            r2.<init>(r3)
            Ve.F r2 = Ve.n.d(r2)
            return r2
        L32:
            android.content.Context r2 = r2.f59794b
            ie.z r2 = p186ie.z.a(r2)
            ie.y r3 = new ie.y
            monitor-enter(r2)
            int r4 = r2.f59839d     // Catch: java.lang.Throwable -> L51
            int r1 = r4 + 1
            r2.f59839d = r1     // Catch: java.lang.Throwable -> L51
            monitor-exit(r2)
            r1 = 1
            r3.<init>(r4, r1, r5)
            Ve.F r2 = r2.b(r3)
            ie.e r3 = p186ie.e.f59800a
            Ve.k r2 = r2.h(r0, r3)
            return r2
        L51:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L51
            throw r3
        L54:
            r2 = move-exception
            Ve.F r2 = Ve.n.d(r2)
            return r2
    }

    public Ve.k<?> deleteToken() {
            r3 = this;
            java.lang.String r0 = "delete"
            java.lang.String r1 = "1"
            android.os.Bundle r0 = F9.g.d(r0, r1)
            kg.f r1 = r3.app
            java.lang.String r1 = com.google.firebase.messaging.Metadata.getDefaultSenderId(r1)
            java.lang.String r2 = "*"
            Ve.k r0 = r3.startRpc(r1, r2, r0)
            Ve.k r3 = r3.extractResponseWhenComplete(r0)
            return r3
    }

    public Ve.k<p186ie.C5063a> getProxyNotificationData() {
            r4 = this;
            ie.c r4 = r4.rpc
            ie.A r0 = r4.f59795c
            int r0 = r0.a()
            r1 = 241100000(0xe5ee4e0, float:2.7473812E-30)
            if (r0 < r1) goto L33
            android.content.Context r4 = r4.f59794b
            ie.z r4 = p186ie.z.a(r4)
            android.os.Bundle r0 = android.os.Bundle.EMPTY
            ie.y r1 = new ie.y
            monitor-enter(r4)
            int r2 = r4.f59839d     // Catch: java.lang.Throwable -> L30
            int r3 = r2 + 1
            r4.f59839d = r3     // Catch: java.lang.Throwable -> L30
            monitor-exit(r4)
            r3 = 5
            r1.<init>(r2, r3, r0)
            Ve.F r4 = r4.b(r1)
            ie.C r0 = p186ie.C.f59786a
            ie.f r1 = p186ie.f.f59801a
            Ve.k r4 = r4.h(r0, r1)
            return r4
        L30:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L30
            throw r0
        L33:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r0 = "SERVICE_NOT_AVAILABLE"
            r4.<init>(r0)
            Ve.F r4 = Ve.n.d(r4)
            return r4
    }

    public Ve.k<java.lang.String> getToken() {
            r3 = this;
            kg.f r0 = r3.app
            java.lang.String r0 = com.google.firebase.messaging.Metadata.getDefaultSenderId(r0)
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r2 = "*"
            Ve.k r0 = r3.startRpc(r0, r2, r1)
            Ve.k r3 = r3.extractResponseWhenComplete(r0)
            return r3
    }

    public Ve.k<java.lang.Void> setRetainProxiedNotifications(boolean r4) {
            r3 = this;
            ie.c r3 = r3.rpc
            ie.A r0 = r3.f59795c
            int r0 = r0.a()
            r1 = 241100000(0xe5ee4e0, float:2.7473812E-30)
            if (r0 < r1) goto L33
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "proxy_retention"
            r0.putBoolean(r1, r4)
            android.content.Context r3 = r3.f59794b
            ie.z r3 = p186ie.z.a(r3)
            ie.v r4 = new ie.v
            monitor-enter(r3)
            int r1 = r3.f59839d     // Catch: java.lang.Throwable -> L30
            int r2 = r1 + 1
            r3.f59839d = r2     // Catch: java.lang.Throwable -> L30
            monitor-exit(r3)
            r2 = 4
            r4.<init>(r1, r2, r0)
            Ve.F r3 = r3.b(r4)
            return r3
        L30:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L30
            throw r4
        L33:
            java.io.IOException r3 = new java.io.IOException
            java.lang.String r4 = "SERVICE_NOT_AVAILABLE"
            r3.<init>(r4)
            Ve.F r3 = Ve.n.d(r3)
            return r3
    }

    public Ve.k<?> subscribeToTopic(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "/topics/"
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "gcm.topic"
            r0.putString(r3, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            Ve.k r5 = r4.startRpc(r5, r6, r0)
            Ve.k r4 = r4.extractResponseWhenComplete(r5)
            return r4
    }

    public Ve.k<?> unsubscribeFromTopic(java.lang.String r5, java.lang.String r6) {
            r4 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "/topics/"
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "gcm.topic"
            r0.putString(r3, r1)
            java.lang.String r1 = "delete"
            java.lang.String r3 = "1"
            r0.putString(r1, r3)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            Ve.k r5 = r4.startRpc(r5, r6, r0)
            Ve.k r4 = r4.extractResponseWhenComplete(r5)
            return r4
    }
}
