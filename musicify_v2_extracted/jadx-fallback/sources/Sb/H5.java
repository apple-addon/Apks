package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H5 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f19547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Sb.A5 f19548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f19549c;

    public H5(float r1, Sb.A5 r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.f19547a = r1
            r0.f19548b = r2
            r0.f19549c = r3
            return
    }

    public static final p252m1.Z a(java.util.List<? extends p252m1.Z> r2, Sb.L5 r3) {
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L19
            java.lang.Object r0 = r2.next()
            m1.Z r0 = (p252m1.Z) r0
            java.lang.Object r1 = p252m1.D.a(r0)
            if (r1 != r3) goto L6
            return r0
        L19:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            java.lang.String r3 = "Collection contains no element matching the predicate."
            r2.<init>(r3)
            throw r2
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r25, java.util.List<? extends p252m1.Z> r26, long r27) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            java.lang.String r3 = "$this$Layout"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "measurables"
            kotlin.jvm.internal.l.g(r2, r3)
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r10 = 10
            r4 = r27
            long r11 = O1.a.a(r4, r6, r7, r8, r9, r10)
            Sb.L5 r3 = Sb.L5.Leading
            m1.Z r3 = a(r2, r3)
            m1.y0 r3 = r3.z(r11)
            int r4 = O1.a.h(r27)
            int r5 = r3.f65019a
            int r4 = r4 - r5
            r5 = 0
            if (r4 >= 0) goto L32
            r14 = r5
            goto L33
        L32:
            r14 = r4
        L33:
            Sb.L5 r4 = Sb.L5.Trailing
            m1.Z r4 = a(r2, r4)
            r15 = 0
            r16 = 0
            r13 = 0
            r17 = 13
            long r6 = O1.a.a(r11, r13, r14, r15, r16, r17)
            m1.y0 r4 = r4.z(r6)
            int r6 = O1.a.h(r27)
            int r7 = r3.f65019a
            int r6 = r6 - r7
            int r7 = r4.f65019a
            int r6 = r6 - r7
            if (r6 >= 0) goto L55
            r13 = r5
            goto L56
        L55:
            r13 = r6
        L56:
            Sb.L5 r6 = Sb.L5.Main
            m1.Z r6 = a(r2, r6)
            r15 = 0
            r16 = 0
            r17 = 12
            r14 = r13
            long r7 = O1.a.a(r11, r13, r14, r15, r16, r17)
            m1.y0 r15 = r6.z(r7)
            float r6 = r0.f19547a
            int r6 = r1.x0(r6)
            Sb.A5$b r7 = Sb.A5.b.f19344a
            Sb.A5 r8 = r0.f19548b
            boolean r7 = kotlin.jvm.internal.l.c(r8, r7)
            if (r7 == 0) goto L82
            int r7 = r3.f65019a
            if (r7 != 0) goto L7f
            goto L99
        L7f:
            r22 = r7
            goto L9b
        L82:
            Sb.A5$a r7 = Sb.A5.a.f19343a
            boolean r7 = kotlin.jvm.internal.l.c(r8, r7)
            if (r7 != 0) goto L99
            Sb.A5$c r7 = Sb.A5.c.f19345a
            boolean r7 = kotlin.jvm.internal.l.c(r8, r7)
            if (r7 == 0) goto L93
            goto L99
        L93:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L99:
            r22 = r6
        L9b:
            Sb.A5$c r7 = Sb.A5.c.f19345a
            boolean r7 = kotlin.jvm.internal.l.c(r8, r7)
            if (r7 == 0) goto La5
            r0 = 0
            goto Ld8
        La5:
            int r7 = O1.a.h(r27)
            int r7 = r7 - r22
            int r7 = r7 - r6
            if (r7 >= 0) goto Laf
            r7 = r5
        Laf:
            Sb.L5 r6 = Sb.L5.Divider
            m1.Z r2 = a(r2, r6)
            float r0 = r0.f19549c
            int r0 = r1.x0(r0)
            r6 = 1
            if (r0 >= r6) goto Lbf
            r0 = r6
        Lbf:
            if (r7 < 0) goto Lc3
            r8 = r6
            goto Lc4
        Lc3:
            r8 = r5
        Lc4:
            if (r0 < 0) goto Lc7
            goto Lc8
        Lc7:
            r6 = r5
        Lc8:
            r6 = r6 & r8
            if (r6 != 0) goto Ld0
            java.lang.String r6 = "width and height must be >= 0"
            O1.i.a(r6)
        Ld0:
            long r6 = O1.b.h(r7, r7, r0, r0)
            m1.y0 r0 = r2.z(r6)
        Ld8:
            if (r0 == 0) goto Ldf
            int r2 = r0.f65020b
            r23 = r2
            goto Le1
        Ldf:
            r23 = r5
        Le1:
            int r2 = r3.f65020b
            int r6 = r15.f65020b
            int r7 = r4.f65020b
            int r6 = java.lang.Math.max(r6, r7)
            int r2 = java.lang.Math.max(r2, r6)
            int r2 = r2 + r23
            int r6 = O1.a.i(r27)
            int r2 = java.lang.Math.max(r2, r6)
            int r6 = O1.a.g(r27)
            if (r2 <= r6) goto L102
            r17 = r6
            goto L104
        L102:
            r17 = r2
        L104:
            int r2 = r17 - r23
            int r6 = r15.f65020b
            int r2 = r2 - r6
            int r2 = r2 / 2
            if (r2 >= 0) goto L110
            r16 = r5
            goto L112
        L110:
            r16 = r2
        L112:
            int r2 = O1.a.h(r27)
            Sb.G5 r13 = new Sb.G5
            r19 = r27
            r21 = r0
            r14 = r3
            r18 = r4
            r13.<init>(r14, r15, r16, r17, r18, r19, r21, r22, r23)
            r6 = r17
            bi.y r0 = p042bi.y.f36259a
            m1.b0 r0 = r1.G0(r2, r6, r0, r13)
            return r0
    }
}
