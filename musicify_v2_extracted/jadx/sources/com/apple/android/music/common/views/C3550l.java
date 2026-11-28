package com.apple.android.music.common.views;

import android.animation.Animator;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3550l implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f42608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Animator f42609b;

    public C3550l(Animator animator, boolean z10) {
        this.f42608a = z10;
        this.f42609b = animator;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        Animator animator = this.f42609b;
        if (this.f42608a) {
            animator.cancel();
        } else {
            animator.end();
        }
        return Unit.f62964a;
    }
}
