package com.apple.android.music.replayinapp;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14514g extends C19980k implements InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> {
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(Integer num, List<? extends MediaEntity> list, Bundle bundle) {
        List<? extends MediaEntity> p8 = list;
        C19981l.m26525g(p8, "p1");
        ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) this.receiver;
        int i10 = ReplayInAppFragment.f49762e;
        replayInAppFragment.onLockupLongClicked(num.intValue(), p8, bundle);
        return Unit.f64582a;
    }
}
