package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001aÛ\u0001\u0010(\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"\u0018\u00010 2\b\b\u0002\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;", "LK1/h;", "toComposeTextAlign", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel$TextAlignment;)LK1/h;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;", "uiKitLabel", "LO0/i;", "modifier", "LV0/y;", "color", "Lb0/i1;", "autoSize", "LO1/p;", "fontSize", "LD1/n;", "fontStyle", "LD1/p;", "fontWeight", "LD1/f;", "fontFamily", "letterSpacing", "LK1/i;", "textDecoration", "textAlign", "lineHeight", "LK1/o;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Lkotlin/Function1;", "Lz1/Q;", "", "onTextLayout", "Lz1/X;", "style", "UIKitLabelControl-Nvy7gAk", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;LO0/i;JLb0/i1;JLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V", "UIKitLabelControl", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitLabelKt {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment[] r0 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r1 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Natural     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r1 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Left     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r1 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Center     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r1 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Right     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r1 = com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment.Justified     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabelKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: UIKitLabelControl-Nvy7gAk, reason: not valid java name */
    public static final void m411UIKitLabelControlNvy7gAk(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r46, O0.i r47, long r48, p024b0.InterfaceC3012i1 r50, long r51, D1.n r53, D1.p r54, D1.f r55, long r56, K1.i r58, K1.h r59, long r60, int r62, boolean r63, int r64, int r65, p308oi.l<? super p507z1.Q, kotlin.Unit> r66, p507z1.X r67, p506z0.InterfaceC6988n r68, int r69, int r70, int r71) {
            r1 = r46
            r0 = r69
            r2 = r70
            r3 = r71
            java.lang.String r4 = "uiKitLabel"
            kotlin.jvm.internal.l.g(r1, r4)
            r4 = 718925135(0x2ad9ed4f, float:3.871161E-13)
            r5 = r68
            z0.q r4 = r5.i(r4)
            r5 = r3 & 1
            if (r5 == 0) goto L1d
            r5 = r0 | 6
            goto L2d
        L1d:
            r5 = r0 & 6
            if (r5 != 0) goto L2c
            boolean r5 = r4.C(r1)
            if (r5 == 0) goto L29
            r5 = 4
            goto L2a
        L29:
            r5 = 2
        L2a:
            r5 = r5 | r0
            goto L2d
        L2c:
            r5 = r0
        L2d:
            r8 = r3 & 2
            if (r8 == 0) goto L36
            r5 = r5 | 48
        L33:
            r11 = r47
            goto L48
        L36:
            r11 = r0 & 48
            if (r11 != 0) goto L33
            r11 = r47
            boolean r12 = r4.O(r11)
            if (r12 == 0) goto L45
            r12 = 32
            goto L47
        L45:
            r12 = 16
        L47:
            r5 = r5 | r12
        L48:
            r12 = r3 & 4
            if (r12 == 0) goto L51
            r5 = r5 | 384(0x180, float:5.38E-43)
            r6 = r48
            goto L64
        L51:
            r15 = r0 & 384(0x180, float:5.38E-43)
            r6 = r48
            if (r15 != 0) goto L64
            boolean r16 = r4.f(r6)
            if (r16 == 0) goto L60
            r16 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r16 = 128(0x80, float:1.8E-43)
        L62:
            r5 = r5 | r16
        L64:
            r16 = r3 & 8
            r17 = 2048(0x800, float:2.87E-42)
            r18 = 1024(0x400, float:1.435E-42)
            if (r16 == 0) goto L6f
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L81
        L6f:
            r9 = r0 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L81
            r9 = r50
            boolean r9 = r4.C(r9)
            if (r9 == 0) goto L7e
            r9 = r17
            goto L80
        L7e:
            r9 = r18
        L80:
            r5 = r5 | r9
        L81:
            r9 = r3 & 16
            r19 = 16384(0x4000, float:2.2959E-41)
            r20 = 8192(0x2000, float:1.148E-41)
            if (r9 == 0) goto L8e
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            r13 = r51
            goto La1
        L8e:
            r10 = r0 & 24576(0x6000, float:3.4438E-41)
            r13 = r51
            if (r10 != 0) goto La1
            boolean r23 = r4.f(r13)
            if (r23 == 0) goto L9d
            r23 = r19
            goto L9f
        L9d:
            r23 = r20
        L9f:
            r5 = r5 | r23
        La1:
            r23 = r3 & 32
            r24 = 65536(0x10000, float:9.1835E-41)
            r25 = 196608(0x30000, float:2.75506E-40)
            r26 = 131072(0x20000, float:1.83671E-40)
            if (r23 == 0) goto Lb0
            r5 = r5 | r25
            r10 = r53
            goto Lc3
        Lb0:
            r27 = r0 & r25
            r10 = r53
            if (r27 != 0) goto Lc3
            boolean r27 = r4.O(r10)
            if (r27 == 0) goto Lbf
            r27 = r26
            goto Lc1
        Lbf:
            r27 = r24
        Lc1:
            r5 = r5 | r27
        Lc3:
            r27 = r3 & 64
            r28 = 524288(0x80000, float:7.34684E-40)
            r29 = 1048576(0x100000, float:1.469368E-39)
            r30 = 1572864(0x180000, float:2.204052E-39)
            if (r27 == 0) goto Ld2
            r5 = r5 | r30
            r15 = r54
            goto Le5
        Ld2:
            r31 = r0 & r30
            r15 = r54
            if (r31 != 0) goto Le5
            boolean r32 = r4.O(r15)
            if (r32 == 0) goto Le1
            r32 = r29
            goto Le3
        Le1:
            r32 = r28
        Le3:
            r5 = r5 | r32
        Le5:
            r0 = r3 & 128(0x80, float:1.8E-43)
            r32 = 4194304(0x400000, float:5.877472E-39)
            r33 = 8388608(0x800000, float:1.1754944E-38)
            r34 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Lf6
            r5 = r5 | r34
        Lf1:
            r35 = r0
            r0 = r55
            goto L10b
        Lf6:
            r35 = r69 & r34
            if (r35 != 0) goto Lf1
            r35 = r0
            r0 = r55
            boolean r36 = r4.O(r0)
            if (r36 == 0) goto L107
            r36 = r33
            goto L109
        L107:
            r36 = r32
        L109:
            r5 = r5 | r36
        L10b:
            r0 = r3 & 256(0x100, float:3.59E-43)
            r36 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L118
            r5 = r5 | r36
        L113:
            r36 = r0
            r0 = r56
            goto L12d
        L118:
            r36 = r69 & r36
            if (r36 != 0) goto L113
            r36 = r0
            r0 = r56
            boolean r37 = r4.f(r0)
            if (r37 == 0) goto L129
            r37 = 67108864(0x4000000, float:1.5046328E-36)
            goto L12b
        L129:
            r37 = 33554432(0x2000000, float:9.403955E-38)
        L12b:
            r5 = r5 | r37
        L12d:
            r0 = r3 & 512(0x200, float:7.17E-43)
            r1 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L137
            r5 = r5 | r1
        L134:
            r1 = r58
            goto L14a
        L137:
            r1 = r69 & r1
            if (r1 != 0) goto L134
            r1 = r58
            boolean r37 = r4.O(r1)
            if (r37 == 0) goto L146
            r37 = 536870912(0x20000000, float:1.0842022E-19)
            goto L148
        L146:
            r37 = 268435456(0x10000000, float:2.524355E-29)
        L148:
            r5 = r5 | r37
        L14a:
            r37 = r0
            r0 = r3 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L157
            r31 = r2 | 6
            r38 = r0
            r0 = r59
            goto L173
        L157:
            r38 = r2 & 6
            if (r38 != 0) goto L16d
            r38 = r0
            r0 = r59
            boolean r39 = r4.O(r0)
            if (r39 == 0) goto L168
            r31 = 4
            goto L16a
        L168:
            r31 = 2
        L16a:
            r31 = r2 | r31
            goto L173
        L16d:
            r38 = r0
            r0 = r59
            r31 = r2
        L173:
            r0 = r3 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L17e
            r31 = r31 | 48
            r39 = r0
        L17b:
            r0 = r31
            goto L199
        L17e:
            r39 = r2 & 48
            if (r39 != 0) goto L194
            r39 = r0
            r0 = r60
            boolean r40 = r4.f(r0)
            if (r40 == 0) goto L18f
            r16 = 32
            goto L191
        L18f:
            r16 = 16
        L191:
            r31 = r31 | r16
            goto L17b
        L194:
            r39 = r0
            r0 = r60
            goto L17b
        L199:
            r1 = r3 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L1a0
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L1bb
        L1a0:
            r16 = r0
            r0 = r2 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L1b8
            r0 = r62
            boolean r21 = r4.e(r0)
            if (r21 == 0) goto L1b1
            r22 = 256(0x100, float:3.59E-43)
            goto L1b3
        L1b1:
            r22 = 128(0x80, float:1.8E-43)
        L1b3:
            r16 = r16 | r22
        L1b5:
            r0 = r16
            goto L1bb
        L1b8:
            r0 = r62
            goto L1b5
        L1bb:
            r16 = r1
            r1 = r3 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L1c4
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L1de
        L1c4:
            r21 = r0
            r0 = r2 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L1da
            r0 = r63
            boolean r22 = r4.c(r0)
            if (r22 == 0) goto L1d3
            goto L1d5
        L1d3:
            r17 = r18
        L1d5:
            r17 = r21 | r17
            r0 = r17
            goto L1de
        L1da:
            r0 = r63
            r0 = r21
        L1de:
            r17 = r1
            r1 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L1eb
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r18 = r0
        L1e8:
            r0 = r64
            goto L1fe
        L1eb:
            r18 = r0
            r0 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L1e8
            r0 = r64
            boolean r21 = r4.e(r0)
            if (r21 == 0) goto L1fa
            goto L1fc
        L1fa:
            r19 = r20
        L1fc:
            r18 = r18 | r19
        L1fe:
            r19 = 32768(0x8000, float:4.5918E-41)
            r19 = r3 & r19
            if (r19 == 0) goto L20a
            r18 = r18 | r25
            r0 = r65
            goto L21d
        L20a:
            r20 = r2 & r25
            r0 = r65
            if (r20 != 0) goto L21d
            boolean r20 = r4.e(r0)
            if (r20 == 0) goto L219
            r20 = r26
            goto L21b
        L219:
            r20 = r24
        L21b:
            r18 = r18 | r20
        L21d:
            r20 = r3 & r24
            if (r20 == 0) goto L226
            r18 = r18 | r30
            r0 = r66
            goto L236
        L226:
            r21 = r2 & r30
            r0 = r66
            if (r21 != 0) goto L236
            boolean r21 = r4.C(r0)
            if (r21 == 0) goto L234
            r28 = r29
        L234:
            r18 = r18 | r28
        L236:
            r21 = r2 & r34
            if (r21 != 0) goto L24b
            r21 = r3 & r26
            r0 = r67
            if (r21 != 0) goto L248
            boolean r21 = r4.O(r0)
            if (r21 == 0) goto L248
            r32 = r33
        L248:
            r18 = r18 | r32
            goto L24d
        L24b:
            r0 = r67
        L24d:
            r21 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r5 & r21
            r21 = r1
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r1) goto L28c
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r18 & r0
            r1 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r1) goto L28c
            boolean r0 = r4.j()
            if (r0 != 0) goto L26a
            goto L28c
        L26a:
            r4.I()
            r12 = r58
            r0 = r59
            r18 = r60
            r16 = r62
            r17 = r63
            r22 = r64
            r23 = r65
            r20 = r66
            r21 = r67
            r26 = r4
            r3 = r6
            r7 = r10
            r6 = r11
            r9 = r13
            r8 = r15
            r13 = r55
            r14 = r56
            goto L39c
        L28c:
            r4.z0()
            r0 = r69 & 1
            if (r0 == 0) goto L2c5
            boolean r0 = r4.g0()
            if (r0 == 0) goto L29a
            goto L2c5
        L29a:
            r4.I()
            r0 = r3 & r26
            if (r0 == 0) goto L2a6
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r18 = r18 & r0
        L2a6:
            r16 = r58
            r0 = r59
            r20 = r62
            r21 = r63
            r22 = r64
            r23 = r65
            r24 = r66
            r25 = r67
            r7 = r6
            r6 = r11
            r12 = r15
            r1 = r18
            r18 = r60
            r11 = r10
            r9 = r13
            r13 = r55
            r14 = r56
            goto L366
        L2c5:
            if (r8 == 0) goto L2ca
            O0.i$a r0 = O0.i.a.f14365a
            r11 = r0
        L2ca:
            if (r12 == 0) goto L2cf
            long r0 = V0.C2558y.f23311i
            r6 = r0
        L2cf:
            if (r9 == 0) goto L2d4
            long r0 = O1.p.f14409c
            r13 = r0
        L2d4:
            r0 = 0
            if (r23 == 0) goto L2d8
            r10 = r0
        L2d8:
            if (r27 == 0) goto L2db
            r15 = r0
        L2db:
            if (r35 == 0) goto L2df
            r1 = r0
            goto L2e1
        L2df:
            r1 = r55
        L2e1:
            if (r36 == 0) goto L2e6
            long r8 = O1.p.f14409c
            goto L2e8
        L2e6:
            r8 = r56
        L2e8:
            if (r37 == 0) goto L2ec
            r12 = r0
            goto L2ee
        L2ec:
            r12 = r58
        L2ee:
            if (r38 == 0) goto L2f3
            r22 = r0
            goto L2f5
        L2f3:
            r22 = r59
        L2f5:
            if (r39 == 0) goto L2fa
            long r23 = O1.p.f14409c
            goto L2fc
        L2fa:
            r23 = r60
        L2fc:
            r25 = 1
            if (r16 == 0) goto L303
            r16 = r25
            goto L305
        L303:
            r16 = r62
        L305:
            if (r17 == 0) goto L30a
            r17 = r25
            goto L30c
        L30a:
            r17 = r63
        L30c:
            if (r21 == 0) goto L312
            r21 = 2147483647(0x7fffffff, float:NaN)
            goto L314
        L312:
            r21 = r64
        L314:
            if (r19 == 0) goto L317
            goto L319
        L317:
            r25 = r65
        L319:
            if (r20 == 0) goto L31c
            goto L31e
        L31c:
            r0 = r66
        L31e:
            r19 = r3 & r26
            r47 = r0
            if (r19 == 0) goto L352
            z0.T r0 = p446w0.S5.f78580a
            java.lang.Object r0 = r4.y(r0)
            z1.X r0 = (p507z1.X) r0
            r19 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r18 = r18 & r19
            r20 = r16
            r16 = r12
            r12 = r15
            r42 = r23
            r24 = r47
            r23 = r25
            r25 = r0
            r0 = r22
            r22 = r21
            r21 = r17
        L344:
            r44 = r13
            r13 = r1
            r14 = r8
            r1 = r18
            r18 = r42
            r7 = r6
            r6 = r11
            r11 = r10
            r9 = r44
            goto L366
        L352:
            r20 = r16
            r0 = r22
            r16 = r12
            r12 = r15
            r22 = r21
            r21 = r17
            r42 = r23
            r24 = r47
            r23 = r25
            r25 = r67
            goto L344
        L366:
            r4.Z()
            r17 = r5
            java.lang.String r5 = r46.getText()
            if (r0 != 0) goto L37a
            com.apple.mediaservices.amskit.webcontainers.ILabel$TextAlignment r26 = r46.getTextAlignment()
            K1.h r26 = toComposeTextAlign(r26)
            goto L37c
        L37a:
            r26 = r0
        L37c:
            r27 = 2147483632(0x7ffffff0, float:NaN)
            r27 = r17 & r27
            r17 = 33554416(0x1fffff0, float:9.403946E-38)
            r28 = r1 & r17
            r29 = 0
            r17 = r26
            r26 = r4
            p446w0.S5.b(r5, r6, r7, r9, r11, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r3 = r7
            r7 = r11
            r8 = r12
            r12 = r16
            r16 = r20
            r17 = r21
            r20 = r24
            r21 = r25
        L39c:
            z0.S0 r1 = r26.a0()
            if (r1 == 0) goto L3c0
            r2 = r6
            r5 = r9
            r9 = r13
            r13 = r0
            com.apple.mediaservices.amsuikit.pageview.webcontainer.v r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.v
            r24 = r71
            r41 = r1
            r10 = r14
            r14 = r18
            r18 = r22
            r19 = r23
            r1 = r46
            r22 = r69
            r23 = r70
            r0.<init>(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r1 = r41
            r1.f85921d = r0
        L3c0:
            return
    }

    private static final kotlin.Unit UIKitLabelControl_Nvy7gAk$lambda$0(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r27, O0.i r28, long r29, p024b0.InterfaceC3012i1 r31, long r32, D1.n r34, D1.p r35, D1.f r36, long r37, K1.i r39, K1.h r40, long r41, int r43, boolean r44, int r45, int r46, p308oi.l r47, p507z1.X r48, int r49, int r50, int r51, p506z0.InterfaceC6988n r52, int r53) {
            r0 = r49 | 1
            int r24 = com.apple.android.music.library3.librarypin.o.m(r0)
            int r25 = com.apple.android.music.library3.librarypin.o.m(r50)
            r1 = r27
            r2 = r28
            r3 = r29
            r5 = r31
            r6 = r32
            r8 = r34
            r9 = r35
            r10 = r36
            r11 = r37
            r13 = r39
            r14 = r40
            r15 = r41
            r17 = r43
            r18 = r44
            r19 = r45
            r20 = r46
            r21 = r47
            r22 = r48
            r26 = r51
            r23 = r52
            m411UIKitLabelControlNvy7gAk(r1, r2, r3, r5, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel r28, O0.i r29, long r30, long r32, D1.n r34, D1.p r35, D1.f r36, long r37, K1.i r39, K1.h r40, long r41, int r43, boolean r44, int r45, int r46, p308oi.l r47, p507z1.X r48, int r49, int r50, int r51, p506z0.InterfaceC6988n r52, int r53) {
            r5 = 0
            r1 = r28
            r2 = r29
            r3 = r30
            r6 = r32
            r8 = r34
            r9 = r35
            r10 = r36
            r11 = r37
            r13 = r39
            r14 = r40
            r15 = r41
            r17 = r43
            r18 = r44
            r19 = r45
            r20 = r46
            r21 = r47
            r22 = r48
            r23 = r49
            r24 = r50
            r25 = r51
            r26 = r52
            r27 = r53
            kotlin.Unit r0 = UIKitLabelControl_Nvy7gAk$lambda$0(r1, r2, r3, r5, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return r0
    }

    public static final K1.h toComposeTextAlign(com.apple.mediaservices.amskit.webcontainers.ILabel.TextAlignment r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int[] r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabelKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto L3a
            r1 = 2
            if (r2 == r1) goto L34
            r0 = 3
            if (r2 == r0) goto L2e
            r0 = 4
            if (r2 == r0) goto L28
            r1 = 5
            if (r2 != r1) goto L22
            K1.h r2 = new K1.h
            r2.<init>(r0)
            return r2
        L22:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L28:
            K1.h r2 = new K1.h
            r2.<init>(r1)
            return r2
        L2e:
            K1.h r2 = new K1.h
            r2.<init>(r0)
            return r2
        L34:
            K1.h r2 = new K1.h
            r2.<init>(r0)
            return r2
        L3a:
            r2 = 0
            return r2
    }
}
