package com.apple.android.music.concerts;

import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.concerts.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12260g extends C19980k implements InterfaceC21233l<MediaEntity, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(MediaEntity mediaEntity) {
        MediaEntity p8 = mediaEntity;
        C19981l.m26525g(p8, "p0");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f43928g;
        concertDetailsFragment.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", ClickEvent.ClickTargetType.posterItem.ordinal());
        concertDetailsFragment.onLockupClicked(0, C0354c.m568l(p8), bundle);
        return Unit.f64582a;
    }
}
