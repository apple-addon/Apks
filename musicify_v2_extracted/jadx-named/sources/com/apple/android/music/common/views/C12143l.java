package com.apple.android.music.common.views;

import android.animation.Animator;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12143l implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f43814a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Animator f43815b;

    public C12143l(Animator animator, boolean z10) {
        this.f43814a = z10;
        this.f43815b = animator;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        Animator animator = this.f43815b;
        if (this.f43814a) {
            animator.cancel();
        } else {
            animator.end();
        }
        return Unit.f64582a;
    }
}
