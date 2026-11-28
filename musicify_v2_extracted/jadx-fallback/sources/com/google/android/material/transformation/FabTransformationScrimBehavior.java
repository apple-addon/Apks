package com.google.android.material.transformation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public class FabTransformationScrimBehavior extends com.google.android.material.transformation.ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Xe.i f55363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Xe.i f55364d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f55365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.View f55366b;

        public a(android.view.View r1, boolean r2) {
                r0 = this;
                r0.f55365a = r2
                r0.f55366b = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                boolean r1 = r0.f55365a
                if (r1 != 0) goto La
                android.view.View r0 = r0.f55366b
                r1 = 4
                r0.setVisibility(r1)
            La:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                boolean r1 = r0.f55365a
                if (r1 == 0) goto La
                android.view.View r0 = r0.f55366b
                r1 = 0
                r0.setVisibility(r1)
            La:
                return
        }
    }

    public FabTransformationScrimBehavior() {
            r3 = this;
            r3.<init>()
            Xe.i r0 = new Xe.i
            r1 = 75
            r0.<init>(r1)
            r3.f55363c = r0
            Xe.i r0 = new Xe.i
            r1 = 0
            r0.<init>(r1)
            r3.f55364d = r0
            return
    }

    public FabTransformationScrimBehavior(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r2.<init>(r3, r4)
            Xe.i r3 = new Xe.i
            r0 = 75
            r3.<init>(r0)
            r2.f55363c = r3
            Xe.i r3 = new Xe.i
            r0 = 0
            r3.<init>(r0)
            r2.f55364d = r3
            return
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3) {
            r0 = this;
            boolean r0 = r3 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.MotionEvent r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final android.animation.AnimatorSet y(android.view.View r4, android.view.View r5, boolean r6, boolean r7) {
            r3 = this;
            r4 = 0
            r0 = 1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            if (r6 == 0) goto L11
            Xe.i r3 = r3.f55363c
            goto L13
        L11:
            Xe.i r3 = r3.f55364d
        L13:
            r2 = 0
            if (r6 == 0) goto L28
            if (r7 != 0) goto L1b
            r5.setAlpha(r2)
        L1b:
            android.util.Property r7 = android.view.View.ALPHA
            float[] r0 = new float[r0]
            r2 = 1065353216(0x3f800000, float:1.0)
            r0[r4] = r2
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r5, r7, r0)
            goto L32
        L28:
            android.util.Property r7 = android.view.View.ALPHA
            float[] r0 = new float[r0]
            r0[r4] = r2
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r5, r7, r0)
        L32:
            r3.a(r4)
            r1.add(r4)
            android.animation.AnimatorSet r3 = new android.animation.AnimatorSet
            r3.<init>()
            N5.b0.i(r3, r1)
            com.google.android.material.transformation.FabTransformationScrimBehavior$a r4 = new com.google.android.material.transformation.FabTransformationScrimBehavior$a
            r4.<init>(r5, r6)
            r3.addListener(r4)
            return r3
    }
}
