package com.apple.android.music.concerts;

import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m extends C5267k implements p308oi.l<p200j8.x, Unit> {
    @Override // p308oi.l
    public final Unit invoke(p200j8.x xVar) {
        ConcertHubFragment concertHubFragment = (ConcertHubFragment) this.receiver;
        int i10 = ConcertHubFragment.f42745d;
        concertHubFragment.t1().updateDates(xVar);
        return Unit.f62964a;
    }
}
