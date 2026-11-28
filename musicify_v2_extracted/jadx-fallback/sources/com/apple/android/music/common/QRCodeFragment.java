package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/QRCodeFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QRCodeFragment extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.AbstractC5889f5 f40615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f40617c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.app.Dialog {
        @Override // android.app.Dialog
        public final boolean onTouchEvent(android.view.MotionEvent r2) {
                r1 = this;
                java.lang.String r0 = "event"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.dismiss()
                boolean r1 = super.onTouchEvent(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.QRCodeFragment f40618a;

        public b(com.apple.android.music.common.QRCodeFragment r1) {
                r0 = this;
                r0.f40618a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.common.QRCodeFragment r0 = r0.f40618a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.QRCodeFragment.b f40619a;

        public c(com.apple.android.music.common.QRCodeFragment.b r1) {
                r0 = this;
                r0.f40619a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.common.QRCodeFragment$b r0 = r0.f40619a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40620a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f40620a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40620a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40621a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f40621a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40621a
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
        public final /* synthetic */ com.apple.android.music.common.QRCodeFragment f40622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40623b;

        public f(com.apple.android.music.common.QRCodeFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f40622a = r1
                r0.f40623b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40623b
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
                com.apple.android.music.common.QRCodeFragment r2 = r2.f40622a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public QRCodeFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.common.QRCodeFragment$b r0 = new com.apple.android.music.common.QRCodeFragment$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.common.QRCodeFragment$c r2 = new com.apple.android.music.common.QRCodeFragment$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.QRCodeViewModel> r2 = com.apple.android.music.common.QRCodeViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.common.QRCodeFragment$d r2 = new com.apple.android.music.common.QRCodeFragment$d
            r2.<init>(r0)
            com.apple.android.music.common.QRCodeFragment$e r3 = new com.apple.android.music.common.QRCodeFragment$e
            r3.<init>(r0)
            com.apple.android.music.common.QRCodeFragment$f r4 = new com.apple.android.music.common.QRCodeFragment$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f40616b = r0
            java.lang.Class<com.apple.android.music.common.QRCodeFragment> r0 = com.apple.android.music.common.QRCodeFragment.class
            java.lang.String r0 = r0.getSimpleName()
            r5.f40617c = r0
            return
    }

    public final com.apple.android.music.common.QRCodeViewModel d1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40616b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.QRCodeViewModel r0 = (com.apple.android.music.common.QRCodeViewModel) r0
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r3) {
            r2 = this;
            android.content.Context r2 = r2.requireContext()
            com.apple.android.music.common.QRCodeFragment$a r3 = new com.apple.android.music.common.QRCodeFragment$a
            r0 = 2132083406(0x7f1502ce, float:1.9806953E38)
            r3.<init>(r2, r0)
            r2 = 1
            r3.setCanceledOnTouchOutside(r2)
            android.view.Window r1 = r3.getWindow()
            if (r1 == 0) goto L1e
            android.view.WindowManager$LayoutParams r1 = r1.getAttributes()
            if (r1 == 0) goto L1e
            r1.windowAnimations = r0
        L1e:
            r3.setCancelable(r2)
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r5 = "inflater"
            kotlin.jvm.internal.l.g(r3, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131558996(0x7f0d0254, float:1.8743324E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.f5 r3 = (p338q8.AbstractC5889f5) r3
            r2.f40615a = r3
            com.apple.android.music.common.QRCodeViewModel r3 = r2.d1()
            android.os.Bundle r4 = r2.getArguments()
            r3.parseArguments(r4)
            q8.f5 r3 = r2.f40615a
            r4 = 0
            java.lang.String r5 = "binding"
            if (r3 == 0) goto L53
            com.apple.android.music.common.QRCodeViewModel r0 = r2.d1()
            java.lang.String r0 = r0.getTitle()
            r3.setTitle(r0)
            q8.f5 r3 = r2.f40615a
            if (r3 == 0) goto L4f
            com.apple.android.music.common.QRCodeViewModel r0 = r2.d1()
            java.lang.String r0 = r0.getSubtitle()
            r3.o0(r0)
            q8.f5 r2 = r2.f40615a
            if (r2 == 0) goto L4b
            android.view.View r2 = r2.f30564d
            java.lang.String r3 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
        L4b:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L4f:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L53:
            kotlin.jvm.internal.l.m(r5)
            throw r4
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2131166547(0x7f070553, float:1.7947342E38)
            int r4 = r4.getDimensionPixelSize(r5)
            com.apple.android.music.common.QRCodeViewModel r5 = r3.d1()
            java.lang.String r5 = r5.getUrl()
            java.lang.String r0 = "ViewModel URL - "
            java.lang.String r5 = A.b.e(r0, r5)
            java.lang.String r0 = r3.f40617c
            com.google.android.exoplayer2.util.Log.w(r0, r5)
            com.apple.android.music.common.QRCodeViewModel r5 = r3.d1()
            androidx.lifecycle.MutableLiveData r5 = r5.getBitmapLiveData()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            R4.n r1 = new R4.n
            r2 = 4
            r1.<init>(r3, r2)
            com.apple.android.music.common.QRCodeFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.common.QRCodeFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r1)
            r5.observe(r0, r2)
            com.apple.android.music.common.QRCodeViewModel r3 = r3.d1()
            r5 = 6
            r3.generateQRCode(r4, r5)
            return
    }
}
