package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import p716jf.InterfaceC19541e;

/* JADX INFO: renamed from: com.google.android.material.transformation.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17706c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC19541e f56844a;

    public C17706c(InterfaceC19541e interfaceC19541e) {
        this.f56844a = interfaceC19541e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        InterfaceC19541e interfaceC19541e = this.f56844a;
        InterfaceC19541e.d revealInfo = interfaceC19541e.getRevealInfo();
        revealInfo.f62787c = Float.MAX_VALUE;
        interfaceC19541e.setRevealInfo(revealInfo);
    }
}
