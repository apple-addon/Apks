package com.apple.android.music.amplify;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AmplifyRedeemCodeFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f38311k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.AbstractC5989l4 f38312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.widget.ImageView f38313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextButton f38314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomEditText f38315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f38316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.widget.ImageView f38317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextButton f38318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38319h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.String f38320j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.amplify.AmplifyRedeemCodeFragment f38321a;

        public a(com.apple.android.music.amplify.AmplifyRedeemCodeFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38321a = r1
                return
        }

        public final void a() {
                r0 = this;
                com.apple.android.music.amplify.AmplifyRedeemCodeFragment r0 = r0.f38321a
                r0.finish()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.amplify.AmplifyRedeemCodeFragment f38322a;

        public b(com.apple.android.music.amplify.AmplifyRedeemCodeFragment r1) {
                r0 = this;
                r0.f38322a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.amplify.AmplifyRedeemCodeFragment r0 = r0.f38322a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.amplify.AmplifyRedeemCodeFragment.b f38323a;

        public c(com.apple.android.music.amplify.AmplifyRedeemCodeFragment.b r1) {
                r0 = this;
                r0.f38323a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.amplify.AmplifyRedeemCodeFragment$b r0 = r0.f38323a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38324a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f38324a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f38324a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38325a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f38325a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f38325a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.amplify.AmplifyRedeemCodeFragment f38326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38327b;

        public f(com.apple.android.music.amplify.AmplifyRedeemCodeFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f38326a = r1
                r0.f38327b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f38327b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.amplify.AmplifyRedeemCodeFragment r2 = r2.f38326a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public AmplifyRedeemCodeFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment$b r0 = new com.apple.android.music.amplify.AmplifyRedeemCodeFragment$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment$c r2 = new com.apple.android.music.amplify.AmplifyRedeemCodeFragment$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.amplify.AmplifyLoadingViewModel> r2 = com.apple.android.music.amplify.AmplifyLoadingViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment$d r2 = new com.apple.android.music.amplify.AmplifyRedeemCodeFragment$d
            r2.<init>(r0)
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment$e r3 = new com.apple.android.music.amplify.AmplifyRedeemCodeFragment$e
            r3.<init>(r0)
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment$f r4 = new com.apple.android.music.amplify.AmplifyRedeemCodeFragment$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f38319h = r0
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final com.apple.android.music.common.views.Loader getLoader() {
            r0 = this;
            com.apple.android.music.common.views.Loader r0 = r0.f38316e
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onCreateView(r4, r5, r6)
            q8.W2 r6 = androidx.databinding.g.f30585b
            r0 = 2131558968(0x7f0d0238, float:1.8743267E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r4, r0, r5, r1, r6)
            q8.l4 r4 = (p338q8.AbstractC5989l4) r4
            r3.f38312a = r4
            r5 = 0
            java.lang.String r6 = "mBinding"
            if (r4 == 0) goto La5
            q8.f4 r0 = r4.f72852a0
            com.apple.android.music.common.views.CustomTextView r0 = r0.f72306X
            q8.h4 r1 = r4.f72850Y
            android.widget.ImageView r2 = r1.f72514X
            r3.f38313b = r2
            com.apple.android.music.common.views.CustomTextButton r2 = r1.f72516Z
            r3.f38314c = r2
            com.apple.android.music.common.views.CustomEditText r1 = r1.f72517a0
            r3.f38315d = r1
            com.apple.android.music.common.views.Loader r1 = r4.f72849X
            r3.f38316e = r1
            q8.j4 r4 = r4.f72851Z
            android.widget.ImageView r1 = r4.f72702Z
            r3.f38317f = r1
            com.apple.android.music.common.views.CustomTextButton r4 = r4.f72703a0
            r3.f38318g = r4
            if (r0 == 0) goto L45
            a7.e r4 = new a7.e
            r4.<init>(r3)
            r0.setOnClickListener(r4)
        L45:
            android.widget.ImageView r4 = r3.f38313b
            if (r4 == 0) goto L52
            a7.f r0 = new a7.f
            r1 = 0
            r0.<init>(r3, r1)
            r4.setOnClickListener(r0)
        L52:
            android.widget.ImageView r4 = r3.f38317f
            if (r4 == 0) goto L5f
            a7.g r0 = new a7.g
            r1 = 0
            r0.<init>(r3, r1)
            r4.setOnClickListener(r0)
        L5f:
            com.apple.android.music.common.views.CustomTextButton r4 = r3.f38318g
            if (r4 == 0) goto L6c
            a7.h r0 = new a7.h
            r1 = 0
            r0.<init>(r3, r1)
            r4.setOnClickListener(r0)
        L6c:
            com.apple.android.music.common.views.CustomTextButton r4 = r3.f38314c
            if (r4 == 0) goto L79
            a7.i r0 = new a7.i
            r1 = 0
            r0.<init>(r3, r1)
            r4.setOnClickListener(r0)
        L79:
            com.apple.android.music.common.views.CustomEditText r4 = r3.f38315d
            if (r4 == 0) goto L85
            a7.k r0 = new a7.k
            r0.<init>(r3)
            r4.setOnEditorActionListener(r0)
        L85:
            android.os.Bundle r4 = r3.getArguments()
            if (r4 == 0) goto L92
            java.lang.String r0 = "intent_fragment_redeem_code"
            java.lang.String r4 = r4.getString(r0)
            goto L93
        L92:
            r4 = r5
        L93:
            r3.f38320j = r4
            q8.l4 r3 = r3.f38312a
            if (r3 == 0) goto La1
            android.view.View r3 = r3.f30564d
            java.lang.String r4 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
        La1:
            kotlin.jvm.internal.l.m(r6)
            throw r5
        La5:
            kotlin.jvm.internal.l.m(r6)
            throw r5
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            q8.l4 r3 = r2.f38312a
            if (r3 == 0) goto L8a
            java.lang.String r4 = r2.f38320j
            if (r4 == 0) goto L19
            boolean r4 = Gj.A.Q(r4)
            if (r4 == 0) goto L17
            goto L19
        L17:
            r4 = 0
            goto L1a
        L19:
            r4 = 1
        L1a:
            r3.p0(r4)
            java.lang.String r3 = r2.f38320j
            if (r3 == 0) goto L25
            boolean r3 = Gj.A.Q(r3)
        L25:
            android.view.View r3 = r2.getView()
            if (r3 == 0) goto L33
            a7.d r4 = new a7.d
            r4.<init>(r2)
            r3.setOnTouchListener(r4)
        L33:
            com.apple.android.music.amplify.AmplifyLoadingViewModel r3 = r2.r1()
            androidx.lifecycle.H r3 = r3.getLoadingLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            X8.u r0 = new X8.u
            r1 = 1
            r0.<init>(r2, r1)
            r3.observe(r4, r0)
            com.apple.android.music.amplify.AmplifyLoadingViewModel r3 = r2.r1()
            androidx.lifecycle.H r3 = r3.getResponseLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            X8.v r0 = new X8.v
            r0.<init>(r2, r1)
            r3.observe(r4, r0)
            java.lang.String r3 = r2.f38320j
            if (r3 == 0) goto L89
            gc.d r4 = p144gc.d.d()
            android.content.Context r0 = r2.getContext()
            r4.getClass()
            boolean r4 = p144gc.d.f(r0)
            if (r4 != 0) goto L86
            gc.d r3 = p144gc.d.d()
            android.content.Context r4 = r2.getContext()
            com.apple.android.music.amplify.AmplifyRedeemCodeFragment$a r0 = new com.apple.android.music.amplify.AmplifyRedeemCodeFragment$a
            r0.<init>(r2)
            r3.getClass()
            r2 = -1
            p144gc.d.j(r4, r2, r0)
            return
        L86:
            r2.s1(r3)
        L89:
            return
        L8a:
            java.lang.String r2 = "mBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
    }

    public final com.apple.android.music.amplify.AmplifyLoadingViewModel r1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f38319h
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.amplify.AmplifyLoadingViewModel r0 = (com.apple.android.music.amplify.AmplifyLoadingViewModel) r0
            return r0
    }

    public final void s1(java.lang.String r10) {
            r9 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 != 0) goto L10
            boolean r1 = r9.canLoadContent()
            if (r1 != 0) goto L10
            r9.t1()
            return
        L10:
            if (r0 == 0) goto L1a
            com.apple.android.music.amplify.AmplifyLoadingViewModel r9 = r9.r1()
            r9.redeemCode(r10)
            return
        L1a:
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r0.d()
            androidx.lifecycle.C r0 = r9.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            androidx.lifecycle.x r2 = E.a.g(r0)
            a7.j r3 = new a7.j
            r0 = 0
            r3.<init>(r9, r0, r10)
            a7.b r4 = new a7.b
            r10 = 0
            r4.<init>(r9, r10)
            r8 = 0
            r5 = 0
            r7 = 8
            com.apple.android.music.storeapi.stores.ConfigurationStore.awaitBagConfigWithTimeout$default(r1, r2, r3, r4, r5, r7, r8)
            return
    }

    public final void t1() {
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 1
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r2 = r5.getString(r2)
            a7.c r3 = new a7.c
            r4 = 0
            r3.<init>(r5, r4)
            r1.<init>(r2, r3)
            com.apple.android.music.commerce.fragments.b$c r1 = I6.P.d(r0, r1)
            r2 = 2132019075(0x7f140783, float:1.9676475E38)
            java.lang.String r2 = r5.getString(r2)
            r1.f40223a = r2
            r2 = 2132019073(0x7f140781, float:1.967647E38)
            java.lang.String r2 = r5.getString(r2)
            r1.f40224b = r2
            r1.f40225c = r0
            r5.showCommonDialog(r1)
            return
    }
}
