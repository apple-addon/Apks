package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 !2\u00020\u0001:\u0001!BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u001e\u0010\u000e\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u001b\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR,\u0010\u000e\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 ¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "dialogHandler", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getIdmsEnvironment", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "getICloudBagUrl", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Lcom/apple/mediaservices/amsfacade/DialogHandler;Loi/a;Loi/l;)V", "", "isRetry", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "performICloudAuth", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePETTokenRetry", "Lcom/apple/mediaservices/amskit/AMSException;", "e", "isMissingPETToken", "(Lcom/apple/mediaservices/amskit/AMSException;)Z", "loginToICloud", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "Lcom/apple/mediaservices/amsfacade/DialogHandler;", "Loi/a;", "Loi/l;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ICloudCoordinator {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.Companion Companion = null;
    private static final int IDMS_MISSING_PET_TOKEN = 0;
    private final com.apple.mediaservices.amsfacade.internal.AccountManager accountManager;
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final com.apple.mediaservices.amsfacade.DialogHandler dialogHandler;
    private final p308oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> getICloudBagUrl;
    private final p308oi.a<com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> getIdmsEnvironment;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator$Companion;", "", "<init>", "()V", "IDMS_MISSING_PET_TOKEN", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$handlePETTokenRetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinator", f = "ICloudCoordinator.kt", l = {103, 111}, m = "handlePETTokenRetry")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.ICloudCoordinator this$0;

        public AnonymousClass1(com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.access$handlePETTokenRetry(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$loginToICloud$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinator", f = "ICloudCoordinator.kt", l = {26, 33, 35}, m = "loginToICloud")
    public static final class C42041 extends p150gi.c {
        java.lang.Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.ICloudCoordinator this$0;

        public C42041(com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.C42041> r2) {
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
                com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.loginToICloud(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$performICloudAuth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.ICloudCoordinator", f = "ICloudCoordinator.kt", l = {54, 57, 59, 73, 75, 82}, m = "performICloudAuth")
    public static final class C42051 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.ICloudCoordinator this$0;

        public C42051(com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.C42051> r2) {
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
                com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.access$performICloudAuth(r2, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$Companion r0 = new com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.Companion = r0
            r0 = 8
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.$stable = r0
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$IdMSErrorCode r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.IdMSErrorCode.missingPETToken
            int r0 = r0.value
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.IDMS_MISSING_PET_TOKEN = r0
            return
    }

    public ICloudCoordinator(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amsfacade.internal.AccountManager r3, com.apple.mediaservices.amsfacade.DialogHandler r4, p308oi.a<? extends com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> r5, p308oi.l<? super kotlin.coroutines.Continuation<? super java.lang.String>, ? extends java.lang.Object> r6) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "accountManager"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "dialogHandler"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "getIdmsEnvironment"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "getICloudBagUrl"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.accountManager = r3
            r1.dialogHandler = r4
            r1.getIdmsEnvironment = r5
            r1.getICloudBagUrl = r6
            return
    }

    public static final /* synthetic */ java.lang.Object access$handlePETTokenRetry(com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r0, boolean r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.handlePETTokenRetry(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$performICloudAuth(com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r0, boolean r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.performICloudAuth(r1, r2)
            return r0
    }

    private final java.lang.Object handlePETTokenRetry(boolean r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.HTTPResponse> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$handlePETTokenRetry$1 r0 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$handlePETTokenRetry$1 r0 = new com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$handlePETTokenRetry$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r3) goto L2b
            p020ai.r.b(r8)
            return r8
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            java.lang.Object r6 = r0.L$0
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r6 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator) r6
            p020ai.r.b(r8)
            goto L50
        L3b:
            p020ai.r.b(r8)
            if (r7 == 0) goto L41
            return r4
        L41:
            com.apple.mediaservices.amsfacade.DialogHandler r7 = r6.dialogHandler
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r8 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.SilentPreferred
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r8 = r7.presentAuthDialog(r8, r0)
            if (r8 != r1) goto L50
            goto L63
        L50:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 != 0) goto L59
            return r4
        L59:
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.performICloudAuth(r5, r0)
            if (r6 != r1) goto L64
        L63:
            return r1
        L64:
            return r6
    }

    private final boolean isMissingPETToken(com.apple.mediaservices.amskit.AMSException r3) {
            r2 = this;
            Fj.i r2 = com.apple.mediaservices.amsfacade.internal.ICloudCoordinatorKt.access$amsErrorsSequence(r3)
            java.util.Iterator r2 = r2.iterator()
        L8:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1d
            java.lang.Object r3 = r2.next()
            com.apple.mediaservices.amskit.AMSException r3 = (com.apple.mediaservices.amskit.AMSException) r3
            long r0 = r3.errorCode
            int r3 = (int) r0
            int r0 = com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.IDMS_MISSING_PET_TOKEN
            if (r3 != r0) goto L8
            r2 = 1
            return r2
        L1d:
            r2 = 0
            return r2
    }

    public static /* synthetic */ java.lang.Object loginToICloud$default(com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r0, boolean r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            java.lang.Object r0 = r0.loginToICloud(r1, r2)
            return r0
    }

    private final java.lang.Object performICloudAuth(boolean r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.HTTPResponse> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.C42051
            if (r0 == 0) goto L14
            r0 = r12
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$performICloudAuth$1 r0 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.C42051) r0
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
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$performICloudAuth$1 r0 = new com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$performICloudAuth$1
            r0.<init>(r10, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r6.label
            r8 = 0
            switch(r0) {
                case 0: goto L74;
                case 1: goto L6a;
                case 2: goto L60;
                case 3: goto L56;
                case 4: goto L40;
                case 5: goto L31;
                case 6: goto L2c;
                default: goto L24;
            }
        L24:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L2c:
            p020ai.r.b(r12)
            goto L13d
        L31:
            boolean r10 = r6.Z$0
            java.lang.Object r11 = r6.L$0
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r11 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator) r11
            p020ai.r.b(r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            goto L11b
        L3c:
            r0 = move-exception
            r12 = r0
            goto L127
        L40:
            boolean r10 = r6.Z$0
            java.lang.Object r11 = r6.L$2
            com.apple.mediaservices.amskit.idms.IdMSBagService r11 = (com.apple.mediaservices.amskit.idms.IdMSBagService) r11
            java.lang.Object r0 = r6.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r6.L$0
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r1 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator) r1
            p020ai.r.b(r12)
            r3 = r11
            r11 = r1
        L53:
            r5 = r0
            goto Lfb
        L56:
            boolean r10 = r6.Z$0
            java.lang.Object r11 = r6.L$0
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r11 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator) r11
            p020ai.r.b(r12)
            goto Lbd
        L60:
            boolean r10 = r6.Z$0
            java.lang.Object r11 = r6.L$0
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r11 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator) r11
            p020ai.r.b(r12)
            goto La2
        L6a:
            boolean r11 = r6.Z$0
            java.lang.Object r10 = r6.L$0
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r10 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator) r10
            p020ai.r.b(r12)
            goto L88
        L74:
            p020ai.r.b(r12)
            com.apple.mediaservices.amsfacade.internal.AccountManager r12 = r10.accountManager
            r6.L$0 = r10
            r6.Z$0 = r11
            r0 = 1
            r6.label = r0
            java.lang.Object r12 = r12.getActiveAccount$app_fuseRelease(r6)
            if (r12 != r7) goto L88
            goto L13c
        L88:
            com.apple.mediaservices.amskit.accounts.MediaAccount r12 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r12
            if (r12 != 0) goto Lca
            com.apple.mediaservices.amsfacade.DialogHandler r12 = r10.dialogHandler
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r0 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Interactive
            r6.L$0 = r10
            r6.Z$0 = r11
            r1 = 2
            r6.label = r1
            java.lang.Object r12 = r12.presentAuthDialog(r0, r6)
            if (r12 != r7) goto L9f
            goto L13c
        L9f:
            r9 = r11
            r11 = r10
            r10 = r9
        La2:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lc9
            com.apple.mediaservices.amsfacade.internal.AccountManager r0 = r11.accountManager
            r6.L$0 = r11
            r6.Z$0 = r10
            r6.Z$1 = r12
            r12 = 3
            r6.label = r12
            java.lang.Object r12 = r0.getActiveAccount$app_fuseRelease(r6)
            if (r12 != r7) goto Lbd
            goto L13c
        Lbd:
            com.apple.mediaservices.amskit.accounts.MediaAccount r12 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r12
            java.util.Objects.toString(r12)
            if (r12 != 0) goto Lc5
            return r8
        Lc5:
            r9 = r11
            r11 = r10
            r10 = r9
            goto Lca
        Lc9:
            return r8
        Lca:
            com.apple.mediaservices.amskit.accounts.AccountIdentity r12 = r12.getIdentity()
            java.lang.String r0 = r12.getUsername()
            oi.a<com.apple.mediaservices.amskit.idms.IdMSBagService$Environment> r12 = r10.getIdmsEnvironment
            java.lang.Object r12 = r12.invoke()
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r12 = (com.apple.mediaservices.amskit.idms.IdMSBagService.Environment) r12
            com.apple.mediaservices.amskit.idms.IdMSBagService r1 = new com.apple.mediaservices.amskit.idms.IdMSBagService
            com.apple.mediaservices.amskit.AMSKit r2 = r10.amsKit
            r1.<init>(r2, r12)
            oi.l<kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> r12 = r10.getICloudBagUrl
            r6.L$0 = r10
            r6.L$1 = r0
            r6.L$2 = r1
            r6.Z$0 = r11
            r2 = 4
            r6.label = r2
            java.lang.Object r12 = r12.invoke(r6)
            if (r12 != r7) goto Lf5
            goto L13c
        Lf5:
            r3 = r11
            r11 = r10
            r10 = r3
            r3 = r1
            goto L53
        Lfb:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 != 0) goto L100
            return r8
        L100:
            com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask r1 = com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask.INSTANCE     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            com.apple.mediaservices.amskit.AMSKit r2 = r11.amsKit     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            java.net.URL r4 = new java.net.URL     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            r4.<init>(r12)     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            r6.L$0 = r11     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            r6.L$1 = r8     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            r6.L$2 = r8     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            r6.Z$0 = r10     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            r12 = 5
            r6.label = r12     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            java.lang.Object r12 = r1.perform(r2, r3, r4, r5, r6)     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            if (r12 != r7) goto L11b
            goto L13c
        L11b:
            com.apple.mediaservices.amskit.bindings.Expected r12 = (com.apple.mediaservices.amskit.bindings.Expected) r12     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            java.lang.Object r12 = r12.getOrThrow()     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            com.apple.mediaservices.amskit.network.HTTPResponse r12 = (com.apple.mediaservices.amskit.network.HTTPResponse) r12     // Catch: com.apple.mediaservices.amskit.AMSException -> L3c java.util.concurrent.CancellationException -> L124 java.lang.Exception -> L140
            return r12
        L124:
            r0 = move-exception
            r10 = r0
            throw r10
        L127:
            boolean r12 = r11.isMissingPETToken(r12)
            if (r12 == 0) goto L140
            r6.L$0 = r8
            r6.L$1 = r8
            r6.L$2 = r8
            r12 = 6
            r6.label = r12
            java.lang.Object r12 = r11.handlePETTokenRetry(r10, r6)
            if (r12 != r7) goto L13d
        L13c:
            return r7
        L13d:
            r8 = r12
            com.apple.mediaservices.amskit.network.HTTPResponse r8 = (com.apple.mediaservices.amskit.network.HTTPResponse) r8
        L140:
            return r8
    }

    public static /* synthetic */ java.lang.Object performICloudAuth$default(com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r0, boolean r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            java.lang.Object r0 = r0.performICloudAuth(r1, r2)
            return r0
    }

    public final java.lang.Object loginToICloud(boolean r9, kotlin.coroutines.Continuation<? super java.lang.String> r10) {
            r8 = this;
            boolean r0 = r10 instanceof com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.C42041
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$loginToICloud$1 r0 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator.C42041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$loginToICloud$1 r0 = new com.apple.mediaservices.amsfacade.internal.ICloudCoordinator$loginToICloud$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L48
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            p020ai.r.b(r10)
            return r10
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r0.L$0
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r8 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator) r8
            p020ai.r.b(r10)
            goto L8a
        L3e:
            boolean r9 = r0.Z$0
            java.lang.Object r8 = r0.L$0
            com.apple.mediaservices.amsfacade.internal.ICloudCoordinator r8 = (com.apple.mediaservices.amsfacade.internal.ICloudCoordinator) r8
            p020ai.r.b(r10)
            goto L58
        L48:
            p020ai.r.b(r10)
            r0.L$0 = r8
            r0.Z$0 = r9
            r0.label = r5
            java.lang.Object r10 = r8.performICloudAuth(r9, r0)
            if (r10 != r1) goto L58
            goto L9c
        L58:
            com.apple.mediaservices.amskit.network.HTTPResponse r10 = (com.apple.mediaservices.amskit.network.HTTPResponse) r10
            if (r10 != 0) goto L5d
            return r6
        L5d:
            r10.isStatusCodeSuccessful()
            r10.getStatusCode()
            boolean r2 = r10.isStatusCodeSuccessful()
            if (r2 != 0) goto L9f
            int r2 = r10.getStatusCode()
            r7 = 401(0x191, float:5.62E-43)
            if (r2 == r7) goto L79
            int r10 = r10.getStatusCode()
            r2 = 422(0x1a6, float:5.91E-43)
            if (r10 != r2) goto L9e
        L79:
            if (r9 != 0) goto L9e
            com.apple.mediaservices.amsfacade.DialogHandler r9 = r8.dialogHandler
            com.apple.mediaservices.amsfacade.AmsApi$AuthType r10 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.SilentPreferred
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r10 = r9.presentAuthDialog(r10, r0)
            if (r10 != r1) goto L8a
            goto L9c
        L8a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            if (r9 == 0) goto L9e
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r8 = r8.loginToICloud(r5, r0)
            if (r8 != r1) goto L9d
        L9c:
            return r1
        L9d:
            return r8
        L9e:
            return r6
        L9f:
            byte[] r8 = r10.getBody()     // Catch: java.lang.Exception -> Lc7
            if (r8 != 0) goto La6
            return r6
        La6:
            java.lang.String r9 = new java.lang.String     // Catch: java.lang.Exception -> Lc7
            java.nio.charset.Charset r10 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> Lc7
            r9.<init>(r8, r10)     // Catch: java.lang.Exception -> Lc7
            com.google.gson.Gson r8 = new com.google.gson.Gson     // Catch: java.lang.Exception -> Lc7
            r8.<init>()     // Catch: java.lang.Exception -> Lc7
            java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.ICloudLoginResponse> r10 = com.apple.android.music.storeapi.model.responses.icloud.ICloudLoginResponse.class
            java.lang.Object r8 = r8.fromJson(r9, r10)     // Catch: java.lang.Exception -> Lc7
            com.apple.android.music.storeapi.model.responses.icloud.ICloudLoginResponse r8 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudLoginResponse) r8     // Catch: java.lang.Exception -> Lc7
            if (r8 == 0) goto Lc7
            com.apple.android.music.storeapi.model.responses.icloud.ICloudToken r8 = r8.getTokens()     // Catch: java.lang.Exception -> Lc7
            if (r8 == 0) goto Lc7
            java.lang.String r8 = r8.getFamilyAuthAndroidToken()     // Catch: java.lang.Exception -> Lc7
            return r8
        Lc7:
            return r6
    }
}
