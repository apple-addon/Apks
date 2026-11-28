package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public static final void a(O0.i r30, java.lang.String r31, p507z1.X r32, int r33, int r34, long r35, long r37, long r39, boolean r41, boolean r42, K1.h r43, p506z0.InterfaceC6988n r44, int r45, int r46) {
            r2 = r31
            r3 = r32
            r0 = r45
            r1 = r46
            java.lang.String r4 = "originalText"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "style"
            kotlin.jvm.internal.l.g(r3, r4)
            r4 = 1061273664(0x3f41c040, float:0.75683975)
            r5 = r44
            z0.q r4 = r5.i(r4)
            r5 = r1 & 1
            if (r5 == 0) goto L25
            r8 = r0 | 6
            r9 = r8
            r8 = r30
            goto L39
        L25:
            r8 = r0 & 6
            if (r8 != 0) goto L36
            r8 = r30
            boolean r9 = r4.O(r8)
            if (r9 == 0) goto L33
            r9 = 4
            goto L34
        L33:
            r9 = 2
        L34:
            r9 = r9 | r0
            goto L39
        L36:
            r8 = r30
            r9 = r0
        L39:
            r10 = r0 & 48
            if (r10 != 0) goto L49
            boolean r10 = r4.O(r2)
            if (r10 == 0) goto L46
            r10 = 32
            goto L48
        L46:
            r10 = 16
        L48:
            r9 = r9 | r10
        L49:
            r10 = r0 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L59
            boolean r10 = r4.O(r3)
            if (r10 == 0) goto L56
            r10 = 256(0x100, float:3.59E-43)
            goto L58
        L56:
            r10 = 128(0x80, float:1.8E-43)
        L58:
            r9 = r9 | r10
        L59:
            r10 = r1 & 8
            if (r10 == 0) goto L62
            r9 = r9 | 3072(0xc00, float:4.305E-42)
        L5f:
            r12 = r33
            goto L74
        L62:
            r12 = r0 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L5f
            r12 = r33
            boolean r13 = r4.e(r12)
            if (r13 == 0) goto L71
            r13 = 2048(0x800, float:2.87E-42)
            goto L73
        L71:
            r13 = 1024(0x400, float:1.435E-42)
        L73:
            r9 = r9 | r13
        L74:
            r13 = r1 & 16
            if (r13 == 0) goto L7d
            r9 = r9 | 24576(0x6000, float:3.4438E-41)
        L7a:
            r14 = r34
            goto L8f
        L7d:
            r14 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L7a
            r14 = r34
            boolean r15 = r4.e(r14)
            if (r15 == 0) goto L8c
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L8e
        L8c:
            r15 = 8192(0x2000, float:1.148E-41)
        L8e:
            r9 = r9 | r15
        L8f:
            r15 = 196608(0x30000, float:2.75506E-40)
            r15 = r15 & r0
            r11 = r35
            if (r15 != 0) goto La2
            boolean r15 = r4.f(r11)
            if (r15 == 0) goto L9f
            r15 = 131072(0x20000, float:1.83671E-40)
            goto La1
        L9f:
            r15 = 65536(0x10000, float:9.1835E-41)
        La1:
            r9 = r9 | r15
        La2:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r16 = r0 & r15
            if (r16 != 0) goto Lbc
            r16 = r1 & 64
            r6 = r37
            if (r16 != 0) goto Lb7
            boolean r19 = r4.f(r6)
            if (r19 == 0) goto Lb7
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Lb9
        Lb7:
            r19 = 524288(0x80000, float:7.34684E-40)
        Lb9:
            r9 = r9 | r19
            goto Lbe
        Lbc:
            r6 = r37
        Lbe:
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            r19 = r0 & r19
            if (r19 != 0) goto Ldd
            r19 = r15
            r15 = r1 & 128(0x80, float:1.8E-43)
            if (r15 != 0) goto Ld6
            r15 = r5
            r5 = r39
            boolean r7 = r4.f(r5)
            if (r7 == 0) goto Ld9
            r7 = 8388608(0x800000, float:1.1754944E-38)
            goto Ldb
        Ld6:
            r15 = r5
            r5 = r39
        Ld9:
            r7 = 4194304(0x400000, float:5.877472E-39)
        Ldb:
            r9 = r9 | r7
            goto Le2
        Ldd:
            r19 = r15
            r15 = r5
            r5 = r39
        Le2:
            r7 = r1 & 256(0x100, float:3.59E-43)
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            if (r7 == 0) goto Led
            r9 = r9 | r20
            r0 = r41
            goto L100
        Led:
            r20 = r0 & r20
            r0 = r41
            if (r20 != 0) goto L100
            boolean r20 = r4.c(r0)
            if (r20 == 0) goto Lfc
            r20 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lfe
        Lfc:
            r20 = 33554432(0x2000000, float:9.403955E-38)
        Lfe:
            r9 = r9 | r20
        L100:
            r0 = r1 & 512(0x200, float:7.17E-43)
            r20 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L10d
            r9 = r9 | r20
        L108:
            r20 = r0
            r0 = r42
            goto L122
        L10d:
            r20 = r45 & r20
            if (r20 != 0) goto L108
            r20 = r0
            r0 = r42
            boolean r21 = r4.c(r0)
            if (r21 == 0) goto L11e
            r21 = 536870912(0x20000000, float:1.0842022E-19)
            goto L120
        L11e:
            r21 = 268435456(0x10000000, float:2.524355E-29)
        L120:
            r9 = r9 | r21
        L122:
            r0 = r1 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L12d
            r17 = 6
            r21 = r0
            r0 = r43
            goto L13c
        L12d:
            r21 = r0
            r0 = r43
            boolean r22 = r4.O(r0)
            if (r22 == 0) goto L13a
            r17 = 4
            goto L13c
        L13a:
            r17 = 2
        L13c:
            r22 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r9 & r22
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r3) goto L165
            r0 = r17 & 3
            r3 = 2
            if (r0 != r3) goto L165
            boolean r0 = r4.j()
            if (r0 != 0) goto L152
            goto L165
        L152:
            r4.I()
            r12 = r41
            r0 = r42
            r3 = r43
            r1 = r4
            r10 = r14
            r4 = r33
            r13 = r5
            r5 = r8
            r8 = r37
            goto L32b
        L165:
            r4.z0()
            r0 = r45 & 1
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r23 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r0 == 0) goto L198
            boolean r0 = r4.g0()
            if (r0 == 0) goto L179
            goto L198
        L179:
            r4.I()
            r0 = r1 & 64
            if (r0 == 0) goto L182
            r9 = r9 & r23
        L182:
            r0 = r1 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L188
            r9 = r9 & r17
        L188:
            r15 = r41
            r0 = r42
            r3 = r9
            r10 = r14
            r9 = r33
            r13 = r5
            r5 = r8
            r6 = r37
        L194:
            r8 = r43
            goto L1ee
        L198:
            if (r15 == 0) goto L19d
            O0.i$a r0 = O0.i.a.f14365a
            goto L19e
        L19d:
            r0 = r8
        L19e:
            if (r10 == 0) goto L1a2
            r8 = 1
            goto L1a4
        L1a2:
            r8 = r33
        L1a4:
            if (r13 == 0) goto L1a7
            r14 = 1
        L1a7:
            r10 = r1 & 64
            if (r10 == 0) goto L1b2
            long r24 = Rb.C1872a.e(r4)
            r9 = r9 & r23
            goto L1b4
        L1b2:
            r24 = r37
        L1b4:
            r10 = r1 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L1c4
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r4.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35642b
            r9 = r9 & r17
        L1c4:
            if (r7 == 0) goto L1c8
            r7 = 0
            goto L1ca
        L1c8:
            r7 = r41
        L1ca:
            if (r20 == 0) goto L1ce
            r10 = 0
            goto L1d0
        L1ce:
            r10 = r42
        L1d0:
            if (r21 == 0) goto L1e1
            r13 = 0
            r15 = r7
            r3 = r9
            r9 = r8
            r8 = r13
            r28 = r5
            r5 = r0
            r0 = r10
            r10 = r14
            r6 = r24
            r13 = r28
            goto L1ee
        L1e1:
            r28 = r5
            r5 = r0
            r0 = r10
            r10 = r14
            r13 = r28
            r15 = r7
            r3 = r9
            r6 = r24
            r9 = r8
            goto L194
        L1ee:
            r4.Z()
            if (r10 > r9) goto L34b
            ai.t r20 = p202ja.L0.f60522q
            java.lang.Object r20 = r20.getValue()
            r30 = r0
            r0 = r20
            Qj.x0 r0 = (Qj.x0) r0
            z0.t0 r0 = p333q3.b.c(r0, r4)
            if (r30 == 0) goto L214
            java.lang.Object r20 = r0.getValue()
            java.lang.String r20 = (java.lang.String) r20
            int r20 = r20.length()
            if (r20 != 0) goto L212
            goto L214
        L212:
            r12 = 1
            goto L215
        L214:
            r12 = 0
        L215:
            r11 = 476817695(0x1c6ba91f, float:7.797356E-22)
            r4.P(r11)
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r3
            r11 = r11 ^ r19
            r33 = r0
            r0 = 1048576(0x100000, float:1.469368E-39)
            if (r11 <= r0) goto L22c
            boolean r11 = r4.f(r6)
            if (r11 != 0) goto L230
        L22c:
            r11 = r3 & r19
            if (r11 != r0) goto L232
        L230:
            r0 = 1
            goto L233
        L232:
            r0 = 0
        L233:
            java.lang.Object r11 = r4.A()
            r34 = r0
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r34 != 0) goto L248
            if (r11 != r0) goto L240
            goto L248
        L240:
            r34 = r3
            r37 = r5
            r18 = r6
            r7 = 1
            goto L284
        L248:
            b0.L0 r11 = new b0.L0
            z1.A r18 = new z1.A
            long r19 = Xb.g.f26230b
            long r23 = Xb.g.f26229a
            r21 = 7
            r37 = r18
            r39 = r19
            r38 = r21
            r41 = r23
            r37.<init>(r38, r39, r41)
            r1 = r37
            r34 = r3
            Xb.e r3 = new Xb.e
            r3.<init>(r6)
            r37 = r5
            H0.h r5 = new H0.h
            r18 = r6
            r6 = 392379269(0x17633b85, float:7.342278E-25)
            r7 = 1
            r5.<init>(r6, r3, r7)
            r11.<init>(r1, r5)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r3 = "favorite_star_id"
            r1.<init>(r3, r11)
            java.util.Map r11 = p042bi.G.o(r1)
            r4.t(r11)
        L284:
            java.util.Map r11 = (java.util.Map) r11
            r1 = 0
            r4.Y(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            if (r12 == 0) goto L2a1
            java.lang.Object r3 = r33.getValue()
            java.lang.String r3 = (java.lang.String) r3
            r1.append(r3)
            if (r15 == 0) goto L2a1
            java.lang.String r3 = " "
            r1.append(r3)
        L2a1:
            if (r15 == 0) goto L2ad
            java.lang.String r3 = "—"
            r5 = 2
            java.lang.String r3 = Gj.w.A(r5, r3)
            r1.append(r3)
        L2ad:
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            java.lang.String r3 = r2.concat(r1)
            r5 = 476876946(0x1c6c9092, float:7.8272703E-22)
            r4.P(r5)
            r5 = r34 & 112(0x70, float:1.57E-43)
            r6 = 32
            if (r5 != r6) goto L2c8
            r5 = r7
            goto L2c9
        L2c8:
            r5 = 0
        L2c9:
            boolean r6 = r4.O(r1)
            r5 = r5 | r6
            boolean r6 = r4.O(r3)
            r5 = r5 | r6
            java.lang.Object r6 = r4.A()
            if (r5 != 0) goto L2db
            if (r6 != r0) goto L2e4
        L2db:
            Xb.b r6 = new Xb.b
            r0 = 0
            r6.<init>(r2, r1, r3, r0)
            r4.t(r6)
        L2e4:
            r0 = r6
            oi.l r0 = (p308oi.l) r0
            r1 = 0
            r4.Y(r1)
            r1 = r3
            Xb.d r3 = new Xb.d
            r16 = r33
            r26 = r34
            r5 = r37
            r40 = r0
            r17 = r1
            r1 = r4
            r0 = r7
            r4 = r32
            r6 = r35
            r3.<init>(r4, r5, r6, r8, r9, r10, r11, r12, r13, r15, r16)
            r4 = -104699572(0xfffffffff9c2694c, float:-1.2618016E35)
            H0.h r0 = H0.i.c(r4, r0, r3, r1)
            r3 = r26
            int r4 = r3 >> 3
            r4 = r4 & 112(0x70, float:1.57E-43)
            r6 = 196992(0x30180, float:2.76045E-40)
            r4 = r4 | r6
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r4
            r38 = r32
            r41 = r0
            r42 = r1
            r43 = r3
            r39 = r9
            r37 = r17
            com.apple.android.music.library3.librarypin.p.b(r37, r38, r39, r40, r41, r42, r43)
            r0 = r30
            r3 = r8
            r4 = r9
            r12 = r15
            r8 = r18
        L32b:
            z0.S0 r1 = r1.a0()
            if (r1 == 0) goto L34a
            r6 = r1
            r1 = r5
            r5 = r10
            r10 = r13
            r13 = r0
            Xb.c r0 = new Xb.c
            r15 = r45
            r16 = r46
            r14 = r3
            r27 = r6
            r3 = r32
            r6 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r12, r13, r14, r15, r16)
            r6 = r27
            r6.f85921d = r0
        L34a:
            return
        L34b:
            java.lang.String r0 = "minLines ("
            java.lang.String r1 = ") must not exceed maxLines ("
            java.lang.String r2 = ")"
            java.lang.String r0 = B3.b.a(r0, r10, r1, r9, r2)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }
}
