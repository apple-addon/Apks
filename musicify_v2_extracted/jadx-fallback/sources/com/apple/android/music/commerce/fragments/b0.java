package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f40233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.c0 f40234b;

    public b0(android.view.View r1, com.apple.android.music.commerce.fragments.c0 r2) {
            r0 = this;
            r0.<init>()
            r0.f40233a = r1
            r0.f40234b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            android.view.View r1 = r0.f40233a
            com.apple.android.music.commerce.fragments.c0 r0 = r0.f40234b
            r1.removeOnLayoutChangeListener(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
