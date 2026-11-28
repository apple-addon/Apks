package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3562v implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.databinding.h f42670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.C3563w f42671b;

    public C3562v(androidx.databinding.h r1, com.apple.android.music.common.views.C3563w r2) {
            r0 = this;
            r0.<init>()
            r0.f42670a = r1
            r0.f42671b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            androidx.databinding.h r1 = r0.f42670a
            com.apple.android.music.common.views.w r0 = r0.f42671b
            r1.removeOnPropertyChangedCallback(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
