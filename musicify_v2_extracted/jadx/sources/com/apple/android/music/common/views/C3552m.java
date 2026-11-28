package com.apple.android.music.common.views;

import Nj.C1709l;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3552m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f42613a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f42614b;

    public C3552m(C1709l c1709l) {
        this.f42614b = c1709l;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        this.f42613a = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        animation.removeListener(this);
        C1709l c1709l = this.f42614b;
        if (c1709l.isActive()) {
            if (this.f42613a) {
                c1709l.resumeWith(Unit.f62964a);
            } else {
                c1709l.q(null);
            }
        }
    }
}
