package com.apple.mediaservices.amsuikit.modalbottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001am\u0010\u000b\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u000b\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"PageState", "state", "LO0/i;", "modifier", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/AnimationSpec;", "slideDirection", "Lkotlin/Function1;", "", "onCurrentStateChange", "block", "AnimatedPageContent", "(Ljava/lang/Object;LO0/i;Loi/p;Loi/l;Loi/q;Lz0/n;II)V", "LI/C0;", "transition", "(LI/C0;LO0/i;Loi/p;Loi/q;Lz0/n;II)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AnimatedPageContentKt {


    public static final <PageState> void AnimatedPageContent(I.C0<PageState> r10, O0.i r11, p308oi.p<? super PageState, ? super PageState, ? extends com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec> r12, p308oi.q<? super PageState, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r13, p506z0.InterfaceC6988n r14, int r15, int r16) {
            r9 = r15
            java.lang.String r1 = "transition"
            kotlin.jvm.internal.l.g(r10, r1)
            java.lang.String r1 = "slideDirection"
            kotlin.jvm.internal.l.g(r12, r1)
            java.lang.String r1 = "block"
            kotlin.jvm.internal.l.g(r13, r1)
            r1 = -1548307313(0xffffffffa3b6b48f, float:-1.9808949E-17)
            r2 = r14
            z0.q r6 = r14.i(r1)
            r1 = r16 & 1
            if (r1 == 0) goto L1f
            r1 = r9 | 6
            goto L2f
        L1f:
            r1 = r9 & 6
            if (r1 != 0) goto L2e
            boolean r1 = r6.O(r10)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r9
            goto L2f
        L2e:
            r1 = r9
        L2f:
            r2 = r16 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            goto L46
        L36:
            r3 = r9 & 48
            if (r3 != 0) goto L46
            boolean r4 = r6.O(r11)
            if (r4 == 0) goto L43
            r4 = 32
            goto L45
        L43:
            r4 = 16
        L45:
            r1 = r1 | r4
        L46:
            r4 = r16 & 4
            r5 = 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5e
        L4f:
            r4 = r9 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L5e
            boolean r4 = r6.C(r12)
            if (r4 == 0) goto L5b
            r4 = r5
            goto L5d
        L5b:
            r4 = 128(0x80, float:1.8E-43)
        L5d:
            r1 = r1 | r4
        L5e:
            r4 = r16 & 8
            if (r4 == 0) goto L65
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L75
        L65:
            r4 = r9 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L75
            boolean r4 = r6.C(r13)
            if (r4 == 0) goto L72
            r4 = 2048(0x800, float:2.87E-42)
            goto L74
        L72:
            r4 = 1024(0x400, float:1.435E-42)
        L74:
            r1 = r1 | r4
        L75:
            r4 = r1 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r4 != r7) goto L87
            boolean r4 = r6.j()
            if (r4 != 0) goto L82
            goto L87
        L82:
            r6.I()
            r2 = r11
            goto Ld6
        L87:
            if (r2 == 0) goto L8c
            O0.i$a r2 = O0.i.a.f14365a
            goto L8d
        L8c:
            r2 = r11
        L8d:
            r3 = 5004770(0x4c5de2, float:7.013177E-39)
            r6.P(r3)
            r3 = r1 & 896(0x380, float:1.256E-42)
            r4 = 0
            r7 = 1
            if (r3 != r5) goto L9b
            r3 = r7
            goto L9c
        L9b:
            r3 = r4
        L9c:
            java.lang.Object r5 = r6.A()
            if (r3 != 0) goto La6
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r3) goto Lb0
        La6:
            O4.D r5 = new O4.D
            r3 = 8
            r5.<init>(r12, r3)
            r6.t(r5)
        Lb0:
            oi.l r5 = (p308oi.l) r5
            r6.Y(r4)
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt$AnimatedPageContent$4 r3 = new com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt$AnimatedPageContent$4
            r3.<init>(r13)
            r4 = -1320655920(0xffffffffb14863d0, float:-2.9160567E-9)
            H0.h r3 = H0.i.c(r4, r7, r3, r6)
            r4 = r1 & 14
            r7 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 | r7
            r1 = r1 & 112(0x70, float:1.57E-43)
            r7 = r4 | r1
            r1 = r2
            r2 = r5
            r5 = r3
            r3 = 0
            r4 = 0
            r8 = 12
            r0 = r10
            H.C1155c.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r2 = r1
        Ld6:
            z0.S0 r7 = r6.a0()
            if (r7 == 0) goto Le9
            com.apple.mediaservices.amsuikit.modalbottomsheet.b r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.b
            r1 = r10
            r3 = r12
            r4 = r13
            r6 = r16
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        Le9:
            return
    }

    public static final <PageState> void AnimatedPageContent(PageState r12, O0.i r13, p308oi.p<? super PageState, ? super PageState, ? extends com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec> r14, p308oi.l<? super PageState, kotlin.Unit> r15, p308oi.q<? super PageState, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r16, p506z0.InterfaceC6988n r17, int r18, int r19) {
            r3 = r16
            r7 = r18
            java.lang.String r0 = "slideDirection"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = -1701344879(0xffffffff9a978991, float:-6.2674387E-23)
            r1 = r17
            z0.q r4 = r1.i(r0)
            r0 = r19 & 1
            r1 = 2
            if (r0 == 0) goto L1f
            r0 = r7 | 6
            goto L38
        L1f:
            r0 = r7 & 6
            if (r0 != 0) goto L37
            r0 = r7 & 8
            if (r0 != 0) goto L2c
            boolean r0 = r4.O(r12)
            goto L30
        L2c:
            boolean r0 = r4.C(r12)
        L30:
            if (r0 == 0) goto L34
            r0 = 4
            goto L35
        L34:
            r0 = r1
        L35:
            r0 = r0 | r7
            goto L38
        L37:
            r0 = r7
        L38:
            r5 = r19 & 2
            if (r5 == 0) goto L3f
            r0 = r0 | 48
            goto L4f
        L3f:
            r6 = r7 & 48
            if (r6 != 0) goto L4f
            boolean r6 = r4.O(r13)
            if (r6 == 0) goto L4c
            r6 = 32
            goto L4e
        L4c:
            r6 = 16
        L4e:
            r0 = r0 | r6
        L4f:
            r6 = r19 & 4
            if (r6 == 0) goto L56
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L66
        L56:
            r6 = r7 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L66
            boolean r6 = r4.C(r14)
            if (r6 == 0) goto L63
            r6 = 256(0x100, float:3.59E-43)
            goto L65
        L63:
            r6 = 128(0x80, float:1.8E-43)
        L65:
            r0 = r0 | r6
        L66:
            r6 = r19 & 8
            r8 = 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L6f
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6f:
            r9 = r7 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7e
            boolean r10 = r4.C(r15)
            if (r10 == 0) goto L7b
            r10 = r8
            goto L7d
        L7b:
            r10 = 1024(0x400, float:1.435E-42)
        L7d:
            r0 = r0 | r10
        L7e:
            r10 = r19 & 16
            if (r10 == 0) goto L85
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            goto L95
        L85:
            r10 = r7 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L95
            boolean r10 = r4.C(r3)
            if (r10 == 0) goto L92
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L92:
            r10 = 8192(0x2000, float:1.148E-41)
        L94:
            r0 = r0 | r10
        L95:
            r10 = r0 & 9363(0x2493, float:1.312E-41)
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r10 != r11) goto Laa
            boolean r10 = r4.j()
            if (r10 != 0) goto La2
            goto Laa
        La2:
            r4.I()
            r2 = r13
            r13 = r4
            r4 = r15
            goto L10b
        Laa:
            if (r5 == 0) goto Lae
            O0.i$a r13 = O0.i.a.f14365a
        Lae:
            r5 = 0
            if (r6 == 0) goto Lb3
            r9 = r5
            goto Lb4
        Lb3:
            r9 = r15
        Lb4:
            r6 = r0 & 14
            I.C0 r1 = I.P0.e(r12, r5, r4, r6, r1)
            r6 = 1390122300(0x52db953c, float:4.715508E11)
            r4.P(r6)
            r6 = 0
            if (r9 == 0) goto Lf7
            I.b0 r10 = r1.f6558a
            z0.C0 r10 = r10.f6712b
            java.lang.Object r10 = r10.getValue()
            r11 = -1633490746(0xffffffff9ea2e8c6, float:-1.724869E-20)
            r4.P(r11)
            r11 = r0 & 7168(0x1c00, float:1.0045E-41)
            if (r11 != r8) goto Ld7
            r8 = 1
            goto Ld8
        Ld7:
            r8 = r6
        Ld8:
            boolean r11 = r4.O(r1)
            r8 = r8 | r11
            java.lang.Object r11 = r4.A()
            if (r8 != 0) goto Le7
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != r8) goto Lef
        Le7:
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt$AnimatedPageContent$1$1 r11 = new com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt$AnimatedPageContent$1$1
            r11.<init>(r9, r1, r5)
            r4.t(r11)
        Lef:
            oi.p r11 = (p308oi.p) r11
            r4.Y(r6)
            p506z0.V.g(r10, r11, r4)
        Lf7:
            r4.Y(r6)
            r5 = r0 & 1008(0x3f0, float:1.413E-42)
            int r0 = r0 >> 3
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 | r0
            r6 = 0
            r2 = r14
            r0 = r1
            r1 = r13
            AnimatedPageContent(r0, r1, r2, r3, r4, r5, r6)
            r2 = r1
            r13 = r4
            r4 = r9
        L10b:
            z0.S0 r13 = r13.a0()
            if (r13 == 0) goto L11f
            com.apple.mediaservices.amsuikit.modalbottomsheet.a r0 = new com.apple.mediaservices.amsuikit.modalbottomsheet.a
            r1 = r12
            r3 = r14
            r5 = r16
            r6 = r7
            r7 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r13.f85921d = r0
        L11f:
            return
    }

    private static final kotlin.Unit AnimatedPageContent$lambda$1(java.lang.Object r8, O0.i r9, p308oi.p r10, p308oi.l r11, p308oi.q r12, int r13, int r14, p506z0.InterfaceC6988n r15, int r16) {
            r13 = r13 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r13)
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r7 = r14
            r5 = r15
            AnimatedPageContent(r0, r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    private static final H.C1154b0 AnimatedPageContent$lambda$4$lambda$3(p308oi.p r2, H.InterfaceC1183q r3) {
            java.lang.String r0 = "$this$AnimatedContent"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r3.e()
            java.lang.Object r1 = r3.b()
            java.lang.Object r2 = r2.invoke(r0, r1)
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r2 = (com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec) r2
            H.b0 r2 = r2.transitionSpec(r3)
            return r2
    }

    private static final kotlin.Unit AnimatedPageContent$lambda$5(I.C0 r7, O0.i r8, p308oi.p r9, p308oi.q r10, int r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r11 = r11 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            r4 = r13
            AnimatedPageContent(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public static /* synthetic */ kotlin.Unit a(I.C0 r0, O0.i r1, p308oi.p r2, p308oi.q r3, int r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = AnimatedPageContent$lambda$5(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(java.lang.Object r0, O0.i r1, p308oi.p r2, p308oi.l r3, p308oi.q r4, int r5, int r6, p506z0.InterfaceC6988n r7, int r8) {
            kotlin.Unit r0 = AnimatedPageContent$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static /* synthetic */ H.C1154b0 c(p308oi.p r0, H.InterfaceC1183q r1) {
            H.b0 r0 = AnimatedPageContent$lambda$4$lambda$3(r0, r1)
            return r0
    }
}
