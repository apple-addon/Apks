package p605df;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p037Bf.C0385g;

/* JADX INFO: renamed from: df.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18147b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BottomSheetBehavior f58381a;

    public C18147b(BottomSheetBehavior bottomSheetBehavior) {
        this.f58381a = bottomSheetBehavior;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C0385g c0385g = this.f58381a.f55852j;
        if (c0385g != null) {
            c0385g.m668n(fFloatValue);
        }
    }
}
