package com.apple.android.music.account;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001YB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u0018J-\u0010 \u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010\u0018J%\u0010$\u001a\u00020\u00112\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\u00112\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e¢\u0006\u0004\b(\u0010%J!\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\u0011H\u0014¢\u0006\u0004\b*\u0010\u0018J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b+\u0010\u0013J\r\u0010,\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0018J\r\u0010-\u001a\u00020\u0011¢\u0006\u0004\b-\u0010\u0018J\u0015\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0013R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n098\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00108R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0006¢\u0006\f\n\u0004\bB\u0010;\u001a\u0004\bC\u0010=R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u00108R\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020\u0006098\u0006¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u0010=R\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\"\u0010N\u001a\u0010\u0012\f\u0012\n M*\u0004\u0018\u00010\u001a0\u001a0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001a0P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR*\u0010U\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR*\u0010W\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010V¨\u0006Z"}, d2 = {"Lcom/apple/android/music/account/DialogConnectorViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "authentication", "standard", "commerceWebView", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "amsAuthType", "isAnyDialogVisible", "(ZZZLcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)Z", "()Z", "Lg7/a;", "dialogState", "", "showAuthenticationDialog", "(Lg7/a;)V", "authType", "showAMSAuthWithType", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V", "hideAMSAuthWithType", "()V", "hideAuthenticationDialog", "", "url", "Lkotlin/Function1;", "Lyb/d;", "Lcom/apple/android/music/bootstrapper/storeapi/ProtocolDialogActionCallback;", "dialogActionCallback", "showCommerceWebDialog", "(Ljava/lang/String;Loi/l;)V", "hideCommerceWebDialog", "callback", "setPendingCommerceWebViewCallback", "(Loi/l;)V", "consumePendingCommerceWebViewCallback", "()Loi/l;", "setPendingPrivacySplashCallback", "consumePendingPrivacySplashCallback", "onCleared", "showAuthFlowDialog", "hideAuthFlowDialog", "cancelAction", "Lyb/b;", "buttonSelected", "continueStandardDialog", "(Lyb/b;)V", "Lg7/a;", "getDialogState", "()Lg7/a;", "setDialogState", "LQj/j0;", "_shouldShowAuthenticationDialog", "LQj/j0;", "LQj/x0;", "shouldShowAuthenticationDialog", "LQj/x0;", "getShouldShowAuthenticationDialog", "()LQj/x0;", "_shouldShowAMSAuthWithType", "shouldShowAMSAuthWithType", "getShouldShowAMSAuthWithType", "_shouldShowStandardDialog", "shouldShowStandardDialog", "getShouldShowStandardDialog", "_shouldShowCommerceWebView", "shouldShowCommerceWebView", "getShouldShowCommerceWebView", "LQj/g;", "anyDialogVisible", "LQj/g;", "getAnyDialogVisible", "()LQj/g;", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "_commerceUrl", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "commerceUrl", "Landroidx/lifecycle/H;", "getCommerceUrl", "()Landroidx/lifecycle/H;", "pendingPrivacySplashCallback", "Loi/l;", "pendingCommerceWebViewCallback", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogConnectorViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.account.DialogConnectorViewModel.a Companion = null;
    private static final java.lang.String TAG = "DialogConnectorViewModel";
    private final androidx.lifecycle.MutableLiveData<java.lang.String> _commerceUrl;
    private final Qj.j0<com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type> _shouldShowAMSAuthWithType;
    private final Qj.j0<java.lang.Boolean> _shouldShowAuthenticationDialog;
    private final Qj.j0<java.lang.Boolean> _shouldShowCommerceWebView;
    private final Qj.j0<java.lang.Boolean> _shouldShowStandardDialog;
    private final Qj.InterfaceC1832g<java.lang.Boolean> anyDialogVisible;
    private final androidx.lifecycle.H<java.lang.String> commerceUrl;
    private p139g7.a dialogState;
    private p308oi.l<? super p496yb.d, kotlin.Unit> pendingCommerceWebViewCallback;
    private p308oi.l<? super p496yb.d, kotlin.Unit> pendingPrivacySplashCallback;
    private final Qj.x0<com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type> shouldShowAMSAuthWithType;
    private final Qj.x0<java.lang.Boolean> shouldShowAuthenticationDialog;
    private final Qj.x0<java.lang.Boolean> shouldShowCommerceWebView;
    private final Qj.x0<java.lang.Boolean> shouldShowStandardDialog;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.account.DialogConnectorViewModel$anyDialogVisible$1", f = "DialogConnectorViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.s<java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f38291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f38292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f38293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type f38294d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.account.DialogConnectorViewModel f38295e;

        public b(com.apple.android.music.account.DialogConnectorViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.account.DialogConnectorViewModel.b> r2) {
                r0 = this;
                r0.f38295e = r1
                r1 = 5
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                boolean r4 = r3.f38291a
                boolean r0 = r3.f38292b
                boolean r1 = r3.f38293c
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r2 = r3.f38294d
                com.apple.android.music.account.DialogConnectorViewModel r3 = r3.f38295e
                boolean r3 = com.apple.android.music.account.DialogConnectorViewModel.access$isAnyDialogVisible(r3, r4, r0, r1, r2)
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                return r3
        }

        @Override // p308oi.s
        public final java.lang.Object k(java.lang.Boolean r2, java.lang.Boolean r3, java.lang.Boolean r4, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
                r1 = this;
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r5 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type) r5
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                com.apple.android.music.account.DialogConnectorViewModel$b r0 = new com.apple.android.music.account.DialogConnectorViewModel$b
                com.apple.android.music.account.DialogConnectorViewModel r1 = r1.f38295e
                r0.<init>(r1, r6)
                r0.f38291a = r2
                r0.f38292b = r3
                r0.f38293c = r4
                r0.f38294d = r5
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.account.DialogConnectorViewModel$continueStandardDialog$1", f = "DialogConnectorViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.account.DialogConnectorViewModel f38296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p496yb.b f38297b;

        public c(com.apple.android.music.account.DialogConnectorViewModel r1, p496yb.b r2, kotlin.coroutines.Continuation<? super com.apple.android.music.account.DialogConnectorViewModel.c> r3) {
                r0 = this;
                r0.f38296a = r1
                r0.f38297b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.account.DialogConnectorViewModel$c r2 = new com.apple.android.music.account.DialogConnectorViewModel$c
                com.apple.android.music.account.DialogConnectorViewModel r0 = r1.f38296a
                yb.b r1 = r1.f38297b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.account.DialogConnectorViewModel$c r0 = (com.apple.android.music.account.DialogConnectorViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                com.apple.android.music.account.DialogConnectorViewModel r4 = r3.f38296a
                g7.a r4 = r4.getDialogState()
                if (r4 == 0) goto L2c
                yb.b r3 = r3.f38297b
                yb.d r0 = new yb.d
                bi.y r1 = p042bi.y.f36259a
                r0.<init>()
                yb.d$a r2 = yb.d.a.None
                java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                r2.<init>()
                r0.f85201b = r2
                r0.f85200a = r3
                java.util.LinkedHashMap r3 = p042bi.H.B(r1)
                r0.f85201b = r3
                oi.l<yb.d, kotlin.Unit> r3 = r4.f58652b
                r3.invoke(r0)
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            com.apple.android.music.account.DialogConnectorViewModel$a r0 = new com.apple.android.music.account.DialogConnectorViewModel$a
            r0.<init>()
            com.apple.android.music.account.DialogConnectorViewModel.Companion = r0
            return
    }

    public DialogConnectorViewModel(android.app.Application r7) {
            r6 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r7, r0)
            r6.<init>(r7)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            Qj.y0 r0 = Qj.z0.a(r7)
            r6._shouldShowAuthenticationDialog = r0
            Qj.l0 r1 = com.apple.android.music.library3.Q0.f(r0)
            r6.shouldShowAuthenticationDialog = r1
            r1 = 0
            Qj.y0 r2 = Qj.z0.a(r1)
            r6._shouldShowAMSAuthWithType = r2
            Qj.l0 r3 = com.apple.android.music.library3.Q0.f(r2)
            r6.shouldShowAMSAuthWithType = r3
            Qj.y0 r3 = Qj.z0.a(r7)
            r6._shouldShowStandardDialog = r3
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r3)
            r6.shouldShowStandardDialog = r4
            Qj.y0 r7 = Qj.z0.a(r7)
            r6._shouldShowCommerceWebView = r7
            Qj.l0 r4 = com.apple.android.music.library3.Q0.f(r7)
            r6.shouldShowCommerceWebView = r4
            com.apple.android.music.account.DialogConnectorViewModel$b r4 = new com.apple.android.music.account.DialogConnectorViewModel$b
            r4.<init>(r6, r1)
            r1 = 4
            Qj.g[] r1 = new Qj.InterfaceC1832g[r1]
            r5 = 0
            r1[r5] = r0
            r0 = 1
            r1[r0] = r3
            r0 = 2
            r1[r0] = r7
            r7 = 3
            r1[r7] = r2
            Qj.e0 r7 = new Qj.e0
            r7.<init>(r1, r4)
            r6.anyDialogVisible = r7
            androidx.lifecycle.MutableLiveData r7 = new androidx.lifecycle.MutableLiveData
            java.lang.String r0 = ""
            r7.<init>(r0)
            r6._commerceUrl = r7
            r6.commerceUrl = r7
            return
    }

    public static final /* synthetic */ boolean access$isAnyDialogVisible(com.apple.android.music.account.DialogConnectorViewModel r0, boolean r1, boolean r2, boolean r3, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r4) {
            boolean r0 = r0.isAnyDialogVisible(r1, r2, r3, r4)
            return r0
    }

    private final boolean isAnyDialogVisible(boolean r1, boolean r2, boolean r3, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r4) {
            r0 = this;
            if (r1 != 0) goto Lb
            if (r2 != 0) goto Lb
            if (r3 != 0) goto Lb
            if (r4 == 0) goto L9
            goto Lb
        L9:
            r0 = 0
            return r0
        Lb:
            r0 = 1
            return r0
    }

    public final void cancelAction() {
            r2 = this;
            g7.a r2 = r2.dialogState
            if (r2 == 0) goto L11
            yb.d r0 = new yb.d
            r0.<init>()
            r1 = 1
            r0.f85202c = r1
            oi.l<yb.d, kotlin.Unit> r2 = r2.f58652b
            r2.invoke(r0)
        L11:
            return
    }

    public final p308oi.l<p496yb.d, kotlin.Unit> consumePendingCommerceWebViewCallback() {
            r2 = this;
            oi.l<? super yb.d, kotlin.Unit> r0 = r2.pendingCommerceWebViewCallback
            r1 = 0
            r2.pendingCommerceWebViewCallback = r1
            return r0
    }

    public final p308oi.l<p496yb.d, kotlin.Unit> consumePendingPrivacySplashCallback() {
            r2 = this;
            oi.l<? super yb.d, kotlin.Unit> r0 = r2.pendingPrivacySplashCallback
            r1 = 0
            r2.pendingPrivacySplashCallback = r1
            return r0
    }

    public final void continueStandardDialog(p496yb.b r4) {
            r3 = this;
            java.lang.String r0 = "buttonSelected"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.account.DialogConnectorViewModel$c r1 = new com.apple.android.music.account.DialogConnectorViewModel$c
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final Qj.InterfaceC1832g<java.lang.Boolean> getAnyDialogVisible() {
            r0 = this;
            Qj.g<java.lang.Boolean> r0 = r0.anyDialogVisible
            return r0
    }

    public final androidx.lifecycle.H<java.lang.String> getCommerceUrl() {
            r0 = this;
            androidx.lifecycle.H<java.lang.String> r0 = r0.commerceUrl
            return r0
    }

    public final p139g7.a getDialogState() {
            r0 = this;
            g7.a r0 = r0.dialogState
            return r0
    }

    public final Qj.x0<com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type> getShouldShowAMSAuthWithType() {
            r0 = this;
            Qj.x0<com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type> r0 = r0.shouldShowAMSAuthWithType
            return r0
    }

    public final Qj.x0<java.lang.Boolean> getShouldShowAuthenticationDialog() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.shouldShowAuthenticationDialog
            return r0
    }

    public final Qj.x0<java.lang.Boolean> getShouldShowCommerceWebView() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.shouldShowCommerceWebView
            return r0
    }

    public final Qj.x0<java.lang.Boolean> getShouldShowStandardDialog() {
            r0 = this;
            Qj.x0<java.lang.Boolean> r0 = r0.shouldShowStandardDialog
            return r0
    }

    public final void hideAMSAuthWithType() {
            r1 = this;
            Qj.j0<com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type> r1 = r1._shouldShowAMSAuthWithType
            r0 = 0
            r1.setValue(r0)
            return
    }

    public final void hideAuthFlowDialog() {
            r2 = this;
            Qj.j0<java.lang.Boolean> r0 = r2._shouldShowStandardDialog
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            r0 = 0
            r2.dialogState = r0
            return
    }

    public final void hideAuthenticationDialog() {
            r1 = this;
            Qj.j0<java.lang.Boolean> r1 = r1._shouldShowAuthenticationDialog
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            return
    }

    public final void hideCommerceWebDialog() {
            r3 = this;
            oi.l r0 = r3.consumePendingCommerceWebViewCallback()
            if (r0 == 0) goto L11
            yb.d r1 = new yb.d
            r1.<init>()
            r2 = 1
            r1.f85202c = r2
            r0.invoke(r1)
        L11:
            Qj.j0<java.lang.Boolean> r0 = r3._shouldShowCommerceWebView
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            androidx.lifecycle.MutableLiveData<java.lang.String> r3 = r3._commerceUrl
            java.lang.String r0 = ""
            com.apple.android.music.utils.ExtensionsKt.x(r3, r0)
            return
    }

    public final boolean isAnyDialogVisible() {
            r4 = this;
            Qj.j0<java.lang.Boolean> r0 = r4._shouldShowAuthenticationDialog
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            Qj.j0<java.lang.Boolean> r1 = r4._shouldShowStandardDialog
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            Qj.j0<java.lang.Boolean> r2 = r4._shouldShowCommerceWebView
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            Qj.j0<com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type> r3 = r4._shouldShowAMSAuthWithType
            java.lang.Object r3 = r3.getValue()
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r3 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type) r3
            boolean r4 = r4.isAnyDialogVisible(r0, r1, r2, r3)
            return r4
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r3 = this;
            super.onCleared()
            oi.l r0 = r3.consumePendingPrivacySplashCallback()
            r1 = 1
            if (r0 == 0) goto L14
            yb.d r2 = new yb.d
            r2.<init>()
            r2.f85202c = r1
            r0.invoke(r2)
        L14:
            oi.l r3 = r3.consumePendingCommerceWebViewCallback()
            if (r3 == 0) goto L24
            yb.d r0 = new yb.d
            r0.<init>()
            r0.f85202c = r1
            r3.invoke(r0)
        L24:
            return
    }

    public final void setDialogState(p139g7.a r1) {
            r0 = this;
            r0.dialogState = r1
            return
    }

    public final void setPendingCommerceWebViewCallback(p308oi.l<? super p496yb.d, kotlin.Unit> r4) {
            r3 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r4, r0)
            oi.l<? super yb.d, kotlin.Unit> r0 = r3.pendingCommerceWebViewCallback
            if (r0 == 0) goto L14
            yb.d r1 = new yb.d
            r1.<init>()
            r2 = 1
            r1.f85202c = r2
            r0.invoke(r1)
        L14:
            r3.pendingCommerceWebViewCallback = r4
            return
    }

    public final void setPendingPrivacySplashCallback(p308oi.l<? super p496yb.d, kotlin.Unit> r4) {
            r3 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r4, r0)
            oi.l<? super yb.d, kotlin.Unit> r0 = r3.pendingPrivacySplashCallback
            if (r0 == 0) goto L14
            yb.d r1 = new yb.d
            r1.<init>()
            r2 = 1
            r1.f85202c = r2
            r0.invoke(r1)
        L14:
            r3.pendingPrivacySplashCallback = r4
            return
    }

    public final void showAMSAuthWithType(com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r2) {
            r1 = this;
            java.lang.String r0 = "authType"
            kotlin.jvm.internal.l.g(r2, r0)
            Qj.j0<com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type> r1 = r1._shouldShowAMSAuthWithType
            r1.setValue(r2)
            return
    }

    public final void showAuthFlowDialog(p139g7.a r2) {
            r1 = this;
            java.lang.String r0 = "dialogState"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.dialogState = r2
            Qj.j0<java.lang.Boolean> r1 = r1._shouldShowStandardDialog
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.setValue(r2)
            return
    }

    public final void showAuthenticationDialog(p139g7.a r1) {
            r0 = this;
            r0.dialogState = r1
            Qj.j0<java.lang.Boolean> r0 = r0._shouldShowAuthenticationDialog
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            return
    }

    public final void showCommerceWebDialog(java.lang.String r2, p308oi.l<? super p496yb.d, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "dialogActionCallback"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.setPendingCommerceWebViewCallback(r3)
            Qj.j0<java.lang.Boolean> r3 = r1._shouldShowCommerceWebView
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r3.setValue(r0)
            androidx.lifecycle.MutableLiveData<java.lang.String> r1 = r1._commerceUrl
            com.apple.android.music.utils.ExtensionsKt.x(r1, r2)
            return
    }
}
