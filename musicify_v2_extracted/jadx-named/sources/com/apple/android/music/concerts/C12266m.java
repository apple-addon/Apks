package com.apple.android.music.concerts;

import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p710j8.C19361x;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.concerts.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12266m extends C19980k implements InterfaceC21233l<C19361x, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C19361x c19361x) {
        ConcertHubFragment concertHubFragment = (ConcertHubFragment) this.receiver;
        int i10 = ConcertHubFragment.f43952d;
        concertHubFragment.m16212t1().updateDates(c19361x);
        return Unit.f64582a;
    }
}
