package com.apple.android.music.collection2.fragment;

import android.content.Context;
import com.apple.android.music.figarometrics.events.ClickEvent;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z extends C5267k implements p308oi.a<Unit> {
    @Override // p308oi.a
    public final Unit invoke() {
        AlbumPageFragment albumPageFragment = (AlbumPageFragment) this.receiver;
        int i10 = AlbumPageFragment.f39671k;
        Context context = albumPageFragment.getContext();
        if (context != null) {
            String str = p220k7.f.f61884a;
            com.apple.android.music.metrics.b.x(context, Bd.c.l(H.s(new Pair("id", str), new Pair("locationType", ClickEvent.ClickTargetType.bubbleTip), new Pair("name", str))));
        }
        albumPageFragment.y1().getClassicalHelper().b();
        return Unit.f62964a;
    }
}
