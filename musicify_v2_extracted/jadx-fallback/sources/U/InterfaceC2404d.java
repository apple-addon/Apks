package U;

/* JADX INFO: renamed from: U.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2404d {
    static O0.i b(U.InterfaceC2404d r12, O0.i r13) {
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            r2 = 0
            r3 = 5
            I.l0 r4 = I.C1251m.e(r0, r1, r2, r3)
            r5 = 1
            long r6 = (long) r5
            r8 = 32
            long r8 = r6 << r8
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r10
            long r6 = r6 | r8
            O1.j r8 = new O1.j
            r8.<init>(r6)
            I.l0 r5 = I.C1251m.e(r0, r1, r8, r5)
            I.l0 r0 = I.C1251m.e(r0, r1, r2, r3)
            O0.i r12 = r12.c(r13, r4, r5, r0)
            return r12
    }

    O0.i a();

    default O0.i c(O0.i r1, I.C1250l0 r2, I.C1250l0 r3, I.C1250l0 r4) {
            r0 = this;
            return r1
    }

    O0.i d();
}
