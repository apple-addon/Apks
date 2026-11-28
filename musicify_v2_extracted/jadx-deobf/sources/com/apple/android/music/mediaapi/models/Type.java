package com.apple.android.music.mediaapi.models;

import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b3\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Type;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "ALBUMS", "LIBRARY_ALBUM", "ARTISTS", "PLAYLISTS", "LIBRARY_PLAYLISTS", "SONGS", "LIBRARY_SONGS", "MUSIC_VIDEOS", "CURATORS", "APPLE_CURATORS", "GENRES", "STATIONS", "PERSONAL_RECOMMENDATIONS", "EDITORIAL_ITEMS", "UPLOADED_VIDEOS", "MOVIES", "SOCIAL_PROFILES", "TVSHOWS", "TVEPISODE", "TV_SEASONS", "RECORD_LABEL", "MARKETING_ITEMS", "WORKS", "OFFLINE_ENTITY", "COLLABORATORS", "REACTIONS", "ROLE_CATEGORIES", "PLAYLIST_COLLABORATIONS", "MUSIC_SUMMARIES", "GENERATIVE_MIX_SUGGESTIONS", "MULTI_ROOMS", "ARTIST_PERIOD_SUMMARIES", "PLAYLIST_PERIOD_SUMMARIES", "SONG_PERIOD_SUMMARIES", "MONTHLY_SONG_PERIOD_SUMMARIES", "STATION_PERIOD_SUMMARIES", "ALBUM_PERIOD_SUMMARIES", "GENRE_PERIOD_SUMMARIES", "MUSIC_SUMMARIES_MILESTONES", "CONCERTS", "VENUES", "CANVAS_SHELVES_HEADER", "CANVAS_SHELVES_GROUP", "CANVAS_SHELVES_COLLECTION", "CANVAS_SHELVES_TEXT", "CANVAS_SHELVES_CLIENT_MARKER", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum Type {
    ALBUMS(Relationship.ALBUMS_RELATIONSHIP_KEY),
    LIBRARY_ALBUM("library-albums"),
    ARTISTS(Relationship.ARTISTS_RELATIONSHIP_KEY),
    PLAYLISTS("playlists"),
    LIBRARY_PLAYLISTS("library-playlists"),
    SONGS("songs"),
    LIBRARY_SONGS("library-songs"),
    MUSIC_VIDEOS(BaseProfileEpoxyController.MUSIC_VIDEOS),
    CURATORS("curators"),
    APPLE_CURATORS("apple-curators"),
    GENRES("genres"),
    STATIONS("stations"),
    PERSONAL_RECOMMENDATIONS("personal-recommendation"),
    EDITORIAL_ITEMS("editorial-items"),
    UPLOADED_VIDEOS("uploaded-videos"),
    MOVIES("music-movies"),
    SOCIAL_PROFILES("social-profiles"),
    TVSHOWS("tv-show"),
    TVEPISODE("tv-episodes"),
    TV_SEASONS("tv-seasons"),
    RECORD_LABEL(Relationship.RECORD_LABEL_RELATIONSHIP_KEY),
    MARKETING_ITEMS("marketing-items"),
    WORKS(Relationship.WORKS_RELATIONSHIP_KEY),
    OFFLINE_ENTITY("offline_entity"),
    COLLABORATORS("collaborators"),
    REACTIONS(Association.REACTIONS_ASSOCIATION_KEY),
    ROLE_CATEGORIES("role-categories"),
    PLAYLIST_COLLABORATIONS("playlist-collaborations"),
    MUSIC_SUMMARIES("music-summaries"),
    GENERATIVE_MIX_SUGGESTIONS("generative-mix-suggestions"),
    MULTI_ROOMS("multirooms"),
    ARTIST_PERIOD_SUMMARIES("artist-period-summaries"),
    PLAYLIST_PERIOD_SUMMARIES("playlist-period-summaries"),
    SONG_PERIOD_SUMMARIES("song-period-summaries"),
    MONTHLY_SONG_PERIOD_SUMMARIES("monthly-song-period-summaries"),
    STATION_PERIOD_SUMMARIES("station-period-summaries"),
    ALBUM_PERIOD_SUMMARIES("album-period-summaries"),
    GENRE_PERIOD_SUMMARIES("genre-period-summaries"),
    MUSIC_SUMMARIES_MILESTONES("music-summaries-milestones"),
    CONCERTS("concerts"),
    VENUES(Relationship.VENUES_RELATIONSHIP_KEY),
    CANVAS_SHELVES_HEADER("canvas-shelves-header"),
    CANVAS_SHELVES_GROUP("canvas-shelves-group"),
    CANVAS_SHELVES_COLLECTION("canvas-shelves-collection"),
    CANVAS_SHELVES_TEXT("canvas-shelves-text"),
    CANVAS_SHELVES_CLIENT_MARKER("canvas-shelves-client-marker");

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
    private final String type;

    Type(String str) {
        this.type = str;
    }

    public static InterfaceC18961a<Type> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
