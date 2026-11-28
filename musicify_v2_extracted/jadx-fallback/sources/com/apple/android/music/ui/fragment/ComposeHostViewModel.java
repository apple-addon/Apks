package com.apple.android.music.ui.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R/\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR/\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/ui/modal/O0;", "<set-?>", "showBottomSheet$delegate", "Lz0/t0;", "getShowBottomSheet", "()Lcom/apple/android/music/ui/modal/O0;", "setShowBottomSheet", "(Lcom/apple/android/music/ui/modal/O0;)V", "showBottomSheet", "Lcom/apple/android/music/ui/modal/a;", "showAlertDialog$delegate", "getShowAlertDialog", "()Lcom/apple/android/music/ui/modal/a;", "setShowAlertDialog", "(Lcom/apple/android/music/ui/modal/a;)V", "showAlertDialog", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComposeHostViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 0;
    private final p506z0.InterfaceC7000t0 showAlertDialog$delegate;
    private final p506z0.InterfaceC7000t0 showBottomSheet$delegate;

    public ComposeHostViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            r2 = 0
            z0.C0 r0 = C4.f.h(r2)
            r1.showBottomSheet$delegate = r0
            z0.C0 r2 = C4.f.h(r2)
            r1.showAlertDialog$delegate = r2
            return
    }

    public final com.apple.android.music.ui.modal.C4086a getShowAlertDialog() {
            r0 = this;
            z0.t0 r0 = r0.showAlertDialog$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.ui.modal.a r0 = (com.apple.android.music.ui.modal.C4086a) r0
            return r0
    }

    public final com.apple.android.music.ui.modal.O0 getShowBottomSheet() {
            r0 = this;
            z0.t0 r0 = r0.showBottomSheet$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.ui.modal.O0 r0 = (com.apple.android.music.ui.modal.O0) r0
            return r0
    }

    public final void setShowAlertDialog(com.apple.android.music.ui.modal.C4086a r1) {
            r0 = this;
            z0.t0 r0 = r0.showAlertDialog$delegate
            r0.setValue(r1)
            return
    }

    public final void setShowBottomSheet(com.apple.android.music.ui.modal.O0 r1) {
            r0 = this;
            z0.t0 r0 = r0.showBottomSheet$delegate
            r0.setValue(r1)
            return
    }
}
