package com.apple.android.music.concerts;

import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p710j8.C19329C;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.concerts.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12268o extends C19980k implements InterfaceC21233l<C19329C, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C19329C c19329c) {
        C19329C p8 = c19329c;
        C19981l.m26525g(p8, "p0");
        ConcertHubFragment concertHubFragment = (ConcertHubFragment) this.receiver;
        int i10 = ConcertHubFragment.f43952d;
        concertHubFragment.m16212t1().dismissLocationTooltip(p8);
        return Unit.f64582a;
    }
}
