package com.apple.android.music.ui.fragment;

import C4.f;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.apple.android.music.ui.modal.C4086a;
import com.apple.android.music.ui.modal.O0;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R/\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR/\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/ui/modal/O0;", "<set-?>", "showBottomSheet$delegate", "Lz0/t0;", "getShowBottomSheet", "()Lcom/apple/android/music/ui/modal/O0;", "setShowBottomSheet", "(Lcom/apple/android/music/ui/modal/O0;)V", "showBottomSheet", "Lcom/apple/android/music/ui/modal/a;", "showAlertDialog$delegate", "getShowAlertDialog", "()Lcom/apple/android/music/ui/modal/a;", "setShowAlertDialog", "(Lcom/apple/android/music/ui/modal/a;)V", "showAlertDialog", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComposeHostViewModel extends AndroidViewModel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: showAlertDialog$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 showAlertDialog;

    /* JADX INFO: renamed from: showBottomSheet$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 showBottomSheet;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeHostViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.showBottomSheet = f.h(null);
        this.showAlertDialog = f.h(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C4086a getShowAlertDialog() {
        return (C4086a) this.showAlertDialog.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final O0 getShowBottomSheet() {
        return (O0) this.showBottomSheet.getValue();
    }

    public final void setShowAlertDialog(C4086a c4086a) {
        this.showAlertDialog.setValue(c4086a);
    }

    public final void setShowBottomSheet(O0 o10) {
        this.showBottomSheet.setValue(o10);
    }
}
