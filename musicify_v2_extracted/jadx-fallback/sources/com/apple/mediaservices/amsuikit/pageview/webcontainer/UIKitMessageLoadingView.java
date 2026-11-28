package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R$\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;", "<init>", "()V", "", "startAnimating", "stopAnimating", "Render", "(Lz0/n;I)V", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;", "activityIndicatorView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;", "Lz0/t0;", "", "doAnimate", "Lz0/t0;", "", "_message", "value", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "message", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitMessageLoadingView extends com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView implements com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView {
    public static final int $stable = 8;
    private final p506z0.InterfaceC7000t0<java.lang.String> _message;
    private final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView activityIndicatorView;
    private final p506z0.InterfaceC7000t0<java.lang.Boolean> doAnimate;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView$Render$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView r1) {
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

        public final void invoke(p506z0.InterfaceC6988n r27, int r28) {
                r26 = this;
                r0 = r26
                r1 = r27
                r2 = r28 & 3
                r3 = 2
                if (r2 != r3) goto L14
                boolean r2 = r1.j()
                if (r2 != 0) goto L10
                goto L14
            L10:
                r1.I()
                return
            L14:
                r2 = 596755399(0x2391c3c7, float:1.5803846E-17)
                r1.P(r2)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView r2 = r0.this$0
                z0.t0 r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView.access$getDoAnimate$p(r2)
                java.lang.Object r2 = r2.getValue()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                r3 = 0
                if (r2 == 0) goto L116
                int r2 = com.apple.applemediaservices.amsuikit.R.string.loading
                java.lang.String r2 = O1.q.s(r1, r2)
                O0.e$a r4 = O0.c.a.f14351n
                S.e$c r5 = S.C2057e.f18735e
                O0.i$a r6 = O0.i.a.f14365a
                r7 = 5004770(0x4c5de2, float:7.013177E-39)
                r1.P(r7)
                boolean r7 = r1.O(r2)
                java.lang.Object r8 = r1.A()
                if (r7 != 0) goto L4d
                z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
                if (r8 != r7) goto L55
            L4d:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.x r8 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.x
                r8.<init>(r2)
                r1.t(r8)
            L55:
                oi.l r8 = (p308oi.l) r8
                r1.J()
                O0.i r2 = p447w1.v.b(r6, r3, r8)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView r6 = r0.this$0
                r7 = 54
                S.z r4 = S.C2099x.a(r5, r4, r1, r7)
                long r7 = r1.m()
                int r5 = java.lang.Long.hashCode(r7)
                z0.J0 r7 = r1.q()
                O0.i r2 = O0.h.c(r2, r1)
                o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
                r8.getClass()
                o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r9 = r1.k()
                if (r9 == 0) goto L111
                r1.G()
                boolean r9 = r1.g()
                if (r9 == 0) goto L90
                r1.H(r8)
                goto L93
            L90:
                r1.r()
            L93:
                o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r4, r8, r1)
                o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r7, r4, r1)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
                o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r1, r4, r5)
                o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r1, r4)
                o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r2, r4, r1)
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView.access$getActivityIndicatorView$p(r6)
                r2.Render(r1, r3)
                z0.t0 r2 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView.access$get_message$p(r6)
                java.lang.Object r2 = r2.getValue()
                java.lang.String r2 = (java.lang.String) r2
                r4 = 1089579039(0x40f1a81f, float:7.5517726)
                r1.P(r4)
                int r4 = r2.length()
                if (r4 <= 0) goto L10a
                r21 = 0
                r23 = 0
                r1 = r2
                r2 = 0
                r5 = r3
                r3 = 0
                r7 = r5
                r5 = 0
                r8 = r7
                r7 = 0
                r9 = r8
                r8 = 0
                r10 = r9
                r9 = 0
                r12 = r10
                r10 = 0
                r13 = r12
                r12 = 0
                r14 = r13
                r13 = 0
                r16 = r14
                r14 = 0
                r17 = r16
                r16 = 0
                r18 = r17
                r17 = 0
                r19 = r18
                r18 = 0
                r20 = r19
                r19 = 0
                r22 = r20
                r20 = 0
                r24 = 0
                r25 = 262142(0x3fffe, float:3.67339E-40)
                r22 = r27
                p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
                r1 = r22
            L10a:
                r1.J()
                r1.u()
                goto L116
            L111:
                Nj.K.g()
                r0 = 0
                throw r0
            L116:
                r1.J()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView r0 = r0.this$0
                r5 = 0
                r0.RenderSubViews(r1, r5)
                return
        }
    }

    public UIKitMessageLoadingView() {
            r6 = this;
            r2 = 0
            r3 = 0
            r1 = 0
            r4 = 7
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r6 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView
            r6.<init>()
            r0.activityIndicatorView = r6
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            z0.C0 r6 = C4.f.h(r6)
            r0.doAnimate = r6
            java.lang.String r6 = ""
            z0.C0 r6 = C4.f.h(r6)
            r0._message = r6
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView access$getActivityIndicatorView$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView r0) {
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r0 = r0.activityIndicatorView
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$getDoAnimate$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView r0) {
            z0.t0<java.lang.Boolean> r0 = r0.doAnimate
            return r0
    }

    public static final /* synthetic */ p506z0.InterfaceC7000t0 access$get_message$p(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView r0) {
            z0.t0<java.lang.String> r0 = r0._message
            return r0
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(p506z0.InterfaceC6988n r10, int r11) {
            r9 = this;
            r0 = 470193421(0x1c06950d, float:4.4529524E-22)
            r10.P(r0)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView$Render$1 r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView$Render$1
            r0.<init>(r9)
            r1 = -437367368(0xffffffffe5ee4db8, float:-1.4066961E23)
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

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public java.lang.String getMessage() {
            r0 = this;
            z0.t0<java.lang.String> r0 = r0._message
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public void setMessage(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            z0.t0<java.lang.String> r1 = r1._message
            r1.setValue(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public void startAnimating() {
            r2 = this;
            z0.t0<java.lang.Boolean> r0 = r2.doAnimate
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r2 = r2.activityIndicatorView
            r2.startAnimating()
            return
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public void stopAnimating() {
            r2 = this;
            z0.t0<java.lang.Boolean> r0 = r2.doAnimate
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView r2 = r2.activityIndicatorView
            r2.stopAnimating()
            return
    }
}
