package S;

/* JADX INFO: renamed from: S.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2092t0 extends O0.i.c implements p291o1.B {
    @Override // p291o1.B
    public int h(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            int r0 = r2.v(r3)
            return r0
    }

    public int k(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            int r0 = r2.o(r3)
            return r0
    }

    public int n(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            int r0 = r2.f(r3)
            return r0
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r3, p252m1.Z r4, long r5) {
            r2 = this;
            long r0 = r2.r2(r4, r5)
            boolean r2 = r2.s2()
            if (r2 == 0) goto Le
            long r0 = O1.b.e(r5, r0)
        Le:
            m1.y0 r2 = r4.z(r0)
            int r4 = r2.f65019a
            int r5 = r2.f65020b
            S.s0 r6 = new S.s0
            r0 = 0
            r6.<init>(r0, r2)
            bi.y r2 = p042bi.y.f36259a
            m1.b0 r2 = r3.G0(r4, r5, r2, r6)
            return r2
    }

    public abstract long r2(p252m1.Z r1, long r2);

    @Override // p291o1.B
    public int s(p291o1.L r1, p252m1.InterfaceC5472u r2, int r3) {
            r0 = this;
            int r0 = r2.x(r3)
            return r0
    }

    public abstract boolean s2();
}
