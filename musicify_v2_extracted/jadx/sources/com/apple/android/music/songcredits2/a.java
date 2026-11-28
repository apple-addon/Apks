package com.apple.android.music.songcredits2;

import E1.M;
import M9.p;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a extends C5267k implements p308oi.a<Unit> {
    @Override // p308oi.a
    public final Unit invoke() {
        SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.receiver;
        int i10 = SongCreditsFragment.f50525d;
        MediaEntity songCredits = ((SongCreditsViewModel) songCreditsFragment.f50527b.getValue()).getSongCredits();
        if (songCredits != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("lyrics_contentitem", MediaEntity.toCollectionItemView$default(songCredits, null, 1, null));
            bundle.putString(StaticLyricsFragment.f45290H, songCredits.getId());
            bundle.putBoolean(StaticLyricsFragment.f45292M, true);
            p.p(M.g(songCreditsFragment), R.id.static_lyrics_fragment, bundle, null, null, 12);
        }
        return Unit.f62964a;
    }
}
