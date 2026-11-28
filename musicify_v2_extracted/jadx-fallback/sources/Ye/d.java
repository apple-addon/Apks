package Ye;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d<V extends android.view.View> extends Ye.f<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ye.d.a f26954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.widget.OverScroller f26955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26959h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.view.VelocityTracker f26960j;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.coordinatorlayout.widget.CoordinatorLayout f26961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V f26962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Ye.d f26963c;

        public a(Ye.d r1, androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3) {
                r0 = this;
                r0.<init>()
                r0.f26963c = r1
                r0.f26961a = r2
                r0.f26962b = r3
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                V extends android.view.View r0 = r4.f26962b
                if (r0 == 0) goto L24
                Ye.d r1 = r4.f26963c
                android.widget.OverScroller r2 = r1.f26955d
                if (r2 == 0) goto L24
                boolean r2 = r2.computeScrollOffset()
                androidx.coordinatorlayout.widget.CoordinatorLayout r3 = r4.f26961a
                if (r2 == 0) goto L21
                android.widget.OverScroller r2 = r1.f26955d
                int r2 = r2.getCurrY()
                r1.F(r3, r0, r2)
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                r0.postOnAnimation(r4)
                return
            L21:
                r1.D(r3, r0)
            L24:
                return
        }
    }

    public d() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f26957f = r0
            r1.f26959h = r0
            return
    }

    public d(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = -1
            r0.f26957f = r1
            r0.f26959h = r1
            return
    }

    public boolean A(V r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public int B(V r1) {
            r0 = this;
            int r0 = r1.getHeight()
            int r0 = -r0
            return r0
    }

    public int C(V r1) {
            r0 = this;
            int r0 = r1.getHeight()
            return r0
    }

    public void D(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2) {
            r0 = this;
            return
    }

    public int E(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, int r3, int r4, int r5) {
            r0 = this;
            int r1 = r0.x()
            if (r4 == 0) goto L1c
            if (r1 < r4) goto L1c
            if (r1 > r5) goto L1c
            int r2 = Bd.c.f(r3, r4, r5)
            if (r1 == r2) goto L1c
            Ye.g r3 = r0.f26968a
            if (r3 == 0) goto L18
            r3.b(r2)
            goto L1a
        L18:
            r0.f26969b = r2
        L1a:
            int r1 = r1 - r2
            return r1
        L1c:
            r0 = 0
            return r0
    }

    public final void F(androidx.coordinatorlayout.widget.CoordinatorLayout r7, android.view.View r8, int r9) {
            r6 = this;
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 2147483647(0x7fffffff, float:NaN)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.E(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout r7, V r8, android.view.MotionEvent r9) {
            r6 = this;
            int r0 = r6.f26959h
            if (r0 >= 0) goto L12
            android.content.Context r0 = r7.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r6.f26959h = r0
        L12:
            int r0 = r9.getActionMasked()
            r1 = 2
            r2 = 1
            r3 = -1
            r4 = 0
            if (r0 != r1) goto L40
            boolean r0 = r6.f26956e
            if (r0 == 0) goto L40
            int r0 = r6.f26957f
            if (r0 != r3) goto L25
            goto L8e
        L25:
            int r0 = r9.findPointerIndex(r0)
            if (r0 != r3) goto L2c
            goto L8e
        L2c:
            float r0 = r9.getY(r0)
            int r0 = (int) r0
            int r1 = r6.f26958g
            int r1 = r0 - r1
            int r1 = java.lang.Math.abs(r1)
            int r5 = r6.f26959h
            if (r1 <= r5) goto L40
            r6.f26958g = r0
            return r2
        L40:
            int r0 = r9.getActionMasked()
            if (r0 != 0) goto L87
            r6.f26957f = r3
            float r0 = r9.getX()
            int r0 = (int) r0
            float r1 = r9.getY()
            int r1 = (int) r1
            boolean r3 = r6.A(r8)
            if (r3 == 0) goto L60
            boolean r7 = r7.l(r8, r0, r1)
            if (r7 == 0) goto L60
            r7 = r2
            goto L61
        L60:
            r7 = r4
        L61:
            r6.f26956e = r7
            if (r7 == 0) goto L87
            r6.f26958g = r1
            int r7 = r9.getPointerId(r4)
            r6.f26957f = r7
            android.view.VelocityTracker r7 = r6.f26960j
            if (r7 != 0) goto L77
            android.view.VelocityTracker r7 = android.view.VelocityTracker.obtain()
            r6.f26960j = r7
        L77:
            android.widget.OverScroller r7 = r6.f26955d
            if (r7 == 0) goto L87
            boolean r7 = r7.isFinished()
            if (r7 != 0) goto L87
            android.widget.OverScroller r6 = r6.f26955d
            r6.abortAnimation()
            return r2
        L87:
            android.view.VelocityTracker r6 = r6.f26960j
            if (r6 == 0) goto L8e
            r6.addMovement(r9)
        L8e:
            return r4
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean w(androidx.coordinatorlayout.widget.CoordinatorLayout r19, V r20, android.view.MotionEvent r21) {
            r18 = this;
            r0 = r18
            r2 = r20
            r6 = r21
            int r1 = r6.getActionMasked()
            r3 = 0
            r4 = -1
            r7 = 1
            r8 = 0
            if (r1 == r7) goto L5b
            r5 = 2
            if (r1 == r5) goto L34
            r2 = 3
            if (r1 == r2) goto Lc1
            r2 = 6
            if (r1 == r2) goto L1a
            goto L58
        L1a:
            int r1 = r6.getActionIndex()
            if (r1 != 0) goto L22
            r1 = r7
            goto L23
        L22:
            r1 = r8
        L23:
            int r2 = r6.getPointerId(r1)
            r0.f26957f = r2
            float r1 = r6.getY(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r2
            int r1 = (int) r1
            r0.f26958g = r1
            goto L58
        L34:
            int r1 = r0.f26957f
            int r1 = r6.findPointerIndex(r1)
            if (r1 != r4) goto L3e
            goto Ldd
        L3e:
            float r1 = r6.getY(r1)
            int r1 = (int) r1
            int r3 = r0.f26958g
            int r3 = r3 - r1
            r0.f26958g = r1
            int r4 = r0.B(r2)
            int r1 = r0.y()
            int r3 = r1 - r3
            r5 = 0
            r1 = r19
            r0.E(r1, r2, r3, r4, r5)
        L58:
            r1 = r8
            goto Lcf
        L5b:
            android.view.VelocityTracker r1 = r0.f26960j
            if (r1 == 0) goto Lc1
            r1.addMovement(r6)
            android.view.VelocityTracker r1 = r0.f26960j
            r5 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r5)
            android.view.VelocityTracker r1 = r0.f26960j
            int r5 = r0.f26957f
            float r1 = r1.getYVelocity(r5)
            int r5 = r0.C(r2)
            int r5 = -r5
            Ye.d$a r9 = r0.f26954c
            if (r9 == 0) goto L7f
            r2.removeCallbacks(r9)
            r0.f26954c = r3
        L7f:
            android.widget.OverScroller r9 = r0.f26955d
            if (r9 != 0) goto L8e
            android.widget.OverScroller r9 = new android.widget.OverScroller
            android.content.Context r10 = r2.getContext()
            r9.<init>(r10)
            r0.f26955d = r9
        L8e:
            android.widget.OverScroller r9 = r0.f26955d
            int r11 = r0.x()
            int r13 = java.lang.Math.round(r1)
            r15 = 0
            r17 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r16 = r5
            r9.fling(r10, r11, r12, r13, r14, r15, r16, r17)
            android.widget.OverScroller r1 = r0.f26955d
            boolean r1 = r1.computeScrollOffset()
            if (r1 == 0) goto Lba
            Ye.d$a r1 = new Ye.d$a
            r5 = r19
            r1.<init>(r0, r5, r2)
            r0.f26954c = r1
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            r2.postOnAnimation(r1)
            goto Lbf
        Lba:
            r5 = r19
            r18.D(r19, r20)
        Lbf:
            r1 = r7
            goto Lc2
        Lc1:
            r1 = r8
        Lc2:
            r0.f26956e = r8
            r0.f26957f = r4
            android.view.VelocityTracker r2 = r0.f26960j
            if (r2 == 0) goto Lcf
            r2.recycle()
            r0.f26960j = r3
        Lcf:
            android.view.VelocityTracker r2 = r0.f26960j
            if (r2 == 0) goto Ld6
            r2.addMovement(r6)
        Ld6:
            boolean r0 = r0.f26956e
            if (r0 != 0) goto Lde
            if (r1 == 0) goto Ldd
            goto Lde
        Ldd:
            return r8
        Lde:
            return r7
    }
}
