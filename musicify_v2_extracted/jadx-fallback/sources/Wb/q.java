package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Wb.A f24945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Wb.C f24946b;

    public q(Wb.A r1, Wb.C r2) {
            r0 = this;
            r0.<init>()
            r0.f24945a = r1
            r0.f24946b = r2
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r12, java.util.List<? extends p252m1.Z> r13, long r14) {
            r11 = this;
            java.lang.String r0 = "$this$Layout"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "measurables"
            kotlin.jvm.internal.l.g(r13, r0)
            int r0 = O1.a.h(r14)
            boolean r1 = O1.a.c(r14)
            if (r1 == 0) goto L19
            int r14 = O1.a.g(r14)
            goto L1d
        L19:
            int r14 = O1.a.i(r14)
        L1d:
            Wb.A r15 = r11.f24945a
            Wb.C r11 = r11.f24946b
            int r1 = r15.a(r11)
            int[] r2 = new int[r1]
            r3 = 0
            if (r1 != 0) goto L2b
            goto L63
        L2b:
            float r4 = r15.e()
            Wb.C r5 = Wb.C.Start
            if (r11 != r5) goto L35
            r5 = r3
            goto L37
        L35:
            int r5 = r1 + (-1)
        L37:
            r6 = 1065353216(0x3f800000, float:1.0)
            float r7 = r15.c(r11)
            float r6 = r6 - r7
            r7 = r3
            r8 = r7
        L40:
            if (r7 >= r1) goto L5c
            if (r7 == r5) goto L59
            float r9 = (float) r0
            int r10 = r15.f(r11, r7)
            float r10 = (float) r10
            float r10 = r10 * r4
            float r9 = r9 - r10
            r10 = 0
            float r9 = p425ui.j.g(r9, r10, r4)
            float r9 = r9 * r6
            int r9 = p347qi.a.b(r9)
            r2[r7] = r9
            int r8 = r8 + r9
        L59:
            int r7 = r7 + 1
            goto L40
        L5c:
            int r11 = r0 - r8
            if (r11 >= 0) goto L61
            r11 = r3
        L61:
            r2[r5] = r11
        L63:
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r11 = new java.util.ArrayList
            r15 = 10
            int r15 = p042bi.p.A(r13, r15)
            r11.<init>(r15)
            java.util.Iterator r13 = r13.iterator()
            r15 = r3
        L75:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto Lab
            java.lang.Object r1 = r13.next()
            int r4 = r15 + 1
            if (r15 < 0) goto La6
            m1.Z r1 = (p252m1.Z) r1
            r15 = r2[r15]
            r5 = 1
            if (r15 < 0) goto L8c
            r6 = r5
            goto L8d
        L8c:
            r6 = r3
        L8d:
            if (r14 < 0) goto L90
            goto L91
        L90:
            r5 = r3
        L91:
            r5 = r5 & r6
            if (r5 != 0) goto L99
            java.lang.String r5 = "width and height must be >= 0"
            O1.i.a(r5)
        L99:
            long r5 = O1.b.h(r15, r15, r14, r14)
            m1.y0 r15 = r1.z(r5)
            r11.add(r15)
            r15 = r4
            goto L75
        La6:
            p042bi.o.z()
            r11 = 0
            throw r11
        Lab:
            Ac.a r13 = new Ac.a
            r15 = 2
            r13.<init>(r11, r15)
            bi.y r11 = p042bi.y.f36259a
            m1.b0 r11 = r12.G0(r0, r14, r11, r13)
            return r11
    }
}
