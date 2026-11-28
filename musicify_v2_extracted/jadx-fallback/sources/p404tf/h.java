package p404tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends p404tf.a<android.view.View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f76267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f76268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f76269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.graphics.Rect f76270j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.graphics.Rect f76271k;
    public java.lang.Integer l;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f76272a;

        public a(android.view.View r1) {
                r0 = this;
                r0.f76272a = r1
                r0.<init>()
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r1) {
                r0 = this;
                android.view.View r0 = r0.f76272a
                if (r0 == 0) goto L8
                r1 = 0
                r0.setVisibility(r1)
            L8:
                return
        }
    }

    public h(android.view.View r2) {
            r1 = this;
            r1.<init>(r2)
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131165774(0x7f07024e, float:1.7945775E38)
            float r0 = r2.getDimension(r0)
            r1.f76267g = r0
            r0 = 2131165773(0x7f07024d, float:1.7945773E38)
            float r2 = r2.getDimension(r0)
            r1.f76268h = r2
            return
    }

    public final android.animation.AnimatorSet a(android.view.View r10) {
            r9 = this;
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            android.util.Property r1 = android.view.View.SCALE_X
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            float[] r4 = new float[r3]
            r5 = 0
            r4[r5] = r2
            V extends android.view.View r9 = r9.f76251b
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r9, r1, r4)
            android.util.Property r4 = android.view.View.SCALE_Y
            float[] r6 = new float[r3]
            r6[r5] = r2
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r9, r4, r6)
            android.util.Property r4 = android.view.View.TRANSLATION_X
            r6 = 0
            float[] r7 = new float[r3]
            r7[r5] = r6
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r9, r4, r7)
            android.util.Property r7 = android.view.View.TRANSLATION_Y
            float[] r8 = new float[r3]
            r8[r5] = r6
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r9, r7, r8)
            r6 = 4
            android.animation.Animator[] r6 = new android.animation.Animator[r6]
            r6[r5] = r1
            r6[r3] = r2
            r1 = 2
            r6[r1] = r4
            r1 = 3
            r6[r1] = r9
            r0.playTogether(r6)
            tf.h$a r9 = new tf.h$a
            r9.<init>(r10)
            r0.addListener(r9)
            return r0
    }

    public final int b() {
            r6 = this;
            java.lang.Integer r0 = r6.l
            if (r0 != 0) goto L5f
            r0 = 2
            int[] r1 = new int[r0]
            V extends android.view.View r2 = r6.f76251b
            r2.getLocationOnScreen(r1)
            r3 = 1
            r1 = r1[r3]
            r4 = 0
            if (r1 != 0) goto L59
            int r1 = android.os.Build.VERSION.SDK_INT
            r5 = 31
            if (r1 < r5) goto L59
            android.view.WindowInsets r1 = r2.getRootWindowInsets()
            if (r1 == 0) goto L59
            android.view.RoundedCorner r2 = J3.C1360r0.b(r1, r4)
            if (r2 == 0) goto L29
            int r2 = A1.j.b(r2)
            goto L2a
        L29:
            r2 = r4
        L2a:
            android.view.RoundedCorner r3 = J3.C1360r0.b(r1, r3)
            if (r3 == 0) goto L35
            int r3 = A1.j.b(r3)
            goto L36
        L35:
            r3 = r4
        L36:
            int r2 = java.lang.Math.max(r2, r3)
            r3 = 3
            android.view.RoundedCorner r3 = J3.C1360r0.b(r1, r3)
            if (r3 == 0) goto L46
            int r3 = A1.j.b(r3)
            goto L47
        L46:
            r3 = r4
        L47:
            android.view.RoundedCorner r0 = J3.C1360r0.b(r1, r0)
            if (r0 == 0) goto L51
            int r4 = A1.j.b(r0)
        L51:
            int r0 = java.lang.Math.max(r3, r4)
            int r4 = java.lang.Math.max(r2, r0)
        L59:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r6.l = r0
        L5f:
            java.lang.Integer r6 = r6.l
            int r6 = r6.intValue()
            return r6
    }
}
