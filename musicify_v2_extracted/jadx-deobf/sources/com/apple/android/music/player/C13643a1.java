package com.apple.android.music.player;

import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.utils.C15576n0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p170I.C2112g1;
import p196J4.C2806x;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.player.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13643a1 implements InterfaceC21233l<Boolean, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CollectionItemView f47604a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2806x f47605b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC9131C f47606c;

    public C13643a1(CollectionItemView collectionItemView, C2806x c2806x, InterfaceC9131C interfaceC9131C) {
        this.f47604a = collectionItemView;
        this.f47605b = c2806x;
        this.f47606c = interfaceC9131C;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Boolean bool) {
        if (bool.booleanValue()) {
            CollectionItemView collectionItemView = this.f47604a;
            String title = collectionItemView.getTitle();
            String artistName = ((PlaybackItem) collectionItemView).getArtistName();
            C19981l.m26525g(title, "title");
            C2806x c2806x = this.f47605b;
            InterfaceC9131C interfaceC9131C = this.f47606c;
            C4059J0 c4059j0M6221c = interfaceC9131C != null ? C4101g.m6221c(C0911a.m1575g(interfaceC9131C), null, null, new C15576n0(c2806x, title, artistName, null), 3) : null;
            if (c4059j0M6221c != null) {
                c4059j0M6221c.mo6129G(new C2112g1(6));
            }
        }
        return Unit.f64582a;
    }
}
