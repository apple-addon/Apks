package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011R*\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0014@RX\u0094\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/platform/ComposeView;", "Lp1/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "Lkotlin/Function0;", "", "content", "setContent", "(Loi/p;)V", "", "value", "l", "Z", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "getShouldCreateCompositionOnAttachedToWindow$annotations", "()V", "shouldCreateCompositionOnAttachedToWindow", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ComposeView extends p312p1.AbstractC5643a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f29989k;
    public boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.ComposeView f29990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f29991b;

        public a(androidx.compose.ui.platform.ComposeView r1, int r2) {
                r0 = this;
                r0.f29990a = r1
                r0.f29991b = r2
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                r2.intValue()
                int r2 = r0.f29991b
                r2 = r2 | 1
                int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
                androidx.compose.ui.platform.ComposeView r0 = r0.f29990a
                r0.a(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public ComposeView(android.content.Context r4) {
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public ComposeView(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public ComposeView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.f29989k = r1
            return
    }

    public /* synthetic */ ComposeView(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
            return
    }

    @Override // p312p1.AbstractC5643a
    public final void a(p506z0.InterfaceC6988n r6, int r7) {
            r5 = this;
            r0 = 420213850(0x190bf45a, float:7.235478E-24)
            z0.q r6 = r6.i(r0)
            boolean r0 = r6.C(r5)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r7
            r2 = r0 & 3
            r3 = 0
            r4 = 1
            if (r2 == r1) goto L1a
            r1 = r4
            goto L1b
        L1a:
            r1 = r3
        L1b:
            r0 = r0 & r4
            boolean r0 = r6.s(r0, r1)
            if (r0 == 0) goto L44
            z0.C0 r0 = r5.f29989k
            java.lang.Object r0 = r0.getValue()
            oi.p r0 = (p308oi.p) r0
            if (r0 != 0) goto L36
            r0 = -1238823553(0xffffffffb6290d7f, float:-2.5190818E-6)
            r6.P(r0)
        L32:
            r6.Y(r3)
            goto L47
        L36:
            r1 = 98585282(0x5e04ac2, float:2.109232E-35)
            r6.P(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0.invoke(r6, r1)
            goto L32
        L44:
            r6.I()
        L47:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L54
            androidx.compose.ui.platform.ComposeView$a r0 = new androidx.compose.ui.platform.ComposeView$a
            r0.<init>(r5, r7)
            r6.f85921d = r0
        L54:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public java.lang.CharSequence getAccessibilityClassName() {
            r0 = this;
            java.lang.String r0 = "androidx.compose.ui.platform.ComposeView"
            return r0
    }

    @Override // p312p1.AbstractC5643a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
            r0 = this;
            boolean r0 = r0.l
            return r0
    }

    public final void setContent(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2) {
            r1 = this;
            r0 = 1
            r1.l = r0
            z0.C0 r0 = r1.f29989k
            r0.setValue(r2)
            boolean r2 = r1.isAttachedToWindow()
            if (r2 == 0) goto L11
            r1.c()
        L11:
            return
    }
}
