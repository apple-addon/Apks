package com.google.android.material.behavior;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class SwipeDismissBehavior<V extends android.view.View> extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H2.d f54315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.material.snackbar.f f54316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f54317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f54320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f54321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f54322h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.material.behavior.SwipeDismissBehavior.a f54323j;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends H2.d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f54324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f54325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.behavior.SwipeDismissBehavior f54326c;

        public a(com.google.android.material.behavior.SwipeDismissBehavior r1) {
                r0 = this;
                r0.<init>()
                r0.f54326c = r1
                r1 = -1
                r0.f54325b = r1
                return
        }

        @Override // H2.d.c
        public final int a(android.view.View r4, int r5) {
                r3 = this;
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                int r0 = r4.getLayoutDirection()
                r1 = 1
                if (r0 != r1) goto Lb
                r0 = r1
                goto Lc
            Lb:
                r0 = 0
            Lc:
                com.google.android.material.behavior.SwipeDismissBehavior r2 = r3.f54326c
                int r2 = r2.f54319e
                if (r2 != 0) goto L26
                if (r0 == 0) goto L1e
                int r0 = r3.f54324a
                int r4 = r4.getWidth()
                int r0 = r0 - r4
                int r3 = r3.f54324a
                goto L49
            L1e:
                int r0 = r3.f54324a
                int r3 = r4.getWidth()
            L24:
                int r3 = r3 + r0
                goto L49
            L26:
                if (r2 != r1) goto L3b
                if (r0 == 0) goto L31
                int r0 = r3.f54324a
                int r3 = r4.getWidth()
                goto L24
            L31:
                int r0 = r3.f54324a
                int r4 = r4.getWidth()
                int r0 = r0 - r4
                int r3 = r3.f54324a
                goto L49
            L3b:
                int r0 = r3.f54324a
                int r1 = r4.getWidth()
                int r0 = r0 - r1
                int r3 = r3.f54324a
                int r4 = r4.getWidth()
                int r3 = r3 + r4
            L49:
                int r4 = java.lang.Math.max(r0, r5)
                int r3 = java.lang.Math.min(r4, r3)
                return r3
        }

        @Override // H2.d.c
        public final int b(android.view.View r1, int r2) {
                r0 = this;
                int r0 = r1.getTop()
                return r0
        }

        @Override // H2.d.c
        public final int c(android.view.View r1) {
                r0 = this;
                int r0 = r1.getWidth()
                return r0
        }

        @Override // H2.d.c
        public final void g(android.view.View r1, int r2) {
                r0 = this;
                r0.f54325b = r2
                int r2 = r1.getLeft()
                r0.f54324a = r2
                android.view.ViewParent r1 = r1.getParent()
                if (r1 == 0) goto L19
                com.google.android.material.behavior.SwipeDismissBehavior r0 = r0.f54326c
                r2 = 1
                r0.f54318d = r2
                r1.requestDisallowInterceptTouchEvent(r2)
                r1 = 0
                r0.f54318d = r1
            L19:
                return
        }

        @Override // H2.d.c
        public final void h(int r2) {
                r1 = this;
                com.google.android.material.behavior.SwipeDismissBehavior r1 = r1.f54326c
                com.google.android.material.snackbar.f r1 = r1.f54316b
                if (r1 == 0) goto L24
                com.google.android.material.snackbar.BaseTransientBottomBar r1 = r1.f55081a
                if (r2 == 0) goto L1b
                r0 = 1
                if (r2 == r0) goto L11
                r0 = 2
                if (r2 == r0) goto L11
                goto L24
            L11:
                com.google.android.material.snackbar.h r2 = com.google.android.material.snackbar.h.b()
                com.google.android.material.snackbar.BaseTransientBottomBar$c r1 = r1.w
                r2.d(r1)
                return
            L1b:
                com.google.android.material.snackbar.h r2 = com.google.android.material.snackbar.h.b()
                com.google.android.material.snackbar.BaseTransientBottomBar$c r1 = r1.w
                r2.e(r1)
            L24:
                return
        }

        @Override // H2.d.c
        public final void i(android.view.View r4, int r5, int r6) {
                r3 = this;
                int r6 = r4.getWidth()
                float r6 = (float) r6
                com.google.android.material.behavior.SwipeDismissBehavior r0 = r3.f54326c
                float r1 = r0.f54321g
                float r6 = r6 * r1
                int r1 = r4.getWidth()
                float r1 = (float) r1
                float r0 = r0.f54322h
                float r1 = r1 * r0
                int r3 = r3.f54324a
                int r5 = r5 - r3
                int r3 = java.lang.Math.abs(r5)
                float r3 = (float) r3
                int r5 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                r0 = 1065353216(0x3f800000, float:1.0)
                if (r5 > 0) goto L24
                r4.setAlpha(r0)
                return
            L24:
                int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                r2 = 0
                if (r5 < 0) goto L2d
                r4.setAlpha(r2)
                return
            L2d:
                float r3 = r3 - r6
                float r1 = r1 - r6
                float r3 = r3 / r1
                float r3 = r0 - r3
                float r3 = java.lang.Math.max(r2, r3)
                float r3 = java.lang.Math.min(r3, r0)
                r4.setAlpha(r3)
                return
        }

        @Override // H2.d.c
        public final void j(android.view.View r9, float r10, float r11) {
                r8 = this;
                r11 = -1
                r8.f54325b = r11
                int r11 = r9.getWidth()
                r0 = 0
                int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                com.google.android.material.behavior.SwipeDismissBehavior r2 = r8.f54326c
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L39
                java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
                int r5 = r9.getLayoutDirection()
                if (r5 != r3) goto L1a
                r5 = r3
                goto L1b
            L1a:
                r5 = r4
            L1b:
                int r6 = r2.f54319e
                r7 = 2
                if (r6 != r7) goto L21
                goto L52
            L21:
                if (r6 != 0) goto L2d
                if (r5 == 0) goto L2a
                int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r1 >= 0) goto L66
                goto L52
            L2a:
                if (r1 <= 0) goto L66
                goto L52
            L2d:
                if (r6 != r3) goto L66
                if (r5 == 0) goto L34
                if (r1 <= 0) goto L66
                goto L52
            L34:
                int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r1 >= 0) goto L66
                goto L52
            L39:
                int r1 = r9.getLeft()
                int r5 = r8.f54324a
                int r1 = r1 - r5
                int r5 = r9.getWidth()
                float r5 = (float) r5
                float r6 = r2.f54320f
                float r5 = r5 * r6
                int r5 = java.lang.Math.round(r5)
                int r1 = java.lang.Math.abs(r1)
                if (r1 < r5) goto L66
            L52:
                int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
                if (r10 < 0) goto L61
                int r10 = r9.getLeft()
                int r0 = r8.f54324a
                if (r10 >= r0) goto L5f
                goto L61
            L5f:
                int r0 = r0 + r11
                goto L69
            L61:
                int r8 = r8.f54324a
                int r0 = r8 - r11
                goto L69
            L66:
                int r0 = r8.f54324a
                r3 = r4
            L69:
                H2.d r8 = r2.f54315a
                int r10 = r9.getTop()
                boolean r8 = r8.p(r0, r10)
                if (r8 == 0) goto L80
                com.google.android.material.behavior.SwipeDismissBehavior$b r8 = new com.google.android.material.behavior.SwipeDismissBehavior$b
                r8.<init>(r2, r9, r3)
                java.util.WeakHashMap<android.view.View, x2.Q> r10 = p468x2.E.f82782a
                r9.postOnAnimation(r8)
                return
            L80:
                if (r3 == 0) goto L89
                com.google.android.material.snackbar.f r8 = r2.f54316b
                if (r8 == 0) goto L89
                r8.a(r9)
            L89:
                return
        }

        @Override // H2.d.c
        public final boolean k(android.view.View r3, int r4) {
                r2 = this;
                int r0 = r2.f54325b
                r1 = -1
                if (r0 == r1) goto L7
                if (r0 != r4) goto L11
            L7:
                com.google.android.material.behavior.SwipeDismissBehavior r2 = r2.f54326c
                boolean r2 = r2.x(r3)
                if (r2 == 0) goto L11
                r2 = 1
                return r2
            L11:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.View f54327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f54328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.behavior.SwipeDismissBehavior f54329c;

        public b(com.google.android.material.behavior.SwipeDismissBehavior r1, android.view.View r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f54329c = r1
                r0.f54327a = r2
                r0.f54328b = r3
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r3 = this;
                com.google.android.material.behavior.SwipeDismissBehavior r0 = r3.f54329c
                H2.d r1 = r0.f54315a
                android.view.View r2 = r3.f54327a
                if (r1 == 0) goto L14
                boolean r1 = r1.g()
                if (r1 == 0) goto L14
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                r2.postOnAnimation(r3)
                return
            L14:
                boolean r3 = r3.f54328b
                if (r3 == 0) goto L1f
                com.google.android.material.snackbar.f r3 = r0.f54316b
                if (r3 == 0) goto L1f
                r3.a(r2)
            L1f:
                return
        }
    }

    public SwipeDismissBehavior() {
            r2 = this;
            r2.<init>()
            r0 = 2
            r2.f54319e = r0
            r0 = 1056964608(0x3f000000, float:0.5)
            r2.f54320f = r0
            r1 = 0
            r2.f54321g = r1
            r2.f54322h = r0
            com.google.android.material.behavior.SwipeDismissBehavior$a r0 = new com.google.android.material.behavior.SwipeDismissBehavior$a
            r0.<init>(r2)
            r2.f54323j = r0
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.MotionEvent r7) {
            r4 = this;
            boolean r0 = r4.f54317c
            int r1 = r7.getActionMasked()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L13
            if (r1 == r2) goto L10
            r6 = 3
            if (r1 == r6) goto L10
            goto L23
        L10:
            r4.f54317c = r3
            goto L23
        L13:
            float r0 = r7.getX()
            int r0 = (int) r0
            float r1 = r7.getY()
            int r1 = (int) r1
            boolean r0 = r5.l(r6, r0, r1)
            r4.f54317c = r0
        L23:
            if (r0 == 0) goto L43
            H2.d r6 = r4.f54315a
            if (r6 != 0) goto L36
            H2.d r6 = new H2.d
            android.content.Context r0 = r5.getContext()
            com.google.android.material.behavior.SwipeDismissBehavior$a r1 = r4.f54323j
            r6.<init>(r0, r5, r1)
            r4.f54315a = r6
        L36:
            boolean r5 = r4.f54318d
            if (r5 != 0) goto L43
            H2.d r4 = r4.f54315a
            boolean r4 = r4.q(r7)
            if (r4 == 0) goto L43
            return r2
        L43:
            return r3
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3, int r4) {
            r1 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            int r2 = r3.getImportantForAccessibility()
            r4 = 0
            if (r2 != 0) goto L25
            r2 = 1
            r3.setImportantForAccessibility(r2)
            r2 = 1048576(0x100000, float:1.469368E-39)
            p468x2.E.i(r3, r2)
            p468x2.E.f(r3, r4)
            boolean r2 = r1.x(r3)
            if (r2 == 0) goto L25
            y2.j$a r2 = y2.j.a.f84809n
            af.b r0 = new af.b
            r0.<init>(r1)
            p468x2.E.j(r3, r2, r0)
        L25:
            return r4
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.MotionEvent r3) {
            r0 = this;
            H2.d r1 = r0.f54315a
            if (r1 == 0) goto L16
            boolean r1 = r0.f54318d
            if (r1 == 0) goto Lf
            int r1 = r3.getActionMasked()
            r2 = 3
            if (r1 == r2) goto L14
        Lf:
            H2.d r0 = r0.f54315a
            r0.j(r3)
        L14:
            r0 = 1
            return r0
        L16:
            r0 = 0
            return r0
    }

    public boolean x(android.view.View r1) {
            r0 = this;
            r0 = 1
            return r0
    }
}
