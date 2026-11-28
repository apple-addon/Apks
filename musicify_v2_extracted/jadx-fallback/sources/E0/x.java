package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class x implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3047a;

    public /* synthetic */ x(int r1) {
            r0 = this;
            r0.f3047a = r1
            r0.<init>()
            return
    }

    public static final void g(java.lang.Object r17, int r18, W.C2638e0 r19, H0.h r20, p506z0.InterfaceC6988n r21, int r22) {
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r22
            r0 = 1
            r7 = 872548579(0x340208e3, float:1.2110426E-7)
            r8 = r21
            z0.q r7 = r8.i(r7)
            r8 = r5 & 6
            if (r8 != 0) goto L23
            boolean r8 = r7.C(r1)
            if (r8 == 0) goto L20
            r8 = 4
            goto L21
        L20:
            r8 = 2
        L21:
            r8 = r8 | r5
            goto L24
        L23:
            r8 = r5
        L24:
            r9 = r5 & 48
            if (r9 != 0) goto L34
            boolean r9 = r7.e(r2)
            if (r9 == 0) goto L31
            r9 = 32
            goto L33
        L31:
            r9 = 16
        L33:
            r8 = r8 | r9
        L34:
            r9 = r5 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L44
            boolean r9 = r7.C(r3)
            if (r9 == 0) goto L41
            r9 = 256(0x100, float:3.59E-43)
            goto L43
        L41:
            r9 = 128(0x80, float:1.8E-43)
        L43:
            r8 = r8 | r9
        L44:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L54
            boolean r9 = r7.C(r4)
            if (r9 == 0) goto L51
            r9 = 2048(0x800, float:2.87E-42)
            goto L53
        L51:
            r9 = 1024(0x400, float:1.435E-42)
        L53:
            r8 = r8 | r9
        L54:
            r9 = r8 & 1171(0x493, float:1.641E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r9 == r10) goto L5c
            r9 = r0
            goto L5d
        L5c:
            r9 = 0
        L5d:
            r0 = r0 & r8
            boolean r0 = r7.s(r0, r9)
            if (r0 == 0) goto Lf4
            boolean r0 = r7.O(r1)
            boolean r9 = r7.O(r3)
            r0 = r0 | r9
            java.lang.Object r9 = r7.A()
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto L77
            if (r9 != r10) goto L7f
        L77:
            W.b0 r9 = new W.b0
            r9.<init>(r1, r3)
            r7.t(r9)
        L7f:
            W.b0 r9 = (W.C2632b0) r9
            r9.f24470c = r2
            z0.C0 r0 = r9.f24474g
            z0.T r11 = p252m1.C5479x0.f65013a
            java.lang.Object r12 = r7.y(r11)
            m1.w0 r12 = (p252m1.InterfaceC5477w0) r12
            M0.g r13 = M0.g.a.a()
            if (r13 == 0) goto L98
            oi.l r15 = r13.e()
            goto L99
        L98:
            r15 = 0
        L99:
            M0.g r14 = M0.g.a.b(r13)
            java.lang.Object r16 = r0.getValue()     // Catch: java.lang.Throwable -> Lb6
            r6 = r16
            m1.w0 r6 = (p252m1.InterfaceC5477w0) r6     // Catch: java.lang.Throwable -> Lb6
            if (r12 == r6) goto Lc2
            r0.setValue(r12)     // Catch: java.lang.Throwable -> Lb6
            int r0 = r9.f24471d     // Catch: java.lang.Throwable -> Lb6
            if (r0 <= 0) goto Lc2
            m1.w0$a r0 = r9.f24472e     // Catch: java.lang.Throwable -> Lb6
            if (r0 == 0) goto Lb8
            r0.release()     // Catch: java.lang.Throwable -> Lb6
            goto Lb8
        Lb6:
            r0 = move-exception
            goto Lf0
        Lb8:
            if (r12 == 0) goto Lbf
            W.b0 r0 = r12.a()     // Catch: java.lang.Throwable -> Lb6
            goto Lc0
        Lbf:
            r0 = 0
        Lc0:
            r9.f24472e = r0     // Catch: java.lang.Throwable -> Lb6
        Lc2:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lb6
            M0.g.a.d(r13, r14, r15)
            boolean r0 = r7.O(r9)
            java.lang.Object r6 = r7.A()
            if (r0 != 0) goto Ld3
            if (r6 != r10) goto Ldc
        Ld3:
            D1.g r6 = new D1.g
            r0 = 4
            r6.<init>(r9, r0)
            r7.t(r6)
        Ldc:
            oi.l r6 = (p308oi.l) r6
            p506z0.V.c(r9, r6, r7)
            z0.P0 r0 = r11.b(r9)
            int r6 = r8 >> 6
            r6 = r6 & 112(0x70, float:1.57E-43)
            r8 = 8
            r6 = r6 | r8
            p506z0.F.a(r0, r4, r7, r6)
            goto Lf7
        Lf0:
            M0.g.a.d(r13, r14, r15)
            throw r0
        Lf4:
            r7.I()
        Lf7:
            z0.S0 r6 = r7.a0()
            if (r6 == 0) goto L104
            W.c0 r0 = new W.c0
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L104:
            return
    }

    public static final java.lang.Object[] h(java.lang.Object[] r3, int r4, java.lang.Object r5, java.lang.Object r6) {
            int r0 = r3.length
            int r0 = r0 + 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 6
            p242la.C5335f0.l(r1, r4, r2, r3, r0)
            int r1 = r4 + 2
            int r2 = r3.length
            p242la.C5335f0.g(r1, r4, r2, r3, r0)
            r0[r4] = r5
            int r4 = r4 + 1
            r0[r4] = r6
            return r0
    }

    public static final java.lang.Object[] i(int r3, java.lang.Object[] r4) {
            int r0 = r4.length
            int r0 = r0 + (-2)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 6
            p242la.C5335f0.l(r1, r3, r2, r4, r0)
            int r1 = r3 + 2
            int r2 = r4.length
            p242la.C5335f0.g(r3, r1, r2, r4, r0)
            return r0
    }

    public static final java.lang.Object[] j(int r3, java.lang.Object[] r4) {
            int r0 = r4.length
            int r0 = r0 + (-1)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 6
            p242la.C5335f0.l(r1, r3, r2, r4, r0)
            int r1 = r3 + 1
            int r2 = r4.length
            p242la.C5335f0.g(r3, r1, r2, r4, r0)
            return r0
    }

    public static final boolean k(int r4, byte[] r5, int r6, byte[] r7, int r8) {
            java.lang.String r0 = "a"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "b"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 0
            r1 = r0
        Lc:
            if (r1 >= r8) goto L1c
            int r2 = r1 + r4
            r2 = r5[r2]
            int r3 = r1 + r6
            r3 = r7[r3]
            if (r2 == r3) goto L19
            return r0
        L19:
            int r1 = r1 + 1
            goto Lc
        L1c:
            r4 = 1
            return r4
    }

    public static final void l(long r4, long r6, long r8) {
            long r0 = r6 | r8
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L13
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 > 0) goto L13
            long r0 = r4 - r6
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 < 0) goto L13
            return
        L13:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.String r1 = "size="
            java.lang.String r2 = " offset="
            java.lang.StringBuilder r4 = H.C1151a.g(r4, r1, r2)
            r4.append(r6)
            java.lang.String r5 = " byteCount="
            r4.append(r5)
            r4.append(r8)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    public static p036bc.a m(p506z0.InterfaceC6988n r1) {
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r1 = r1.y(r0)
            bc.a r1 = (p036bc.a) r1
            return r1
    }

    public static p036bc.g n(p506z0.InterfaceC6988n r1) {
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r1 = r1.y(r0)
            bc.g r1 = (p036bc.g) r1
            return r1
    }

    public static final int o(int r0, int r1) {
            int r0 = r0 >> r1
            r0 = r0 & 31
            return r0
    }

    public static java.lang.Integer p(java.lang.String r5) {
            if (r5 != 0) goto L3
            goto L40
        L3:
            int r0 = r5.hashCode()
            r1 = 0
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case -1118317585: goto L2d;
                case -962896020: goto L23;
                case 1645938909: goto L19;
                case 1645952171: goto Lf;
                default: goto Le;
            }
        Le:
            goto L37
        Lf:
            java.lang.String r0 = "REPEAT_OFF"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L37
            r5 = r1
            goto L38
        L19:
            java.lang.String r0 = "REPEAT_ALL"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L37
            r5 = r4
            goto L38
        L23:
            java.lang.String r0 = "REPEAT_SINGLE"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L37
            r5 = r3
            goto L38
        L2d:
            java.lang.String r0 = "REPEAT_ALL_AND_SHUFFLE"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L37
            r5 = r2
            goto L38
        L37:
            r5 = -1
        L38:
            if (r5 == 0) goto L51
            if (r5 == r4) goto L4c
            if (r5 == r3) goto L47
            if (r5 == r2) goto L42
        L40:
            r5 = 0
            return r5
        L42:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            return r5
        L47:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            return r5
        L4c:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            return r5
        L51:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            return r5
    }

    public static java.lang.String q(java.lang.Integer r1) {
            if (r1 != 0) goto L3
            goto L12
        L3:
            int r1 = r1.intValue()
            if (r1 == 0) goto L1d
            r0 = 1
            if (r1 == r0) goto L1a
            r0 = 2
            if (r1 == r0) goto L17
            r0 = 3
            if (r1 == r0) goto L14
        L12:
            r1 = 0
            return r1
        L14:
            java.lang.String r1 = "REPEAT_ALL_AND_SHUFFLE"
            return r1
        L17:
            java.lang.String r1 = "REPEAT_SINGLE"
            return r1
        L1a:
            java.lang.String r1 = "REPEAT_ALL"
            return r1
        L1d:
            java.lang.String r1 = "REPEAT_OFF"
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f3047a
            switch(r2) {
                case 2: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.c0()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.e0()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
