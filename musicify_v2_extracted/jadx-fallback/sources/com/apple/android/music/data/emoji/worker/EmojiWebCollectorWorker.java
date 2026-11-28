package com.apple.android.music.data.emoji.worker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "Landroidx/work/WorkerParameters;", "getWorkerParameters", "()Landroidx/work/WorkerParameters;", "setWorkerParameters", "(Landroidx/work/WorkerParameters;)V", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiWebCollectorWorker extends androidx.work.CoroutineWorker {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.Companion Companion = null;
    private static long REPEAT_DOWNLOAD_DAYS;
    private static java.lang.String TAG;
    private android.content.Context context;
    private androidx.work.WorkerParameters workerParameters;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "REPEAT_DOWNLOAD_DAYS", "", "getREPEAT_DOWNLOAD_DAYS", "()J", "setREPEAT_DOWNLOAD_DAYS", "(J)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final long getREPEAT_DOWNLOAD_DAYS() {
                r2 = this;
                long r0 = com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.access$getREPEAT_DOWNLOAD_DAYS$cp()
                return r0
        }

        public final java.lang.String getTAG() {
                r0 = this;
                java.lang.String r0 = com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.access$getTAG$cp()
                return r0
        }

        public final void setREPEAT_DOWNLOAD_DAYS(long r1) {
                r0 = this;
                com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.access$setREPEAT_DOWNLOAD_DAYS$cp(r1)
                return
        }

        public final void setTAG(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.access$setTAG$cp(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker", f = "EmojiWebCollectorWorker.kt", l = {23}, m = "doWork")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker this$0;

        public AnonymousClass1(com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker r1, kotlin.coroutines.Continuation<? super com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker r2 = r1.this$0
                java.lang.Object r1 = r2.doWork(r1)
                return r1
        }
    }

    static {
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker$Companion r0 = new com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.Companion = r0
            r0 = 8
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.$stable = r0
            java.lang.String r0 = "EmojiWebCollectorWorker"
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.TAG = r0
            r0 = 30
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.REPEAT_DOWNLOAD_DAYS = r0
            return
    }

    public EmojiWebCollectorWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "workerParameters"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            r1.context = r2
            r1.workerParameters = r3
            return
    }

    public static final /* synthetic */ long access$getREPEAT_DOWNLOAD_DAYS$cp() {
            long r0 = com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.REPEAT_DOWNLOAD_DAYS
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.TAG
            return r0
    }

    public static final /* synthetic */ void access$setREPEAT_DOWNLOAD_DAYS$cp(long r0) {
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.REPEAT_DOWNLOAD_DAYS = r0
            return
    }

    public static final /* synthetic */ void access$setTAG$cp(java.lang.String r0) {
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.TAG = r0
            return
    }

    @Override // androidx.work.CoroutineWorker
    public java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker$doWork$1 r0 = (com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker$doWork$1 r0 = new com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker$doWork$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L52
            goto L4c
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r6)
            com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl r6 = new com.apple.android.music.data.emoji.repository.EmojiRepositoryImpl
            android.content.Context r5 = r5.context
            r2 = 2
            r4 = 0
            r6.<init>(r5, r4, r2, r4)
            java.lang.String r5 = com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.TAG     // Catch: java.lang.Exception -> L52
            java.lang.String r2 = "EmojiWebCollectorWorker::doWork() Importing emoji from worker"
            com.google.android.exoplayer2.util.Log.d(r5, r2)     // Catch: java.lang.Exception -> L52
            r0.label = r3     // Catch: java.lang.Exception -> L52
            r5 = 0
            java.lang.Object r5 = r6.importEmojis(r5, r0)     // Catch: java.lang.Exception -> L52
            if (r5 != r1) goto L4c
            return r1
        L4c:
            androidx.work.c$a$c r5 = new androidx.work.c$a$c     // Catch: java.lang.Exception -> L52
            r5.<init>()     // Catch: java.lang.Exception -> L52
            return r5
        L52:
            r5 = move-exception
            java.lang.String r6 = com.apple.android.music.data.emoji.worker.EmojiWebCollectorWorker.TAG
            java.lang.String r5 = r5.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmojiWebCollectorWorker::doWork() error while importing emoji in worker, "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            com.google.android.exoplayer2.util.Log.d(r6, r5)
            androidx.work.c$a$b r5 = new androidx.work.c$a$b
            r5.<init>()
            return r5
    }

    public final android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.context
            return r0
    }

    public final androidx.work.WorkerParameters getWorkerParameters() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.workerParameters
            return r0
    }

    public final void setContext(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.context = r2
            return
    }

    public final void setWorkerParameters(androidx.work.WorkerParameters r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.workerParameters = r2
            return
    }
}
