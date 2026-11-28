package com.apple.mediaservices.amskit.idms;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/LivenessWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Ljava/lang/Class;", "getSelf", "()Ljava/lang/Class;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAMSKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBagService", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "Landroidx/work/c$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class LivenessWorker extends androidx.work.CoroutineWorker {
    public static final com.apple.mediaservices.amskit.idms.LivenessWorker.Companion Companion = null;
    private static final java.lang.String TAG = "LivenessWorker";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/idms/LivenessWorker$Companion;", "", "<init>", "()V", "TAG", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.idms.LivenessWorker$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.idms.LivenessWorker", f = "LivenessWorker.kt", l = {78, 89, 103}, m = "doWork$suspendImpl")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.idms.LivenessWorker this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.idms.LivenessWorker r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.idms.LivenessWorker.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.idms.LivenessWorker r2 = r1.this$0
                java.lang.Object r1 = com.apple.mediaservices.amskit.idms.LivenessWorker.doWork$suspendImpl(r2, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.idms.LivenessWorker$Companion r0 = new com.apple.mediaservices.amskit.idms.LivenessWorker$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.idms.LivenessWorker.Companion = r0
            return
    }

    public LivenessWorker(android.content.Context r2, androidx.work.WorkerParameters r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            return
    }

    public static java.lang.Object doWork$suspendImpl(com.apple.mediaservices.amskit.idms.LivenessWorker r8, kotlin.coroutines.Continuation<? super androidx.work.c.a> r9) {
            boolean r0 = r9 instanceof com.apple.mediaservices.amskit.idms.LivenessWorker.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r9
            com.apple.mediaservices.amskit.idms.LivenessWorker$doWork$1 r0 = (com.apple.mediaservices.amskit.idms.LivenessWorker.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.apple.mediaservices.amskit.idms.LivenessWorker$doWork$1 r0 = new com.apple.mediaservices.amskit.idms.LivenessWorker$doWork$1
            r0.<init>(r8, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r7 = 3
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L57
            if (r1 == r2) goto L49
            if (r1 == r3) goto L3c
            if (r1 != r7) goto L34
            java.lang.Object r8 = r6.L$0
            com.apple.mediaservices.amskit.idms.LivenessWorker r8 = (com.apple.mediaservices.amskit.idms.LivenessWorker) r8
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            goto Ldd
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            java.lang.Object r8 = r6.L$1
            com.apple.mediaservices.amskit.AMSKit r8 = (com.apple.mediaservices.amskit.AMSKit) r8
            java.lang.Object r1 = r6.L$0
            com.apple.mediaservices.amskit.idms.LivenessWorker r1 = (com.apple.mediaservices.amskit.idms.LivenessWorker) r1
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            goto Lbb
        L49:
            java.lang.Object r8 = r6.L$1
            com.apple.mediaservices.amskit.AMSKit r8 = (com.apple.mediaservices.amskit.AMSKit) r8
            java.lang.Object r1 = r6.L$0
            com.apple.mediaservices.amskit.idms.LivenessWorker r1 = (com.apple.mediaservices.amskit.idms.LivenessWorker) r1
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r2 = r8
            r8 = r1
            goto L7f
        L57:
            p020ai.r.b(r9)
            com.apple.mediaservices.amskit.AMSKit r9 = r8.getAMSKit()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            com.apple.mediaservices.amskit.accounts.AccountProvider r1 = new com.apple.mediaservices.amskit.accounts.AccountProvider     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r1.<init>(r9)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            com.apple.mediaservices.amskit.AndroidBundleInfo r4 = r9.getBundleInfo()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.String r4 = r4.getAccountClientIdentifier()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.String r5 = "getAccountClientIdentifier(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r6.L$0 = r8     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r6.L$1 = r9     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r6.label = r2     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.Object r1 = r1.getActiveMediaAccount(r4, r6)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            if (r1 != r0) goto L7d
            goto Ldc
        L7d:
            r2 = r9
            r9 = r1
        L7f:
            com.apple.mediaservices.amskit.bindings.Expected r9 = (com.apple.mediaservices.amskit.bindings.Expected) r9     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.Object r9 = r9.getOrNull()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r5 = r9
            com.apple.mediaservices.amskit.accounts.MediaAccount r5 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r5     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            if (r5 != 0) goto L90
            androidx.work.c$a$a r8 = new androidx.work.c$a$a     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r8.<init>()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            return r8
        L90:
            java.lang.String r9 = "com.apple.gs.idms.hb"
            com.apple.mediaservices.amskit.datastorage.AMSAny r9 = r5.getProperty(r9)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            com.apple.mediaservices.amskit.datastorage.AMSAny r1 = new com.apple.mediaservices.amskit.datastorage.AMSAny     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r1.<init>()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            boolean r9 = kotlin.jvm.internal.l.c(r9, r1)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            if (r9 == 0) goto Lc9
            com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask r1 = com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask.INSTANCE     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r9 = r3
            com.apple.mediaservices.amskit.bag.BagService r3 = r8.getBagService()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            com.apple.mediaservices.amskit.idms.IdMSBagService r4 = r8.getIdMSBagService()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r6.L$0 = r8     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r6.L$1 = r2     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r6.label = r9     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.Object r9 = r1.perform(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            if (r9 != r0) goto Lb9
            goto Ldc
        Lb9:
            r1 = r8
            r8 = r2
        Lbb:
            com.apple.mediaservices.amskit.bindings.Expected r9 = (com.apple.mediaservices.amskit.bindings.Expected) r9     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.Object r9 = r9.getOrThrow()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r9 = (com.apple.mediaservices.amskit.authentication.AuthenticateResult) r9     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            com.apple.mediaservices.amskit.accounts.MediaAccount r5 = r9.getAccount()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r2 = r8
            r8 = r1
        Lc9:
            com.apple.mediaservices.amskit.idms.HeartBeatTask r9 = com.apple.mediaservices.amskit.idms.HeartBeatTask.INSTANCE     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            com.apple.mediaservices.amskit.idms.IdMSBagService r1 = r8.getIdMSBagService()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r6.L$0 = r8     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r3 = 0
            r6.L$1 = r3     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r6.label = r7     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.Object r9 = r9.perform(r2, r1, r5, r6)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            if (r9 != r0) goto Ldd
        Ldc:
            return r0
        Ldd:
            com.apple.mediaservices.amskit.bindings.Expected r9 = (com.apple.mediaservices.amskit.bindings.Expected) r9     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.Object r9 = r9.getOrThrow()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r9 = (com.apple.mediaservices.amskit.bindings.Chrono.TimePoint) r9     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.Class r0 = r8.getSelf()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            android.content.Context r8 = r8.getApplicationContext()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            java.lang.String r1 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r8, r1)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            com.apple.mediaservices.amskit.idms.LivenessWorkerKt.scheduleNextLiveness(r0, r8, r9)     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            androidx.work.c$a$c r8 = new androidx.work.c$a$c     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            r8.<init>()     // Catch: java.lang.Exception -> Lfb com.apple.mediaservices.amskit.AMSException -> L101
            return r8
        Lfb:
            androidx.work.c$a$b r8 = new androidx.work.c$a$b
            r8.<init>()
            return r8
        L101:
            r0 = move-exception
            r8 = r0
            java.lang.String r8 = r8.errorChain
            r9 = 0
            java.lang.String r0 = "301_401"
            boolean r8 = Gj.w.x(r8, r0, r9)
            if (r8 == 0) goto L114
            androidx.work.c$a$a r8 = new androidx.work.c$a$a
            r8.<init>()
            return r8
        L114:
            androidx.work.c$a$b r8 = new androidx.work.c$a$b
            r8.<init>()
            return r8
    }

    @Override // androidx.work.CoroutineWorker
    public java.lang.Object doWork(kotlin.coroutines.Continuation<? super androidx.work.c.a> r1) {
            r0 = this;
            java.lang.Object r0 = doWork$suspendImpl(r0, r1)
            return r0
    }

    public abstract com.apple.mediaservices.amskit.AMSKit getAMSKit();

    public abstract com.apple.mediaservices.amskit.bag.BagService getBagService();

    public abstract com.apple.mediaservices.amskit.idms.IdMSBagService getIdMSBagService();

    public abstract java.lang.Class<? extends com.apple.mediaservices.amskit.idms.LivenessWorker> getSelf();
}
