package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"toStoreMediaItemType", "", "", "toStoreMediaItem", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "SV_MediaPlayback_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MediaEntityToStoreMediaItemExtensionKt {
    public static final com.apple.android.music.playback.model.StoreMediaItem toStoreMediaItem(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.playback.model.StoreMediaItem r0 = new com.apple.android.music.playback.model.StoreMediaItem
            r0.<init>()
            java.lang.String r1 = r4.getId()
            r0.f45707id = r1
            java.util.Map r1 = r4.getRelationships()
            r2 = 0
            if (r1 == 0) goto L34
            java.lang.String r3 = "albums"
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L34
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L34
            java.lang.Object r1 = p042bi.n.Q(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 == 0) goto L34
            java.lang.String r1 = r1.getId()
            goto L35
        L34:
            r1 = r2
        L35:
            r0.albumId = r1
            boolean r1 = r4.isExplicit()
            if (r1 == 0) goto L40
            r1 = 500(0x1f4, float:7.0E-43)
            goto L42
        L40:
            r1 = 100
        L42:
            r0.explicitContentRating = r1
            java.lang.String r1 = r4.getKind()
            if (r1 != 0) goto L4c
            java.lang.String r1 = ""
        L4c:
            int r1 = toStoreMediaItemType(r1)
            r0.type = r1
            java.lang.String r1 = r4.getTitle()
            r0.title = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            if (r1 == 0) goto L63
            java.lang.String r1 = r1.getAlbumName()
            goto L64
        L63:
            r1 = r2
        L64:
            r0.albumTitle = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            if (r1 == 0) goto L71
            java.lang.String r1 = r1.getArtistName()
            goto L72
        L71:
            r1 = r2
        L72:
            r0.artistName = r1
            java.lang.String r1 = r4.getUrl()
            r0.url = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            if (r1 == 0) goto L8b
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getArtwork()
            if (r1 == 0) goto L8b
            java.lang.String r1 = r1.getUrl()
            goto L8c
        L8b:
            r1 = r2
        L8c:
            r0.artworkUrl = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            if (r1 == 0) goto L98
            java.util.Date r2 = r1.getReleaseDate()
        L98:
            r0.releaseDate = r2
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            r2 = 0
            if (r1 == 0) goto Lac
            java.lang.Boolean r1 = r1.isVocalAttenuationAllowed()
            if (r1 == 0) goto Lac
            boolean r1 = r1.booleanValue()
            goto Lad
        Lac:
            r1 = r2
        Lad:
            r0.isVocalAttenuationAllowed = r1
            boolean r1 = r4.isAvailable()
            r0.available = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            if (r1 == 0) goto Lc5
            java.lang.Boolean r1 = r1.getHasLyrics()
            if (r1 == 0) goto Lc5
            boolean r2 = r1.booleanValue()
        Lc5:
            r0.lyricsAvailable = r2
            java.util.Map r1 = r4.getEditorialVideos()
            r0.editorialVideos = r1
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r4.getAttributes()
            if (r1 == 0) goto Lde
            java.lang.Long r1 = r1.getDurationInMillis()
            if (r1 == 0) goto Lde
            long r1 = r1.longValue()
            goto Le0
        Lde:
            r1 = -1
        Le0:
            r0.duration = r1
            java.lang.String[] r4 = r4.getArtworkJoeColors()
            r0.artworkJoeColors = r4
            return r0
    }

    public static final int toStoreMediaItemType(java.lang.String r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "song"
            int r1 = r1.compareTo(r0)
            if (r1 != 0) goto Lf
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }
}
