package p404tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends p404tf.a<android.view.View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f76276g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f76277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f76278i;

    public j(android.view.View r2) {
            r1 = this;
            r1.<init>(r2)
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131165776(0x7f070250, float:1.7945779E38)
            float r0 = r2.getDimension(r0)
            r1.f76276g = r0
            r0 = 2131165775(0x7f07024f, float:1.7945777E38)
            float r0 = r2.getDimension(r0)
            r1.f76277h = r0
            r0 = 2131165777(0x7f070251, float:1.794578E38)
            float r2 = r2.getDimension(r0)
            r1.f76278i = r2
            return
    }

    public final void a() {
            r9 = this;
            r0 = 0
            r1 = 1
            e.b r2 = r9.f76255f
            r3 = 0
            r9.f76255f = r3
            if (r2 != 0) goto La
            return
        La:
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            android.util.Property r3 = android.view.View.SCALE_X
            r4 = 1065353216(0x3f800000, float:1.0)
            float[] r5 = new float[r1]
            r5[r0] = r4
            V extends android.view.View r6 = r9.f76251b
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r6, r3, r5)
            android.util.Property r5 = android.view.View.SCALE_Y
            float[] r7 = new float[r1]
            r7[r0] = r4
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r6, r5, r7)
            r7 = 2
            android.animation.Animator[] r7 = new android.animation.Animator[r7]
            r7[r0] = r3
            r7[r1] = r5
            r2.playTogether(r7)
            boolean r3 = r6 instanceof android.view.ViewGroup
            if (r3 == 0) goto L55
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r3 = r0
        L38:
            int r5 = r6.getChildCount()
            if (r3 >= r5) goto L55
            android.view.View r5 = r6.getChildAt(r3)
            android.util.Property r7 = android.view.View.SCALE_Y
            float[] r8 = new float[r1]
            r8[r0] = r4
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r5, r7, r8)
            android.animation.Animator[] r7 = new android.animation.Animator[r1]
            r7[r0] = r5
            r2.playTogether(r7)
            int r3 = r3 + r1
            goto L38
        L55:
            int r9 = r9.f76254e
            long r0 = (long) r9
            r2.setDuration(r0)
            r2.start()
            return
    }

    public final void b(p089e.C4946b r9, int r10, android.animation.AnimatorListenerAdapter r11, android.animation.ValueAnimator.AnimatorUpdateListener r12) {
            r8 = this;
            r0 = 0
            r1 = 1
            int r2 = r9.f56991d
            if (r2 != 0) goto L8
            r2 = r1
            goto L9
        L8:
            r2 = r0
        L9:
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            V extends android.view.View r3 = r8.f76251b
            int r4 = r3.getLayoutDirection()
            int r4 = android.view.Gravity.getAbsoluteGravity(r10, r4)
            r5 = 3
            r4 = r4 & r5
            if (r4 != r5) goto L1b
            r4 = r1
            goto L1c
        L1b:
            r4 = r0
        L1c:
            int r5 = r3.getWidth()
            float r5 = (float) r5
            float r6 = r3.getScaleX()
            float r6 = r6 * r5
            android.view.ViewGroup$LayoutParams r5 = r3.getLayoutParams()
            boolean r7 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r7 == 0) goto L38
            android.view.ViewGroup$MarginLayoutParams r5 = (android.view.ViewGroup.MarginLayoutParams) r5
            if (r4 == 0) goto L35
            int r5 = r5.leftMargin
            goto L39
        L35:
            int r5 = r5.rightMargin
            goto L39
        L38:
            r5 = r0
        L39:
            float r5 = (float) r5
            float r6 = r6 + r5
            android.util.Property r5 = android.view.View.TRANSLATION_X
            if (r4 == 0) goto L40
            float r6 = -r6
        L40:
            float[] r1 = new float[r1]
            r1[r0] = r6
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r3, r5, r1)
            if (r12 == 0) goto L4d
            r0.addUpdateListener(r12)
        L4d:
            o3.b r12 = new o3.b
            r12.<init>()
            r0.setInterpolator(r12)
            int r12 = r8.f76253d
            float r9 = r9.f56990c
            int r1 = r8.f76252c
            int r9 = Xe.b.c(r9, r1, r12)
            long r3 = (long) r9
            r0.setDuration(r3)
            tf.i r9 = new tf.i
            r9.<init>(r8, r2, r10)
            r0.addListener(r9)
            r0.addListener(r11)
            r0.start()
            return
    }

    public final void c(float r11, int r12, boolean r13) {
            r10 = this;
            r0 = 1
            android.animation.TimeInterpolator r1 = r10.f76250a
            float r11 = r1.getInterpolation(r11)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            V extends android.view.View r1 = r10.f76251b
            int r2 = r1.getLayoutDirection()
            int r12 = android.view.Gravity.getAbsoluteGravity(r12, r2)
            r2 = 3
            r12 = r12 & r2
            r3 = 0
            if (r12 != r2) goto L1a
            r12 = r0
            goto L1b
        L1a:
            r12 = r3
        L1b:
            if (r13 != r12) goto L1f
            r13 = r0
            goto L20
        L1f:
            r13 = r3
        L20:
            int r2 = r1.getWidth()
            int r4 = r1.getHeight()
            float r5 = (float) r2
            r6 = 0
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r7 <= 0) goto La4
            float r4 = (float) r4
            int r7 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r7 > 0) goto L35
            goto La4
        L35:
            float r7 = r10.f76276g
            float r7 = r7 / r5
            float r8 = r10.f76277h
            float r8 = r8 / r5
            float r10 = r10.f76278i
            float r10 = r10 / r4
            if (r12 == 0) goto L41
            r5 = r6
        L41:
            r1.setPivotX(r5)
            if (r13 == 0) goto L47
            goto L48
        L47:
            float r8 = -r7
        L48:
            float r4 = Xe.b.a(r6, r8, r11)
            r5 = 1065353216(0x3f800000, float:1.0)
            float r7 = r4 + r5
            r1.setScaleX(r7)
            float r10 = Xe.b.a(r6, r10, r11)
            float r10 = r5 - r10
            r1.setScaleY(r10)
            boolean r11 = r1 instanceof android.view.ViewGroup
            if (r11 == 0) goto La4
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L62:
            int r11 = r1.getChildCount()
            if (r3 >= r11) goto La4
            android.view.View r11 = r1.getChildAt(r3)
            if (r12 == 0) goto L7b
            int r8 = r11.getRight()
            int r8 = r2 - r8
            int r9 = r11.getWidth()
            int r9 = r9 + r8
            float r8 = (float) r9
            goto L81
        L7b:
            int r8 = r11.getLeft()
            int r8 = -r8
            float r8 = (float) r8
        L81:
            r11.setPivotX(r8)
            int r8 = r11.getTop()
            int r8 = -r8
            float r8 = (float) r8
            r11.setPivotY(r8)
            if (r13 == 0) goto L92
            float r8 = r5 - r4
            goto L93
        L92:
            r8 = r5
        L93:
            int r9 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r9 == 0) goto L9b
            float r9 = r7 / r10
            float r9 = r9 * r8
            goto L9c
        L9b:
            r9 = r5
        L9c:
            r11.setScaleX(r8)
            r11.setScaleY(r9)
            int r3 = r3 + r0
            goto L62
        La4:
            return
    }
}
