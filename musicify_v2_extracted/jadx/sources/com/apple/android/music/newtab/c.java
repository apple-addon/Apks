package com.apple.android.music.newtab;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c extends C5267k implements q<Integer, List<? extends MediaEntity>, Bundle, Unit> {
    @Override // p308oi.q
    public final Unit invoke(Integer num, List<? extends MediaEntity> list, Bundle bundle) {
        List<? extends MediaEntity> p8 = list;
        l.g(p8, "p1");
        NewTabFragment newTabFragment = (NewTabFragment) this.receiver;
        int i10 = NewTabFragment.f45643c;
        newTabFragment.onLockupLongClicked(num.intValue(), p8, bundle);
        return Unit.f62964a;
    }
}
