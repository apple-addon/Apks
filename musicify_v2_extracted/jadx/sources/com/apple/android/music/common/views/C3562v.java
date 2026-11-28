package com.apple.android.music.common.views;

import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3562v implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.databinding.h f42670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3563w f42671b;

    public C3562v(androidx.databinding.h hVar, C3563w c3563w) {
        this.f42670a = hVar;
        this.f42671b = c3563w;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f42670a.removeOnPropertyChangedCallback(this.f42671b);
        return Unit.f62964a;
    }
}
