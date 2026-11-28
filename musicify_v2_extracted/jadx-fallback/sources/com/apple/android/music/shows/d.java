package com.apple.android.music.shows;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.apple.android.music.common.r {
    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void x(android.view.View r6, com.apple.android.music.model.CollectionItemView r7) {
            r5 = this;
            boolean r0 = r7 instanceof com.apple.android.music.model.TvEpisode
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L22
            com.apple.android.music.model.Show r0 = new com.apple.android.music.model.Show
            r0.<init>()
            com.apple.android.music.model.TvEpisode r7 = (com.apple.android.music.model.TvEpisode) r7
            java.lang.String r3 = r7.getArtistId()
            r0.setId(r3)
            java.lang.String r7 = r7.getArtistName()
            r0.setTitle(r7)
            r0.setUrl(r2)
            r5.a0(r0, r6, r1, r2)
            return
        L22:
            boolean r0 = r7 instanceof com.apple.android.music.model.Movie
            if (r0 == 0) goto L46
            com.apple.android.music.model.Movie r7 = (com.apple.android.music.model.Movie) r7
            com.apple.android.music.model.ArtistCollectionItem r0 = new com.apple.android.music.model.ArtistCollectionItem
            r0.<init>()
            java.lang.String r3 = r7.getArtistId()
            r0.setId(r3)
            long r3 = r7.getArtistPersistentId()
            r0.setPersistentId(r3)
            java.lang.String r7 = r7.getArtistName()
            r0.setTitle(r7)
            r5.a0(r0, r6, r1, r2)
            return
        L46:
            super.x(r6, r7)
            return
    }
}
