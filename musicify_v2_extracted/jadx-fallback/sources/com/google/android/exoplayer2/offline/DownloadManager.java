package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DownloadManager {
    public static final int DEFAULT_MAX_PARALLEL_DOWNLOADS = 3;
    public static final int DEFAULT_MIN_RETRY_COUNT = 5;
    public static final com.google.android.exoplayer2.scheduler.Requirements DEFAULT_REQUIREMENTS = null;
    private static final int MSG_ADD_DOWNLOAD = 6;
    private static final int MSG_CONTENT_LENGTH_CHANGED = 10;
    private static final int MSG_DOWNLOAD_UPDATE = 2;
    private static final int MSG_INITIALIZE = 0;
    private static final int MSG_INITIALIZED = 0;
    private static final int MSG_PROCESSED = 1;
    private static final int MSG_RELEASE = 12;
    private static final int MSG_REMOVE_ALL_DOWNLOADS = 8;
    private static final int MSG_REMOVE_DOWNLOAD = 7;
    private static final int MSG_SET_DOWNLOADS_PAUSED = 1;
    private static final int MSG_SET_MAX_PARALLEL_DOWNLOADS = 4;
    private static final int MSG_SET_MIN_RETRY_COUNT = 5;
    private static final int MSG_SET_NOT_MET_REQUIREMENTS = 2;
    private static final int MSG_SET_STOP_REASON = 3;
    private static final int MSG_TASK_STOPPED = 9;
    private static final int MSG_UPDATE_PROGRESS = 11;
    private static final java.lang.String TAG = "DownloadManager";
    private int activeTaskCount;
    private final android.content.Context context;
    private final com.google.android.exoplayer2.offline.WritableDownloadIndex downloadIndex;
    private java.util.List<com.google.android.exoplayer2.offline.Download> downloads;
    private boolean downloadsPaused;
    private boolean initialized;
    private final com.google.android.exoplayer2.offline.DownloadManager.InternalHandler internalHandler;
    private final java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager.Listener> listeners;
    private final android.os.Handler mainHandler;
    private int maxParallelDownloads;
    private int minRetryCount;
    private int notMetRequirements;
    private int pendingMessages;
    private final com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener requirementsListener;
    private com.google.android.exoplayer2.scheduler.RequirementsWatcher requirementsWatcher;
    private boolean waitingForRequirements;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.offline.DownloadManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class DownloadUpdate {
        public final com.google.android.exoplayer2.offline.Download download;
        public final java.util.List<com.google.android.exoplayer2.offline.Download> downloads;
        public final boolean isRemove;

        public DownloadUpdate(com.google.android.exoplayer2.offline.Download r1, boolean r2, java.util.List<com.google.android.exoplayer2.offline.Download> r3) {
                r0 = this;
                r0.<init>()
                r0.download = r1
                r0.isRemove = r2
                r0.downloads = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class InternalHandler extends android.os.Handler {
        private static final int UPDATE_PROGRESS_INTERVAL_MS = 5000;
        private int activeDownloadTaskCount;
        private final java.util.HashMap<java.lang.String, com.google.android.exoplayer2.offline.DownloadManager.Task> activeTasks;
        private final com.google.android.exoplayer2.offline.WritableDownloadIndex downloadIndex;
        private final com.google.android.exoplayer2.offline.DownloaderFactory downloaderFactory;
        private final java.util.ArrayList<com.google.android.exoplayer2.offline.Download> downloads;
        private boolean downloadsPaused;
        private final android.os.Handler mainHandler;
        private int maxParallelDownloads;
        private int minRetryCount;
        private int notMetRequirements;
        public boolean released;
        private final android.os.HandlerThread thread;

        public InternalHandler(android.os.HandlerThread r2, com.google.android.exoplayer2.offline.WritableDownloadIndex r3, com.google.android.exoplayer2.offline.DownloaderFactory r4, android.os.Handler r5, int r6, int r7, boolean r8) {
                r1 = this;
                android.os.Looper r0 = r2.getLooper()
                r1.<init>(r0)
                r1.thread = r2
                r1.downloadIndex = r3
                r1.downloaderFactory = r4
                r1.mainHandler = r5
                r1.maxParallelDownloads = r6
                r1.minRetryCount = r7
                r1.downloadsPaused = r8
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.downloads = r2
                java.util.HashMap r2 = new java.util.HashMap
                r2.<init>()
                r1.activeTasks = r2
                return
        }

        public static /* synthetic */ int a(com.google.android.exoplayer2.offline.Download r0, com.google.android.exoplayer2.offline.Download r1) {
                int r0 = compareStartTimes(r0, r1)
                return r0
        }

        private void addDownload(com.google.android.exoplayer2.offline.DownloadRequest r14, int r15) {
                r13 = this;
                java.lang.String r0 = r14.f52530id
                r1 = 1
                com.google.android.exoplayer2.offline.Download r0 = r13.getDownload(r0, r1)
                long r5 = java.lang.System.currentTimeMillis()
                if (r0 == 0) goto L15
                com.google.android.exoplayer2.offline.Download r14 = com.google.android.exoplayer2.offline.DownloadManager.mergeRequest(r0, r14, r15, r5)
                r13.putDownload(r14)
                goto L29
            L15:
                com.google.android.exoplayer2.offline.Download r2 = new com.google.android.exoplayer2.offline.Download
                if (r15 == 0) goto L1b
            L19:
                r4 = r1
                goto L1d
            L1b:
                r1 = 0
                goto L19
            L1d:
                r9 = -1
                r12 = 0
                r7 = r5
                r3 = r14
                r11 = r15
                r2.<init>(r3, r4, r5, r7, r9, r11, r12)
                r13.putDownload(r2)
            L29:
                r13.syncTasks()
                return
        }

        private boolean canDownloadsRun() {
                r1 = this;
                boolean r0 = r1.downloadsPaused
                if (r0 != 0) goto La
                int r1 = r1.notMetRequirements
                if (r1 != 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        private static int compareStartTimes(com.google.android.exoplayer2.offline.Download r2, com.google.android.exoplayer2.offline.Download r3) {
                long r0 = r2.startTimeMs
                long r2 = r3.startTimeMs
                int r2 = com.google.android.exoplayer2.util.Util.compareLong(r0, r2)
                return r2
        }

        private static com.google.android.exoplayer2.offline.Download copyDownloadWithState(com.google.android.exoplayer2.offline.Download r12, int r13) {
                com.google.android.exoplayer2.offline.Download r0 = new com.google.android.exoplayer2.offline.Download
                com.google.android.exoplayer2.offline.DownloadRequest r1 = r12.request
                long r3 = r12.startTimeMs
                long r5 = java.lang.System.currentTimeMillis()
                long r7 = r12.contentLength
                r10 = 0
                com.google.android.exoplayer2.offline.DownloadProgress r11 = r12.progress
                r9 = 0
                r2 = r13
                r0.<init>(r1, r2, r3, r5, r7, r9, r10, r11)
                return r0
        }

        private com.google.android.exoplayer2.offline.Download getDownload(java.lang.String r3, boolean r4) {
                r2 = this;
                int r0 = r2.getDownloadIndex(r3)
                r1 = -1
                if (r0 == r1) goto L10
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r2 = r2.downloads
                java.lang.Object r2 = r2.get(r0)
                com.google.android.exoplayer2.offline.Download r2 = (com.google.android.exoplayer2.offline.Download) r2
                return r2
            L10:
                if (r4 == 0) goto L2d
                com.google.android.exoplayer2.offline.WritableDownloadIndex r2 = r2.downloadIndex     // Catch: java.io.IOException -> L19
                com.google.android.exoplayer2.offline.Download r2 = r2.getDownload(r3)     // Catch: java.io.IOException -> L19
                return r2
            L19:
                r2 = move-exception
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r0 = "Failed to load download: "
                r4.<init>(r0)
                r4.append(r3)
                java.lang.String r3 = r4.toString()
                java.lang.String r4 = "DownloadManager"
                com.google.android.exoplayer2.util.Log.e(r4, r3, r2)
            L2d:
                r2 = 0
                return r2
        }

        private int getDownloadIndex(java.lang.String r3) {
                r2 = this;
                r0 = 0
            L1:
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r2.downloads
                int r1 = r1.size()
                if (r0 >= r1) goto L1f
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r2.downloads
                java.lang.Object r1 = r1.get(r0)
                com.google.android.exoplayer2.offline.Download r1 = (com.google.android.exoplayer2.offline.Download) r1
                com.google.android.exoplayer2.offline.DownloadRequest r1 = r1.request
                java.lang.String r1 = r1.f52530id
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L1c
                return r0
            L1c:
                int r0 = r0 + 1
                goto L1
            L1f:
                r2 = -1
                return r2
        }

        private void initialize(int r7) {
                r6 = this;
                r6.notMetRequirements = r7
                r7 = 0
                r0 = 0
                com.google.android.exoplayer2.offline.WritableDownloadIndex r1 = r6.downloadIndex     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
                r1.setDownloadingStatesToQueued()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
                com.google.android.exoplayer2.offline.WritableDownloadIndex r1 = r6.downloadIndex     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
                r2 = 7
                r3 = 1
                r4 = 2
                r5 = 5
                int[] r2 = new int[]{r7, r3, r4, r5, r2}     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
                com.google.android.exoplayer2.offline.DownloadCursor r0 = r1.getDownloads(r2)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
            L17:
                boolean r1 = r0.moveToNext()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
                if (r1 == 0) goto L2b
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r6.downloads     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
                com.google.android.exoplayer2.offline.Download r2 = r0.getDownload()     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
                r1.add(r2)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L29
                goto L17
            L27:
                r6 = move-exception
                goto L50
            L29:
                r1 = move-exception
                goto L2f
            L2b:
                com.google.android.exoplayer2.util.Util.closeQuietly(r0)
                goto L3c
            L2f:
                java.lang.String r2 = "DownloadManager"
                java.lang.String r3 = "Failed to load index."
                com.google.android.exoplayer2.util.Log.e(r2, r3, r1)     // Catch: java.lang.Throwable -> L27
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r6.downloads     // Catch: java.lang.Throwable -> L27
                r1.clear()     // Catch: java.lang.Throwable -> L27
                goto L2b
            L3c:
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r6.downloads
                r0.<init>(r1)
                android.os.Handler r1 = r6.mainHandler
                android.os.Message r7 = r1.obtainMessage(r7, r0)
                r7.sendToTarget()
                r6.syncTasks()
                return
            L50:
                com.google.android.exoplayer2.util.Util.closeQuietly(r0)
                throw r6
        }

        private void onContentLengthChanged(com.google.android.exoplayer2.offline.DownloadManager.Task r14) {
                r13 = this;
                com.google.android.exoplayer2.offline.DownloadRequest r0 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$200(r14)
                java.lang.String r0 = r0.f52530id
                long r8 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$300(r14)
                r14 = 0
                com.google.android.exoplayer2.offline.Download r14 = r13.getDownload(r0, r14)
                java.lang.Object r14 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r14)
                com.google.android.exoplayer2.offline.Download r14 = (com.google.android.exoplayer2.offline.Download) r14
                long r0 = r14.contentLength
                int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r0 == 0) goto L3a
                r0 = -1
                int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
                if (r0 != 0) goto L22
                goto L3a
            L22:
                com.google.android.exoplayer2.offline.Download r1 = new com.google.android.exoplayer2.offline.Download
                com.google.android.exoplayer2.offline.DownloadRequest r2 = r14.request
                int r3 = r14.state
                long r4 = r14.startTimeMs
                long r6 = java.lang.System.currentTimeMillis()
                int r10 = r14.stopReason
                int r11 = r14.failureReason
                com.google.android.exoplayer2.offline.DownloadProgress r12 = r14.progress
                r1.<init>(r2, r3, r4, r6, r8, r10, r11, r12)
                r13.putDownload(r1)
            L3a:
                return
        }

        private void onDownloadTaskStopped(com.google.android.exoplayer2.offline.Download r15, java.lang.Throwable r16) {
                r14 = this;
                com.google.android.exoplayer2.offline.Download r1 = new com.google.android.exoplayer2.offline.Download
                com.google.android.exoplayer2.offline.DownloadRequest r2 = r15.request
                if (r16 != 0) goto L8
                r3 = 3
                goto L9
            L8:
                r3 = 4
            L9:
                long r4 = r15.startTimeMs
                long r6 = java.lang.System.currentTimeMillis()
                long r8 = r15.contentLength
                int r10 = r15.stopReason
                r13 = 0
                if (r16 != 0) goto L18
                r11 = r13
                goto L19
            L18:
                r11 = 1
            L19:
                com.google.android.exoplayer2.offline.DownloadProgress r12 = r15.progress
                r1.<init>(r2, r3, r4, r6, r8, r10, r11, r12)
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r0 = r14.downloads
                com.google.android.exoplayer2.offline.DownloadRequest r2 = r1.request
                java.lang.String r2 = r2.f52530id
                int r2 = r14.getDownloadIndex(r2)
                r0.remove(r2)
                com.google.android.exoplayer2.offline.WritableDownloadIndex r0 = r14.downloadIndex     // Catch: java.io.IOException -> L31
                r0.putDownload(r1)     // Catch: java.io.IOException -> L31
                goto L39
            L31:
                r0 = move-exception
                java.lang.String r2 = "DownloadManager"
                java.lang.String r3 = "Failed to update index."
                com.google.android.exoplayer2.util.Log.e(r2, r3, r0)
            L39:
                com.google.android.exoplayer2.offline.DownloadManager$DownloadUpdate r0 = new com.google.android.exoplayer2.offline.DownloadManager$DownloadUpdate
                java.util.ArrayList r2 = new java.util.ArrayList
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r3 = r14.downloads
                r2.<init>(r3)
                r0.<init>(r1, r13, r2)
                android.os.Handler r14 = r14.mainHandler
                r1 = 2
                android.os.Message r14 = r14.obtainMessage(r1, r0)
                r14.sendToTarget()
                return
        }

        private void onRemoveTaskStopped(com.google.android.exoplayer2.offline.Download r5) {
                r4 = this;
                int r0 = r5.state
                r1 = 7
                r2 = 1
                if (r0 != r1) goto L12
                int r0 = r5.stopReason
                if (r0 != 0) goto Lb
                r2 = 0
            Lb:
                r4.putDownloadWithState(r5, r2)
                r4.syncTasks()
                return
            L12:
                com.google.android.exoplayer2.offline.DownloadRequest r0 = r5.request
                java.lang.String r0 = r0.f52530id
                int r0 = r4.getDownloadIndex(r0)
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r4.downloads
                r1.remove(r0)
                com.google.android.exoplayer2.offline.WritableDownloadIndex r0 = r4.downloadIndex     // Catch: java.io.IOException -> L29
                com.google.android.exoplayer2.offline.DownloadRequest r1 = r5.request     // Catch: java.io.IOException -> L29
                java.lang.String r1 = r1.f52530id     // Catch: java.io.IOException -> L29
                r0.removeDownload(r1)     // Catch: java.io.IOException -> L29
                goto L30
            L29:
                java.lang.String r0 = "DownloadManager"
                java.lang.String r1 = "Failed to remove from database"
                com.google.android.exoplayer2.util.Log.e(r0, r1)
            L30:
                com.google.android.exoplayer2.offline.DownloadManager$DownloadUpdate r0 = new com.google.android.exoplayer2.offline.DownloadManager$DownloadUpdate
                java.util.ArrayList r1 = new java.util.ArrayList
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r3 = r4.downloads
                r1.<init>(r3)
                r0.<init>(r5, r2, r1)
                android.os.Handler r4 = r4.mainHandler
                r5 = 2
                android.os.Message r4 = r4.obtainMessage(r5, r0)
                r4.sendToTarget()
                return
        }

        private void onTaskStopped(com.google.android.exoplayer2.offline.DownloadManager.Task r6) {
                r5 = this;
                com.google.android.exoplayer2.offline.DownloadRequest r0 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$200(r6)
                java.lang.String r0 = r0.f52530id
                java.util.HashMap<java.lang.String, com.google.android.exoplayer2.offline.DownloadManager$Task> r1 = r5.activeTasks
                r1.remove(r0)
                boolean r1 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$000(r6)
                if (r1 != 0) goto L1e
                int r2 = r5.activeDownloadTaskCount
                int r2 = r2 + (-1)
                r5.activeDownloadTaskCount = r2
                if (r2 != 0) goto L1e
                r2 = 11
                r5.removeMessages(r2)
            L1e:
                boolean r2 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$400(r6)
                if (r2 == 0) goto L28
                r5.syncTasks()
                return
            L28:
                java.lang.Throwable r2 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$500(r6)
                if (r2 == 0) goto L4d
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "Task failed: "
                r3.<init>(r4)
                com.google.android.exoplayer2.offline.DownloadRequest r6 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$200(r6)
                r3.append(r6)
                java.lang.String r6 = ", "
                r3.append(r6)
                r3.append(r1)
                java.lang.String r6 = r3.toString()
                java.lang.String r3 = "DownloadManager"
                com.google.android.exoplayer2.util.Log.e(r3, r6, r2)
            L4d:
                r6 = 0
                com.google.android.exoplayer2.offline.Download r6 = r5.getDownload(r0, r6)
                java.lang.Object r6 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r6)
                com.google.android.exoplayer2.offline.Download r6 = (com.google.android.exoplayer2.offline.Download) r6
                int r0 = r6.state
                r3 = 2
                if (r0 == r3) goto L71
                r2 = 5
                if (r0 == r2) goto L6a
                r2 = 7
                if (r0 != r2) goto L64
                goto L6a
            L64:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                r5.<init>()
                throw r5
            L6a:
                com.google.android.exoplayer2.util.Assertions.checkState(r1)
                r5.onRemoveTaskStopped(r6)
                goto L79
            L71:
                r0 = r1 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r5.onDownloadTaskStopped(r6, r2)
            L79:
                r5.syncTasks()
                return
        }

        private com.google.android.exoplayer2.offline.Download putDownload(com.google.android.exoplayer2.offline.Download r9) {
                r8 = this;
                int r0 = r9.state
                r1 = 3
                r2 = 1
                r3 = 0
                if (r0 == r1) goto Lc
                r1 = 4
                if (r0 == r1) goto Lc
                r0 = r2
                goto Ld
            Lc:
                r0 = r3
            Ld:
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                com.google.android.exoplayer2.offline.DownloadRequest r0 = r9.request
                java.lang.String r0 = r0.f52530id
                int r0 = r8.getDownloadIndex(r0)
                r1 = -1
                if (r0 != r1) goto L2b
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r0 = r8.downloads
                r0.add(r9)
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r0 = r8.downloads
                com.google.android.exoplayer2.offline.d r1 = new com.google.android.exoplayer2.offline.d
                r1.<init>()
                java.util.Collections.sort(r0, r1)
                goto L4e
            L2b:
                long r4 = r9.startTimeMs
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r8.downloads
                java.lang.Object r1 = r1.get(r0)
                com.google.android.exoplayer2.offline.Download r1 = (com.google.android.exoplayer2.offline.Download) r1
                long r6 = r1.startTimeMs
                int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r1 == 0) goto L3c
                goto L3d
            L3c:
                r2 = r3
            L3d:
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r8.downloads
                r1.set(r0, r9)
                if (r2 == 0) goto L4e
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r0 = r8.downloads
                com.google.android.exoplayer2.offline.d r1 = new com.google.android.exoplayer2.offline.d
                r1.<init>()
                java.util.Collections.sort(r0, r1)
            L4e:
                com.google.android.exoplayer2.offline.WritableDownloadIndex r0 = r8.downloadIndex     // Catch: java.io.IOException -> L54
                r0.putDownload(r9)     // Catch: java.io.IOException -> L54
                goto L5c
            L54:
                r0 = move-exception
                java.lang.String r1 = "DownloadManager"
                java.lang.String r2 = "Failed to update index."
                com.google.android.exoplayer2.util.Log.e(r1, r2, r0)
            L5c:
                com.google.android.exoplayer2.offline.DownloadManager$DownloadUpdate r0 = new com.google.android.exoplayer2.offline.DownloadManager$DownloadUpdate
                java.util.ArrayList r1 = new java.util.ArrayList
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r2 = r8.downloads
                r1.<init>(r2)
                r0.<init>(r9, r3, r1)
                android.os.Handler r8 = r8.mainHandler
                r1 = 2
                android.os.Message r8 = r8.obtainMessage(r1, r0)
                r8.sendToTarget()
                return r9
        }

        private com.google.android.exoplayer2.offline.Download putDownloadWithState(com.google.android.exoplayer2.offline.Download r2, int r3) {
                r1 = this;
                r0 = 3
                if (r3 == r0) goto La
                r0 = 4
                if (r3 == r0) goto La
                r0 = 1
                if (r3 == r0) goto La
                goto Lb
            La:
                r0 = 0
            Lb:
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                com.google.android.exoplayer2.offline.Download r2 = copyDownloadWithState(r2, r3)
                com.google.android.exoplayer2.offline.Download r1 = r1.putDownload(r2)
                return r1
        }

        private void release() {
                r4 = this;
                java.util.HashMap<java.lang.String, com.google.android.exoplayer2.offline.DownloadManager$Task> r0 = r4.activeTasks
                java.util.Collection r0 = r0.values()
                java.util.Iterator r0 = r0.iterator()
            La:
                boolean r1 = r0.hasNext()
                r2 = 1
                if (r1 == 0) goto L1b
                java.lang.Object r1 = r0.next()
                com.google.android.exoplayer2.offline.DownloadManager$Task r1 = (com.google.android.exoplayer2.offline.DownloadManager.Task) r1
                r1.cancel(r2)
                goto La
            L1b:
                com.google.android.exoplayer2.offline.WritableDownloadIndex r0 = r4.downloadIndex     // Catch: java.io.IOException -> L21
                r0.setDownloadingStatesToQueued()     // Catch: java.io.IOException -> L21
                goto L29
            L21:
                r0 = move-exception
                java.lang.String r1 = "DownloadManager"
                java.lang.String r3 = "Failed to update index."
                com.google.android.exoplayer2.util.Log.e(r1, r3, r0)
            L29:
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r0 = r4.downloads
                r0.clear()
                android.os.HandlerThread r0 = r4.thread
                r0.quit()
                monitor-enter(r4)
                r4.released = r2     // Catch: java.lang.Throwable -> L3b
                r4.notifyAll()     // Catch: java.lang.Throwable -> L3b
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3b
                return
            L3b:
                r0 = move-exception
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3b
                throw r0
        }

        private void removeAllDownloads() {
                r7 = this;
                java.lang.String r0 = "DownloadManager"
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                com.google.android.exoplayer2.offline.WritableDownloadIndex r2 = r7.downloadIndex     // Catch: java.io.IOException -> L32
                r3 = 4
                r4 = 3
                int[] r3 = new int[]{r4, r3}     // Catch: java.io.IOException -> L32
                com.google.android.exoplayer2.offline.DownloadCursor r2 = r2.getDownloads(r3)     // Catch: java.io.IOException -> L32
            L13:
                boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L21
                if (r3 == 0) goto L23
                com.google.android.exoplayer2.offline.Download r3 = r2.getDownload()     // Catch: java.lang.Throwable -> L21
                r1.add(r3)     // Catch: java.lang.Throwable -> L21
                goto L13
            L21:
                r3 = move-exception
                goto L27
            L23:
                r2.close()     // Catch: java.io.IOException -> L32
                goto L37
            L27:
                if (r2 == 0) goto L31
                r2.close()     // Catch: java.lang.Throwable -> L2d
                goto L31
            L2d:
                r2 = move-exception
                r3.addSuppressed(r2)     // Catch: java.io.IOException -> L32
            L31:
                throw r3     // Catch: java.io.IOException -> L32
            L32:
                java.lang.String r2 = "Failed to load downloads."
                com.google.android.exoplayer2.util.Log.e(r0, r2)
            L37:
                r2 = 0
                r3 = r2
            L39:
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r4 = r7.downloads
                int r4 = r4.size()
                r5 = 5
                if (r3 >= r4) goto L54
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r4 = r7.downloads
                java.lang.Object r6 = r4.get(r3)
                com.google.android.exoplayer2.offline.Download r6 = (com.google.android.exoplayer2.offline.Download) r6
                com.google.android.exoplayer2.offline.Download r5 = copyDownloadWithState(r6, r5)
                r4.set(r3, r5)
                int r3 = r3 + 1
                goto L39
            L54:
                r3 = r2
            L55:
                int r4 = r1.size()
                if (r3 >= r4) goto L6d
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r4 = r7.downloads
                java.lang.Object r6 = r1.get(r3)
                com.google.android.exoplayer2.offline.Download r6 = (com.google.android.exoplayer2.offline.Download) r6
                com.google.android.exoplayer2.offline.Download r6 = copyDownloadWithState(r6, r5)
                r4.add(r6)
                int r3 = r3 + 1
                goto L55
            L6d:
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r7.downloads
                com.google.android.exoplayer2.offline.d r3 = new com.google.android.exoplayer2.offline.d
                r3.<init>()
                java.util.Collections.sort(r1, r3)
                com.google.android.exoplayer2.offline.WritableDownloadIndex r1 = r7.downloadIndex     // Catch: java.io.IOException -> L7d
                r1.setStatesToRemoving()     // Catch: java.io.IOException -> L7d
                goto L83
            L7d:
                r1 = move-exception
                java.lang.String r3 = "Failed to update index."
                com.google.android.exoplayer2.util.Log.e(r0, r3, r1)
            L83:
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r7.downloads
                r0.<init>(r1)
                r1 = r2
            L8b:
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r3 = r7.downloads
                int r3 = r3.size()
                if (r1 >= r3) goto Lad
                com.google.android.exoplayer2.offline.DownloadManager$DownloadUpdate r3 = new com.google.android.exoplayer2.offline.DownloadManager$DownloadUpdate
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r4 = r7.downloads
                java.lang.Object r4 = r4.get(r1)
                com.google.android.exoplayer2.offline.Download r4 = (com.google.android.exoplayer2.offline.Download) r4
                r3.<init>(r4, r2, r0)
                android.os.Handler r4 = r7.mainHandler
                r5 = 2
                android.os.Message r3 = r4.obtainMessage(r5, r3)
                r3.sendToTarget()
                int r1 = r1 + 1
                goto L8b
            Lad:
                r7.syncTasks()
                return
        }

        private void removeDownload(java.lang.String r2) {
                r1 = this;
                r0 = 1
                com.google.android.exoplayer2.offline.Download r0 = r1.getDownload(r2, r0)
                if (r0 != 0) goto L1b
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "Failed to remove nonexistent download: "
                r1.<init>(r0)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                java.lang.String r2 = "DownloadManager"
                com.google.android.exoplayer2.util.Log.e(r2, r1)
                return
            L1b:
                r2 = 5
                r1.putDownloadWithState(r0, r2)
                r1.syncTasks()
                return
        }

        private void setDownloadsPaused(boolean r1) {
                r0 = this;
                r0.downloadsPaused = r1
                r0.syncTasks()
                return
        }

        private void setMaxParallelDownloads(int r1) {
                r0 = this;
                r0.maxParallelDownloads = r1
                r0.syncTasks()
                return
        }

        private void setMinRetryCount(int r1) {
                r0 = this;
                r0.minRetryCount = r1
                return
        }

        private void setNotMetRequirements(int r1) {
                r0 = this;
                r0.notMetRequirements = r1
                r0.syncTasks()
                return
        }

        private void setStopReason(com.google.android.exoplayer2.offline.Download r14, int r15) {
                r13 = this;
                r9 = r15
                r1 = 1
                if (r9 != 0) goto Ld
                int r2 = r14.state
                if (r2 != r1) goto L36
                r1 = 0
                r13.putDownloadWithState(r14, r1)
                return
            Ld:
                int r2 = r14.stopReason
                if (r9 == r2) goto L36
                int r2 = r14.state
                if (r2 == 0) goto L18
                r3 = 2
                if (r2 != r3) goto L19
            L18:
                r2 = r1
            L19:
                com.google.android.exoplayer2.offline.Download r1 = new com.google.android.exoplayer2.offline.Download
                r3 = r1
                com.google.android.exoplayer2.offline.DownloadRequest r1 = r14.request
                r5 = r3
                long r3 = r14.startTimeMs
                r7 = r5
                long r5 = java.lang.System.currentTimeMillis()
                r10 = r7
                long r7 = r14.contentLength
                r11 = r10
                r10 = 0
                com.google.android.exoplayer2.offline.DownloadProgress r0 = r14.progress
                r12 = r11
                r11 = r0
                r0 = r12
                r0.<init>(r1, r2, r3, r5, r7, r9, r10, r11)
                r13.putDownload(r0)
            L36:
                return
        }

        private void setStopReason(java.lang.String r3, int r4) {
                r2 = this;
                java.lang.String r0 = "DownloadManager"
                r1 = 0
                if (r3 != 0) goto L28
            L5:
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r3 = r2.downloads
                int r3 = r3.size()
                if (r1 >= r3) goto L1b
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r3 = r2.downloads
                java.lang.Object r3 = r3.get(r1)
                com.google.android.exoplayer2.offline.Download r3 = (com.google.android.exoplayer2.offline.Download) r3
                r2.setStopReason(r3, r4)
                int r1 = r1 + 1
                goto L5
            L1b:
                com.google.android.exoplayer2.offline.WritableDownloadIndex r3 = r2.downloadIndex     // Catch: java.io.IOException -> L21
                r3.setStopReason(r4)     // Catch: java.io.IOException -> L21
                goto L42
            L21:
                r3 = move-exception
                java.lang.String r4 = "Failed to set manual stop reason"
                com.google.android.exoplayer2.util.Log.e(r0, r4, r3)
                goto L42
            L28:
                com.google.android.exoplayer2.offline.Download r1 = r2.getDownload(r3, r1)
                if (r1 == 0) goto L32
                r2.setStopReason(r1, r4)
                goto L42
            L32:
                com.google.android.exoplayer2.offline.WritableDownloadIndex r1 = r2.downloadIndex     // Catch: java.io.IOException -> L38
                r1.setStopReason(r3, r4)     // Catch: java.io.IOException -> L38
                goto L42
            L38:
                r4 = move-exception
                java.lang.String r1 = "Failed to set manual stop reason: "
                java.lang.String r3 = r1.concat(r3)
                com.google.android.exoplayer2.util.Log.e(r0, r3, r4)
            L42:
                r2.syncTasks()
                return
        }

        private void syncDownloadingDownload(com.google.android.exoplayer2.offline.DownloadManager.Task r2, com.google.android.exoplayer2.offline.Download r3, int r4) {
                r1 = this;
                boolean r0 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$000(r2)
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                boolean r0 = r1.canDownloadsRun()
                if (r0 == 0) goto L15
                int r0 = r1.maxParallelDownloads
                if (r4 < r0) goto L14
                goto L15
            L14:
                return
            L15:
                r4 = 0
                r1.putDownloadWithState(r3, r4)
                r2.cancel(r4)
                return
        }

        private com.google.android.exoplayer2.offline.DownloadManager.Task syncQueuedDownload(com.google.android.exoplayer2.offline.DownloadManager.Task r10, com.google.android.exoplayer2.offline.Download r11) {
                r9 = this;
                if (r10 == 0) goto L10
                boolean r9 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$000(r10)
                r9 = r9 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r9)
                r9 = 0
                r10.cancel(r9)
                return r10
            L10:
                boolean r10 = r9.canDownloadsRun()
                if (r10 == 0) goto L54
                int r10 = r9.activeDownloadTaskCount
                int r0 = r9.maxParallelDownloads
                if (r10 < r0) goto L1d
                goto L54
            L1d:
                r10 = 2
                com.google.android.exoplayer2.offline.Download r10 = r9.putDownloadWithState(r11, r10)
                com.google.android.exoplayer2.offline.DownloaderFactory r11 = r9.downloaderFactory
                com.google.android.exoplayer2.offline.DownloadRequest r0 = r10.request
                com.google.android.exoplayer2.offline.Downloader r3 = r11.createDownloader(r0)
                com.google.android.exoplayer2.offline.DownloadManager$Task r1 = new com.google.android.exoplayer2.offline.DownloadManager$Task
                com.google.android.exoplayer2.offline.DownloadRequest r2 = r10.request
                com.google.android.exoplayer2.offline.DownloadProgress r4 = r10.progress
                int r6 = r9.minRetryCount
                r8 = 0
                r5 = 0
                r7 = r9
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                java.util.HashMap<java.lang.String, com.google.android.exoplayer2.offline.DownloadManager$Task> r9 = r7.activeTasks
                com.google.android.exoplayer2.offline.DownloadRequest r10 = r10.request
                java.lang.String r10 = r10.f52530id
                r9.put(r10, r1)
                int r9 = r7.activeDownloadTaskCount
                int r10 = r9 + 1
                r7.activeDownloadTaskCount = r10
                if (r9 != 0) goto L50
                r9 = 11
                r10 = 5000(0x1388, double:2.4703E-320)
                r7.sendEmptyMessageDelayed(r9, r10)
            L50:
                r1.start()
                return r1
            L54:
                r9 = 0
                return r9
        }

        private void syncRemovingDownload(com.google.android.exoplayer2.offline.DownloadManager.Task r10, com.google.android.exoplayer2.offline.Download r11) {
                r9 = this;
                if (r10 == 0) goto Ld
                boolean r9 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$000(r10)
                if (r9 != 0) goto Lc
                r9 = 0
                r10.cancel(r9)
            Lc:
                return
            Ld:
                com.google.android.exoplayer2.offline.DownloaderFactory r10 = r9.downloaderFactory
                com.google.android.exoplayer2.offline.DownloadRequest r0 = r11.request
                com.google.android.exoplayer2.offline.Downloader r3 = r10.createDownloader(r0)
                com.google.android.exoplayer2.offline.DownloadManager$Task r1 = new com.google.android.exoplayer2.offline.DownloadManager$Task
                com.google.android.exoplayer2.offline.DownloadRequest r2 = r11.request
                com.google.android.exoplayer2.offline.DownloadProgress r4 = r11.progress
                int r6 = r9.minRetryCount
                r8 = 0
                r5 = 1
                r7 = r9
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                java.util.HashMap<java.lang.String, com.google.android.exoplayer2.offline.DownloadManager$Task> r9 = r7.activeTasks
                com.google.android.exoplayer2.offline.DownloadRequest r10 = r11.request
                java.lang.String r10 = r10.f52530id
                r9.put(r10, r1)
                r1.start()
                return
        }

        private void syncStoppedDownload(com.google.android.exoplayer2.offline.DownloadManager.Task r1) {
                r0 = this;
                if (r1 == 0) goto Lf
                boolean r0 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$000(r1)
                r0 = r0 ^ 1
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                r0 = 0
                r1.cancel(r0)
            Lf:
                return
        }

        private void syncTasks() {
                r6 = this;
                r0 = 0
                r1 = r0
            L2:
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r2 = r6.downloads
                int r2 = r2.size()
                if (r0 >= r2) goto L55
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r2 = r6.downloads
                java.lang.Object r2 = r2.get(r0)
                com.google.android.exoplayer2.offline.Download r2 = (com.google.android.exoplayer2.offline.Download) r2
                java.util.HashMap<java.lang.String, com.google.android.exoplayer2.offline.DownloadManager$Task> r3 = r6.activeTasks
                com.google.android.exoplayer2.offline.DownloadRequest r4 = r2.request
                java.lang.String r4 = r4.f52530id
                java.lang.Object r3 = r3.get(r4)
                com.google.android.exoplayer2.offline.DownloadManager$Task r3 = (com.google.android.exoplayer2.offline.DownloadManager.Task) r3
                int r4 = r2.state
                if (r4 == 0) goto L44
                r5 = 1
                if (r4 == r5) goto L40
                r5 = 2
                if (r4 == r5) goto L39
                r5 = 5
                if (r4 == r5) goto L35
                r5 = 7
                if (r4 != r5) goto L2f
                goto L35
            L2f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                r6.<init>()
                throw r6
            L35:
                r6.syncRemovingDownload(r3, r2)
                goto L48
            L39:
                com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
                r6.syncDownloadingDownload(r3, r2, r1)
                goto L48
            L40:
                r6.syncStoppedDownload(r3)
                goto L48
            L44:
                com.google.android.exoplayer2.offline.DownloadManager$Task r3 = r6.syncQueuedDownload(r3, r2)
            L48:
                if (r3 == 0) goto L52
                boolean r2 = com.google.android.exoplayer2.offline.DownloadManager.Task.access$000(r3)
                if (r2 != 0) goto L52
                int r1 = r1 + 1
            L52:
                int r0 = r0 + 1
                goto L2
            L55:
                return
        }

        private void updateProgress() {
                r4 = this;
                r0 = 0
            L1:
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r4.downloads
                int r1 = r1.size()
                if (r0 >= r1) goto L27
                java.util.ArrayList<com.google.android.exoplayer2.offline.Download> r1 = r4.downloads
                java.lang.Object r1 = r1.get(r0)
                com.google.android.exoplayer2.offline.Download r1 = (com.google.android.exoplayer2.offline.Download) r1
                int r2 = r1.state
                r3 = 2
                if (r2 != r3) goto L24
                com.google.android.exoplayer2.offline.WritableDownloadIndex r2 = r4.downloadIndex     // Catch: java.io.IOException -> L1c
                r2.putDownload(r1)     // Catch: java.io.IOException -> L1c
                goto L24
            L1c:
                r1 = move-exception
                java.lang.String r2 = "DownloadManager"
                java.lang.String r3 = "Failed to update index."
                com.google.android.exoplayer2.util.Log.e(r2, r3, r1)
            L24:
                int r0 = r0 + 1
                goto L1
            L27:
                r0 = 11
                r1 = 5000(0x1388, double:2.4703E-320)
                r4.sendEmptyMessageDelayed(r0, r1)
                return
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message r4) {
                r3 = this;
                int r0 = r4.what
                r1 = 0
                r2 = 1
                switch(r0) {
                    case 0: goto L60;
                    case 1: goto L57;
                    case 2: goto L51;
                    case 3: goto L47;
                    case 4: goto L41;
                    case 5: goto L3b;
                    case 6: goto L31;
                    case 7: goto L29;
                    case 8: goto L25;
                    case 9: goto L1d;
                    case 10: goto L15;
                    case 11: goto L11;
                    case 12: goto Ld;
                    default: goto L7;
                }
            L7:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                r3.<init>()
                throw r3
            Ld:
                r3.release()
                return
            L11:
                r3.updateProgress()
                return
            L15:
                java.lang.Object r4 = r4.obj
                com.google.android.exoplayer2.offline.DownloadManager$Task r4 = (com.google.android.exoplayer2.offline.DownloadManager.Task) r4
                r3.onContentLengthChanged(r4)
                return
            L1d:
                java.lang.Object r4 = r4.obj
                com.google.android.exoplayer2.offline.DownloadManager$Task r4 = (com.google.android.exoplayer2.offline.DownloadManager.Task) r4
                r3.onTaskStopped(r4)
                goto L66
            L25:
                r3.removeAllDownloads()
                goto L65
            L29:
                java.lang.Object r4 = r4.obj
                java.lang.String r4 = (java.lang.String) r4
                r3.removeDownload(r4)
                goto L65
            L31:
                java.lang.Object r0 = r4.obj
                com.google.android.exoplayer2.offline.DownloadRequest r0 = (com.google.android.exoplayer2.offline.DownloadRequest) r0
                int r4 = r4.arg1
                r3.addDownload(r0, r4)
                goto L65
            L3b:
                int r4 = r4.arg1
                r3.setMinRetryCount(r4)
                goto L65
            L41:
                int r4 = r4.arg1
                r3.setMaxParallelDownloads(r4)
                goto L65
            L47:
                java.lang.Object r0 = r4.obj
                java.lang.String r0 = (java.lang.String) r0
                int r4 = r4.arg1
                r3.setStopReason(r0, r4)
                goto L65
            L51:
                int r4 = r4.arg1
                r3.setNotMetRequirements(r4)
                goto L65
            L57:
                int r4 = r4.arg1
                if (r4 == 0) goto L5c
                r1 = r2
            L5c:
                r3.setDownloadsPaused(r1)
                goto L65
            L60:
                int r4 = r4.arg1
                r3.initialize(r4)
            L65:
                r1 = r2
            L66:
                android.os.Handler r4 = r3.mainHandler
                java.util.HashMap<java.lang.String, com.google.android.exoplayer2.offline.DownloadManager$Task> r3 = r3.activeTasks
                int r3 = r3.size()
                android.os.Message r3 = r4.obtainMessage(r2, r1, r3)
                r3.sendToTarget()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        default void onDownloadChanged(com.google.android.exoplayer2.offline.DownloadManager r1, com.google.android.exoplayer2.offline.Download r2) {
                r0 = this;
                return
        }

        default void onDownloadRemoved(com.google.android.exoplayer2.offline.DownloadManager r1, com.google.android.exoplayer2.offline.Download r2) {
                r0 = this;
                return
        }

        default void onDownloadsPausedChanged(com.google.android.exoplayer2.offline.DownloadManager r1, boolean r2) {
                r0 = this;
                return
        }

        default void onIdle(com.google.android.exoplayer2.offline.DownloadManager r1) {
                r0 = this;
                return
        }

        default void onInitialized(com.google.android.exoplayer2.offline.DownloadManager r1) {
                r0 = this;
                return
        }

        default void onRequirementsStateChanged(com.google.android.exoplayer2.offline.DownloadManager r1, com.google.android.exoplayer2.scheduler.Requirements r2, int r3) {
                r0 = this;
                return
        }

        default void onWaitingForRequirementsChanged(com.google.android.exoplayer2.offline.DownloadManager r1, boolean r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Task extends java.lang.Thread implements com.google.android.exoplayer2.offline.Downloader.ProgressListener {
        private long contentLength;
        private final com.google.android.exoplayer2.offline.DownloadProgress downloadProgress;
        private final com.google.android.exoplayer2.offline.Downloader downloader;
        private java.lang.Throwable finalError;
        private volatile com.google.android.exoplayer2.offline.DownloadManager.InternalHandler internalHandler;
        private volatile boolean isCanceled;
        private final boolean isRemove;
        private final int minRetryCount;
        private final com.google.android.exoplayer2.offline.DownloadRequest request;

        private Task(com.google.android.exoplayer2.offline.DownloadRequest r1, com.google.android.exoplayer2.offline.Downloader r2, com.google.android.exoplayer2.offline.DownloadProgress r3, boolean r4, int r5, com.google.android.exoplayer2.offline.DownloadManager.InternalHandler r6) {
                r0 = this;
                r0.<init>()
                r0.request = r1
                r0.downloader = r2
                r0.downloadProgress = r3
                r0.isRemove = r4
                r0.minRetryCount = r5
                r0.internalHandler = r6
                r1 = -1
                r0.contentLength = r1
                return
        }

        public /* synthetic */ Task(com.google.android.exoplayer2.offline.DownloadRequest r1, com.google.android.exoplayer2.offline.Downloader r2, com.google.android.exoplayer2.offline.DownloadProgress r3, boolean r4, int r5, com.google.android.exoplayer2.offline.DownloadManager.InternalHandler r6, com.google.android.exoplayer2.offline.DownloadManager.AnonymousClass1 r7) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }

        public static /* synthetic */ boolean access$000(com.google.android.exoplayer2.offline.DownloadManager.Task r0) {
                boolean r0 = r0.isRemove
                return r0
        }

        public static /* synthetic */ com.google.android.exoplayer2.offline.DownloadRequest access$200(com.google.android.exoplayer2.offline.DownloadManager.Task r0) {
                com.google.android.exoplayer2.offline.DownloadRequest r0 = r0.request
                return r0
        }

        public static /* synthetic */ long access$300(com.google.android.exoplayer2.offline.DownloadManager.Task r2) {
                long r0 = r2.contentLength
                return r0
        }

        public static /* synthetic */ boolean access$400(com.google.android.exoplayer2.offline.DownloadManager.Task r0) {
                boolean r0 = r0.isCanceled
                return r0
        }

        public static /* synthetic */ java.lang.Throwable access$500(com.google.android.exoplayer2.offline.DownloadManager.Task r0) {
                java.lang.Throwable r0 = r0.finalError
                return r0
        }

        private static int getRetryDelayMillis(int r1) {
                int r1 = r1 + (-1)
                int r1 = r1 * 1000
                r0 = 5000(0x1388, float:7.006E-42)
                int r1 = java.lang.Math.min(r1, r0)
                return r1
        }

        public void cancel(boolean r1) {
                r0 = this;
                if (r1 == 0) goto L5
                r1 = 0
                r0.internalHandler = r1
            L5:
                boolean r1 = r0.isCanceled
                if (r1 != 0) goto L14
                r1 = 1
                r0.isCanceled = r1
                com.google.android.exoplayer2.offline.Downloader r1 = r0.downloader
                r1.cancel()
                r0.interrupt()
            L14:
                return
        }

        @Override // com.google.android.exoplayer2.offline.Downloader.ProgressListener
        public void onProgress(long r2, long r4, float r6) {
                r1 = this;
                com.google.android.exoplayer2.offline.DownloadProgress r0 = r1.downloadProgress
                r0.bytesDownloaded = r4
                r0.percentDownloaded = r6
                long r4 = r1.contentLength
                int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r4 == 0) goto L1b
                r1.contentLength = r2
                com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r2 = r1.internalHandler
                if (r2 == 0) goto L1b
                r3 = 10
                android.os.Message r1 = r2.obtainMessage(r3, r1)
                r1.sendToTarget()
            L1b:
                return
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
                r8 = this;
                boolean r0 = r8.isRemove     // Catch: java.lang.Throwable -> La
                if (r0 == 0) goto Lc
                com.google.android.exoplayer2.offline.Downloader r0 = r8.downloader     // Catch: java.lang.Throwable -> La
                r0.remove()     // Catch: java.lang.Throwable -> La
                goto L3b
            La:
                r0 = move-exception
                goto L39
            Lc:
                r0 = 0
                r1 = -1
                r3 = r0
            L10:
                boolean r4 = r8.isCanceled     // Catch: java.lang.Throwable -> La
                if (r4 != 0) goto L3b
                com.google.android.exoplayer2.offline.Downloader r4 = r8.downloader     // Catch: java.lang.Throwable -> La java.io.IOException -> L1a
                r4.download(r8)     // Catch: java.lang.Throwable -> La java.io.IOException -> L1a
                goto L3b
            L1a:
                r4 = move-exception
                boolean r5 = r8.isCanceled     // Catch: java.lang.Throwable -> La
                if (r5 != 0) goto L10
                com.google.android.exoplayer2.offline.DownloadProgress r5 = r8.downloadProgress     // Catch: java.lang.Throwable -> La
                long r5 = r5.bytesDownloaded     // Catch: java.lang.Throwable -> La
                int r7 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r7 == 0) goto L29
                r3 = r0
                r1 = r5
            L29:
                int r3 = r3 + 1
                int r5 = r8.minRetryCount     // Catch: java.lang.Throwable -> La
                if (r3 > r5) goto L38
                int r4 = getRetryDelayMillis(r3)     // Catch: java.lang.Throwable -> La
                long r4 = (long) r4     // Catch: java.lang.Throwable -> La
                java.lang.Thread.sleep(r4)     // Catch: java.lang.Throwable -> La
                goto L10
            L38:
                throw r4     // Catch: java.lang.Throwable -> La
            L39:
                r8.finalError = r0
            L3b:
                com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r0 = r8.internalHandler
                if (r0 == 0) goto L48
                r1 = 9
                android.os.Message r8 = r0.obtainMessage(r1, r8)
                r8.sendToTarget()
            L48:
                return
        }
    }

    static {
            com.google.android.exoplayer2.scheduler.Requirements r0 = new com.google.android.exoplayer2.scheduler.Requirements
            r1 = 1
            r0.<init>(r1)
            com.google.android.exoplayer2.offline.DownloadManager.DEFAULT_REQUIREMENTS = r0
            return
    }

    public DownloadManager(android.content.Context r3, com.google.android.exoplayer2.database.DatabaseProvider r4, com.google.android.exoplayer2.upstream.cache.Cache r5, com.google.android.exoplayer2.upstream.DataSource.Factory r6) {
            r2 = this;
            com.google.android.exoplayer2.offline.DefaultDownloadIndex r0 = new com.google.android.exoplayer2.offline.DefaultDownloadIndex
            r0.<init>(r4)
            com.google.android.exoplayer2.offline.DefaultDownloaderFactory r4 = new com.google.android.exoplayer2.offline.DefaultDownloaderFactory
            com.google.android.exoplayer2.offline.DownloaderConstructorHelper r1 = new com.google.android.exoplayer2.offline.DownloaderConstructorHelper
            r1.<init>(r5, r6)
            r4.<init>(r1)
            r2.<init>(r3, r0, r4)
            return
    }

    public DownloadManager(android.content.Context r11, com.google.android.exoplayer2.offline.WritableDownloadIndex r12, com.google.android.exoplayer2.offline.DownloaderFactory r13) {
            r10 = this;
            r10.<init>()
            android.content.Context r0 = r11.getApplicationContext()
            r10.context = r0
            r10.downloadIndex = r12
            r0 = 3
            r10.maxParallelDownloads = r0
            r0 = 5
            r10.minRetryCount = r0
            r0 = 1
            r10.downloadsPaused = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r10.downloads = r1
            java.util.concurrent.CopyOnWriteArraySet r1 = new java.util.concurrent.CopyOnWriteArraySet
            r1.<init>()
            r10.listeners = r1
            com.google.android.exoplayer2.offline.c r1 = new com.google.android.exoplayer2.offline.c
            r1.<init>(r10)
            android.os.Handler r6 = com.google.android.exoplayer2.util.Util.createHandler(r1)
            r10.mainHandler = r6
            android.os.HandlerThread r3 = new android.os.HandlerThread
            java.lang.String r1 = "DownloadManager file i/o"
            r3.<init>(r1)
            r3.start()
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r2 = new com.google.android.exoplayer2.offline.DownloadManager$InternalHandler
            int r7 = r10.maxParallelDownloads
            int r8 = r10.minRetryCount
            boolean r9 = r10.downloadsPaused
            r4 = r12
            r5 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10.internalHandler = r2
            J4.L r12 = new J4.L
            r12.<init>(r10)
            r10.requirementsListener = r12
            com.google.android.exoplayer2.scheduler.RequirementsWatcher r13 = new com.google.android.exoplayer2.scheduler.RequirementsWatcher
            com.google.android.exoplayer2.scheduler.Requirements r1 = com.google.android.exoplayer2.offline.DownloadManager.DEFAULT_REQUIREMENTS
            r13.<init>(r11, r12, r1)
            r10.requirementsWatcher = r13
            int r11 = r13.start()
            r10.notMetRequirements = r11
            r10.pendingMessages = r0
            r10 = 0
            android.os.Message r10 = r2.obtainMessage(r10, r11, r10)
            r10.sendToTarget()
            return
    }

    public static /* synthetic */ boolean a(com.google.android.exoplayer2.offline.DownloadManager r0, android.os.Message r1) {
            boolean r0 = r0.handleMainMessage(r1)
            return r0
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.offline.DownloadManager r0, com.google.android.exoplayer2.scheduler.RequirementsWatcher r1, int r2) {
            r0.onRequirementsStateChanged(r1, r2)
            return
    }

    private boolean handleMainMessage(android.os.Message r4) {
            r3 = this;
            int r0 = r4.what
            r1 = 1
            if (r0 == 0) goto L20
            if (r0 == r1) goto L18
            r2 = 2
            if (r0 != r2) goto L12
            java.lang.Object r4 = r4.obj
            com.google.android.exoplayer2.offline.DownloadManager$DownloadUpdate r4 = (com.google.android.exoplayer2.offline.DownloadManager.DownloadUpdate) r4
            r3.onDownloadUpdate(r4)
            goto L27
        L12:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        L18:
            int r0 = r4.arg1
            int r4 = r4.arg2
            r3.onMessageProcessed(r0, r4)
            goto L27
        L20:
            java.lang.Object r4 = r4.obj
            java.util.List r4 = (java.util.List) r4
            r3.onInitialized(r4)
        L27:
            return r1
    }

    public static com.google.android.exoplayer2.offline.Download mergeRequest(com.google.android.exoplayer2.offline.Download r16, com.google.android.exoplayer2.offline.DownloadRequest r17, int r18, long r19) {
            r0 = r16
            int r1 = r0.state
            r2 = 5
            if (r1 == r2) goto L12
            boolean r3 = r0.isTerminalState()
            if (r3 == 0) goto Le
            goto L12
        Le:
            long r3 = r0.startTimeMs
            r8 = r3
            goto L14
        L12:
            r8 = r19
        L14:
            r3 = 7
            if (r1 == r2) goto L1d
            if (r1 != r3) goto L1a
            goto L1d
        L1a:
            if (r18 == 0) goto L1f
            r3 = 1
        L1d:
            r7 = r3
            goto L21
        L1f:
            r3 = 0
            goto L1d
        L21:
            com.google.android.exoplayer2.offline.Download r5 = new com.google.android.exoplayer2.offline.Download
            com.google.android.exoplayer2.offline.DownloadRequest r0 = r0.request
            r1 = r17
            com.google.android.exoplayer2.offline.DownloadRequest r6 = r0.copyWithMergedRequest(r1)
            r12 = -1
            r15 = 0
            r14 = r18
            r10 = r19
            r5.<init>(r6, r7, r8, r10, r12, r14, r15)
            return r5
    }

    private void notifyWaitingForRequirementsChanged() {
            r3 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager$Listener> r0 = r3.listeners
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L18
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.offline.DownloadManager$Listener r1 = (com.google.android.exoplayer2.offline.DownloadManager.Listener) r1
            boolean r2 = r3.waitingForRequirements
            r1.onWaitingForRequirementsChanged(r3, r2)
            goto L6
        L18:
            return
    }

    private void onDownloadUpdate(com.google.android.exoplayer2.offline.DownloadManager.DownloadUpdate r4) {
            r3 = this;
            java.util.List<com.google.android.exoplayer2.offline.Download> r0 = r4.downloads
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            r3.downloads = r0
            com.google.android.exoplayer2.offline.Download r0 = r4.download
            boolean r1 = r3.updateWaitingForRequirements()
            boolean r4 = r4.isRemove
            if (r4 == 0) goto L28
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager$Listener> r4 = r3.listeners
            java.util.Iterator r4 = r4.iterator()
        L18:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r4.next()
            com.google.android.exoplayer2.offline.DownloadManager$Listener r2 = (com.google.android.exoplayer2.offline.DownloadManager.Listener) r2
            r2.onDownloadRemoved(r3, r0)
            goto L18
        L28:
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager$Listener> r4 = r3.listeners
            java.util.Iterator r4 = r4.iterator()
        L2e:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r4.next()
            com.google.android.exoplayer2.offline.DownloadManager$Listener r2 = (com.google.android.exoplayer2.offline.DownloadManager.Listener) r2
            r2.onDownloadChanged(r3, r0)
            goto L2e
        L3e:
            if (r1 == 0) goto L43
            r3.notifyWaitingForRequirementsChanged()
        L43:
            return
    }

    private void onInitialized(java.util.List<com.google.android.exoplayer2.offline.Download> r3) {
            r2 = this;
            r0 = 1
            r2.initialized = r0
            java.util.List r3 = java.util.Collections.unmodifiableList(r3)
            r2.downloads = r3
            boolean r3 = r2.updateWaitingForRequirements()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager$Listener> r0 = r2.listeners
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L23
            java.lang.Object r1 = r0.next()
            com.google.android.exoplayer2.offline.DownloadManager$Listener r1 = (com.google.android.exoplayer2.offline.DownloadManager.Listener) r1
            r1.onInitialized(r2)
            goto L13
        L23:
            if (r3 == 0) goto L28
            r2.notifyWaitingForRequirementsChanged()
        L28:
            return
    }

    private void onMessageProcessed(int r2, int r3) {
            r1 = this;
            int r0 = r1.pendingMessages
            int r0 = r0 - r2
            r1.pendingMessages = r0
            r1.activeTaskCount = r3
            boolean r2 = r1.isIdle()
            if (r2 == 0) goto L23
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager$Listener> r2 = r1.listeners
            java.util.Iterator r2 = r2.iterator()
        L13:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L23
            java.lang.Object r3 = r2.next()
            com.google.android.exoplayer2.offline.DownloadManager$Listener r3 = (com.google.android.exoplayer2.offline.DownloadManager.Listener) r3
            r3.onIdle(r1)
            goto L13
        L23:
            return
    }

    private void onRequirementsStateChanged(com.google.android.exoplayer2.scheduler.RequirementsWatcher r4, int r5) {
            r3 = this;
            com.google.android.exoplayer2.scheduler.Requirements r4 = r4.getRequirements()
            int r0 = r3.notMetRequirements
            if (r0 == r5) goto L1b
            r3.notMetRequirements = r5
            int r0 = r3.pendingMessages
            int r0 = r0 + 1
            r3.pendingMessages = r0
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r0 = r3.internalHandler
            r1 = 2
            r2 = 0
            android.os.Message r0 = r0.obtainMessage(r1, r5, r2)
            r0.sendToTarget()
        L1b:
            boolean r0 = r3.updateWaitingForRequirements()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager$Listener> r1 = r3.listeners
            java.util.Iterator r1 = r1.iterator()
        L25:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.next()
            com.google.android.exoplayer2.offline.DownloadManager$Listener r2 = (com.google.android.exoplayer2.offline.DownloadManager.Listener) r2
            r2.onRequirementsStateChanged(r3, r4, r5)
            goto L25
        L35:
            if (r0 == 0) goto L3a
            r3.notifyWaitingForRequirementsChanged()
        L3a:
            return
    }

    private void setDownloadsPaused(boolean r4) {
            r3 = this;
            boolean r0 = r3.downloadsPaused
            if (r0 != r4) goto L5
            goto L36
        L5:
            r3.downloadsPaused = r4
            int r0 = r3.pendingMessages
            r1 = 1
            int r0 = r0 + r1
            r3.pendingMessages = r0
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r0 = r3.internalHandler
            r2 = 0
            android.os.Message r0 = r0.obtainMessage(r1, r4, r2)
            r0.sendToTarget()
            boolean r0 = r3.updateWaitingForRequirements()
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager$Listener> r1 = r3.listeners
            java.util.Iterator r1 = r1.iterator()
        L21:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L31
            java.lang.Object r2 = r1.next()
            com.google.android.exoplayer2.offline.DownloadManager$Listener r2 = (com.google.android.exoplayer2.offline.DownloadManager.Listener) r2
            r2.onDownloadsPausedChanged(r3, r4)
            goto L21
        L31:
            if (r0 == 0) goto L36
            r3.notifyWaitingForRequirementsChanged()
        L36:
            return
    }

    private boolean updateWaitingForRequirements() {
            r4 = this;
            boolean r0 = r4.downloadsPaused
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L24
            int r0 = r4.notMetRequirements
            if (r0 == 0) goto L24
            r0 = r2
        Lb:
            java.util.List<com.google.android.exoplayer2.offline.Download> r3 = r4.downloads
            int r3 = r3.size()
            if (r0 >= r3) goto L24
            java.util.List<com.google.android.exoplayer2.offline.Download> r3 = r4.downloads
            java.lang.Object r3 = r3.get(r0)
            com.google.android.exoplayer2.offline.Download r3 = (com.google.android.exoplayer2.offline.Download) r3
            int r3 = r3.state
            if (r3 != 0) goto L21
            r0 = r1
            goto L25
        L21:
            int r0 = r0 + 1
            goto Lb
        L24:
            r0 = r2
        L25:
            boolean r3 = r4.waitingForRequirements
            if (r3 == r0) goto L2a
            goto L2b
        L2a:
            r1 = r2
        L2b:
            r4.waitingForRequirements = r0
            return r1
    }

    public void addDownload(com.google.android.exoplayer2.offline.DownloadRequest r2) {
            r1 = this;
            r0 = 0
            r1.addDownload(r2, r0)
            return
    }

    public void addDownload(com.google.android.exoplayer2.offline.DownloadRequest r3, int r4) {
            r2 = this;
            int r0 = r2.pendingMessages
            int r0 = r0 + 1
            r2.pendingMessages = r0
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r2 = r2.internalHandler
            r0 = 6
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r4, r1, r3)
            r2.sendToTarget()
            return
    }

    public void addListener(com.google.android.exoplayer2.offline.DownloadManager.Listener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager$Listener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    public java.util.List<com.google.android.exoplayer2.offline.Download> getCurrentDownloads() {
            r0 = this;
            java.util.List<com.google.android.exoplayer2.offline.Download> r0 = r0.downloads
            return r0
    }

    public com.google.android.exoplayer2.offline.DownloadIndex getDownloadIndex() {
            r0 = this;
            com.google.android.exoplayer2.offline.WritableDownloadIndex r0 = r0.downloadIndex
            return r0
    }

    public boolean getDownloadsPaused() {
            r0 = this;
            boolean r0 = r0.downloadsPaused
            return r0
    }

    public int getMaxParallelDownloads() {
            r0 = this;
            int r0 = r0.maxParallelDownloads
            return r0
    }

    public int getMinRetryCount() {
            r0 = this;
            int r0 = r0.minRetryCount
            return r0
    }

    public int getNotMetRequirements() {
            r0 = this;
            int r0 = r0.notMetRequirements
            return r0
    }

    public com.google.android.exoplayer2.scheduler.Requirements getRequirements() {
            r0 = this;
            com.google.android.exoplayer2.scheduler.RequirementsWatcher r0 = r0.requirementsWatcher
            com.google.android.exoplayer2.scheduler.Requirements r0 = r0.getRequirements()
            return r0
    }

    public boolean isIdle() {
            r1 = this;
            int r0 = r1.activeTaskCount
            if (r0 != 0) goto La
            int r1 = r1.pendingMessages
            if (r1 != 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public boolean isInitialized() {
            r0 = this;
            boolean r0 = r0.initialized
            return r0
    }

    public boolean isWaitingForRequirements() {
            r0 = this;
            boolean r0 = r0.waitingForRequirements
            return r0
    }

    public void pauseDownloads() {
            r1 = this;
            r0 = 1
            r1.setDownloadsPaused(r0)
            return
    }

    public void release() {
            r5 = this;
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r0 = r5.internalHandler
            monitor-enter(r0)
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r1 = r5.internalHandler     // Catch: java.lang.Throwable -> Lb
            boolean r2 = r1.released     // Catch: java.lang.Throwable -> Lb
            if (r2 == 0) goto Ld
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        Lb:
            r5 = move-exception
            goto L3f
        Ld:
            r2 = 12
            r1.sendEmptyMessage(r2)     // Catch: java.lang.Throwable -> Lb
            r1 = 0
            r2 = r1
        L14:
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r3 = r5.internalHandler     // Catch: java.lang.Throwable -> Lb
            boolean r4 = r3.released     // Catch: java.lang.Throwable -> Lb
            if (r4 != 0) goto L20
            r3.wait()     // Catch: java.lang.Throwable -> Lb java.lang.InterruptedException -> L1e
            goto L14
        L1e:
            r2 = 1
            goto L14
        L20:
            if (r2 == 0) goto L29
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Lb
            r2.interrupt()     // Catch: java.lang.Throwable -> Lb
        L29:
            android.os.Handler r2 = r5.mainHandler     // Catch: java.lang.Throwable -> Lb
            r3 = 0
            r2.removeCallbacksAndMessages(r3)     // Catch: java.lang.Throwable -> Lb
            java.util.List r2 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> Lb
            r5.downloads = r2     // Catch: java.lang.Throwable -> Lb
            r5.pendingMessages = r1     // Catch: java.lang.Throwable -> Lb
            r5.activeTaskCount = r1     // Catch: java.lang.Throwable -> Lb
            r5.initialized = r1     // Catch: java.lang.Throwable -> Lb
            r5.notMetRequirements = r1     // Catch: java.lang.Throwable -> Lb
            r5.waitingForRequirements = r1     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            return
        L3f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r5
    }

    public void removeAllDownloads() {
            r1 = this;
            int r0 = r1.pendingMessages
            int r0 = r0 + 1
            r1.pendingMessages = r0
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r1 = r1.internalHandler
            r0 = 8
            android.os.Message r1 = r1.obtainMessage(r0)
            r1.sendToTarget()
            return
    }

    public void removeDownload(java.lang.String r2) {
            r1 = this;
            int r0 = r1.pendingMessages
            int r0 = r0 + 1
            r1.pendingMessages = r0
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r1 = r1.internalHandler
            r0 = 7
            android.os.Message r1 = r1.obtainMessage(r0, r2)
            r1.sendToTarget()
            return
    }

    public void removeListener(com.google.android.exoplayer2.offline.DownloadManager.Listener r1) {
            r0 = this;
            java.util.concurrent.CopyOnWriteArraySet<com.google.android.exoplayer2.offline.DownloadManager$Listener> r0 = r0.listeners
            r0.remove(r1)
            return
    }

    public void resumeDownloads() {
            r1 = this;
            r0 = 0
            r1.setDownloadsPaused(r0)
            return
    }

    public void setMaxParallelDownloads(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 <= 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            int r2 = r3.maxParallelDownloads
            if (r2 != r4) goto Lf
            return
        Lf:
            r3.maxParallelDownloads = r4
            int r2 = r3.pendingMessages
            int r2 = r2 + r1
            r3.pendingMessages = r2
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r3 = r3.internalHandler
            r1 = 4
            android.os.Message r3 = r3.obtainMessage(r1, r4, r0)
            r3.sendToTarget()
            return
    }

    public void setMinRetryCount(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            int r2 = r3.minRetryCount
            if (r2 != r4) goto Lf
            return
        Lf:
            r3.minRetryCount = r4
            int r2 = r3.pendingMessages
            int r2 = r2 + r1
            r3.pendingMessages = r2
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r3 = r3.internalHandler
            r1 = 5
            android.os.Message r3 = r3.obtainMessage(r1, r4, r0)
            r3.sendToTarget()
            return
    }

    public void setRequirements(com.google.android.exoplayer2.scheduler.Requirements r4) {
            r3 = this;
            com.google.android.exoplayer2.scheduler.RequirementsWatcher r0 = r3.requirementsWatcher
            com.google.android.exoplayer2.scheduler.Requirements r0 = r0.getRequirements()
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Ld
            return
        Ld:
            com.google.android.exoplayer2.scheduler.RequirementsWatcher r0 = r3.requirementsWatcher
            r0.stop()
            com.google.android.exoplayer2.scheduler.RequirementsWatcher r0 = new com.google.android.exoplayer2.scheduler.RequirementsWatcher
            android.content.Context r1 = r3.context
            com.google.android.exoplayer2.scheduler.RequirementsWatcher$Listener r2 = r3.requirementsListener
            r0.<init>(r1, r2, r4)
            r3.requirementsWatcher = r0
            int r4 = r0.start()
            com.google.android.exoplayer2.scheduler.RequirementsWatcher r0 = r3.requirementsWatcher
            r3.onRequirementsStateChanged(r0, r4)
            return
    }

    public void setStopReason(java.lang.String r3, int r4) {
            r2 = this;
            int r0 = r2.pendingMessages
            int r0 = r0 + 1
            r2.pendingMessages = r0
            com.google.android.exoplayer2.offline.DownloadManager$InternalHandler r2 = r2.internalHandler
            r0 = 3
            r1 = 0
            android.os.Message r2 = r2.obtainMessage(r0, r4, r1, r3)
            r2.sendToTarget()
            return
    }
}
