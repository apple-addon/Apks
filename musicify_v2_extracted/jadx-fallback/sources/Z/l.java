package Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends K.V {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public p487y1.a f27497p0;

    public l() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // K.AbstractC1526c
    public final void u2(p447w1.L r2) {
            r1 = this;
            y1.a r0 = r1.f27497p0
            p447w1.H.q(r2, r0)
            P0.e r0 = P0.m.a.f15269b
            p447w1.H.g(r2, r0)
            y1.a r1 = r1.f27497p0
            y1.a r0 = p487y1.a.Indeterminate
            if (r1 == r0) goto L12
            r1 = 1
            goto L13
        L12:
            r1 = 0
        L13:
            P0.g r0 = new P0.g
            android.view.autofill.AutofillValue r1 = android.view.autofill.AutofillValue.forToggle(r1)
            r0.<init>(r1)
            p447w1.H.j(r2, r0)
            Z.k r1 = new Z.k
            r0 = 0
            r1.<init>(r2, r0)
            p447w1.H.d(r2, r1)
            return
    }
}
