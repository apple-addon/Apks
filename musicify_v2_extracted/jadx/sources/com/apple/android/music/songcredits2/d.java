package com.apple.android.music.songcredits2;

import android.content.Context;
import android.util.Pair;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d extends C5267k implements p308oi.a<Unit> {
    @Override // p308oi.a
    public final Unit invoke() {
        SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.receiver;
        int i10 = SongCreditsFragment.f50525d;
        MediaEntity songCredits = ((SongCreditsViewModel) songCreditsFragment.f50527b.getValue()).getSongCredits();
        if (songCredits != null) {
            CollectionItemView collectionItemView = songCredits.toCollectionItemView(null);
            Context contextRequireContext = songCreditsFragment.requireContext();
            l.f(contextRequireContext, "requireContext(...)");
            L0.t(collectionItemView, contextRequireContext, false, null, new Pair[0]);
        }
        return Unit.f62964a;
    }
}
