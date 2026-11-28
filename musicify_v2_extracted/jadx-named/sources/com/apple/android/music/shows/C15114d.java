package com.apple.android.music.shows;

import android.view.View;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.TvEpisode;

/* JADX INFO: renamed from: com.apple.android.music.shows.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15114d extends C11931r {
    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: x */
    public final void mo2734x(View view, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof TvEpisode) {
            Show show = new Show();
            TvEpisode tvEpisode = (TvEpisode) collectionItemView;
            show.setId(tvEpisode.getArtistId());
            show.setTitle(tvEpisode.getArtistName());
            show.setUrl(null);
            m16077a0(show, view, 0, null);
            return;
        }
        if (!(collectionItemView instanceof Movie)) {
            super.mo2734x(view, collectionItemView);
            return;
        }
        Movie movie = (Movie) collectionItemView;
        ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
        artistCollectionItem.setId(movie.getArtistId());
        artistCollectionItem.setPersistentId(movie.getArtistPersistentId());
        artistCollectionItem.setTitle(movie.getArtistName());
        m16077a0(artistCollectionItem, view, 0, null);
    }
}
