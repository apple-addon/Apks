package androidx.mediarouter.app;

import android.view.animation.Animation;

/* JADX INFO: renamed from: androidx.mediarouter.app.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC9253h implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC9254i f32680a;

    public AnimationAnimationListenerC9253h(DialogC9254i dialogC9254i) {
        this.f32680a = dialogC9254i;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f32680a.m13062j(true);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
