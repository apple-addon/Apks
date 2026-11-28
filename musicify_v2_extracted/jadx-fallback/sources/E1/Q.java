package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3095b;

    public /* synthetic */ Q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3094a = r2
            r0.f3095b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f3094a
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f3095b
            androidx.fragment.app.t r2 = (androidx.fragment.app.ActivityC2871t) r2
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            return r2
        Le:
            android.view.inputmethod.BaseInputConnection r0 = new android.view.inputmethod.BaseInputConnection
            java.lang.Object r2 = r2.f3095b
            E1.P r2 = (E1.P) r2
            android.view.View r2 = r2.f3078a
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }
}
