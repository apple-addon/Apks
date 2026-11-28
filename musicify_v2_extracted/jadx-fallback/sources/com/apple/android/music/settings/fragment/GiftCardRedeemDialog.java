package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GiftCardRedeemDialog extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.widget.ImageView f49145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextButton f49146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.widget.FrameLayout f49147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomEditText f49148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49149e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.GiftCardRedeemDialog f49150a;

        public a(com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1) {
                r0 = this;
                r0.<init>()
                r0.f49150a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                com.apple.android.music.settings.fragment.GiftCardRedeemDialog r0 = r0.f49150a
                r0.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.GiftCardRedeemDialog f49151a;

        public b(com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1) {
                r0 = this;
                r0.<init>()
                r0.f49151a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                com.apple.android.music.settings.fragment.GiftCardRedeemDialog r0 = r0.f49151a
                r1 = 1
                r0.e1(r1)
                com.apple.android.music.common.views.CustomEditText r1 = r0.f49148d
                if (r1 == 0) goto L15
                android.text.Editable r1 = r1.getText()
                if (r1 == 0) goto L15
                java.lang.String r1 = r1.toString()
                goto L16
            L15:
                r1 = 0
            L16:
                com.apple.android.music.amplify.AmplifyLoadingViewModel r0 = r0.d1()
                r0.getRedeemCodeDetails(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements android.text.TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.GiftCardRedeemDialog f49152a;

        public c(com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1) {
                r0 = this;
                r0.<init>()
                r0.f49152a = r1
                return
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(android.text.Editable r8) {
                r7 = this;
                com.apple.android.music.settings.fragment.GiftCardRedeemDialog r7 = r7.f49152a
                com.apple.android.music.common.views.CustomEditText r8 = r7.f49148d
                if (r8 == 0) goto L11
                android.text.Editable r8 = r8.getText()
                if (r8 == 0) goto L11
                java.lang.String r8 = r8.toString()
                goto L12
            L11:
                r8 = 0
            L12:
                r0 = 0
                if (r8 == 0) goto L61
                int r1 = r8.length()
                r2 = 1
                int r1 = r1 - r2
                r3 = r0
                r4 = r3
            L1d:
                if (r3 > r1) goto L42
                if (r4 != 0) goto L23
                r5 = r3
                goto L24
            L23:
                r5 = r1
            L24:
                char r5 = r8.charAt(r5)
                r6 = 32
                int r5 = kotlin.jvm.internal.l.h(r5, r6)
                if (r5 > 0) goto L32
                r5 = r2
                goto L33
            L32:
                r5 = r0
            L33:
                if (r4 != 0) goto L3c
                if (r5 != 0) goto L39
                r4 = r2
                goto L1d
            L39:
                int r3 = r3 + 1
                goto L1d
            L3c:
                if (r5 != 0) goto L3f
                goto L42
            L3f:
                int r1 = r1 + (-1)
                goto L1d
            L42:
                int r1 = r1 + r2
                java.lang.CharSequence r8 = r8.subSequence(r3, r1)
                java.lang.String r8 = r8.toString()
                int r8 = r8.length()
                if (r8 != 0) goto L52
                goto L61
            L52:
                com.apple.android.music.common.views.CustomTextButton r8 = r7.f49146b
                if (r8 == 0) goto L59
                r8.setEnabled(r2)
            L59:
                com.apple.android.music.common.views.CustomTextButton r7 = r7.f49146b
                if (r7 == 0) goto L6f
                r7.setClickable(r2)
                return
            L61:
                com.apple.android.music.common.views.CustomTextButton r8 = r7.f49146b
                if (r8 == 0) goto L68
                r8.setEnabled(r0)
            L68:
                com.apple.android.music.common.views.CustomTextButton r7 = r7.f49146b
                if (r7 == 0) goto L6f
                r7.setClickable(r0)
            L6f:
                return
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                return
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements android.widget.TextView.OnEditorActionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.GiftCardRedeemDialog f49153a;

        public d(com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1) {
                r0 = this;
                r0.<init>()
                r0.f49153a = r1
                return
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(android.widget.TextView r1, int r2, android.view.KeyEvent r3) {
                r0 = this;
                com.apple.android.music.settings.fragment.GiftCardRedeemDialog r0 = r0.f49153a
                com.apple.android.music.common.views.CustomTextButton r1 = r0.f49146b
                if (r1 == 0) goto L14
                boolean r1 = r1.isEnabled()
                r2 = 1
                if (r1 != r2) goto L14
                com.apple.android.music.common.views.CustomTextButton r0 = r0.f49146b
                if (r0 == 0) goto L14
                r0.callOnClick()
            L14:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.GiftCardRedeemDialog f49154a;

        public e(com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1) {
                r0 = this;
                r0.f49154a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings.fragment.GiftCardRedeemDialog r0 = r0.f49154a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.GiftCardRedeemDialog.e f49155a;

        public f(com.apple.android.music.settings.fragment.GiftCardRedeemDialog.e r1) {
                r0 = this;
                r0.f49155a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings.fragment.GiftCardRedeemDialog$e r0 = r0.f49155a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49156a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f49156a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49156a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49157a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f49157a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49157a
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
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings.fragment.GiftCardRedeemDialog f49158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49159b;

        public i(com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1, p020ai.k r2) {
                r0 = this;
                r0.f49158a = r1
                r0.f49159b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49159b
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
                com.apple.android.music.settings.fragment.GiftCardRedeemDialog r2 = r2.f49158a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public GiftCardRedeemDialog() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$e r0 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$e
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$f r2 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$f
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.amplify.AmplifyLoadingViewModel> r2 = com.apple.android.music.amplify.AmplifyLoadingViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$g r2 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$g
            r2.<init>(r0)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$h r3 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$h
            r3.<init>(r0)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$i r4 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$i
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f49149e = r0
            return
    }

    public final com.apple.android.music.amplify.AmplifyLoadingViewModel d1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f49149e
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.amplify.AmplifyLoadingViewModel r0 = (com.apple.android.music.amplify.AmplifyLoadingViewModel) r0
            return r0
    }

    public final void e1(boolean r1) {
            r0 = this;
            if (r1 == 0) goto Lb
            android.widget.FrameLayout r0 = r0.f49147c
            if (r0 == 0) goto L14
            r1 = 0
            r0.setVisibility(r1)
            return
        Lb:
            android.widget.FrameLayout r0 = r0.f49147c
            if (r0 == 0) goto L14
            r1 = 8
            r0.setVisibility(r1)
        L14:
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            android.content.res.Resources r2 = r1.getResources()
            r0 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r2 = r2.getBoolean(r0)
            r0 = 0
            if (r2 == 0) goto L18
            r2 = 2132083403(0x7f1502cb, float:1.9806947E38)
            r1.setStyle(r0, r2)
            return
        L18:
            r2 = 2132083841(0x7f150481, float:1.9807836E38)
            r1.setStyle(r0, r2)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r5 = "inflater"
            kotlin.jvm.internal.l.g(r3, r5)
            android.app.Dialog r5 = r2.getDialog()
            r0 = 0
            if (r5 == 0) goto Lf
            r5.setCanceledOnTouchOutside(r0)
        Lf:
            android.app.Dialog r5 = r2.getDialog()
            if (r5 == 0) goto L18
            r5.setCancelable(r0)
        L18:
            q8.W2 r5 = androidx.databinding.g.f30585b
            r1 = 2131559016(0x7f0d0268, float:1.8743364E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r1, r4, r0, r5)
            java.lang.String r4 = "inflate(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            q8.H5 r3 = (p338q8.H5) r3
            com.apple.android.music.common.views.CustomEditText r4 = r3.f70090a0
            r2.f49148d = r4
            android.widget.FrameLayout r4 = r3.f70092c0
            r2.f49147c = r4
            android.widget.ImageView r4 = r3.f70087X
            r2.f49145a = r4
            com.apple.android.music.common.views.CustomTextButton r4 = r3.f70089Z
            r2.f49146b = r4
            if (r4 == 0) goto L3d
            r4.setEnabled(r0)
        L3d:
            com.apple.android.music.common.views.CustomTextButton r4 = r2.f49146b
            if (r4 == 0) goto L44
            r4.setClickable(r0)
        L44:
            android.widget.ImageView r4 = r2.f49145a
            if (r4 == 0) goto L50
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$a r5 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$a
            r5.<init>(r2)
            r4.setOnClickListener(r5)
        L50:
            com.apple.android.music.common.views.CustomTextButton r4 = r2.f49146b
            if (r4 == 0) goto L5c
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$b r5 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$b
            r5.<init>(r2)
            r4.setOnClickListener(r5)
        L5c:
            com.apple.android.music.common.views.CustomEditText r4 = r2.f49148d
            if (r4 == 0) goto L68
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$c r5 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$c
            r5.<init>(r2)
            r4.addTextChangedListener(r5)
        L68:
            com.apple.android.music.common.views.CustomEditText r4 = r2.f49148d
            if (r4 == 0) goto L74
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$d r5 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$d
            r5.<init>(r2)
            r4.setOnEditorActionListener(r5)
        L74:
            android.os.Bundle r4 = r2.getArguments()
            r5 = 1
            if (r4 == 0) goto Lad
            java.lang.String r0 = "intent_fragment_redeem_code"
            java.lang.String r4 = r4.getString(r0)
            if (r4 == 0) goto Lad
            int r0 = r4.length()
            if (r0 != 0) goto L8a
            goto Lad
        L8a:
            com.apple.android.music.common.views.CustomEditText r0 = r2.f49148d
            if (r0 == 0) goto L91
            r0.setText(r4)
        L91:
            com.apple.android.music.common.views.CustomTextButton r4 = r2.f49146b
            if (r4 == 0) goto L98
            r4.setEnabled(r5)
        L98:
            com.apple.android.music.common.views.CustomTextButton r4 = r2.f49146b
            if (r4 == 0) goto L9f
            r4.setClickable(r5)
        L9f:
            boolean r4 = A.b.g()
            if (r4 == 0) goto Lc9
            com.apple.android.music.common.views.CustomTextButton r2 = r2.f49146b
            if (r2 == 0) goto Lc9
            r2.callOnClick()
            goto Lc9
        Lad:
            com.apple.android.music.common.views.CustomEditText r4 = r2.f49148d
            if (r4 == 0) goto Lb4
            r4.requestFocus()
        Lb4:
            androidx.fragment.app.t r2 = r2.requireActivity()
            java.lang.String r4 = "input_method"
            java.lang.Object r2 = r2.getSystemService(r4)
            java.lang.String r4 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.l.e(r2, r4)
            android.view.inputmethod.InputMethodManager r2 = (android.view.inputmethod.InputMethodManager) r2
            r4 = 2
            r2.toggleSoftInput(r4, r5)
        Lc9:
            android.view.View r2 = r3.f30564d
            return r2
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(android.content.DialogInterface r3) {
            r2 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r0 = com.apple.android.music.utils.StoreListener.f51171a
            androidx.lifecycle.C r0 = r2.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.utils.StoreListener.a(r0)
            super.onDismiss(r3)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            com.apple.android.music.amplify.AmplifyLoadingViewModel r3 = r2.d1()
            androidx.lifecycle.H r3 = r3.getLoadingLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            com.apple.android.music.common.actionsheet.lyrics.d r0 = new com.apple.android.music.common.actionsheet.lyrics.d
            r1 = 1
            r0.<init>(r2, r1)
            r3.observe(r4, r0)
            com.apple.android.music.amplify.AmplifyLoadingViewModel r3 = r2.d1()
            androidx.lifecycle.H r3 = r3.getRedeemCodeSrvResponseLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            Vb.A0 r0 = new Vb.A0
            r1 = 4
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a$a> r3 = com.apple.android.music.utils.StoreListener.f51175e
            if (r3 == 0) goto L4d
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            R4.i r0 = new R4.i
            r1 = 7
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
        L4d:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r3 = com.apple.android.music.utils.StoreListener.f51182m
            if (r3 == 0) goto L63
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            L0.g r0 = new L0.g
            r1 = 6
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
        L63:
            com.apple.android.music.amplify.AmplifyLoadingViewModel r3 = r2.d1()
            androidx.lifecycle.H r3 = r3.getCodeDetailsResponseLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            R4.j r0 = new R4.j
            r1 = 6
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<android.content.Intent> r3 = com.apple.android.music.utils.StoreListener.l
            if (r3 == 0) goto L93
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            Ck.v r0 = new Ck.v
            r1 = 5
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
        L93:
            com.apple.android.music.amplify.AmplifyLoadingViewModel r3 = r2.d1()
            androidx.lifecycle.H r3 = r3.getRedeemCodeSrvErrorResponseLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.m0 r0 = new com.apple.android.music.collection.mediaapi.fragment.m0
            r1 = 4
            r0.<init>(r2, r1)
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog$sam$androidx_lifecycle_Observer$0
            r2.<init>(r0)
            r3.observe(r4, r2)
            return
    }
}
