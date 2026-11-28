package com.apple.android.music.common.views;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p054c8.j f42646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3559s f42647b;

    public r(p054c8.j jVar, C3559s c3559s) {
        this.f42646a = jVar;
        this.f42647b = c3559s;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f42646a.removeModelBuildListener(this.f42647b);
        return Unit.f62964a;
    }
}
