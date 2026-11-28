package p221k8;

/* JADX INFO: renamed from: k8.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5180d0 {
    public static final void a(S.A r16, p506z0.InterfaceC7000t0 r17, p446w0.C6472p1 r18, U.L r19, p506z0.InterfaceC6988n r20, int r21) {
            r1 = r16
            r3 = r18
            r4 = r19
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "listState"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 149789676(0x8ed9bec, float:1.4300576E-33)
            r2 = r20
            z0.q r13 = r2.i(r0)
            boolean r0 = r13.O(r1)
            if (r0 == 0) goto L21
            r0 = 4
            goto L22
        L21:
            r0 = 2
        L22:
            r0 = r21 | r0
            boolean r2 = r13.O(r3)
            r5 = 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L2e
            r2 = r5
            goto L30
        L2e:
            r2 = 128(0x80, float:1.8E-43)
        L30:
            r0 = r0 | r2
            boolean r2 = r13.O(r4)
            if (r2 == 0) goto L3a
            r2 = 2048(0x800, float:2.87E-42)
            goto L3c
        L3a:
            r2 = 1024(0x400, float:1.435E-42)
        L3c:
            r0 = r0 | r2
            r2 = r0 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r2 != r6) goto L4e
            boolean r2 = r13.j()
            if (r2 != 0) goto L4a
            goto L4e
        L4a:
            r13.I()
            goto L98
        L4e:
            r2 = 1065353216(0x3f800000, float:1.0)
            r6 = 1
            O0.i r2 = r1.a(r2, r6)
            java.lang.String r7 = "concert_hub_date_bottom_sheet_body"
            O0.i r2 = com.apple.android.music.utils.ExtensionsKt.b(r2, r7, r13)
            r7 = -1989664729(0xffffffff89682027, float:-2.7941102E-33)
            r13.P(r7)
            r7 = r0 & 896(0x380, float:1.256E-42)
            r8 = 0
            if (r7 != r5) goto L67
            goto L68
        L67:
            r6 = r8
        L68:
            java.lang.Object r5 = r13.A()
            if (r6 != 0) goto L76
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r6) goto L73
            goto L76
        L73:
            r7 = r17
            goto L81
        L76:
            Y9.g r5 = new Y9.g
            r6 = 6
            r7 = r17
            r5.<init>(r7, r6, r3)
            r13.t(r5)
        L81:
            r12 = r5
            oi.l r12 = (p308oi.l) r12
            r13.Y(r8)
            int r0 = r0 >> 6
            r14 = r0 & 112(0x70, float:1.57E-43)
            r10 = 0
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r15 = 508(0x1fc, float:7.12E-43)
            r5 = r4
            r4 = r2
            U.C2403c.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L98:
            z0.S0 r6 = r13.a0()
            if (r6 == 0) goto Lab
            k8.Y r0 = new k8.Y
            r2 = r17
            r4 = r19
            r5 = r21
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        Lab:
            return
    }

    public static final void b(p506z0.InterfaceC7000t0 r8, p446w0.C6472p1 r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = -1997982679(0xffffffff88e93429, float:-1.403544E-33)
            z0.q r10 = r10.i(r0)
            boolean r0 = r10.O(r8)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r11
            boolean r1 = r10.O(r9)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            r0 = r0 & 19
            r1 = 18
            if (r0 != r1) goto L2e
            boolean r0 = r10.j()
            if (r0 != 0) goto L2a
            goto L2e
        L2a:
            r10.I()
            goto L5c
        L2e:
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r10.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            z0.E1 r1 = Rb.n.f17014i
            java.lang.Object r1 = r10.y(r1)
            N8.q r1 = (N8.q) r1
            O0.i$a r2 = O0.i.a.f14365a
            float r6 = p221k8.C5183e0.f62348a
            r4 = 0
            r5 = 0
            r3 = 0
            r7 = 7
            O0.i r2 = S.O0.j(r2, r3, r4, r5, r6, r7)
            k8.c0 r3 = new k8.c0
            r3.<init>(r8, r9, r1, r0)
            r0 = -1581909565(0xffffffffa1b5f9c3, float:-1.2331148E-18)
            r1 = 1
            H0.h r0 = H0.i.c(r0, r1, r3, r10)
            r1 = 54
            p221k8.C5239x0.a(r2, r0, r10, r1)
        L5c:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L6a
            Ua.h r0 = new Ua.h
            r1 = 2
            r0.<init>(r11, r1, r8, r9)
            r10.f85921d = r0
        L6a:
            return
    }

    public static final void c(O0.i r81, p446w0.C6472p1 r82, p506z0.InterfaceC6988n r83, int r84) {
            r1 = r81
            r0 = r82
            r10 = r84
            r2 = 20006797(0x131478d, float:3.25611E-38)
            r3 = r83
            z0.q r8 = r3.i(r2)
            boolean r2 = r8.O(r1)
            if (r2 == 0) goto L17
            r2 = 4
            goto L18
        L17:
            r2 = 2
        L18:
            r2 = r2 | r10
            boolean r3 = r8.O(r0)
            if (r3 == 0) goto L22
            r3 = 32
            goto L24
        L22:
            r3 = 16
        L24:
            r2 = r2 | r3
            r3 = r2 & 19
            r4 = 18
            if (r3 != r4) goto L37
            boolean r3 = r8.j()
            if (r3 != 0) goto L32
            goto L37
        L32:
            r8.I()
            goto L270
        L37:
            ui.f r3 = p446w0.G0.f78193a
            long r3 = V0.C2558y.f23310h
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r6 = r8.y(r5)
            bc.a r6 = (p036bc.a) r6
            long r6 = r6.f35667z
            long r11 = V0.C2558y.f23305c
            java.lang.Object r9 = r8.y(r5)
            bc.a r9 = (p036bc.a) r9
            long r13 = r9.f35667z
            java.lang.Object r9 = r8.y(r5)
            bc.a r9 = (p036bc.a) r9
            long r0 = r9.f35623J
            java.lang.Object r9 = r8.y(r5)
            bc.a r9 = (p036bc.a) r9
            r15 = r0
            long r0 = r9.f35623J
            java.lang.Object r9 = r8.y(r5)
            bc.a r9 = (p036bc.a) r9
            r17 = r0
            long r0 = r9.f35623J
            java.lang.Object r9 = r8.y(r5)
            bc.a r9 = (p036bc.a) r9
            r19 = r0
            long r0 = r9.f35623J
            java.lang.Object r9 = r8.y(r5)
            bc.a r9 = (p036bc.a) r9
            r21 = r0
            long r0 = r9.f35667z
            long r23 = V0.C2558y.f23307e
            java.lang.Object r5 = r8.y(r5)
            bc.a r5 = (p036bc.a) r5
            r25 = r0
            long r0 = r5.f35623J
            long r27 = V0.C2558y.f23311i
            z0.E1 r5 = p446w0.C6478q0.f79637a
            java.lang.Object r5 = r8.y(r5)
            w0.o0 r5 = (p446w0.C6464o0) r5
            w0.F0 r9 = r5.f79520e0
            if (r9 != 0) goto L150
            r9 = 642416503(0x264a7f77, float:7.0255576E-16)
            r8.P(r9)
            y0.m r9 = p486y0.C6894n.f84643a
            long r30 = p446w0.C6478q0.d(r5, r9)
            y0.m r9 = p486y0.C6894n.f84656o
            long r32 = p446w0.C6478q0.d(r5, r9)
            y0.m r9 = p486y0.C6894n.f84655n
            long r34 = p446w0.C6478q0.d(r5, r9)
            y0.m r9 = p486y0.C6894n.w
            long r36 = p446w0.C6478q0.d(r5, r9)
            y0.m r9 = p486y0.C6894n.f84662u
            long r38 = p446w0.C6478q0.d(r5, r9)
            y0.m r9 = p486y0.C6894n.f84642A
            long r42 = p446w0.C6478q0.d(r5, r9)
            r79 = r0
            long r0 = p446w0.C6478q0.d(r5, r9)
            r9 = 1052938076(0x3ec28f5c, float:0.38)
            long r44 = V0.C2558y.b(r0, r9)
            y0.m r0 = p486y0.C6894n.l
            long r46 = p446w0.C6478q0.d(r5, r0)
            y0.m r1 = p486y0.C6894n.f84666z
            long r48 = p446w0.C6478q0.d(r5, r1)
            r83 = r2
            long r1 = p446w0.C6478q0.d(r5, r1)
            long r50 = V0.C2558y.b(r1, r9)
            y0.m r1 = p486y0.C6894n.f84665y
            long r52 = p446w0.C6478q0.d(r5, r1)
            long r1 = p446w0.C6478q0.d(r5, r1)
            long r54 = V0.C2558y.b(r1, r9)
            y0.m r1 = p486y0.C6894n.f84654m
            long r56 = p446w0.C6478q0.d(r5, r1)
            long r1 = p446w0.C6478q0.d(r5, r1)
            long r58 = V0.C2558y.b(r1, r9)
            y0.m r1 = p486y0.C6894n.f84650h
            long r60 = p446w0.C6478q0.d(r5, r1)
            long r1 = p446w0.C6478q0.d(r5, r1)
            long r62 = V0.C2558y.b(r1, r9)
            y0.m r1 = p486y0.C6894n.f84649g
            long r64 = p446w0.C6478q0.d(r5, r1)
            long r1 = p446w0.C6478q0.d(r5, r1)
            long r66 = V0.C2558y.b(r1, r9)
            long r68 = p446w0.C6478q0.d(r5, r0)
            y0.m r0 = p486y0.C6894n.f84652j
            long r70 = p446w0.C6478q0.d(r5, r0)
            y0.m r0 = p486y0.C6894n.f84659r
            long r74 = p446w0.C6478q0.d(r5, r0)
            y0.m r0 = p486y0.C6894n.f84658q
            long r72 = p446w0.C6478q0.d(r5, r0)
            y0.m r0 = p486y0.C6896p.f84676a
            long r76 = p446w0.C6478q0.d(r5, r0)
            w0.Y2 r0 = p446w0.Y2.f78795a
            w0.u5 r78 = p446w0.Y2.d(r5, r8)
            w0.F0 r29 = new w0.F0
            long r0 = r5.f79540s
            r40 = r0
            r29.<init>(r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r74, r76, r78)
            r9 = r29
            r5.f79520e0 = r9
            r8.J()
            goto L15d
        L150:
            r79 = r0
            r83 = r2
            r0 = 642290457(0x26489319, float:6.9588294E-16)
            r8.P(r0)
            r8.J()
        L15d:
            r0 = 16
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 == 0) goto L166
        L163:
            r30 = r3
            goto L169
        L166:
            long r3 = r9.f78134a
            goto L163
        L169:
            int r2 = (r27 > r0 ? 1 : (r27 == r0 ? 0 : -1))
            if (r2 == 0) goto L170
            r32 = r27
            goto L174
        L170:
            long r3 = r9.f78135b
            r32 = r3
        L174:
            if (r2 == 0) goto L179
            r34 = r27
            goto L17d
        L179:
            long r3 = r9.f78136c
            r34 = r3
        L17d:
            int r3 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r3 == 0) goto L184
            r36 = r11
            goto L188
        L184:
            long r4 = r9.f78137d
            r36 = r4
        L188:
            int r4 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r4 == 0) goto L18f
        L18c:
            r38 = r13
            goto L192
        L18f:
            long r13 = r9.f78138e
            goto L18c
        L192:
            if (r2 == 0) goto L197
            r40 = r27
            goto L19b
        L197:
            long r4 = r9.f78139f
            r40 = r4
        L19b:
            if (r2 == 0) goto L1a0
            r42 = r27
            goto L1a4
        L1a0:
            long r4 = r9.f78140g
            r42 = r4
        L1a4:
            if (r2 == 0) goto L1a9
            r44 = r27
            goto L1ad
        L1a9:
            long r4 = r9.f78141h
            r44 = r4
        L1ad:
            int r4 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r4 == 0) goto L1b4
            r46 = r15
            goto L1b8
        L1b4:
            long r4 = r9.f78142i
            r46 = r4
        L1b8:
            if (r2 == 0) goto L1bd
            r48 = r27
            goto L1c1
        L1bd:
            long r4 = r9.f78143j
            r48 = r4
        L1c1:
            if (r2 == 0) goto L1c6
            r50 = r27
            goto L1ca
        L1c6:
            long r4 = r9.f78144k
            r50 = r4
        L1ca:
            int r4 = (r17 > r0 ? 1 : (r17 == r0 ? 0 : -1))
            if (r4 == 0) goto L1d1
            r52 = r17
            goto L1d5
        L1d1:
            long r4 = r9.l
            r52 = r4
        L1d5:
            if (r2 == 0) goto L1da
            r54 = r27
            goto L1de
        L1da:
            long r4 = r9.f78145m
            r54 = r4
        L1de:
            int r4 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r4 == 0) goto L1e5
        L1e2:
            r56 = r6
            goto L1e8
        L1e5:
            long r6 = r9.f78146n
            goto L1e2
        L1e8:
            if (r3 == 0) goto L1ed
        L1ea:
            r58 = r11
            goto L1f0
        L1ed:
            long r11 = r9.f78147o
            goto L1ea
        L1f0:
            int r3 = (r23 > r0 ? 1 : (r23 == r0 ? 0 : -1))
            if (r3 == 0) goto L1f7
            r60 = r23
            goto L1fb
        L1f7:
            long r3 = r9.f78148p
            r60 = r3
        L1fb:
            if (r2 == 0) goto L200
            r62 = r27
            goto L204
        L200:
            long r3 = r9.f78149q
            r62 = r3
        L204:
            int r3 = (r79 > r0 ? 1 : (r79 == r0 ? 0 : -1))
            if (r3 == 0) goto L20b
            r64 = r79
            goto L20f
        L20b:
            long r3 = r9.f78150r
            r64 = r3
        L20f:
            if (r2 == 0) goto L214
            r66 = r27
            goto L218
        L214:
            long r3 = r9.f78151s
            r66 = r3
        L218:
            int r3 = (r21 > r0 ? 1 : (r21 == r0 ? 0 : -1))
            if (r3 == 0) goto L21f
            r68 = r21
            goto L223
        L21f:
            long r3 = r9.f78152t
            r68 = r3
        L223:
            int r3 = (r19 > r0 ? 1 : (r19 == r0 ? 0 : -1))
            if (r3 == 0) goto L22a
            r70 = r19
            goto L22e
        L22a:
            long r3 = r9.f78153u
            r70 = r3
        L22e:
            if (r2 == 0) goto L233
            r72 = r27
            goto L237
        L233:
            long r3 = r9.f78154v
            r72 = r3
        L237:
            int r0 = (r25 > r0 ? 1 : (r25 == r0 ? 0 : -1))
            if (r0 == 0) goto L23e
            r74 = r25
            goto L242
        L23e:
            long r0 = r9.w
            r74 = r0
        L242:
            if (r2 == 0) goto L247
            r76 = r27
            goto L24b
        L247:
            long r0 = r9.f78155x
            r76 = r0
        L24b:
            w0.F0 r29 = new w0.F0
            w0.u5 r0 = r9.f78156y
            r78 = r0
            r29.<init>(r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r74, r76, r78)
            int r0 = r83 >> 3
            r0 = r0 & 14
            r1 = 1794048(0x1b6000, float:2.513997E-39)
            r0 = r0 | r1
            int r1 = r83 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r9 = r0 | r1
            r6 = 0
            r7 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r1 = r81
            r0 = r82
            r3 = r29
            p446w0.C6416h1.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L270:
            z0.S0 r2 = r8.a0()
            if (r2 == 0) goto L27e
            Ua.i r3 = new Ua.i
            r4 = 1
            r3.<init>(r10, r4, r1, r0)
            r2.f85921d = r3
        L27e:
            return
    }
}
