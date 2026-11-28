package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationAnimationListenerC2865m implements android.view.animation.Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.d0.b f31096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.C2861i f31097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.view.View f31098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.C2861i.a f31099d;

    public AnimationAnimationListenerC2865m(android.view.View r1, androidx.fragment.app.C2861i.a r2, androidx.fragment.app.C2861i r3, androidx.fragment.app.d0.b r4) {
            r0 = this;
            r0.<init>()
            r0.f31096a = r4
            r0.f31097b = r3
            r0.f31098c = r1
            r0.f31099d = r2
            return
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(android.view.animation.Animation r5) {
            r4 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r5, r0)
            androidx.fragment.app.i r5 = r4.f31097b
            android.view.ViewGroup r0 = r5.f31052a
            androidx.fragment.app.l r1 = new androidx.fragment.app.l
            androidx.fragment.app.i$a r2 = r4.f31099d
            android.view.View r3 = r4.f31098c
            r1.<init>(r5, r3, r2)
            r0.post(r1)
            r5 = 2
            boolean r5 = androidx.fragment.app.G.M(r5)
            if (r5 == 0) goto L21
            androidx.fragment.app.d0$b r4 = r4.f31096a
            java.util.Objects.toString(r4)
        L21:
            return
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(android.view.animation.Animation r1) {
            r0 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(android.view.animation.Animation r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 2
            boolean r2 = androidx.fragment.app.G.M(r2)
            if (r2 == 0) goto L11
            androidx.fragment.app.d0$b r1 = r1.f31096a
            java.util.Objects.toString(r1)
        L11:
            return
    }
}
