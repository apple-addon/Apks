package S;

/* JADX INFO: renamed from: S.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2046a0 implements S.Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.C2057e.InterfaceC0196e f18712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.C2057e.m f18713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S.F.c f18715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f18716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final S.W f18718g;

    public C2046a0(S.C2057e.InterfaceC0196e r1, S.C2057e.m r2, float r3, S.F.c r4, float r5, int r6, S.W r7) {
            r0 = this;
            r0.<init>()
            r0.f18712a = r1
            r0.f18713b = r2
            r0.f18714c = r3
            r0.f18715d = r4
            r0.f18716e = r5
            r0.f18717f = r6
            r0.f18718g = r7
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L57
        L3:
            boolean r0 = r3 instanceof S.C2046a0
            if (r0 != 0) goto L8
            goto L55
        L8:
            S.a0 r3 = (S.C2046a0) r3
            r3.getClass()
            S.e$e r0 = r2.f18712a
            S.e$e r1 = r3.f18712a
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L18
            goto L55
        L18:
            S.e$m r0 = r2.f18713b
            S.e$m r1 = r3.f18713b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L23
            goto L55
        L23:
            float r0 = r2.f18714c
            float r1 = r3.f18714c
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L2e
            goto L55
        L2e:
            S.F$c r0 = r2.f18715d
            S.F$c r1 = r3.f18715d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L39
            goto L55
        L39:
            float r0 = r2.f18716e
            float r1 = r3.f18716e
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L44
            goto L55
        L44:
            int r0 = r2.f18717f
            int r1 = r3.f18717f
            if (r0 == r1) goto L4b
            goto L55
        L4b:
            S.W r2 = r2.f18718g
            S.W r3 = r3.f18718g
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L57
        L55:
            r2 = 0
            return r2
        L57:
            r2 = 1
            return r2
    }

    @Override // S.Y
    public final S.F f() {
            r0 = this;
            S.F$c r0 = r0.f18715d
            return r0
    }

    public final int g(java.util.List r25, int r26, int r27, int r28, int r29, S.W r30) {
            r24 = this;
            r0 = r25
            r1 = r26
            boolean r2 = r0.isEmpty()
            r3 = 0
            if (r2 == 0) goto L11
            long r0 = F.C1100h.a(r3, r3)
            goto L143
        L11:
            r2 = 2147483647(0x7fffffff, float:NaN)
            long r6 = O1.b.a(r3, r1, r3, r2)
            S.M r8 = new S.M
            r9 = r27
            r10 = r28
            r5 = r30
            r4 = r8
            r8 = r29
            r4.<init>(r5, r6, r8, r9, r10)
            r8 = r4
            java.lang.Object r4 = p042bi.v.e0(r3, r0)
            m1.u r4 = (p252m1.InterfaceC5472u) r4
            if (r4 == 0) goto L34
            int r5 = r4.o(r1)
            goto L35
        L34:
            r5 = r3
        L35:
            if (r4 == 0) goto L3c
            int r6 = r4.v(r5)
            goto L3d
        L3c:
            r6 = r3
        L3d:
            int r7 = r0.size()
            r9 = 1
            if (r7 <= r9) goto L46
            r7 = r9
            goto L48
        L46:
            r7 = r9
            r9 = r3
        L48:
            long r11 = F.C1100h.a(r1, r2)
            r19 = 0
            if (r4 != 0) goto L53
            r13 = r19
            goto L5d
        L53:
            long r13 = F.C1100h.a(r6, r5)
            F.h r10 = new F.h
            r10.<init>(r13)
            r13 = r10
        L5d:
            r10 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            S.M$b r9 = r8.b(r9, r10, r11, r13, r14, r15, r16, r17, r18)
            boolean r9 = r9.f18625b
            r20 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r9 == 0) goto L8e
            if (r4 == 0) goto L79
            r9 = r7
        L76:
            r5 = r30
            goto L7b
        L79:
            r9 = r3
            goto L76
        L7b:
            F.h r0 = r5.a(r3, r3, r9)
            if (r0 == 0) goto L87
            long r0 = r0.f3635a
            long r0 = r0 & r20
            int r0 = (int) r0
            goto L88
        L87:
            r0 = r3
        L88:
            long r0 = F.C1100h.a(r0, r3)
            goto L143
        L8e:
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r12 = r1
            r10 = r3
            r13 = r10
            r22 = r13
            r11 = r14
            r9 = r16
        L9d:
            if (r10 >= r4) goto L13d
            int r6 = r12 - r6
            int r12 = r10 + 1
            int r16 = java.lang.Math.max(r9, r5)
            java.lang.Object r5 = p042bi.v.e0(r12, r0)
            m1.u r5 = (p252m1.InterfaceC5472u) r5
            if (r5 == 0) goto Lb4
            int r9 = r5.o(r1)
            goto Lb5
        Lb4:
            r9 = r3
        Lb5:
            if (r5 == 0) goto Lbe
            int r13 = r5.v(r9)
            int r13 = r13 + r27
            goto Lbf
        Lbe:
            r13 = r3
        Lbf:
            int r10 = r10 + 2
            int r14 = r0.size()
            if (r10 >= r14) goto Lc9
            r10 = r7
            goto Lca
        Lc9:
            r10 = r3
        Lca:
            int r14 = r12 - r22
            r18 = r10
            r17 = r12
            r10 = r14
            r14 = r11
            long r11 = F.C1100h.a(r6, r2)
            if (r5 != 0) goto Ldd
            r7 = r19
        Lda:
            r2 = r17
            goto Le7
        Ldd:
            long r2 = F.C1100h.a(r13, r9)
            F.h r7 = new F.h
            r7.<init>(r2)
            goto Lda
        Le7:
            r17 = 0
            r3 = r9
            r9 = r18
            r18 = 0
            r23 = r13
            r13 = r7
            r7 = r23
            S.M$b r9 = r8.b(r9, r10, r11, r13, r14, r15, r16, r17, r18)
            boolean r11 = r9.f18624a
            if (r11 == 0) goto L12d
            int r16 = r16 + r28
            int r12 = r16 + r15
            r11 = r14
            r14 = r10
            if (r5 == 0) goto L106
            r10 = 1
        L104:
            r13 = r6
            goto L108
        L106:
            r10 = 0
            goto L104
        L108:
            S.M$a r5 = r8.a(r9, r10, r11, r12, r13, r14)
            r14 = r11
            int r13 = r7 - r27
            int r11 = r14 + 1
            boolean r6 = r9.f18625b
            if (r6 == 0) goto L126
            if (r5 == 0) goto L123
            boolean r0 = r5.f18623d
            if (r0 != 0) goto L123
            long r0 = r5.f18622c
            long r0 = r0 & r20
            int r0 = (int) r0
            int r0 = r0 + r28
            int r12 = r12 + r0
        L123:
            r15 = r12
            r13 = r2
            goto L13d
        L126:
            r22 = r2
            r15 = r12
            r6 = r13
            r9 = 0
            r12 = r1
            goto L133
        L12d:
            r13 = r6
            r6 = r7
            r12 = r13
            r11 = r14
            r9 = r16
        L133:
            r10 = r2
            r13 = r10
            r5 = r3
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            r7 = 1
            goto L9d
        L13d:
            int r15 = r15 - r28
            long r0 = F.C1100h.a(r15, r13)
        L143:
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 1
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            S.e$e r2 = r3.f18712a
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            S.e$m r0 = r3.f18713b
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            float r2 = r3.f18714c
            int r0 = F9.g.b(r2, r0, r1)
            S.F$c r2 = r3.f18715d
            O0.c$c r2 = r2.f18570a
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            float r0 = r3.f18716e
            int r0 = F9.g.b(r0, r2, r1)
            r2 = 2147483647(0x7fffffff, float:NaN)
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r3.f18717f
            int r0 = I.W.a(r2, r0, r1)
            S.W r3 = r3.f18718g
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    @Override // S.Y
    public final boolean i() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // S.Y
    public final S.C2057e.InterfaceC0196e m() {
            r0 = this;
            S.e$e r0 = r0.f18712a
            return r0
    }

    @Override // S.Y
    public final S.C2057e.m n() {
            r0 = this;
            S.e$m r0 = r0.f18713b
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement="
            r0.<init>(r1)
            S.e$e r1 = r3.f18712a
            r0.append(r1)
            java.lang.String r1 = ", verticalArrangement="
            r0.append(r1)
            S.e$m r1 = r3.f18713b
            r0.append(r1)
            java.lang.String r1 = ", mainAxisSpacing="
            r0.append(r1)
            float r1 = r3.f18714c
            java.lang.String r2 = ", crossAxisAlignment="
            J3.C1358q.e(r1, r2, r0)
            S.F$c r1 = r3.f18715d
            r0.append(r1)
            java.lang.String r1 = ", crossAxisArrangementSpacing="
            r0.append(r1)
            float r1 = r3.f18716e
            java.lang.String r2 = ", maxItemsInMainAxis=2147483647, maxLines="
            J3.C1358q.e(r1, r2, r0)
            int r1 = r3.f18717f
            r0.append(r1)
            java.lang.String r1 = ", overflow="
            r0.append(r1)
            S.W r3 = r3.f18718g
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
