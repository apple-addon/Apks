package androidx.biometric;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class l extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Handler f29852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.biometric.l.a f29853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.biometric.BiometricViewModel f29854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.widget.ImageView f29857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.widget.TextView f29858g;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.biometric.l f29859a;

        public a(androidx.biometric.l r1) {
                r0 = this;
                r0.<init>()
                r0.f29859a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                androidx.biometric.l r3 = r3.f29859a
                android.content.Context r0 = r3.getContext()
                if (r0 != 0) goto L9
                return
            L9:
                androidx.biometric.BiometricViewModel r1 = r3.f29854c
                r2 = 1
                r1.setFingerprintDialogState(r2)
                androidx.biometric.BiometricViewModel r3 = r3.f29854c
                r1 = 2132018531(0x7f140563, float:1.9675371E38)
                java.lang.String r0 = r0.getString(r1)
                r3.setFingerprintDialogHelpMessage(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.content.DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.biometric.l f29860a;

        public b(androidx.biometric.l r1) {
                r0 = this;
                r0.<init>()
                r0.f29860a = r1
                return
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(android.content.DialogInterface r1, int r2) {
                r0 = this;
                androidx.biometric.l r0 = r0.f29860a
                androidx.biometric.BiometricViewModel r0 = r0.f29854c
                r1 = 1
                r0.setNegativeButtonPressPending(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static void a(android.graphics.drawable.Drawable r1) {
                boolean r0 = r1 instanceof android.graphics.drawable.AnimatedVectorDrawable
                if (r0 == 0) goto L9
                android.graphics.drawable.AnimatedVectorDrawable r1 = (android.graphics.drawable.AnimatedVectorDrawable) r1
                r1.start()
            L9:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
        public static int a() {
                r0 = 2130968916(0x7f040154, float:1.75465E38)
                return r0
        }
    }

    public l() {
            r2 = this;
            r2.<init>()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.f29852a = r0
            androidx.biometric.l$a r0 = new androidx.biometric.l$a
            r0.<init>(r2)
            r2.f29853b = r0
            return
    }

    public final int d1(int r5) {
            r4 = this;
            android.content.Context r0 = r4.getContext()
            androidx.fragment.app.t r4 = r4.getActivity()
            r1 = 0
            if (r0 == 0) goto L2d
            if (r4 != 0) goto Le
            goto L2d
        Le:
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r0 = r0.getTheme()
            r3 = 1
            r0.resolveAttribute(r5, r2, r3)
            int r0 = r2.data
            int[] r5 = new int[]{r5}
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r0, r5)
            int r5 = r4.getColor(r1, r1)
            r4.recycle()
            return r5
        L2d:
            return r1
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r1) {
            r0 = this;
            super.onCancel(r1)
            androidx.biometric.BiometricViewModel r0 = r0.f29854c
            r1 = 1
            r0.setFingerprintDialogCancelPending(r1)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            androidx.fragment.app.t r4 = r3.getActivity()
            if (r4 != 0) goto La
            goto L50
        La:
            androidx.lifecycle.f0 r0 = r4.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r4.getDefaultViewModelProviderFactory()
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "factory"
            u3.d r4 = C3.C0993k.c(r1, r2, r0, r1, r4)
            java.lang.Class<androidx.biometric.BiometricViewModel> r0 = androidx.biometric.BiometricViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L64
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r4 = r4.a(r1, r0)
            androidx.biometric.BiometricViewModel r4 = (androidx.biometric.BiometricViewModel) r4
            r3.f29854c = r4
            androidx.lifecycle.H r4 = r4.getFingerprintDialogState()
            androidx.biometric.FingerprintDialogFragment$3 r0 = new androidx.biometric.FingerprintDialogFragment$3
            r0.<init>(r3)
            r4.observe(r3, r0)
            androidx.biometric.BiometricViewModel r4 = r3.f29854c
            androidx.lifecycle.H r4 = r4.getFingerprintDialogHelpMessage()
            androidx.biometric.FingerprintDialogFragment$4 r0 = new androidx.biometric.FingerprintDialogFragment$4
            r0.<init>(r3)
            r4.observe(r3, r0)
        L50:
            int r4 = androidx.biometric.l.d.a()
            int r4 = r3.d1(r4)
            r3.f29855d = r4
            r4 = 16842808(0x1010038, float:2.3693715E-38)
            int r4 = r3.d1(r4)
            r3.f29856e = r4
            return
        L64:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
    }

    @Override // androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r7) {
            r6 = this;
            androidx.appcompat.app.d$a r7 = new androidx.appcompat.app.d$a
            android.content.Context r0 = r6.requireContext()
            r7.<init>(r0)
            androidx.biometric.BiometricViewModel r0 = r6.f29854c
            java.lang.CharSequence r0 = r0.getTitle()
            r7.setTitle(r0)
            android.content.Context r0 = r7.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            r1 = 2131558963(0x7f0d0233, float:1.8743257E38)
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r2)
            r1 = 2131362790(0x7f0a03e6, float:1.834537E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r2 = 8
            r3 = 0
            if (r1 == 0) goto L46
            androidx.biometric.BiometricViewModel r4 = r6.f29854c
            java.lang.CharSequence r4 = r4.getSubtitle()
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L40
            r1.setVisibility(r2)
            goto L46
        L40:
            r1.setVisibility(r3)
            r1.setText(r4)
        L46:
            r1 = 2131362787(0x7f0a03e3, float:1.8345364E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L67
            androidx.biometric.BiometricViewModel r4 = r6.f29854c
            java.lang.CharSequence r4 = r4.getDescription()
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L61
            r1.setVisibility(r2)
            goto L67
        L61:
            r1.setVisibility(r3)
            r1.setText(r4)
        L67:
            r1 = 2131362789(0x7f0a03e5, float:1.8345368E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r6.f29857f = r1
            r1 = 2131362788(0x7f0a03e4, float:1.8345366E38)
            android.view.View r1 = r0.findViewById(r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r6.f29858g = r1
            androidx.biometric.BiometricViewModel r1 = r6.f29854c
            int r1 = r1.getAllowedAuthenticators()
            r2 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r2
            if (r1 == 0) goto L91
            r1 = 2132018037(0x7f140375, float:1.967437E38)
            java.lang.String r1 = r6.getString(r1)
            goto L97
        L91:
            androidx.biometric.BiometricViewModel r1 = r6.f29854c
            java.lang.CharSequence r1 = r1.getNegativeButtonText()
        L97:
            androidx.biometric.l$b r2 = new androidx.biometric.l$b
            r2.<init>(r6)
            r7.b(r1, r2)
            r7.setView(r0)
            androidx.appcompat.app.d r6 = r7.create()
            r6.setCanceledOnTouchOutside(r3)
            return r6
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            android.os.Handler r1 = r1.f29852a
            r0 = 0
            r1.removeCallbacksAndMessages(r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r2 = this;
            super.onResume()
            androidx.biometric.BiometricViewModel r0 = r2.f29854c
            r1 = 0
            r0.setFingerprintDialogPreviousState(r1)
            androidx.biometric.BiometricViewModel r0 = r2.f29854c
            r1 = 1
            r0.setFingerprintDialogState(r1)
            androidx.biometric.BiometricViewModel r0 = r2.f29854c
            r1 = 2132018531(0x7f140563, float:1.9675371E38)
            java.lang.String r2 = r2.getString(r1)
            r0.setFingerprintDialogHelpMessage(r2)
            return
    }
}
