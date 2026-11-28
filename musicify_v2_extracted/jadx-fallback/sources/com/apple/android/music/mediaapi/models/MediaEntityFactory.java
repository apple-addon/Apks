package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/mediaapi/models/MediaEntityFactory;", "", "<init>", "()V", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaEntityFactory {
    public static final com.apple.android.music.mediaapi.models.MediaEntityFactory.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/models/MediaEntityFactory$Companion;", "", "<init>", "()V", "createEntity", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "type", "", "storeId", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.mediaapi.models.MediaEntity createEntity(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                java.lang.String r0 = "type"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "storeId"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.SONGS
                java.lang.String r0 = r0.getType()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L1c
                com.apple.android.music.mediaapi.models.Song r0 = new com.apple.android.music.mediaapi.models.Song
                r0.<init>(r2)
                return r0
            L1c:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.MUSIC_VIDEOS
                java.lang.String r0 = r0.getType()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L2e
                com.apple.android.music.mediaapi.models.MusicVideo r0 = new com.apple.android.music.mediaapi.models.MusicVideo
                r0.<init>(r2)
                return r0
            L2e:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.MOVIES
                java.lang.String r0 = r0.getType()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L40
                com.apple.android.music.mediaapi.models.Movie r0 = new com.apple.android.music.mediaapi.models.Movie
                r0.<init>(r2)
                return r0
            L40:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUMS
                java.lang.String r0 = r0.getType()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L52
                com.apple.android.music.mediaapi.models.Album r0 = new com.apple.android.music.mediaapi.models.Album
                r0.<init>(r2)
                return r0
            L52:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
                java.lang.String r0 = r0.getType()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L64
                com.apple.android.music.mediaapi.models.Playlist r0 = new com.apple.android.music.mediaapi.models.Playlist
                r0.<init>(r2)
                return r0
            L64:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTISTS
                java.lang.String r0 = r0.getType()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L76
                com.apple.android.music.mediaapi.models.Artist r0 = new com.apple.android.music.mediaapi.models.Artist
                r0.<init>(r2)
                return r0
            L76:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.GENRES
                java.lang.String r0 = r0.getType()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L88
                com.apple.android.music.mediaapi.models.Genre r0 = new com.apple.android.music.mediaapi.models.Genre
                r0.<init>(r2)
                return r0
            L88:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.TVSHOWS
                java.lang.String r0 = r0.getType()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L9a
                com.apple.android.music.mediaapi.models.TVShow r0 = new com.apple.android.music.mediaapi.models.TVShow
                r0.<init>(r2)
                return r0
            L9a:
                com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.WORKS
                java.lang.String r0 = r0.getType()
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto Lac
                com.apple.android.music.mediaapi.models.Work r0 = new com.apple.android.music.mediaapi.models.Work
                r0.<init>(r2)
                return r0
            Lac:
                r0 = 0
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.MediaEntityFactory$Companion r0 = new com.apple.android.music.mediaapi.models.MediaEntityFactory$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.MediaEntityFactory.Companion = r0
            return
    }

    public MediaEntityFactory() {
            r0 = this;
            r0.<init>()
            return
    }
}
