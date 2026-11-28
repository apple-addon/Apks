package Sb;

/* JADX INFO: renamed from: Sb.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2162b2 {
    public static final void a(Sa.M r21, O0.i r22, p506z0.InterfaceC6988n r23, int r24) {
            r0 = r21
            r1 = r24
            java.lang.String r2 = "artwork"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = -407759444(0xffffffffe7b215ac, float:-1.681962E24)
            r3 = r23
            z0.q r2 = r3.i(r2)
            boolean r3 = r2.O(r0)
            if (r3 == 0) goto L1a
            r3 = 4
            goto L1b
        L1a:
            r3 = 2
        L1b:
            r3 = r3 | r1
            r3 = r3 | 48
            r3 = r3 & 19
            r4 = 18
            if (r3 != r4) goto L34
            boolean r3 = r2.j()
            if (r3 != 0) goto L2b
            goto L34
        L2b:
            r2.I()
            r16 = r2
            r2 = r22
            goto Lf7
        L34:
            O0.i$a r3 = O0.i.a.f14365a
            r4 = 2131166625(0x7f0705a1, float:1.79475E38)
            float r4 = E1.M.f(r2, r4)
            r5 = 1065353216(0x3f800000, float:1.0)
            boolean r6 = r0.f19220c
            if (r6 == 0) goto L44
            goto L4c
        L44:
            float r7 = r0.f19219b
            r8 = 0
            int r8 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r8 <= 0) goto L4c
            r5 = r7
        L4c:
            z0.E1 r7 = p312p1.C5675o0.f67966h
            java.lang.Object r7 = r2.y(r7)
            O1.c r7 = (O1.c) r7
            float r8 = r4 * r5
            float r8 = r7.A1(r8)
            float r7 = r7.A1(r4)
            int r8 = java.lang.Float.floatToRawIntBits(r8)
            long r8 = (long) r8
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r10 = (long) r7
            r7 = 32
            long r7 = r8 << r7
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r10 & r12
            long r7 = r7 | r9
            z0.E1 r9 = Rb.n.f17009d
            java.lang.Object r9 = r2.y(r9)
            bc.a r9 = (p036bc.a) r9
            long r9 = r9.f35665x
            int r9 = F3.m.L(r9)
            r10 = -951257608(0xffffffffc74cf5f8, float:-52469.97)
            r2.P(r10)
            boolean r10 = r2.e(r9)
            java.lang.Object r11 = r2.A()
            if (r10 != 0) goto L96
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != r10) goto L9e
        L96:
            android.graphics.drawable.ColorDrawable r11 = new android.graphics.drawable.ColorDrawable
            r11.<init>(r9)
            r2.t(r11)
        L9e:
            r9 = r11
            android.graphics.drawable.ColorDrawable r9 = (android.graphics.drawable.ColorDrawable) r9
            r10 = 0
            r2.Y(r10)
            O0.i r4 = S.C2062f1.f(r3, r4)
            O0.i r4 = S.J0.a(r4, r5, r10)
            r11 = -951250684(0xffffffffc74d1104, float:-52497.016)
            r2.P(r11)
            if (r6 == 0) goto Lb8
            a0.g r6 = p003a0.h.f28635a
            goto Lc2
        Lb8:
            z0.E1 r6 = Rb.n.f17011f
            java.lang.Object r6 = r2.y(r6)
            bc.f r6 = (p036bc.f) r6
            a0.g r6 = r6.f35680e
        Lc2:
            r2.Y(r10)
            O0.i r4 = Kf.f.f(r4, r6)
            j7.a r6 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r6 = r6.a()
            m1.k$a$a r10 = p252m1.InterfaceC5453k.a.f64979a
            U0.f r14 = new U0.f
            r14.<init>(r7)
            r15 = 0
            r17 = 196608(0x30000, float:2.75506E-40)
            r7 = r3
            r3 = r4
            r4 = r5
            java.lang.String r5 = r0.f19218a
            r8 = r7
            r7 = 0
            r11 = r8
            r8 = r10
            r10 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            r16 = r13
            r13 = 0
            r18 = 0
            r19 = 6032(0x1790, float:8.453E-42)
            r20 = r16
            r16 = r2
            r2 = r20
            Sb.F0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        Lf7:
            z0.S0 r3 = r16.a0()
            if (r3 == 0) goto L105
            Sb.a2 r4 = new Sb.a2
            r5 = 0
            r4.<init>(r1, r5, r0, r2)
            r3.f85921d = r4
        L105:
            return
    }
}
