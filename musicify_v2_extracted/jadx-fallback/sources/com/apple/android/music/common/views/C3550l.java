package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3550l implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f42608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.animation.Animator f42609b;

    public C3550l(android.animation.Animator r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f42608a = r2
            r0.f42609b = r1
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            android.animation.Animator r1 = r0.f42609b
            boolean r0 = r0.f42608a
            if (r0 == 0) goto Lc
            r1.cancel()
            goto Lf
        Lc:
            r1.end()
        Lf:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
