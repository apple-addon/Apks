package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.B f64935a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p252m1.U0[] f64936b = null;

    static {
            r0 = 4
            r1 = 2
            r2 = 1
            F.B r3 = new F.B
            r4 = 8
            r3.<init>(r4)
            m1.U0$a r5 = p252m1.U0.f64917a
            r5.getClass()
            m1.V0 r5 = m1.U0.a.f64924g
            r3.i(r2, r5)
            m1.V0 r6 = m1.U0.a.f64923f
            r3.i(r1, r6)
            m1.V0 r7 = m1.U0.a.f64919b
            r3.i(r0, r7)
            m1.V0 r8 = m1.U0.a.f64921d
            r3.i(r4, r8)
            m1.V0 r9 = m1.U0.a.f64925h
            r10 = 16
            r3.i(r10, r9)
            m1.V0 r10 = m1.U0.a.f64922e
            r11 = 32
            r3.i(r11, r10)
            m1.V0 r11 = m1.U0.a.f64926i
            r12 = 64
            r3.i(r12, r11)
            m1.V0 r12 = m1.U0.a.f64920c
            r13 = 128(0x80, float:1.8E-43)
            r3.i(r13, r12)
            p252m1.W0.f64935a = r3
            r3 = 9
            m1.U0[] r3 = new p252m1.U0[r3]
            r13 = 0
            r3[r13] = r5
            r3[r2] = r6
            r3[r1] = r7
            r1 = 3
            r3[r1] = r11
            r3[r0] = r9
            r0 = 5
            r3[r0] = r10
            r0 = 6
            r3[r0] = r8
            m1.V0 r0 = m1.U0.a.f64927j
            r1 = 7
            r3[r1] = r0
            r3[r4] = r12
            p252m1.W0.f64936b = r3
            return
    }

    public static final void a(p252m1.H0 r6, p252m1.A0 r7, long r8, int r10, int r11) {
            r0 = -1
            boolean r0 = p252m1.P0.a(r8, r0)
            if (r0 != 0) goto L41
            r0 = 48
            long r0 = r8 >>> r0
            r2 = 65535(0xffff, double:3.23786E-319)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = (float) r0
            r1 = 32
            long r4 = r8 >>> r1
            long r4 = r4 & r2
            int r1 = (int) r4
            float r1 = (float) r1
            r4 = 16
            long r4 = r8 >>> r4
            long r4 = r4 & r2
            int r4 = (int) r4
            int r10 = r10 - r4
            float r10 = (float) r10
            long r8 = r8 & r2
            int r8 = (int) r8
            int r11 = r11 - r8
            float r8 = (float) r11
            m1.T0 r9 = r7.a()
            r6.C0(r9, r0)
            m1.r r9 = r7.b()
            r6.C0(r9, r1)
            m1.T0 r9 = r7.d()
            r6.C0(r9, r10)
            m1.r r7 = r7.c()
            r6.C0(r7, r8)
        L41:
            return
    }
}
