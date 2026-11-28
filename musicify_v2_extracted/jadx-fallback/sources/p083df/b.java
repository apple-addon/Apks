package p083df;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomsheet.BottomSheetBehavior f56872a;

    public b(com.google.android.material.bottomsheet.BottomSheetBehavior r1) {
            r0 = this;
            r0.<init>()
            r0.f56872a = r1
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r1) {
            r0 = this;
            java.lang.Object r1 = r1.getAnimatedValue()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = r0.f56872a
            Bf.g r0 = r0.f54403j
            if (r0 == 0) goto L13
            r0.n(r1)
        L13:
            return
    }
}
