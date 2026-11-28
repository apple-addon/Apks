package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: androidx.fragment.app.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9024k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9022i f31550a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f31551b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f31552c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC9015d0.b f31553d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9022i.a f31554e;

    public C9024k(C9022i c9022i, View view, boolean z10, AbstractC9015d0.b bVar, C9022i.a aVar) {
        this.f31550a = c9022i;
        this.f31551b = view;
        this.f31552c = z10;
        this.f31553d = bVar;
        this.f31554e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator anim) {
        C19981l.m26525g(anim, "anim");
        ViewGroup viewGroup = this.f31550a.f31514a;
        View viewToAnimate = this.f31551b;
        viewGroup.endViewTransition(viewToAnimate);
        boolean z10 = this.f31552c;
        AbstractC9015d0.b bVar = this.f31553d;
        if (z10) {
            AbstractC9015d0.b.EnumC26089b enumC26089b = bVar.f31520a;
            C19981l.m26524f(viewToAnimate, "viewToAnimate");
            enumC26089b.m12321a(viewToAnimate);
        }
        this.f31554e.m12327a();
        if (AbstractC8989G.m12151M(2)) {
            Objects.toString(bVar);
        }
    }
}
