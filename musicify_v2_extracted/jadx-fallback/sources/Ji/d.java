package Ji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements P.b, Ve.InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f9410a;

    public /* synthetic */ d(java.lang.Object r1) {
            r0 = this;
            r0.f9410a = r1
            r0.<init>()
            return
    }

    public d(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f9410a = r1
            return
    }

    public static java.util.ArrayList d(Ji.d r22, java.lang.String r23) {
            r0 = r22
            r1 = r23
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r1.length()
            r4 = 0
            r5 = r4
        Lf:
            r6 = 32
            if (r5 >= r3) goto L20
            char r7 = r1.charAt(r5)
            int r7 = kotlin.jvm.internal.l.h(r7, r6)
            if (r7 > 0) goto L20
            int r5 = r5 + 1
            goto Lf
        L20:
            if (r3 <= r5) goto L31
            int r7 = r3 + (-1)
            char r7 = r1.charAt(r7)
            int r7 = kotlin.jvm.internal.l.h(r7, r6)
            if (r7 > 0) goto L31
            int r3 = r3 + (-1)
            goto L20
        L31:
            r7 = r4
        L32:
            if (r5 >= r3) goto L349
        L34:
            int r8 = r5 + 1
            char r5 = r1.charAt(r5)
            r9 = r5 | 32
            int r10 = r9 + (-97)
            int r11 = r9 + (-122)
            int r11 = r11 * r10
            if (r11 > 0) goto L48
            r10 = 101(0x65, float:1.42E-43)
            if (r9 == r10) goto L48
            goto L4b
        L48:
            if (r8 < r3) goto L346
            r5 = r4
        L4b:
            if (r5 == 0) goto L343
            r9 = r5 | 32
            r10 = 122(0x7a, float:1.71E-43)
            r11 = 1
            if (r9 == r10) goto Lcc
        L54:
            if (r8 >= r3) goto L63
            char r7 = r1.charAt(r8)
            int r7 = kotlin.jvm.internal.l.h(r7, r6)
            if (r7 > 0) goto L63
            int r8 = r8 + 1
            goto L54
        L63:
            r7 = 97
            if (r9 != r7) goto L69
            r7 = r11
            goto L6a
        L69:
            r7 = r4
        L6a:
            r9 = r4
        L6b:
            if (r7 == 0) goto L7e
            r10 = 3
            if (r10 > r9) goto L7e
            r10 = 5
            if (r9 >= r10) goto L7e
            int r10 = r8 + 1
            int r10 = java.lang.Math.min(r10, r3)
            long r12 = p025b1.b.a(r8, r10, r1)
            goto L82
        L7e:
            long r12 = p025b1.b.a(r8, r3, r1)
        L82:
            long r14 = r12 >>> r6
            int r8 = (int) r14
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r14
            int r10 = (int) r12
            float r10 = java.lang.Float.intBitsToFloat(r10)
            boolean r12 = java.lang.Float.isNaN(r10)
            if (r12 != 0) goto Lac
            java.lang.Object r12 = r0.f9410a
            float[] r12 = (float[]) r12
            int r13 = r9 + 1
            r12[r9] = r10
            int r9 = r12.length
            if (r13 < r9) goto Lab
            int r9 = r13 * 2
            float[] r9 = new float[r9]
            r0.f9410a = r9
            int r14 = r12.length
            java.lang.System.arraycopy(r12, r4, r9, r4, r14)
        Lab:
            r9 = r13
        Lac:
            if (r8 >= r3) goto Lc3
            char r12 = r1.charAt(r8)
            int r12 = kotlin.jvm.internal.l.h(r12, r6)
            if (r12 <= 0) goto Lc0
            char r12 = r1.charAt(r8)
            r13 = 44
            if (r12 != r13) goto Lc3
        Lc0:
            int r8 = r8 + 1
            goto Lac
        Lc3:
            if (r8 >= r3) goto Lcb
            boolean r10 = java.lang.Float.isNaN(r10)
            if (r10 == 0) goto L6b
        Lcb:
            r7 = r9
        Lcc:
            java.lang.Object r9 = r0.f9410a
            float[] r9 = (float[]) r9
            r10 = 2
            r12 = 0
            switch(r5) {
                case 65: goto L2fb;
                case 67: goto L2d2;
                case 72: goto L2bd;
                case 76: goto L2a4;
                case 77: goto L27f;
                case 81: goto L25e;
                case 83: goto L23d;
                case 84: goto L224;
                case 86: goto L20f;
                case 90: goto L206;
                case 97: goto L1c2;
                case 99: goto L19c;
                case 104: goto L18a;
                case 108: goto L174;
                case 109: goto L151;
                case 113: goto L133;
                case 115: goto L115;
                case 116: goto Lff;
                case 118: goto Le9;
                case 122: goto L206;
                default: goto Ld5;
            }
        Ld5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown command for: "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Le9:
            int r5 = r7 + (-1)
            r10 = r4
        Lec:
            if (r10 > r5) goto Lfb
            b1.g$r r11 = new b1.g$r
            r12 = r9[r10]
            r11.<init>(r12)
            r2.add(r11)
            int r10 = r10 + 1
            goto Lec
        Lfb:
            r21 = r4
            goto L33e
        Lff:
            int r5 = r7 + (-2)
            r10 = r4
        L102:
            if (r10 > r5) goto Lfb
            b1.g$q r11 = new b1.g$q
            r12 = r9[r10]
            int r13 = r10 + 1
            r13 = r9[r13]
            r11.<init>(r12, r13)
            r2.add(r11)
            int r10 = r10 + 2
            goto L102
        L115:
            int r5 = r7 + (-4)
            r10 = r4
        L118:
            if (r10 > r5) goto Lfb
            b1.g$p r11 = new b1.g$p
            r12 = r9[r10]
            int r13 = r10 + 1
            r13 = r9[r13]
            int r14 = r10 + 2
            r14 = r9[r14]
            int r15 = r10 + 3
            r15 = r9[r15]
            r11.<init>(r12, r13, r14, r15)
            r2.add(r11)
            int r10 = r10 + 4
            goto L118
        L133:
            int r5 = r7 + (-4)
            r10 = r4
        L136:
            if (r10 > r5) goto Lfb
            b1.g$o r11 = new b1.g$o
            r12 = r9[r10]
            int r13 = r10 + 1
            r13 = r9[r13]
            int r14 = r10 + 2
            r14 = r9[r14]
            int r15 = r10 + 3
            r15 = r9[r15]
            r11.<init>(r12, r13, r14, r15)
            r2.add(r11)
            int r10 = r10 + 4
            goto L136
        L151:
            int r5 = r7 + (-2)
            if (r5 < 0) goto Lfb
            b1.g$n r12 = new b1.g$n
            r13 = r9[r4]
            r11 = r9[r11]
            r12.<init>(r13, r11)
            r2.add(r12)
        L161:
            if (r10 > r5) goto Lfb
            b1.g$m r11 = new b1.g$m
            r12 = r9[r10]
            int r13 = r10 + 1
            r13 = r9[r13]
            r11.<init>(r12, r13)
            r2.add(r11)
            int r10 = r10 + 2
            goto L161
        L174:
            int r5 = r7 + (-2)
            r10 = r4
        L177:
            if (r10 > r5) goto Lfb
            b1.g$m r11 = new b1.g$m
            r12 = r9[r10]
            int r13 = r10 + 1
            r13 = r9[r13]
            r11.<init>(r12, r13)
            r2.add(r11)
            int r10 = r10 + 2
            goto L177
        L18a:
            int r5 = r7 + (-1)
            r10 = r4
        L18d:
            if (r10 > r5) goto Lfb
            b1.g$l r11 = new b1.g$l
            r12 = r9[r10]
            r11.<init>(r12)
            r2.add(r11)
            int r10 = r10 + 1
            goto L18d
        L19c:
            int r5 = r7 + (-6)
            r10 = r4
        L19f:
            if (r10 > r5) goto Lfb
            b1.g$k r11 = new b1.g$k
            r12 = r9[r10]
            int r13 = r10 + 1
            r13 = r9[r13]
            int r14 = r10 + 2
            r14 = r9[r14]
            int r15 = r10 + 3
            r15 = r9[r15]
            int r16 = r10 + 4
            r16 = r9[r16]
            int r17 = r10 + 5
            r17 = r9[r17]
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r2.add(r11)
            int r10 = r10 + 6
            goto L19f
        L1c2:
            int r5 = r7 + (-7)
            r10 = r4
        L1c5:
            if (r10 > r5) goto Lfb
            b1.g$j r13 = new b1.g$j
            r14 = r9[r10]
            int r15 = r10 + 1
            r15 = r9[r15]
            int r16 = r10 + 2
            r16 = r9[r16]
            int r17 = r10 + 3
            r21 = r4
            r4 = r9[r17]
            int r4 = java.lang.Float.compare(r4, r12)
            if (r4 == 0) goto L1e2
            r17 = r11
            goto L1e4
        L1e2:
            r17 = r21
        L1e4:
            int r4 = r10 + 4
            r4 = r9[r4]
            int r4 = java.lang.Float.compare(r4, r12)
            if (r4 == 0) goto L1f1
            r18 = r11
            goto L1f3
        L1f1:
            r18 = r21
        L1f3:
            int r4 = r10 + 5
            r19 = r9[r4]
            int r4 = r10 + 6
            r20 = r9[r4]
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            r2.add(r13)
            int r10 = r10 + 7
            r4 = r21
            goto L1c5
        L206:
            r21 = r4
            b1.g$b r4 = b1.g.b.f34882c
            r2.add(r4)
            goto L33e
        L20f:
            r21 = r4
            int r4 = r7 + (-1)
            r5 = r21
        L215:
            if (r5 > r4) goto L33e
            b1.g$s r10 = new b1.g$s
            r11 = r9[r5]
            r10.<init>(r11)
            r2.add(r10)
            int r5 = r5 + 1
            goto L215
        L224:
            r21 = r4
            int r4 = r7 + (-2)
            r5 = r21
        L22a:
            if (r5 > r4) goto L33e
            b1.g$i r10 = new b1.g$i
            r11 = r9[r5]
            int r12 = r5 + 1
            r12 = r9[r12]
            r10.<init>(r11, r12)
            r2.add(r10)
            int r5 = r5 + 2
            goto L22a
        L23d:
            r21 = r4
            int r4 = r7 + (-4)
            r5 = r21
        L243:
            if (r5 > r4) goto L33e
            b1.g$h r10 = new b1.g$h
            r11 = r9[r5]
            int r12 = r5 + 1
            r12 = r9[r12]
            int r13 = r5 + 2
            r13 = r9[r13]
            int r14 = r5 + 3
            r14 = r9[r14]
            r10.<init>(r11, r12, r13, r14)
            r2.add(r10)
            int r5 = r5 + 4
            goto L243
        L25e:
            r21 = r4
            int r4 = r7 + (-4)
            r5 = r21
        L264:
            if (r5 > r4) goto L33e
            b1.g$g r10 = new b1.g$g
            r11 = r9[r5]
            int r12 = r5 + 1
            r12 = r9[r12]
            int r13 = r5 + 2
            r13 = r9[r13]
            int r14 = r5 + 3
            r14 = r9[r14]
            r10.<init>(r11, r12, r13, r14)
            r2.add(r10)
            int r5 = r5 + 4
            goto L264
        L27f:
            r21 = r4
            int r4 = r7 + (-2)
            if (r4 < 0) goto L33e
            b1.g$f r5 = new b1.g$f
            r12 = r9[r21]
            r11 = r9[r11]
            r5.<init>(r12, r11)
            r2.add(r5)
        L291:
            if (r10 > r4) goto L33e
            b1.g$e r5 = new b1.g$e
            r11 = r9[r10]
            int r12 = r10 + 1
            r12 = r9[r12]
            r5.<init>(r11, r12)
            r2.add(r5)
            int r10 = r10 + 2
            goto L291
        L2a4:
            r21 = r4
            int r4 = r7 + (-2)
            r5 = r21
        L2aa:
            if (r5 > r4) goto L33e
            b1.g$e r10 = new b1.g$e
            r11 = r9[r5]
            int r12 = r5 + 1
            r12 = r9[r12]
            r10.<init>(r11, r12)
            r2.add(r10)
            int r5 = r5 + 2
            goto L2aa
        L2bd:
            r21 = r4
            int r4 = r7 + (-1)
            r5 = r21
        L2c3:
            if (r5 > r4) goto L33e
            b1.g$d r10 = new b1.g$d
            r11 = r9[r5]
            r10.<init>(r11)
            r2.add(r10)
            int r5 = r5 + 1
            goto L2c3
        L2d2:
            r21 = r4
            int r4 = r7 + (-6)
            r5 = r21
        L2d8:
            if (r5 > r4) goto L33e
            b1.g$c r10 = new b1.g$c
            r11 = r9[r5]
            int r12 = r5 + 1
            r12 = r9[r12]
            int r13 = r5 + 2
            r13 = r9[r13]
            int r14 = r5 + 3
            r14 = r9[r14]
            int r15 = r5 + 4
            r15 = r9[r15]
            int r16 = r5 + 5
            r16 = r9[r16]
            r10.<init>(r11, r12, r13, r14, r15, r16)
            r2.add(r10)
            int r5 = r5 + 6
            goto L2d8
        L2fb:
            r21 = r4
            int r4 = r7 + (-7)
            r5 = r21
        L301:
            if (r5 > r4) goto L33e
            b1.g$a r13 = new b1.g$a
            r14 = r9[r5]
            int r10 = r5 + 1
            r15 = r9[r10]
            int r10 = r5 + 2
            r16 = r9[r10]
            int r10 = r5 + 3
            r10 = r9[r10]
            int r10 = java.lang.Float.compare(r10, r12)
            if (r10 == 0) goto L31c
            r17 = r11
            goto L31e
        L31c:
            r17 = r21
        L31e:
            int r10 = r5 + 4
            r10 = r9[r10]
            int r10 = java.lang.Float.compare(r10, r12)
            if (r10 == 0) goto L32b
            r18 = r11
            goto L32d
        L32b:
            r18 = r21
        L32d:
            int r10 = r5 + 5
            r19 = r9[r10]
            int r10 = r5 + 6
            r20 = r9[r10]
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            r2.add(r13)
            int r5 = r5 + 7
            goto L301
        L33e:
            r5 = r8
            r4 = r21
            goto L32
        L343:
            r5 = r8
            goto L32
        L346:
            r5 = r8
            goto L34
        L349:
            return r2
    }

    @Override // P.b
    public java.lang.Object a(O.i1.a r4, java.lang.Float r5, java.lang.Float r6, K.C1522a r7, P.h r8) {
            r3 = this;
            float r5 = r5.floatValue()
            float r6 = r6.floatValue()
            r0 = 0
            r1 = 28
            I.n r6 = Gj.p.b(r0, r6, r1)
            java.lang.Object r3 = r3.f9410a
            I.y r3 = (I.InterfaceC1274y) r3
            r2 = r6
            r6 = r3
            r3 = r4
            r4 = r5
            r5 = r2
            java.lang.Object r3 = P.n.a(r3, r4, r5, r6, r7, r8)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L21
            return r3
        L21:
            P.a r3 = (P.a) r3
            return r3
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k r2) {
            r1 = this;
            java.lang.Exception r0 = r2.j()
            java.lang.Object r1 = r1.f9410a
            Nj.l r1 = (Nj.C1709l) r1
            if (r0 != 0) goto L1d
            boolean r0 = r2.m()
            if (r0 == 0) goto L15
            r2 = 0
            r1.q(r2)
            return
        L15:
            java.lang.Object r2 = r2.k()
            r1.resumeWith(r2)
            return
        L1d:
            ai.q$a r2 = p020ai.r.a(r0)
            r1.resumeWith(r2)
            return
    }

    public Y1.c c() {
            r0 = this;
            java.lang.Object r0 = r0.f9410a
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto Lb
            Y1.h r0 = Y1.h.s(r0)
            return r0
        Lb:
            java.lang.String r0 = "wrap"
            Y1.h r0 = Y1.h.s(r0)
            return r0
    }

    public void e(com.google.android.gms.internal.measurement.a6 r4, java.lang.String r5, java.util.List r6, boolean r7, boolean r8) {
            r3 = this;
            int[] r0 = Re.N0.f17483a
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 3
            r1 = 2
            r2 = 1
            java.lang.Object r3 = r3.f9410a
            Re.G0 r3 = (Re.G0) r3
            if (r4 == r2) goto L58
            if (r4 == r1) goto L3f
            if (r4 == r0) goto L26
            r7 = 4
            if (r4 == r7) goto L1f
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.f17996x
            goto L5e
        L1f:
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.f17987H
            goto L5e
        L26:
            if (r7 == 0) goto L2f
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.f17995k
            goto L5e
        L2f:
            if (r8 != 0) goto L38
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.l
            goto L5e
        L38:
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.f17994j
            goto L5e
        L3f:
            if (r7 == 0) goto L48
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.f17992g
            goto L5e
        L48:
            if (r8 != 0) goto L51
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.f17993h
            goto L5e
        L51:
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.f17991f
            goto L5e
        L58:
            Re.m0 r3 = r3.j()
            Re.o0 r3 = r3.f17997y
        L5e:
            int r4 = r6.size()
            r7 = 0
            if (r4 == r2) goto L89
            if (r4 == r1) goto L7d
            if (r4 == r0) goto L6d
            r3.b(r5)
            return
        L6d:
            java.lang.Object r4 = r6.get(r7)
            java.lang.Object r7 = r6.get(r2)
            java.lang.Object r6 = r6.get(r1)
            r3.d(r5, r4, r7, r6)
            return
        L7d:
            java.lang.Object r4 = r6.get(r7)
            java.lang.Object r6 = r6.get(r2)
            r3.c(r5, r4, r6)
            return
        L89:
            java.lang.Object r4 = r6.get(r7)
            r3.a(r4, r5)
            return
    }
}
