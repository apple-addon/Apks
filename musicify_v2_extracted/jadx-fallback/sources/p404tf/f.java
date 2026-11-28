package p404tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p404tf.a<android.view.View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f76264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f76265h;

    public f(android.view.View r2) {
            r1 = this;
            r1.<init>(r2)
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131165771(0x7f07024b, float:1.7945769E38)
            float r0 = r2.getDimension(r0)
            r1.f76264g = r0
            r0 = 2131165772(0x7f07024c, float:1.794577E38)
            float r2 = r2.getDimension(r0)
            r1.f76265h = r2
            return
    }

    public final android.animation.AnimatorSet a() {
            r8 = this;
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            android.util.Property r1 = android.view.View.SCALE_X
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            float[] r4 = new float[r3]
            r5 = 0
            r4[r5] = r2
            V extends android.view.View r8 = r8.f76251b
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r8, r1, r4)
            android.util.Property r4 = android.view.View.SCALE_Y
            float[] r6 = new float[r3]
            r6[r5] = r2
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r8, r4, r6)
            r6 = 2
            android.animation.Animator[] r6 = new android.animation.Animator[r6]
            r6[r5] = r1
            r6[r3] = r4
            r0.playTogether(r6)
            boolean r1 = r8 instanceof android.view.ViewGroup
            if (r1 == 0) goto L4d
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            r1 = r5
        L30:
            int r4 = r8.getChildCount()
            if (r1 >= r4) goto L4d
            android.view.View r4 = r8.getChildAt(r1)
            android.util.Property r6 = android.view.View.SCALE_Y
            float[] r7 = new float[r3]
            r7[r5] = r2
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r4, r6, r7)
            android.animation.Animator[] r6 = new android.animation.Animator[r3]
            r6[r5] = r4
            r0.playTogether(r6)
            int r1 = r1 + r3
            goto L30
        L4d:
            o3.b r8 = new o3.b
            r8.<init>()
            r0.setInterpolator(r8)
            return r0
    }

    public final void b(float r7) {
            r6 = this;
            android.animation.TimeInterpolator r0 = r6.f76250a
            float r7 = r0.getInterpolation(r7)
            V extends android.view.View r0 = r6.f76251b
            int r1 = r0.getWidth()
            float r1 = (float) r1
            int r2 = r0.getHeight()
            float r2 = (float) r2
            r3 = 0
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L61
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 > 0) goto L1c
            goto L61
        L1c:
            float r4 = r6.f76264g
            float r4 = r4 / r1
            float r6 = r6.f76265h
            float r6 = r6 / r2
            float r1 = Xe.b.a(r3, r4, r7)
            float r6 = Xe.b.a(r3, r6, r7)
            r7 = 1065353216(0x3f800000, float:1.0)
            float r1 = r7 - r1
            float r6 = r7 - r6
            r0.setScaleX(r1)
            r0.setPivotY(r2)
            r0.setScaleY(r6)
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L61
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r2 = 0
        L40:
            int r4 = r0.getChildCount()
            if (r2 >= r4) goto L61
            android.view.View r4 = r0.getChildAt(r2)
            int r5 = r4.getTop()
            int r5 = -r5
            float r5 = (float) r5
            r4.setPivotY(r5)
            int r5 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r5 == 0) goto L5a
            float r5 = r1 / r6
            goto L5b
        L5a:
            r5 = r7
        L5b:
            r4.setScaleY(r5)
            int r2 = r2 + 1
            goto L40
        L61:
            return
    }
}
