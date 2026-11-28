package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p054c8.j f42646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.C3559s f42647b;

    public r(p054c8.j r1, com.apple.android.music.common.views.C3559s r2) {
            r0 = this;
            r0.<init>()
            r0.f42646a = r1
            r0.f42647b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            c8.j r1 = r0.f42646a
            com.apple.android.music.common.views.s r0 = r0.f42647b
            r1.removeModelBuildListener(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
