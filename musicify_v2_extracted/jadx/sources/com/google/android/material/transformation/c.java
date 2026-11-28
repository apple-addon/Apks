package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import p207jf.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f55371a;

    public c(e eVar) {
        this.f55371a = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        e eVar = this.f55371a;
        e.d revealInfo = eVar.getRevealInfo();
        revealInfo.f61198c = Float.MAX_VALUE;
        eVar.setRevealInfo(revealInfo);
    }
}
