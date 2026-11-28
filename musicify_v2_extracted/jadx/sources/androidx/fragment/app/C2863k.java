package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.fragment.app.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2863k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2861i f31088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f31089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f31090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0.b f31091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2861i.a f31092e;

    public C2863k(C2861i c2861i, View view, boolean z10, d0.b bVar, C2861i.a aVar) {
        this.f31088a = c2861i;
        this.f31089b = view;
        this.f31090c = z10;
        this.f31091d = bVar;
        this.f31092e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator anim) {
        kotlin.jvm.internal.l.g(anim, "anim");
        ViewGroup viewGroup = this.f31088a.f31052a;
        View viewToAnimate = this.f31089b;
        viewGroup.endViewTransition(viewToAnimate);
        boolean z10 = this.f31090c;
        d0.b bVar = this.f31091d;
        if (z10) {
            d0.b.EnumC0356b enumC0356b = bVar.f31058a;
            kotlin.jvm.internal.l.f(viewToAnimate, "viewToAnimate");
            enumC0356b.a(viewToAnimate);
        }
        this.f31092e.a();
        if (G.M(2)) {
            Objects.toString(bVar);
        }
    }
}
