package E1;

/* JADX INFO: renamed from: E1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1059s implements Re.Q {
    public static final int b(p291o1.L r4, p252m1.AbstractC5433a r5) {
            o1.L r0 = r4.p0()
            if (r0 == 0) goto L7
            goto L1d
        L7:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Child of "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = " cannot be null when calculating alignment line"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            p234l1.a.b(r1)
        L1d:
            m1.b0 r1 = r4.w0()
            java.util.Map r1 = r1.j()
            boolean r1 = r1.containsKey(r5)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == 0) goto L42
            m1.b0 r4 = r4.w0()
            java.util.Map r4 = r4.j()
            java.lang.Object r4 = r4.get(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L48
            int r4 = r4.intValue()
            return r4
        L42:
            int r1 = r0.h(r5)
            if (r1 != r2) goto L49
        L48:
            return r2
        L49:
            r2 = 1
            r0.f66553k = r2
            r4.l = r2
            r4.O0()
            r2 = 0
            r0.f66553k = r2
            r4.l = r2
            boolean r4 = r5 instanceof p252m1.C5461o
            if (r4 == 0) goto L67
            long r4 = r0.B0()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            int r1 = r1 + r4
            return r1
        L67:
            long r4 = r0.B0()
            r0 = 32
            long r4 = r4 >> r0
            int r4 = (int) r4
            int r1 = r1 + r4
            return r1
    }

    public static final Y2.e c(p308oi.a r2, p506z0.InterfaceC6988n r3) {
            r0 = -242680581(0xfffffffff188fcfb, float:-1.3566655E30)
            r3.z(r0)
            r0 = -1287793883(0xffffffffb33dd325, float:-4.4197026E-8)
            r3.z(r0)
            int r0 = r3.K()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.N()
            Y2.e r1 = new Y2.e
            r1.<init>(r0, r2)
            r3.N()
            return r1
    }

    public static final java.util.List d(W.K0.a r19, int r20, int r21, java.util.ArrayList r22, F.AbstractC1101i r23, int r24, int r25, int r26, int r27, p308oi.l r28) {
            r0 = r20
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = 1
            if (r19 == 0) goto L14b
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto L14b
            int r5 = r2.f3637b
            if (r5 == 0) goto L14b
            int r6 = r21 - r0
            r7 = -1
            r8 = 0
            if (r6 < 0) goto L47
            if (r5 != 0) goto L1e
            goto L47
        L1e:
            ui.f r5 = p425ui.j.n(r8, r5)
            int r6 = r5.f76976a
            int r5 = r5.f76977b
            r9 = r7
            if (r6 > r5) goto L37
        L29:
            int r10 = r2.b(r6)
            if (r10 > r0) goto L37
            int r9 = r2.b(r6)
            if (r6 == r5) goto L37
            int r6 = r6 + r4
            goto L29
        L37:
            if (r9 != r7) goto L3c
            F.A r0 = F.C1102j.f3638a
            goto L49
        L3c:
            F.A r0 = F.C1102j.f3638a
            F.A r0 = new F.A
            r0.<init>(r4)
            r0.e(r9)
            goto L49
        L47:
            F.A r0 = F.C1102j.f3638a
        L49:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            int r9 = r1.size()
            r6.<init>(r9)
            int r9 = r1.size()
            r10 = r8
        L5c:
            if (r10 >= r9) goto L86
            java.lang.Object r11 = r1.get(r10)
            r12 = r11
            W.Y r12 = (W.Y) r12
            int r12 = r12.getIndex()
            int[] r13 = r2.f3636a
            int r14 = r2.f3637b
            r15 = r8
        L6e:
            if (r15 >= r14) goto L7f
            r25 = r4
            r4 = r13[r15]
            if (r4 != r12) goto L7a
            r6.add(r11)
            goto L81
        L7a:
            int r15 = r15 + 1
            r4 = r25
            goto L6e
        L7f:
            r25 = r4
        L81:
            int r10 = r10 + 1
            r4 = r25
            goto L5c
        L86:
            r25 = r4
            int[] r2 = r0.f3636a
            int r0 = r0.f3637b
            r4 = r8
        L8d:
            if (r4 >= r0) goto L14a
            r9 = r2[r4]
            java.util.Iterator r10 = r1.iterator()
            r11 = r8
        L96:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto Lac
            java.lang.Object r12 = r10.next()
            W.Y r12 = (W.Y) r12
            int r12 = r12.getIndex()
            if (r12 != r9) goto La9
            goto Lad
        La9:
            int r11 = r11 + 1
            goto L96
        Lac:
            r11 = r7
        Lad:
            if (r11 != r7) goto Lbc
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r12 = r28
            java.lang.Object r10 = r12.invoke(r10)
            W.Y r10 = (W.Y) r10
            goto Lc4
        Lbc:
            r12 = r28
            java.lang.Object r10 = r1.remove(r11)
            W.Y r10 = (W.Y) r10
        Lc4:
            int r13 = r10.j()
            r19 = 32
            if (r11 != r7) goto Ld4
            r20 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            goto Lef
        Ld4:
            long r17 = r10.m(r8)
            boolean r11 = r10.g()
            if (r11 == 0) goto Le7
            r20 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r14 = r17 & r20
        Le5:
            int r11 = (int) r14
            goto Lef
        Le7:
            r20 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r14 = r17 >> r19
            goto Le5
        Lef:
            int r14 = r6.size()
            r15 = r8
        Lf4:
            if (r15 >= r14) goto L109
            java.lang.Object r16 = r6.get(r15)
            r17 = r16
            W.Y r17 = (W.Y) r17
            int r7 = r17.getIndex()
            if (r7 == r9) goto L105
            goto L10b
        L105:
            int r15 = r15 + 1
            r7 = -1
            goto Lf4
        L109:
            r16 = 0
        L10b:
            r7 = r16
            W.Y r7 = (W.Y) r7
            if (r7 == 0) goto L125
            long r14 = r7.m(r8)
            boolean r7 = r7.g()
            if (r7 == 0) goto L11f
            long r14 = r14 & r20
        L11d:
            int r7 = (int) r14
            goto L122
        L11f:
            long r14 = r14 >> r19
            goto L11d
        L122:
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L128
        L125:
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L122
        L128:
            if (r11 != r9) goto L12c
            int r11 = -r3
            goto L131
        L12c:
            int r14 = -r3
            int r11 = java.lang.Math.max(r14, r11)
        L131:
            if (r7 == r9) goto L138
            int r7 = r7 - r13
            int r11 = java.lang.Math.min(r11, r7)
        L138:
            r10.l()
            r7 = r26
            r9 = r27
            r10.i(r11, r8, r7, r9)
            r5.add(r10)
            int r4 = r4 + 1
            r7 = -1
            goto L8d
        L14a:
            return r5
        L14b:
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    public static final void e(Mi.b r1, Mi.a r2, Ei.InterfaceC1072e r3, p087dj.f r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = "from"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "scopeOwner"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "name"
            kotlin.jvm.internal.l.g(r4, r1)
            return
    }

    public static final void f(Mi.b r1, Mi.a r2, Ei.I r3, p087dj.f r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = "from"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "scopeOwner"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "name"
            kotlin.jvm.internal.l.g(r4, r1)
            dj.c r1 = r3.c()
            dj.d r1 = r1.f56897a
            java.lang.String r1 = r1.f56900a
            java.lang.String r2 = r4.e()
            java.lang.String r3 = "asString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r2 = "packageFqName"
            kotlin.jvm.internal.l.g(r1, r2)
            return
    }

    public static final android.view.inputmethod.ExtractedText g(E1.L r4) {
            android.view.inputmethod.ExtractedText r0 = new android.view.inputmethod.ExtractedText
            r0.<init>()
            z1.c r1 = r4.f3071a
            java.lang.String r1 = r1.f86347b
            r0.text = r1
            r2 = 0
            r0.startOffset = r2
            int r1 = r1.length()
            r0.partialEndOffset = r1
            r1 = -1
            r0.partialStartOffset = r1
            long r1 = r4.f3072b
            int r3 = p507z1.W.g(r1)
            r0.selectionStart = r3
            int r1 = p507z1.W.f(r1)
            r0.selectionEnd = r1
            z1.c r4 = r4.f3071a
            java.lang.String r4 = r4.f86347b
            r1 = 10
            boolean r4 = Gj.A.G(r4, r1)
            r4 = r4 ^ 1
            r0.flags = r4
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.b0()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }
}
