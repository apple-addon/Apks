package com.google.android.material.bottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c extends p212k.s {
    private boolean waitingForDismissAllowingStateLoss;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.google.android.material.bottomsheet.BottomSheetBehavior.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.bottomsheet.c f54452a;

        public a(com.google.android.material.bottomsheet.c r1) {
                r0 = this;
                r0.f54452a = r1
                r0.<init>()
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void b(android.view.View r1, float r2) {
                r0 = this;
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void c(android.view.View r1, int r2) {
                r0 = this;
                r1 = 5
                if (r2 != r1) goto L8
                com.google.android.material.bottomsheet.c r0 = r0.f54452a
                com.google.android.material.bottomsheet.c.access$100(r0)
            L8:
                return
        }
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    @android.annotation.SuppressLint({"ValidFragment"})
    public c(int r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void access$100(com.google.android.material.bottomsheet.c r0) {
            r0.dismissAfterAnimation()
            return
    }

    private void dismissAfterAnimation() {
            r1 = this;
            boolean r0 = r1.waitingForDismissAllowingStateLoss
            if (r0 == 0) goto L8
            super.dismissAllowingStateLoss()
            return
        L8:
            super.dismiss()
            return
    }

    private void dismissWithAnimation(com.google.android.material.bottomsheet.BottomSheetBehavior<?> r3, boolean r4) {
            r2 = this;
            r2.waitingForDismissAllowingStateLoss = r4
            int r4 = r3.f54409n0
            r0 = 5
            if (r4 != r0) goto Lb
            r2.dismissAfterAnimation()
            return
        Lb:
            android.app.Dialog r4 = r2.getDialog()
            boolean r4 = r4 instanceof com.google.android.material.bottomsheet.b
            if (r4 == 0) goto L20
            android.app.Dialog r4 = r2.getDialog()
            com.google.android.material.bottomsheet.b r4 = (com.google.android.material.bottomsheet.b) r4
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r1 = r4.f54440f
            com.google.android.material.bottomsheet.b$a r4 = r4.f54439M
            r1.I(r4)
        L20:
            com.google.android.material.bottomsheet.c$a r4 = new com.google.android.material.bottomsheet.c$a
            r4.<init>(r2)
            r3.x(r4)
            r3.M(r0)
            return
    }

    private boolean tryDismissWithAnimation(boolean r1) {
            r0 = this;
            android.app.Dialog r0 = r0.getDialog()
            boolean r1 = r0 instanceof com.google.android.material.bottomsheet.b
            if (r1 == 0) goto L15
            com.google.android.material.bottomsheet.b r0 = (com.google.android.material.bottomsheet.b) r0
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r1 = r0.f54440f
            if (r1 != 0) goto L11
            r0.e()
        L11:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r0.f54440f
            boolean r0 = r0.f54406k0
        L15:
            r0 = 0
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
            r1 = this;
            r0 = 0
            boolean r0 = r1.tryDismissWithAnimation(r0)
            if (r0 != 0) goto La
            super.dismiss()
        La:
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
            r1 = this;
            r0 = 1
            boolean r0 = r1.tryDismissWithAnimation(r0)
            if (r0 != 0) goto La
            super.dismissAllowingStateLoss()
        La:
            return
    }

    @Override // p212k.s, androidx.fragment.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle r2) {
            r1 = this;
            com.google.android.material.bottomsheet.b r2 = new com.google.android.material.bottomsheet.b
            android.content.Context r0 = r1.getContext()
            int r1 = r1.getTheme()
            r2.<init>(r0, r1)
            return r2
    }
}
