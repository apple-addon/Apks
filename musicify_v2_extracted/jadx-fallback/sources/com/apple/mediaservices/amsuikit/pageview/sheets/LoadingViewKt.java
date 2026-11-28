package com.apple.mediaservices.amsuikit.pageview.sheets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LO0/i;", "modifier", "", "LoadingView", "(LO0/i;Lz0/n;II)V", "LoadingViewPreview", "(Lz0/n;I)V", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LoadingViewKt {
    public static final void LoadingView(O0.i r12, p506z0.InterfaceC6988n r13, int r14, int r15) {
            r0 = 2073539247(0x7b97b2af, float:1.5753219E36)
            z0.q r9 = r13.i(r0)
            r13 = r15 & 1
            r0 = 2
            if (r13 == 0) goto Lf
            r1 = r14 | 6
            goto L1f
        Lf:
            r1 = r14 & 6
            if (r1 != 0) goto L1e
            boolean r1 = r9.O(r12)
            if (r1 == 0) goto L1b
            r1 = 4
            goto L1c
        L1b:
            r1 = r0
        L1c:
            r1 = r1 | r14
            goto L1f
        L1e:
            r1 = r14
        L1f:
            r1 = r1 & 3
            if (r1 != r0) goto L2e
            boolean r0 = r9.j()
            if (r0 != 0) goto L2a
            goto L2e
        L2a:
            r9.I()
            goto L91
        L2e:
            if (r13 == 0) goto L32
            O0.i$a r12 = O0.i.a.f14365a
        L32:
            O0.e r13 = O0.c.a.f14343e
            java.lang.String r0 = "loading-view"
            O0.i r0 = p312p1.C5651c1.a(r12, r0)
            r1 = 0
            m1.a0 r13 = S.C2076l.d(r13, r1)
            long r1 = r9.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r9.T()
            O0.i r0 = O0.h.c(r0, r9)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r4 = r9.f86139S
            if (r4 == 0) goto L5f
            r9.H(r3)
            goto L62
        L5f:
            r9.r()
        L62:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r3, r9)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r13, r9)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r13, r1)
            o1.g$a$a r13 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r13)
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r13, r9)
            r7 = 0
            r8 = 0
            r1 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r10 = 0
            r11 = 63
            p446w0.C6522w3.a(r1, r2, r4, r5, r7, r8, r9, r10, r11)
            r13 = 1
            r9.Y(r13)
        L91:
            z0.S0 r13 = r9.a0()
            if (r13 == 0) goto L9e
            com.apple.mediaservices.amsuikit.pageview.sheets.j r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.j
            r0.<init>(r14, r15, r12)
            r13.f85921d = r0
        L9e:
            return
    }

    private static final kotlin.Unit LoadingView$lambda$1(O0.i r0, int r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            r1 = r1 | 1
            int r1 = com.apple.android.music.library3.librarypin.o.m(r1)
            LoadingView(r0, r3, r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final void LoadingViewPreview(p506z0.InterfaceC6988n r14, int r15) {
            r0 = 214356374(0xcc6d196, float:3.063287E-31)
            z0.q r11 = r14.i(r0)
            if (r15 != 0) goto L14
            boolean r14 = r11.j()
            if (r14 != 0) goto L10
            goto L14
        L10:
            r11.I()
            goto L32
        L14:
            O0.i$a r14 = O0.i.a.f14365a
            r0 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r14, r0)
            com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$LoadingViewKt r14 = com.apple.mediaservices.amsuikit.pageview.sheets.ComposableSingletons$LoadingViewKt.INSTANCE
            oi.p r10 = r14.m377getLambda$448083407$AMSUIKit_release()
            r8 = 0
            r9 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r12 = 12582918(0xc00006, float:1.7632424E-38)
            r13 = 126(0x7e, float:1.77E-43)
            p446w0.C6455m5.a(r1, r2, r3, r5, r7, r8, r9, r10, r11, r12, r13)
        L32:
            z0.S0 r14 = r11.a0()
            if (r14 == 0) goto L40
            com.apple.mediaservices.amsuikit.pageview.sheets.k r0 = new com.apple.mediaservices.amsuikit.pageview.sheets.k
            r1 = 0
            r0.<init>(r15, r1)
            r14.f85921d = r0
        L40:
            return
    }

    private static final kotlin.Unit LoadingViewPreview$lambda$2(int r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = r0 | 1
            int r0 = com.apple.android.music.library3.librarypin.o.m(r0)
            LoadingViewPreview(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static /* synthetic */ kotlin.Unit a(int r0, p506z0.InterfaceC6988n r1, int r2) {
            kotlin.Unit r0 = LoadingViewPreview$lambda$2(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(O0.i r0, int r1, int r2, p506z0.InterfaceC6988n r3, int r4) {
            kotlin.Unit r0 = LoadingView$lambda$1(r0, r1, r2, r3, r4)
            return r0
    }
}
