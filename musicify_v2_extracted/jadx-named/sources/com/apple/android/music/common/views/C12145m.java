package com.apple.android.music.common.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12145m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public boolean f43819a = true;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f43820b;

    public C12145m(C4111l c4111l) {
        this.f43820b = c4111l;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        C19981l.m26525g(animation, "animation");
        this.f43819a = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        C19981l.m26525g(animation, "animation");
        animation.removeListener(this);
        C4111l c4111l = this.f43820b;
        if (c4111l.isActive()) {
            if (this.f43819a) {
                c4111l.resumeWith(Unit.f64582a);
            } else {
                c4111l.mo6231q(null);
            }
        }
    }
}
