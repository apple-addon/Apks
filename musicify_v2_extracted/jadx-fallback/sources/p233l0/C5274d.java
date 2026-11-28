package p233l0;

/* JADX INFO: renamed from: l0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5274d extends p233l0.h1 {
    @Override // p233l0.h1
    public final boolean a(android.view.KeyEvent r3, p233l0.m1 r4, p233l0.l1 r5, p251m0.q r6, K.C1525b0 r7, p312p1.InterfaceC5645a1 r8, boolean r9, boolean r10, I.C1263s0 r11) {
            r2 = this;
            int r0 = p133g1.c.j(r3)
            r1 = 2
            if (r0 != r1) goto L22
            r0 = 257(0x101, float:3.6E-43)
            boolean r0 = r3.isFromSource(r0)
            if (r0 == 0) goto L22
            boolean r0 = Bj.a.i(r3)
            if (r0 == 0) goto L1b
            boolean r0 = W.K.f(r3)
            if (r0 != 0) goto L22
        L1b:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r6.l
            r1.setValue(r0)
        L22:
            boolean r2 = super.a(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r2
    }
}
