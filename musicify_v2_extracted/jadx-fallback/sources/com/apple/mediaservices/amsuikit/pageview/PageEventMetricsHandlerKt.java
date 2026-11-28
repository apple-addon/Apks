package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aE\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "state", "Lz0/t0;", "", "didAppearState", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "metricsOverlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "PageEventMetricsHandler", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lz0/t0;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;Lz0/n;II)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageEventMetricsHandlerKt {
    public static final void PageEventMetricsHandler(com.apple.mediaservices.amsuikit.pageview.PageViewState r10, p506z0.InterfaceC7000t0<java.lang.Boolean> r11, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r12, p308oi.l<? super gk.z, kotlin.Unit> r13, p506z0.InterfaceC6988n r14, int r15, int r16) {
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "didAppearState"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "builderAction"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = -1913859320(0xffffffff8decd308, float:-1.4595427E-30)
            z0.q r7 = r14.i(r0)
            r0 = r16 & 1
            if (r0 == 0) goto L1d
            r0 = r15 | 6
            goto L2d
        L1d:
            r0 = r15 & 6
            if (r0 != 0) goto L2c
            boolean r0 = r7.C(r10)
            if (r0 == 0) goto L29
            r0 = 4
            goto L2a
        L29:
            r0 = 2
        L2a:
            r0 = r0 | r15
            goto L2d
        L2c:
            r0 = r15
        L2d:
            r1 = r16 & 2
            r2 = 32
            if (r1 == 0) goto L36
            r0 = r0 | 48
            goto L45
        L36:
            r1 = r15 & 48
            if (r1 != 0) goto L45
            boolean r1 = r7.O(r11)
            if (r1 == 0) goto L42
            r1 = r2
            goto L44
        L42:
            r1 = 16
        L44:
            r0 = r0 | r1
        L45:
            r1 = r16 & 4
            if (r1 == 0) goto L4c
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L5c
        L4c:
            r3 = r15 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L5c
            boolean r3 = r7.C(r12)
            if (r3 == 0) goto L59
            r3 = 256(0x100, float:3.59E-43)
            goto L5b
        L59:
            r3 = 128(0x80, float:1.8E-43)
        L5b:
            r0 = r0 | r3
        L5c:
            r3 = r16 & 8
            r5 = 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L65
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            goto L74
        L65:
            r3 = r15 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L74
            boolean r3 = r7.C(r13)
            if (r3 == 0) goto L71
            r3 = r5
            goto L73
        L71:
            r3 = 1024(0x400, float:1.435E-42)
        L73:
            r0 = r0 | r3
        L74:
            r3 = r0 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r3 != r8) goto L86
            boolean r3 = r7.j()
            if (r3 != 0) goto L81
            goto L86
        L81:
            r7.I()
            r3 = r12
            goto Lcc
        L86:
            if (r1 == 0) goto L89
            r12 = 0
        L89:
            r3 = r12
            kotlin.Unit r12 = kotlin.Unit.f62964a
            r1 = -1224400529(0xffffffffb705216f, float:-7.935202E-6)
            r7.P(r1)
            r1 = r0 & 112(0x70, float:1.57E-43)
            r8 = 0
            r9 = 1
            if (r1 != r2) goto L9a
            r1 = r9
            goto L9b
        L9a:
            r1 = r8
        L9b:
            boolean r2 = r7.C(r10)
            r1 = r1 | r2
            boolean r2 = r7.C(r3)
            r1 = r1 | r2
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            if (r0 != r5) goto Laa
            goto Lab
        Laa:
            r9 = r8
        Lab:
            r0 = r1 | r9
            java.lang.Object r1 = r7.A()
            if (r0 != 0) goto Lb7
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto Lc4
        Lb7:
            com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1 r0 = new com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt$PageEventMetricsHandler$1$1
            r5 = 0
            r2 = r10
            r1 = r11
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r7.t(r0)
            r1 = r0
        Lc4:
            oi.p r1 = (p308oi.p) r1
            r7.Y(r8)
            p506z0.V.g(r12, r1, r7)
        Lcc:
            z0.S0 r12 = r7.a0()
            if (r12 == 0) goto Ldf
            Sb.T2 r0 = new Sb.T2
            r1 = r10
            r2 = r11
            r4 = r13
            r5 = r15
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12.f85921d = r0
        Ldf:
            return
    }

    private static final kotlin.Unit PageEventMetricsHandler$lambda$1(com.apple.mediaservices.amsuikit.pageview.PageViewState r7, p506z0.InterfaceC7000t0 r8, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r9, p308oi.l r10, int r11, int r12, p506z0.InterfaceC6988n r13, int r14) {
            r11 = r11 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r11)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r12
            r4 = r13
            PageEventMetricsHandler(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.PageViewState r0, p506z0.InterfaceC7000t0 r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, p308oi.l r3, int r4, int r5, p506z0.InterfaceC6988n r6, int r7) {
            kotlin.Unit r0 = PageEventMetricsHandler$lambda$1(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }
}
