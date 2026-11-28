package com.apple.android.music.common.views;

import com.apple.android.music.player.C3890e;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.views.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3538f implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3542h f42583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3540g f42584b;

    public C3538f(C3542h c3542h, C3540g c3540g) {
        this.f42583a = c3542h;
        this.f42584b = c3540g;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        C3890e.G(this.f42583a);
        C3890e.H(this.f42584b);
        return Unit.f62964a;
    }
}
