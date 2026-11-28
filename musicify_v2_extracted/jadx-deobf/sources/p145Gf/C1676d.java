package p145Gf;

import android.animation.ValueAnimator;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: renamed from: Gf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1676d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5450b;

    public /* synthetic */ C1676d(Object obj, int i10) {
        this.f5449a = i10;
        this.f5450b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f5449a;
        Object obj = this.f5450b;
        switch (i10) {
            case 0:
                C1679g c1679g = (C1679g) obj;
                c1679g.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CheckableImageButton checkableImageButton = c1679g.f5491d;
                checkableImageButton.setScaleX(fFloatValue);
                checkableImageButton.setScaleY(fFloatValue);
                break;
            default:
                PlaylistPageController.animateNonUberHeader$lambda$168((View[]) obj, valueAnimator);
                break;
        }
    }
}
