package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0086@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;", "", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "accountManager", "Lkotlin/Function0;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;", "getEnvironment", "", "appPackageName", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsfacade/internal/AccountManager;Loi/a;Ljava/lang/String;)V", "Landroid/os/Bundle;", "signInBundle", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "authContextFrom", "(Landroid/os/Bundle;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;", "authType", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onPageViewState", "Lcom/apple/mediaservices/amsfacade/ErrorCode;", "performUIAuth", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Landroid/os/Bundle;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSKit;", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "Lcom/apple/mediaservices/amsfacade/internal/AccountManager;", "Loi/a;", "Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService$delegate", "Lai/k;", "getIdMSBagService", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIAuthCoordinator {
    public static final int $stable = 8;
    private final com.apple.mediaservices.amsfacade.internal.AccountManager accountManager;
    private final com.apple.mediaservices.amskit.AMSKit amsKit;
    private final java.lang.String appPackageName;
    private final com.apple.mediaservices.amskit.AndroidBundleInfo bundleInfo;
    private final p308oi.a<com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> getEnvironment;
    private final p020ai.k idMSBagService$delegate;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/apple/mediaservices/amsfacade/ErrorCode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2", f = "UIAuthCoordinator.kt", l = {72, 193}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode>, java.lang.Object> {
        final /* synthetic */ com.apple.mediaservices.amsfacade.AmsApi.AuthType $authType;
        final /* synthetic */ android.content.Context $context;
        final /* synthetic */ p308oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> $onPageViewState;
        final /* synthetic */ Nj.G $scope;
        final /* synthetic */ android.os.Bundle $signInBundle;
        java.lang.Object L$0;
        int label;
        final /* synthetic */ com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator this$0;

        /* JADX INFO: renamed from: com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.mediaservices.amsfacade.AmsApi$AuthType[] r0 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Silent     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.SilentPreferred     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.mediaservices.amsfacade.AmsApi$AuthType r1 = com.apple.mediaservices.amsfacade.AmsApi.AuthType.Interactive     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.AnonymousClass2.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        public AnonymousClass2(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r1, android.content.Context r2, com.apple.mediaservices.amsfacade.AmsApi.AuthType r3, android.os.Bundle r4, Nj.G r5, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.AnonymousClass2> r7) {
                r0 = this;
                r0.this$0 = r1
                r0.$context = r2
                r0.$authType = r3
                r0.$signInBundle = r4
                r0.$scope = r5
                r0.$onPageViewState = r6
                r1 = 1
                r0.<init>(r1, r7)
                return
        }

        public static /* synthetic */ kotlin.Unit c(p308oi.l r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1) {
                kotlin.Unit r0 = invokeSuspend$lambda$0(r0, r1)
                return r0
        }

        private static final kotlin.Unit invokeSuspend$lambda$0(p308oi.l r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1) {
                r0.invoke(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r9) {
                r8 = this;
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2 r0 = new com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r1 = r8.this$0
                android.content.Context r2 = r8.$context
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r3 = r8.$authType
                android.os.Bundle r4 = r8.$signInBundle
                Nj.G r5 = r8.$scope
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r6 = r8.$onPageViewState
                r7 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2 r0 = (com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
                r23 = this;
                r0 = r23
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L28
                if (r2 == r4) goto L22
                if (r2 != r3) goto L1a
                java.lang.Object r0 = r0.L$0
                kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
                p020ai.r.b(r24)
                r2 = r0
                r0 = r24
                goto L101
            L1a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L22:
                p020ai.r.b(r24)
                r2 = r24
                goto L3b
            L28:
                p020ai.r.b(r24)
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r2 = r0.this$0
                com.apple.mediaservices.amsfacade.internal.AccountManager r2 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.access$getAccountManager$p(r2)
                r0.label = r4
                java.lang.Object r2 = r2.getActiveAccount$app_fuseRelease(r0)
                if (r2 != r1) goto L3b
                goto L100
            L3b:
                r11 = r2
                com.apple.mediaservices.amskit.accounts.MediaAccount r11 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r11
                android.content.Context r2 = r0.$context
                android.content.res.Resources r2 = r2.getResources()
                android.content.Context r5 = r0.$context
                java.lang.String r5 = r5.getPackageName()
                java.lang.String r6 = "isTablet"
                java.lang.String r7 = "bool"
                int r2 = r2.getIdentifier(r6, r7, r5)
                if (r2 == 0) goto L64
                android.content.Context r5 = r0.$context
                android.content.res.Resources r5 = r5.getResources()
                boolean r2 = r5.getBoolean(r2)
                if (r2 == 0) goto L64
                com.apple.mediaservices.amsuikit.pageview.Platform r2 = com.apple.mediaservices.amsuikit.pageview.Platform.Tablet
            L62:
                r12 = r2
                goto L67
            L64:
                com.apple.mediaservices.amsuikit.pageview.Platform r2 = com.apple.mediaservices.amsuikit.pageview.Platform.Phone
                goto L62
            L67:
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r2 = r0.this$0
                oi.a r2 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.access$getGetEnvironment$p(r2)
                java.lang.Object r2 = r2.invoke()
                com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r2 = (com.apple.mediaservices.amskit.idms.IdMSBagService.Environment) r2
                com.apple.mediaservices.amskit.bag.BagService$Companion r5 = com.apple.mediaservices.amskit.bag.BagService.Companion
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r6 = r0.this$0
                com.apple.mediaservices.amskit.AMSKit r6 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.access$getAmsKit$p(r6)
                r7 = 0
                r8 = 0
                r9 = 6
                r10 = 0
                com.apple.mediaservices.amskit.bag.BagService r9 = com.apple.mediaservices.amskit.bag.BagService.Companion.invoke$default(r5, r6, r7, r8, r9, r10)
                com.apple.mediaservices.amsfacade.AmsApi$AuthType r5 = r0.$authType
                int[] r6 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.AnonymousClass2.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r6[r5]
                if (r5 == r4) goto La0
                if (r5 == r3) goto L9d
                r4 = 3
                if (r5 != r4) goto L97
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r4 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Interactive
                goto La2
            L97:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
            L9d:
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r4 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.SilentPreferred
                goto La2
            La0:
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r4 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Silent
            La2:
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r5 = r0.this$0
                android.os.Bundle r6 = r0.$signInBundle
                com.apple.mediaservices.amskit.authentication.AuthContext r18 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.access$authContextFrom(r5, r6)
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r5 = r0.this$0
                com.apple.mediaservices.amskit.AMSKit r8 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.access$getAmsKit$p(r5)
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r5 = r0.this$0
                com.apple.mediaservices.amskit.idms.IdMSBagService r10 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator.access$getIdMSBagService(r5)
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1 r13 = new com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1
                r13.<init>(r9)
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r5 = new com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options
                android.content.Context r6 = r0.$context
                Nj.G r7 = r0.$scope
                r19 = 0
                r20 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r21 = 28416(0x6f00, float:3.9819E-41)
                r22 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
                java.util.Objects.toString(r2)
                java.util.Objects.toString(r12)
                java.util.Objects.toString(r4)
                kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
                r2.<init>()
                com.apple.mediaservices.amsfacade.ErrorCode r6 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r7 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
                r8 = 0
                r9 = 0
                r10 = 6
                r11 = 0
                r6.<init>(r7, r8, r9, r10, r11)
                r2.f62969a = r6
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask r6 = com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.INSTANCE
                oi.l<com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r7 = r0.$onPageViewState
                com.apple.mediaservices.amsfacade.internal.a r8 = new com.apple.mediaservices.amsfacade.internal.a
                r8.<init>(r7)
                r0.L$0 = r2
                r0.label = r3
                java.lang.Object r0 = r6.perform(r5, r4, r8, r0)
                if (r0 != r1) goto L101
            L100:
                return r1
            L101:
                com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
                boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                if (r1 == 0) goto L11d
                com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
                java.lang.Object r0 = r0.getValue()
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r0
                com.apple.mediaservices.amsfacade.ErrorCode r3 = new com.apple.mediaservices.amsfacade.ErrorCode
                com.apple.mediaservices.amsfacade.Error r4 = com.apple.mediaservices.amsfacade.Error.Success
                r5 = 0
                r6 = 0
                r7 = 6
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                r2.f62969a = r3
                goto L12d
            L11d:
                boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                if (r1 == 0) goto L130
                com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
                com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
                com.apple.mediaservices.amsfacade.ErrorCode r0 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.mapAmsException(r0)
                r2.f62969a = r0
            L12d:
                T r0 = r2.f62969a
                return r0
            L130:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
        }
    }

    public UIAuthCoordinator(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, com.apple.mediaservices.amsfacade.internal.AccountManager r4, p308oi.a<? extends com.apple.mediaservices.amskit.idms.IdMSBagService.Environment> r5, java.lang.String r6) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "accountManager"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "getEnvironment"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "appPackageName"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.amsKit = r2
            r1.bundleInfo = r3
            r1.accountManager = r4
            r1.getEnvironment = r5
            r1.appPackageName = r6
            Sa.t r2 = new Sa.t
            r3 = 5
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.idMSBagService$delegate = r2
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSBagService a(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0) {
            com.apple.mediaservices.amskit.idms.IdMSBagService r0 = idMSBagService_delegate$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthContext access$authContextFrom(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0, android.os.Bundle r1) {
            com.apple.mediaservices.amskit.authentication.AuthContext r0 = r0.authContextFrom(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amsfacade.internal.AccountManager access$getAccountManager$p(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0) {
            com.apple.mediaservices.amsfacade.internal.AccountManager r0 = r0.accountManager
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.AMSKit access$getAmsKit$p(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0) {
            com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
            return r0
    }

    public static final /* synthetic */ p308oi.a access$getGetEnvironment$p(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0) {
            oi.a<com.apple.mediaservices.amskit.idms.IdMSBagService$Environment> r0 = r0.getEnvironment
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.idms.IdMSBagService access$getIdMSBagService(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r0) {
            com.apple.mediaservices.amskit.idms.IdMSBagService r0 = r0.getIdMSBagService()
            return r0
    }

    private final com.apple.mediaservices.amskit.authentication.AuthContext authContextFrom(android.os.Bundle r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L8
            java.util.Set r0 = r3.keySet()
            goto L9
        L8:
            r0 = r2
        L9:
            java.util.Objects.toString(r0)
            if (r3 == 0) goto L15
            java.lang.String r0 = "intent_key_auth_context"
            java.lang.String r0 = r3.getString(r0)
            goto L16
        L15:
            r0 = r2
        L16:
            java.lang.String r1 = "cipCarrier"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L25
            com.apple.mediaservices.amskit.authentication.AuthContext$Companion r2 = com.apple.mediaservices.amskit.authentication.AuthContext.Companion
            com.apple.mediaservices.amskit.authentication.AuthContext r2 = r2.organic()
            return r2
        L25:
            java.lang.String r0 = "url"
            java.lang.String r3 = r3.getString(r0)
            if (r3 == 0) goto L39
            android.net.Uri r3 = android.net.Uri.parse(r3)
            if (r3 == 0) goto L39
            java.lang.String r2 = "token"
            java.lang.String r2 = r3.getQueryParameter(r2)
        L39:
            com.apple.mediaservices.amskit.authentication.AuthContext$Companion r3 = com.apple.mediaservices.amskit.authentication.AuthContext.Companion
            com.apple.mediaservices.amskit.authentication.AuthContext r2 = r3.cip(r2)
            return r2
    }

    private final com.apple.mediaservices.amskit.idms.IdMSBagService getIdMSBagService() {
            r0 = this;
            ai.k r0 = r0.idMSBagService$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.mediaservices.amskit.idms.IdMSBagService r0 = (com.apple.mediaservices.amskit.idms.IdMSBagService) r0
            return r0
    }

    private static final com.apple.mediaservices.amskit.idms.IdMSBagService idMSBagService_delegate$lambda$0(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r2) {
            com.apple.mediaservices.amskit.idms.IdMSBagService r0 = new com.apple.mediaservices.amskit.idms.IdMSBagService
            com.apple.mediaservices.amskit.AMSKit r1 = r2.amsKit
            oi.a<com.apple.mediaservices.amskit.idms.IdMSBagService$Environment> r2 = r2.getEnvironment
            java.lang.Object r2 = r2.invoke()
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r2 = (com.apple.mediaservices.amskit.idms.IdMSBagService.Environment) r2
            r0.<init>(r1, r2)
            return r0
    }

    public static /* synthetic */ java.lang.Object performUIAuth$default(com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator r7, android.content.Context r8, Nj.G r9, com.apple.mediaservices.amsfacade.AmsApi.AuthType r10, android.os.Bundle r11, p308oi.l r12, kotlin.coroutines.Continuation r13, int r14, java.lang.Object r15) {
            r14 = r14 & 8
            if (r14 == 0) goto L5
            r11 = 0
        L5:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            java.lang.Object r7 = r0.performUIAuth(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public final java.lang.Object performUIAuth(android.content.Context r9, Nj.G r10, com.apple.mediaservices.amsfacade.AmsApi.AuthType r11, android.os.Bundle r12, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsfacade.ErrorCode> r14) {
            r8 = this;
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2 r0 = new com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2
            r7 = 0
            r1 = r8
            r2 = r9
            r5 = r10
            r3 = r11
            r4 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r8 = com.apple.mediaservices.amsfacade.internal.ErrorMappingKt.apiExceptionToErrorCode(r0, r14)
            return r8
    }
}
