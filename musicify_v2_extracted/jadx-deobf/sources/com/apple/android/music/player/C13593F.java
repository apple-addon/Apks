package com.apple.android.music.player;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.player.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13593F extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13583A.a f47218a;

    public C13593F(C13583A.a aVar) {
        this.f47218a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        C19981l.m26525g(animation, "animation");
        C13583A.a aVar = this.f47218a;
        aVar.f47124C = null;
        aVar.f47126E = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        C19981l.m26525g(animation, "animation");
        C13583A.a aVar = this.f47218a;
        aVar.f47124C = animation;
        aVar.f47126E = true;
    }
}
