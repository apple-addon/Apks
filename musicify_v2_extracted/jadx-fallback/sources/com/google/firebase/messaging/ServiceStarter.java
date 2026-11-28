package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ServiceStarter {
    static final java.lang.String ACTION_MESSAGING_EVENT = "com.google.firebase.MESSAGING_EVENT";
    static final int ERROR_ILLEGAL_STATE_EXCEPTION = 402;
    static final int ERROR_ILLEGAL_STATE_EXCEPTION_FALLBACK_TO_BIND = 403;
    static final int ERROR_NOT_FOUND = 404;
    static final int ERROR_SECURITY_EXCEPTION = 401;
    public static final int ERROR_UNKNOWN = 500;
    private static final java.lang.String EXTRA_WRAPPED_INTENT = "wrapped_intent";
    private static final java.lang.String PERMISSIONS_MISSING_HINT = "this should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    public static final int SUCCESS = -1;
    private static com.google.firebase.messaging.ServiceStarter instance;
    private java.lang.String firebaseMessagingServiceClassName;
    private java.lang.Boolean hasAccessNetworkStatePermission;
    private java.lang.Boolean hasWakeLockPermission;
    private final java.util.Queue<android.content.Intent> messagingEvents;

    private ServiceStarter() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.firebaseMessagingServiceClassName = r0
            r1.hasWakeLockPermission = r0
            r1.hasAccessNetworkStatePermission = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r1.messagingEvents = r0
            return
    }

    private int doStartService(android.content.Context r4, android.content.Intent r5) {
            r3 = this;
            java.lang.String r0 = r3.resolveServiceClassName(r4, r5)
            if (r0 == 0) goto L13
            java.lang.String r1 = "FirebaseMessaging"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)
            java.lang.String r1 = r4.getPackageName()
            r5.setClassName(r1, r0)
        L13:
            boolean r3 = r3.hasWakeLockPermission(r4)     // Catch: java.lang.IllegalStateException -> L29 java.lang.SecurityException -> L30
            if (r3 == 0) goto L1e
            android.content.ComponentName r3 = com.google.firebase.messaging.WakeLockHolder.startWakefulService(r4, r5)     // Catch: java.lang.IllegalStateException -> L29 java.lang.SecurityException -> L30
            goto L22
        L1e:
            android.content.ComponentName r3 = r4.startService(r5)     // Catch: java.lang.IllegalStateException -> L29 java.lang.SecurityException -> L30
        L22:
            if (r3 != 0) goto L27
            r3 = 404(0x194, float:5.66E-43)
            return r3
        L27:
            r3 = -1
            return r3
        L29:
            r3 = move-exception
            r3.toString()
            r3 = 402(0x192, float:5.63E-43)
            return r3
        L30:
            r3 = 401(0x191, float:5.62E-43)
            return r3
    }

    public static synchronized com.google.firebase.messaging.ServiceStarter getInstance() {
            java.lang.Class<com.google.firebase.messaging.ServiceStarter> r0 = com.google.firebase.messaging.ServiceStarter.class
            monitor-enter(r0)
            com.google.firebase.messaging.ServiceStarter r1 = com.google.firebase.messaging.ServiceStarter.instance     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            com.google.firebase.messaging.ServiceStarter r1 = new com.google.firebase.messaging.ServiceStarter     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            com.google.firebase.messaging.ServiceStarter.instance = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            com.google.firebase.messaging.ServiceStarter r1 = com.google.firebase.messaging.ServiceStarter.instance     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }

    private synchronized java.lang.String resolveServiceClassName(android.content.Context r4, android.content.Intent r5) {
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = r3.firebaseMessagingServiceClassName     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L7
            monitor-exit(r3)
            return r0
        L7:
            android.content.pm.PackageManager r0 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L49
            r1 = 0
            android.content.pm.ResolveInfo r5 = r0.resolveService(r5, r1)     // Catch: java.lang.Throwable -> L49
            r0 = 0
            if (r5 == 0) goto L55
            android.content.pm.ServiceInfo r5 = r5.serviceInfo     // Catch: java.lang.Throwable -> L49
            if (r5 != 0) goto L18
            goto L55
        L18:
            java.lang.String r1 = r4.getPackageName()     // Catch: java.lang.Throwable -> L49
            java.lang.String r2 = r5.packageName     // Catch: java.lang.Throwable -> L49
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L49
            if (r1 == 0) goto L53
            java.lang.String r1 = r5.name     // Catch: java.lang.Throwable -> L49
            if (r1 != 0) goto L29
            goto L53
        L29:
            java.lang.String r0 = "."
            boolean r0 = r1.startsWith(r0)     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L4b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r0.<init>()     // Catch: java.lang.Throwable -> L49
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> L49
            r0.append(r4)     // Catch: java.lang.Throwable -> L49
            java.lang.String r4 = r5.name     // Catch: java.lang.Throwable -> L49
            r0.append(r4)     // Catch: java.lang.Throwable -> L49
            java.lang.String r4 = r0.toString()     // Catch: java.lang.Throwable -> L49
            r3.firebaseMessagingServiceClassName = r4     // Catch: java.lang.Throwable -> L49
            goto L4f
        L49:
            r4 = move-exception
            goto L57
        L4b:
            java.lang.String r4 = r5.name     // Catch: java.lang.Throwable -> L49
            r3.firebaseMessagingServiceClassName = r4     // Catch: java.lang.Throwable -> L49
        L4f:
            java.lang.String r4 = r3.firebaseMessagingServiceClassName     // Catch: java.lang.Throwable -> L49
            monitor-exit(r3)
            return r4
        L53:
            monitor-exit(r3)
            return r0
        L55:
            monitor-exit(r3)
            return r0
        L57:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L49
            throw r4
    }

    public static void setForTesting(com.google.firebase.messaging.ServiceStarter r0) {
            com.google.firebase.messaging.ServiceStarter.instance = r0
            return
    }

    public android.content.Intent getMessagingEvent() {
            r0 = this;
            java.util.Queue<android.content.Intent> r0 = r0.messagingEvents
            java.lang.Object r0 = r0.poll()
            android.content.Intent r0 = (android.content.Intent) r0
            return r0
    }

    public boolean hasAccessNetworkStatePermission(android.content.Context r2) {
            r1 = this;
            java.lang.Boolean r0 = r1.hasAccessNetworkStatePermission
            if (r0 != 0) goto L15
            java.lang.String r0 = "android.permission.ACCESS_NETWORK_STATE"
            int r2 = r2.checkCallingOrSelfPermission(r0)
            if (r2 != 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.hasAccessNetworkStatePermission = r2
        L15:
            java.lang.Boolean r2 = r1.hasWakeLockPermission
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L23
            java.lang.String r2 = "FirebaseMessaging"
            r0 = 3
            android.util.Log.isLoggable(r2, r0)
        L23:
            java.lang.Boolean r1 = r1.hasAccessNetworkStatePermission
            boolean r1 = r1.booleanValue()
            return r1
    }

    public boolean hasWakeLockPermission(android.content.Context r2) {
            r1 = this;
            java.lang.Boolean r0 = r1.hasWakeLockPermission
            if (r0 != 0) goto L15
            java.lang.String r0 = "android.permission.WAKE_LOCK"
            int r2 = r2.checkCallingOrSelfPermission(r0)
            if (r2 != 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.hasWakeLockPermission = r2
        L15:
            java.lang.Boolean r2 = r1.hasWakeLockPermission
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L23
            java.lang.String r2 = "FirebaseMessaging"
            r0 = 3
            android.util.Log.isLoggable(r2, r0)
        L23:
            java.lang.Boolean r1 = r1.hasWakeLockPermission
            boolean r1 = r1.booleanValue()
            return r1
    }

    public int startMessagingService(android.content.Context r3, android.content.Intent r4) {
            r2 = this;
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            java.util.Queue<android.content.Intent> r0 = r2.messagingEvents
            r0.offer(r4)
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r0 = "com.google.firebase.MESSAGING_EVENT"
            r4.<init>(r0)
            java.lang.String r0 = r3.getPackageName()
            r4.setPackage(r0)
            int r2 = r2.doStartService(r3, r4)
            return r2
    }
}
