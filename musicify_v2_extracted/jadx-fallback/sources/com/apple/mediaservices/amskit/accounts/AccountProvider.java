package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0087@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0010\u0010\u000fJ\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u0011\u001a\u00020\bH\u0097@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0097@¢\u0006\u0004\b\u0015\u0010\u000fJ \u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0011\u001a\u00020\bH\u0097@¢\u0006\u0004\b\u0019\u0010\u0014J&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0097@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001e0\rH\u0097@¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010)\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountProvider;", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "identity", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "createMediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "", "clientIdentifier", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "getActiveOrLocalMediaAccount", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveMediaAccount", "mediaAccount", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "getCookieProvider", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalMediaAccount", "getMediaAccount", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "removeAccount", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;", "option", "saveAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider$AccountSaveOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getMediaAccounts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/g;", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;", "observe", "()LQj/g;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "getImpl", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "impl", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountProvider implements com.apple.mediaservices.amskit.accounts.IAccountProvider {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption[] r0 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r1 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Update     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.accounts.IAccountProvider$AccountSaveOption r1 = com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption.Create     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.accounts.AccountProvider.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.AccountProvider$getCookieProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.AccountProvider", f = "AccountProvider.kt", l = {34}, m = "getCookieProvider")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.AccountProvider this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.accounts.AccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.AccountProvider.AnonymousClass1> r2) {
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
                com.apple.mediaservices.amskit.accounts.AccountProvider r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getCookieProvider(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.accounts.AccountProvider$getMediaAccounts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.accounts.AccountProvider", f = "AccountProvider.kt", l = {66}, m = "getMediaAccounts")
    public static final class C42061 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.accounts.AccountProvider this$0;

        public C42061(com.apple.mediaservices.amskit.accounts.AccountProvider r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.accounts.AccountProvider.C42061> r2) {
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
                com.apple.mediaservices.amskit.accounts.AccountProvider r2 = r1.this$0
                java.lang.Object r1 = r2.getMediaAccounts(r1)
                return r1
        }
    }

    public AccountProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.amsKit = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.ICookieProvider a(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r0) {
            com.apple.mediaservices.amskit.accounts.ICookieProvider r0 = getCookieProvider$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl access$getImpl(com.apple.mediaservices.amskit.accounts.AccountProvider r0) {
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r0 = r0.getImpl()
            return r0
    }

    private static final com.apple.mediaservices.amskit.accounts.ICookieProvider getCookieProvider$lambda$0(com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl r1) {
            com.apple.mediaservices.amskit.bindings.accounts.CookieProvider r0 = new com.apple.mediaservices.amskit.bindings.accounts.CookieProvider
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    private final com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl getImpl() {
            r1 = this;
            com.apple.mediaservices.amskit.AMSKit r1 = r1.amsKit
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1 = r1.getAccountProvider$AMSKit_fullRelease()
            java.lang.String r0 = "<get-accountProvider>(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public com.apple.mediaservices.amskit.accounts.MediaAccount createMediaAccount(com.apple.mediaservices.amskit.accounts.AccountIdentity r2) {
            r1 = this;
            java.lang.String r0 = "identity"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1 = r1.getImpl()
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = r2.getNative$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r1.createMediaAccount(r2)
            r0.<init>(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getActiveMediaAccount(java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r0 = r1.getImpl()
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r2 = r0.getActiveMediaAccount(r2)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1 = r1.getImpl()
            java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.AccountProviderKt.access$adapt(r2, r1, r3)
            return r1
    }

    public final java.lang.Object getActiveOrLocalMediaAccount(java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r0 = r1.getImpl()
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r2 = r0.getActiveOrLocalMediaAccount(r2)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1 = r1.getImpl()
            java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.AccountProviderKt.access$adapt(r2, r1, r3)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getCookieProvider(com.apple.mediaservices.amskit.accounts.MediaAccount r5, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.ICookieProvider>> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.mediaservices.amskit.accounts.AccountProvider.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.mediaservices.amskit.accounts.AccountProvider$getCookieProvider$1 r0 = (com.apple.mediaservices.amskit.accounts.AccountProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.AccountProvider$getCookieProvider$1 r0 = new com.apple.mediaservices.amskit.accounts.AccountProvider$getCookieProvider$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L4b
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r6 = r4.getImpl()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5 = r5.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask r5 = r6.getCookieProvider(r5)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r4 = r4.getImpl()
            r0.label = r3
            java.lang.Object r6 = r5.await(r4, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6
            O4.a r4 = new O4.a
            r5 = 4
            r4.<init>(r5)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r6, r4)
            return r4
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getLocalMediaAccount(java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r0 = r1.getImpl()
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r2 = r0.getLocalMediaAccount(r2)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1 = r1.getImpl()
            java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.AccountProviderKt.access$adapt(r2, r1, r3)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getMediaAccount(com.apple.mediaservices.amskit.accounts.AccountIdentity r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r0 = r1.getImpl()
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = r2.getNative$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask r2 = r0.getMediaAccount(r2)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1 = r1.getImpl()
            java.lang.Object r1 = com.apple.mediaservices.amskit.accounts.AccountProviderKt.access$adapt(r2, r1, r3)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object getMediaAccounts(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<java.util.List<com.apple.mediaservices.amskit.accounts.MediaAccount>>> r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amskit.accounts.AccountProvider.C42061
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amskit.accounts.AccountProvider$getMediaAccounts$1 r0 = (com.apple.mediaservices.amskit.accounts.AccountProvider.C42061) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.accounts.AccountProvider$getMediaAccounts$1 r0 = new com.apple.mediaservices.amskit.accounts.AccountProvider$getMediaAccounts$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)
            goto L47
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p020ai.r.b(r7)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r7 = r6.getImpl()
            com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask r7 = r7.getMediaAccounts()
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r6 = r6.getImpl()
            r0.label = r3
            java.lang.Object r7 = r7.await(r6, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            com.apple.mediaservices.amskit.bindings.Expected r7 = (com.apple.mediaservices.amskit.bindings.Expected) r7
            boolean r6 = r7 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r6 == 0) goto L7e
            com.apple.mediaservices.amskit.bindings.Expected$Success r7 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r7
            java.lang.Object r6 = r7.getValue()
            com.apple.mediaservices.amskit.bindings.IMediaAccountVector r6 = (com.apple.mediaservices.amskit.bindings.IMediaAccountVector) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            long r0 = r6.size()
            r2 = 0
        L60:
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto L77
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r4 = r6.toShared(r2)
            com.apple.mediaservices.amskit.accounts.MediaAccount r5 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            kotlin.jvm.internal.l.d(r4)
            r5.<init>(r4)
            r7.add(r5)
            r4 = 1
            long r2 = r2 + r4
            goto L60
        L77:
            com.apple.mediaservices.amskit.bindings.Expected$Companion r6 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r6 = r6.success(r7)
            return r6
        L7e:
            boolean r6 = r7 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r6 == 0) goto L8f
            com.apple.mediaservices.amskit.bindings.Expected$Failure r7 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r7
            com.apple.mediaservices.amskit.AMSException r6 = r7.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r7 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r6 = r7.failure(r6)
            return r6
        L8f:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
    }

    public final Qj.InterfaceC1832g<com.apple.mediaservices.amskit.accounts.AccountChangedSubject.AccountChangedEvent> observe() {
            r2 = this;
            com.apple.mediaservices.amskit.accounts.AccountProvider$observe$$inlined$observeAsFlow$1 r0 = new com.apple.mediaservices.amskit.accounts.AccountProvider$observe$$inlined$observeAsFlow$1
            r1 = 0
            r0.<init>(r1, r2)
            Qj.b r2 = com.apple.android.music.library3.Q0.h(r0)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object removeAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r0 = r1.getImpl()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r2.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.removeAccount(r2)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1 = r1.getImpl()
            java.lang.Object r1 = r2.await(r1, r3)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.accounts.IAccountProvider
    public java.lang.Object saveAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r2, com.apple.mediaservices.amskit.accounts.IAccountProvider.AccountSaveOption r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r4) {
            r1 = this;
            int[] r0 = com.apple.mediaservices.amskit.accounts.AccountProvider.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            if (r3 == r0) goto L17
            r0 = 2
            if (r3 != r0) goto L11
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.Create
            goto L19
        L11:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L17:
            com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$AccountSaveOption r3 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AccountSaveOption.Update
        L19:
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r0 = r1.getImpl()
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r2.getInternal$AMSKit_fullRelease()
            byte r3 = r3.value
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.saveAccount(r2, r3)
            com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1 = r1.getImpl()
            java.lang.Object r1 = r2.await(r1, r4)
            return r1
    }
}
