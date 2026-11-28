package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p433v5.p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final java.lang.String[] f77255e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final v5.c.a f77256f0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final v5.c.b f77257g0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final p433v5.c.C0850c f77258h0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final v5.c.d f77259i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final v5.c.e f77260j0 = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.util.Property<v5.c.h, android.graphics.PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ android.graphics.PointF get(v5.c.h r1) {
                r0 = this;
                v5.c$h r1 = (v5.c.h) r1
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(v5.c.h r4, android.graphics.PointF r5) {
                r3 = this;
                v5.c$h r4 = (v5.c.h) r4
                android.graphics.PointF r5 = (android.graphics.PointF) r5
                r4.getClass()
                float r3 = r5.x
                int r3 = java.lang.Math.round(r3)
                r4.f77263a = r3
                float r3 = r5.y
                int r3 = java.lang.Math.round(r3)
                r4.f77264b = r3
                int r5 = r4.f77268f
                int r5 = r5 + 1
                r4.f77268f = r5
                int r0 = r4.f77269g
                if (r5 != r0) goto L33
                int r5 = r4.f77263a
                int r0 = r4.f77265c
                int r1 = r4.f77266d
                v5.x$a r2 = p433v5.x.f77392a
                android.view.View r2 = r4.f77267e
                r2.setLeftTopRightBottom(r5, r3, r0, r1)
                r3 = 0
                r4.f77268f = r3
                r4.f77269g = r3
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.util.Property<v5.c.h, android.graphics.PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ android.graphics.PointF get(v5.c.h r1) {
                r0 = this;
                v5.c$h r1 = (v5.c.h) r1
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(v5.c.h r4, android.graphics.PointF r5) {
                r3 = this;
                v5.c$h r4 = (v5.c.h) r4
                android.graphics.PointF r5 = (android.graphics.PointF) r5
                r4.getClass()
                float r3 = r5.x
                int r3 = java.lang.Math.round(r3)
                r4.f77265c = r3
                float r3 = r5.y
                int r3 = java.lang.Math.round(r3)
                r4.f77266d = r3
                int r5 = r4.f77269g
                int r5 = r5 + 1
                r4.f77269g = r5
                int r0 = r4.f77268f
                if (r0 != r5) goto L33
                int r5 = r4.f77263a
                int r0 = r4.f77264b
                int r1 = r4.f77265c
                v5.x$a r2 = p433v5.x.f77392a
                android.view.View r2 = r4.f77267e
                r2.setLeftTopRightBottom(r5, r0, r1, r3)
                r3 = 0
                r4.f77268f = r3
                r4.f77269g = r3
            L33:
                return
        }
    }

    /* JADX INFO: renamed from: v5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0850c extends android.util.Property<android.view.View, android.graphics.PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ android.graphics.PointF get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r4, android.graphics.PointF r5) {
                r3 = this;
                android.view.View r4 = (android.view.View) r4
                android.graphics.PointF r5 = (android.graphics.PointF) r5
                int r3 = r4.getLeft()
                int r0 = r4.getTop()
                float r1 = r5.x
                int r1 = java.lang.Math.round(r1)
                float r5 = r5.y
                int r5 = java.lang.Math.round(r5)
                v5.x$a r2 = p433v5.x.f77392a
                r4.setLeftTopRightBottom(r3, r0, r1, r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends android.util.Property<android.view.View, android.graphics.PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ android.graphics.PointF get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r4, android.graphics.PointF r5) {
                r3 = this;
                android.view.View r4 = (android.view.View) r4
                android.graphics.PointF r5 = (android.graphics.PointF) r5
                float r3 = r5.x
                int r3 = java.lang.Math.round(r3)
                float r5 = r5.y
                int r5 = java.lang.Math.round(r5)
                int r0 = r4.getRight()
                int r1 = r4.getBottom()
                v5.x$a r2 = p433v5.x.f77392a
                r4.setLeftTopRightBottom(r3, r5, r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends android.util.Property<android.view.View, android.graphics.PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ android.graphics.PointF get(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(android.view.View r4, android.graphics.PointF r5) {
                r3 = this;
                android.view.View r4 = (android.view.View) r4
                android.graphics.PointF r5 = (android.graphics.PointF) r5
                float r3 = r5.x
                int r3 = java.lang.Math.round(r3)
                float r5 = r5.y
                int r5 = java.lang.Math.round(r5)
                int r0 = r4.getWidth()
                int r0 = r0 + r3
                int r1 = r4.getHeight()
                int r1 = r1 + r5
                v5.x$a r2 = p433v5.x.f77392a
                r4.setLeftTopRightBottom(r3, r5, r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends android.animation.AnimatorListenerAdapter {
        private final v5.c.h mViewBounds;

        public f(v5.c.h r1) {
                r0 = this;
                r0.<init>()
                r0.mViewBounds = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends p433v5.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f77261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.ViewGroup f77262b;

        public g(android.view.ViewGroup r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f77261a = r0
                r1.f77262b = r2
                return
        }

        @Override // p433v5.s, v5.p.d
        public final void a() {
                r1 = this;
                android.view.ViewGroup r1 = r1.f77262b
                r0 = 0
                r1.suppressLayout(r0)
                return
        }

        @Override // p433v5.s, v5.p.d
        public final void c(p433v5.p r2) {
                r1 = this;
                android.view.ViewGroup r2 = r1.f77262b
                r0 = 0
                r2.suppressLayout(r0)
                r2 = 1
                r1.f77261a = r2
                return
        }

        @Override // p433v5.s, v5.p.d
        public final void d() {
                r1 = this;
                android.view.ViewGroup r1 = r1.f77262b
                r0 = 1
                r1.suppressLayout(r0)
                return
        }

        @Override // v5.p.d
        public final void e(p433v5.p r3) {
                r2 = this;
                boolean r0 = r2.f77261a
                if (r0 != 0) goto La
                android.view.ViewGroup r0 = r2.f77262b
                r1 = 0
                r0.suppressLayout(r1)
            La:
                r3.y(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f77263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f77264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f77265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f77266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.view.View f77267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f77268f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f77269g;

        public h(android.view.View r1) {
                r0 = this;
                r0.<init>()
                r0.f77267e = r1
                return
        }
    }

    static {
            java.lang.String r0 = "android:changeBounds:clip"
            java.lang.String r1 = "android:changeBounds:parent"
            java.lang.String r2 = "android:changeBounds:bounds"
            java.lang.String r3 = "android:changeBounds:windowX"
            java.lang.String r4 = "android:changeBounds:windowY"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1, r3, r4}
            p433v5.c.f77255e0 = r0
            v5.c$a r0 = new v5.c$a
            java.lang.Class<android.graphics.PointF> r1 = android.graphics.PointF.class
            java.lang.String r2 = "topLeft"
            r0.<init>(r1, r2)
            p433v5.c.f77256f0 = r0
            v5.c$b r0 = new v5.c$b
            java.lang.String r3 = "bottomRight"
            r0.<init>(r1, r3)
            p433v5.c.f77257g0 = r0
            v5.c$c r0 = new v5.c$c
            r0.<init>(r1, r3)
            p433v5.c.f77258h0 = r0
            v5.c$d r0 = new v5.c$d
            r0.<init>(r1, r2)
            p433v5.c.f77259i0 = r0
            v5.c$e r0 = new v5.c$e
            java.lang.String r2 = "position"
            r0.<init>(r1, r2)
            p433v5.c.f77260j0 = r0
            return
    }

    public static void K(p433v5.v r6) {
            android.view.View r0 = r6.f77386b
            boolean r1 = r0.isLaidOut()
            if (r1 != 0) goto L16
            int r1 = r0.getWidth()
            if (r1 != 0) goto L16
            int r1 = r0.getHeight()
            if (r1 == 0) goto L15
            goto L16
        L15:
            return
        L16:
            java.util.HashMap r1 = r6.f77385a
            android.graphics.Rect r2 = new android.graphics.Rect
            int r3 = r0.getLeft()
            int r4 = r0.getTop()
            int r5 = r0.getRight()
            int r0 = r0.getBottom()
            r2.<init>(r3, r4, r5, r0)
            java.lang.String r0 = "android:changeBounds:bounds"
            r1.put(r0, r2)
            android.view.View r6 = r6.f77386b
            android.view.ViewParent r6 = r6.getParent()
            java.lang.String r0 = "android:changeBounds:parent"
            r1.put(r0, r6)
            return
    }

    @Override // p433v5.p
    public final void e(p433v5.v r1) {
            r0 = this;
            K(r1)
            return
    }

    @Override // p433v5.p
    public final void h(p433v5.v r1) {
            r0 = this;
            K(r1)
            return
    }

    @Override // p433v5.p
    public final android.animation.Animator l(android.view.ViewGroup r20, p433v5.v r21, p433v5.v r22) {
            r19 = this;
            r1 = r21
            r2 = r22
            if (r1 == 0) goto L8
            if (r2 != 0) goto Lc
        L8:
            r17 = 0
            goto L133
        Lc:
            java.util.HashMap r1 = r1.f77385a
            java.util.HashMap r7 = r2.f77385a
            java.lang.String r8 = "android:changeBounds:parent"
            java.lang.Object r9 = r1.get(r8)
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            java.lang.Object r8 = r7.get(r8)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            if (r9 == 0) goto L8
            if (r8 != 0) goto L23
            goto L8
        L23:
            java.lang.String r8 = "android:changeBounds:bounds"
            java.lang.Object r9 = r1.get(r8)
            android.graphics.Rect r9 = (android.graphics.Rect) r9
            java.lang.Object r8 = r7.get(r8)
            android.graphics.Rect r8 = (android.graphics.Rect) r8
            int r10 = r9.left
            int r11 = r8.left
            int r12 = r9.top
            int r13 = r8.top
            int r14 = r9.right
            int r15 = r8.right
            int r9 = r9.bottom
            int r8 = r8.bottom
            r20 = 0
            int r4 = r14 - r10
            r16 = 1
            int r5 = r9 - r12
            int r6 = r15 - r11
            int r3 = r8 - r13
            java.lang.String r0 = "android:changeBounds:clip"
            java.lang.Object r1 = r1.get(r0)
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.lang.Object r0 = r7.get(r0)
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            if (r4 == 0) goto L5f
            if (r5 != 0) goto L63
        L5f:
            if (r6 == 0) goto L74
            if (r3 == 0) goto L74
        L63:
            if (r10 != r11) goto L6b
            if (r12 == r13) goto L68
            goto L6b
        L68:
            r7 = r20
            goto L6d
        L6b:
            r7 = r16
        L6d:
            if (r14 != r15) goto L71
            if (r9 == r8) goto L76
        L71:
            int r7 = r7 + 1
            goto L76
        L74:
            r7 = r20
        L76:
            if (r1 == 0) goto L7e
            boolean r18 = r1.equals(r0)
            if (r18 == 0) goto L82
        L7e:
            if (r1 != 0) goto L84
            if (r0 == 0) goto L84
        L82:
            int r7 = r7 + 1
        L84:
            if (r7 <= 0) goto L8
            v5.x$a r0 = p433v5.x.f77392a
            android.view.View r0 = r2.f77386b
            r0.setLeftTopRightBottom(r10, r12, r14, r9)
            r1 = 2
            if (r7 != r1) goto Le9
            if (r4 != r6) goto La8
            if (r5 != r3) goto La8
            r1 = r19
            v5.p$a r2 = r1.f77343Z
            float r3 = (float) r10
            float r4 = (float) r12
            float r5 = (float) r11
            float r6 = (float) r13
            android.graphics.Path r2 = r2.d(r3, r4, r5, r6)
            v5.c$e r3 = p433v5.c.f77260j0
            r4 = 0
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofObject(r0, r3, r4, r2)
            goto L113
        La8:
            r1 = r19
            v5.c$h r2 = new v5.c$h
            r2.<init>(r0)
            v5.p$a r3 = r1.f77343Z
            float r4 = (float) r10
            float r5 = (float) r12
            float r6 = (float) r11
            float r7 = (float) r13
            android.graphics.Path r3 = r3.d(r4, r5, r6, r7)
            v5.c$a r4 = p433v5.c.f77256f0
            r5 = 0
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofObject(r2, r4, r5, r3)
            v5.p$a r4 = r1.f77343Z
            float r6 = (float) r14
            float r7 = (float) r9
            float r9 = (float) r15
            float r8 = (float) r8
            android.graphics.Path r4 = r4.d(r6, r7, r9, r8)
            v5.c$b r6 = p433v5.c.f77257g0
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofObject(r2, r6, r5, r4)
            android.animation.AnimatorSet r5 = new android.animation.AnimatorSet
            r5.<init>()
            r6 = 2
            android.animation.Animator[] r6 = new android.animation.Animator[r6]
            r6[r20] = r3
            r6[r16] = r4
            r5.playTogether(r6)
            v5.c$f r3 = new v5.c$f
            r3.<init>(r2)
            r5.addListener(r3)
            r2 = r5
            goto L113
        Le9:
            r1 = r19
            if (r10 != r11) goto L102
            if (r12 == r13) goto Lf0
            goto L102
        Lf0:
            v5.p$a r2 = r1.f77343Z
            float r3 = (float) r14
            float r4 = (float) r9
            float r5 = (float) r15
            float r6 = (float) r8
            android.graphics.Path r2 = r2.d(r3, r4, r5, r6)
            v5.c$c r3 = p433v5.c.f77258h0
            r4 = 0
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofObject(r0, r3, r4, r2)
            goto L113
        L102:
            v5.p$a r2 = r1.f77343Z
            float r3 = (float) r10
            float r4 = (float) r12
            float r5 = (float) r11
            float r6 = (float) r13
            android.graphics.Path r2 = r2.d(r3, r4, r5, r6)
            v5.c$d r3 = p433v5.c.f77259i0
            r4 = 0
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofObject(r0, r3, r4, r2)
        L113:
            android.view.ViewParent r3 = r0.getParent()
            boolean r3 = r3 instanceof android.view.ViewGroup
            if (r3 == 0) goto L132
            android.view.ViewParent r0 = r0.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r3 = r16
            r0.suppressLayout(r3)
            v5.p r1 = r1.p()
            v5.c$g r3 = new v5.c$g
            r3.<init>(r0)
            r1.a(r3)
        L132:
            return r2
        L133:
            return r17
    }

    @Override // p433v5.p
    public final java.lang.String[] r() {
            r0 = this;
            java.lang.String[] r0 = p433v5.c.f77255e0
            return r0
    }
}
