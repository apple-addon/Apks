package com.google.android.material.bottomsheet;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import p722k.C19624s;

/* JADX INFO: renamed from: com.google.android.material.bottomsheet.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17563c extends C19624s {
    private boolean waitingForDismissAllowingStateLoss;

    public C17563c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissAfterAnimation() {
        if (this.waitingForDismissAllowingStateLoss) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    private void dismissWithAnimation(BottomSheetBehavior<?> bottomSheetBehavior, boolean z10) {
        this.waitingForDismissAllowingStateLoss = z10;
        if (bottomSheetBehavior.f55859n0 == 5) {
            dismissAfterAnimation();
            return;
        }
        if (getDialog() instanceof DialogC17562b) {
            DialogC17562b dialogC17562b = (DialogC17562b) getDialog();
            dialogC17562b.f55890f.m22235I(dialogC17562b.f55889M);
        }
        bottomSheetBehavior.m22251x(new a());
        bottomSheetBehavior.m22239M(5);
    }

    private boolean tryDismissWithAnimation(boolean z10) {
        Dialog dialog = getDialog();
        if (!(dialog instanceof DialogC17562b)) {
            return false;
        }
        DialogC17562b dialogC17562b = (DialogC17562b) dialog;
        if (dialogC17562b.f55890f == null) {
            dialogC17562b.m22256e();
        }
        boolean z11 = dialogC17562b.f55890f.f55855k0;
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (tryDismissWithAnimation(false)) {
            return;
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (tryDismissWithAnimation(true)) {
            return;
        }
        super.dismissAllowingStateLoss();
    }

    @Override // p722k.C19624s, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new DialogC17562b(getContext(), getTheme());
    }

    @SuppressLint({"ValidFragment"})
    public C17563c(int i10) {
        super(i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends BottomSheetBehavior.AbstractC17558c {
        public a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: c */
        public final void mo15935c(View view, int i10) {
            if (i10 == 5) {
                C17563c.this.dismissAfterAnimation();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
        /* JADX INFO: renamed from: b */
        public final void mo15934b(View view, float f10) {
        }
    }
}
