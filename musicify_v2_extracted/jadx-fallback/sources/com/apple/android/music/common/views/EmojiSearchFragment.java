package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/views/EmojiSearchFragment;", "Lcom/google/android/material/bottomsheet/c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiSearchFragment extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.AbstractC6174w3 f42298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.common.views.X f42299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f42300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42301d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.CustomSearchView f42302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.EmojiSearchFragment f42303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.view.View f42304c;

        public a(com.apple.android.music.common.views.CustomSearchView r1, com.apple.android.music.common.views.EmojiSearchFragment r2, android.view.View r3) {
                r0 = this;
                r0.<init>()
                r0.f42302a = r1
                r0.f42303b = r2
                r0.f42304c = r3
                return
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
                r4 = this;
                com.apple.android.music.common.views.CustomSearchView r0 = r4.f42302a
                android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
                r1.removeOnGlobalLayoutListener(r4)
                com.apple.android.music.common.views.EmojiSearchFragment r1 = r4.f42303b
                androidx.fragment.app.t r2 = r1.getActivity()
                kotlin.jvm.internal.l.d(r2)
                java.lang.String r3 = "input_method"
                java.lang.Object r2 = r2.getSystemService(r3)
                java.lang.String r3 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
                kotlin.jvm.internal.l.e(r2, r3)
                android.view.inputmethod.InputMethodManager r2 = (android.view.inputmethod.InputMethodManager) r2
                r3 = 1
                r2.showSoftInput(r0, r3)
                r0.requestFocus()
                com.apple.android.music.common.views.U r2 = new com.apple.android.music.common.views.U
                r3 = 0
                r2.<init>(r1, r3)
                r0.setEditTextFocusChangeListener(r2)
                com.apple.android.music.common.views.V r0 = new com.apple.android.music.common.views.V
                r0.<init>(r1)
                android.view.View r4 = r4.f42304c
                r4.setOnApplyWindowInsetsListener(r0)
                android.app.Dialog r4 = r1.getDialog()
                if (r4 == 0) goto L44
                android.view.Window r4 = r4.getWindow()
                goto L45
            L44:
                r4 = 0
            L45:
                kotlin.jvm.internal.l.d(r4)
                r0 = 0
                r4.setDecorFitsSystemWindows(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.widget.SearchView.OnQueryTextListener, androidx.appcompat.widget.SearchView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.EmojiSearchFragment f42305a;

        public b(com.apple.android.music.common.views.EmojiSearchFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f42305a = r1
                return
        }

        @Override // android.widget.SearchView.OnQueryTextListener, androidx.appcompat.widget.SearchView.m
        public final boolean onQueryTextChange(java.lang.String r2) {
                r1 = this;
                com.apple.android.music.common.views.EmojiSearchFragment r1 = r1.f42305a
                if (r2 == 0) goto L17
                int r0 = r2.length()
                if (r0 != 0) goto Lb
                goto L17
            Lb:
                androidx.lifecycle.d0 r1 = r1.f42301d
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r1
                r1.getEmojisByText(r2)
                goto L21
            L17:
                com.apple.android.music.common.views.X r1 = r1.f42299b
                r2 = 0
                if (r1 == 0) goto L23
                r1.f42541e = r2
                r1.g()
            L21:
                r1 = 0
                return r1
            L23:
                java.lang.String r1 = "adapter"
                kotlin.jvm.internal.l.m(r1)
                throw r2
        }

        @Override // android.widget.SearchView.OnQueryTextListener, androidx.appcompat.widget.SearchView.m
        public final boolean onQueryTextSubmit(java.lang.String r1) {
                r0 = this;
                com.apple.android.music.common.views.EmojiSearchFragment r0 = r0.f42305a
                java.lang.String r0 = r0.f42300c
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Aa.e f42306a;

        public c(Aa.e r1) {
                r0 = this;
                r0.f42306a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                Aa.e r0 = r0.f42306a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42307a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f42307a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f42307a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42308a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f42308a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f42308a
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
        public final /* synthetic */ com.apple.android.music.common.views.EmojiSearchFragment f42309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42310b;

        public f(com.apple.android.music.common.views.EmojiSearchFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f42309a = r1
                r0.f42310b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f42310b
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
                com.apple.android.music.common.views.EmojiSearchFragment r2 = r2.f42309a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public EmojiSearchFragment() {
            r5 = this;
            r5.<init>()
            java.lang.Class<com.apple.android.music.common.views.EmojiSearchFragment> r0 = com.apple.android.music.common.views.EmojiSearchFragment.class
            java.lang.String r0 = r0.getSimpleName()
            r5.f42300c = r0
            Aa.e r0 = new Aa.e
            r1 = 5
            r0.<init>(r5, r1)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.common.views.EmojiSearchFragment$c r2 = new com.apple.android.music.common.views.EmojiSearchFragment$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel> r2 = com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.common.views.EmojiSearchFragment$d r2 = new com.apple.android.music.common.views.EmojiSearchFragment$d
            r2.<init>(r0)
            com.apple.android.music.common.views.EmojiSearchFragment$e r3 = new com.apple.android.music.common.views.EmojiSearchFragment$e
            r3.<init>(r0)
            com.apple.android.music.common.views.EmojiSearchFragment$f r4 = new com.apple.android.music.common.views.EmojiSearchFragment$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f42301d = r0
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r0 = this;
            r0 = 2132083056(0x7f150170, float:1.9806244E38)
            return r0
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r5) {
            r4 = this;
            com.apple.android.music.common.actionsheet.v r5 = new com.apple.android.music.common.actionsheet.v
            android.content.Context r0 = r4.getContext()
            kotlin.jvm.internal.l.d(r0)
            r1 = 2132083056(0x7f150170, float:1.9806244E38)
            r5.<init>(r0, r1)
            android.view.Window r0 = r5.getWindow()
            if (r0 == 0) goto L23
            android.content.Context r2 = r0.getContext()
            r3 = 2131099698(0x7f060032, float:1.7811757E38)
            int r2 = r2.getColor(r3)
            r0.setNavigationBarColor(r2)
        L23:
            r0 = 0
            r4.setStyle(r0, r1)
            return r5
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            java.lang.String r6 = "inflater"
            kotlin.jvm.internal.l.g(r4, r6)
            int r6 = p338q8.AbstractC6174w3.f73735Y
            q8.W2 r6 = androidx.databinding.g.f30585b
            r0 = 2131558929(0x7f0d0211, float:1.8743188E38)
            r1 = 1
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.ViewDataBinding.w(r4, r0, r5, r1, r6)
            q8.w3 r4 = (p338q8.AbstractC6174w3) r4
            r3.f42298a = r4
            com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r4 = new com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController
            android.content.Context r5 = r3.requireContext()
            java.lang.String r6 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            androidx.lifecycle.d0 r6 = r3.f42301d
            java.lang.Object r0 = r6.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r0
            r4.<init>(r5, r0)
            java.lang.Object r5 = r6.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r5 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r5
            androidx.lifecycle.H r5 = r5.getEmojiKeysLiveData()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            S.M0 r1 = new S.M0
            r2 = 9
            r1.<init>(r4, r2)
            com.apple.android.music.common.views.EmojiSearchFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.common.views.EmojiSearchFragment$sam$androidx_lifecycle_Observer$0
            r4.<init>(r1)
            r5.observe(r0, r4)
            java.lang.Object r4 = r6.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r4 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r4
            androidx.lifecycle.H r4 = r4.getOnEmojiKeySearchLiveData()
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            O4.D r6 = new O4.D
            r0 = 5
            r6.<init>(r3, r0)
            com.apple.android.music.common.views.EmojiSearchFragment$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.common.views.EmojiSearchFragment$sam$androidx_lifecycle_Observer$0
            r0.<init>(r6)
            r4.observe(r5, r0)
            q8.w3 r4 = r3.f42298a
            if (r4 == 0) goto L75
            android.view.View r4 = r4.f30564d
            if (r4 == 0) goto L75
            D9.b r5 = new D9.b
            r6 = 2
            r5.<init>(r3, r6)
            r4.setOnClickListener(r5)
        L75:
            q8.w3 r3 = r3.f42298a
            kotlin.jvm.internal.l.d(r3)
            android.view.View r3 = r3.f30564d
            java.lang.String r4 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r0 = this;
            super.onPause()
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            r5 = 2131362632(0x7f0a0348, float:1.834505E38)
            android.view.View r5 = r4.findViewById(r5)
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r3.getContext()
            r1 = 0
            r0.<init>(r1)
            r5.setLayoutManager(r0)
            com.apple.android.music.common.views.X r0 = new com.apple.android.music.common.views.X
            androidx.lifecycle.d0 r1 = r3.f42301d
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r1
            r0.<init>(r1)
            r3.f42299b = r0
            r5.setAdapter(r0)
            r5 = 2131364248(0x7f0a0998, float:1.8348328E38)
            android.view.View r5 = r4.findViewById(r5)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            com.apple.android.music.common.views.CustomSearchView r5 = (com.apple.android.music.common.views.CustomSearchView) r5
            r0 = 2131364234(0x7f0a098a, float:1.83483E38)
            android.view.View r0 = r5.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r1 = r1.getColor(r2)
            r0.setTextColor(r1)
            android.content.res.Resources r1 = r3.getResources()
            int r1 = r1.getColor(r2)
            r0.setHintTextColor(r1)
            android.view.ViewTreeObserver r0 = r5.getViewTreeObserver()
            com.apple.android.music.common.views.EmojiSearchFragment$a r1 = new com.apple.android.music.common.views.EmojiSearchFragment$a
            r1.<init>(r5, r3, r4)
            r0.addOnGlobalLayoutListener(r1)
            com.apple.android.music.common.views.EmojiSearchFragment$b r4 = new com.apple.android.music.common.views.EmojiSearchFragment$b
            r4.<init>(r3)
            r5.setOnQueryTextListener(r4)
            return
    }
}
