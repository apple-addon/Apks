package com.apple.android.music.concerts;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.concerts.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12255b extends C19980k implements InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> {
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(Integer num, List<? extends MediaEntity> list, Bundle bundle) {
        List<? extends MediaEntity> p8 = list;
        C19981l.m26525g(p8, "p1");
        ArtistConcertRoomFragment artistConcertRoomFragment = (ArtistConcertRoomFragment) this.receiver;
        int i10 = ArtistConcertRoomFragment.f43906d;
        artistConcertRoomFragment.onLockupLongClicked(num.intValue(), p8, bundle);
        return Unit.f64582a;
    }
}
