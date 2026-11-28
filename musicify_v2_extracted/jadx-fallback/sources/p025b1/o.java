package p025b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {
    public static final void a(p025b1.c r7, p025b1.k r8) {
            java.util.List<b1.m> r0 = r8.f34958k
            int r0 = r0.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto Lf6
            java.util.List<b1.m> r2 = r8.f34958k
            java.lang.Object r2 = r2.get(r1)
            b1.m r2 = (p025b1.m) r2
            boolean r3 = r2 instanceof p025b1.p
            r4 = 1
            if (r3 == 0) goto L92
            b1.f r3 = new b1.f
            r3.<init>()
            b1.p r2 = (p025b1.p) r2
            java.lang.Object r5 = r2.f34969b
            r3.f34855d = r5
            r3.f34864n = r4
            r3.c()
            V0.k r5 = r3.f34869s
            int r6 = r2.f34970c
            r5.y(r6)
            r3.c()
            r3.c()
            V0.v r5 = r2.f34971d
            r3.f34853b = r5
            r3.c()
            float r5 = r2.f34972e
            r3.f34854c = r5
            r3.c()
            V0.v r5 = r2.f34973f
            r3.f34858g = r5
            r3.c()
            float r5 = r2.f34974g
            r3.f34856e = r5
            r3.c()
            float r5 = r2.f34975h
            r3.f34857f = r5
            r3.f34865o = r4
            r3.c()
            int r5 = r2.f34976j
            r3.f34859h = r5
            r3.f34865o = r4
            r3.c()
            int r5 = r2.f34977k
            r3.f34860i = r5
            r3.f34865o = r4
            r3.c()
            float r5 = r2.l
            r3.f34861j = r5
            r3.f34865o = r4
            r3.c()
            float r5 = r2.f34978x
            r3.f34862k = r5
            r3.f34866p = r4
            r3.c()
            float r5 = r2.f34979y
            r3.l = r5
            r3.f34866p = r4
            r3.c()
            float r2 = r2.f34967H
            r3.f34863m = r2
            r3.f34866p = r4
            r3.c()
            r7.e(r1, r3)
            goto Lf2
        L92:
            boolean r3 = r2 instanceof p025b1.k
            if (r3 == 0) goto Lf2
            b1.c r3 = new b1.c
            r3.<init>()
            b1.k r2 = (p025b1.k) r2
            java.lang.String r5 = r2.f34949a
            r3.f34811k = r5
            r3.c()
            float r5 = r2.f34950b
            r3.l = r5
            r3.f34818s = r4
            r3.c()
            float r5 = r2.f34953e
            r3.f34814o = r5
            r3.f34818s = r4
            r3.c()
            float r5 = r2.f34954f
            r3.f34815p = r5
            r3.f34818s = r4
            r3.c()
            float r5 = r2.f34955g
            r3.f34816q = r5
            r3.f34818s = r4
            r3.c()
            float r5 = r2.f34956h
            r3.f34817r = r5
            r3.f34818s = r4
            r3.c()
            float r5 = r2.f34951c
            r3.f34812m = r5
            r3.f34818s = r4
            r3.c()
            float r5 = r2.f34952d
            r3.f34813n = r5
            r3.f34818s = r4
            r3.c()
            java.util.List<b1.g> r5 = r2.f34957j
            r3.f34806f = r5
            r3.f34807g = r4
            r3.c()
            a(r3, r2)
            r7.e(r1, r3)
        Lf2:
            int r1 = r1 + 1
            goto L7
        Lf6:
            return
    }

    public static final p025b1.n b(p025b1.d r12, p506z0.InterfaceC6988n r13) {
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r13.y(r0)
            O1.c r0 = (O1.c) r0
            int r1 = r12.f34830j
            float r1 = (float) r1
            float r2 = r0.getDensity()
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r3 = (long) r1
            int r1 = java.lang.Float.floatToRawIntBits(r2)
            long r1 = (long) r1
            r5 = 32
            long r3 = r3 << r5
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r6
            long r1 = r1 | r3
            boolean r1 = r13.f(r1)
            java.lang.Object r2 = r13.A()
            if (r1 != 0) goto L31
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto Lc6
        L31:
            b1.c r1 = new b1.c
            r1.<init>()
            b1.k r2 = r12.f34826f
            a(r1, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            float r2 = r12.f34822b
            float r2 = r0.A1(r2)
            float r3 = r12.f34823c
            float r0 = r0.A1(r3)
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r2
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r8 = (long) r0
            long r2 = r2 << r5
            long r8 = r8 & r6
            long r2 = r2 | r8
            float r0 = r12.f34824d
            boolean r4 = java.lang.Float.isNaN(r0)
            if (r4 == 0) goto L65
            long r8 = r2 >> r5
            int r0 = (int) r8
            float r0 = java.lang.Float.intBitsToFloat(r0)
        L65:
            float r4 = r12.f34825e
            boolean r8 = java.lang.Float.isNaN(r4)
            if (r8 == 0) goto L74
            long r8 = r2 & r6
            int r4 = (int) r8
            float r4 = java.lang.Float.intBitsToFloat(r4)
        L74:
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r8 = (long) r0
            int r0 = java.lang.Float.floatToRawIntBits(r4)
            long r10 = (long) r0
            long r4 = r8 << r5
            long r6 = r6 & r10
            long r4 = r4 | r6
            b1.n r0 = new b1.n
            r0.<init>(r1)
            r6 = 16
            long r8 = r12.f34827g
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 == 0) goto L97
            V0.r r1 = new V0.r
            int r6 = r12.f34828h
            r1.<init>(r8, r6)
            goto L98
        L97:
            r1 = 0
        L98:
            U0.f r6 = new U0.f
            r6.<init>(r2)
            z0.C0 r2 = r0.f34961f
            r2.setValue(r6)
            boolean r2 = r12.f34829i
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            z0.C0 r3 = r0.f34962g
            r3.setValue(r2)
            b1.j r2 = r0.f34963h
            z0.C0 r3 = r2.f34940g
            r3.setValue(r1)
            U0.f r1 = new U0.f
            r1.<init>(r4)
            z0.C0 r3 = r2.f34942i
            r3.setValue(r1)
            java.lang.String r12 = r12.f34821a
            r2.f34936c = r12
            r13.t(r0)
            r2 = r0
        Lc6:
            b1.n r2 = (p025b1.n) r2
            return r2
    }
}
