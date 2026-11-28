package p315P0;

import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import p195J3.C2497f;

/* JADX INFO: renamed from: P0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4555a implements InterfaceC4562h {

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f15434a;

    /* JADX INFO: renamed from: b */
    public final C4566l f15435b;

    /* JADX INFO: renamed from: c */
    public final AutofillManager f15436c;

    /* JADX INFO: renamed from: d */
    public final AutofillId f15437d;

    public C4555a(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, C4566l c4566l) {
        this.f15434a = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f15435b = c4566l;
        AutofillManager autofillManager = (AutofillManager) viewTreeObserverOnGlobalLayoutListenerC8824a.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f15436c = autofillManager;
        viewTreeObserverOnGlobalLayoutListenerC8824a.setImportantForAutofill(1);
        AutofillId autofillId = viewTreeObserverOnGlobalLayoutListenerC8824a.getAutofillId();
        if (autofillId == null) {
            throw C2497f.m3983a("Required value was null.");
        }
        this.f15437d = autofillId;
    }
}
