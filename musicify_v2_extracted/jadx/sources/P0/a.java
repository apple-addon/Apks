package P0;

import J3.C1336f;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f15245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f15246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AutofillManager f15247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AutofillId f15248d;

    public a(androidx.compose.ui.platform.a aVar, l lVar) {
        this.f15245a = aVar;
        this.f15246b = lVar;
        AutofillManager autofillManager = (AutofillManager) aVar.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f15247c = autofillManager;
        aVar.setImportantForAutofill(1);
        AutofillId autofillId = aVar.getAutofillId();
        if (autofillId == null) {
            throw C1336f.a("Required value was null.");
        }
        this.f15248d = autofillId;
    }
}
