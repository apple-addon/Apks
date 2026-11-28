package com.google.android.material.transformation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p207jf.e f55371a;

    public c(p207jf.e r1) {
            r0 = this;
            r0.f55371a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            jf.e r1 = r1.f55371a
            jf.e$d r2 = r1.getRevealInfo()
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r2.f61198c = r0
            r1.setRevealInfo(r2)
            return
    }
}
