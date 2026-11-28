package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.fragment.app.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC2865m implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0.b f31096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2861i f31097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f31098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2861i.a f31099d;

    public AnimationAnimationListenerC2865m(View view, C2861i.a aVar, C2861i c2861i, d0.b bVar) {
        this.f31096a = bVar;
        this.f31097b = c2861i;
        this.f31098c = view;
        this.f31099d = aVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        final C2861i c2861i = this.f31097b;
        ViewGroup viewGroup = c2861i.f31052a;
        final C2861i.a aVar = this.f31099d;
        final View view = this.f31098c;
        viewGroup.post(new Runnable() { // from class: androidx.fragment.app.l
            @Override // java.lang.Runnable
            public final void run() {
                C2861i this$0 = c2861i;
                kotlin.jvm.internal.l.g(this$0, "this$0");
                C2861i.a animationInfo = aVar;
                kotlin.jvm.internal.l.g(animationInfo, "$animationInfo");
                this$0.f31052a.endViewTransition(view);
                animationInfo.a();
            }
        });
        if (G.M(2)) {
            Objects.toString(this.f31096a);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        if (G.M(2)) {
            Objects.toString(this.f31096a);
        }
    }
}
