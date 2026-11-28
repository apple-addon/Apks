package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.apple.android.music.collection.mediaapi.fragment.RunnableC10920Q1;
import com.apple.android.music.playback.queue.RunnableC13570c;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import ie.C19146a;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kg.C19941b;
import kg.C19945f;
import mg.InterfaceC20656a;
import ne.C20856m;
import p046C2.C0476b;
import p046C2.C0478d;
import p060Cg.RunnableC0641d;
import p101Ed.InterfaceC1067i;
import p196J4.RunnableC2668a;
import p196J4.RunnableC2794v;
import p269Mg.C3743a;
import p269Mg.InterfaceC3744b;
import p269Mg.InterfaceC3746d;
import p289Ng.InterfaceC3998h;
import p310Og.InterfaceC4503a;
import p331Pg.InterfaceC4662b;
import p352Qg.InterfaceC4796g;
import p452Ve.AbstractC7201k;
import p452Ve.C7202l;
import p452Ve.C7204n;
import p452Ve.InterfaceC7197g;
import p452Ve.InterfaceC7200j;
import p493Xg.InterfaceC7844g;
import p544a5.ExecutorC8417i;
import p884te.ThreadFactoryC23327b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseMessaging {
    private static final String EXTRA_DUMMY_P_INTENT = "app";
    static final String GMS_PACKAGE = "com.google.android.gms";

    @Deprecated
    public static final String INSTANCE_ID_SCOPE = "FCM";
    private static final long MIN_DELAY_SEC = 30;
    private static final String SEND_INTENT_ACTION = "com.google.android.gcm.intent.SEND";
    private static final String SUBTYPE_DEFAULT = "";
    static final String TAG = "FirebaseMessaging";
    private static Store store;
    static ScheduledExecutorService syncExecutor;
    private final AutoInit autoInit;
    private final Context context;
    private final Executor fileExecutor;
    private final C19945f firebaseApp;
    private final GmsRpc gmsRpc;
    private final InterfaceC4503a iid;
    private final Executor initExecutor;
    private final Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    private final Metadata metadata;
    private final RequestDeduplicator requestDeduplicator;
    private boolean syncScheduledOrRunning;
    private final AbstractC7201k<TopicsSubscriber> topicsSubscriberTask;
    private static final long MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    static InterfaceC4662b<InterfaceC1067i> transportFactory = new C17800g();

    /* JADX INFO: compiled from: MusicApp */
    public class AutoInit {
        private static final String AUTO_INIT_PREF = "auto_init";
        private static final String FCM_PREFERENCES = "com.google.firebase.messaging";
        private static final String MANIFEST_METADATA_AUTO_INIT_ENABLED = "firebase_messaging_auto_init_enabled";
        private Boolean autoInitEnabled;
        private InterfaceC3744b<C19941b> dataCollectionDefaultChangeEventHandler;
        private boolean initialized;
        private final InterfaceC3746d subscriber;

        public AutoInit(InterfaceC3746d interfaceC3746d) {
            this.subscriber = interfaceC3746d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$initialize$0(C3743a c3743a) {
            if (isEnabled()) {
                FirebaseMessaging.this.startSyncIfNecessary();
            }
        }

        private Boolean readEnabled() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            C19945f c19945f = FirebaseMessaging.this.firebaseApp;
            c19945f.m26416a();
            Context context = c19945f.f64510a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains(AUTO_INIT_PREF)) {
                return Boolean.valueOf(sharedPreferences.getBoolean(AUTO_INIT_PREF, false));
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(MANIFEST_METADATA_AUTO_INIT_ENABLED)) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean(MANIFEST_METADATA_AUTO_INIT_ENABLED));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [Mg.b<kg.b>, com.google.firebase.messaging.k] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public synchronized void initialize() {
            try {
                if (this.initialized) {
                    return;
                }
                Boolean enabled = readEnabled();
                this.autoInitEnabled = enabled;
                if (enabled == null) {
                    ?? r10 = new InterfaceC3744b() { // from class: com.google.firebase.messaging.k
                        @Override // p269Mg.InterfaceC3744b
                        /* JADX INFO: renamed from: a */
                        public final void mo5754a(C3743a c3743a) {
                            this.f57060a.lambda$initialize$0(c3743a);
                        }
                    };
                    this.dataCollectionDefaultChangeEventHandler = r10;
                    this.subscriber.mo5757c(r10);
                }
                this.initialized = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public synchronized boolean isEnabled() {
            Boolean bool;
            try {
                initialize();
                bool = this.autoInitEnabled;
            } catch (Throwable th2) {
                throw th2;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.firebaseApp.m26420g();
        }

        public synchronized void setEnabled(boolean z10) {
            try {
                initialize();
                InterfaceC3744b<C19941b> interfaceC3744b = this.dataCollectionDefaultChangeEventHandler;
                if (interfaceC3744b != null) {
                    this.subscriber.mo5755a(interfaceC3744b);
                    this.dataCollectionDefaultChangeEventHandler = null;
                }
                C19945f c19945f = FirebaseMessaging.this.firebaseApp;
                c19945f.m26416a();
                SharedPreferences.Editor editorEdit = c19945f.f64510a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean(AUTO_INIT_PREF, z10);
                editorEdit.apply();
                if (z10) {
                    FirebaseMessaging.this.startSyncIfNecessary();
                }
                this.autoInitEnabled = Boolean.valueOf(z10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FirebaseMessaging(C19945f c19945f, InterfaceC4503a interfaceC4503a, InterfaceC4662b<InterfaceC7844g> interfaceC4662b, InterfaceC4662b<InterfaceC3998h> interfaceC4662b2, InterfaceC4796g interfaceC4796g, InterfaceC4662b<InterfaceC1067i> interfaceC4662b3, InterfaceC3746d interfaceC3746d) {
        this(c19945f, interfaceC4503a, interfaceC4662b, interfaceC4662b2, interfaceC4796g, interfaceC4662b3, interfaceC3746d, new Metadata(c19945f.f64510a));
        c19945f.m26416a();
    }

    public static synchronized void clearStoreForTest() {
        store = null;
    }

    public static void clearTransportFactoryForTest() {
        transportFactory = new C17799f();
    }

    public static synchronized FirebaseMessaging getInstance() {
        return getInstance(C19945f.m26414c());
    }

    private static synchronized Store getStore(Context context) {
        try {
            if (store == null) {
                store = new Store(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return store;
    }

    private String getSubtype() {
        C19945f c19945f = this.firebaseApp;
        c19945f.m26416a();
        return "[DEFAULT]".equals(c19945f.f64511b) ? "" : this.firebaseApp.m26418d();
    }

    public static InterfaceC1067i getTransportFactory() {
        return transportFactory.get();
    }

    private void handleProxiedNotificationData() {
        this.gmsRpc.getProxyNotificationData().mo9667g(this.initExecutor, new C0478d(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initializeProxyNotifications, reason: merged with bridge method [inline-methods] */
    public void lambda$new$4() {
        ProxyNotificationInitializer.initialize(this.context);
        ProxyNotificationPreferences.setProxyRetention(this.context, this.gmsRpc, shouldRetainProxyNotifications());
        if (shouldRetainProxyNotifications()) {
            handleProxiedNotificationData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invokeOnTokenRefresh, reason: merged with bridge method [inline-methods] */
    public void lambda$new$1(String str) {
        C19945f c19945f = this.firebaseApp;
        c19945f.m26416a();
        if ("[DEFAULT]".equals(c19945f.f64511b)) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                this.firebaseApp.m26416a();
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra(MVPDLinkQueryParameters.TOKEN, str);
            new FcmBroadcastProcessor(this.context).process(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC7201k lambda$blockingGetToken$13(String str, Store.Token token, String str2) throws Exception {
        getStore(this.context).saveToken(getSubtype(), str, str2, this.metadata.getAppVersionCode());
        if (token == null || !str2.equals(token.token)) {
            lambda$new$1(str2);
        }
        return C7204n.m9693e(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC7201k lambda$blockingGetToken$14(final String str, final Store.Token token) {
        return this.gmsRpc.getToken().mo9677q(this.fileExecutor, new InterfaceC7200j() { // from class: com.google.firebase.messaging.h
            @Override // p452Ve.InterfaceC7200j
            /* JADX INFO: renamed from: a */
            public final AbstractC7201k mo1523a(Object obj) {
                return this.f57053a.lambda$blockingGetToken$13(str, token, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC1067i lambda$clearTransportFactoryForTest$12() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteToken$8(C7202l c7202l) {
        try {
            InterfaceC4503a interfaceC4503a = this.iid;
            Metadata.getDefaultSenderId(this.firebaseApp);
            interfaceC4503a.m6829a();
            c7202l.m9686b(null);
        } catch (Exception e10) {
            c7202l.m9685a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteToken$9(C7202l c7202l) {
        try {
            C7204n.m9689a(this.gmsRpc.deleteToken());
            getStore(this.context).deleteToken(getSubtype(), Metadata.getDefaultSenderId(this.firebaseApp));
            c7202l.m9686b(null);
        } catch (Exception e10) {
            c7202l.m9685a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getToken$7(C7202l c7202l) {
        try {
            c7202l.m9686b(blockingGetToken());
        } catch (Exception e10) {
            c7202l.m9685a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handleProxiedNotificationData$5(C19146a c19146a) {
        if (c19146a != null) {
            MessagingAnalytics.logNotificationReceived(c19146a.f61355a);
            handleProxiedNotificationData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2() {
        if (isAutoInitEnabled()) {
            startSyncIfNecessary();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$3(TopicsSubscriber topicsSubscriber) {
        if (isAutoInitEnabled()) {
            topicsSubscriber.startTopicsSyncIfNecessary();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setNotificationDelegationEnabled$6(Void r10) {
        ProxyNotificationPreferences.setProxyRetention(this.context, this.gmsRpc, shouldRetainProxyNotifications());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC1067i lambda$static$0() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC7201k lambda$subscribeToTopic$10(String str, TopicsSubscriber topicsSubscriber) throws Exception {
        return topicsSubscriber.subscribeToTopic(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC7201k lambda$unsubscribeFromTopic$11(String str, TopicsSubscriber topicsSubscriber) throws Exception {
        return topicsSubscriber.unsubscribeFromTopic(str);
    }

    private boolean shouldRetainProxyNotifications() {
        ProxyNotificationInitializer.initialize(this.context);
        if (!ProxyNotificationInitializer.isProxyNotificationEnabled(this.context)) {
            return false;
        }
        if (this.firebaseApp.m26417b(InterfaceC20656a.class) != null) {
            return true;
        }
        return MessagingAnalytics.deliveryMetricsExportToBigQueryEnabled() && transportFactory != null;
    }

    private synchronized void startSync() {
        if (!this.syncScheduledOrRunning) {
            syncWithDelaySecondsInternal(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSyncIfNecessary() {
        InterfaceC4503a interfaceC4503a = this.iid;
        if (interfaceC4503a != null) {
            interfaceC4503a.getToken();
        } else if (tokenNeedsRefresh(getTokenWithoutTriggeringSync())) {
            startSync();
        }
    }

    public String blockingGetToken() throws IOException {
        InterfaceC4503a interfaceC4503a = this.iid;
        if (interfaceC4503a != null) {
            try {
                return (String) C7204n.m9689a(interfaceC4503a.m6831c());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        final Store.Token tokenWithoutTriggeringSync = getTokenWithoutTriggeringSync();
        if (!tokenNeedsRefresh(tokenWithoutTriggeringSync)) {
            return tokenWithoutTriggeringSync.token;
        }
        final String defaultSenderId = Metadata.getDefaultSenderId(this.firebaseApp);
        try {
            return (String) C7204n.m9689a(this.requestDeduplicator.getOrStartGetTokenRequest(defaultSenderId, new RequestDeduplicator.GetTokenRequest() { // from class: com.google.firebase.messaging.j
                @Override // com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest
                public final AbstractC7201k start() {
                    return this.f57057a.lambda$blockingGetToken$14(defaultSenderId, tokenWithoutTriggeringSync);
                }
            }));
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    public AbstractC7201k<Void> deleteToken() {
        if (this.iid != null) {
            C7202l c7202l = new C7202l();
            this.initExecutor.execute(new RunnableC2794v(this, 3, c7202l));
            return c7202l.f24506a;
        }
        if (getTokenWithoutTriggeringSync() == null) {
            return C7204n.m9693e(null);
        }
        C7202l c7202l2 = new C7202l();
        FcmExecutors.newNetworkIOExecutor().execute(new RunnableC0641d(this, 4, c7202l2));
        return c7202l2.f24506a;
    }

    public boolean deliveryMetricsExportToBigQueryEnabled() {
        return MessagingAnalytics.deliveryMetricsExportToBigQueryEnabled();
    }

    @SuppressLint({"ThreadPoolCreation"})
    public void enqueueTaskWithDelaySeconds(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (syncExecutor == null) {
                    syncExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC23327b("TAG"));
                }
                syncExecutor.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Context getApplicationContext() {
        return this.context;
    }

    public AbstractC7201k<String> getToken() {
        InterfaceC4503a interfaceC4503a = this.iid;
        if (interfaceC4503a != null) {
            return interfaceC4503a.m6831c();
        }
        C7202l c7202l = new C7202l();
        this.initExecutor.execute(new RunnableC10920Q1(this, 1, c7202l));
        return c7202l.f24506a;
    }

    public Store.Token getTokenWithoutTriggeringSync() {
        return getStore(this.context).getToken(getSubtype(), Metadata.getDefaultSenderId(this.firebaseApp));
    }

    public AbstractC7201k<TopicsSubscriber> getTopicsSubscriberTask() {
        return this.topicsSubscriberTask;
    }

    public boolean isAutoInitEnabled() {
        return this.autoInit.isEnabled();
    }

    public boolean isGmsCorePresent() {
        return this.metadata.isGmscorePresent();
    }

    public boolean isNotificationDelegationEnabled() {
        return ProxyNotificationInitializer.isProxyNotificationEnabled(this.context);
    }

    @Deprecated
    public void send(RemoteMessage remoteMessage) {
        if (TextUtils.isEmpty(remoteMessage.getTo())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent(SEND_INTENT_ACTION);
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra(EXTRA_DUMMY_P_INTENT, PendingIntent.getBroadcast(this.context, 0, intent2, 67108864));
        intent.setPackage(GMS_PACKAGE);
        remoteMessage.populateSendMessageIntent(intent);
        this.context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void setAutoInitEnabled(boolean z10) {
        this.autoInit.setEnabled(z10);
    }

    public void setDeliveryMetricsExportToBigQuery(boolean z10) {
        MessagingAnalytics.setDeliveryMetricsExportToBigQuery(z10);
        ProxyNotificationPreferences.setProxyRetention(this.context, this.gmsRpc, shouldRetainProxyNotifications());
    }

    public AbstractC7201k<Void> setNotificationDelegationEnabled(boolean z10) {
        return ProxyNotificationInitializer.setEnableProxyNotification(this.initExecutor, this.context, z10).mo9667g(new ExecutorC8417i(), new C0476b(this, 7));
    }

    public synchronized void setSyncScheduledOrRunning(boolean z10) {
        this.syncScheduledOrRunning = z10;
    }

    @SuppressLint({"TaskMainThread"})
    public AbstractC7201k<Void> subscribeToTopic(final String str) {
        return this.topicsSubscriberTask.mo9676p(new InterfaceC7200j() { // from class: com.google.firebase.messaging.d
            @Override // p452Ve.InterfaceC7200j
            /* JADX INFO: renamed from: a */
            public final AbstractC7201k mo1523a(Object obj) {
                return FirebaseMessaging.lambda$subscribeToTopic$10(str, (TopicsSubscriber) obj);
            }
        });
    }

    public synchronized void syncWithDelaySecondsInternal(long j10) {
        enqueueTaskWithDelaySeconds(new SyncTask(this, Math.min(Math.max(MIN_DELAY_SEC, 2 * j10), MAX_DELAY_SEC)), j10);
        this.syncScheduledOrRunning = true;
    }

    public boolean tokenNeedsRefresh(Store.Token token) {
        return token == null || token.needsRefresh(this.metadata.getAppVersionCode());
    }

    @SuppressLint({"TaskMainThread"})
    public AbstractC7201k<Void> unsubscribeFromTopic(final String str) {
        return this.topicsSubscriberTask.mo9676p(new InterfaceC7200j() { // from class: com.google.firebase.messaging.i
            @Override // p452Ve.InterfaceC7200j
            /* JADX INFO: renamed from: a */
            public final AbstractC7201k mo1523a(Object obj) {
                return FirebaseMessaging.lambda$unsubscribeFromTopic$11(str, (TopicsSubscriber) obj);
            }
        });
    }

    @Keep
    public static synchronized FirebaseMessaging getInstance(C19945f c19945f) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) c19945f.m26417b(FirebaseMessaging.class);
        C20856m.m27428i(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public FirebaseMessaging(C19945f c19945f, InterfaceC4503a interfaceC4503a, InterfaceC4662b<InterfaceC7844g> interfaceC4662b, InterfaceC4662b<InterfaceC3998h> interfaceC4662b2, InterfaceC4796g interfaceC4796g, InterfaceC4662b<InterfaceC1067i> interfaceC4662b3, InterfaceC3746d interfaceC3746d, Metadata metadata) {
        this(c19945f, interfaceC4503a, interfaceC4662b3, interfaceC3746d, metadata, new GmsRpc(c19945f, metadata, interfaceC4662b, interfaceC4662b2, interfaceC4796g), FcmExecutors.newTaskExecutor(), FcmExecutors.newInitExecutor(), FcmExecutors.newFileIOExecutor());
    }

    public FirebaseMessaging(C19945f c19945f, InterfaceC4503a interfaceC4503a, InterfaceC4662b<InterfaceC1067i> interfaceC4662b, InterfaceC3746d interfaceC3746d, Metadata metadata, GmsRpc gmsRpc, Executor executor, Executor executor2, Executor executor3) {
        this.syncScheduledOrRunning = false;
        transportFactory = interfaceC4662b;
        this.firebaseApp = c19945f;
        this.iid = interfaceC4503a;
        this.autoInit = new AutoInit(interfaceC3746d);
        c19945f.m26416a();
        Context context = c19945f.f64510a;
        this.context = context;
        FcmLifecycleCallbacks fcmLifecycleCallbacks = new FcmLifecycleCallbacks();
        this.lifecycleCallbacks = fcmLifecycleCallbacks;
        this.metadata = metadata;
        this.gmsRpc = gmsRpc;
        this.requestDeduplicator = new RequestDeduplicator(executor);
        this.initExecutor = executor2;
        this.fileExecutor = executor3;
        c19945f.m26416a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(fcmLifecycleCallbacks);
        } else {
            Objects.toString(context);
        }
        if (interfaceC4503a != null) {
            interfaceC4503a.m6830b();
        }
        executor2.execute(new RunnableC13570c(this, 1));
        AbstractC7201k<TopicsSubscriber> abstractC7201kCreateInstance = TopicsSubscriber.createInstance(this, metadata, gmsRpc, context, FcmExecutors.newTopicsSyncExecutor());
        this.topicsSubscriberTask = abstractC7201kCreateInstance;
        abstractC7201kCreateInstance.mo9667g(executor2, new InterfaceC7197g() { // from class: com.google.firebase.messaging.e
            @Override // p452Ve.InterfaceC7197g
            public final void onSuccess(Object obj) {
                this.f57052a.lambda$new$3((TopicsSubscriber) obj);
            }
        });
        executor2.execute(new RunnableC2668a(this, 1));
    }
}
