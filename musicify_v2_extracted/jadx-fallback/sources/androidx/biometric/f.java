package androidx.biometric;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f extends androidx.fragment.app.ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.biometric.BiometricViewModel f29851a;

    public f() {
            r1 = this;
            r1.<init>()
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r1.<init>(r0)
            return
    }

    public final void d1() {
            r1 = this;
            androidx.fragment.app.t r0 = r1.getActivity()
            if (r0 == 0) goto Lb
            androidx.biometric.BiometricViewModel r1 = r1.f29851a
            r1.getCryptoObject()
        Lb:
            return
    }

    public final void dismiss() {
            r4 = this;
            androidx.biometric.BiometricViewModel r0 = r4.f29851a
            r1 = 0
            r0.setPromptShowing(r1)
            androidx.biometric.BiometricViewModel r0 = r4.f29851a
            r0.setPromptShowing(r1)
            boolean r0 = r4.isAdded()
            r1 = 1
            if (r0 == 0) goto L35
            androidx.fragment.app.G r0 = r4.getParentFragmentManager()
            java.lang.String r2 = "androidx.biometric.FingerprintDialogFragment"
            androidx.fragment.app.o r2 = r0.E(r2)
            androidx.biometric.l r2 = (androidx.biometric.l) r2
            if (r2 == 0) goto L35
            boolean r3 = r2.isAdded()
            if (r3 == 0) goto L2a
            r2.dismissAllowingStateLoss()
            goto L35
        L2a:
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r0)
            r3.m(r2)
            r3.h(r1)
        L35:
            androidx.biometric.BiometricViewModel r0 = r4.f29851a
            boolean r0 = r0.isConfirmingDeviceCredential()
            if (r0 != 0) goto L55
            boolean r0 = r4.isAdded()
            if (r0 == 0) goto L55
            androidx.fragment.app.G r0 = r4.getParentFragmentManager()
            r0.getClass()
            androidx.fragment.app.a r2 = new androidx.fragment.app.a
            r2.<init>(r0)
            r2.m(r4)
            r2.h(r1)
        L55:
            android.content.Context r4 = r4.getContext()
            if (r4 == 0) goto L5d
            java.lang.String r4 = android.os.Build.MODEL
        L5d:
            return
    }

    public final void e1(int r3, java.lang.CharSequence r4) {
            r2 = this;
            androidx.biometric.BiometricViewModel r0 = r2.f29851a
            boolean r0 = r0.isConfirmingDeviceCredential()
            if (r0 == 0) goto L9
            goto L26
        L9:
            androidx.biometric.BiometricViewModel r0 = r2.f29851a
            boolean r0 = r0.isAwaitingResult()
            if (r0 != 0) goto L12
            goto L26
        L12:
            androidx.biometric.BiometricViewModel r0 = r2.f29851a
            r1 = 0
            r0.setAwaitingResult(r1)
            androidx.biometric.BiometricViewModel r0 = r2.f29851a
            java.util.concurrent.Executor r0 = r0.getClientExecutor()
            androidx.biometric.c r1 = new androidx.biometric.c
            r1.<init>(r2, r3, r4)
            r0.execute(r1)
        L26:
            r2.dismiss()
            return
    }

    public final void f1(androidx.biometric.h r3) {
            r2 = this;
            androidx.biometric.BiometricViewModel r0 = r2.f29851a
            boolean r0 = r0.isAwaitingResult()
            if (r0 != 0) goto L9
            goto L1d
        L9:
            androidx.biometric.BiometricViewModel r0 = r2.f29851a
            r1 = 0
            r0.setAwaitingResult(r1)
            androidx.biometric.BiometricViewModel r0 = r2.f29851a
            java.util.concurrent.Executor r0 = r0.getClientExecutor()
            androidx.biometric.e r1 = new androidx.biometric.e
            r1.<init>(r2, r3)
            r0.execute(r1)
        L1d:
            r2.dismiss()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int r1, int r2, android.content.Intent r3) {
            r0 = this;
            super.onActivityResult(r1, r2, r3)
            r3 = 1
            if (r1 != r3) goto L24
            androidx.biometric.BiometricViewModel r1 = r0.f29851a
            r3 = 0
            r1.setConfirmingDeviceCredential(r3)
            r1 = -1
            if (r2 != r1) goto L18
            androidx.biometric.h r1 = new androidx.biometric.h
            r1.<init>()
            r0.f1(r1)
            return
        L18:
            r1 = 2132018570(0x7f14058a, float:1.967545E38)
            java.lang.String r1 = r0.getString(r1)
            r2 = 10
            r0.e1(r2, r1)
        L24:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            androidx.fragment.app.t r4 = r3.getActivity()
            if (r4 != 0) goto La
            return
        La:
            androidx.fragment.app.t r4 = r3.getActivity()
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.lifecycle.f0 r0 = r4.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r4.getDefaultViewModelProviderFactory()
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "factory"
            u3.d r4 = C3.C0993k.c(r1, r2, r0, r1, r4)
            java.lang.Class<androidx.biometric.BiometricViewModel> r0 = androidx.biometric.BiometricViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L92
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r4 = r4.a(r1, r0)
            androidx.biometric.BiometricViewModel r4 = (androidx.biometric.BiometricViewModel) r4
            r3.f29851a = r4
            androidx.lifecycle.H r4 = r4.getAuthenticationResult()
            androidx.biometric.BiometricFragment$1 r0 = new androidx.biometric.BiometricFragment$1
            r0.<init>(r3)
            r4.observe(r3, r0)
            androidx.biometric.BiometricViewModel r4 = r3.f29851a
            androidx.lifecycle.MutableLiveData r4 = r4.getAuthenticationError()
            androidx.biometric.BiometricFragment$2 r0 = new androidx.biometric.BiometricFragment$2
            r0.<init>(r3)
            r4.observe(r3, r0)
            androidx.biometric.BiometricViewModel r4 = r3.f29851a
            androidx.lifecycle.H r4 = r4.getAuthenticationHelpMessage()
            androidx.biometric.BiometricFragment$3 r0 = new androidx.biometric.BiometricFragment$3
            r0.<init>(r3)
            r4.observe(r3, r0)
            androidx.biometric.BiometricViewModel r4 = r3.f29851a
            androidx.lifecycle.H r4 = r4.isAuthenticationFailurePending()
            androidx.biometric.BiometricFragment$4 r0 = new androidx.biometric.BiometricFragment$4
            r0.<init>(r3)
            r4.observe(r3, r0)
            androidx.biometric.BiometricViewModel r4 = r3.f29851a
            androidx.lifecycle.H r4 = r4.isNegativeButtonPressPending()
            androidx.biometric.BiometricFragment$5 r0 = new androidx.biometric.BiometricFragment$5
            r0.<init>(r3)
            r4.observe(r3, r0)
            androidx.biometric.BiometricViewModel r4 = r3.f29851a
            androidx.lifecycle.H r4 = r4.isFingerprintDialogCancelPending()
            androidx.biometric.BiometricFragment$6 r0 = new androidx.biometric.BiometricFragment$6
            r0.<init>(r3)
            r4.observe(r3, r0)
            return
        L92:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
    }
}
