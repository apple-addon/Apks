package p395t5;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.a f76065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f76066b;

    public b(d dVar, d.a aVar) {
        this.f76066b = dVar;
        this.f76065a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        d dVar = this.f76066b;
        dVar.getClass();
        d.a aVar = this.f76065a;
        d.d(fFloatValue, aVar);
        dVar.a(fFloatValue, aVar, false);
        dVar.invalidateSelf();
    }
}
