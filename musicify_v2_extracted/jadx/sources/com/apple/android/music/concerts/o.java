package com.apple.android.music.concerts;

import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p200j8.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o extends C5267k implements p308oi.l<C, Unit> {
    @Override // p308oi.l
    public final Unit invoke(C c10) {
        C p8 = c10;
        kotlin.jvm.internal.l.g(p8, "p0");
        ConcertHubFragment concertHubFragment = (ConcertHubFragment) this.receiver;
        int i10 = ConcertHubFragment.f42745d;
        concertHubFragment.t1().dismissLocationTooltip(p8);
        return Unit.f62964a;
    }
}
