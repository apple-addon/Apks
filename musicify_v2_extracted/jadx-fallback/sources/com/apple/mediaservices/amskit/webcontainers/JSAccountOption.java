package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0087@¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/JSAccountOption;", "isNull", "", "()Z", "resolveAccount", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "context", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "(Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveAccountWithCreateFallback", "resolveAccountWithContextFallback", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JSAccountOption {
    public static final com.apple.mediaservices.amskit.webcontainers.JSAccountOption.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.JSAccountOption internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;", "data", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amskit.webcontainers.JSAccountOption a(com.apple.mediaservices.amskit.bindings.JSAccountOption r0) {
                com.apple.mediaservices.amskit.webcontainers.JSAccountOption r0 = make$lambda$0(r0)
                return r0
        }

        private static final com.apple.mediaservices.amskit.webcontainers.JSAccountOption make$lambda$0(com.apple.mediaservices.amskit.bindings.JSAccountOption r1) {
                com.apple.mediaservices.amskit.webcontainers.JSAccountOption r0 = new com.apple.mediaservices.amskit.webcontainers.JSAccountOption
                kotlin.jvm.internal.l.d(r1)
                r0.<init>(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.JSAccountOption> make(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r1 = "data"
                kotlin.jvm.internal.l.g(r2, r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.ExpectedJSAccountOption r1 = com.apple.mediaservices.amskit.bindings.JSAccountOption.make(r1)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                Sa.C r2 = new Sa.C
                r0 = 5
                r2.<init>(r0)
                com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.JSAccountOption", f = "JSAccountOption.kt", l = {18}, m = "resolveAccount")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.JSAccountOption this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.webcontainers.JSAccountOption r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.JSAccountOption.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.webcontainers.JSAccountOption r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.resolveAccount(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithContextFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.JSAccountOption", f = "JSAccountOption.kt", l = {36}, m = "resolveAccountWithContextFallback")
    public static final class C42531 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.JSAccountOption this$0;

        public C42531(com.apple.mediaservices.amskit.webcontainers.JSAccountOption r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.JSAccountOption.C42531> r2) {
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
                com.apple.mediaservices.amskit.webcontainers.JSAccountOption r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.resolveAccountWithContextFallback(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithCreateFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.webcontainers.JSAccountOption", f = "JSAccountOption.kt", l = {27}, m = "resolveAccountWithCreateFallback")
    public static final class C42541 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.JSAccountOption this$0;

        public C42541(com.apple.mediaservices.amskit.webcontainers.JSAccountOption r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.webcontainers.JSAccountOption.C42541> r2) {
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
                com.apple.mediaservices.amskit.webcontainers.JSAccountOption r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.resolveAccountWithCreateFallback(r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.JSAccountOption$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption.Companion = r0
            return
    }

    public JSAccountOption(com.apple.mediaservices.amskit.bindings.JSAccountOption r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.MediaAccount a(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = resolveAccount$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.MediaAccount b(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = resolveAccountWithCreateFallback$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.MediaAccount c(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = resolveAccountWithContextFallback$lambda$2(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.accounts.MediaAccount resolveAccount$lambda$0(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1) {
            if (r1 == 0) goto L8
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            r0.<init>(r1)
            return r0
        L8:
            r1 = 0
            return r1
    }

    private static final com.apple.mediaservices.amskit.accounts.MediaAccount resolveAccountWithContextFallback$lambda$2(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    private static final com.apple.mediaservices.amskit.accounts.MediaAccount resolveAccountWithCreateFallback$lambda$1(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.JSAccountOption getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.JSAccountOption r0 = r0.internal
            return r0
    }

    public final boolean isNull() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.JSAccountOption r0 = r0.internal
            boolean r0 = r0.isNull()
            return r0
    }

    public final java.lang.Object resolveAccount(com.apple.mediaservices.amskit.webcontainers.WebClientContext r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.webcontainers.JSAccountOption.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccount$1 r0 = (com.apple.mediaservices.amskit.webcontainers.JSAccountOption.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccount$1 r0 = new com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccount$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L47
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amskit.bindings.JSAccountOption r6 = r4.internal
            com.apple.mediaservices.amskit.bindings.WebClientContext r5 = r5.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask r5 = r6.resolveAccount(r5)
            com.apple.mediaservices.amskit.bindings.JSAccountOption r4 = r4.internal
            r0.label = r3
            java.lang.Object r6 = r5.awaitNullable(r4, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
            X.c r4 = new X.c
            r5 = 4
            r4.<init>(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r6, r4)
            return r4
    }

    public final java.lang.Object resolveAccountWithContextFallback(com.apple.mediaservices.amskit.webcontainers.WebClientContext r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.webcontainers.JSAccountOption.C42531
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithContextFallback$1 r0 = (com.apple.mediaservices.amskit.webcontainers.JSAccountOption.C42531) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithContextFallback$1 r0 = new com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithContextFallback$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L47
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amskit.bindings.JSAccountOption r6 = r4.internal
            com.apple.mediaservices.amskit.bindings.WebClientContext r5 = r5.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask r5 = r6.resolveAccountWithContextFallback(r5)
            com.apple.mediaservices.amskit.bindings.JSAccountOption r4 = r4.internal
            r0.label = r3
            java.lang.Object r6 = r5.await(r4, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
            Vb.N r4 = new Vb.N
            r5 = 3
            r4.<init>(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r6, r4)
            return r4
    }

    public final java.lang.Object resolveAccountWithCreateFallback(com.apple.mediaservices.amskit.webcontainers.WebClientContext r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.webcontainers.JSAccountOption.C42541
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithCreateFallback$1 r0 = (com.apple.mediaservices.amskit.webcontainers.JSAccountOption.C42541) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithCreateFallback$1 r0 = new com.apple.mediaservices.amskit.webcontainers.JSAccountOption$resolveAccountWithCreateFallback$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L47
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amskit.bindings.JSAccountOption r6 = r4.internal
            com.apple.mediaservices.amskit.bindings.WebClientContext r5 = r5.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask r5 = r6.resolveAccountWithCreateFallback(r5)
            com.apple.mediaservices.amskit.bindings.JSAccountOption r4 = r4.internal
            r0.label = r3
            java.lang.Object r6 = r5.await(r4, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
            Fj.q r4 = new Fj.q
            r5 = 4
            r4.<init>(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r6, r4)
            return r4
    }
}
