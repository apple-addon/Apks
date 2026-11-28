package com.apple.android.music.mediaapi.models;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/MediaEntityFactory;", "", "<init>", "()V", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaEntityFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/MediaEntityFactory$Companion;", "", "<init>", "()V", "createEntity", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "type", "", "storeId", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final MediaEntity createEntity(String type, String storeId) {
            C19981l.m26525g(type, "type");
            C19981l.m26525g(storeId, "storeId");
            if (type.equals(Type.SONGS.getType())) {
                return new Song(storeId);
            }
            if (type.equals(Type.MUSIC_VIDEOS.getType())) {
                return new MusicVideo(storeId);
            }
            if (type.equals(Type.MOVIES.getType())) {
                return new Movie(storeId);
            }
            if (type.equals(Type.ALBUMS.getType())) {
                return new Album(storeId);
            }
            if (type.equals(Type.PLAYLISTS.getType())) {
                return new Playlist(storeId);
            }
            if (type.equals(Type.ARTISTS.getType())) {
                return new Artist(storeId);
            }
            if (type.equals(Type.GENRES.getType())) {
                return new Genre(storeId);
            }
            if (type.equals(Type.TVSHOWS.getType())) {
                return new TVShow(storeId);
            }
            if (type.equals(Type.WORKS.getType())) {
                return new Work(storeId);
            }
            return null;
        }

        private Companion() {
        }
    }
}
