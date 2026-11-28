package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p433v5.B {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends android.animation.AnimatorListenerAdapter implements v5.p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.View f77305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f77306b;

        public a(android.view.View r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f77306b = r0
                r1.f77305a = r2
                return
        }

        @Override // v5.p.d
        public final void a() {
                r2 = this;
                android.view.View r2 = r2.f77305a
                int r0 = r2.getVisibility()
                if (r0 != 0) goto Lf
                v5.x$a r0 = p433v5.x.f77392a
                float r0 = r2.getTransitionAlpha()
                goto L10
            Lf:
                r0 = 0
            L10:
                java.lang.Float r0 = java.lang.Float.valueOf(r0)
                r1 = 2131364637(0x7f0a0b1d, float:1.8349117E38)
                r2.setTag(r1, r0)
                return
        }

        @Override // v5.p.d
        public final void b(p433v5.p r1) {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void c(p433v5.p r1) {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void d() {
                r2 = this;
                r0 = 0
                android.view.View r2 = r2.f77305a
                r1 = 2131364637(0x7f0a0b1d, float:1.8349117E38)
                r2.setTag(r1, r0)
                return
        }

        @Override // v5.p.d
        public final void e(p433v5.p r1) {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void f(p433v5.p r1) {
                r0 = this;
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                v5.x$a r1 = p433v5.x.f77392a
                android.view.View r0 = r0.f77305a
                r1 = 1065353216(0x3f800000, float:1.0)
                r0.setTransitionAlpha(r1)
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                r0 = 0
                r1.onAnimationEnd(r2, r0)
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2, boolean r3) {
                r1 = this;
                boolean r2 = r1.f77306b
                android.view.View r1 = r1.f77305a
                if (r2 == 0) goto Lb
                r2 = 0
                r0 = 0
                r1.setLayerType(r2, r0)
            Lb:
                if (r3 != 0) goto L14
                v5.x$a r2 = p433v5.x.f77392a
                r2 = 1065353216(0x3f800000, float:1.0)
                r1.setTransitionAlpha(r2)
            L14:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2) {
                r1 = this;
                android.view.View r2 = r1.f77305a
                boolean r0 = r2.hasOverlappingRendering()
                if (r0 == 0) goto L16
                int r0 = r2.getLayerType()
                if (r0 != 0) goto L16
                r0 = 1
                r1.f77306b = r0
                r1 = 2
                r0 = 0
                r2.setLayerType(r1, r0)
            L16:
                return
        }
    }

    public f(int r1) {
            r0 = this;
            r0.<init>()
            r0.f77235e0 = r1
            return
    }

    public static float O(p433v5.v r1, float r2) {
            if (r1 == 0) goto L13
            java.util.HashMap r1 = r1.f77385a
            java.lang.String r0 = "android:fade:transitionAlpha"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Float r1 = (java.lang.Float) r1
            if (r1 == 0) goto L13
            float r1 = r1.floatValue()
            return r1
        L13:
            return r2
    }

    public final android.animation.ObjectAnimator N(android.view.View r3, float r4, float r5) {
            r2 = this;
            int r0 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            v5.x$a r0 = p433v5.x.f77392a
            r3.setTransitionAlpha(r4)
            v5.x$a r4 = p433v5.x.f77392a
            r0 = 1
            float[] r0 = new float[r0]
            r1 = 0
            r0[r1] = r5
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r3, r4, r0)
            v5.f$a r5 = new v5.f$a
            r5.<init>(r3)
            r4.addListener(r5)
            v5.p r2 = r2.p()
            r2.a(r5)
            return r4
    }

    @Override // p433v5.p
    public final void h(p433v5.v r2) {
            r1 = this;
            p433v5.B.K(r2)
            android.view.View r1 = r2.f77386b
            r0 = 2131364637(0x7f0a0b1d, float:1.8349117E38)
            java.lang.Object r0 = r1.getTag(r0)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 != 0) goto L26
            int r0 = r1.getVisibility()
            if (r0 != 0) goto L21
            v5.x$a r0 = p433v5.x.f77392a
            float r1 = r1.getTransitionAlpha()
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            goto L26
        L21:
            r1 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
        L26:
            java.util.HashMap r1 = r2.f77385a
            java.lang.String r2 = "android:fade:transitionAlpha"
            r1.put(r2, r0)
            return
    }
}
