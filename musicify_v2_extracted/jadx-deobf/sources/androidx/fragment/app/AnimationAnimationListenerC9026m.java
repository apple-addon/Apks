package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: androidx.fragment.app.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC9026m implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9015d0.b f31558a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9022i f31559b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f31560c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9022i.a f31561d;

    public AnimationAnimationListenerC9026m(View view, C9022i.a aVar, C9022i c9022i, AbstractC9015d0.b bVar) {
        this.f31558a = bVar;
        this.f31559b = c9022i;
        this.f31560c = view;
        this.f31561d = aVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        C19981l.m26525g(animation, "animation");
        final C9022i c9022i = this.f31559b;
        ViewGroup viewGroup = c9022i.f31514a;
        final C9022i.a aVar = this.f31561d;
        final View view = this.f31560c;
        viewGroup.post(new Runnable() { // from class: androidx.fragment.app.l
            @Override // java.lang.Runnable
            public final void run() {
                C9022i this$0 = c9022i;
                C19981l.m26525g(this$0, "this$0");
                C9022i.a animationInfo = aVar;
                C19981l.m26525g(animationInfo, "$animationInfo");
                this$0.f31514a.endViewTransition(view);
                animationInfo.m12327a();
            }
        });
        if (AbstractC8989G.m12151M(2)) {
            Objects.toString(this.f31558a);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        C19981l.m26525g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        C19981l.m26525g(animation, "animation");
        if (AbstractC8989G.m12151M(2)) {
            Objects.toString(this.f31558a);
        }
    }
}
