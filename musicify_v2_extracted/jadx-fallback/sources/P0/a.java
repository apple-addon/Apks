package P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements P0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f15245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P0.l f15246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.autofill.AutofillManager f15247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.view.autofill.AutofillId f15248d;

    public a(androidx.compose.ui.platform.a r2, P0.l r3) {
            r1 = this;
            r1.<init>()
            r1.f15245a = r2
            r1.f15246b = r3
            android.content.Context r3 = r2.getContext()
            java.lang.Class<android.view.autofill.AutofillManager> r0 = android.view.autofill.AutofillManager.class
            java.lang.Object r3 = r3.getSystemService(r0)
            android.view.autofill.AutofillManager r3 = (android.view.autofill.AutofillManager) r3
            if (r3 == 0) goto L2b
            r1.f15247c = r3
            r3 = 1
            r2.setImportantForAutofill(r3)
            android.view.autofill.AutofillId r2 = r2.getAutofillId()
            if (r2 == 0) goto L24
            r1.f15248d = r2
            return
        L24:
            java.lang.String r1 = "Required value was null."
            ai.h r1 = J3.C1336f.a(r1)
            throw r1
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Autofill service could not be located."
            r1.<init>(r2)
            throw r1
    }
}
