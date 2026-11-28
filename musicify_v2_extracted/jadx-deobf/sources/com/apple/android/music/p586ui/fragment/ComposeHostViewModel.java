package com.apple.android.music.p586ui.fragment;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.apple.android.music.p586ui.modal.C15390O0;
import com.apple.android.music.p586ui.modal.C15412a;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R/\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR/\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/ui/modal/O0;", "<set-?>", "showBottomSheet$delegate", "Lz0/t0;", "getShowBottomSheet", "()Lcom/apple/android/music/ui/modal/O0;", "setShowBottomSheet", "(Lcom/apple/android/music/ui/modal/O0;)V", "showBottomSheet", "Lcom/apple/android/music/ui/modal/a;", "showAlertDialog$delegate", "getShowAlertDialog", "()Lcom/apple/android/music/ui/modal/a;", "setShowAlertDialog", "(Lcom/apple/android/music/ui/modal/a;)V", "showAlertDialog", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposeHostViewModel extends AndroidViewModel {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: showAlertDialog$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 showAlertDialog;

    /* JADX INFO: renamed from: showBottomSheet$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 showBottomSheet;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeHostViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.showBottomSheet = C0558f.m1093h(null);
        this.showAlertDialog = C0558f.m1093h(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C15412a getShowAlertDialog() {
        return (C15412a) this.showAlertDialog.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C15390O0 getShowBottomSheet() {
        return (C15390O0) this.showBottomSheet.getValue();
    }

    public final void setShowAlertDialog(C15412a c15412a) {
        this.showAlertDialog.setValue(c15412a);
    }

    public final void setShowBottomSheet(C15390O0 c15390o0) {
        this.showBottomSheet.setValue(c15390o0);
    }
}
