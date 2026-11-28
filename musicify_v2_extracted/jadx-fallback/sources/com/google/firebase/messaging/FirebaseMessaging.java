package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseMessaging {
    private static final java.lang.String EXTRA_DUMMY_P_INTENT = "app";
    static final java.lang.String GMS_PACKAGE = "com.google.android.gms";

    @java.lang.Deprecated
    public static final java.lang.String INSTANCE_ID_SCOPE = "FCM";
    private static final long MAX_DELAY_SEC = 0;
    private static final long MIN_DELAY_SEC = 30;
    private static final java.lang.String SEND_INTENT_ACTION = "com.google.android.gcm.intent.SEND";
    private static final java.lang.String SUBTYPE_DEFAULT = "";
    static final java.lang.String TAG = "FirebaseMessaging";
    private static com.google.firebase.messaging.Store store;
    static java.util.concurrent.ScheduledExecutorService syncExecutor;
    static Pg.b<Ed.i> transportFactory;
    private final com.google.firebase.messaging.FirebaseMessaging.AutoInit autoInit;
    private final android.content.Context context;
    private final java.util.concurrent.Executor fileExecutor;
    private final p229kg.f firebaseApp;
    private final com.google.firebase.messaging.GmsRpc gmsRpc;
    private final Og.a iid;
    private final java.util.concurrent.Executor initExecutor;
    private final android.app.Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private final com.google.firebase.messaging.Metadata metadata;
    private final com.google.firebase.messaging.RequestDeduplicator requestDeduplicator;
    private boolean syncScheduledOrRunning;
    private final Ve.k<com.google.firebase.messaging.TopicsSubscriber> topicsSubscriberTask;

    /* JADX INFO: compiled from: MusicApp */
    public class AutoInit {
        private static final java.lang.String AUTO_INIT_PREF = "auto_init";
        private static final java.lang.String FCM_PREFERENCES = "com.google.firebase.messaging";
        private static final java.lang.String MANIFEST_METADATA_AUTO_INIT_ENABLED = "firebase_messaging_auto_init_enabled";
        private java.lang.Boolean autoInitEnabled;
        private Mg.b<p229kg.b> dataCollectionDefaultChangeEventHandler;
        private boolean initialized;
        private final Mg.d subscriber;
        final /* synthetic */ com.google.firebase.messaging.FirebaseMessaging this$0;

        public AutoInit(com.google.firebase.messaging.FirebaseMessaging r1, Mg.d r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.subscriber = r2
                return
        }

        public static /* synthetic */ void a(com.google.firebase.messaging.FirebaseMessaging.AutoInit r0, Mg.a r1) {
                r0.lambda$initialize$0(r1)
                return
        }

        private /* synthetic */ void lambda$initialize$0(Mg.a r1) {
                r0 = this;
                boolean r1 = r0.isEnabled()
                if (r1 == 0) goto Lb
                com.google.firebase.messaging.FirebaseMessaging r0 = r0.this$0
                com.google.firebase.messaging.FirebaseMessaging.access$100(r0)
            Lb:
                return
        }

        private java.lang.Boolean readEnabled() {
                r5 = this;
                java.lang.String r0 = "firebase_messaging_auto_init_enabled"
                com.google.firebase.messaging.FirebaseMessaging r5 = r5.this$0
                kg.f r5 = com.google.firebase.messaging.FirebaseMessaging.access$000(r5)
                r5.a()
                java.lang.String r1 = "com.google.firebase.messaging"
                android.content.Context r5 = r5.f62893a
                r2 = 0
                android.content.SharedPreferences r1 = r5.getSharedPreferences(r1, r2)
                java.lang.String r3 = "auto_init"
                boolean r4 = r1.contains(r3)
                if (r4 == 0) goto L25
                boolean r5 = r1.getBoolean(r3, r2)
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                return r5
            L25:
                android.content.pm.PackageManager r1 = r5.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
                if (r1 == 0) goto L4c
                java.lang.String r5 = r5.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
                r2 = 128(0x80, float:1.8E-43)
                android.content.pm.ApplicationInfo r5 = r1.getApplicationInfo(r5, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
                if (r5 == 0) goto L4c
                android.os.Bundle r1 = r5.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
                if (r1 == 0) goto L4c
                boolean r1 = r1.containsKey(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
                if (r1 == 0) goto L4c
                android.os.Bundle r5 = r5.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
                boolean r5 = r5.getBoolean(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L4c
                return r5
            L4c:
                r5 = 0
                return r5
        }

        public synchronized void initialize() {
                r2 = this;
                monitor-enter(r2)
                boolean r0 = r2.initialized     // Catch: java.lang.Throwable -> L1c
                if (r0 == 0) goto L7
                monitor-exit(r2)
                return
            L7:
                java.lang.Boolean r0 = r2.readEnabled()     // Catch: java.lang.Throwable -> L1c
                r2.autoInitEnabled = r0     // Catch: java.lang.Throwable -> L1c
                if (r0 != 0) goto L1e
                com.google.firebase.messaging.k r0 = new com.google.firebase.messaging.k     // Catch: java.lang.Throwable -> L1c
                r0.<init>(r2)     // Catch: java.lang.Throwable -> L1c
                r2.dataCollectionDefaultChangeEventHandler = r0     // Catch: java.lang.Throwable -> L1c
                Mg.d r1 = r2.subscriber     // Catch: java.lang.Throwable -> L1c
                r1.c(r0)     // Catch: java.lang.Throwable -> L1c
                goto L1e
            L1c:
                r0 = move-exception
                goto L23
            L1e:
                r0 = 1
                r2.initialized = r0     // Catch: java.lang.Throwable -> L1c
                monitor-exit(r2)
                return
            L23:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L1c
                throw r0
        }

        public synchronized boolean isEnabled() {
                r1 = this;
                monitor-enter(r1)
                r1.initialize()     // Catch: java.lang.Throwable -> Ld
                java.lang.Boolean r0 = r1.autoInitEnabled     // Catch: java.lang.Throwable -> Ld
                if (r0 == 0) goto Lf
                boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Ld
                goto L19
            Ld:
                r0 = move-exception
                goto L1b
            Lf:
                com.google.firebase.messaging.FirebaseMessaging r0 = r1.this$0     // Catch: java.lang.Throwable -> Ld
                kg.f r0 = com.google.firebase.messaging.FirebaseMessaging.access$000(r0)     // Catch: java.lang.Throwable -> Ld
                boolean r0 = r0.g()     // Catch: java.lang.Throwable -> Ld
            L19:
                monitor-exit(r1)
                return r0
            L1b:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
                throw r0
        }

        public synchronized void setEnabled(boolean r4) {
                r3 = this;
                monitor-enter(r3)
                r3.initialize()     // Catch: java.lang.Throwable -> L11
                Mg.b<kg.b> r0 = r3.dataCollectionDefaultChangeEventHandler     // Catch: java.lang.Throwable -> L11
                if (r0 == 0) goto L13
                Mg.d r1 = r3.subscriber     // Catch: java.lang.Throwable -> L11
                r1.a(r0)     // Catch: java.lang.Throwable -> L11
                r0 = 0
                r3.dataCollectionDefaultChangeEventHandler = r0     // Catch: java.lang.Throwable -> L11
                goto L13
            L11:
                r4 = move-exception
                goto L40
            L13:
                com.google.firebase.messaging.FirebaseMessaging r0 = r3.this$0     // Catch: java.lang.Throwable -> L11
                kg.f r0 = com.google.firebase.messaging.FirebaseMessaging.access$000(r0)     // Catch: java.lang.Throwable -> L11
                r0.a()     // Catch: java.lang.Throwable -> L11
                android.content.Context r0 = r0.f62893a     // Catch: java.lang.Throwable -> L11
                java.lang.String r1 = "com.google.firebase.messaging"
                r2 = 0
                android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)     // Catch: java.lang.Throwable -> L11
                android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L11
                java.lang.String r1 = "auto_init"
                r0.putBoolean(r1, r4)     // Catch: java.lang.Throwable -> L11
                r0.apply()     // Catch: java.lang.Throwable -> L11
                if (r4 == 0) goto L38
                com.google.firebase.messaging.FirebaseMessaging r0 = r3.this$0     // Catch: java.lang.Throwable -> L11
                com.google.firebase.messaging.FirebaseMessaging.access$100(r0)     // Catch: java.lang.Throwable -> L11
            L38:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L11
                r3.autoInitEnabled = r4     // Catch: java.lang.Throwable -> L11
                monitor-exit(r3)
                return
            L40:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L11
                throw r4
        }
    }

    static {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.HOURS
            r1 = 8
            long r0 = r0.toSeconds(r1)
            com.google.firebase.messaging.FirebaseMessaging.MAX_DELAY_SEC = r0
            com.google.firebase.messaging.g r0 = new com.google.firebase.messaging.g
            r0.<init>()
            com.google.firebase.messaging.FirebaseMessaging.transportFactory = r0
            return
    }

    public FirebaseMessaging(p229kg.f r2, Og.a r3, Pg.b<Ed.i> r4, Mg.d r5, com.google.firebase.messaging.Metadata r6, com.google.firebase.messaging.GmsRpc r7, java.util.concurrent.Executor r8, java.util.concurrent.Executor r9, java.util.concurrent.Executor r10) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.syncScheduledOrRunning = r0
            com.google.firebase.messaging.FirebaseMessaging.transportFactory = r4
            r1.firebaseApp = r2
            r1.iid = r3
            com.google.firebase.messaging.FirebaseMessaging$AutoInit r4 = new com.google.firebase.messaging.FirebaseMessaging$AutoInit
            r4.<init>(r1, r5)
            r1.autoInit = r4
            r2.a()
            android.content.Context r4 = r2.f62893a
            r1.context = r4
            com.google.firebase.messaging.FcmLifecycleCallbacks r5 = new com.google.firebase.messaging.FcmLifecycleCallbacks
            r5.<init>()
            r1.lifecycleCallbacks = r5
            r1.metadata = r6
            r1.gmsRpc = r7
            com.google.firebase.messaging.RequestDeduplicator r0 = new com.google.firebase.messaging.RequestDeduplicator
            r0.<init>(r8)
            r1.requestDeduplicator = r0
            r1.initExecutor = r9
            r1.fileExecutor = r10
            r2.a()
            boolean r2 = r4 instanceof android.app.Application
            if (r2 == 0) goto L3e
            r2 = r4
            android.app.Application r2 = (android.app.Application) r2
            r2.registerActivityLifecycleCallbacks(r5)
            goto L41
        L3e:
            java.util.Objects.toString(r4)
        L41:
            if (r3 == 0) goto L46
            r3.b()
        L46:
            com.apple.android.music.playback.queue.c r2 = new com.apple.android.music.playback.queue.c
            r3 = 1
            r2.<init>(r1, r3)
            r9.execute(r2)
            java.util.concurrent.ScheduledExecutorService r2 = com.google.firebase.messaging.FcmExecutors.newTopicsSyncExecutor()
            Ve.k r2 = com.google.firebase.messaging.TopicsSubscriber.createInstance(r1, r6, r7, r4, r2)
            r1.topicsSubscriberTask = r2
            com.google.firebase.messaging.e r3 = new com.google.firebase.messaging.e
            r3.<init>(r1)
            r2.g(r9, r3)
            J4.a r2 = new J4.a
            r3 = 1
            r2.<init>(r1, r3)
            r9.execute(r2)
            return
    }

    public FirebaseMessaging(p229kg.f r10, Og.a r11, Pg.b<Xg.g> r12, Pg.b<Ng.h> r13, Qg.g r14, Pg.b<Ed.i> r15, Mg.d r16) {
            r9 = this;
            com.google.firebase.messaging.Metadata r8 = new com.google.firebase.messaging.Metadata
            r10.a()
            android.content.Context r0 = r10.f62893a
            r8.<init>(r0)
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public FirebaseMessaging(p229kg.f r11, Og.a r12, Pg.b<Xg.g> r13, Pg.b<Ng.h> r14, Qg.g r15, Pg.b<Ed.i> r16, Mg.d r17, com.google.firebase.messaging.Metadata r18) {
            r10 = this;
            com.google.firebase.messaging.GmsRpc r0 = new com.google.firebase.messaging.GmsRpc
            r1 = r11
            r3 = r13
            r4 = r14
            r5 = r15
            r2 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            java.util.concurrent.ExecutorService r7 = com.google.firebase.messaging.FcmExecutors.newTaskExecutor()
            java.util.concurrent.ScheduledExecutorService r8 = com.google.firebase.messaging.FcmExecutors.newInitExecutor()
            java.util.concurrent.Executor r9 = com.google.firebase.messaging.FcmExecutors.newFileIOExecutor()
            r2 = r12
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static /* synthetic */ void a(com.google.firebase.messaging.FirebaseMessaging r0, java.lang.Void r1) {
            r0.lambda$setNotificationDelegationEnabled$6(r1)
            return
    }

    public static /* synthetic */ p229kg.f access$000(com.google.firebase.messaging.FirebaseMessaging r0) {
            kg.f r0 = r0.firebaseApp
            return r0
    }

    public static /* synthetic */ void access$100(com.google.firebase.messaging.FirebaseMessaging r0) {
            r0.startSyncIfNecessary()
            return
    }

    public static /* synthetic */ Ve.k b(com.google.firebase.messaging.FirebaseMessaging r0, java.lang.String r1, com.google.firebase.messaging.Store.Token r2, java.lang.String r3) {
            Ve.k r0 = r0.lambda$blockingGetToken$13(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void c(com.google.firebase.messaging.FirebaseMessaging r0) {
            r0.lambda$new$2()
            return
    }

    public static synchronized void clearStoreForTest() {
            java.lang.Class<com.google.firebase.messaging.FirebaseMessaging> r0 = com.google.firebase.messaging.FirebaseMessaging.class
            monitor-enter(r0)
            r1 = 0
            com.google.firebase.messaging.FirebaseMessaging.store = r1     // Catch: java.lang.Throwable -> L8
            monitor-exit(r0)
            return
        L8:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8
            throw r1
    }

    public static void clearTransportFactoryForTest() {
            com.google.firebase.messaging.f r0 = new com.google.firebase.messaging.f
            r0.<init>()
            com.google.firebase.messaging.FirebaseMessaging.transportFactory = r0
            return
    }

    public static /* synthetic */ void d(com.google.firebase.messaging.FirebaseMessaging r0, Ve.l r1) {
            r0.lambda$getToken$7(r1)
            return
    }

    public static /* synthetic */ void e(com.google.firebase.messaging.FirebaseMessaging r0, Ve.l r1) {
            r0.lambda$deleteToken$8(r1)
            return
    }

    public static /* synthetic */ Ve.k f(java.lang.String r0, com.google.firebase.messaging.TopicsSubscriber r1) {
            Ve.k r0 = lambda$unsubscribeFromTopic$11(r0, r1)
            return r0
    }

    public static /* synthetic */ Ed.i g() {
            Ed.i r0 = lambda$static$0()
            return r0
    }

    public static synchronized com.google.firebase.messaging.FirebaseMessaging getInstance() {
            java.lang.Class<com.google.firebase.messaging.FirebaseMessaging> r0 = com.google.firebase.messaging.FirebaseMessaging.class
            monitor-enter(r0)
            kg.f r1 = p229kg.f.c()     // Catch: java.lang.Throwable -> Ld
            com.google.firebase.messaging.FirebaseMessaging r1 = getInstance(r1)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return r1
        Ld:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r1
    }

    @androidx.annotation.Keep
    public static synchronized com.google.firebase.messaging.FirebaseMessaging getInstance(p229kg.f r2) {
            java.lang.Class<com.google.firebase.messaging.FirebaseMessaging> r0 = com.google.firebase.messaging.FirebaseMessaging.class
            monitor-enter(r0)
            java.lang.Class<com.google.firebase.messaging.FirebaseMessaging> r1 = com.google.firebase.messaging.FirebaseMessaging.class
            java.lang.Object r2 = r2.b(r1)     // Catch: java.lang.Throwable -> L12
            com.google.firebase.messaging.FirebaseMessaging r2 = (com.google.firebase.messaging.FirebaseMessaging) r2     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "Firebase Messaging component is not present"
            p283ne.C5538m.i(r2, r1)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            return r2
        L12:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r2
    }

    private static synchronized com.google.firebase.messaging.Store getStore(android.content.Context r2) {
            java.lang.Class<com.google.firebase.messaging.FirebaseMessaging> r0 = com.google.firebase.messaging.FirebaseMessaging.class
            monitor-enter(r0)
            com.google.firebase.messaging.Store r1 = com.google.firebase.messaging.FirebaseMessaging.store     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            com.google.firebase.messaging.Store r1 = new com.google.firebase.messaging.Store     // Catch: java.lang.Throwable -> Lf
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lf
            com.google.firebase.messaging.FirebaseMessaging.store = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r2 = move-exception
            goto L15
        L11:
            com.google.firebase.messaging.Store r2 = com.google.firebase.messaging.FirebaseMessaging.store     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r2
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    private java.lang.String getSubtype() {
            r2 = this;
            kg.f r0 = r2.firebaseApp
            r0.a()
            java.lang.String r1 = "[DEFAULT]"
            java.lang.String r0 = r0.f62894b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L12
            java.lang.String r2 = ""
            return r2
        L12:
            kg.f r2 = r2.firebaseApp
            java.lang.String r2 = r2.d()
            return r2
    }

    public static Ed.i getTransportFactory() {
            Pg.b<Ed.i> r0 = com.google.firebase.messaging.FirebaseMessaging.transportFactory
            java.lang.Object r0 = r0.get()
            Ed.i r0 = (Ed.i) r0
            return r0
    }

    public static /* synthetic */ void h(com.google.firebase.messaging.FirebaseMessaging r0) {
            r0.lambda$new$4()
            return
    }

    private void handleProxiedNotificationData() {
            r3 = this;
            com.google.firebase.messaging.GmsRpc r0 = r3.gmsRpc
            Ve.k r0 = r0.getProxyNotificationData()
            java.util.concurrent.Executor r1 = r3.initExecutor
            C2.d r2 = new C2.d
            r2.<init>(r3)
            r0.g(r1, r2)
            return
    }

    public static /* synthetic */ void i(com.google.firebase.messaging.FirebaseMessaging r0, p186ie.C5063a r1) {
            r0.lambda$handleProxiedNotificationData$5(r1)
            return
    }

    private void initializeProxyNotifications() {
            r3 = this;
            android.content.Context r0 = r3.context
            com.google.firebase.messaging.ProxyNotificationInitializer.initialize(r0)
            android.content.Context r0 = r3.context
            com.google.firebase.messaging.GmsRpc r1 = r3.gmsRpc
            boolean r2 = r3.shouldRetainProxyNotifications()
            com.google.firebase.messaging.ProxyNotificationPreferences.setProxyRetention(r0, r1, r2)
            boolean r0 = r3.shouldRetainProxyNotifications()
            if (r0 == 0) goto L19
            r3.handleProxiedNotificationData()
        L19:
            return
    }

    private void invokeOnTokenRefresh(java.lang.String r3) {
            r2 = this;
            kg.f r0 = r2.firebaseApp
            r0.a()
            java.lang.String r1 = "[DEFAULT]"
            java.lang.String r0 = r0.f62894b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L33
            java.lang.String r0 = "FirebaseMessaging"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L1d
            kg.f r0 = r2.firebaseApp
            r0.a()
        L1d:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "com.google.firebase.messaging.NEW_TOKEN"
            r0.<init>(r1)
            java.lang.String r1 = "token"
            r0.putExtra(r1, r3)
            com.google.firebase.messaging.FcmBroadcastProcessor r3 = new com.google.firebase.messaging.FcmBroadcastProcessor
            android.content.Context r2 = r2.context
            r3.<init>(r2)
            r3.process(r0)
        L33:
            return
    }

    public static /* synthetic */ Ed.i j() {
            Ed.i r0 = lambda$clearTransportFactoryForTest$12()
            return r0
    }

    public static /* synthetic */ Ve.k k(com.google.firebase.messaging.FirebaseMessaging r0, java.lang.String r1, com.google.firebase.messaging.Store.Token r2) {
            Ve.k r0 = r0.lambda$blockingGetToken$14(r1, r2)
            return r0
    }

    public static /* synthetic */ void l(com.google.firebase.messaging.FirebaseMessaging r0, com.google.firebase.messaging.TopicsSubscriber r1) {
            r0.lambda$new$3(r1)
            return
    }

    private /* synthetic */ Ve.k lambda$blockingGetToken$13(java.lang.String r4, com.google.firebase.messaging.Store.Token r5, java.lang.String r6) throws java.lang.Exception {
            r3 = this;
            android.content.Context r0 = r3.context
            com.google.firebase.messaging.Store r0 = getStore(r0)
            java.lang.String r1 = r3.getSubtype()
            com.google.firebase.messaging.Metadata r2 = r3.metadata
            java.lang.String r2 = r2.getAppVersionCode()
            r0.saveToken(r1, r4, r6, r2)
            if (r5 == 0) goto L1d
            java.lang.String r4 = r5.token
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L20
        L1d:
            r3.invokeOnTokenRefresh(r6)
        L20:
            Ve.F r3 = Ve.n.e(r6)
            return r3
    }

    private /* synthetic */ Ve.k lambda$blockingGetToken$14(java.lang.String r4, com.google.firebase.messaging.Store.Token r5) {
            r3 = this;
            com.google.firebase.messaging.GmsRpc r0 = r3.gmsRpc
            Ve.k r0 = r0.getToken()
            java.util.concurrent.Executor r1 = r3.fileExecutor
            com.google.firebase.messaging.h r2 = new com.google.firebase.messaging.h
            r2.<init>(r3, r4, r5)
            Ve.k r3 = r0.q(r1, r2)
            return r3
    }

    private static /* synthetic */ Ed.i lambda$clearTransportFactoryForTest$12() {
            r0 = 0
            return r0
    }

    private /* synthetic */ void lambda$deleteToken$8(Ve.l r2) {
            r1 = this;
            Og.a r0 = r1.iid     // Catch: java.lang.Exception -> Lf
            kg.f r1 = r1.firebaseApp     // Catch: java.lang.Exception -> Lf
            com.google.firebase.messaging.Metadata.getDefaultSenderId(r1)     // Catch: java.lang.Exception -> Lf
            r0.a()     // Catch: java.lang.Exception -> Lf
            r1 = 0
            r2.b(r1)     // Catch: java.lang.Exception -> Lf
            return
        Lf:
            r1 = move-exception
            r2.a(r1)
            return
    }

    private /* synthetic */ void lambda$deleteToken$9(Ve.l r3) {
            r2 = this;
            com.google.firebase.messaging.GmsRpc r0 = r2.gmsRpc     // Catch: java.lang.Exception -> L21
            Ve.k r0 = r0.deleteToken()     // Catch: java.lang.Exception -> L21
            Ve.n.a(r0)     // Catch: java.lang.Exception -> L21
            android.content.Context r0 = r2.context     // Catch: java.lang.Exception -> L21
            com.google.firebase.messaging.Store r0 = getStore(r0)     // Catch: java.lang.Exception -> L21
            java.lang.String r1 = r2.getSubtype()     // Catch: java.lang.Exception -> L21
            kg.f r2 = r2.firebaseApp     // Catch: java.lang.Exception -> L21
            java.lang.String r2 = com.google.firebase.messaging.Metadata.getDefaultSenderId(r2)     // Catch: java.lang.Exception -> L21
            r0.deleteToken(r1, r2)     // Catch: java.lang.Exception -> L21
            r2 = 0
            r3.b(r2)     // Catch: java.lang.Exception -> L21
            return
        L21:
            r2 = move-exception
            r3.a(r2)
            return
    }

    private /* synthetic */ void lambda$getToken$7(Ve.l r1) {
            r0 = this;
            java.lang.String r0 = r0.blockingGetToken()     // Catch: java.lang.Exception -> L8
            r1.b(r0)     // Catch: java.lang.Exception -> L8
            return
        L8:
            r0 = move-exception
            r1.a(r0)
            return
    }

    private void lambda$handleProxiedNotificationData$5(p186ie.C5063a r1) {
            r0 = this;
            if (r1 == 0) goto La
            android.content.Intent r1 = r1.f59787a
            com.google.firebase.messaging.MessagingAnalytics.logNotificationReceived(r1)
            r0.handleProxiedNotificationData()
        La:
            return
    }

    private /* synthetic */ void lambda$new$1(java.lang.String r1) {
            r0 = this;
            r0.invokeOnTokenRefresh(r1)
            return
    }

    private /* synthetic */ void lambda$new$2() {
            r1 = this;
            boolean r0 = r1.isAutoInitEnabled()
            if (r0 == 0) goto L9
            r1.startSyncIfNecessary()
        L9:
            return
    }

    private /* synthetic */ void lambda$new$3(com.google.firebase.messaging.TopicsSubscriber r1) {
            r0 = this;
            boolean r0 = r0.isAutoInitEnabled()
            if (r0 == 0) goto L9
            r1.startTopicsSyncIfNecessary()
        L9:
            return
    }

    private /* synthetic */ void lambda$new$4() {
            r0 = this;
            r0.initializeProxyNotifications()
            return
    }

    private /* synthetic */ void lambda$setNotificationDelegationEnabled$6(java.lang.Void r2) {
            r1 = this;
            android.content.Context r2 = r1.context
            com.google.firebase.messaging.GmsRpc r0 = r1.gmsRpc
            boolean r1 = r1.shouldRetainProxyNotifications()
            com.google.firebase.messaging.ProxyNotificationPreferences.setProxyRetention(r2, r0, r1)
            return
    }

    private static /* synthetic */ Ed.i lambda$static$0() {
            r0 = 0
            return r0
    }

    private static /* synthetic */ Ve.k lambda$subscribeToTopic$10(java.lang.String r0, com.google.firebase.messaging.TopicsSubscriber r1) throws java.lang.Exception {
            Ve.k r0 = r1.subscribeToTopic(r0)
            return r0
    }

    private static /* synthetic */ Ve.k lambda$unsubscribeFromTopic$11(java.lang.String r0, com.google.firebase.messaging.TopicsSubscriber r1) throws java.lang.Exception {
            Ve.k r0 = r1.unsubscribeFromTopic(r0)
            return r0
    }

    public static /* synthetic */ Ve.k m(java.lang.String r0, com.google.firebase.messaging.TopicsSubscriber r1) {
            Ve.k r0 = lambda$subscribeToTopic$10(r0, r1)
            return r0
    }

    public static /* synthetic */ void n(com.google.firebase.messaging.FirebaseMessaging r0, Ve.l r1) {
            r0.lambda$deleteToken$9(r1)
            return
    }

    private boolean shouldRetainProxyNotifications() {
            r2 = this;
            android.content.Context r0 = r2.context
            com.google.firebase.messaging.ProxyNotificationInitializer.initialize(r0)
            android.content.Context r0 = r2.context
            boolean r0 = com.google.firebase.messaging.ProxyNotificationInitializer.isProxyNotificationEnabled(r0)
            r1 = 0
            if (r0 != 0) goto Lf
            return r1
        Lf:
            kg.f r2 = r2.firebaseApp
            java.lang.Class<mg.a> r0 = p267mg.a.class
            java.lang.Object r2 = r2.b(r0)
            r0 = 1
            if (r2 == 0) goto L1b
            return r0
        L1b:
            boolean r2 = com.google.firebase.messaging.MessagingAnalytics.deliveryMetricsExportToBigQueryEnabled()
            if (r2 == 0) goto L26
            Pg.b<Ed.i> r2 = com.google.firebase.messaging.FirebaseMessaging.transportFactory
            if (r2 == 0) goto L26
            return r0
        L26:
            return r1
    }

    private synchronized void startSync() {
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.syncScheduledOrRunning     // Catch: java.lang.Throwable -> Lb
            if (r0 != 0) goto Ld
            r0 = 0
            r2.syncWithDelaySecondsInternal(r0)     // Catch: java.lang.Throwable -> Lb
            goto Ld
        Lb:
            r0 = move-exception
            goto Lf
        Ld:
            monitor-exit(r2)
            return
        Lf:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    private void startSyncIfNecessary() {
            r1 = this;
            Og.a r0 = r1.iid
            if (r0 == 0) goto L8
            r0.getToken()
            return
        L8:
            com.google.firebase.messaging.Store$Token r0 = r1.getTokenWithoutTriggeringSync()
            boolean r0 = r1.tokenNeedsRefresh(r0)
            if (r0 == 0) goto L15
            r1.startSync()
        L15:
            return
    }

    public java.lang.String blockingGetToken() throws java.io.IOException {
            r4 = this;
            Og.a r0 = r4.iid
            if (r0 == 0) goto L16
            Ve.k r4 = r0.c()     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r4 = Ve.n.a(r4)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> Lf
            return r4
        Lf:
            r4 = move-exception
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r4)
            throw r0
        L16:
            com.google.firebase.messaging.Store$Token r0 = r4.getTokenWithoutTriggeringSync()
            boolean r1 = r4.tokenNeedsRefresh(r0)
            if (r1 != 0) goto L23
            java.lang.String r4 = r0.token
            return r4
        L23:
            kg.f r1 = r4.firebaseApp
            java.lang.String r1 = com.google.firebase.messaging.Metadata.getDefaultSenderId(r1)
            com.google.firebase.messaging.RequestDeduplicator r2 = r4.requestDeduplicator
            com.google.firebase.messaging.j r3 = new com.google.firebase.messaging.j
            r3.<init>(r4, r1, r0)
            Ve.k r4 = r2.getOrStartGetTokenRequest(r1, r3)
            java.lang.Object r4 = Ve.n.a(r4)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L3b
            return r4
        L3b:
            r4 = move-exception
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r4)
            throw r0
    }

    public Ve.k<java.lang.Void> deleteToken() {
            r4 = this;
            Og.a r0 = r4.iid
            if (r0 == 0) goto L17
            Ve.l r0 = new Ve.l
            r0.<init>()
            java.util.concurrent.Executor r1 = r4.initExecutor
            J4.v r2 = new J4.v
            r3 = 3
            r2.<init>(r4, r3, r0)
            r1.execute(r2)
            Ve.F r4 = r0.f24187a
            return r4
        L17:
            com.google.firebase.messaging.Store$Token r0 = r4.getTokenWithoutTriggeringSync()
            if (r0 != 0) goto L23
            r4 = 0
            Ve.F r4 = Ve.n.e(r4)
            return r4
        L23:
            Ve.l r0 = new Ve.l
            r0.<init>()
            java.util.concurrent.ExecutorService r1 = com.google.firebase.messaging.FcmExecutors.newNetworkIOExecutor()
            Cg.d r2 = new Cg.d
            r3 = 4
            r2.<init>(r4, r3, r0)
            r1.execute(r2)
            Ve.F r4 = r0.f24187a
            return r4
    }

    public boolean deliveryMetricsExportToBigQueryEnabled() {
            r0 = this;
            boolean r0 = com.google.firebase.messaging.MessagingAnalytics.deliveryMetricsExportToBigQueryEnabled()
            return r0
    }

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    public void enqueueTaskWithDelaySeconds(java.lang.Runnable r4, long r5) {
            r3 = this;
            java.lang.Class<com.google.firebase.messaging.FirebaseMessaging> r3 = com.google.firebase.messaging.FirebaseMessaging.class
            monitor-enter(r3)
            java.util.concurrent.ScheduledExecutorService r0 = com.google.firebase.messaging.FirebaseMessaging.syncExecutor     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            java.util.concurrent.ScheduledThreadPoolExecutor r0 = new java.util.concurrent.ScheduledThreadPoolExecutor     // Catch: java.lang.Throwable -> L17
            te.b r1 = new te.b     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = "TAG"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L17
            r2 = 1
            r0.<init>(r2, r1)     // Catch: java.lang.Throwable -> L17
            com.google.firebase.messaging.FirebaseMessaging.syncExecutor = r0     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r4 = move-exception
            goto L22
        L19:
            java.util.concurrent.ScheduledExecutorService r0 = com.google.firebase.messaging.FirebaseMessaging.syncExecutor     // Catch: java.lang.Throwable -> L17
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L17
            r0.schedule(r4, r5, r1)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            return
        L22:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L17
            throw r4
    }

    public android.content.Context getApplicationContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }

    public Ve.k<java.lang.String> getToken() {
            r4 = this;
            Og.a r0 = r4.iid
            if (r0 == 0) goto L9
            Ve.k r4 = r0.c()
            return r4
        L9:
            Ve.l r0 = new Ve.l
            r0.<init>()
            java.util.concurrent.Executor r1 = r4.initExecutor
            com.apple.android.music.collection.mediaapi.fragment.Q1 r2 = new com.apple.android.music.collection.mediaapi.fragment.Q1
            r3 = 1
            r2.<init>(r4, r3, r0)
            r1.execute(r2)
            Ve.F r4 = r0.f24187a
            return r4
    }

    public com.google.firebase.messaging.Store.Token getTokenWithoutTriggeringSync() {
            r2 = this;
            android.content.Context r0 = r2.context
            com.google.firebase.messaging.Store r0 = getStore(r0)
            java.lang.String r1 = r2.getSubtype()
            kg.f r2 = r2.firebaseApp
            java.lang.String r2 = com.google.firebase.messaging.Metadata.getDefaultSenderId(r2)
            com.google.firebase.messaging.Store$Token r2 = r0.getToken(r1, r2)
            return r2
    }

    public Ve.k<com.google.firebase.messaging.TopicsSubscriber> getTopicsSubscriberTask() {
            r0 = this;
            Ve.k<com.google.firebase.messaging.TopicsSubscriber> r0 = r0.topicsSubscriberTask
            return r0
    }

    public boolean isAutoInitEnabled() {
            r0 = this;
            com.google.firebase.messaging.FirebaseMessaging$AutoInit r0 = r0.autoInit
            boolean r0 = r0.isEnabled()
            return r0
    }

    public boolean isGmsCorePresent() {
            r0 = this;
            com.google.firebase.messaging.Metadata r0 = r0.metadata
            boolean r0 = r0.isGmscorePresent()
            return r0
    }

    public boolean isNotificationDelegationEnabled() {
            r0 = this;
            android.content.Context r0 = r0.context
            boolean r0 = com.google.firebase.messaging.ProxyNotificationInitializer.isProxyNotificationEnabled(r0)
            return r0
    }

    @java.lang.Deprecated
    public void send(com.google.firebase.messaging.RemoteMessage r6) {
            r5 = this;
            java.lang.String r0 = r6.getTo()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L39
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "com.google.android.gcm.intent.SEND"
            r0.<init>(r1)
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            java.lang.String r2 = "com.google.example.invalidpackage"
            r1.setPackage(r2)
            android.content.Context r2 = r5.context
            r3 = 0
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            android.app.PendingIntent r1 = android.app.PendingIntent.getBroadcast(r2, r3, r1, r4)
            java.lang.String r2 = "app"
            r0.putExtra(r2, r1)
            java.lang.String r1 = "com.google.android.gms"
            r0.setPackage(r1)
            r6.populateSendMessageIntent(r0)
            android.content.Context r5 = r5.context
            java.lang.String r6 = "com.google.android.gtalkservice.permission.GTALK_SERVICE"
            r5.sendOrderedBroadcast(r0, r6)
            return
        L39:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Missing 'to'"
            r5.<init>(r6)
            throw r5
    }

    public void setAutoInitEnabled(boolean r1) {
            r0 = this;
            com.google.firebase.messaging.FirebaseMessaging$AutoInit r0 = r0.autoInit
            r0.setEnabled(r1)
            return
    }

    public void setDeliveryMetricsExportToBigQuery(boolean r2) {
            r1 = this;
            com.google.firebase.messaging.MessagingAnalytics.setDeliveryMetricsExportToBigQuery(r2)
            android.content.Context r2 = r1.context
            com.google.firebase.messaging.GmsRpc r0 = r1.gmsRpc
            boolean r1 = r1.shouldRetainProxyNotifications()
            com.google.firebase.messaging.ProxyNotificationPreferences.setProxyRetention(r2, r0, r1)
            return
    }

    public Ve.k<java.lang.Void> setNotificationDelegationEnabled(boolean r4) {
            r3 = this;
            java.util.concurrent.Executor r0 = r3.initExecutor
            android.content.Context r1 = r3.context
            Ve.k r4 = com.google.firebase.messaging.ProxyNotificationInitializer.setEnableProxyNotification(r0, r1, r4)
            a5.i r0 = new a5.i
            r0.<init>()
            C2.b r1 = new C2.b
            r2 = 7
            r1.<init>(r3, r2)
            Ve.F r3 = r4.g(r0, r1)
            return r3
    }

    public synchronized void setSyncScheduledOrRunning(boolean r1) {
            r0 = this;
            monitor-enter(r0)
            r0.syncScheduledOrRunning = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    @android.annotation.SuppressLint({"TaskMainThread"})
    public Ve.k<java.lang.Void> subscribeToTopic(java.lang.String r2) {
            r1 = this;
            Ve.k<com.google.firebase.messaging.TopicsSubscriber> r1 = r1.topicsSubscriberTask
            com.google.firebase.messaging.d r0 = new com.google.firebase.messaging.d
            r0.<init>(r2)
            Ve.k r1 = r1.p(r0)
            return r1
    }

    public synchronized void syncWithDelaySecondsInternal(long r5) {
            r4 = this;
            monitor-enter(r4)
            r0 = 2
            long r0 = r0 * r5
            r2 = 30
            long r0 = java.lang.Math.max(r2, r0)     // Catch: java.lang.Throwable -> L1d
            long r2 = com.google.firebase.messaging.FirebaseMessaging.MAX_DELAY_SEC     // Catch: java.lang.Throwable -> L1d
            long r0 = java.lang.Math.min(r0, r2)     // Catch: java.lang.Throwable -> L1d
            com.google.firebase.messaging.SyncTask r2 = new com.google.firebase.messaging.SyncTask     // Catch: java.lang.Throwable -> L1d
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L1d
            r4.enqueueTaskWithDelaySeconds(r2, r5)     // Catch: java.lang.Throwable -> L1d
            r5 = 1
            r4.syncScheduledOrRunning = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)
            return
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
    }

    public boolean tokenNeedsRefresh(com.google.firebase.messaging.Store.Token r1) {
            r0 = this;
            if (r1 == 0) goto L11
            com.google.firebase.messaging.Metadata r0 = r0.metadata
            java.lang.String r0 = r0.getAppVersionCode()
            boolean r0 = r1.needsRefresh(r0)
            if (r0 == 0) goto Lf
            goto L11
        Lf:
            r0 = 0
            return r0
        L11:
            r0 = 1
            return r0
    }

    @android.annotation.SuppressLint({"TaskMainThread"})
    public Ve.k<java.lang.Void> unsubscribeFromTopic(java.lang.String r2) {
            r1 = this;
            Ve.k<com.google.firebase.messaging.TopicsSubscriber> r1 = r1.topicsSubscriberTask
            com.google.firebase.messaging.i r0 = new com.google.firebase.messaging.i
            r0.<init>(r2)
            Ve.k r1 = r1.p(r0)
            return r1
    }
}
