package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class Metadata {
    private static final java.lang.String ACTION_C2DM_REGISTER = "com.google.android.c2dm.intent.REGISTER";
    private static final java.lang.String ACTION_IID_TOKEN_REQUEST = "com.google.iid.TOKEN_REQUEST";
    static final int GMSCORE_NOT_FOUND = 0;
    private static final java.lang.String GMSCORE_SEND_PERMISSION = "com.google.android.c2dm.permission.SEND";
    static final java.lang.String GMS_PACKAGE = "com.google.android.gms";
    static final int IID_VIA_RECEIVER = 2;
    static final int IID_VIA_SERVICE = 1;
    private java.lang.String appVersionCode;
    private java.lang.String appVersionName;
    private final android.content.Context context;
    private int gmsVersionCode;
    private int iidImplementation;

    public Metadata(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.iidImplementation = r0
            r1.context = r2
            return
    }

    public static java.lang.String getDefaultSenderId(p229kg.f r3) {
            r3.a()
            kg.g r0 = r3.f62895c
            java.lang.String r1 = r0.f62910e
            if (r1 == 0) goto La
            return r1
        La:
            r3.a()
            java.lang.String r3 = r0.f62907b
            java.lang.String r0 = "1:"
            boolean r0 = r3.startsWith(r0)
            if (r0 != 0) goto L18
            return r3
        L18:
            java.lang.String r0 = ":"
            java.lang.String[] r3 = r3.split(r0)
            int r0 = r3.length
            r1 = 2
            r2 = 0
            if (r0 >= r1) goto L24
            return r2
        L24:
            r0 = 1
            r3 = r3[r0]
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L2e
            return r2
        L2e:
            return r3
    }

    private android.content.pm.PackageInfo getPackageInfo(java.lang.String r2) {
            r1 = this;
            android.content.Context r1 = r1.context     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc
            r0 = 0
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc
            return r1
        Lc:
            r1 = move-exception
            r1.toString()
            r1 = 0
            return r1
    }

    private synchronized void populateAppVersionInfo() {
            r2 = this;
            monitor-enter(r2)
            android.content.Context r0 = r2.context     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = r0.getPackageName()     // Catch: java.lang.Throwable -> L1a
            android.content.pm.PackageInfo r0 = r2.getPackageInfo(r0)     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L1c
            int r1 = r0.versionCode     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = java.lang.Integer.toString(r1)     // Catch: java.lang.Throwable -> L1a
            r2.appVersionCode = r1     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = r0.versionName     // Catch: java.lang.Throwable -> L1a
            r2.appVersionName = r0     // Catch: java.lang.Throwable -> L1a
            goto L1c
        L1a:
            r0 = move-exception
            goto L1e
        L1c:
            monitor-exit(r2)
            return
        L1e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r0
    }

    public synchronized java.lang.String getAppVersionCode() {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = r1.appVersionCode     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto Lb
            r1.populateAppVersionInfo()     // Catch: java.lang.Throwable -> L9
            goto Lb
        L9:
            r0 = move-exception
            goto Lf
        Lb:
            java.lang.String r0 = r1.appVersionCode     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return r0
        Lf:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    public synchronized java.lang.String getAppVersionName() {
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = r1.appVersionName     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto Lb
            r1.populateAppVersionInfo()     // Catch: java.lang.Throwable -> L9
            goto Lb
        L9:
            r0 = move-exception
            goto Lf
        Lb:
            java.lang.String r0 = r1.appVersionName     // Catch: java.lang.Throwable -> L9
            monitor-exit(r1)
            return r0
        Lf:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L9
            throw r0
    }

    public synchronized int getGmsVersionCode() {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.gmsVersionCode     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L14
            java.lang.String r0 = "com.google.android.gms"
            android.content.pm.PackageInfo r0 = r1.getPackageInfo(r0)     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            int r0 = r0.versionCode     // Catch: java.lang.Throwable -> L12
            r1.gmsVersionCode = r0     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r0 = move-exception
            goto L18
        L14:
            int r0 = r1.gmsVersionCode     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            return r0
        L18:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r0
    }

    public synchronized int getIidImplementation() {
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.iidImplementation     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L7
            monitor-exit(r4)
            return r0
        L7:
            android.content.Context r0 = r4.context     // Catch: java.lang.Throwable -> L38
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = "com.google.android.c2dm.permission.SEND"
            java.lang.String r2 = "com.google.android.gms"
            int r1 = r0.checkPermission(r1, r2)     // Catch: java.lang.Throwable -> L38
            r2 = -1
            r3 = 0
            if (r1 != r2) goto L1b
            monitor-exit(r4)
            return r3
        L1b:
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "com.google.iid.TOKEN_REQUEST"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "com.google.android.gms"
            r1.setPackage(r2)     // Catch: java.lang.Throwable -> L38
            java.util.List r0 = r0.queryBroadcastReceivers(r1, r3)     // Catch: java.lang.Throwable -> L38
            r1 = 2
            if (r0 == 0) goto L3a
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L38
            if (r0 <= 0) goto L3a
            r4.iidImplementation = r1     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)
            return r1
        L38:
            r0 = move-exception
            goto L3e
        L3a:
            r4.iidImplementation = r1     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)
            return r1
        L3e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r0
    }

    public boolean isGmscorePresent() {
            r0 = this;
            int r0 = r0.getIidImplementation()
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }
}
