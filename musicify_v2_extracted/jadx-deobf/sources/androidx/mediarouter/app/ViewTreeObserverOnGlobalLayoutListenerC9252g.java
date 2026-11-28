package androidx.mediarouter.app;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.HashSet;

/* JADX INFO: renamed from: androidx.mediarouter.app.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC9252g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC9254i f32679a;

    public ViewTreeObserverOnGlobalLayoutListenerC9252g(DialogC9254i dialogC9254i) {
        this.f32679a = dialogC9254i;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        DialogC9254i dialogC9254i = this.f32679a;
        dialogC9254i.f32717g0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = dialogC9254i.f32722j0;
        if (hashSet == null || hashSet.size() == 0) {
            dialogC9254i.m13062j(true);
            return;
        }
        AnimationAnimationListenerC9253h animationAnimationListenerC9253h = new AnimationAnimationListenerC9253h(dialogC9254i);
        int firstVisiblePosition = dialogC9254i.f32717g0.getFirstVisiblePosition();
        boolean z10 = false;
        for (int i10 = 0; i10 < dialogC9254i.f32717g0.getChildCount(); i10++) {
            View childAt = dialogC9254i.f32717g0.getChildAt(i10);
            if (dialogC9254i.f32722j0.contains(dialogC9254i.f32719h0.getItem(firstVisiblePosition + i10))) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(dialogC9254i.f32693K0);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                if (!z10) {
                    alphaAnimation.setAnimationListener(animationAnimationListenerC9253h);
                    z10 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(alphaAnimation);
            }
        }
    }
}
