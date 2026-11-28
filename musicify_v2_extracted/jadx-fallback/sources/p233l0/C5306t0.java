package p233l0;

/* JADX INFO: renamed from: l0.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5306t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f63377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f63378b;

    public C5306t0(android.view.View r3) {
            r2 = this;
            r2.<init>()
            r2.f63377a = r3
            ai.m r3 = p020ai.m.NONE
            Ba.N r0 = new Ba.N
            r1 = 8
            r0.<init>(r2, r1)
            ai.k r3 = p020ai.l.a(r3, r0)
            r2.f63378b = r3
            return
    }

    public final android.view.inputmethod.InputMethodManager a() {
            r0 = this;
            java.lang.Object r0 = r0.f63378b
            java.lang.Object r0 = r0.getValue()
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            return r0
    }

    public final void b(int r7, int r8, int r9, int r10) {
            r6 = this;
            android.view.inputmethod.InputMethodManager r0 = r6.a()
            android.view.View r1 = r6.f63377a
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.updateSelection(r1, r2, r3, r4, r5)
            return
    }
}
