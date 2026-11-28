package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/views/EmojiKeyboard;", "Lcom/google/android/material/bottomsheet/c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiKeyboard extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.player.viewmodel.EmojiBar f42288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.player.fragment.A0 f42289c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.viewmodel.EmojiBar f42290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.viewmodel.EmojiBar f42291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.Y f42292c;

        public a(com.apple.android.music.player.viewmodel.EmojiBar r1, com.apple.android.music.player.viewmodel.EmojiBar r2, com.apple.android.music.common.views.EmojiKeyboard r3, com.apple.android.music.common.views.Y r4) {
                r0 = this;
                r0.<init>()
                r0.f42290a = r1
                r0.f42291b = r2
                r0.f42292c = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r7 = this;
                com.apple.android.music.common.views.Y r0 = r7.f42292c
                android.view.View r1 = r0.f42544b
                com.apple.android.music.player.viewmodel.EmojiBar r2 = r7.f42290a
                int r2 = r2.getWidth()
                float r3 = r1.getX()
                int r4 = r2 / 2
                float r5 = (float) r4
                int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r3 >= 0) goto L17
                r1 = 0
                goto L36
            L17:
                float r3 = r1.getX()
                android.util.DisplayMetrics r6 = com.apple.android.music.utils.f1.g()
                int r6 = r6.widthPixels
                int r6 = r6 - r4
                float r4 = (float) r6
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r3 <= 0) goto L31
                android.util.DisplayMetrics r1 = com.apple.android.music.utils.f1.g()
                int r1 = r1.widthPixels
                float r1 = (float) r1
                float r2 = (float) r2
                float r1 = r1 - r2
                goto L36
            L31:
                float r1 = r1.getX()
                float r1 = r1 - r5
            L36:
                com.apple.android.music.player.viewmodel.EmojiBar r7 = r7.f42291b
                r7.setX(r1)
                android.view.View r0 = r0.f42544b
                int r1 = r0.getBottom()
                float r1 = (float) r1
                int r0 = r0.getHeight()
                int r0 = r0 / 2
                float r0 = (float) r0
                float r1 = r1 + r0
                r7.setY(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O4.B f42293a;

        public b(O4.B r1) {
                r0 = this;
                r0.f42293a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                O4.B r0 = r0.f42293a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42294a;

        public c(p020ai.k r1) {
                r0 = this;
                r0.f42294a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f42294a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42295a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f42295a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f42295a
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
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.EmojiKeyboard f42296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42297b;

        public e(com.apple.android.music.common.views.EmojiKeyboard r1, p020ai.k r2) {
                r0 = this;
                r0.f42296a = r1
                r0.f42297b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f42297b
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
                com.apple.android.music.common.views.EmojiKeyboard r2 = r2.f42296a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public EmojiKeyboard() {
            r5 = this;
            r5.<init>()
            O4.B r0 = new O4.B
            r1 = 7
            r0.<init>(r5, r1)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.common.views.EmojiKeyboard$b r2 = new com.apple.android.music.common.views.EmojiKeyboard$b
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel> r2 = com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.common.views.EmojiKeyboard$c r2 = new com.apple.android.music.common.views.EmojiKeyboard$c
            r2.<init>(r0)
            com.apple.android.music.common.views.EmojiKeyboard$d r3 = new com.apple.android.music.common.views.EmojiKeyboard$d
            r3.<init>(r0)
            com.apple.android.music.common.views.EmojiKeyboard$e r4 = new com.apple.android.music.common.views.EmojiKeyboard$e
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f42287a = r0
            return
    }

    public final com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel d1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f42287a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = (com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel) r0
            return r0
    }

    public final void e1(p338q8.AbstractC6140u3 r4) {
            r3 = this;
            com.apple.android.music.common.views.EmojiSearchFragment r0 = new com.apple.android.music.common.views.EmojiSearchFragment
            r0.<init>()
            androidx.fragment.app.G r1 = r3.getChildFragmentManager()
            java.lang.String r2 = "emojiSearch"
            r0.show(r1, r2)
            com.apple.android.music.player.viewmodel.EmojiBar r0 = r3.f42288b
            if (r0 == 0) goto L20
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup"
            android.view.View r4 = r4.f30564d
            kotlin.jvm.internal.l.e(r4, r0)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            com.apple.android.music.player.viewmodel.EmojiBar r3 = r3.f42288b
            r4.removeView(r3)
        L20:
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r0 = this;
            r0 = 2132083057(0x7f150171, float:1.9806246E38)
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r2) {
            r1 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onCancel(r2)
            com.apple.android.music.player.fragment.A0 r1 = r1.f42289c
            if (r1 == 0) goto Lf
            r1.onCancel(r2)
        Lf:
            return
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r3) {
            r2 = this;
            com.apple.android.music.common.actionsheet.v r3 = new com.apple.android.music.common.actionsheet.v
            android.content.Context r2 = r2.getContext()
            kotlin.jvm.internal.l.d(r2)
            r0 = 2132083057(0x7f150171, float:1.9806246E38)
            r3.<init>(r2, r0)
            android.view.Window r2 = r3.getWindow()
            if (r2 == 0) goto L23
            android.content.Context r0 = r2.getContext()
            r1 = 2131099698(0x7f060032, float:1.7811757E38)
            int r0 = r0.getColor(r1)
            r2.setNavigationBarColor(r0)
        L23:
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) {
            r6 = this;
            r9 = 0
            r0 = 1
            java.lang.String r1 = "inflater"
            kotlin.jvm.internal.l.g(r7, r1)
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r1 = r6.d1()
            r1.getEmojiCategories()
            int r1 = p338q8.AbstractC6140u3.f73603b0
            q8.W2 r1 = androidx.databinding.g.f30585b
            r2 = 2131558928(0x7f0d0210, float:1.8743186E38)
            androidx.databinding.ViewDataBinding r7 = androidx.databinding.ViewDataBinding.w(r7, r2, r8, r0, r1)
            q8.u3 r7 = (p338q8.AbstractC6140u3) r7
            java.lang.String r8 = "inflate(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            androidx.viewpager2.widget.ViewPager2 r8 = r7.f73607a0
            java.lang.String r1 = "viewpager"
            kotlin.jvm.internal.l.f(r8, r1)
            com.google.android.material.tabs.TabLayout r1 = r7.f73606Z
            java.lang.String r2 = "tabLayout"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.common.views.a0 r2 = new com.apple.android.music.common.views.a0
            androidx.fragment.app.G r3 = r6.getChildFragmentManager()
            java.lang.String r4 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            androidx.lifecycle.u r4 = r6.getLifecycle()
            java.lang.String r5 = "<get-lifecycle>(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r5 = r6.d1()
            r2.<init>(r3, r4, r5)
            r8.setAdapter(r2)
            r8.d(r0, r9)
            com.google.android.material.tabs.c r2 = new com.google.android.material.tabs.c
            A6.g r3 = new A6.g
            r4 = 5
            r3.<init>(r6, r4)
            r2.<init>(r1, r8, r0, r3)
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r8 = r6.d1()
            androidx.lifecycle.H r8 = r8.getEmojiMainCategoriesLiveData()
            androidx.lifecycle.C r1 = r6.getViewLifecycleOwner()
            b9.m r3 = new b9.m
            r3.<init>(r2, r0)
            com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0
            r2.<init>(r3)
            r8.observe(r1, r2)
            com.apple.android.music.common.views.CustomSearchView r8 = r7.f73605Y
            r1 = 2131364234(0x7f0a098a, float:1.83483E38)
            android.view.View r1 = r8.findViewById(r1)
            android.widget.EditText r1 = (android.widget.EditText) r1
            android.content.res.Resources r2 = r6.getResources()
            r3 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r2 = r2.getColor(r3)
            r1.setTextColor(r2)
            android.content.res.Resources r2 = r6.getResources()
            int r2 = r2.getColor(r3)
            r1.setHintTextColor(r2)
            com.apple.android.music.collection.mediaapi.fragment.K1 r1 = new com.apple.android.music.collection.mediaapi.fragment.K1
            r1.<init>(r6, r0, r7)
            r8.setEditTextFocusChangeListener(r1)
            com.apple.android.music.common.views.S r0 = new com.apple.android.music.common.views.S
            r0.<init>(r6, r9, r7)
            r8.setOnClickListener(r0)
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r8 = r6.d1()
            androidx.lifecycle.H r8 = r8.getOnEmojiKeySelectedLiveData()
            androidx.lifecycle.C r9 = r6.getViewLifecycleOwner()
            F7.r r0 = new F7.r
            r1 = 7
            r0.<init>(r6, r1)
            com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r8.observe(r9, r1)
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r8 = r6.d1()
            androidx.lifecycle.H r8 = r8.getOnEmojiLongPressedLiveData()
            androidx.lifecycle.C r9 = r6.getViewLifecycleOwner()
            com.apple.android.music.common.views.T r0 = new com.apple.android.music.common.views.T
            r0.<init>(r6, r7)
            com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0 r6 = new com.apple.android.music.common.views.EmojiKeyboard$sam$androidx_lifecycle_Observer$0
            r6.<init>(r0)
            r8.observe(r9, r6)
            android.view.View r6 = r7.f30564d
            java.lang.String r7 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            return r6
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r3 = this;
            android.app.Dialog r0 = r3.getDialog()
            kotlin.jvm.internal.l.d(r0)
            android.view.Window r0 = r0.getWindow()
            kotlin.jvm.internal.l.d(r0)
            android.view.WindowManager$LayoutParams r1 = r0.getAttributes()
            int r1 = r1.width
            android.util.DisplayMetrics r2 = com.apple.android.music.utils.f1.g()
            int r2 = r2.heightPixels
            int r2 = r2 * 2
            int r2 = r2 / 5
            r0.setLayout(r1, r2)
            r1 = 80
            r0.setGravity(r1)
            super.onResume()
            return
    }
}
