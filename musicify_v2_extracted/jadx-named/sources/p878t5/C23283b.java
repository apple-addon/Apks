package p878t5;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: t5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23283b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23285d.a f77809a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23285d f77810b;

    public C23283b(C23285d c23285d, C23285d.a aVar) {
        this.f77810b = c23285d;
        this.f77809a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C23285d c23285d = this.f77810b;
        c23285d.getClass();
        C23285d.a aVar = this.f77809a;
        C23285d.m29596d(fFloatValue, aVar);
        c23285d.m29597a(fFloatValue, aVar, false);
        c23285d.invalidateSelf();
    }
}
