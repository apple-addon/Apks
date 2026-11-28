package com.apple.android.music.newtab;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.newtab.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13433c extends C19980k implements InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> {
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(Integer num, List<? extends MediaEntity> list, Bundle bundle) {
        List<? extends MediaEntity> p8 = list;
        C19981l.m26525g(p8, "p1");
        NewTabFragment newTabFragment = (NewTabFragment) this.receiver;
        int i10 = NewTabFragment.f46892c;
        newTabFragment.onLockupLongClicked(num.intValue(), p8, bundle);
        return Unit.f64582a;
    }
}
