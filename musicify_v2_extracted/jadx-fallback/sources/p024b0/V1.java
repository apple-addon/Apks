package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V1 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<java.lang.Boolean> f34419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<java.util.List<U0.d>> f34420b;

    public V1(p308oi.a<java.lang.Boolean> r1, p308oi.a<? extends java.util.List<U0.d>> r2) {
            r0 = this;
            r0.<init>()
            r0.f34419a = r1
            r0.f34420b = r2
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r21, java.util.List<? extends p252m1.Z> r22, long r23) {
            r20 = this;
            r0 = r20
            r1 = r22
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            r2.<init>(r3)
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            int r4 = r3.size()
            r6 = 0
        L15:
            if (r6 >= r4) goto L2c
            java.lang.Object r7 = r1.get(r6)
            r8 = r7
            m1.Z r8 = (p252m1.Z) r8
            java.lang.Object r8 = r8.d()
            boolean r8 = r8 instanceof p024b0.Y1
            if (r8 != 0) goto L29
            r2.add(r7)
        L29:
            int r6 = r6 + 1
            goto L15
        L2c:
            oi.a<java.util.List<U0.d>> r4 = r0.f34420b
            java.lang.Object r4 = r4.invoke()
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto Lb0
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r4.size()
            r7.<init>(r8)
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            r9 = 0
        L47:
            if (r9 >= r8) goto Lad
            java.lang.Object r10 = r4.get(r9)
            U0.d r10 = (U0.d) r10
            if (r10 == 0) goto L9e
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.Object r12 = r2.get(r9)
            m1.Z r12 = (p252m1.Z) r12
            float r13 = r10.f21747c
            float r14 = r10.f21745a
            float r13 = r13 - r14
            double r5 = (double) r13
            double r5 = java.lang.Math.floor(r5)
            float r5 = (float) r5
            int r5 = (int) r5
            float r6 = r10.f21748d
            float r10 = r10.f21746b
            float r6 = r6 - r10
            r13 = r2
            r15 = r3
            double r2 = (double) r6
            double r2 = java.lang.Math.floor(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            r3 = 5
            long r2 = O1.b.b(r5, r2, r3)
            m1.y0 r2 = r12.z(r2)
            int r3 = java.lang.Math.round(r14)
            int r5 = java.lang.Math.round(r10)
            r6 = r4
            long r3 = (long) r3
            r10 = 32
            long r3 = r3 << r10
            r16 = r3
            long r3 = (long) r5
            r18 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r18
            long r3 = r16 | r3
            O1.j r5 = new O1.j
            r5.<init>(r3)
            r11.<init>(r2, r5)
            goto La2
        L9e:
            r13 = r2
            r15 = r3
            r6 = r4
            r11 = 0
        La2:
            if (r11 == 0) goto La7
            r7.add(r11)
        La7:
            int r9 = r9 + 1
            r4 = r6
            r2 = r13
            r3 = r15
            goto L47
        Lad:
            r6 = r7
        Lae:
            r15 = r3
            goto Lb2
        Lb0:
            r6 = 0
            goto Lae
        Lb2:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            r2.<init>(r3)
            int r3 = r15.size()
            r5 = 0
        Lc0:
            if (r5 >= r3) goto Ld7
            java.lang.Object r4 = r1.get(r5)
            r7 = r4
            m1.Z r7 = (p252m1.Z) r7
            java.lang.Object r7 = r7.d()
            boolean r7 = r7 instanceof p024b0.Y1
            if (r7 == 0) goto Ld4
            r2.add(r4)
        Ld4:
            int r5 = r5 + 1
            goto Lc0
        Ld7:
            oi.a<java.lang.Boolean> r0 = r0.f34419a
            java.util.ArrayList r0 = p024b0.S.d(r2, r0)
            int r1 = O1.a.h(r23)
            int r2 = O1.a.g(r23)
            Aa.h r3 = new Aa.h
            r4 = 4
            r3.<init>(r6, r4, r0)
            bi.y r0 = p042bi.y.f36259a
            r4 = r21
            m1.b0 r0 = r4.G0(r1, r2, r0, r3)
            return r0
    }
}
