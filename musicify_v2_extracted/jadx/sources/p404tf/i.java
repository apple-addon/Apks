package p404tf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f76273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f76275c;

    public i(j jVar, boolean z10, int i10) {
        this.f76275c = jVar;
        this.f76273a = z10;
        this.f76274b = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        j jVar = this.f76275c;
        jVar.f76251b.setTranslationX(0.0f);
        jVar.c(0.0f, this.f76274b, this.f76273a);
    }
}
