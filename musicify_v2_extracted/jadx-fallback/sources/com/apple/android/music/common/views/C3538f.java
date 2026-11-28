package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3538f implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.C3542h f42583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.C3540g f42584b;

    public C3538f(com.apple.android.music.common.views.C3542h r1, com.apple.android.music.common.views.C3540g r2) {
            r0 = this;
            r0.<init>()
            r0.f42583a = r1
            r0.f42584b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.common.views.h r1 = r0.f42583a
            com.apple.android.music.player.C3890e.G(r1)
            com.apple.android.music.common.views.g r0 = r0.f42584b
            com.apple.android.music.player.C3890e.H(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
