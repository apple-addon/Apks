package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"ViewConstructor"})
public final class l extends android.view.ViewGroup {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f77319g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.view.ViewGroup f77320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.View f77321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.View f77322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f77323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.Matrix f77324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v5.l.a f77325f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p433v5.l f77326a;

        public a(p433v5.l r1) {
                r0 = this;
                r0.<init>()
                r0.f77326a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
                r2 = this;
                v5.l r2 = r2.f77326a
                r2.postInvalidateOnAnimation()
                android.view.ViewGroup r0 = r2.f77320a
                if (r0 == 0) goto L1a
                android.view.View r1 = r2.f77321b
                if (r1 == 0) goto L1a
                r0.endViewTransition(r1)
                android.view.ViewGroup r0 = r2.f77320a
                r0.postInvalidateOnAnimation()
                r0 = 0
                r2.f77320a = r0
                r2.f77321b = r0
            L1a:
                r2 = 1
                return r2
        }
    }

    public l(android.view.View r2) {
            r1 = this;
            android.content.Context r0 = r2.getContext()
            r1.<init>(r0)
            v5.l$a r0 = new v5.l$a
            r0.<init>(r1)
            r1.f77325f = r0
            r1.f77322c = r2
            r2 = 0
            r1.setWillNotDraw(r2)
            r1.setClipChildren(r2)
            r2 = 2
            r0 = 0
            r1.setLayerType(r2, r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            r0 = 2131362832(0x7f0a0410, float:1.8345456E38)
            android.view.View r1 = r2.f77322c
            r1.setTag(r0, r2)
            android.view.ViewTreeObserver r0 = r1.getViewTreeObserver()
            v5.l$a r2 = r2.f77325f
            r0.addOnPreDrawListener(r2)
            v5.x$a r2 = p433v5.x.f77392a
            r2 = 4
            r1.setTransitionVisibility(r2)
            android.view.ViewParent r2 = r1.getParent()
            if (r2 == 0) goto L29
            android.view.ViewParent r2 = r1.getParent()
            android.view.View r2 = (android.view.View) r2
            r2.invalidate()
        L29:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r3 = this;
            android.view.View r0 = r3.f77322c
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            v5.l$a r2 = r3.f77325f
            r1.removeOnPreDrawListener(r2)
            v5.x$a r1 = p433v5.x.f77392a
            r1 = 0
            r0.setTransitionVisibility(r1)
            r1 = 2131362832(0x7f0a0410, float:1.8345456E38)
            r2 = 0
            r0.setTag(r1, r2)
            android.view.ViewParent r1 = r0.getParent()
            if (r1 == 0) goto L27
            android.view.ViewParent r0 = r0.getParent()
            android.view.View r0 = (android.view.View) r0
            r0.invalidate()
        L27:
            super.onDetachedFromWindow()
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r4) {
            r3 = this;
            r4.enableZ()
            android.graphics.Matrix r0 = r3.f77324e
            r4.setMatrix(r0)
            v5.x$a r0 = p433v5.x.f77392a
            android.view.View r0 = r3.f77322c
            r1 = 0
            r0.setTransitionVisibility(r1)
            r0.invalidate()
            r1 = 4
            r0.setTransitionVisibility(r1)
            long r1 = r3.getDrawingTime()
            r3.drawChild(r4, r0, r1)
            r4.disableZ()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void setVisibility(int r3) {
            r2 = this;
            super.setVisibility(r3)
            r0 = 2131362832(0x7f0a0410, float:1.8345456E38)
            android.view.View r1 = r2.f77322c
            java.lang.Object r0 = r1.getTag(r0)
            v5.l r0 = (p433v5.l) r0
            if (r0 != r2) goto L1a
            if (r3 != 0) goto L14
            r2 = 4
            goto L15
        L14:
            r2 = 0
        L15:
            v5.x$a r3 = p433v5.x.f77392a
            r1.setTransitionVisibility(r2)
        L1a:
            return
    }
}
