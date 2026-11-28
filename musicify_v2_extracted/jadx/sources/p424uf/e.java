package p424uf;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f76921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f76922b;

    public e(d dVar, float f10) {
        this.f76922b = dVar;
        this.f76921a = f10;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int[] iArr = d.f76884l0;
        this.f76922b.e(fFloatValue, this.f76921a);
    }
}
