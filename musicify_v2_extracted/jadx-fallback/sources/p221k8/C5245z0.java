package p221k8;

/* JADX INFO: renamed from: k8.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5245z0 {
    public static final void a(p308oi.l r26, p308oi.l r27, p200j8.C r28, p200j8.x r29, java.util.Set r30, com.apple.android.music.mediaapi.models.MediaEntity[] r31, p506z0.InterfaceC7000t0 r32, p308oi.a r33, p308oi.a r34, p308oi.a r35, p308oi.l r36, p506z0.InterfaceC6988n r37, int r38) {
            r3 = r26
            r7 = r27
            r9 = r28
            r4 = r29
            r8 = r30
            r0 = r32
            r10 = r33
            r11 = r34
            r14 = r35
            java.lang.String r1 = "onDatesUpdated"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "onGenresUpdated"
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "genreFilterState"
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "showDateBottomSheetState"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "showGenresBottomSheet"
            kotlin.jvm.internal.l.g(r10, r1)
            java.lang.String r1 = "dismissGenresBottomSheet"
            kotlin.jvm.internal.l.g(r11, r1)
            java.lang.String r1 = "onShowLocationPicker"
            kotlin.jvm.internal.l.g(r14, r1)
            java.lang.String r1 = "onPositioned"
            r2 = r36
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 153539680(0x926d460, float:2.0081381E-33)
            r5 = r37
            z0.q r5 = r5.i(r1)
            boolean r1 = r5.C(r3)
            if (r1 == 0) goto L4d
            r1 = 4
            goto L4e
        L4d:
            r1 = 2
        L4e:
            r1 = r38 | r1
            boolean r6 = r5.C(r7)
            if (r6 == 0) goto L59
            r6 = 32
            goto L5b
        L59:
            r6 = 16
        L5b:
            r1 = r1 | r6
            boolean r6 = r5.O(r9)
            if (r6 == 0) goto L65
            r6 = 256(0x100, float:3.59E-43)
            goto L67
        L65:
            r6 = 128(0x80, float:1.8E-43)
        L67:
            r1 = r1 | r6
            boolean r6 = r5.O(r4)
            if (r6 == 0) goto L71
            r6 = 2048(0x800, float:2.87E-42)
            goto L73
        L71:
            r6 = 1024(0x400, float:1.435E-42)
        L73:
            r1 = r1 | r6
            boolean r6 = r5.C(r8)
            if (r6 == 0) goto L7d
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L7f
        L7d:
            r6 = 8192(0x2000, float:1.148E-41)
        L7f:
            r1 = r1 | r6
            r6 = r31
            boolean r12 = r5.C(r6)
            if (r12 == 0) goto L8b
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L8d
        L8b:
            r12 = 65536(0x10000, float:9.1835E-41)
        L8d:
            r1 = r1 | r12
            boolean r12 = r5.O(r0)
            if (r12 == 0) goto L97
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto L99
        L97:
            r12 = 524288(0x80000, float:7.34684E-40)
        L99:
            r1 = r1 | r12
            boolean r12 = r5.C(r10)
            if (r12 == 0) goto La3
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto La5
        La3:
            r12 = 4194304(0x400000, float:5.877472E-39)
        La5:
            r1 = r1 | r12
            boolean r12 = r5.C(r11)
            if (r12 == 0) goto Laf
            r12 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb1
        Laf:
            r12 = 33554432(0x2000000, float:9.403955E-38)
        Lb1:
            r1 = r1 | r12
            boolean r12 = r5.C(r14)
            if (r12 == 0) goto Lbb
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lbd
        Lbb:
            r12 = 268435456(0x10000000, float:2.524355E-29)
        Lbd:
            r19 = r1 | r12
            r1 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r19 & r1
            r12 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r12) goto Ld5
            boolean r1 = r5.j()
            if (r1 != 0) goto Ld0
            goto Ld5
        Ld0:
            r5.I()
            goto L273
        Ld5:
            if (r9 == 0) goto Ld9
            r13 = 1
            goto Lda
        Ld9:
            r13 = 0
        Lda:
            O0.i$a r15 = O0.i.a.f14365a
            java.lang.String r1 = "concert_hub_filter_row"
            O0.i r20 = com.apple.android.music.utils.ExtensionsKt.b(r15, r1, r5)
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r16 = r5.y(r1)
            r12 = r16
            bc.l r12 = (p036bc.l) r12
            float r12 = r12.f35817b
            float r24 = p221k8.A0.f61901a
            r22 = 0
            r23 = 0
            r25 = 6
            r21 = r12
            O0.i r12 = S.O0.j(r20, r21, r22, r23, r24, r25)
            K.p1 r0 = K.i1.b(r5)
            r20 = r1
            r1 = 14
            O0.i r0 = K.i1.a(r12, r0, r1)
            S.e$k r12 = S.C2057e.f18731a
            float r12 = p221k8.A0.f61902b
            S.e$j r12 = S.C2057e.g(r12)
            r21 = r1
            O0.e$b r1 = O0.c.a.f14349k
            r2 = 54
            S.a1 r1 = S.Y0.a(r12, r1, r5, r2)
            long r2 = r5.f86140T
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r5.T()
            O0.i r0 = O0.h.c(r0, r5)
            o1.g$a r12 = p291o1.InterfaceC5563g.f66765I
            r12.getClass()
            o1.E$a r12 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            r16 = r2
            boolean r2 = r5.f86139S
            if (r2 == 0) goto L13c
            r5.H(r12)
            goto L13f
        L13c:
            r5.r()
        L13f:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r2, r5)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r5)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r16)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r5)
            if (r13 == 0) goto L16d
            if (r9 == 0) goto L167
            j8.B r0 = r9.f60244a
            if (r0 == 0) goto L167
            boolean r0 = r0.f60242c
            goto L168
        L167:
            r0 = 0
        L168:
            if (r0 == 0) goto L16d
            r0 = r15
            r15 = 1
            goto L16f
        L16d:
            r0 = r15
            r15 = 0
        L16f:
            r22 = 0
            if (r9 == 0) goto L176
            java.lang.String r1 = r9.f60246c
            goto L178
        L176:
            r1 = r22
        L178:
            r2 = -505047721(0xffffffffe1e59557, float:-5.293832E20)
            r5.P(r2)
            if (r1 != 0) goto L187
            r1 = 2132018742(0x7f140636, float:1.96758E38)
            java.lang.String r1 = O1.q.s(r5, r1)
        L187:
            r12 = r1
            r1 = 0
            r5.Y(r1)
            int r2 = r19 >> 21
            r2 = r2 & 896(0x380, float:1.256E-42)
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            r16 = r1
            r1 = r0
            r0 = r16
            r16 = r36
            r18 = r2
            r17 = r5
            p221k8.C5181d1.a(r12, r13, r14, r15, r16, r17, r18)
            if (r4 == 0) goto L1a5
            java.lang.Integer r2 = r4.f60355b
            goto L1a7
        L1a5:
            r2 = r22
        L1a7:
            r3 = -505035150(0xffffffffe1e5c672, float:-5.298255E20)
            r5.P(r3)
            if (r2 != 0) goto L1b2
            r2 = r22
            goto L1ba
        L1b2:
            int r2 = r2.intValue()
            java.lang.String r2 = O1.q.s(r5, r2)
        L1ba:
            r5.Y(r0)
            if (r2 != 0) goto L1c6
            if (r4 == 0) goto L1c4
            java.lang.String r2 = r4.f60356c
            goto L1c6
        L1c4:
            r2 = r22
        L1c6:
            r3 = -505035827(0xffffffffe1e5c3cd, float:-5.2980167E20)
            r5.P(r3)
            if (r2 != 0) goto L1d5
            r2 = 2132018096(0x7f1403b0, float:1.967449E38)
            java.lang.String r2 = O1.q.s(r5, r2)
        L1d5:
            r5.Y(r0)
            int r3 = r19 >> 18
            r3 = r3 & 14
            int r12 = r19 << 9
            r12 = r12 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r12
            int r12 = r19 << 3
            r14 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r14
            r3 = r3 | r12
            r12 = 1
            r15 = r1
            r1 = r2
            r6 = r3
            r2 = r13
            r37 = r14
            r14 = r20
            r3 = r26
            r13 = r0
            r0 = r32
            p221k8.C5216p0.d(r0, r1, r2, r3, r4, r5, r6)
            r1 = r2
            r0 = r8
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Object r0 = p042bi.v.c0(r0)
            j8.A r0 = (p200j8.A) r0
            if (r0 == 0) goto L208
            java.lang.String r0 = r0.f60239b
            goto L20a
        L208:
            r0 = r22
        L20a:
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            int r3 = r2.size()
            if (r3 <= r12) goto L22c
            int r2 = r2.size()
            int r2 = r2 - r12
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = " +"
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
        L22c:
            r2 = -505025350(0xffffffffe1e5ecba, float:-5.301703E20)
            r5.P(r2)
            if (r0 != 0) goto L23b
            r0 = 2132018573(0x7f14058d, float:1.9675456E38)
            java.lang.String r0 = O1.q.s(r5, r0)
        L23b:
            r5.Y(r13)
            int r2 = r19 >> 6
            r3 = r2 & 896(0x380, float:1.256E-42)
            int r4 = r19 << 6
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r4
            int r4 = r19 >> 3
            r4 = r4 & r37
            r3 = r3 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r2
            r3 = r3 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r4
            r2 = r2 | r3
            r3 = r8
            r8 = r2
            r2 = r3
            r4 = r31
            r3 = r7
            r6 = r11
            r7 = r5
            r5 = r10
            p221k8.M0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r5 = r7
            java.lang.Object r0 = r5.y(r14)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            O0.i r0 = S.C2062f1.s(r15, r0)
            E1.M.c(r0, r5)
            r5.Y(r12)
        L273:
            z0.S0 r13 = r5.a0()
            if (r13 == 0) goto L297
            k8.y0 r0 = new k8.y0
            r1 = r26
            r2 = r27
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            r10 = r35
            r11 = r36
            r12 = r38
            r3 = r9
            r9 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L297:
            return
    }
}
