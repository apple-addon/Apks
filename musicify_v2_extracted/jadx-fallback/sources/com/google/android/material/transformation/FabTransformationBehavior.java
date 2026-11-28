package com.google.android.material.transformation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public abstract class FabTransformationBehavior extends com.google.android.material.transformation.ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Rect f55352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.RectF f55353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.RectF f55354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f55355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f55356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f55357h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f55358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.View f55359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.view.View f55360c;

        public a(android.view.View r1, android.view.View r2, boolean r3) {
                r0 = this;
                r0.f55358a = r3
                r0.f55359b = r1
                r0.f55360c = r2
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                boolean r2 = r1.f55358a
                if (r2 != 0) goto L15
                android.view.View r2 = r1.f55359b
                r0 = 4
                r2.setVisibility(r0)
                r2 = 1065353216(0x3f800000, float:1.0)
                android.view.View r1 = r1.f55360c
                r1.setAlpha(r2)
                r2 = 0
                r1.setVisibility(r2)
            L15:
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r2) {
                r1 = this;
                boolean r2 = r1.f55358a
                if (r2 == 0) goto L14
                android.view.View r2 = r1.f55359b
                r0 = 0
                r2.setVisibility(r0)
                r2 = 0
                android.view.View r1 = r1.f55360c
                r1.setAlpha(r2)
                r2 = 4
                r1.setVisibility(r2)
            L14:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Xe.h f55361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C4.f f55362b;
    }

    public FabTransformationBehavior() {
            r1 = this;
            r1.<init>()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f55352c = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r1.f55353d = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r1.f55354e = r0
            r0 = 2
            int[] r0 = new int[r0]
            r1.f55355f = r0
            return
    }

    public FabTransformationBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f55352c = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f55353d = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f55354e = r1
            r1 = 2
            int[] r1 = new int[r1]
            r0.f55355f = r1
            return
    }

    public static float C(com.google.android.material.transformation.FabTransformationBehavior.b r6, Xe.i r7, float r8) {
            long r0 = r7.f26369a
            Xe.h r6 = r6.f55361a
            java.lang.String r2 = "expansion"
            Xe.i r6 = r6.f(r2)
            long r2 = r6.f26369a
            long r4 = r6.f26370b
            long r2 = r2 + r4
            r4 = 17
            long r2 = r2 + r4
            long r2 = r2 - r0
            float r6 = (float) r2
            long r0 = r7.f26370b
            float r0 = (float) r0
            float r6 = r6 / r0
            android.animation.TimeInterpolator r7 = r7.b()
            float r6 = r7.getInterpolation(r6)
            r7 = 0
            float r6 = Xe.b.a(r8, r7, r6)
            return r6
    }

    public static android.util.Pair z(float r1, float r2, boolean r3, com.google.android.material.transformation.FabTransformationBehavior.b r4) {
            r0 = 0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 == 0) goto L36
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 != 0) goto La
            goto L36
        La:
            if (r3 == 0) goto L10
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 < 0) goto L14
        L10:
            if (r3 != 0) goto L25
            if (r1 <= 0) goto L25
        L14:
            Xe.h r1 = r4.f55361a
            java.lang.String r2 = "translationXCurveUpwards"
            Xe.i r1 = r1.f(r2)
            Xe.h r2 = r4.f55361a
            java.lang.String r3 = "translationYCurveUpwards"
            Xe.i r2 = r2.f(r3)
            goto L46
        L25:
            Xe.h r1 = r4.f55361a
            java.lang.String r2 = "translationXCurveDownwards"
            Xe.i r1 = r1.f(r2)
            Xe.h r2 = r4.f55361a
            java.lang.String r3 = "translationYCurveDownwards"
            Xe.i r2 = r2.f(r3)
            goto L46
        L36:
            Xe.h r1 = r4.f55361a
            java.lang.String r2 = "translationXLinear"
            Xe.i r1 = r1.f(r2)
            Xe.h r2 = r4.f55361a
            java.lang.String r3 = "translationYLinear"
            Xe.i r2 = r2.f(r3)
        L46:
            android.util.Pair r3 = new android.util.Pair
            r3.<init>(r1, r2)
            return r3
    }

    public final float A(android.view.View r4, android.view.View r5, C4.f r6) {
            r3 = this;
            android.graphics.RectF r0 = r3.f55353d
            android.graphics.RectF r1 = r3.f55354e
            r3.D(r4, r0)
            float r4 = r3.f55356g
            float r2 = r3.f55357h
            r0.offset(r4, r2)
            r3.D(r5, r1)
            r6.getClass()
            float r3 = r1.centerX()
            float r4 = r0.centerX()
            float r3 = r3 - r4
            r4 = 0
            float r3 = r3 + r4
            return r3
    }

    public final float B(android.view.View r4, android.view.View r5, C4.f r6) {
            r3 = this;
            android.graphics.RectF r0 = r3.f55353d
            android.graphics.RectF r1 = r3.f55354e
            r3.D(r4, r0)
            float r4 = r3.f55356g
            float r2 = r3.f55357h
            r0.offset(r4, r2)
            r3.D(r5, r1)
            r6.getClass()
            float r3 = r1.centerY()
            float r4 = r0.centerY()
            float r3 = r3 - r4
            r4 = 0
            float r3 = r3 + r4
            return r3
    }

    public final void D(android.view.View r4, android.graphics.RectF r5) {
            r3 = this;
            int r0 = r4.getWidth()
            float r0 = (float) r0
            int r1 = r4.getHeight()
            float r1 = (float) r1
            r2 = 0
            r5.set(r2, r2, r0, r1)
            int[] r3 = r3.f55355f
            r4.getLocationInWindow(r3)
            r0 = 0
            r0 = r3[r0]
            float r0 = (float) r0
            r1 = 1
            r3 = r3[r1]
            float r3 = (float) r3
            r5.offsetTo(r0, r3)
            float r3 = r4.getTranslationX()
            float r3 = -r3
            int r3 = (int) r3
            float r3 = (float) r3
            float r4 = r4.getTranslationY()
            float r4 = -r4
            int r4 = (int) r4
            float r4 = (float) r4
            r5.offset(r3, r4)
            return
    }

    public abstract com.google.android.material.transformation.FabTransformationBehavior.b E(android.content.Context r1, boolean r2);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3) {
            r0 = this;
            int r0 = r2.getVisibility()
            r1 = 8
            if (r0 == r1) goto L1e
            boolean r0 = r3 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r0 == 0) goto L1c
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r3
            int r0 = r3.getExpandedComponentIdHint()
            if (r0 == 0) goto L1a
            int r1 = r2.getId()
            if (r0 != r1) goto L1c
        L1a:
            r0 = 1
            return r0
        L1c:
            r0 = 0
            return r0
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead."
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void h(androidx.coordinatorlayout.widget.CoordinatorLayout.f r1) {
            r0 = this;
            int r0 = r1.f30466h
            if (r0 != 0) goto L8
            r0 = 80
            r1.f30466h = r0
        L8:
            return
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final android.animation.AnimatorSet y(android.view.View r24, android.view.View r25, boolean r26, boolean r27) {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = 0
            r5 = 1
            android.content.Context r6 = r2.getContext()
            com.google.android.material.transformation.FabTransformationBehavior$b r6 = r0.E(r6, r3)
            if (r3 == 0) goto L20
            float r7 = r1.getTranslationX()
            r0.f55356g = r7
            float r7 = r1.getTranslationY()
            r0.f55357h = r7
        L20:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            float r9 = x2.E.d.d(r2)
            float r10 = x2.E.d.d(r1)
            float r9 = r9 - r10
            r10 = 0
            if (r3 == 0) goto L49
            if (r27 != 0) goto L3e
            float r9 = -r9
            r2.setTranslationZ(r9)
        L3e:
            android.util.Property r9 = android.view.View.TRANSLATION_Z
            float[] r11 = new float[r5]
            r11[r4] = r10
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r2, r9, r11)
            goto L54
        L49:
            android.util.Property r11 = android.view.View.TRANSLATION_Z
            float r9 = -r9
            float[] r12 = new float[r5]
            r12[r4] = r9
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r2, r11, r12)
        L54:
            Xe.h r11 = r6.f55361a
            java.lang.String r12 = "elevation"
            Xe.i r11 = r11.f(r12)
            r11.a(r9)
            r7.add(r9)
            android.graphics.RectF r9 = r0.f55353d
            C4.f r11 = r6.f55362b
            float r11 = r0.A(r1, r2, r11)
            C4.f r12 = r6.f55362b
            float r12 = r0.B(r1, r2, r12)
            android.util.Pair r13 = z(r11, r12, r3, r6)
            java.lang.Object r14 = r13.first
            Xe.i r14 = (Xe.i) r14
            java.lang.Object r13 = r13.second
            Xe.i r13 = (Xe.i) r13
            android.graphics.RectF r15 = r0.f55354e
            r16 = r4
            android.graphics.Rect r4 = r0.f55352c
            if (r3 == 0) goto Lc8
            r17 = r10
            if (r27 != 0) goto L90
            float r10 = -r11
            r2.setTranslationX(r10)
            float r10 = -r12
            r2.setTranslationY(r10)
        L90:
            android.util.Property r10 = android.view.View.TRANSLATION_X
            r18 = r8
            float[] r8 = new float[r5]
            r8[r16] = r17
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r2, r10, r8)
            android.util.Property r10 = android.view.View.TRANSLATION_Y
            r19 = r8
            float[] r8 = new float[r5]
            r8[r16] = r17
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r2, r10, r8)
            float r10 = -r11
            float r11 = -r12
            float r10 = C(r6, r14, r10)
            float r11 = C(r6, r13, r11)
            r2.getWindowVisibleDisplayFrame(r4)
            r9.set(r4)
            r0.D(r2, r15)
            r15.offset(r10, r11)
            r15.intersect(r9)
            r9.set(r15)
            r10 = r8
            r8 = r19
            goto Le2
        Lc8:
            r18 = r8
            r17 = r10
            android.util.Property r8 = android.view.View.TRANSLATION_X
            float r10 = -r11
            float[] r11 = new float[r5]
            r11[r16] = r10
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofFloat(r2, r8, r11)
            android.util.Property r10 = android.view.View.TRANSLATION_Y
            float r11 = -r12
            float[] r12 = new float[r5]
            r12[r16] = r11
            android.animation.ObjectAnimator r10 = android.animation.ObjectAnimator.ofFloat(r2, r10, r12)
        Le2:
            r14.a(r8)
            r13.a(r10)
            r7.add(r8)
            r7.add(r10)
            float r8 = r9.width()
            float r10 = r9.height()
            C4.f r11 = r6.f55362b
            float r11 = r0.A(r1, r2, r11)
            C4.f r12 = r6.f55362b
            float r12 = r0.B(r1, r2, r12)
            android.util.Pair r13 = z(r11, r12, r3, r6)
            java.lang.Object r14 = r13.first
            Xe.i r14 = (Xe.i) r14
            java.lang.Object r13 = r13.second
            Xe.i r13 = (Xe.i) r13
            android.util.Property r5 = android.view.View.TRANSLATION_X
            if (r3 == 0) goto L118
        L112:
            r19 = r11
            r20 = r12
            r11 = 1
            goto L11b
        L118:
            float r11 = r0.f55356g
            goto L112
        L11b:
            float[] r12 = new float[r11]
            r12[r16] = r19
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r1, r5, r12)
            android.util.Property r12 = android.view.View.TRANSLATION_Y
            if (r3 == 0) goto L128
            goto L12c
        L128:
            float r3 = r0.f55357h
            r20 = r3
        L12c:
            float[] r3 = new float[r11]
            r3[r16] = r20
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r1, r12, r3)
            r14.a(r5)
            r13.a(r3)
            r7.add(r5)
            r7.add(r3)
            boolean r3 = r2 instanceof p207jf.e
            if (r3 == 0) goto L148
            boolean r5 = r1 instanceof android.widget.ImageView
            if (r5 != 0) goto L14b
        L148:
            r5 = r18
            goto L199
        L14b:
            r5 = r2
            jf.e r5 = (p207jf.e) r5
            r11 = r1
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            android.graphics.drawable.Drawable r11 = r11.getDrawable()
            if (r11 != 0) goto L158
            goto L148
        L158:
            r11.mutate()
            r12 = 255(0xff, float:3.57E-43)
            if (r26 == 0) goto L16f
            if (r27 != 0) goto L164
            r11.setAlpha(r12)
        L164:
            Xe.e r12 = Xe.e.f26362a
            int[] r13 = new int[]{r16}
            android.animation.ObjectAnimator r12 = android.animation.ObjectAnimator.ofInt(r11, r12, r13)
            goto L179
        L16f:
            Xe.e r13 = Xe.e.f26362a
            int[] r12 = new int[]{r12}
            android.animation.ObjectAnimator r12 = android.animation.ObjectAnimator.ofInt(r11, r13, r12)
        L179:
            com.google.android.material.transformation.a r13 = new com.google.android.material.transformation.a
            r13.<init>(r2)
            r12.addUpdateListener(r13)
            Xe.h r13 = r6.f55361a
            java.lang.String r14 = "iconFade"
            Xe.i r13 = r13.f(r14)
            r13.a(r12)
            r7.add(r12)
            com.google.android.material.transformation.b r12 = new com.google.android.material.transformation.b
            r12.<init>(r5, r11)
            r5 = r18
            r5.add(r12)
        L199:
            if (r3 != 0) goto L19f
            r18 = r3
            goto L2c8
        L19f:
            r11 = r2
            jf.e r11 = (p207jf.e) r11
            C4.f r12 = r6.f55362b
            r0.D(r1, r9)
            float r13 = r0.f55356g
            float r14 = r0.f55357h
            r9.offset(r13, r14)
            r0.D(r2, r15)
            float r12 = r0.A(r1, r2, r12)
            float r12 = -r12
            r13 = r17
            r15.offset(r12, r13)
            float r12 = r9.centerX()
            float r13 = r15.left
            float r12 = r12 - r13
            C4.f r13 = r6.f55362b
            r0.D(r1, r9)
            float r14 = r0.f55356g
            r18 = r3
            float r3 = r0.f55357h
            r9.offset(r14, r3)
            r0.D(r2, r15)
            float r0 = r0.B(r1, r2, r13)
            float r0 = -r0
            r13 = 0
            r15.offset(r13, r0)
            float r0 = r9.centerY()
            float r3 = r15.top
            float r0 = r0 - r3
            r3 = r1
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r3
            boolean r9 = r3.isLaidOut()
            if (r9 == 0) goto L1fc
            int r9 = r3.getWidth()
            int r13 = r3.getHeight()
            r14 = r16
            r4.set(r14, r14, r9, r13)
            r3.k(r4)
        L1fc:
            int r3 = r4.width()
            float r3 = (float) r3
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            Xe.h r4 = r6.f55361a
            java.lang.String r9 = "expansion"
            Xe.i r4 = r4.f(r9)
            r13 = 0
            if (r26 == 0) goto L24a
            if (r27 != 0) goto L21a
            jf.e$d r9 = new jf.e$d
            r9.<init>(r12, r0, r3)
            r11.setRevealInfo(r9)
        L21a:
            if (r27 == 0) goto L222
            jf.e$d r3 = r11.getRevealInfo()
            float r3 = r3.f61198c
        L222:
            float r8 = p242la.C5335f0.q(r12, r0, r8, r10)
            android.animation.AnimatorSet r8 = p207jf.b.a(r11, r12, r0, r8)
            com.google.android.material.transformation.c r9 = new com.google.android.material.transformation.c
            r9.<init>(r11)
            r8.addListener(r9)
            long r9 = r4.f26369a
            int r12 = (int) r12
            int r0 = (int) r0
            int r15 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r15 <= 0) goto L247
            android.animation.Animator r0 = android.view.ViewAnimationUtils.createCircularReveal(r2, r12, r0, r3, r3)
            r0.setStartDelay(r13)
            r0.setDuration(r9)
            r7.add(r0)
        L247:
            r15 = r11
            goto L2ba
        L24a:
            jf.e$d r8 = r11.getRevealInfo()
            float r8 = r8.f61198c
            android.animation.AnimatorSet r9 = p207jf.b.a(r11, r12, r0, r3)
            r20 = r13
            long r13 = r4.f26369a
            int r10 = (int) r12
            int r0 = (int) r0
            int r12 = (r13 > r20 ? 1 : (r13 == r20 ? 0 : -1))
            if (r12 <= 0) goto L26f
            android.animation.Animator r8 = android.view.ViewAnimationUtils.createCircularReveal(r2, r10, r0, r8, r8)
            r15 = r11
            r11 = r20
            r8.setStartDelay(r11)
            r8.setDuration(r13)
            r7.add(r8)
            goto L272
        L26f:
            r15 = r11
            r11 = r20
        L272:
            Xe.h r8 = r6.f55361a
            F.b0<java.lang.String, Xe.i> r8 = r8.f26367a
            int r13 = r8.f3590c
            r14 = 0
        L279:
            if (r14 >= r13) goto L29f
            java.lang.Object r20 = r8.l(r14)
            r21 = r8
            r8 = r20
            Xe.i r8 = (Xe.i) r8
            r20 = r13
            r23 = r14
            long r13 = r8.f26369a
            r22 = r9
            long r8 = r8.f26370b
            long r13 = r13 + r8
            long r11 = java.lang.Math.max(r11, r13)
            r19 = 1
            int r14 = r23 + 1
            r13 = r20
            r8 = r21
            r9 = r22
            goto L279
        L29f:
            r22 = r9
            long r8 = r4.f26369a
            long r13 = r4.f26370b
            long r8 = r8 + r13
            int r13 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r13 >= 0) goto L2b8
            android.animation.Animator r0 = android.view.ViewAnimationUtils.createCircularReveal(r2, r10, r0, r3, r3)
            r0.setStartDelay(r8)
            long r11 = r11 - r8
            r0.setDuration(r11)
            r7.add(r0)
        L2b8:
            r8 = r22
        L2ba:
            r4.a(r8)
            r7.add(r8)
            jf.a r0 = new jf.a
            r0.<init>(r15)
            r5.add(r0)
        L2c8:
            if (r18 != 0) goto L2cb
            goto L317
        L2cb:
            r0 = r2
            jf.e r0 = (p207jf.e) r0
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            android.content.res.ColorStateList r3 = x2.E.d.b(r1)
            if (r3 == 0) goto L2e3
            int[] r4 = r1.getDrawableState()
            int r8 = r3.getDefaultColor()
            int r3 = r3.getColorForState(r4, r8)
            goto L2e4
        L2e3:
            r3 = 0
        L2e4:
            r4 = 16777215(0xffffff, float:2.3509886E-38)
            r4 = r4 & r3
            if (r26 == 0) goto L2fa
            if (r27 != 0) goto L2ef
            r0.setCircularRevealScrimColor(r3)
        L2ef:
            jf.e$c r3 = jf.e.c.f61195a
            int[] r4 = new int[]{r4}
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofInt(r0, r3, r4)
            goto L304
        L2fa:
            jf.e$c r4 = jf.e.c.f61195a
            int[] r3 = new int[]{r3}
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofInt(r0, r4, r3)
        L304:
            Xe.c r3 = Xe.c.f26360a
            r0.setEvaluator(r3)
            Xe.h r3 = r6.f55361a
            java.lang.String r4 = "color"
            Xe.i r3 = r3.f(r4)
            r3.a(r0)
            r7.add(r0)
        L317:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 != 0) goto L31c
            goto L34e
        L31c:
            boolean r0 = r2 instanceof p207jf.e
            r0 = 2131363845(0x7f0a0805, float:1.834751E38)
            android.view.View r0 = r2.findViewById(r0)
            r3 = 0
            if (r0 == 0) goto L330
            boolean r4 = r0 instanceof android.view.ViewGroup
            if (r4 == 0) goto L34c
            r3 = r0
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            goto L34c
        L330:
            boolean r0 = r2 instanceof Jf.c
            if (r0 != 0) goto L33d
            boolean r0 = r2 instanceof Jf.b
            if (r0 == 0) goto L339
            goto L33d
        L339:
            r3 = r2
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            goto L34c
        L33d:
            r0 = r2
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r14 = 0
            android.view.View r0 = r0.getChildAt(r14)
            boolean r4 = r0 instanceof android.view.ViewGroup
            if (r4 == 0) goto L34c
            r3 = r0
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L34c:
            if (r3 != 0) goto L351
        L34e:
            r16 = 0
            goto L38d
        L351:
            if (r26 == 0) goto L370
            if (r27 != 0) goto L360
            Xe.d r0 = Xe.d.f26361a
            r17 = 0
            java.lang.Float r4 = java.lang.Float.valueOf(r17)
            r0.set(r3, r4)
        L360:
            Xe.d r0 = Xe.d.f26361a
            r11 = 1
            float[] r4 = new float[r11]
            r8 = 1065353216(0x3f800000, float:1.0)
            r16 = 0
            r4[r16] = r8
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r3, r0, r4)
            goto L37f
        L370:
            r11 = 1
            r16 = 0
            Xe.d r0 = Xe.d.f26361a
            float[] r4 = new float[r11]
            r17 = 0
            r4[r16] = r17
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r3, r0, r4)
        L37f:
            Xe.h r3 = r6.f55361a
            java.lang.String r4 = "contentFade"
            Xe.i r3 = r3.f(r4)
            r3.a(r0)
            r7.add(r0)
        L38d:
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            N5.b0.i(r0, r7)
            com.google.android.material.transformation.FabTransformationBehavior$a r3 = new com.google.android.material.transformation.FabTransformationBehavior$a
            r4 = r26
            r3.<init>(r2, r1, r4)
            r0.addListener(r3)
            int r1 = r5.size()
            r4 = r16
        L3a5:
            if (r4 >= r1) goto L3b5
            java.lang.Object r2 = r5.get(r4)
            android.animation.Animator$AnimatorListener r2 = (android.animation.Animator.AnimatorListener) r2
            r0.addListener(r2)
            r19 = 1
            int r4 = r4 + 1
            goto L3a5
        L3b5:
            return r0
    }
}
