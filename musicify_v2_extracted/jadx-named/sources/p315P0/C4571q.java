package p315P0;

import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;

/* JADX INFO: renamed from: P0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4571q {

    /* JADX INFO: renamed from: a */
    public final AutofillManager f15465a;

    public C4571q(AutofillManager autofillManager) {
        this.f15465a = autofillManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m6879a(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, int i10, AutofillValue autofillValue) {
        this.f15465a.notifyValueChanged(viewTreeObserverOnGlobalLayoutListenerC8824a, i10, autofillValue);
    }

    /* JADX INFO: renamed from: b */
    public final void m6880b(View view, int i10, boolean z10) {
        this.f15465a.notifyViewVisibilityChanged(view, i10, z10);
    }
}
