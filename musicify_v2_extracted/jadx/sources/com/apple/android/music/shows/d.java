package com.apple.android.music.shows;

import android.view.View;
import com.apple.android.music.common.r;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.TvEpisode;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends r {
    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void x(View view, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof TvEpisode) {
            Show show = new Show();
            TvEpisode tvEpisode = (TvEpisode) collectionItemView;
            show.setId(tvEpisode.getArtistId());
            show.setTitle(tvEpisode.getArtistName());
            show.setUrl(null);
            a0(show, view, 0, null);
            return;
        }
        if (!(collectionItemView instanceof Movie)) {
            super.x(view, collectionItemView);
            return;
        }
        Movie movie = (Movie) collectionItemView;
        ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
        artistCollectionItem.setId(movie.getArtistId());
        artistCollectionItem.setPersistentId(movie.getArtistPersistentId());
        artistCollectionItem.setTitle(movie.getArtistName());
        a0(artistCollectionItem, view, 0, null);
    }
}
