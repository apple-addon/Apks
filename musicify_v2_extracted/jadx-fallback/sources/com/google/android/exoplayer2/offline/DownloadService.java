package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class DownloadService extends android.app.Service {
    public static final java.lang.String ACTION_ADD_DOWNLOAD = "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD";
    public static final java.lang.String ACTION_INIT = "com.google.android.exoplayer.downloadService.action.INIT";
    public static final java.lang.String ACTION_PAUSE_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS";
    public static final java.lang.String ACTION_REMOVE_ALL_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS";
    public static final java.lang.String ACTION_REMOVE_DOWNLOAD = "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD";
    private static final java.lang.String ACTION_RESTART = "com.google.android.exoplayer.downloadService.action.RESTART";
    public static final java.lang.String ACTION_RESUME_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS";
    public static final java.lang.String ACTION_SET_REQUIREMENTS = "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS";
    public static final java.lang.String ACTION_SET_STOP_REASON = "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON";
    public static final long DEFAULT_FOREGROUND_NOTIFICATION_UPDATE_INTERVAL = 1000;
    public static final int FOREGROUND_NOTIFICATION_ID_NONE = 0;
    public static final java.lang.String KEY_CONTENT_ID = "content_id";
    public static final java.lang.String KEY_DOWNLOAD_REQUEST = "download_request";
    public static final java.lang.String KEY_FOREGROUND = "foreground";
    public static final java.lang.String KEY_REQUIREMENTS = "requirements";
    public static final java.lang.String KEY_STOP_REASON = "stop_reason";
    private static final java.lang.String TAG = "DownloadService";
    private static final java.util.HashMap<java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService>, com.google.android.exoplayer2.offline.DownloadService.DownloadManagerHelper> downloadManagerHelpers = null;
    private final int channelDescriptionResourceId;
    private final java.lang.String channelId;
    private final int channelNameResourceId;
    private com.google.android.exoplayer2.offline.DownloadManager downloadManager;
    private final com.google.android.exoplayer2.offline.DownloadService.ForegroundNotificationUpdater foregroundNotificationUpdater;
    private boolean isDestroyed;
    private boolean isStopped;
    private int lastStartId;
    private boolean startedInForeground;
    private boolean taskRemoved;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.DownloadService$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DownloadManagerHelper implements com.google.android.exoplayer2.offline.DownloadManager.Listener {
        private final android.content.Context context;
        private final com.google.android.exoplayer2.offline.DownloadManager downloadManager;
        private com.google.android.exoplayer2.offline.DownloadService downloadService;
        private final boolean foregroundAllowed;
        private final com.google.android.exoplayer2.scheduler.Scheduler scheduler;
        private final java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> serviceClass;

        private DownloadManagerHelper(android.content.Context r1, com.google.android.exoplayer2.offline.DownloadManager r2, boolean r3, com.google.android.exoplayer2.scheduler.Scheduler r4, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r5) {
                r0 = this;
                r0.<init>()
                r0.context = r1
                r0.downloadManager = r2
                r0.foregroundAllowed = r3
                r0.scheduler = r4
                r0.serviceClass = r5
                r2.addListener(r0)
                r0.updateScheduler()
                return
        }

        public /* synthetic */ DownloadManagerHelper(android.content.Context r1, com.google.android.exoplayer2.offline.DownloadManager r2, boolean r3, com.google.android.exoplayer2.scheduler.Scheduler r4, java.lang.Class r5, com.google.android.exoplayer2.offline.DownloadService.AnonymousClass1 r6) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4, r5)
                return
        }

        public static /* synthetic */ void a(com.google.android.exoplayer2.offline.DownloadService.DownloadManagerHelper r0, com.google.android.exoplayer2.offline.DownloadService r1) {
                r0.lambda$attachService$0(r1)
                return
        }

        public static /* synthetic */ com.google.android.exoplayer2.offline.DownloadManager access$100(com.google.android.exoplayer2.offline.DownloadService.DownloadManagerHelper r0) {
                com.google.android.exoplayer2.offline.DownloadManager r0 = r0.downloadManager
                return r0
        }

        private /* synthetic */ void lambda$attachService$0(com.google.android.exoplayer2.offline.DownloadService r1) {
                r0 = this;
                com.google.android.exoplayer2.offline.DownloadManager r0 = r0.downloadManager
                java.util.List r0 = r0.getCurrentDownloads()
                com.google.android.exoplayer2.offline.DownloadService.access$300(r1, r0)
                return
        }

        private void restartService() {
                r3 = this;
                boolean r0 = r3.foregroundAllowed
                if (r0 == 0) goto L14
                android.content.Context r0 = r3.context
                java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1 = r3.serviceClass
                java.lang.String r2 = "com.google.android.exoplayer.downloadService.action.RESTART"
                android.content.Intent r0 = com.google.android.exoplayer2.offline.DownloadService.access$900(r0, r1, r2)
                android.content.Context r3 = r3.context
                com.google.android.exoplayer2.util.Util.startForegroundService(r3, r0)
                return
            L14:
                android.content.Context r0 = r3.context     // Catch: java.lang.IllegalArgumentException -> L24
                java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1 = r3.serviceClass     // Catch: java.lang.IllegalArgumentException -> L24
                java.lang.String r2 = "com.google.android.exoplayer.downloadService.action.INIT"
                android.content.Intent r0 = com.google.android.exoplayer2.offline.DownloadService.access$900(r0, r1, r2)     // Catch: java.lang.IllegalArgumentException -> L24
                android.content.Context r3 = r3.context     // Catch: java.lang.IllegalArgumentException -> L24
                r3.startService(r0)     // Catch: java.lang.IllegalArgumentException -> L24
                return
            L24:
                java.lang.String r3 = "DownloadService"
                java.lang.String r0 = "Failed to restart DownloadService (process is idle)."
                com.google.android.exoplayer2.util.Log.w(r3, r0)
                return
        }

        private boolean serviceMayNeedRestart() {
                r0 = this;
                com.google.android.exoplayer2.offline.DownloadService r0 = r0.downloadService
                if (r0 == 0) goto Ld
                boolean r0 = com.google.android.exoplayer2.offline.DownloadService.access$800(r0)
                if (r0 == 0) goto Lb
                goto Ld
            Lb:
                r0 = 0
                return r0
            Ld:
                r0 = 1
                return r0
        }

        private void updateScheduler() {
                r3 = this;
                com.google.android.exoplayer2.scheduler.Scheduler r0 = r3.scheduler
                if (r0 != 0) goto L5
                goto L2a
            L5:
                com.google.android.exoplayer2.offline.DownloadManager r0 = r3.downloadManager
                boolean r0 = r0.isWaitingForRequirements()
                if (r0 == 0) goto L2b
                android.content.Context r0 = r3.context
                java.lang.String r0 = r0.getPackageName()
                com.google.android.exoplayer2.offline.DownloadManager r1 = r3.downloadManager
                com.google.android.exoplayer2.scheduler.Requirements r1 = r1.getRequirements()
                com.google.android.exoplayer2.scheduler.Scheduler r3 = r3.scheduler
                java.lang.String r2 = "com.google.android.exoplayer.downloadService.action.RESTART"
                boolean r3 = r3.schedule(r1, r0, r2)
                if (r3 != 0) goto L2a
                java.lang.String r3 = "DownloadService"
                java.lang.String r0 = "Scheduling downloads failed."
                com.google.android.exoplayer2.util.Log.e(r3, r0)
            L2a:
                return
            L2b:
                com.google.android.exoplayer2.scheduler.Scheduler r3 = r3.scheduler
                r3.cancel()
                return
        }

        public void attachService(com.google.android.exoplayer2.offline.DownloadService r3) {
                r2 = this;
                com.google.android.exoplayer2.offline.DownloadService r0 = r2.downloadService
                if (r0 != 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r2.downloadService = r3
                com.google.android.exoplayer2.offline.DownloadManager r0 = r2.downloadManager
                boolean r0 = r0.isInitialized()
                if (r0 == 0) goto L21
                android.os.Handler r0 = new android.os.Handler
                r0.<init>()
                com.google.android.exoplayer2.offline.e r1 = new com.google.android.exoplayer2.offline.e
                r1.<init>(r2, r3)
                r0.postAtFrontOfQueue(r1)
            L21:
                return
        }

        public void detachService(com.google.android.exoplayer2.offline.DownloadService r2) {
                r1 = this;
                com.google.android.exoplayer2.offline.DownloadService r0 = r1.downloadService
                if (r0 != r2) goto L6
                r2 = 1
                goto L7
            L6:
                r2 = 0
            L7:
                com.google.android.exoplayer2.util.Assertions.checkState(r2)
                r2 = 0
                r1.downloadService = r2
                com.google.android.exoplayer2.scheduler.Scheduler r2 = r1.scheduler
                if (r2 == 0) goto L1e
                com.google.android.exoplayer2.offline.DownloadManager r2 = r1.downloadManager
                boolean r2 = r2.isWaitingForRequirements()
                if (r2 != 0) goto L1e
                com.google.android.exoplayer2.scheduler.Scheduler r1 = r1.scheduler
                r1.cancel()
            L1e:
                return
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onDownloadChanged(com.google.android.exoplayer2.offline.DownloadManager r1, com.google.android.exoplayer2.offline.Download r2) {
                r0 = this;
                com.google.android.exoplayer2.offline.DownloadService r1 = r0.downloadService
                if (r1 == 0) goto L7
                com.google.android.exoplayer2.offline.DownloadService.access$400(r1, r2)
            L7:
                boolean r1 = r0.serviceMayNeedRestart()
                if (r1 == 0) goto L1f
                int r1 = r2.state
                boolean r1 = com.google.android.exoplayer2.offline.DownloadService.access$500(r1)
                if (r1 == 0) goto L1f
                java.lang.String r1 = "DownloadService"
                java.lang.String r2 = "DownloadService wasn't running. Restarting."
                com.google.android.exoplayer2.util.Log.w(r1, r2)
                r0.restartService()
            L1f:
                return
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onDownloadRemoved(com.google.android.exoplayer2.offline.DownloadManager r1, com.google.android.exoplayer2.offline.Download r2) {
                r0 = this;
                com.google.android.exoplayer2.offline.DownloadService r0 = r0.downloadService
                if (r0 == 0) goto L7
                com.google.android.exoplayer2.offline.DownloadService.access$600(r0, r2)
            L7:
                return
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public final void onIdle(com.google.android.exoplayer2.offline.DownloadManager r1) {
                r0 = this;
                com.google.android.exoplayer2.offline.DownloadService r0 = r0.downloadService
                if (r0 == 0) goto L7
                com.google.android.exoplayer2.offline.DownloadService.access$700(r0)
            L7:
                return
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onInitialized(com.google.android.exoplayer2.offline.DownloadManager r1) {
                r0 = this;
                com.google.android.exoplayer2.offline.DownloadService r0 = r0.downloadService
                if (r0 == 0) goto Lb
                java.util.List r1 = r1.getCurrentDownloads()
                com.google.android.exoplayer2.offline.DownloadService.access$300(r0, r1)
            Lb:
                return
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        public void onWaitingForRequirementsChanged(com.google.android.exoplayer2.offline.DownloadManager r2, boolean r3) {
                r1 = this;
                if (r3 != 0) goto L2a
                boolean r3 = r2.getDownloadsPaused()
                if (r3 != 0) goto L2a
                boolean r3 = r1.serviceMayNeedRestart()
                if (r3 == 0) goto L2a
                java.util.List r2 = r2.getCurrentDownloads()
                r3 = 0
            L13:
                int r0 = r2.size()
                if (r3 >= r0) goto L2a
                java.lang.Object r0 = r2.get(r3)
                com.google.android.exoplayer2.offline.Download r0 = (com.google.android.exoplayer2.offline.Download) r0
                int r0 = r0.state
                if (r0 != 0) goto L27
                r1.restartService()
                goto L2a
            L27:
                int r3 = r3 + 1
                goto L13
            L2a:
                r1.updateScheduler()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class ForegroundNotificationUpdater {
        private final android.os.Handler handler;
        private boolean notificationDisplayed;
        private final int notificationId;
        private boolean periodicUpdatesStarted;
        final /* synthetic */ com.google.android.exoplayer2.offline.DownloadService this$0;
        private final long updateInterval;

        public ForegroundNotificationUpdater(com.google.android.exoplayer2.offline.DownloadService r1, int r2, long r3) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.notificationId = r2
                r0.updateInterval = r3
                android.os.Handler r1 = new android.os.Handler
                android.os.Looper r2 = android.os.Looper.getMainLooper()
                r1.<init>(r2)
                r0.handler = r1
                return
        }

        public static /* synthetic */ void a(com.google.android.exoplayer2.offline.DownloadService.ForegroundNotificationUpdater r0) {
                r0.update()
                return
        }

        private void update() {
                r4 = this;
                com.google.android.exoplayer2.offline.DownloadService r0 = r4.this$0
                com.google.android.exoplayer2.offline.DownloadManager r0 = com.google.android.exoplayer2.offline.DownloadService.access$200(r0)
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                com.google.android.exoplayer2.offline.DownloadManager r0 = (com.google.android.exoplayer2.offline.DownloadManager) r0
                java.util.List r0 = r0.getCurrentDownloads()
                com.google.android.exoplayer2.offline.DownloadService r1 = r4.this$0
                int r2 = r4.notificationId
                android.app.Notification r0 = r1.getForegroundNotification(r0)
                r1.startForeground(r2, r0)
                r0 = 1
                r4.notificationDisplayed = r0
                boolean r0 = r4.periodicUpdatesStarted
                if (r0 == 0) goto L34
                android.os.Handler r0 = r4.handler
                r1 = 0
                r0.removeCallbacksAndMessages(r1)
                android.os.Handler r0 = r4.handler
                com.google.android.exoplayer2.offline.f r1 = new com.google.android.exoplayer2.offline.f
                r1.<init>(r4)
                long r2 = r4.updateInterval
                r0.postDelayed(r1, r2)
            L34:
                return
        }

        public void invalidate() {
                r1 = this;
                boolean r0 = r1.notificationDisplayed
                if (r0 == 0) goto L7
                r1.update()
            L7:
                return
        }

        public void showNotificationIfNotAlready() {
                r1 = this;
                boolean r0 = r1.notificationDisplayed
                if (r0 != 0) goto L7
                r1.update()
            L7:
                return
        }

        public void startPeriodicUpdates() {
                r1 = this;
                r0 = 1
                r1.periodicUpdatesStarted = r0
                r1.update()
                return
        }

        public void stopPeriodicUpdates() {
                r1 = this;
                r0 = 0
                r1.periodicUpdatesStarted = r0
                android.os.Handler r1 = r1.handler
                r0 = 0
                r1.removeCallbacksAndMessages(r0)
                return
        }
    }

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.android.exoplayer2.offline.DownloadService.downloadManagerHelpers = r0
            return
    }

    public DownloadService(int r3) {
            r2 = this;
            r0 = 1000(0x3e8, double:4.94E-321)
            r2.<init>(r3, r0)
            return
    }

    public DownloadService(int r8, long r9) {
            r7 = this;
            r5 = 0
            r6 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r4, r5, r6)
            return
    }

    @java.lang.Deprecated
    public DownloadService(int r8, long r9, java.lang.String r11, int r12) {
            r7 = this;
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r4, r5, r6)
            return
    }

    public DownloadService(int r2, long r3, java.lang.String r5, int r6, int r7) {
            r1 = this;
            r1.<init>()
            if (r2 != 0) goto L10
            r2 = 0
            r1.foregroundNotificationUpdater = r2
            r1.channelId = r2
            r2 = 0
            r1.channelNameResourceId = r2
            r1.channelDescriptionResourceId = r2
            return
        L10:
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r0 = new com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater
            r0.<init>(r1, r2, r3)
            r1.foregroundNotificationUpdater = r0
            r1.channelId = r5
            r1.channelNameResourceId = r6
            r1.channelDescriptionResourceId = r7
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.offline.DownloadManager access$200(com.google.android.exoplayer2.offline.DownloadService r0) {
            com.google.android.exoplayer2.offline.DownloadManager r0 = r0.downloadManager
            return r0
    }

    public static /* synthetic */ void access$300(com.google.android.exoplayer2.offline.DownloadService r0, java.util.List r1) {
            r0.notifyDownloads(r1)
            return
    }

    public static /* synthetic */ void access$400(com.google.android.exoplayer2.offline.DownloadService r0, com.google.android.exoplayer2.offline.Download r1) {
            r0.notifyDownloadChanged(r1)
            return
    }

    public static /* synthetic */ boolean access$500(int r0) {
            boolean r0 = needsStartedService(r0)
            return r0
    }

    public static /* synthetic */ void access$600(com.google.android.exoplayer2.offline.DownloadService r0, com.google.android.exoplayer2.offline.Download r1) {
            r0.notifyDownloadRemoved(r1)
            return
    }

    public static /* synthetic */ void access$700(com.google.android.exoplayer2.offline.DownloadService r0) {
            r0.stop()
            return
    }

    public static /* synthetic */ boolean access$800(com.google.android.exoplayer2.offline.DownloadService r0) {
            boolean r0 = r0.isStopped()
            return r0
    }

    public static /* synthetic */ android.content.Intent access$900(android.content.Context r0, java.lang.Class r1, java.lang.String r2) {
            android.content.Intent r0 = getIntent(r0, r1, r2)
            return r0
    }

    public static android.content.Intent buildAddDownloadIntent(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2, com.google.android.exoplayer2.offline.DownloadRequest r3, int r4, boolean r5) {
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD"
            android.content.Intent r1 = getIntent(r1, r2, r0, r5)
            java.lang.String r2 = "download_request"
            android.content.Intent r1 = r1.putExtra(r2, r3)
            java.lang.String r2 = "stop_reason"
            android.content.Intent r1 = r1.putExtra(r2, r4)
            return r1
    }

    public static android.content.Intent buildAddDownloadIntent(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2, com.google.android.exoplayer2.offline.DownloadRequest r3, boolean r4) {
            r0 = 0
            android.content.Intent r1 = buildAddDownloadIntent(r1, r2, r3, r0, r4)
            return r1
    }

    public static android.content.Intent buildPauseDownloadsIntent(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2, boolean r3) {
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS"
            android.content.Intent r1 = getIntent(r1, r2, r0, r3)
            return r1
    }

    public static android.content.Intent buildRemoveAllDownloadsIntent(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2, boolean r3) {
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS"
            android.content.Intent r1 = getIntent(r1, r2, r0, r3)
            return r1
    }

    public static android.content.Intent buildRemoveDownloadIntent(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2, java.lang.String r3, boolean r4) {
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD"
            android.content.Intent r1 = getIntent(r1, r2, r0, r4)
            java.lang.String r2 = "content_id"
            android.content.Intent r1 = r1.putExtra(r2, r3)
            return r1
    }

    public static android.content.Intent buildResumeDownloadsIntent(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2, boolean r3) {
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS"
            android.content.Intent r1 = getIntent(r1, r2, r0, r3)
            return r1
    }

    public static android.content.Intent buildSetRequirementsIntent(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2, com.google.android.exoplayer2.scheduler.Requirements r3, boolean r4) {
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS"
            android.content.Intent r1 = getIntent(r1, r2, r0, r4)
            java.lang.String r2 = "requirements"
            android.content.Intent r1 = r1.putExtra(r2, r3)
            return r1
    }

    public static android.content.Intent buildSetStopReasonIntent(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2, java.lang.String r3, int r4, boolean r5) {
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON"
            android.content.Intent r1 = getIntent(r1, r2, r0, r5)
            java.lang.String r2 = "content_id"
            android.content.Intent r1 = r1.putExtra(r2, r3)
            java.lang.String r2 = "stop_reason"
            android.content.Intent r1 = r1.putExtra(r2, r4)
            return r1
    }

    private static android.content.Intent getIntent(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2, java.lang.String r3) {
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r1, r2)
            android.content.Intent r1 = r0.setAction(r3)
            return r1
    }

    private static android.content.Intent getIntent(android.content.Context r0, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1, java.lang.String r2, boolean r3) {
            android.content.Intent r0 = getIntent(r0, r1, r2)
            java.lang.String r1 = "foreground"
            android.content.Intent r0 = r0.putExtra(r1, r3)
            return r0
    }

    private boolean isStopped() {
            r0 = this;
            boolean r0 = r0.isStopped
            return r0
    }

    private static boolean needsStartedService(int r1) {
            r0 = 2
            if (r1 == r0) goto Lc
            r0 = 5
            if (r1 == r0) goto Lc
            r0 = 7
            if (r1 != r0) goto La
            goto Lc
        La:
            r1 = 0
            return r1
        Lc:
            r1 = 1
            return r1
    }

    private void notifyDownloadChanged(com.google.android.exoplayer2.offline.Download r2) {
            r1 = this;
            r1.onDownloadChanged(r2)
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r0 = r1.foregroundNotificationUpdater
            if (r0 == 0) goto L1a
            int r2 = r2.state
            boolean r2 = needsStartedService(r2)
            if (r2 == 0) goto L15
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r1 = r1.foregroundNotificationUpdater
            r1.startPeriodicUpdates()
            return
        L15:
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r1 = r1.foregroundNotificationUpdater
            r1.invalidate()
        L1a:
            return
    }

    private void notifyDownloadRemoved(com.google.android.exoplayer2.offline.Download r1) {
            r0 = this;
            r0.onDownloadRemoved(r1)
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r0 = r0.foregroundNotificationUpdater
            if (r0 == 0) goto La
            r0.invalidate()
        La:
            return
    }

    private void notifyDownloads(java.util.List<com.google.android.exoplayer2.offline.Download> r3) {
            r2 = this;
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r0 = r2.foregroundNotificationUpdater
            if (r0 == 0) goto L22
            r0 = 0
        L5:
            int r1 = r3.size()
            if (r0 >= r1) goto L22
            java.lang.Object r1 = r3.get(r0)
            com.google.android.exoplayer2.offline.Download r1 = (com.google.android.exoplayer2.offline.Download) r1
            int r1 = r1.state
            boolean r1 = needsStartedService(r1)
            if (r1 == 0) goto L1f
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r2 = r2.foregroundNotificationUpdater
            r2.startPeriodicUpdates()
            return
        L1f:
            int r0 = r0 + 1
            goto L5
        L22:
            return
    }

    public static void sendAddDownload(android.content.Context r0, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1, com.google.android.exoplayer2.offline.DownloadRequest r2, int r3, boolean r4) {
            android.content.Intent r1 = buildAddDownloadIntent(r0, r1, r2, r3, r4)
            startService(r0, r1, r4)
            return
    }

    public static void sendAddDownload(android.content.Context r0, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1, com.google.android.exoplayer2.offline.DownloadRequest r2, boolean r3) {
            android.content.Intent r1 = buildAddDownloadIntent(r0, r1, r2, r3)
            startService(r0, r1, r3)
            return
    }

    public static void sendPauseDownloads(android.content.Context r0, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1, boolean r2) {
            android.content.Intent r1 = buildPauseDownloadsIntent(r0, r1, r2)
            startService(r0, r1, r2)
            return
    }

    public static void sendRemoveAllDownloads(android.content.Context r0, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1, boolean r2) {
            android.content.Intent r1 = buildRemoveAllDownloadsIntent(r0, r1, r2)
            startService(r0, r1, r2)
            return
    }

    public static void sendRemoveDownload(android.content.Context r0, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1, java.lang.String r2, boolean r3) {
            android.content.Intent r1 = buildRemoveDownloadIntent(r0, r1, r2, r3)
            startService(r0, r1, r3)
            return
    }

    public static void sendResumeDownloads(android.content.Context r0, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1, boolean r2) {
            android.content.Intent r1 = buildResumeDownloadsIntent(r0, r1, r2)
            startService(r0, r1, r2)
            return
    }

    public static void sendSetRequirements(android.content.Context r0, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1, com.google.android.exoplayer2.scheduler.Requirements r2, boolean r3) {
            android.content.Intent r1 = buildSetRequirementsIntent(r0, r1, r2, r3)
            startService(r0, r1, r3)
            return
    }

    public static void sendSetStopReason(android.content.Context r0, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r1, java.lang.String r2, int r3, boolean r4) {
            android.content.Intent r1 = buildSetStopReasonIntent(r0, r1, r2, r3, r4)
            startService(r0, r1, r4)
            return
    }

    public static void start(android.content.Context r1, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r2) {
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.INIT"
            android.content.Intent r2 = getIntent(r1, r2, r0)
            r1.startService(r2)
            return
    }

    public static void startForeground(android.content.Context r2, java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService> r3) {
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.INIT"
            r1 = 1
            android.content.Intent r3 = getIntent(r2, r3, r0, r1)
            com.google.android.exoplayer2.util.Util.startForegroundService(r2, r3)
            return
    }

    private static void startService(android.content.Context r0, android.content.Intent r1, boolean r2) {
            if (r2 == 0) goto L6
            com.google.android.exoplayer2.util.Util.startForegroundService(r0, r1)
            return
        L6:
            r0.startService(r1)
            return
    }

    private void stop() {
            r2 = this;
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r0 = r2.foregroundNotificationUpdater
            if (r0 == 0) goto L7
            r0.stopPeriodicUpdates()
        L7:
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 28
            if (r0 >= r1) goto L18
            boolean r0 = r2.taskRemoved
            if (r0 == 0) goto L18
            r2.stopSelf()
            r0 = 1
            r2.isStopped = r0
            return
        L18:
            boolean r0 = r2.isStopped
            int r1 = r2.lastStartId
            boolean r1 = r2.stopSelfResult(r1)
            r0 = r0 | r1
            r2.isStopped = r0
            return
    }

    public abstract com.google.android.exoplayer2.offline.DownloadManager getDownloadManager();

    public abstract android.app.Notification getForegroundNotification(java.util.List<com.google.android.exoplayer2.offline.Download> r1);

    public abstract com.google.android.exoplayer2.scheduler.Scheduler getScheduler();

    public final void invalidateForegroundNotification() {
            r1 = this;
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r0 = r1.foregroundNotificationUpdater
            if (r0 == 0) goto Lb
            boolean r1 = r1.isDestroyed
            if (r1 != 0) goto Lb
            r0.invalidate()
        Lb:
            return
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // android.app.Service
    public void onCreate() {
            r11 = this;
            java.lang.String r0 = r11.channelId
            if (r0 == 0) goto Lc
            int r1 = r11.channelNameResourceId
            int r2 = r11.channelDescriptionResourceId
            r3 = 2
            com.google.android.exoplayer2.util.NotificationUtil.createNotificationChannel(r11, r0, r1, r2, r3)
        Lc:
            java.lang.Class r9 = r11.getClass()
            java.util.HashMap<java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService>, com.google.android.exoplayer2.offline.DownloadService$DownloadManagerHelper> r0 = com.google.android.exoplayer2.offline.DownloadService.downloadManagerHelpers
            java.lang.Object r1 = r0.get(r9)
            com.google.android.exoplayer2.offline.DownloadService$DownloadManagerHelper r1 = (com.google.android.exoplayer2.offline.DownloadService.DownloadManagerHelper) r1
            if (r1 != 0) goto L47
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r1 = r11.foregroundNotificationUpdater
            if (r1 == 0) goto L21
            r1 = 1
        L1f:
            r7 = r1
            goto L23
        L21:
            r1 = 0
            goto L1f
        L23:
            if (r7 == 0) goto L2b
            com.google.android.exoplayer2.scheduler.Scheduler r1 = r11.getScheduler()
        L29:
            r8 = r1
            goto L2d
        L2b:
            r1 = 0
            goto L29
        L2d:
            com.google.android.exoplayer2.offline.DownloadManager r1 = r11.getDownloadManager()
            r11.downloadManager = r1
            r1.resumeDownloads()
            com.google.android.exoplayer2.offline.DownloadService$DownloadManagerHelper r4 = new com.google.android.exoplayer2.offline.DownloadService$DownloadManagerHelper
            android.content.Context r5 = r11.getApplicationContext()
            com.google.android.exoplayer2.offline.DownloadManager r6 = r11.downloadManager
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r0.put(r9, r4)
            r1 = r4
            goto L4d
        L47:
            com.google.android.exoplayer2.offline.DownloadManager r0 = com.google.android.exoplayer2.offline.DownloadService.DownloadManagerHelper.access$100(r1)
            r11.downloadManager = r0
        L4d:
            r1.attachService(r11)
            return
    }

    @Override // android.app.Service
    public void onDestroy() {
            r2 = this;
            r0 = 1
            r2.isDestroyed = r0
            java.util.HashMap<java.lang.Class<? extends com.google.android.exoplayer2.offline.DownloadService>, com.google.android.exoplayer2.offline.DownloadService$DownloadManagerHelper> r0 = com.google.android.exoplayer2.offline.DownloadService.downloadManagerHelpers
            java.lang.Class r1 = r2.getClass()
            java.lang.Object r0 = r0.get(r1)
            com.google.android.exoplayer2.offline.DownloadService$DownloadManagerHelper r0 = (com.google.android.exoplayer2.offline.DownloadService.DownloadManagerHelper) r0
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            com.google.android.exoplayer2.offline.DownloadService$DownloadManagerHelper r0 = (com.google.android.exoplayer2.offline.DownloadService.DownloadManagerHelper) r0
            r0.detachService(r2)
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r2 = r2.foregroundNotificationUpdater
            if (r2 == 0) goto L1f
            r2.stopPeriodicUpdates()
        L1f:
            return
    }

    @java.lang.Deprecated
    public void onDownloadChanged(com.google.android.exoplayer2.offline.Download r1) {
            r0 = this;
            return
    }

    @java.lang.Deprecated
    public void onDownloadRemoved(com.google.android.exoplayer2.offline.Download r1) {
            r0 = this;
            return
    }

    @Override // android.app.Service
    public int onStartCommand(android.content.Intent r10, int r11, int r12) {
            r9 = this;
            java.lang.String r11 = "com.google.android.exoplayer.downloadService.action.INIT"
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.RESTART"
            r9.lastStartId = r12
            r12 = 0
            r9.taskRemoved = r12
            r1 = 1
            if (r10 == 0) goto L2e
            java.lang.String r2 = r10.getAction()
            java.lang.String r3 = "content_id"
            java.lang.String r3 = r10.getStringExtra(r3)
            boolean r4 = r9.startedInForeground
            java.lang.String r5 = "foreground"
            boolean r5 = r10.getBooleanExtra(r5, r12)
            if (r5 != 0) goto L29
            boolean r5 = r0.equals(r2)
            if (r5 == 0) goto L27
            goto L29
        L27:
            r5 = r12
            goto L2a
        L29:
            r5 = r1
        L2a:
            r4 = r4 | r5
            r9.startedInForeground = r4
            goto L30
        L2e:
            r2 = 0
            r3 = r2
        L30:
            if (r2 != 0) goto L33
            r2 = r11
        L33:
            com.google.android.exoplayer2.offline.DownloadManager r4 = r9.downloadManager
            java.lang.Object r4 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            com.google.android.exoplayer2.offline.DownloadManager r4 = (com.google.android.exoplayer2.offline.DownloadManager) r4
            java.lang.String r5 = "stop_reason"
            java.lang.String r6 = "DownloadService"
            r7 = -1
            int r8 = r2.hashCode()
            switch(r8) {
                case -1931239035: goto La0;
                case -932047176: goto L95;
                case -871181424: goto L8c;
                case -650547439: goto L81;
                case -119057172: goto L76;
                case 191112771: goto L6b;
                case 671523141: goto L60;
                case 1015676687: goto L57;
                case 1547520644: goto L49;
                default: goto L47;
            }
        L47:
            goto Laa
        L49:
            java.lang.String r11 = "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD"
            boolean r11 = r2.equals(r11)
            if (r11 != 0) goto L53
            goto Laa
        L53:
            r7 = 8
            goto Laa
        L57:
            boolean r11 = r2.equals(r11)
            if (r11 != 0) goto L5e
            goto Laa
        L5e:
            r7 = 7
            goto Laa
        L60:
            java.lang.String r11 = "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON"
            boolean r11 = r2.equals(r11)
            if (r11 != 0) goto L69
            goto Laa
        L69:
            r7 = 6
            goto Laa
        L6b:
            java.lang.String r11 = "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS"
            boolean r11 = r2.equals(r11)
            if (r11 != 0) goto L74
            goto Laa
        L74:
            r7 = 5
            goto Laa
        L76:
            java.lang.String r11 = "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS"
            boolean r11 = r2.equals(r11)
            if (r11 != 0) goto L7f
            goto Laa
        L7f:
            r7 = 4
            goto Laa
        L81:
            java.lang.String r11 = "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS"
            boolean r11 = r2.equals(r11)
            if (r11 != 0) goto L8a
            goto Laa
        L8a:
            r7 = 3
            goto Laa
        L8c:
            boolean r11 = r2.equals(r0)
            if (r11 != 0) goto L93
            goto Laa
        L93:
            r7 = 2
            goto Laa
        L95:
            java.lang.String r11 = "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS"
            boolean r11 = r2.equals(r11)
            if (r11 != 0) goto L9e
            goto Laa
        L9e:
            r7 = r1
            goto Laa
        La0:
            java.lang.String r11 = "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD"
            boolean r11 = r2.equals(r11)
            if (r11 != 0) goto La9
            goto Laa
        La9:
            r7 = r12
        Laa:
            switch(r7) {
                case 0: goto Lf7;
                case 1: goto Lf3;
                case 2: goto L10e;
                case 3: goto Lef;
                case 4: goto Ldb;
                case 5: goto Ld7;
                case 6: goto Lc3;
                case 7: goto L10e;
                case 8: goto Lb7;
                default: goto Lad;
            }
        Lad:
            java.lang.String r10 = "Ignored unrecognized action: "
            java.lang.String r10 = r10.concat(r2)
            com.google.android.exoplayer2.util.Log.e(r6, r10)
            goto L10e
        Lb7:
            if (r3 != 0) goto Lbf
            java.lang.String r10 = "Ignored REMOVE_DOWNLOAD: Missing content_id extra"
            com.google.android.exoplayer2.util.Log.e(r6, r10)
            goto L10e
        Lbf:
            r4.removeDownload(r3)
            goto L10e
        Lc3:
            boolean r11 = r10.hasExtra(r5)
            if (r11 != 0) goto Lcf
            java.lang.String r10 = "Ignored SET_STOP_REASON: Missing stop_reason extra"
            com.google.android.exoplayer2.util.Log.e(r6, r10)
            goto L10e
        Lcf:
            int r10 = r10.getIntExtra(r5, r12)
            r4.setStopReason(r3, r10)
            goto L10e
        Ld7:
            r4.pauseDownloads()
            goto L10e
        Ldb:
            java.lang.String r11 = "requirements"
            android.os.Parcelable r10 = r10.getParcelableExtra(r11)
            com.google.android.exoplayer2.scheduler.Requirements r10 = (com.google.android.exoplayer2.scheduler.Requirements) r10
            if (r10 != 0) goto Leb
            java.lang.String r10 = "Ignored SET_REQUIREMENTS: Missing requirements extra"
            com.google.android.exoplayer2.util.Log.e(r6, r10)
            goto L10e
        Leb:
            r4.setRequirements(r10)
            goto L10e
        Lef:
            r4.removeAllDownloads()
            goto L10e
        Lf3:
            r4.resumeDownloads()
            goto L10e
        Lf7:
            java.lang.String r11 = "download_request"
            android.os.Parcelable r11 = r10.getParcelableExtra(r11)
            com.google.android.exoplayer2.offline.DownloadRequest r11 = (com.google.android.exoplayer2.offline.DownloadRequest) r11
            if (r11 != 0) goto L107
            java.lang.String r10 = "Ignored ADD_DOWNLOAD: Missing download_request extra"
            com.google.android.exoplayer2.util.Log.e(r6, r10)
            goto L10e
        L107:
            int r10 = r10.getIntExtra(r5, r12)
            r4.addDownload(r11, r10)
        L10e:
            int r10 = com.google.android.exoplayer2.util.Util.SDK_INT
            r11 = 26
            if (r10 < r11) goto L11f
            boolean r10 = r9.startedInForeground
            if (r10 == 0) goto L11f
            com.google.android.exoplayer2.offline.DownloadService$ForegroundNotificationUpdater r10 = r9.foregroundNotificationUpdater
            if (r10 == 0) goto L11f
            r10.showNotificationIfNotAlready()
        L11f:
            r9.isStopped = r12
            boolean r10 = r4.isIdle()
            if (r10 == 0) goto L12a
            r9.stop()
        L12a:
            return r1
    }

    @Override // android.app.Service
    public void onTaskRemoved(android.content.Intent r1) {
            r0 = this;
            r1 = 1
            r0.taskRemoved = r1
            return
    }
}
