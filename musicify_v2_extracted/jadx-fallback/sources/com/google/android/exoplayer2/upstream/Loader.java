package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Loader implements com.google.android.exoplayer2.upstream.LoaderErrorThrower {
    private static final int ACTION_TYPE_DONT_RETRY = 2;
    private static final int ACTION_TYPE_DONT_RETRY_FATAL = 3;
    private static final int ACTION_TYPE_RETRY = 0;
    private static final int ACTION_TYPE_RETRY_AND_RESET_ERROR_COUNT = 1;
    public static final com.google.android.exoplayer2.upstream.Loader.LoadErrorAction DONT_RETRY = null;
    public static final com.google.android.exoplayer2.upstream.Loader.LoadErrorAction DONT_RETRY_FATAL = null;
    public static final com.google.android.exoplayer2.upstream.Loader.LoadErrorAction RETRY = null;
    public static final com.google.android.exoplayer2.upstream.Loader.LoadErrorAction RETRY_RESET_ERROR_COUNT = null;
    private com.google.android.exoplayer2.upstream.Loader.LoadTask<? extends com.google.android.exoplayer2.upstream.Loader.Loadable> currentTask;
    private final java.util.concurrent.ExecutorService downloadExecutorService;
    private java.io.IOException fatalError;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.Loader$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Callback<T extends com.google.android.exoplayer2.upstream.Loader.Loadable> {
        void onLoadCanceled(T r1, long r2, long r4, boolean r6);

        void onLoadCompleted(T r1, long r2, long r4);

        com.google.android.exoplayer2.upstream.Loader.LoadErrorAction onLoadError(T r1, long r2, long r4, java.io.IOException r6, int r7);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class LoadErrorAction {
        private final long retryDelayMillis;
        private final int type;

        private LoadErrorAction(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.type = r1
                r0.retryDelayMillis = r2
                return
        }

        public /* synthetic */ LoadErrorAction(int r1, long r2, com.google.android.exoplayer2.upstream.Loader.AnonymousClass1 r4) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static /* synthetic */ int access$300(com.google.android.exoplayer2.upstream.Loader.LoadErrorAction r0) {
                int r0 = r0.type
                return r0
        }

        public static /* synthetic */ long access$400(com.google.android.exoplayer2.upstream.Loader.LoadErrorAction r2) {
                long r0 = r2.retryDelayMillis
                return r0
        }

        public boolean isRetry() {
                r1 = this;
                int r1 = r1.type
                r0 = 1
                if (r1 == 0) goto La
                if (r1 != r0) goto L8
                goto La
            L8:
                r1 = 0
                return r1
            La:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"HandlerLeak"})
    public final class LoadTask<T extends com.google.android.exoplayer2.upstream.Loader.Loadable> extends android.os.Handler implements java.lang.Runnable {
        private static final int MSG_CANCEL = 1;
        private static final int MSG_END_OF_SOURCE = 2;
        private static final int MSG_FATAL_ERROR = 4;
        private static final int MSG_IO_EXCEPTION = 3;
        private static final int MSG_START = 0;
        private static final java.lang.String TAG = "LoadTask";
        private com.google.android.exoplayer2.upstream.Loader.Callback<T> callback;
        private volatile boolean canceled;
        private java.io.IOException currentError;
        public final int defaultMinRetryCount;
        private int errorCount;
        private volatile java.lang.Thread executorThread;
        private final T loadable;
        private volatile boolean released;
        private final long startTimeMs;
        final /* synthetic */ com.google.android.exoplayer2.upstream.Loader this$0;

        public LoadTask(com.google.android.exoplayer2.upstream.Loader r1, android.os.Looper r2, T r3, com.google.android.exoplayer2.upstream.Loader.Callback<T> r4, int r5, long r6) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                r0.loadable = r3
                r0.callback = r4
                r0.defaultMinRetryCount = r5
                r0.startTimeMs = r6
                return
        }

        private void execute() {
                r1 = this;
                r0 = 0
                r1.currentError = r0
                com.google.android.exoplayer2.upstream.Loader r0 = r1.this$0
                java.util.concurrent.ExecutorService r0 = com.google.android.exoplayer2.upstream.Loader.access$500(r0)
                com.google.android.exoplayer2.upstream.Loader r1 = r1.this$0
                com.google.android.exoplayer2.upstream.Loader$LoadTask r1 = com.google.android.exoplayer2.upstream.Loader.access$100(r1)
                java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
                java.lang.Runnable r1 = (java.lang.Runnable) r1
                r0.execute(r1)
                return
        }

        private void finish() {
                r1 = this;
                com.google.android.exoplayer2.upstream.Loader r1 = r1.this$0
                r0 = 0
                com.google.android.exoplayer2.upstream.Loader.access$102(r1, r0)
                return
        }

        private long getRetryDelayMillis() {
                r2 = this;
                int r2 = r2.errorCount
                int r2 = r2 + (-1)
                int r2 = r2 * 1000
                r0 = 5000(0x1388, float:7.006E-42)
                int r2 = java.lang.Math.min(r2, r0)
                long r0 = (long) r2
                return r0
        }

        public void cancel(boolean r10) {
                r9 = this;
                r9.released = r10
                r0 = 0
                r9.currentError = r0
                r1 = 0
                boolean r2 = r9.hasMessages(r1)
                r3 = 1
                if (r2 == 0) goto L16
                r9.removeMessages(r1)
                if (r10 != 0) goto L24
                r9.sendEmptyMessage(r3)
                goto L24
            L16:
                r9.canceled = r3
                T extends com.google.android.exoplayer2.upstream.Loader$Loadable r1 = r9.loadable
                r1.cancelLoad()
                java.lang.Thread r1 = r9.executorThread
                if (r1 == 0) goto L24
                r1.interrupt()
            L24:
                if (r10 == 0) goto L42
                r9.finish()
                long r4 = android.os.SystemClock.elapsedRealtime()
                com.google.android.exoplayer2.upstream.Loader$Callback<T extends com.google.android.exoplayer2.upstream.Loader$Loadable> r10 = r9.callback
                java.lang.Object r10 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r10)
                r2 = r10
                com.google.android.exoplayer2.upstream.Loader$Callback r2 = (com.google.android.exoplayer2.upstream.Loader.Callback) r2
                T extends com.google.android.exoplayer2.upstream.Loader$Loadable r3 = r9.loadable
                long r6 = r9.startTimeMs
                long r6 = r4 - r6
                r8 = 1
                r2.onLoadCanceled(r3, r4, r6, r8)
                r9.callback = r0
            L42:
                return
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message r13) {
                r12 = this;
                boolean r0 = r12.released
                if (r0 == 0) goto L6
                goto L9e
            L6:
                int r0 = r13.what
                if (r0 != 0) goto Le
                r12.execute()
                return
            Le:
                r1 = 4
                if (r0 == r1) goto La6
                r12.finish()
                long r4 = android.os.SystemClock.elapsedRealtime()
                long r0 = r12.startTimeMs
                long r6 = r4 - r0
                com.google.android.exoplayer2.upstream.Loader$Callback<T extends com.google.android.exoplayer2.upstream.Loader$Loadable> r0 = r12.callback
                java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
                r2 = r0
                com.google.android.exoplayer2.upstream.Loader$Callback r2 = (com.google.android.exoplayer2.upstream.Loader.Callback) r2
                boolean r0 = r12.canceled
                if (r0 == 0) goto L30
                T extends com.google.android.exoplayer2.upstream.Loader$Loadable r3 = r12.loadable
                r8 = 0
                r2.onLoadCanceled(r3, r4, r6, r8)
                return
            L30:
                int r0 = r13.what
                r1 = 1
                if (r0 == r1) goto L9f
                r10 = 2
                if (r0 == r10) goto L85
                r11 = 3
                if (r0 == r11) goto L3c
                goto L9e
            L3c:
                java.lang.Object r13 = r13.obj
                r8 = r13
                java.io.IOException r8 = (java.io.IOException) r8
                r12.currentError = r8
                int r13 = r12.errorCount
                int r9 = r13 + 1
                r12.errorCount = r9
                T extends com.google.android.exoplayer2.upstream.Loader$Loadable r3 = r12.loadable
                com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r13 = r2.onLoadError(r3, r4, r6, r8, r9)
                int r0 = com.google.android.exoplayer2.upstream.Loader.LoadErrorAction.access$300(r13)
                if (r0 != r11) goto L5d
                com.google.android.exoplayer2.upstream.Loader r13 = r12.this$0
                java.io.IOException r12 = r12.currentError
                com.google.android.exoplayer2.upstream.Loader.access$202(r13, r12)
                return
            L5d:
                int r0 = com.google.android.exoplayer2.upstream.Loader.LoadErrorAction.access$300(r13)
                if (r0 == r10) goto L9e
                int r0 = com.google.android.exoplayer2.upstream.Loader.LoadErrorAction.access$300(r13)
                if (r0 != r1) goto L6b
                r12.errorCount = r1
            L6b:
                long r0 = com.google.android.exoplayer2.upstream.Loader.LoadErrorAction.access$400(r13)
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L7d
                long r0 = com.google.android.exoplayer2.upstream.Loader.LoadErrorAction.access$400(r13)
                goto L81
            L7d:
                long r0 = r12.getRetryDelayMillis()
            L81:
                r12.start(r0)
                return
            L85:
                T extends com.google.android.exoplayer2.upstream.Loader$Loadable r3 = r12.loadable     // Catch: java.lang.RuntimeException -> L8b
                r2.onLoadCompleted(r3, r4, r6)     // Catch: java.lang.RuntimeException -> L8b
                return
            L8b:
                r0 = move-exception
                r13 = r0
                java.lang.String r0 = "LoadTask"
                java.lang.String r1 = "Unexpected exception handling load completed"
                com.google.android.exoplayer2.util.Log.e(r0, r1, r13)
                com.google.android.exoplayer2.upstream.Loader r12 = r12.this$0
                com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException r0 = new com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException
                r0.<init>(r13)
                com.google.android.exoplayer2.upstream.Loader.access$202(r12, r0)
            L9e:
                return
            L9f:
                T extends com.google.android.exoplayer2.upstream.Loader$Loadable r3 = r12.loadable
                r8 = 0
                r2.onLoadCanceled(r3, r4, r6, r8)
                return
            La6:
                java.lang.Object r12 = r13.obj
                java.lang.Error r12 = (java.lang.Error) r12
                throw r12
        }

        public void maybeThrowError(int r2) throws java.io.IOException {
                r1 = this;
                java.io.IOException r0 = r1.currentError
                if (r0 == 0) goto La
                int r1 = r1.errorCount
                if (r1 > r2) goto L9
                goto La
            L9:
                throw r0
            La:
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r5 = this;
                java.lang.String r0 = "LoadTask"
                java.lang.String r1 = "load:"
                r2 = 2
                r3 = 3
                java.lang.Thread r4 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                r5.executorThread = r4     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                boolean r4 = r5.canceled     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                if (r4 != 0) goto L37
                T extends com.google.android.exoplayer2.upstream.Loader$Loadable r4 = r5.loadable     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                java.lang.Class r4 = r4.getClass()     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                java.lang.String r4 = r4.getSimpleName()     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                java.lang.String r1 = r1.concat(r4)     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                com.google.android.exoplayer2.util.TraceUtil.beginSection(r1)     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                T extends com.google.android.exoplayer2.upstream.Loader$Loadable r1 = r5.loadable     // Catch: java.lang.Throwable -> L32
                r1.load()     // Catch: java.lang.Throwable -> L32
                com.google.android.exoplayer2.util.TraceUtil.endSection()     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                goto L37
            L2a:
                r1 = move-exception
                goto L3f
            L2c:
                r1 = move-exception
                goto L51
            L2e:
                r1 = move-exception
                goto L67
            L30:
                r0 = move-exception
                goto L8a
            L32:
                r1 = move-exception
                com.google.android.exoplayer2.util.TraceUtil.endSection()     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                throw r1     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
            L37:
                boolean r1 = r5.released     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                if (r1 != 0) goto Laa
                r5.sendEmptyMessage(r2)     // Catch: java.lang.Error -> L2a java.lang.OutOfMemoryError -> L2c java.lang.Exception -> L2e java.io.IOException -> L30 java.lang.InterruptedException -> L7d
                return
            L3f:
                java.lang.String r2 = "Unexpected error loading stream"
                com.google.android.exoplayer2.util.Log.e(r0, r2, r1)
                boolean r0 = r5.released
                if (r0 != 0) goto L50
                r0 = 4
                android.os.Message r5 = r5.obtainMessage(r0, r1)
                r5.sendToTarget()
            L50:
                throw r1
            L51:
                java.lang.String r2 = "OutOfMemory error loading stream"
                com.google.android.exoplayer2.util.Log.e(r0, r2, r1)
                boolean r0 = r5.released
                if (r0 != 0) goto Laa
                com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException r0 = new com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException
                r0.<init>(r1)
                android.os.Message r5 = r5.obtainMessage(r3, r0)
                r5.sendToTarget()
                goto Laa
            L67:
                java.lang.String r2 = "Unexpected exception loading stream"
                com.google.android.exoplayer2.util.Log.e(r0, r2, r1)
                boolean r0 = r5.released
                if (r0 != 0) goto Laa
                com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException r0 = new com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException
                r0.<init>(r1)
                android.os.Message r5 = r5.obtainMessage(r3, r0)
                r5.sendToTarget()
                goto Laa
            L7d:
                boolean r0 = r5.canceled
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                boolean r0 = r5.released
                if (r0 != 0) goto Laa
                r5.sendEmptyMessage(r2)
                goto Laa
            L8a:
                java.lang.Throwable r1 = r0.getCause()
                boolean r1 = r1 instanceof com.google.android.exoplayer2.upstream.DownloadTimeoutException
                if (r1 == 0) goto L9f
                boolean r1 = r5.released
                if (r1 != 0) goto Laa
                r1 = 1
                android.os.Message r5 = r5.obtainMessage(r1, r0)
                r5.sendToTarget()
                goto Laa
            L9f:
                boolean r1 = r5.released
                if (r1 != 0) goto Laa
                android.os.Message r5 = r5.obtainMessage(r3, r0)
                r5.sendToTarget()
            Laa:
                return
        }

        public void start(long r5) {
                r4 = this;
                com.google.android.exoplayer2.upstream.Loader r0 = r4.this$0
                com.google.android.exoplayer2.upstream.Loader$LoadTask r0 = com.google.android.exoplayer2.upstream.Loader.access$100(r0)
                r1 = 0
                if (r0 != 0) goto Lb
                r0 = 1
                goto Lc
            Lb:
                r0 = r1
            Lc:
                com.google.android.exoplayer2.util.Assertions.checkState(r0)
                com.google.android.exoplayer2.upstream.Loader r0 = r4.this$0
                com.google.android.exoplayer2.upstream.Loader.access$102(r0, r4)
                r2 = 0
                int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                if (r0 <= 0) goto L1e
                r4.sendEmptyMessageDelayed(r1, r5)
                return
            L1e:
                r4.execute()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface Loadable {
        void cancelLoad();

        void load() throws java.io.IOException, java.lang.InterruptedException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface ReleaseCallback {
        void onLoaderReleased();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class ReleaseTask implements java.lang.Runnable {
        private final com.google.android.exoplayer2.upstream.Loader.ReleaseCallback callback;

        public ReleaseTask(com.google.android.exoplayer2.upstream.Loader.ReleaseCallback r1) {
                r0 = this;
                r0.<init>()
                r0.callback = r1
                return
        }

        @Override // java.lang.Runnable
        public void run() {
                r0 = this;
                com.google.android.exoplayer2.upstream.Loader$ReleaseCallback r0 = r0.callback
                r0.onLoaderReleased()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class UnexpectedLoaderException extends java.io.IOException {
        public UnexpectedLoaderException(java.lang.Throwable r3) {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unexpected "
                r0.<init>(r1)
                java.lang.Class r1 = r3.getClass()
                java.lang.String r1 = r1.getSimpleName()
                r0.append(r1)
                java.lang.String r1 = ": "
                r0.append(r1)
                java.lang.String r1 = r3.getMessage()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.<init>(r0, r3)
                return
        }
    }

    static {
            r0 = 0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = createRetryAction(r0, r1)
            com.google.android.exoplayer2.upstream.Loader.RETRY = r0
            r0 = 1
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = createRetryAction(r0, r1)
            com.google.android.exoplayer2.upstream.Loader.RETRY_RESET_ERROR_COUNT = r0
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = new com.google.android.exoplayer2.upstream.Loader$LoadErrorAction
            r3 = 2
            r4 = 0
            r0.<init>(r3, r1, r4)
            com.google.android.exoplayer2.upstream.Loader.DONT_RETRY = r0
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = new com.google.android.exoplayer2.upstream.Loader$LoadErrorAction
            r3 = 3
            r0.<init>(r3, r1, r4)
            com.google.android.exoplayer2.upstream.Loader.DONT_RETRY_FATAL = r0
            return
    }

    public Loader(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            java.util.concurrent.ExecutorService r1 = com.google.android.exoplayer2.util.Util.newSingleThreadExecutor(r1)
            r0.downloadExecutorService = r1
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.upstream.Loader.LoadTask access$100(com.google.android.exoplayer2.upstream.Loader r0) {
            com.google.android.exoplayer2.upstream.Loader$LoadTask<? extends com.google.android.exoplayer2.upstream.Loader$Loadable> r0 = r0.currentTask
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.upstream.Loader.LoadTask access$102(com.google.android.exoplayer2.upstream.Loader r0, com.google.android.exoplayer2.upstream.Loader.LoadTask r1) {
            r0.currentTask = r1
            return r1
    }

    public static /* synthetic */ java.io.IOException access$202(com.google.android.exoplayer2.upstream.Loader r0, java.io.IOException r1) {
            r0.fatalError = r1
            return r1
    }

    public static /* synthetic */ java.util.concurrent.ExecutorService access$500(com.google.android.exoplayer2.upstream.Loader r0) {
            java.util.concurrent.ExecutorService r0 = r0.downloadExecutorService
            return r0
    }

    public static com.google.android.exoplayer2.upstream.Loader.LoadErrorAction createRetryAction(boolean r2, long r3) {
            com.google.android.exoplayer2.upstream.Loader$LoadErrorAction r0 = new com.google.android.exoplayer2.upstream.Loader$LoadErrorAction
            r1 = 0
            r0.<init>(r2, r3, r1)
            return r0
    }

    public void cancelLoading() {
            r2 = this;
            java.lang.String r0 = "Loader"
            java.lang.String r1 = "cancelLoading()"
            com.google.android.exoplayer2.util.Log.d(r0, r1)
            com.google.android.exoplayer2.upstream.Loader$LoadTask<? extends com.google.android.exoplayer2.upstream.Loader$Loadable> r2 = r2.currentTask
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkStateNotNull(r2)
            com.google.android.exoplayer2.upstream.Loader$LoadTask r2 = (com.google.android.exoplayer2.upstream.Loader.LoadTask) r2
            r0 = 0
            r2.cancel(r0)
            return
    }

    public void clearFatalError() {
            r1 = this;
            r0 = 0
            r1.fatalError = r0
            return
    }

    public boolean hasFatalError() {
            r0 = this;
            java.io.IOException r0 = r0.fatalError
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public boolean isLoading() {
            r0 = this;
            com.google.android.exoplayer2.upstream.Loader$LoadTask<? extends com.google.android.exoplayer2.upstream.Loader$Loadable> r0 = r0.currentTask
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    public void maybeThrowError() throws java.io.IOException {
            r1 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.maybeThrowError(r0)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
    public void maybeThrowError(int r2) throws java.io.IOException {
            r1 = this;
            java.io.IOException r0 = r1.fatalError
            if (r0 != 0) goto L12
            com.google.android.exoplayer2.upstream.Loader$LoadTask<? extends com.google.android.exoplayer2.upstream.Loader$Loadable> r1 = r1.currentTask
            if (r1 == 0) goto L11
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 != r0) goto Le
            int r2 = r1.defaultMinRetryCount
        Le:
            r1.maybeThrowError(r2)
        L11:
            return
        L12:
            throw r0
    }

    public void release() {
            r1 = this;
            r0 = 0
            r1.release(r0)
            return
    }

    public void release(com.google.android.exoplayer2.upstream.Loader.ReleaseCallback r3) {
            r2 = this;
            com.google.android.exoplayer2.upstream.Loader$LoadTask<? extends com.google.android.exoplayer2.upstream.Loader$Loadable> r0 = r2.currentTask
            if (r0 == 0) goto L8
            r1 = 1
            r0.cancel(r1)
        L8:
            if (r3 == 0) goto L14
            java.util.concurrent.ExecutorService r0 = r2.downloadExecutorService
            com.google.android.exoplayer2.upstream.Loader$ReleaseTask r1 = new com.google.android.exoplayer2.upstream.Loader$ReleaseTask
            r1.<init>(r3)
            r0.execute(r1)
        L14:
            java.util.concurrent.ExecutorService r2 = r2.downloadExecutorService
            r2.shutdown()
            return
    }

    public <T extends com.google.android.exoplayer2.upstream.Loader.Loadable> long startLoading(T r10, com.google.android.exoplayer2.upstream.Loader.Callback<T> r11, int r12) {
            r9 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkStateNotNull(r0)
            r3 = r0
            android.os.Looper r3 = (android.os.Looper) r3
            r0 = 0
            r9.fatalError = r0
            long r7 = android.os.SystemClock.elapsedRealtime()
            com.google.android.exoplayer2.upstream.Loader$LoadTask r1 = new com.google.android.exoplayer2.upstream.Loader$LoadTask
            r2 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r9 = 0
            r1.start(r9)
            return r7
    }
}
