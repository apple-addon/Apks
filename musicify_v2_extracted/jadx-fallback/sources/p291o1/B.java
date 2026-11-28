package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface B extends p291o1.InterfaceC5569j {
    default int h(p291o1.L r5, p252m1.InterfaceC5472u r6, int r7) {
            r4 = this;
            m1.l r0 = new m1.l
            o1.i0 r1 = p291o1.EnumC5568i0.Min
            o1.j0 r2 = p291o1.EnumC5570j0.Width
            r3 = 1
            r0.<init>(r6, r1, r2, r3)
            r6 = 0
            r1 = 7
            long r6 = O1.b.b(r6, r7, r1)
            m1.z r1 = new m1.z
            O1.n r2 = r5.getLayoutDirection()
            r1.<init>(r5, r2)
            m1.b0 r4 = r4.o(r1, r0, r6)
            int r4 = r4.g()
            return r4
    }

    default int k(p291o1.L r5, p252m1.InterfaceC5472u r6, int r7) {
            r4 = this;
            m1.l r0 = new m1.l
            o1.i0 r1 = p291o1.EnumC5568i0.Min
            o1.j0 r2 = p291o1.EnumC5570j0.Height
            r3 = 1
            r0.<init>(r6, r1, r2, r3)
            r6 = 0
            r1 = 13
            long r6 = O1.b.b(r7, r6, r1)
            m1.z r1 = new m1.z
            O1.n r2 = r5.getLayoutDirection()
            r1.<init>(r5, r2)
            m1.b0 r4 = r4.o(r1, r0, r6)
            int r4 = r4.e()
            return r4
    }

    default int n(p291o1.L r5, p252m1.InterfaceC5472u r6, int r7) {
            r4 = this;
            m1.l r0 = new m1.l
            o1.i0 r1 = p291o1.EnumC5568i0.Max
            o1.j0 r2 = p291o1.EnumC5570j0.Height
            r3 = 1
            r0.<init>(r6, r1, r2, r3)
            r6 = 0
            r1 = 13
            long r6 = O1.b.b(r7, r6, r1)
            m1.z r1 = new m1.z
            O1.n r2 = r5.getLayoutDirection()
            r1.<init>(r5, r2)
            m1.b0 r4 = r4.o(r1, r0, r6)
            int r4 = r4.e()
            return r4
    }

    p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r1, p252m1.Z r2, long r3);

    default int s(p291o1.L r5, p252m1.InterfaceC5472u r6, int r7) {
            r4 = this;
            m1.l r0 = new m1.l
            o1.i0 r1 = p291o1.EnumC5568i0.Max
            o1.j0 r2 = p291o1.EnumC5570j0.Width
            r3 = 1
            r0.<init>(r6, r1, r2, r3)
            r6 = 0
            r1 = 7
            long r6 = O1.b.b(r6, r7, r1)
            m1.z r1 = new m1.z
            O1.n r2 = r5.getLayoutDirection()
            r1.<init>(r5, r2)
            m1.b0 r4 = r4.o(r1, r0, r6)
            int r4 = r4.g()
            return r4
    }
}
