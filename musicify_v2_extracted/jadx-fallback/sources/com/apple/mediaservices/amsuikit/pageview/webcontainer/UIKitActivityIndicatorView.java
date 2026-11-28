package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;", "<init>", "()V", "", "startAnimating", "stopAnimating", "Render", "(Lz0/n;I)V", "Lz0/t0;", "", "doAnimate", "Lz0/t0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitActivityIndicatorView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0<java.lang.Boolean> doAnimate;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView$Render$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public static /* synthetic */ kotlin.Unit a(java.lang.String r0, p447w1.L r1) {
                kotlin.Unit r0 = invoke$lambda$1$lambda$0(r0, r1)
                return r0
        }

        private static final kotlin.Unit invoke$lambda$1$lambda$0(java.lang.String r1, p447w1.L r2) {
                java.lang.String r0 = "$this$semantics"
                kotlin.jvm.internal.l.g(r2, r0)
                p447w1.H.h(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r0.invoke(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }

        public final void invoke(p506z0.InterfaceC6988n r15, int r16) {
                r14 = this;
                r0 = r16 & 3
                r1 = 2
                if (r0 != r1) goto L10
                boolean r0 = r15.j()
                if (r0 != 0) goto Lc
                goto L10
            Lc:
                r15.I()
                return
            L10:
                r0 = -1062139159(0xffffffffc0b10ae9, float:-5.532582)
                r15.P(r0)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r0 = r14.this$0
                z0.t0 r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView.access$getDoAnimate$p(r0)
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                r11 = 0
                if (r0 == 0) goto Ld2
                int r0 = com.apple.applemediaservices.amsuikit.R.string.loading
                java.lang.String r0 = O1.q.s(r15, r0)
                O0.e r2 = O0.c.a.f14343e
                O0.i$a r3 = O0.i.a.f14365a
                r4 = 5004770(0x4c5de2, float:7.013177E-39)
                r15.P(r4)
                boolean r4 = r15.O(r0)
                java.lang.Object r5 = r15.A()
                if (r4 != 0) goto L47
                z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
                if (r5 != r4) goto L50
            L47:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.h r5 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.h
                r4 = 0
                r5.<init>(r0, r4)
                r15.t(r5)
            L50:
                oi.l r5 = (p308oi.l) r5
                r15.J()
                O0.i r0 = p447w1.v.b(r3, r11, r5)
                m1.a0 r2 = S.C2076l.d(r2, r11)
                long r4 = r15.m()
                int r4 = java.lang.Long.hashCode(r4)
                z0.J0 r5 = r15.q()
                O0.i r0 = O0.h.c(r0, r15)
                o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
                r6.getClass()
                o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r7 = r15.k()
                if (r7 == 0) goto Lcd
                r15.G()
                boolean r7 = r15.g()
                if (r7 == 0) goto L87
                r15.H(r6)
                goto L8a
            L87:
                r15.r()
            L8a:
                o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r2, r6, r15)
                o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r5, r2, r15)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
                o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r15, r2, r4)
                o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r15, r2)
                o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r0, r2, r15)
                r0 = 24
                float r0 = (float) r0
                O0.i r0 = S.C2062f1.n(r3, r0)
                com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme r2 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme.INSTANCE
                r3 = 6
                com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r2 = r2.getColorScheme(r15, r3)
                long r2 = r2.m458getTintColor0d7_KjU()
                float r1 = (float) r1
                r6 = 0
                r7 = 0
                r4 = 0
                r9 = 390(0x186, float:5.47E-43)
                r10 = 56
                r12 = r2
                r3 = r1
                r1 = r12
                r8 = r15
                p446w0.C6522w3.a(r0, r1, r3, r4, r6, r7, r8, r9, r10)
                r15.u()
                goto Ld2
            Lcd:
                Nj.K.g()
                r14 = 0
                throw r14
            Ld2:
                r15.J()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r14 = r14.this$0
                r14.RenderSubViews(r15, r11)
                return
        }
    }

    public UIKitActivityIndicatorView() {
            r6 = this;
            r2 = 0
            r3 = 0
            r1 = 0
            r4 = 7
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            z0.C0 r6 = C4.f.h(r6)
            r0.doAnimate = r6
            return
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$getDoAnimate$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r0) {
            z0.t0<java.lang.Boolean> r0 = r0.doAnimate
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r10, int r11) {
            r9 = this;
            r0 = 561247519(0x2173f51f, float:8.265602E-19)
            r10.P(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView$Render$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView$Render$1
            r0.<init>(r9)
            r1 = 1920680330(0x727b418a, float:4.976638E30)
            r2 = 1
            H0.h r5 = H0.i.c(r1, r2, r0, r10)
            int r11 = r11 << 6
            r11 = r11 & 896(0x380, float:1.256E-42)
            r7 = r11 | 48
            r8 = 1
            r4 = 0
            r3 = r9
            r6 = r10
            r3.RenderFrame(r4, r5, r6, r7, r8)
            r6.J()
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView
    public void startAnimating() {
            r1 = this;
            z0.t0<java.lang.Boolean> r1 = r1.doAnimate
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView
    public void stopAnimating() {
            r1 = this;
            z0.t0<java.lang.Boolean> r1 = r1.doAnimate
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            return
    }
}
