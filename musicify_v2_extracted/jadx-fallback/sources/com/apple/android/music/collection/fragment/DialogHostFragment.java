package com.apple.android.music.collection.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/collection/fragment/DialogHostFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogHostFragment extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f38410d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.String f38411e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f38412f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f38413g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f38414h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f38415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38417c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Sa.C2143q f38418a;

        public a(Sa.C2143q r1) {
                r0 = this;
                r0.<init>()
                r0.f38418a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        default android.graphics.drawable.Drawable getItemDrawable() {
                r0 = this;
                r0 = 0
                return r0
        }

        void onActionItemClicked(com.apple.android.music.collection.fragment.DialogHostFragment.a r1);

        void onDestroyActionMode();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.fragment.DialogHostFragment f38419a;

        public c(com.apple.android.music.collection.fragment.DialogHostFragment r1) {
                r0 = this;
                r0.f38419a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.collection.fragment.DialogHostFragment r0 = r0.f38419a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.fragment.DialogHostFragment f38420a;

        public d(com.apple.android.music.collection.fragment.DialogHostFragment r1) {
                r0 = this;
                r0.f38420a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.collection.fragment.DialogHostFragment r0 = r0.f38420a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.fragment.DialogHostFragment f38421a;

        public e(com.apple.android.music.collection.fragment.DialogHostFragment r1) {
                r0 = this;
                r0.f38421a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.collection.fragment.DialogHostFragment r1 = r1.f38421a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.fragment.DialogHostFragment f38422a;

        public f(com.apple.android.music.collection.fragment.DialogHostFragment r1) {
                r0 = this;
                r0.f38422a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection.fragment.DialogHostFragment r0 = r0.f38422a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.fragment.DialogHostFragment.f f38423a;

        public g(com.apple.android.music.collection.fragment.DialogHostFragment.f r1) {
                r0 = this;
                r0.f38423a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection.fragment.DialogHostFragment$f r0 = r0.f38423a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38424a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f38424a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f38424a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38425a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f38425a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f38425a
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
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.fragment.DialogHostFragment f38426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38427b;

        public j(com.apple.android.music.collection.fragment.DialogHostFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f38426a = r1
                r0.f38427b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f38427b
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
                com.apple.android.music.collection.fragment.DialogHostFragment r2 = r2.f38426a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.fragment.DialogHostFragment> r1 = com.apple.android.music.collection.fragment.DialogHostFragment.class
            vi.d r2 = r0.b(r1)
            java.lang.String r2 = r2.h()
            java.lang.String r3 = ".BUNDLE_KEY_CLASS"
            java.lang.String r2 = A.c.d(r2, r3)
            com.apple.android.music.collection.fragment.DialogHostFragment.f38410d = r2
            vi.d r2 = r0.b(r1)
            java.lang.String r2 = r2.h()
            java.lang.String r3 = ".BUNDLE_KEY_THEME"
            java.lang.String r2 = A.c.d(r2, r3)
            com.apple.android.music.collection.fragment.DialogHostFragment.f38411e = r2
            vi.d r2 = r0.b(r1)
            java.lang.String r2 = r2.h()
            java.lang.String r3 = ".BUNDLE_WIDTH_RESOURCE"
            java.lang.String r2 = A.c.d(r2, r3)
            com.apple.android.music.collection.fragment.DialogHostFragment.f38412f = r2
            vi.d r2 = r0.b(r1)
            java.lang.String r2 = r2.h()
            java.lang.String r3 = ".BUNDLE_HEIGHT_RESOURCE"
            java.lang.String r2 = A.c.d(r2, r3)
            com.apple.android.music.collection.fragment.DialogHostFragment.f38413g = r2
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.h()
            java.lang.String r1 = ".KEY_GUEST_FRAGMENT_TAG"
            java.lang.String r0 = A.c.d(r0, r1)
            com.apple.android.music.collection.fragment.DialogHostFragment.f38414h = r0
            return
    }

    public DialogHostFragment() {
            r5 = this;
            r5.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.DialogFlowViewModel> r1 = com.apple.android.music.collection.DialogFlowViewModel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.collection.fragment.DialogHostFragment$c r2 = new com.apple.android.music.collection.fragment.DialogHostFragment$c
            r2.<init>(r5)
            com.apple.android.music.collection.fragment.DialogHostFragment$d r3 = new com.apple.android.music.collection.fragment.DialogHostFragment$d
            r3.<init>(r5)
            com.apple.android.music.collection.fragment.DialogHostFragment$e r4 = new com.apple.android.music.collection.fragment.DialogHostFragment$e
            r4.<init>(r5)
            androidx.lifecycle.d0 r1 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f38416b = r1
            com.apple.android.music.collection.fragment.DialogHostFragment$f r1 = new com.apple.android.music.collection.fragment.DialogHostFragment$f
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.collection.fragment.DialogHostFragment$g r3 = new com.apple.android.music.collection.fragment.DialogHostFragment$g
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            java.lang.Class<com.apple.android.music.collection.DialogHostViewModel> r2 = com.apple.android.music.collection.DialogHostViewModel.class
            vi.d r0 = r0.b(r2)
            com.apple.android.music.collection.fragment.DialogHostFragment$h r2 = new com.apple.android.music.collection.fragment.DialogHostFragment$h
            r2.<init>(r1)
            com.apple.android.music.collection.fragment.DialogHostFragment$i r3 = new com.apple.android.music.collection.fragment.DialogHostFragment$i
            r3.<init>(r1)
            com.apple.android.music.collection.fragment.DialogHostFragment$j r4 = new com.apple.android.music.collection.fragment.DialogHostFragment$j
            r4.<init>(r5, r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r0, r2, r3, r4)
            r5.f38417c = r0
            return
    }

    public final com.apple.android.music.collection.DialogHostViewModel d1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f38417c
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.DialogHostViewModel r0 = (com.apple.android.music.collection.DialogHostViewModel) r0
            return r0
    }

    public final void e1() {
            r1 = this;
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            boolean r0 = r0.Q()
            if (r0 == 0) goto Lb
            goto L25
        Lb:
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            java.lang.String r1 = r1.f38415a
            androidx.fragment.app.o r1 = r0.E(r1)
            boolean r0 = r1 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r0 == 0) goto L1c
            com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
            goto L1d
        L1c:
            r1 = 0
        L1d:
            if (r1 == 0) goto L25
            r1.toString()
            r1.onBackPressed()
        L25:
            return
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r2) {
            r1 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onCancel(r2)
            r1.e1()
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L14
            java.lang.String r0 = com.apple.android.music.collection.fragment.DialogHostFragment.f38411e
            int r2 = r2.getInt(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L15
        L14:
            r2 = 0
        L15:
            if (r2 == 0) goto L25
            int r0 = r2.intValue()
            if (r0 == 0) goto L25
            r0 = 0
            int r2 = r2.intValue()
            r1.setStyle(r0, r2)
        L25:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) {
            r5 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r6, r0)
            q8.W2 r0 = androidx.databinding.g.f30585b
            r1 = 2131558972(0x7f0d023c, float:1.8743275E38)
            r2 = 0
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.g.d(r6, r1, r7, r2, r0)
            q8.q4 r6 = (p338q8.AbstractC6074q4) r6
            android.os.Bundle r7 = r5.getArguments()
            r0 = 1
            if (r7 == 0) goto L42
            java.lang.String r1 = "intent_key_is_dialog_flow_origin"
            boolean r7 = r7.getBoolean(r1)
            if (r7 != r0) goto L42
            android.view.View r7 = r6.f30564d
            android.content.Context r7 = r7.getContext()
            r1 = 2131231991(0x7f0804f7, float:1.8080079E38)
            android.graphics.drawable.Drawable r7 = r7.getDrawable(r1)
            r6.r0(r7)
            android.view.View r7 = r6.f30564d
            android.content.Context r7 = r7.getContext()
            r1 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r7 = r7.getString(r1)
            android.widget.ImageView r1 = r6.f73249c0
            r1.setContentDescription(r7)
        L42:
            android.os.Bundle r7 = r5.getArguments()
            r1 = 0
            if (r7 == 0) goto L50
            java.lang.String r3 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            java.io.Serializable r7 = r7.getSerializable(r3)
            goto L51
        L50:
            r7 = r1
        L51:
            boolean r3 = r7 instanceof java.lang.Class
            if (r3 == 0) goto L58
            java.lang.Class r7 = (java.lang.Class) r7
            goto L59
        L58:
            r7 = r1
        L59:
            if (r7 == 0) goto L5f
            java.lang.Object r1 = r7.newInstance()
        L5f:
            boolean r7 = r1 instanceof com.apple.android.music.collection.fragment.DialogHostFragment.b
            if (r7 == 0) goto L6d
            r7 = r1
            com.apple.android.music.collection.fragment.DialogHostFragment$b r7 = (com.apple.android.music.collection.fragment.DialogHostFragment.b) r7
            android.graphics.drawable.Drawable r7 = r7.getItemDrawable()
            r6.o0(r7)
        L6d:
            boolean r7 = r1 instanceof androidx.fragment.app.ComponentCallbacksC2867o
            if (r7 == 0) goto Lb1
            if (r8 != 0) goto Lb1
            androidx.fragment.app.G r7 = r5.getChildFragmentManager()
            boolean r7 = r7.Q()
            if (r7 != 0) goto Lc1
            r7 = r1
            androidx.fragment.app.o r7 = (androidx.fragment.app.ComponentCallbacksC2867o) r7
            android.os.Bundle r8 = r5.getArguments()
            r7.setArguments(r8)
            androidx.fragment.app.G r8 = r5.getChildFragmentManager()
            r8.getClass()
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r8)
            java.lang.Class r8 = r1.getClass()
            java.lang.String r8 = r8.getSimpleName()
            r5.f38415a = r8
            r4 = 2131362555(0x7f0a02fb, float:1.8344894E38)
            r3.d(r4, r7, r8, r0)
            com.apple.android.music.collection.fragment.a r7 = new com.apple.android.music.collection.fragment.a
            androidx.fragment.app.o r1 = (androidx.fragment.app.ComponentCallbacksC2867o) r1
            r7.<init>(r1, r5)
            r3.f(r7)
            r3.h(r2)
            goto Lc1
        Lb1:
            if (r7 != 0) goto Lb7
            java.util.Objects.toString(r1)
            goto Lc1
        Lb7:
            if (r8 == 0) goto Lc1
            java.lang.String r7 = com.apple.android.music.collection.fragment.DialogHostFragment.f38414h
            java.lang.String r7 = r8.getString(r7)
            r5.f38415a = r7
        Lc1:
            kotlin.jvm.internal.l.d(r6)
            androidx.lifecycle.C r7 = r5.getViewLifecycleOwner()
            r6.g0(r7)
            androidx.lifecycle.d0 r7 = r5.f38416b
            java.lang.Object r8 = r7.getValue()
            com.apple.android.music.collection.DialogFlowViewModel r8 = (com.apple.android.music.collection.DialogFlowViewModel) r8
            androidx.lifecycle.H r8 = r8.getPromptMessageLiveResult()
            r6.t0(r8)
            com.apple.android.music.collection.DialogHostViewModel r8 = r5.d1()
            androidx.lifecycle.H r8 = r8.getActionModeTitleLiveResult()
            r6.p0(r8)
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.collection.DialogFlowViewModel r7 = (com.apple.android.music.collection.DialogFlowViewModel) r7
            androidx.lifecycle.H r7 = r7.getPromptMessageLiveResult()
            androidx.lifecycle.C r8 = r5.getViewLifecycleOwner()
            Y9.g r0 = new Y9.g
            r1 = 1
            r0.<init>(r6, r1, r5)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r7.observe(r8, r1)
            com.apple.android.music.collection.fragment.b r7 = new com.apple.android.music.collection.fragment.b
            r8 = 0
            r7.<init>(r5, r8)
            android.widget.ImageView r8 = r6.f73249c0
            r8.setOnClickListener(r7)
            com.apple.android.music.collection.fragment.c r7 = new com.apple.android.music.collection.fragment.c
            r8 = 0
            r7.<init>(r5, r8)
            android.widget.ImageView r8 = r6.f73250d0
            r8.setOnClickListener(r7)
            com.apple.android.music.collection.fragment.d r7 = new com.apple.android.music.collection.fragment.d
            r7.<init>(r5, r6, r6)
            android.widget.ImageView r8 = r6.f73245Y
            r8.setOnClickListener(r7)
            com.apple.android.music.collection.fragment.e r7 = new com.apple.android.music.collection.fragment.e
            r7.<init>(r5, r6, r6)
            android.widget.ImageView r8 = r6.f73246Z
            r8.setOnClickListener(r7)
            com.apple.android.music.collection.DialogHostViewModel r7 = r5.d1()
            androidx.lifecycle.H r7 = r7.getPositiveOptionEnabledLiveResult()
            androidx.lifecycle.C r8 = r5.getViewLifecycleOwner()
            M0.s r0 = new M0.s
            r1 = 4
            r0.<init>(r6, r1)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r7.observe(r8, r1)
            com.apple.android.music.collection.DialogHostViewModel r7 = r5.d1()
            androidx.lifecycle.H r7 = r7.getPositiveOptionVisibleLiveResult()
            androidx.lifecycle.C r8 = r5.getViewLifecycleOwner()
            Y9.i r0 = new Y9.i
            r1 = 2
            r0.<init>(r6, r1)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r7.observe(r8, r1)
            com.apple.android.music.collection.DialogHostViewModel r7 = r5.d1()
            androidx.lifecycle.H r7 = r7.getActionModeActiveLiveResult()
            androidx.lifecycle.C r8 = r5.getViewLifecycleOwner()
            Sb.N2 r0 = new Sb.N2
            r1 = 2
            r0.<init>(r6, r1)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r7.observe(r8, r1)
            com.apple.android.music.collection.DialogHostViewModel r7 = r5.d1()
            androidx.lifecycle.H r7 = r7.getNegativeOptionDrawableLiveResult()
            androidx.lifecycle.C r8 = r5.getViewLifecycleOwner()
            W.n r0 = new W.n
            r1 = 4
            r0.<init>(r6, r1)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r7.observe(r8, r1)
            com.apple.android.music.collection.DialogHostViewModel r7 = r5.d1()
            androidx.lifecycle.H r7 = r7.getPositiveOptionDrawableLiveResult()
            androidx.lifecycle.C r5 = r5.getViewLifecycleOwner()
            Ba.c0 r8 = new Ba.c0
            r0 = 3
            r8.<init>(r6, r0)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.collection.fragment.DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0
            r0.<init>(r8)
            r7.observe(r5, r0)
            android.view.View r5 = r6.f30564d
            return r5
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            java.lang.String r0 = com.apple.android.music.collection.fragment.DialogHostFragment.f38414h
            java.lang.String r1 = r1.f38415a
            r2.putString(r0, r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r5, android.os.Bundle r6) {
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onViewCreated(r5, r6)
            android.os.Bundle r6 = r4.getArguments()
            r0 = -1
            r1 = 0
            if (r6 == 0) goto L36
            java.lang.String r2 = com.apple.android.music.collection.fragment.DialogHostFragment.f38412f
            int r6 = r6.getInt(r2)
            if (r6 == 0) goto L2e
            android.content.res.Resources r2 = r5.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L21
            int r6 = r2.getDimensionPixelSize(r6)     // Catch: android.content.res.Resources.NotFoundException -> L21
            goto L29
        L21:
            android.content.res.Resources r2 = r5.getResources()
            int r6 = r2.getInteger(r6)
        L29:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L2f
        L2e:
            r6 = r1
        L2f:
            if (r6 == 0) goto L36
            int r6 = r6.intValue()
            goto L37
        L36:
            r6 = r0
        L37:
            android.os.Bundle r2 = r4.getArguments()
            if (r2 == 0) goto L60
            java.lang.String r3 = com.apple.android.music.collection.fragment.DialogHostFragment.f38413g
            int r2 = r2.getInt(r3)
            if (r2 == 0) goto L5a
            android.content.res.Resources r1 = r5.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L4e
            int r5 = r1.getDimensionPixelSize(r2)     // Catch: android.content.res.Resources.NotFoundException -> L4e
            goto L56
        L4e:
            android.content.res.Resources r5 = r5.getResources()
            int r5 = r5.getInteger(r2)
        L56:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
        L5a:
            if (r1 == 0) goto L60
            int r0 = r1.intValue()
        L60:
            android.app.Dialog r5 = r4.getDialog()
            if (r5 == 0) goto L6f
            android.view.Window r5 = r5.getWindow()
            if (r5 == 0) goto L6f
            r5.setLayout(r6, r0)
        L6f:
            android.app.Dialog r5 = r4.getDialog()
            if (r5 == 0) goto L79
            r6 = 0
            r5.setCanceledOnTouchOutside(r6)
        L79:
            android.os.Bundle r5 = r4.getArguments()
            if (r5 == 0) goto L9a
            java.lang.String r6 = "intent_key_is_dialog_flow_origin"
            boolean r5 = r5.getBoolean(r6)
            r6 = 1
            if (r5 != r6) goto L9a
            android.app.Dialog r4 = r4.getDialog()
            if (r4 == 0) goto L9a
            android.view.Window r4 = r4.getWindow()
            if (r4 == 0) goto L9a
            r5 = 2132082717(0x7f15001d, float:1.9805556E38)
            r4.setWindowAnimations(r5)
        L9a:
            return
    }
}
