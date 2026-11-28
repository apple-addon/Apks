package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m6 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p466x0.InterfaceC6723a0 f79416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.C2057e.f f79417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O0.e.a f79418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f79419d;

    public m6(p466x0.InterfaceC6723a0 r1, S.C2057e.f r2, O0.e.a r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f79416a = r1
            r0.f79417b = r2
            r0.f79418c = r3
            r0.f79419d = r4
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            r2 = r4
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            r0 = r3
        L9:
            if (r3 >= r2) goto L19
            java.lang.Object r1 = r4.get(r3)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            int r1 = r1.v(r5)
            int r0 = r0 + r1
            int r3 = r3 + 1
            goto L9
        L19:
            return r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r21, java.util.List<? extends p252m1.Z> r22, long r23) {
            r20 = this;
            r8 = r20
            r7 = r21
            r0 = r22
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        Lf:
            java.lang.String r4 = "Collection contains no element matching the predicate."
            if (r3 >= r1) goto L11e
            java.lang.Object r5 = r0.get(r3)
            m1.Z r5 = (p252m1.Z) r5
            java.lang.Object r6 = p252m1.D.a(r5)
            java.lang.String r9 = "navigationIcon"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r9)
            if (r6 == 0) goto L118
            r13 = 0
            r14 = 0
            r11 = 0
            r12 = 0
            r15 = 14
            r9 = r23
            long r11 = O1.a.a(r9, r11, r12, r13, r14, r15)
            m1.y0 r1 = r5.z(r11)
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            int r5 = r3.size()
            r6 = r2
        L3d:
            if (r6 >= r5) goto L10f
            java.lang.Object r9 = r0.get(r6)
            m1.Z r9 = (p252m1.Z) r9
            java.lang.Object r10 = p252m1.D.a(r9)
            java.lang.String r11 = "actionIcons"
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L109
            r17 = 0
            r18 = 0
            r15 = 0
            r16 = 0
            r19 = 14
            r13 = r23
            long r5 = O1.a.a(r13, r15, r16, r17, r18, r19)
            m1.y0 r5 = r9.z(r5)
            int r6 = O1.a.h(r23)
            r9 = 2147483647(0x7fffffff, float:NaN)
            if (r6 != r9) goto L74
            int r6 = O1.a.h(r23)
        L71:
            r16 = r6
            goto L82
        L74:
            int r6 = O1.a.h(r23)
            int r10 = r1.f65019a
            int r6 = r6 - r10
            int r10 = r5.f65019a
            int r6 = r6 - r10
            if (r6 >= 0) goto L71
            r6 = r2
            goto L71
        L82:
            int r3 = r3.size()
            r6 = r2
        L87:
            if (r6 >= r3) goto L100
            java.lang.Object r10 = r0.get(r6)
            m1.Z r10 = (p252m1.Z) r10
            java.lang.Object r11 = p252m1.D.a(r10)
            java.lang.String r12 = "title"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto Lfb
            r17 = 0
            r18 = 0
            r15 = 0
            r19 = 12
            r13 = r23
            long r3 = O1.a.a(r13, r15, r16, r17, r18, r19)
            m1.y0 r3 = r10.z(r3)
            m1.o r0 = p252m1.C5435b.f64952b
            int r4 = r3.h(r0)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 == r6) goto Lbb
            int r0 = r3.h(r0)
            goto Lbc
        Lbb:
            r0 = r2
        Lbc:
            x0.a0 r4 = r8.f79416a
            float r4 = r4.invoke()
            boolean r6 = java.lang.Float.isNaN(r4)
            if (r6 == 0) goto Lca
            r4 = r2
            goto Lce
        Lca:
            int r4 = p347qi.a.b(r4)
        Lce:
            float r6 = r8.f79419d
            int r6 = r7.x0(r6)
            int r10 = r3.f65020b
            int r10 = java.lang.Math.max(r6, r10)
            int r6 = O1.a.g(r23)
            if (r6 != r9) goto Le2
            r2 = r10
            goto Le7
        Le2:
            int r4 = r4 + r10
            if (r4 >= 0) goto Le6
            goto Le7
        Le6:
            r2 = r4
        Le7:
            int r11 = O1.a.h(r23)
            r9 = r0
            w0.l6 r0 = new w0.l6
            r4 = r5
            r5 = r23
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            bi.y r1 = p042bi.y.f36259a
            m1.b0 r0 = r7.G0(r11, r2, r1, r0)
            return r0
        Lfb:
            int r6 = r6 + 1
            r8 = r20
            goto L87
        L100:
            Q1.a.c(r4)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L109:
            int r6 = r6 + 1
            r8 = r20
            goto L3d
        L10f:
            Q1.a.c(r4)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L118:
            int r3 = r3 + 1
            r8 = r20
            goto Lf
        L11e:
            Q1.a.c(r4)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(p252m1.InterfaceC5474v r6, java.util.List<? extends p252m1.InterfaceC5472u> r7, int r8) {
            r5 = this;
            float r5 = r5.f79419d
            int r5 = r6.x0(r5)
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto Lf
            r6 = 0
            goto L3e
        Lf:
            java.lang.Object r6 = r7.get(r0)
            m1.u r6 = (p252m1.InterfaceC5472u) r6
            int r6 = r6.o(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = p042bi.o.s(r7)
            r2 = 1
            if (r2 > r1) goto L3e
        L24:
            java.lang.Object r3 = r7.get(r2)
            m1.u r3 = (p252m1.InterfaceC5472u) r3
            int r3 = r3.o(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L39
            r6 = r3
        L39:
            if (r2 == r1) goto L3e
            int r2 = r2 + 1
            goto L24
        L3e:
            if (r6 == 0) goto L44
            int r0 = r6.intValue()
        L44:
            int r5 = java.lang.Math.max(r5, r0)
            return r5
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(p252m1.InterfaceC5474v r6, java.util.List<? extends p252m1.InterfaceC5472u> r7, int r8) {
            r5 = this;
            float r5 = r5.f79419d
            int r5 = r6.x0(r5)
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto Lf
            r6 = 0
            goto L3e
        Lf:
            java.lang.Object r6 = r7.get(r0)
            m1.u r6 = (p252m1.InterfaceC5472u) r6
            int r6 = r6.f(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = p042bi.o.s(r7)
            r2 = 1
            if (r2 > r1) goto L3e
        L24:
            java.lang.Object r3 = r7.get(r2)
            m1.u r3 = (p252m1.InterfaceC5472u) r3
            int r3 = r3.f(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L39
            r6 = r3
        L39:
            if (r2 == r1) goto L3e
            int r2 = r2 + 1
            goto L24
        L3e:
            if (r6 == 0) goto L44
            int r0 = r6.intValue()
        L44:
            int r5 = java.lang.Math.max(r5, r0)
            return r5
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            r2 = r4
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            r0 = r3
        L9:
            if (r3 >= r2) goto L19
            java.lang.Object r1 = r4.get(r3)
            m1.u r1 = (p252m1.InterfaceC5472u) r1
            int r1 = r1.x(r5)
            int r0 = r0 + r1
            int r3 = r3 + 1
            goto L9
        L19:
            return r0
    }
}
