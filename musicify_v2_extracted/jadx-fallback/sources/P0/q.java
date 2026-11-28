package P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.autofill.AutofillManager f15276a;

    public q(android.view.autofill.AutofillManager r1) {
            r0 = this;
            r0.<init>()
            r0.f15276a = r1
            return
    }

    public final void a(androidx.compose.ui.platform.a r1, int r2, android.view.autofill.AutofillValue r3) {
            r0 = this;
            android.view.autofill.AutofillManager r0 = r0.f15276a
            r0.notifyValueChanged(r1, r2, r3)
            return
    }

    public final void b(android.view.View r1, int r2, boolean r3) {
            r0 = this;
            android.view.autofill.AutofillManager r0 = r0.f15276a
            r0.notifyViewVisibilityChanged(r1, r2, r3)
            return
    }
}
