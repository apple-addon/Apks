package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.p.f f33581a;

    public r(androidx.recyclerview.widget.p.f r1) {
            r0 = this;
            r0.<init>()
            r0.f33581a = r1
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r1) {
            r0 = this;
            float r1 = r1.getAnimatedFraction()
            androidx.recyclerview.widget.p$f r0 = r0.f33581a
            r0.f33577y = r1
            return
    }
}
