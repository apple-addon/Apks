package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2863k extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.C2861i f31088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f31089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f31090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.d0.b f31091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.C2861i.a f31092e;

    public C2863k(androidx.fragment.app.C2861i r1, android.view.View r2, boolean r3, androidx.fragment.app.d0.b r4, androidx.fragment.app.C2861i.a r5) {
            r0 = this;
            r0.f31088a = r1
            r0.f31089b = r2
            r0.f31090c = r3
            r0.f31091d = r4
            r0.f31092e = r5
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r4) {
            r3 = this;
            java.lang.String r0 = "anim"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.fragment.app.i r4 = r3.f31088a
            android.view.ViewGroup r4 = r4.f31052a
            android.view.View r0 = r3.f31089b
            r4.endViewTransition(r0)
            boolean r4 = r3.f31090c
            androidx.fragment.app.d0$b r1 = r3.f31091d
            if (r4 == 0) goto L1e
            androidx.fragment.app.d0$b$b r4 = r1.f31058a
            java.lang.String r2 = "viewToAnimate"
            kotlin.jvm.internal.l.f(r0, r2)
            r4.a(r0)
        L1e:
            androidx.fragment.app.i$a r3 = r3.f31092e
            r3.a()
            r3 = 2
            boolean r3 = androidx.fragment.app.G.M(r3)
            if (r3 == 0) goto L2d
            java.util.Objects.toString(r1)
        L2d:
            return
    }
}
