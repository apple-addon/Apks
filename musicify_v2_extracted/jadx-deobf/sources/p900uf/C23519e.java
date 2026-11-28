package p900uf;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: uf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23519e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f78676a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC23518d f78677b;

    public C23519e(AbstractC23518d abstractC23518d, float f10) {
        this.f78677b = abstractC23518d;
        this.f78676a = f10;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int[] iArr = AbstractC23518d.f78638l0;
        this.f78677b.m29846e(fFloatValue, this.f78676a);
    }
}
