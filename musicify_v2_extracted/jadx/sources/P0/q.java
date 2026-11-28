package P0;

import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AutofillManager f15276a;

    public q(AutofillManager autofillManager) {
        this.f15276a = autofillManager;
    }

    public final void a(androidx.compose.ui.platform.a aVar, int i10, AutofillValue autofillValue) {
        this.f15276a.notifyValueChanged(aVar, i10, autofillValue);
    }

    public final void b(View view, int i10, boolean z10) {
        this.f15276a.notifyViewVisibilityChanged(view, i10, z10);
    }
}
