package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class V extends K.AbstractC1526c {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public p173i1.x f9553o0;

    public V() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // K.AbstractC1526c
    public final boolean D2(android.view.KeyEvent r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // K.AbstractC1526c
    public final void E2(android.view.KeyEvent r1) {
            r0 = this;
            oi.a<kotlin.Unit> r0 = r0.f9589Y
            r0.invoke()
            return
    }

    @Override // K.AbstractC1526c, p291o1.D0
    public final void m1() {
            r1 = this;
            super.m1()
            i1.x r0 = r1.f9553o0
            if (r0 == 0) goto Le
            r0 = 0
            r1.f9553o0 = r0
            r0 = 0
            r1.y2(r0)
        Le:
            return
    }

    @Override // K.AbstractC1526c, p291o1.D0
    public final void p0(p173i1.C5058o r12, p173i1.EnumC5059p r13, long r14) {
            r11 = this;
            super.p0(r12, r13, r14)
            i1.p r0 = p173i1.EnumC5059p.Main
            r1 = 0
            r2 = 0
            if (r13 != r0) goto Ld7
            i1.x r13 = r11.f9553o0
            if (r13 != 0) goto L2b
            r13 = 1
            boolean r13 = O.n1.f(r12, r13)
            if (r13 == 0) goto L108
            java.lang.Object r12 = r12.f59518a
            java.lang.Object r12 = r12.get(r2)
            i1.x r12 = (p173i1.x) r12
            r12.a()
            r11.f9553o0 = r12
            boolean r13 = r11.f9588X
            if (r13 == 0) goto L108
            long r12 = r12.f59533c
            r11.A2(r12, r2)
            return
        L2b:
            java.lang.Object r0 = r12.f59518a
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r4 = r2
        L35:
            java.lang.Object r5 = r12.f59518a
            if (r4 >= r3) goto Lbd
            java.lang.Object r6 = r0.get(r4)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = Oc.c.f(r6)
            if (r6 != 0) goto Lb9
            z0.E1 r12 = p312p1.C5675o0.f67976s
            java.lang.Object r12 = p291o1.C5567i.a(r11, r12)
            p1.p1 r12 = (p312p1.p1) r12
            long r12 = r12.e()
            o1.E r0 = p291o1.C5571k.g(r11)
            O1.c r0 = r0.f66481b0
            long r12 = r0.U1(r12)
            r0 = 32
            long r3 = r12 >> r0
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            long r6 = r14 >> r0
            int r4 = (int) r6
            float r4 = (float) r4
            float r3 = r3 - r4
            r4 = 0
            float r3 = java.lang.Math.max(r4, r3)
            r6 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r6
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r7
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            long r9 = r14 & r7
            int r13 = (int) r9
            float r13 = (float) r13
            float r12 = r12 - r13
            float r12 = java.lang.Math.max(r4, r12)
            float r12 = r12 / r6
            int r13 = java.lang.Float.floatToRawIntBits(r3)
            long r3 = (long) r13
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r12 = (long) r12
            long r3 = r3 << r0
            long r12 = r12 & r7
            long r12 = r12 | r3
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r3 = r2
        L9b:
            if (r3 >= r0) goto L108
            java.lang.Object r4 = r5.get(r3)
            i1.x r4 = (p173i1.x) r4
            boolean r6 = r4.b()
            if (r6 != 0) goto Lb3
            boolean r4 = Oc.c.k(r4, r14, r12)
            if (r4 == 0) goto Lb0
            goto Lb3
        Lb0:
            int r3 = r3 + 1
            goto L9b
        Lb3:
            r11.f9553o0 = r1
            r11.y2(r2)
            return
        Lb9:
            int r4 = r4 + 1
            goto L35
        Lbd:
            java.lang.Object r12 = r5.get(r2)
            i1.x r12 = (p173i1.x) r12
            r12.a()
            boolean r12 = r11.f9588X
            if (r12 == 0) goto Ld4
            long r12 = r13.f59533c
            r11.z2(r12, r2)
            oi.a<kotlin.Unit> r12 = r11.f9589Y
            r12.invoke()
        Ld4:
            r11.f9553o0 = r1
            return
        Ld7:
            i1.p r14 = p173i1.EnumC5059p.Final
            if (r13 != r14) goto L108
            i1.x r13 = r11.f9553o0
            if (r13 == 0) goto L108
            java.lang.Object r12 = r12.f59518a
            r13 = r12
            java.util.Collection r13 = (java.util.Collection) r13
            int r13 = r13.size()
            r14 = r2
        Le9:
            if (r14 >= r13) goto L108
            java.lang.Object r15 = r12.get(r14)
            i1.x r15 = (p173i1.x) r15
            boolean r0 = r15.b()
            if (r0 == 0) goto L105
            i1.x r0 = r11.f9553o0
            boolean r15 = r15.equals(r0)
            if (r15 != 0) goto L105
            r11.f9553o0 = r1
            r11.y2(r2)
            return
        L105:
            int r14 = r14 + 1
            goto Le9
        L108:
            return
    }

    @Override // K.AbstractC1526c
    public final p173i1.T v2() {
            r0 = this;
            r0 = 0
            return r0
    }
}
