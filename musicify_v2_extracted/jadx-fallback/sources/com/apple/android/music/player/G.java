package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.A.a f45954a;

    public G(com.apple.android.music.player.A.a r1) {
            r0 = this;
            r0.f45954a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.player.A$a r1 = r1.f45954a
            r2 = 0
            r1.f45861C = r2
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r2) {
            r1 = this;
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.player.A$a r1 = r1.f45954a
            r1.f45861C = r2
            return
    }
}
