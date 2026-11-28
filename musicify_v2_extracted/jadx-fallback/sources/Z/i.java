package Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends K.V {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f27486p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public p308oi.l<? super java.lang.Boolean, kotlin.Unit> f27487q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final K.L0 f27488r0;

    public i() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public i(boolean r9, Q.k r10, boolean r11, boolean r12, p447w1.C6557l r13, p308oi.l r14) {
            r8 = this;
            Z.h r7 = new Z.h
            r7.<init>(r14, r9)
            r2 = 0
            r5 = 0
            r0 = r8
            r1 = r10
            r3 = r11
            r4 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.f27486p0 = r9
            r0.f27487q0 = r14
            K.L0 r8 = new K.L0
            r9 = 2
            r8.<init>(r0, r9)
            r0.f27488r0 = r8
            return
    }

    @Override // K.AbstractC1526c
    public final void u2(p447w1.L r2) {
            r1 = this;
            boolean r0 = r1.f27486p0
            if (r0 == 0) goto L7
            y1.a r0 = p487y1.a.On
            goto L9
        L7:
            y1.a r0 = p487y1.a.Off
        L9:
            p447w1.H.q(r2, r0)
            P0.e r0 = P0.m.a.f15269b
            p447w1.H.g(r2, r0)
            boolean r1 = r1.f27486p0
            P0.g r0 = new P0.g
            android.view.autofill.AutofillValue r1 = android.view.autofill.AutofillValue.forToggle(r1)
            r0.<init>(r1)
            p447w1.H.j(r2, r0)
            C9.k r1 = new C9.k
            r0 = 4
            r1.<init>(r2, r0)
            p447w1.H.d(r2, r1)
            return
    }
}
