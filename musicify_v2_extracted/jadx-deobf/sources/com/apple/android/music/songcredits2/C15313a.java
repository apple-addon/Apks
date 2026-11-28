package com.apple.android.music.songcredits2;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.lyrics.StaticLyricsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p089E1.C0953M;
import p262M9.C3671p;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.songcredits2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15313a extends C19980k implements InterfaceC21222a<Unit> {
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        SongCreditsFragment songCreditsFragment = (SongCreditsFragment) this.receiver;
        int i10 = SongCreditsFragment.f51896d;
        MediaEntity songCredits = ((SongCreditsViewModel) songCreditsFragment.f51898b.getValue()).getSongCredits();
        if (songCredits != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("lyrics_contentitem", MediaEntity.toCollectionItemView$default(songCredits, null, 1, null));
            bundle.putString(StaticLyricsFragment.f46524H, songCredits.getId());
            bundle.putBoolean(StaticLyricsFragment.f46526M, true);
            C3671p.m5699p(C0953M.m1666g(songCreditsFragment), R.id.static_lyrics_fragment, bundle, null, null, 12);
        }
        return Unit.f64582a;
    }
}
