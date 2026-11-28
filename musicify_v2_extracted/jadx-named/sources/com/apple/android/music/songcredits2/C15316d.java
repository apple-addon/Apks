package com.apple.android.music.songcredits2;

import android.content.Context;
import android.util.Pair;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.songcredits2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15316d extends C19980k implements InterfaceC21222a<Unit> {
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.receiver;
        int i10 = SongCreditsFragment.f51896d;
        MediaEntity songCredits = ((SongCreditsViewModel) songCreditsFragment.f51898b.getValue()).getSongCredits();
        if (songCredits != null) {
            CollectionItemView collectionItemView = songCredits.toCollectionItemView(null);
            Context contextRequireContext = songCreditsFragment.requireContext();
            C19981l.m26524f(contextRequireContext, "requireContext(...)");
            C13606L0.m17245t(collectionItemView, contextRequireContext, false, null, new Pair[0]);
        }
        return Unit.f64582a;
    }
}
