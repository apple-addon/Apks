package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface M extends O0.i.b {
    default int h(p291o1.L r4, p252m1.InterfaceC5472u r5, int r6) {
            r3 = this;
            m1.f0 r0 = new m1.f0
            m1.h0 r1 = p252m1.EnumC5448h0.Min
            m1.i0 r2 = p252m1.EnumC5450i0.Width
            r0.<init>(r5, r1, r2)
            r5 = 0
            r1 = 7
            long r5 = O1.b.b(r5, r6, r1)
            m1.z r1 = new m1.z
            O1.n r2 = r4.getLayoutDirection()
            r1.<init>(r4, r2)
            m1.b0 r3 = r3.o(r1, r0, r5)
            int r3 = r3.g()
            return r3
    }

    default int k(p291o1.L r4, p252m1.InterfaceC5472u r5, int r6) {
            r3 = this;
            m1.f0 r0 = new m1.f0
            m1.h0 r1 = p252m1.EnumC5448h0.Min
            m1.i0 r2 = p252m1.EnumC5450i0.Height
            r0.<init>(r5, r1, r2)
            r5 = 0
            r1 = 13
            long r5 = O1.b.b(r6, r5, r1)
            m1.z r1 = new m1.z
            O1.n r2 = r4.getLayoutDirection()
            r1.<init>(r4, r2)
            m1.b0 r3 = r3.o(r1, r0, r5)
            int r3 = r3.e()
            return r3
    }

    default int n(p291o1.L r4, p252m1.InterfaceC5472u r5, int r6) {
            r3 = this;
            m1.f0 r0 = new m1.f0
            m1.h0 r1 = p252m1.EnumC5448h0.Max
            m1.i0 r2 = p252m1.EnumC5450i0.Height
            r0.<init>(r5, r1, r2)
            r5 = 0
            r1 = 13
            long r5 = O1.b.b(r6, r5, r1)
            m1.z r1 = new m1.z
            O1.n r2 = r4.getLayoutDirection()
            r1.<init>(r4, r2)
            m1.b0 r3 = r3.o(r1, r0, r5)
            int r3 = r3.e()
            return r3
    }

    p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r1, p252m1.Z r2, long r3);

    default int s(p291o1.L r4, p252m1.InterfaceC5472u r5, int r6) {
            r3 = this;
            m1.f0 r0 = new m1.f0
            m1.h0 r1 = p252m1.EnumC5448h0.Max
            m1.i0 r2 = p252m1.EnumC5450i0.Width
            r0.<init>(r5, r1, r2)
            r5 = 0
            r1 = 7
            long r5 = O1.b.b(r5, r6, r1)
            m1.z r1 = new m1.z
            O1.n r2 = r4.getLayoutDirection()
            r1.<init>(r4, r2)
            m1.b0 r3 = r3.o(r1, r0, r5)
            int r3 = r3.g()
            return r3
    }
}
