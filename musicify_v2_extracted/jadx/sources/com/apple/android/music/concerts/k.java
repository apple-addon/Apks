package com.apple.android.music.concerts;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k extends C5267k implements p308oi.q<Integer, List<? extends MediaEntity>, Bundle, Unit> {
    @Override // p308oi.q
    public final Unit invoke(Integer num, List<? extends MediaEntity> list, Bundle bundle) {
        List<? extends MediaEntity> p8 = list;
        kotlin.jvm.internal.l.g(p8, "p1");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f42721g;
        concertDetailsFragment.onLockupLongClicked(num.intValue(), p8, bundle);
        return Unit.f62964a;
    }
}
