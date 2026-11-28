package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.widget.ActionMenuView f75038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.widget.ActionMenuView f75039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f75040c;

    public f(androidx.appcompat.widget.ActionMenuView r1, androidx.appcompat.widget.ActionMenuView r2) {
            r0 = this;
            r0.<init>()
            r0.f75038a = r1
            r0.f75039b = r2
            r1 = 2
            float[] r1 = new float[r1]
            r0.f75040c = r1
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r3) {
            r2 = this;
            java.lang.Object r3 = r3.getAnimatedValue()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            float[] r0 = r2.f75040c
            H1.a.g(r3, r0)
            androidx.appcompat.widget.ActionMenuView r3 = r2.f75038a
            if (r3 == 0) goto L19
            r1 = 0
            r1 = r0[r1]
            r3.setAlpha(r1)
        L19:
            androidx.appcompat.widget.ActionMenuView r2 = r2.f75039b
            if (r2 == 0) goto L23
            r3 = 1
            r3 = r0[r3]
            r2.setAlpha(r3)
        L23:
            return
    }
}
