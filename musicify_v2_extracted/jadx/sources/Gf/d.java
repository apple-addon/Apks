package Gf;

import android.animation.ValueAnimator;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5409b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f5408a = i10;
        this.f5409b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i10 = this.f5408a;
        Object obj = this.f5409b;
        switch (i10) {
            case 0:
                g gVar = (g) obj;
                gVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CheckableImageButton checkableImageButton = gVar.f5448d;
                checkableImageButton.setScaleX(fFloatValue);
                checkableImageButton.setScaleY(fFloatValue);
                break;
            default:
                PlaylistPageController.animateNonUberHeader$lambda$168((View[]) obj, valueAnimator);
                break;
        }
    }
}
