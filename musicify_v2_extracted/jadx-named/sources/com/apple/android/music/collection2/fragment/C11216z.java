package com.apple.android.music.collection2.fragment;

import android.content.Context;
import bi.C10056H;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p035Bd.C0354c;
import p730k7.C19688f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11216z extends C19980k implements InterfaceC21222a<Unit> {
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        AlbumPageFragment albumPageFragment = (AlbumPageFragment) this.receiver;
        int i10 = AlbumPageFragment.f40849k;
        Context context = albumPageFragment.getContext();
        if (context != null) {
            String str = C19688f.f63488a;
            EnumC13331b.m16925x(context, C0354c.m568l(C10056H.m14324s(new Pair("id", str), new Pair("locationType", ClickEvent.ClickTargetType.bubbleTip), new Pair("name", str))));
        }
        albumPageFragment.m15607y1().getClassicalHelper().mo26269b();
        return Unit.f64582a;
    }
}
