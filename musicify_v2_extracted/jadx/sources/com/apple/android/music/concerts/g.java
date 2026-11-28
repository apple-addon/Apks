package com.apple.android.music.concerts;

import android.os.Bundle;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g extends C5267k implements p308oi.l<MediaEntity, Unit> {
    @Override // p308oi.l
    public final Unit invoke(MediaEntity mediaEntity) {
        MediaEntity p8 = mediaEntity;
        kotlin.jvm.internal.l.g(p8, "p0");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f42721g;
        concertDetailsFragment.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("KEY_ITEM_TARGET_TYPE_ORDINAL", ClickEvent.ClickTargetType.posterItem.ordinal());
        concertDetailsFragment.onLockupClicked(0, Bd.c.l(p8), bundle);
        return Unit.f62964a;
    }
}
