package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends p433v5.p {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final java.lang.String[] f77275h0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final v5.e.a f77276i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final v5.e.b f77277j0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final boolean f77278k0 = false;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f77279e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final boolean f77280f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final android.graphics.Matrix f77281g0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.util.Property<p433v5.e.C0851e, float[]> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ float[] get(p433v5.e.C0851e r1) {
                r0 = this;
                v5.e$e r1 = (p433v5.e.C0851e) r1
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(p433v5.e.C0851e r3, float[] r4) {
                r2 = this;
                v5.e$e r3 = (p433v5.e.C0851e) r3
                float[] r4 = (float[]) r4
                r3.getClass()
                int r2 = r4.length
                r0 = 0
                float[] r1 = r3.f77294c
                java.lang.System.arraycopy(r4, r0, r1, r0, r2)
                r3.a()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.util.Property<p433v5.e.C0851e, android.graphics.PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ android.graphics.PointF get(p433v5.e.C0851e r1) {
                r0 = this;
                v5.e$e r1 = (p433v5.e.C0851e) r1
                r0 = 0
                return r0
        }

        @Override // android.util.Property
        public final void set(p433v5.e.C0851e r1, android.graphics.PointF r2) {
                r0 = this;
                v5.e$e r1 = (p433v5.e.C0851e) r1
                android.graphics.PointF r2 = (android.graphics.PointF) r2
                r1.getClass()
                float r0 = r2.x
                r1.f77295d = r0
                float r0 = r2.y
                r1.f77296e = r0
                r1.a()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends p433v5.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.view.View f77282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p433v5.l f77283b;

        @Override // p433v5.s, v5.p.d
        public final void a() {
                r1 = this;
                v5.l r1 = r1.f77283b
                r0 = 4
                r1.setVisibility(r0)
                return
        }

        @Override // p433v5.s, v5.p.d
        public final void d() {
                r1 = this;
                v5.l r1 = r1.f77283b
                r0 = 0
                r1.setVisibility(r0)
                return
        }

        @Override // v5.p.d
        public final void e(p433v5.p r2) {
                r1 = this;
                r2.y(r1)
                android.view.View r1 = r1.f77282a
                int r2 = p433v5.l.f77319g
                r2 = 2131362832(0x7f0a0410, float:1.8345456E38)
                java.lang.Object r2 = r1.getTag(r2)
                v5.l r2 = (p433v5.l) r2
                if (r2 == 0) goto L23
                int r0 = r2.f77323d
                int r0 = r0 + (-1)
                r2.f77323d = r0
                if (r0 > 0) goto L23
                android.view.ViewParent r0 = r2.getParent()
                v5.k r0 = (p433v5.k) r0
                r0.removeView(r2)
            L23:
                r2 = 2131364640(0x7f0a0b20, float:1.8349123E38)
                r0 = 0
                r1.setTag(r2, r0)
                r2 = 2131364003(0x7f0a08a3, float:1.834783E38)
                r1.setTag(r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f77284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.graphics.Matrix f77285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f77286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f77287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.view.View f77288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final v5.e.f f77289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final p433v5.e.C0851e f77290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final android.graphics.Matrix f77291h;

        public d(android.view.View r2, v5.e.f r3, p433v5.e.C0851e r4, android.graphics.Matrix r5, boolean r6, boolean r7) {
                r1 = this;
                r1.<init>()
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r1.f77285b = r0
                r1.f77286c = r6
                r1.f77287d = r7
                r1.f77288e = r2
                r1.f77289f = r3
                r1.f77290g = r4
                r1.f77291h = r5
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                r1 = 1
                r0.f77284a = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r5) {
                r4 = this;
                boolean r5 = r4.f77284a
                v5.e$f r0 = r4.f77289f
                r1 = 0
                android.view.View r2 = r4.f77288e
                if (r5 != 0) goto L57
                boolean r5 = r4.f77286c
                r3 = 2131364640(0x7f0a0b20, float:1.8349123E38)
                if (r5 == 0) goto L4e
                boolean r5 = r4.f77287d
                if (r5 == 0) goto L4e
                android.graphics.Matrix r5 = r4.f77285b
                android.graphics.Matrix r4 = r4.f77291h
                r5.set(r4)
                r2.setTag(r3, r5)
                r0.getClass()
                java.lang.String[] r4 = p433v5.e.f77275h0
                float r4 = r0.f77297a
                r2.setTranslationX(r4)
                float r4 = r0.f77298b
                r2.setTranslationY(r4)
                java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
                float r4 = r0.f77299c
                x2.E.d.o(r2, r4)
                float r4 = r0.f77300d
                r2.setScaleX(r4)
                float r4 = r0.f77301e
                r2.setScaleY(r4)
                float r4 = r0.f77302f
                r2.setRotationX(r4)
                float r4 = r0.f77303g
                r2.setRotationY(r4)
                float r4 = r0.f77304h
                r2.setRotation(r4)
                goto L57
            L4e:
                r2.setTag(r3, r1)
                r4 = 2131364003(0x7f0a08a3, float:1.834783E38)
                r2.setTag(r4, r1)
            L57:
                v5.x$a r4 = p433v5.x.f77392a
                r2.setAnimationMatrix(r1)
                r0.getClass()
                java.lang.String[] r4 = p433v5.e.f77275h0
                float r4 = r0.f77297a
                r2.setTranslationX(r4)
                float r4 = r0.f77298b
                r2.setTranslationY(r4)
                java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
                float r4 = r0.f77299c
                x2.E.d.o(r2, r4)
                float r4 = r0.f77300d
                r2.setScaleX(r4)
                float r4 = r0.f77301e
                r2.setScaleY(r4)
                float r4 = r0.f77302f
                r2.setRotationX(r4)
                float r4 = r0.f77303g
                r2.setRotationY(r4)
                float r4 = r0.f77304h
                r2.setRotation(r4)
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(android.animation.Animator r3) {
                r2 = this;
                v5.e$e r3 = r2.f77290g
                android.graphics.Matrix r3 = r3.f77292a
                android.graphics.Matrix r0 = r2.f77285b
                r0.set(r3)
                r3 = 2131364640(0x7f0a0b20, float:1.8349123E38)
                android.view.View r1 = r2.f77288e
                r1.setTag(r3, r0)
                v5.e$f r2 = r2.f77289f
                r2.getClass()
                java.lang.String[] r3 = p433v5.e.f77275h0
                float r3 = r2.f77297a
                r1.setTranslationX(r3)
                float r3 = r2.f77298b
                r1.setTranslationY(r3)
                java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
                float r3 = r2.f77299c
                x2.E.d.o(r1, r3)
                float r3 = r2.f77300d
                r1.setScaleX(r3)
                float r3 = r2.f77301e
                r1.setScaleY(r3)
                float r3 = r2.f77302f
                r1.setRotationX(r3)
                float r3 = r2.f77303g
                r1.setRotationY(r3)
                float r2 = r2.f77304h
                r1.setRotation(r2)
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(android.animation.Animator r2) {
                r1 = this;
                android.view.View r1 = r1.f77288e
                r2 = 0
                r1.setTranslationX(r2)
                r1.setTranslationY(r2)
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                x2.E.d.o(r1, r2)
                r0 = 1065353216(0x3f800000, float:1.0)
                r1.setScaleX(r0)
                r1.setScaleY(r0)
                r1.setRotationX(r2)
                r1.setRotationY(r2)
                r1.setRotation(r2)
                return
        }
    }

    /* JADX INFO: renamed from: v5.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0851e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Matrix f77292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.View f77293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f77294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f77295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f77296e;

        public C0851e(android.view.View r2, float[] r3) {
                r1 = this;
                r1.<init>()
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r1.f77292a = r0
                r1.f77293b = r2
                java.lang.Object r2 = r3.clone()
                float[] r2 = (float[]) r2
                r1.f77294c = r2
                r3 = 2
                r3 = r2[r3]
                r1.f77295d = r3
                r3 = 5
                r2 = r2[r3]
                r1.f77296e = r2
                r1.a()
                return
        }

        public final void a() {
                r3 = this;
                r0 = 2
                float r1 = r3.f77295d
                float[] r2 = r3.f77294c
                r2[r0] = r1
                r0 = 5
                float r1 = r3.f77296e
                r2[r0] = r1
                android.graphics.Matrix r0 = r3.f77292a
                r0.setValues(r2)
                v5.x$a r1 = p433v5.x.f77392a
                android.view.View r3 = r3.f77293b
                r3.setAnimationMatrix(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f77297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f77298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f77299c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f77300d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f77301e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f77302f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f77303g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f77304h;

        public f(android.view.View r2) {
                r1 = this;
                r1.<init>()
                float r0 = r2.getTranslationX()
                r1.f77297a = r0
                float r0 = r2.getTranslationY()
                r1.f77298b = r0
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                float r0 = x2.E.d.f(r2)
                r1.f77299c = r0
                float r0 = r2.getScaleX()
                r1.f77300d = r0
                float r0 = r2.getScaleY()
                r1.f77301e = r0
                float r0 = r2.getRotationX()
                r1.f77302f = r0
                float r0 = r2.getRotationY()
                r1.f77303g = r0
                float r2 = r2.getRotation()
                r1.f77304h = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                boolean r0 = r4 instanceof v5.e.f
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                v5.e$f r4 = (v5.e.f) r4
                float r0 = r4.f77297a
                float r2 = r3.f77297a
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4a
                float r0 = r4.f77298b
                float r2 = r3.f77298b
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4a
                float r0 = r4.f77299c
                float r2 = r3.f77299c
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4a
                float r0 = r4.f77300d
                float r2 = r3.f77300d
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4a
                float r0 = r4.f77301e
                float r2 = r3.f77301e
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4a
                float r0 = r4.f77302f
                float r2 = r3.f77302f
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4a
                float r0 = r4.f77303g
                float r2 = r3.f77303g
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L4a
                float r4 = r4.f77304h
                float r3 = r3.f77304h
                int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                if (r3 != 0) goto L4a
                r3 = 1
                return r3
            L4a:
                return r1
        }

        public final int hashCode() {
                r5 = this;
                float r0 = r5.f77297a
                r1 = 0
                int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                r3 = 0
                if (r2 == 0) goto Ld
                int r0 = java.lang.Float.floatToIntBits(r0)
                goto Le
            Ld:
                r0 = r3
            Le:
                int r0 = r0 * 31
                float r2 = r5.f77298b
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L1b
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L1c
            L1b:
                r2 = r3
            L1c:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.f77299c
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L2a
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L2b
            L2a:
                r2 = r3
            L2b:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.f77300d
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L39
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L3a
            L39:
                r2 = r3
            L3a:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.f77301e
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L48
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L49
            L48:
                r2 = r3
            L49:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.f77302f
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L57
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L58
            L57:
                r2 = r3
            L58:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r2 = r5.f77303g
                int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r4 == 0) goto L66
                int r2 = java.lang.Float.floatToIntBits(r2)
                goto L67
            L66:
                r2 = r3
            L67:
                int r0 = r0 + r2
                int r0 = r0 * 31
                float r5 = r5.f77304h
                int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r1 == 0) goto L74
                int r3 = java.lang.Float.floatToIntBits(r5)
            L74:
                int r0 = r0 + r3
                return r0
        }
    }

    static {
            java.lang.String r0 = "android:changeTransform:parentMatrix"
            java.lang.String r1 = "android:changeTransform:matrix"
            java.lang.String r2 = "android:changeTransform:transforms"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r0}
            p433v5.e.f77275h0 = r0
            v5.e$a r0 = new v5.e$a
            java.lang.Class<float[]> r1 = float[].class
            java.lang.String r2 = "nonTranslations"
            r0.<init>(r1, r2)
            p433v5.e.f77276i0 = r0
            v5.e$b r0 = new v5.e$b
            java.lang.Class<android.graphics.PointF> r1 = android.graphics.PointF.class
            java.lang.String r2 = "translations"
            r0.<init>(r1, r2)
            p433v5.e.f77277j0 = r0
            r0 = 1
            p433v5.e.f77278k0 = r0
            return
    }

    public e() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f77279e0 = r0
            r1.f77280f0 = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r1.f77281g0 = r0
            return
    }

    public final void K(p433v5.v r4) {
            r3 = this;
            android.view.View r0 = r4.f77386b
            int r1 = r0.getVisibility()
            r2 = 8
            if (r1 != r2) goto Lb
            goto L79
        Lb:
            java.util.HashMap r4 = r4.f77385a
            android.view.ViewParent r1 = r0.getParent()
            java.lang.String r2 = "android:changeTransform:parent"
            r4.put(r2, r1)
            v5.e$f r1 = new v5.e$f
            r1.<init>(r0)
            java.lang.String r2 = "android:changeTransform:transforms"
            r4.put(r2, r1)
            android.graphics.Matrix r1 = r0.getMatrix()
            if (r1 == 0) goto L33
            boolean r2 = r1.isIdentity()
            if (r2 == 0) goto L2d
            goto L33
        L2d:
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>(r1)
            goto L34
        L33:
            r2 = 0
        L34:
            java.lang.String r1 = "android:changeTransform:matrix"
            r4.put(r1, r2)
            boolean r3 = r3.f77280f0
            if (r3 == 0) goto L79
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            android.view.ViewParent r1 = r0.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            v5.x$a r2 = p433v5.x.f77392a
            r1.transformMatrixToGlobal(r3)
            int r2 = r1.getScrollX()
            int r2 = -r2
            float r2 = (float) r2
            int r1 = r1.getScrollY()
            int r1 = -r1
            float r1 = (float) r1
            r3.preTranslate(r2, r1)
            java.lang.String r1 = "android:changeTransform:parentMatrix"
            r4.put(r1, r3)
            r3 = 2131364640(0x7f0a0b20, float:1.8349123E38)
            java.lang.Object r3 = r0.getTag(r3)
            java.lang.String r1 = "android:changeTransform:intermediateMatrix"
            r4.put(r1, r3)
            r3 = 2131364003(0x7f0a08a3, float:1.834783E38)
            java.lang.Object r3 = r0.getTag(r3)
            java.lang.String r0 = "android:changeTransform:intermediateParentMatrix"
            r4.put(r0, r3)
        L79:
            return
    }

    @Override // p433v5.p
    public final void e(p433v5.v r1) {
            r0 = this;
            r0.K(r1)
            return
    }

    @Override // p433v5.p
    public final void h(p433v5.v r1) {
            r0 = this;
            r0.K(r1)
            boolean r0 = p433v5.e.f77278k0
            if (r0 != 0) goto L12
            android.view.View r0 = r1.f77386b
            android.view.ViewParent r1 = r0.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r1.startViewTransition(r0)
        L12:
            return
    }

    @Override // p433v5.p
    public final android.animation.Animator l(android.view.ViewGroup r25, p433v5.v r26, p433v5.v r27) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = 1
            if (r2 == 0) goto L1f
            if (r3 == 0) goto L1f
            java.util.HashMap r6 = r2.f77385a
            java.lang.String r7 = "android:changeTransform:parent"
            boolean r8 = r6.containsKey(r7)
            if (r8 == 0) goto L1f
            java.util.HashMap r8 = r3.f77385a
            boolean r9 = r8.containsKey(r7)
            if (r9 != 0) goto L23
        L1f:
            r22 = 0
            goto L356
        L23:
            java.lang.Object r9 = r6.get(r7)
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            java.lang.Object r10 = r8.get(r7)
            android.view.ViewGroup r10 = (android.view.ViewGroup) r10
            boolean r11 = r0.f77280f0
            if (r11 == 0) goto L51
            boolean r11 = r0.v(r9)
            if (r11 == 0) goto L4b
            boolean r11 = r0.v(r10)
            if (r11 != 0) goto L40
            goto L4b
        L40:
            v5.v r11 = r0.o(r9, r4)
            if (r11 == 0) goto L4e
            android.view.View r11 = r11.f77386b
            if (r10 != r11) goto L4e
            goto L51
        L4b:
            if (r9 != r10) goto L4e
            goto L51
        L4e:
            r18 = r4
            goto L53
        L51:
            r18 = 0
        L53:
            java.lang.String r10 = "android:changeTransform:intermediateMatrix"
            java.lang.Object r10 = r6.get(r10)
            android.graphics.Matrix r10 = (android.graphics.Matrix) r10
            java.lang.String r11 = "android:changeTransform:matrix"
            if (r10 == 0) goto L62
            r6.put(r11, r10)
        L62:
            java.lang.String r10 = "android:changeTransform:intermediateParentMatrix"
            java.lang.Object r10 = r6.get(r10)
            android.graphics.Matrix r10 = (android.graphics.Matrix) r10
            java.lang.String r13 = "android:changeTransform:parentMatrix"
            if (r10 == 0) goto L71
            r6.put(r13, r10)
        L71:
            android.view.View r14 = r3.f77386b
            if (r18 == 0) goto La5
            java.lang.Object r3 = r8.get(r13)
            android.graphics.Matrix r3 = (android.graphics.Matrix) r3
            r10 = 2131364003(0x7f0a08a3, float:1.834783E38)
            r14.setTag(r10, r3)
            android.graphics.Matrix r10 = r0.f77281g0
            r10.reset()
            r3.invert(r10)
            java.lang.Object r3 = r6.get(r11)
            android.graphics.Matrix r3 = (android.graphics.Matrix) r3
            if (r3 != 0) goto L99
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            r6.put(r11, r3)
        L99:
            java.lang.Object r15 = r6.get(r13)
            android.graphics.Matrix r15 = (android.graphics.Matrix) r15
            r3.postConcat(r15)
            r3.postConcat(r10)
        La5:
            java.lang.Object r3 = r6.get(r11)
            android.graphics.Matrix r3 = (android.graphics.Matrix) r3
            java.lang.Object r10 = r8.get(r11)
            android.graphics.Matrix r10 = (android.graphics.Matrix) r10
            if (r3 != 0) goto Lb5
            v5.m$a r3 = p433v5.m.f77327a
        Lb5:
            if (r10 != 0) goto Lb9
            v5.m$a r10 = p433v5.m.f77327a
        Lb9:
            boolean r11 = r3.equals(r10)
            r15 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r21 = 2
            if (r11 == 0) goto Lc9
            r3 = r13
            r4 = r15
            r10 = 0
            goto L14c
        Lc9:
            java.lang.String r11 = "android:changeTransform:transforms"
            java.lang.Object r11 = r8.get(r11)
            v5.e$f r11 = (v5.e.f) r11
            r14.setTranslationX(r4)
            r14.setTranslationY(r4)
            java.util.WeakHashMap<android.view.View, x2.Q> r16 = p468x2.E.f82782a
            x2.E.d.o(r14, r4)
            r14.setScaleX(r15)
            r14.setScaleY(r15)
            r14.setRotationX(r4)
            r14.setRotationY(r4)
            r14.setRotation(r4)
            r15 = 9
            float[] r4 = new float[r15]
            r3.getValues(r4)
            float[] r3 = new float[r15]
            r10.getValues(r3)
            v5.e$e r12 = new v5.e$e
            r12.<init>(r14, r4)
            v5.g r5 = new v5.g
            float[] r15 = new float[r15]
            r5.<init>()
            r5.f77307a = r15
            float[][] r15 = new float[][]{r4, r3}
            r16 = r3
            v5.e$a r3 = p433v5.e.f77276i0
            android.animation.PropertyValuesHolder r3 = android.animation.PropertyValuesHolder.ofObject(r3, r5, r15)
            v5.p$a r5 = r0.f77343Z
            r15 = r4[r21]
            r17 = 5
            r4 = r4[r17]
            r19 = r10
            r10 = r16[r21]
            r23 = r11
            r11 = r16[r17]
            android.graphics.Path r4 = r5.d(r15, r4, r10, r11)
            v5.e$b r5 = p433v5.e.f77277j0
            r10 = 0
            android.animation.PropertyValuesHolder r4 = android.animation.PropertyValuesHolder.ofObject(r5, r10, r4)
            android.animation.PropertyValuesHolder[] r3 = new android.animation.PropertyValuesHolder[]{r3, r4}
            android.animation.ObjectAnimator r10 = android.animation.ObjectAnimator.ofPropertyValuesHolder(r12, r3)
            r3 = r13
            v5.e$d r13 = new v5.e$d
            boolean r4 = r0.f77279e0
            r16 = r12
            r17 = r19
            r15 = r23
            r19 = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r10.addListener(r13)
            r10.addPauseListener(r13)
        L14c:
            android.view.View r2 = r2.f77386b
            boolean r5 = p433v5.e.f77278k0
            if (r18 == 0) goto L34e
            if (r10 == 0) goto L34e
            boolean r11 = r0.f77279e0
            if (r11 == 0) goto L34e
            java.lang.Object r3 = r8.get(r3)
            android.graphics.Matrix r3 = (android.graphics.Matrix) r3
            android.graphics.Matrix r8 = new android.graphics.Matrix
            r8.<init>(r3)
            v5.x$a r3 = p433v5.x.f77392a
            r1.transformMatrixToLocal(r8)
            int r3 = p433v5.l.f77319g
            android.view.ViewParent r3 = r14.getParent()
            boolean r3 = r3 instanceof android.view.ViewGroup
            if (r3 == 0) goto L346
            int r3 = p433v5.k.f77316c
            r3 = 2131362833(0x7f0a0411, float:1.8345458E38)
            java.lang.Object r9 = r1.getTag(r3)
            v5.k r9 = (p433v5.k) r9
            r11 = 2131362832(0x7f0a0410, float:1.8345456E38)
            java.lang.Object r11 = r14.getTag(r11)
            v5.l r11 = (p433v5.l) r11
            if (r11 == 0) goto L197
            android.view.ViewParent r12 = r11.getParent()
            v5.k r12 = (p433v5.k) r12
            if (r12 == r9) goto L197
            int r13 = r11.f77323d
            r12.removeView(r11)
            r11 = 0
            goto L198
        L197:
            r13 = 0
        L198:
            if (r11 != 0) goto L30e
            v5.l r11 = new v5.l
            r11.<init>(r14)
            r11.f77324e = r8
            if (r9 != 0) goto L1bc
            v5.k r9 = new v5.k
            android.content.Context r8 = r1.getContext()
            r9.<init>(r8)
            r8 = 0
            r9.setClipChildren(r8)
            r9.f77317a = r1
            r1.setTag(r3, r9)
            p468x2.E.a(r1, r9)
            r3 = 1
            r9.f77318b = r3
            goto L1d0
        L1bc:
            boolean r3 = r9.f77318b
            if (r3 == 0) goto L306
            android.view.ViewGroup r3 = r9.f77317a
            android.view.ViewGroupOverlay r8 = r3.getOverlay()
            r8.remove(r9)
            android.view.ViewGroupOverlay r3 = r3.getOverlay()
            r3.add(r9)
        L1d0:
            int r3 = r9.getLeft()
            int r8 = r9.getTop()
            int r12 = r9.getLeft()
            int r15 = r1.getWidth()
            int r15 = r15 + r12
            int r12 = r9.getTop()
            int r16 = r1.getHeight()
            int r12 = r16 + r12
            r9.setLeftTopRightBottom(r3, r8, r15, r12)
            int r3 = r11.getLeft()
            int r8 = r11.getTop()
            int r12 = r11.getLeft()
            int r15 = r1.getWidth()
            int r15 = r15 + r12
            int r12 = r11.getTop()
            int r1 = r1.getHeight()
            int r1 = r1 + r12
            r11.setLeftTopRightBottom(r3, r8, r15, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            android.view.View r3 = r11.f77322c
            p433v5.k.a(r3, r1)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r8 = r9.getChildCount()
            r20 = 1
            int r8 = r8 + (-1)
            r12 = r8
            r8 = 0
        L224:
            if (r8 > r12) goto L2f1
            int r15 = r8 + r12
            int r15 = r15 / 2
            android.view.View r16 = r9.getChildAt(r15)
            r4 = r16
            v5.l r4 = (p433v5.l) r4
            android.view.View r4 = r4.f77322c
            p433v5.k.a(r4, r3)
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L2d8
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L2d8
            r4 = 0
            java.lang.Object r0 = r1.get(r4)
            r26 = r5
            java.lang.Object r5 = r3.get(r4)
            if (r0 == r5) goto L255
            r25 = r1
            r16 = r3
            goto L29c
        L255:
            int r0 = r1.size()
            int r5 = r3.size()
            int r0 = java.lang.Math.min(r0, r5)
            r5 = 1
        L262:
            if (r5 >= r0) goto L2c7
            java.lang.Object r16 = r1.get(r5)
            r4 = r16
            android.view.View r4 = (android.view.View) r4
            java.lang.Object r16 = r3.get(r5)
            r25 = r1
            r1 = r16
            android.view.View r1 = (android.view.View) r1
            if (r4 == r1) goto L2bd
            android.view.ViewParent r0 = r4.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r5 = r0.getChildCount()
            float r16 = r4.getZ()
            float r17 = r1.getZ()
            int r16 = (r16 > r17 ? 1 : (r16 == r17 ? 0 : -1))
            if (r16 == 0) goto L29f
            float r0 = r4.getZ()
            float r1 = r1.getZ()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r16 = r3
            if (r0 <= 0) goto L2b0
        L29c:
            r20 = 1
            goto L2df
        L29f:
            r16 = r3
            r3 = 0
        L2a2:
            if (r3 >= r5) goto L29c
            r17 = r5
            int r5 = r0.getChildDrawingOrder(r3)
            android.view.View r5 = r0.getChildAt(r5)
            if (r5 != r4) goto L2b3
        L2b0:
            r20 = 1
            goto L2d4
        L2b3:
            if (r5 != r1) goto L2b6
            goto L29c
        L2b6:
            r20 = 1
            int r3 = r3 + 1
            r5 = r17
            goto L2a2
        L2bd:
            r16 = r3
            r20 = 1
            int r5 = r5 + 1
            r1 = r25
            r4 = 0
            goto L262
        L2c7:
            r25 = r1
            r16 = r3
            r20 = 1
            int r1 = r16.size()
            if (r1 != r0) goto L2d4
            goto L2df
        L2d4:
            int r15 = r15 + (-1)
            r12 = r15
            goto L2e2
        L2d8:
            r25 = r1
            r16 = r3
            r26 = r5
            goto L29c
        L2df:
            int r15 = r15 + 1
            r8 = r15
        L2e2:
            r16.clear()
            r0 = r24
            r1 = r25
            r5 = r26
            r3 = r16
            r4 = 1065353216(0x3f800000, float:1.0)
            goto L224
        L2f1:
            r26 = r5
            if (r8 < 0) goto L300
            int r0 = r9.getChildCount()
            if (r8 < r0) goto L2fc
            goto L300
        L2fc:
            r9.addView(r11, r8)
            goto L303
        L300:
            r9.addView(r11)
        L303:
            r11.f77323d = r13
            goto L312
        L306:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This GhostViewHolder is detached!"
            r0.<init>(r1)
            throw r0
        L30e:
            r26 = r5
            r11.f77324e = r8
        L312:
            int r0 = r11.f77323d
            r20 = 1
            int r0 = r0 + 1
            r11.f77323d = r0
            java.lang.Object r0 = r6.get(r7)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r11.f77320a = r0
            r11.f77321b = r2
            r0 = r24
        L326:
            v5.u r1 = r0.f77353k
            if (r1 == 0) goto L32c
            r0 = r1
            goto L326
        L32c:
            v5.e$c r1 = new v5.e$c
            r1.<init>()
            r1.f77282a = r14
            r1.f77283b = r11
            r0.a(r1)
            if (r26 == 0) goto L355
            if (r2 == r14) goto L340
            r0 = 0
            r2.setTransitionAlpha(r0)
        L340:
            r4 = 1065353216(0x3f800000, float:1.0)
            r14.setTransitionAlpha(r4)
            return r10
        L346:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Ghosted views must be parented by a ViewGroup"
            r0.<init>(r1)
            throw r0
        L34e:
            r26 = r5
            if (r26 != 0) goto L355
            r9.endViewTransition(r2)
        L355:
            return r10
        L356:
            return r22
    }

    @Override // p433v5.p
    public final java.lang.String[] r() {
            r0 = this;
            java.lang.String[] r0 = p433v5.e.f77275h0
            return r0
    }
}
