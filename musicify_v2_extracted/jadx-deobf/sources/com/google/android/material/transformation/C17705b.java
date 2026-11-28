package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import p716jf.InterfaceC19541e;

/* JADX INFO: renamed from: com.google.android.material.transformation.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17705b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC19541e f56842a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Drawable f56843b;

    public C17705b(InterfaceC19541e interfaceC19541e, Drawable drawable) {
        this.f56842a = interfaceC19541e;
        this.f56843b = drawable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f56842a.setCircularRevealOverlayDrawable(null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f56842a.setCircularRevealOverlayDrawable(this.f56843b);
    }
}
