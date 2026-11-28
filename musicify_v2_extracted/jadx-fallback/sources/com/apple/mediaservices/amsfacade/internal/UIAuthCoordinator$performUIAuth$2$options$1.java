package com.apple.mediaservices.amsfacade.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"com/apple/mediaservices/amsfacade/internal/UIAuthCoordinator$performUIAuth$2$options$1", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "handleOpenUrl", "", "url", "Ljava/net/URL;", "(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "presentPrivacySplash", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "privacyIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIAuthCoordinator$performUIAuth$2$options$1 implements com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler {
    final /* synthetic */ com.apple.mediaservices.amskit.bag.BagService $bagService;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type[] r0 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r1 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Web     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r1 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.Dynamic     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r1 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type.WebLegacy     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public UIAuthCoordinator$performUIAuth$2$options$1(com.apple.mediaservices.amskit.bag.BagService r1) {
            r0 = this;
            r0.$bagService = r1
            r0.<init>()
            return
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler
    @p020ai.InterfaceC2824d
    public java.lang.Object handleAuthentication(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.authentication.AuthenticateResult> r2) {
            r0 = this;
            java.lang.Object r0 = com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler.DefaultImpls.handleAuthentication(r0, r1, r2)
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler
    public java.lang.Object handleOpenUrl(java.net.URL r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1
            if (r0 == 0) goto L14
            r0 = r12
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 r0 = (com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1 r0 = new com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$1
            r0.<init>(r10, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r5.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.label
            r8 = 2
            r9 = 1
            if (r1 == 0) goto L4e
            if (r1 == r9) goto L3d
            if (r1 != r8) goto L35
            java.lang.Object r10 = r5.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r10 = r5.L$0
            java.net.URL r10 = (java.net.URL) r10
            p020ai.r.b(r12)
            goto Lf2
        L35:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3d:
            java.lang.Object r10 = r5.L$2
            r11 = r10
            java.net.URL r11 = (java.net.URL) r11
            java.lang.Object r10 = r5.L$1
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher r10 = (com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher) r10
            java.lang.Object r1 = r5.L$0
            java.net.URL r1 = (java.net.URL) r1
            p020ai.r.b(r12)
            goto L71
        L4e:
            p020ai.r.b(r12)
            java.util.Objects.toString(r11)
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher r12 = com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.INSTANCE
            com.apple.mediaservices.amskit.bag.BagService r1 = r10.$bagService
            r5.L$0 = r11
            r5.L$1 = r12
            r5.L$2 = r11
            r5.label = r9
            r6 = 7
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            java.lang.Object r10 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r1, r2, r3, r4, r5, r6, r7)
            if (r10 != r0) goto L6d
            goto Lf1
        L6d:
            r1 = r12
            r12 = r10
            r10 = r1
            r1 = r11
        L71:
            com.apple.mediaservices.amskit.bindings.Expected r12 = (com.apple.mediaservices.amskit.bindings.Expected) r12
            java.lang.Object r12 = r12.getOrThrow()
            com.apple.mediaservices.amskit.bag.Bag r12 = (com.apple.mediaservices.amskit.bag.Bag) r12
            com.apple.mediaservices.amskit.bindings.Expected r10 = r10.match(r11, r12)
            java.lang.Object r10 = r10.getOrThrow()
            com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher$Type r10 = (com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher.Type) r10
            int[] r11 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1.WhenMappings.$EnumSwitchMapping$0
            int r10 = r10.ordinal()
            r10 = r11[r10]
            if (r10 == r9) goto Lfb
            if (r10 == r8) goto Lfb
            r11 = 3
            if (r10 != r11) goto Lf5
            java.lang.String r10 = r1.toString()
            java.lang.String r11 = "toString(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            android.net.Uri r10 = android.net.Uri.parse(r10)
            java.lang.String r11 = r1.toString()
            r1.toString()
            java.lang.String r12 = "action"
            java.lang.String r12 = r10.getQueryParameter(r12)
            java.lang.String r2 = "account"
            boolean r12 = kotlin.jvm.internal.l.c(r12, r2)
            if (r12 == 0) goto Lba
            java.lang.String r11 = "url"
            java.lang.String r11 = r10.getQueryParameter(r11)
        Lba:
            if (r11 != 0) goto Lc2
            r1.toString()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lc2:
            r5.L$0 = r1
            r5.L$1 = r11
            r10 = 0
            r5.L$2 = r10
            r5.label = r8
            Nj.l r10 = new Nj.l
            kotlin.coroutines.Continuation r12 = com.apple.android.music.library3.W.c(r5)
            r10.<init>(r9, r12)
            r10.s()
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$1 r12 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$1.INSTANCE
            r10.u(r12)
            Pj.c r12 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.S r12 = new com.apple.android.music.utils.S
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2 r2 = new com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$handleOpenUrl$2$2
            r2.<init>(r1, r10)
            r12.<init>(r11, r2)
            com.apple.android.music.utils.W.a(r12)
            java.lang.Object r10 = r10.r()
            if (r10 != r0) goto Lf2
        Lf1:
            return r0
        Lf2:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lf5:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
        Lfb:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler
    public java.lang.Object presentPrivacySplash(java.lang.String r10, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle>> r11) {
            r9 = this;
            java.lang.String r9 = "com.apple.onboarding.appleid"
            boolean r9 = kotlin.jvm.internal.l.c(r10, r9)
            if (r9 != 0) goto L24
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notSupported
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            java.lang.String r11 = "Privacy splash not yet supported for identifier = "
            java.lang.String r3 = A.b.e(r11, r10)
            r5 = 0
            r6 = 0
            r4 = 0
            r7 = 56
            r8 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            com.apple.mediaservices.amskit.bindings.Expected r9 = r9.failure(r0)
            return r9
        L24:
            Nj.l r9 = new Nj.l
            kotlin.coroutines.Continuation r11 = com.apple.android.music.library3.W.c(r11)
            r0 = 1
            r9.<init>(r0, r11)
            r9.s()
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1 r11 = com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$1.INSTANCE
            r9.u(r11)
            Pj.c r11 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.U r11 = new com.apple.android.music.utils.U
            com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$2 r0 = new com.apple.mediaservices.amsfacade.internal.UIAuthCoordinator$performUIAuth$2$options$1$presentPrivacySplash$2$2
            r0.<init>(r10, r9)
            r11.<init>(r0)
            com.apple.android.music.utils.W.a(r11)
            java.lang.Object r9 = r9.r()
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            return r9
    }
}
