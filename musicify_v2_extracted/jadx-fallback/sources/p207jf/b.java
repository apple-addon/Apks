package p207jf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static android.animation.AnimatorSet a(p207jf.e r3, float r4, float r5, float r6) {
            jf.e$b r0 = jf.e.b.f61194a
            jf.e$a r1 = jf.e.a.f61192b
            jf.e$d r2 = new jf.e$d
            r2.<init>(r4, r5, r6)
            jf.e$d[] r2 = new jf.e.d[]{r2}
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofObject(r3, r0, r1, r2)
            jf.e$d r1 = r3.getRevealInfo()
            if (r1 == 0) goto L33
            float r1 = r1.f61198c
            android.view.View r3 = (android.view.View) r3
            int r4 = (int) r4
            int r5 = (int) r5
            android.animation.Animator r3 = android.view.ViewAnimationUtils.createCircularReveal(r3, r4, r5, r1, r6)
            android.animation.AnimatorSet r4 = new android.animation.AnimatorSet
            r4.<init>()
            r5 = 2
            android.animation.Animator[] r5 = new android.animation.Animator[r5]
            r6 = 0
            r5[r6] = r0
            r6 = 1
            r5[r6] = r3
            r4.playTogether(r5)
            return r4
        L33:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Caller must set a non-null RevealInfo before calling this."
            r3.<init>(r4)
            throw r3
    }
}
