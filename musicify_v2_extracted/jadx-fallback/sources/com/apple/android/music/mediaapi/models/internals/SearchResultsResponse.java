package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bD\b\u0017\u0018\u0000 o2\u00020\u0001:\u0003pqoB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u009f\u0002\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\b\u0010 \u001a\u0004\u0018\u00010\b\u0012\b\u0010!\u001a\u0004\u0018\u00010\b\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u0002\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010\b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b/\u00100R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00106\u001a\u0004\b;\u00108\"\u0004\b<\u0010:R$\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00106\u001a\u0004\b=\u00108\"\u0004\b>\u0010:R$\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00106\u001a\u0004\b?\u00108\"\u0004\b@\u0010:R$\u0010\r\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00106\u001a\u0004\bA\u00108\"\u0004\bB\u0010:R$\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00106\u001a\u0004\bC\u00108\"\u0004\bD\u0010:R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00106\u001a\u0004\bE\u00108\"\u0004\bF\u0010:R$\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00106\u001a\u0004\bG\u00108\"\u0004\bH\u0010:R$\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00106\u001a\u0004\bI\u00108\"\u0004\bJ\u0010:R$\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00106\u001a\u0004\bK\u00108\"\u0004\bL\u0010:R$\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00106\u001a\u0004\bM\u00108\"\u0004\bN\u0010:R$\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00106\u001a\u0004\bO\u00108\"\u0004\bP\u0010:R$\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00106\u001a\u0004\bQ\u00108\"\u0004\bR\u0010:R$\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00106\u001a\u0004\bS\u00108\"\u0004\bT\u0010:R$\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00106\u001a\u0004\bU\u00108\"\u0004\bV\u0010:R$\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00106\u001a\u0004\bW\u00108\"\u0004\bX\u0010:R$\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u00106\u001a\u0004\bY\u00108\"\u0004\bZ\u0010:R$\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u00106\u001a\u0004\b[\u00108\"\u0004\b\\\u0010:R$\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00106\u001a\u0004\b]\u00108\"\u0004\b^\u0010:R$\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u00106\u001a\u0004\b_\u00108\"\u0004\b`\u0010:R$\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u00106\u001a\u0004\ba\u00108\"\u0004\bb\u0010:R*\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u00106\u0012\u0004\be\u0010\u0003\u001a\u0004\bc\u00108\"\u0004\bd\u0010:R*\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u00106\u0012\u0004\bh\u0010\u0003\u001a\u0004\bf\u00108\"\u0004\bg\u0010:R*\u0010 \u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u00106\u0012\u0004\bk\u0010\u0003\u001a\u0004\bi\u00108\"\u0004\bj\u0010:R*\u0010!\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u00106\u0012\u0004\bn\u0010\u0003\u001a\u0004\bl\u00108\"\u0004\bm\u0010:¨\u0006r"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/QueryContext;", "queryContext", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "top", "artist", "album", "song", "playlist", "radio_show", "radio_episode", "station", "music_video", "category", "curator", "video_extra", "record_label", "profile", "shared_playlist", "shared_top", "composer", "genre", "episode", "seasons", "tv_movies", "library_playlists", "library_albums", "library_songs", "library_artists", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/QueryContext;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lfk/k0;)V", "", "type", "getResponseOfType", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Lek/b;Ldk/e;)V", "Lcom/apple/android/music/mediaapi/models/QueryContext;", "getQueryContext", "()Lcom/apple/android/music/mediaapi/models/QueryContext;", "setQueryContext", "(Lcom/apple/android/music/mediaapi/models/QueryContext;)V", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "getTop", "()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "setTop", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "getArtist", "setArtist", "getAlbum", "setAlbum", "getSong", "setSong", "getPlaylist", "setPlaylist", "getRadio_show", "setRadio_show", "getRadio_episode", "setRadio_episode", "getStation", "setStation", "getMusic_video", "setMusic_video", "getCategory", "setCategory", "getCurator", "setCurator", "getVideo_extra", "setVideo_extra", "getRecord_label", "setRecord_label", "getProfile", "setProfile", "getShared_playlist", "setShared_playlist", "getShared_top", "setShared_top", "getComposer", "setComposer", "getGenre", "setGenre", "getEpisode", "setEpisode", "getSeasons", "setSeasons", "getTv_movies", "setTv_movies", "getLibrary_playlists", "setLibrary_playlists", "getLibrary_playlists$annotations", "getLibrary_albums", "setLibrary_albums", "getLibrary_albums$annotations", "getLibrary_songs", "setLibrary_songs", "getLibrary_songs$annotations", "getLibrary_artists", "setLibrary_artists", "getLibrary_artists$annotations", "Companion", "SearchSectionResultResponse", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class SearchResultsResponse {
    public static final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse album;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse artist;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse category;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse composer;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse curator;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse episode;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse genre;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse library_albums;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse library_artists;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse library_playlists;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse library_songs;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse music_video;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse playlist;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse profile;
    private com.apple.android.music.mediaapi.models.QueryContext queryContext;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse radio_episode;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse radio_show;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse record_label;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse seasons;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse shared_playlist;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse shared_top;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse song;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse station;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse top;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse tv_movies;
    private com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse video_extra;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.SearchResultsResponse> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002/.Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eBi\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001f\u0010\u001e\"\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b#\u0010\u001eR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "", "", "href", "next", "name", "groupId", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "data", "", "", "idsToIndex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getHref", "()Ljava/lang/String;", "getNext", "setNext", "(Ljava/lang/String;)V", "getName", "getGroupId", "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class SearchSectionResultResponse {
        private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
        public static final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse.Companion Companion = null;
        private java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> data;
        private final java.lang.String groupId;
        private final java.lang.String href;
        private java.util.Map<java.lang.String, java.lang.Integer> idsToIndex;
        private final java.lang.String name;
        private java.lang.String next;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final p044bk.c<com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse> serializer() {
                    r0 = this;
                    com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$Companion r0 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse.Companion = r0
                fk.e r0 = new fk.e
                com.apple.android.music.mediaapi.models.MediaEntity$Companion r2 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
                bk.c r2 = r2.serializer()
                r0.<init>(r2)
                fk.L r2 = new fk.L
                fk.o0 r3 = fk.o0.f58340a
                fk.J r4 = fk.J.f58272a
                r2.<init>(r3, r4)
                r3 = 6
                bk.c[] r3 = new p044bk.c[r3]
                r4 = 0
                r3[r4] = r1
                r4 = 1
                r3[r4] = r1
                r4 = 2
                r3[r4] = r1
                r4 = 3
                r3[r4] = r1
                r1 = 4
                r3[r1] = r0
                r0 = 5
                r3[r0] = r2
                com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse.$childSerializers = r3
                return
        }

        public SearchSectionResultResponse() {
                r9 = this;
                r7 = 63
                r8 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r0 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                return
        }

        public /* synthetic */ SearchSectionResultResponse(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.util.List r7, java.util.Map r8, fk.k0 r9) {
                r1 = this;
                r1.<init>()
                r9 = r2 & 1
                r0 = 0
                if (r9 != 0) goto Lb
                r1.href = r0
                goto Ld
            Lb:
                r1.href = r3
            Ld:
                r3 = r2 & 2
                if (r3 != 0) goto L14
                r1.next = r0
                goto L16
            L14:
                r1.next = r4
            L16:
                r3 = r2 & 4
                if (r3 != 0) goto L1d
                r1.name = r0
                goto L1f
            L1d:
                r1.name = r5
            L1f:
                r3 = r2 & 8
                if (r3 != 0) goto L26
                r1.groupId = r0
                goto L28
            L26:
                r1.groupId = r6
            L28:
                r3 = r2 & 16
                if (r3 != 0) goto L2f
                r1.data = r0
                goto L31
            L2f:
                r1.data = r7
            L31:
                r2 = r2 & 32
                if (r2 != 0) goto L38
                r1.idsToIndex = r0
                return
            L38:
                r1.idsToIndex = r8
                return
        }

        public SearchSectionResultResponse(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5, java.util.Map<java.lang.String, java.lang.Integer> r6) {
                r0 = this;
                r0.<init>()
                r0.href = r1
                r0.next = r2
                r0.name = r3
                r0.groupId = r4
                r0.data = r5
                r0.idsToIndex = r6
                return
        }

        public /* synthetic */ SearchSectionResultResponse(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.util.List r6, java.util.Map r7, int r8, kotlin.jvm.internal.C5263g r9) {
                r1 = this;
                r9 = r8 & 1
                r0 = 0
                if (r9 == 0) goto L6
                r2 = r0
            L6:
                r9 = r8 & 2
                if (r9 == 0) goto Lb
                r3 = r0
            Lb:
                r9 = r8 & 4
                if (r9 == 0) goto L10
                r4 = r0
            L10:
                r9 = r8 & 8
                if (r9 == 0) goto L15
                r5 = r0
            L15:
                r9 = r8 & 16
                if (r9 == 0) goto L1a
                r6 = r0
            L1a:
                r8 = r8 & 32
                if (r8 == 0) goto L1f
                r7 = r0
            L1f:
                r1.<init>(r2, r3, r4, r5, r6, r7)
                return
        }

        public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse.$childSerializers
                return r0
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r4, ek.b r5, p088dk.e r6) {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse.$childSerializers
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L9
                goto Ld
            L9:
                java.lang.String r1 = r4.href
                if (r1 == 0) goto L15
            Ld:
                fk.o0 r1 = fk.o0.f58340a
                java.lang.String r2 = r4.href
                r3 = 0
                r5.Z(r6, r3, r1, r2)
            L15:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L1c
                goto L20
            L1c:
                java.lang.String r1 = r4.next
                if (r1 == 0) goto L28
            L20:
                fk.o0 r1 = fk.o0.f58340a
                java.lang.String r2 = r4.next
                r3 = 1
                r5.Z(r6, r3, r1, r2)
            L28:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L2f
                goto L33
            L2f:
                java.lang.String r1 = r4.name
                if (r1 == 0) goto L3b
            L33:
                fk.o0 r1 = fk.o0.f58340a
                java.lang.String r2 = r4.name
                r3 = 2
                r5.Z(r6, r3, r1, r2)
            L3b:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L42
                goto L46
            L42:
                java.lang.String r1 = r4.groupId
                if (r1 == 0) goto L4e
            L46:
                fk.o0 r1 = fk.o0.f58340a
                java.lang.String r2 = r4.groupId
                r3 = 3
                r5.Z(r6, r3, r1, r2)
            L4e:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L55
                goto L59
            L55:
                java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1 = r4.data
                if (r1 == 0) goto L61
            L59:
                r1 = 4
                r2 = r0[r1]
                java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3 = r4.data
                r5.Z(r6, r1, r2, r3)
            L61:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L68
                goto L6c
            L68:
                java.util.Map<java.lang.String, java.lang.Integer> r1 = r4.idsToIndex
                if (r1 == 0) goto L74
            L6c:
                r1 = 5
                r0 = r0[r1]
                java.util.Map<java.lang.String, java.lang.Integer> r4 = r4.idsToIndex
                r5.Z(r6, r1, r0, r4)
            L74:
                return
        }

        public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getData() {
                r0 = this;
                java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.data
                return r0
        }

        public final java.lang.String getGroupId() {
                r0 = this;
                java.lang.String r0 = r0.groupId
                return r0
        }

        public final java.lang.String getHref() {
                r0 = this;
                java.lang.String r0 = r0.href
                return r0
        }

        public final java.util.Map<java.lang.String, java.lang.Integer> getIdsToIndex() {
                r0 = this;
                java.util.Map<java.lang.String, java.lang.Integer> r0 = r0.idsToIndex
                return r0
        }

        public final java.lang.String getName() {
                r0 = this;
                java.lang.String r0 = r0.name
                return r0
        }

        public final java.lang.String getNext() {
                r0 = this;
                java.lang.String r0 = r0.next
                return r0
        }

        public final void setData(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
                r0 = this;
                r0.data = r1
                return
        }

        public final void setIdsToIndex(java.util.Map<java.lang.String, java.lang.Integer> r1) {
                r0 = this;
                r0.idsToIndex = r1
                return
        }

        public final void setNext(java.lang.String r1) {
                r0 = this;
                r0.next = r1
                return
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$Companion r0 = new com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.Companion = r0
            return
    }

    public SearchResultsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ SearchResultsResponse(int r3, com.apple.android.music.mediaapi.models.QueryContext r4, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r5, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r6, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r7, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r8, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r9, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r10, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r11, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r12, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r13, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r14, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r15, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r16, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r17, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r18, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r19, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r20, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r21, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r22, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r23, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r24, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r25, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r26, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r27, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r28, com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r29, fk.k0 r30) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.queryContext = r1
            goto Ld
        Lb:
            r2.queryContext = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.top = r1
            goto L16
        L14:
            r2.top = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.artist = r1
            goto L1f
        L1d:
            r2.artist = r6
        L1f:
            r4 = r3 & 8
            if (r4 != 0) goto L26
            r2.album = r1
            goto L28
        L26:
            r2.album = r7
        L28:
            r4 = r3 & 16
            if (r4 != 0) goto L2f
            r2.song = r1
            goto L31
        L2f:
            r2.song = r8
        L31:
            r4 = r3 & 32
            if (r4 != 0) goto L38
            r2.playlist = r1
            goto L3a
        L38:
            r2.playlist = r9
        L3a:
            r4 = r3 & 64
            if (r4 != 0) goto L41
            r2.radio_show = r1
            goto L43
        L41:
            r2.radio_show = r10
        L43:
            r4 = r3 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L4a
            r2.radio_episode = r1
            goto L4c
        L4a:
            r2.radio_episode = r11
        L4c:
            r4 = r3 & 256(0x100, float:3.59E-43)
            if (r4 != 0) goto L53
            r2.station = r1
            goto L55
        L53:
            r2.station = r12
        L55:
            r4 = r3 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L5c
            r2.music_video = r1
            goto L5e
        L5c:
            r2.music_video = r13
        L5e:
            r4 = r3 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L65
            r2.category = r1
            goto L67
        L65:
            r2.category = r14
        L67:
            r4 = r3 & 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L6e
            r2.curator = r1
            goto L70
        L6e:
            r2.curator = r15
        L70:
            r4 = r3 & 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L77
            r2.video_extra = r1
            goto L7b
        L77:
            r4 = r16
            r2.video_extra = r4
        L7b:
            r4 = r3 & 8192(0x2000, float:1.148E-41)
            if (r4 != 0) goto L82
            r2.record_label = r1
            goto L86
        L82:
            r4 = r17
            r2.record_label = r4
        L86:
            r4 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r4 != 0) goto L8d
            r2.profile = r1
            goto L91
        L8d:
            r4 = r18
            r2.profile = r4
        L91:
            r4 = 32768(0x8000, float:4.5918E-41)
            r4 = r4 & r3
            if (r4 != 0) goto L9a
            r2.shared_playlist = r1
            goto L9e
        L9a:
            r4 = r19
            r2.shared_playlist = r4
        L9e:
            r4 = 65536(0x10000, float:9.1835E-41)
            r4 = r4 & r3
            if (r4 != 0) goto La6
            r2.shared_top = r1
            goto Laa
        La6:
            r4 = r20
            r2.shared_top = r4
        Laa:
            r4 = 131072(0x20000, float:1.83671E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lb2
            r2.composer = r1
            goto Lb6
        Lb2:
            r4 = r21
            r2.composer = r4
        Lb6:
            r4 = 262144(0x40000, float:3.67342E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lbe
            r2.genre = r1
            goto Lc2
        Lbe:
            r4 = r22
            r2.genre = r4
        Lc2:
            r4 = 524288(0x80000, float:7.34684E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lca
            r2.episode = r1
            goto Lce
        Lca:
            r4 = r23
            r2.episode = r4
        Lce:
            r4 = 1048576(0x100000, float:1.469368E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Ld6
            r2.seasons = r1
            goto Lda
        Ld6:
            r4 = r24
            r2.seasons = r4
        Lda:
            r4 = 2097152(0x200000, float:2.938736E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Le2
            r2.tv_movies = r1
            goto Le6
        Le2:
            r4 = r25
            r2.tv_movies = r4
        Le6:
            r4 = 4194304(0x400000, float:5.877472E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Lee
            r2.library_playlists = r1
            goto Lf2
        Lee:
            r4 = r26
            r2.library_playlists = r4
        Lf2:
            r4 = 8388608(0x800000, float:1.1754944E-38)
            r4 = r4 & r3
            if (r4 != 0) goto Lfa
            r2.library_albums = r1
            goto Lfe
        Lfa:
            r4 = r27
            r2.library_albums = r4
        Lfe:
            r4 = 16777216(0x1000000, float:2.3509887E-38)
            r4 = r4 & r3
            if (r4 != 0) goto L106
            r2.library_songs = r1
            goto L10a
        L106:
            r4 = r28
            r2.library_songs = r4
        L10a:
            r4 = 33554432(0x2000000, float:9.403955E-38)
            r3 = r3 & r4
            if (r3 != 0) goto L112
            r2.library_artists = r1
            return
        L112:
            r3 = r29
            r2.library_artists = r3
            return
    }

    public static /* synthetic */ void getLibrary_albums$annotations() {
            return
    }

    public static /* synthetic */ void getLibrary_artists$annotations() {
            return
    }

    public static /* synthetic */ void getLibrary_playlists$annotations() {
            return
    }

    public static /* synthetic */ void getLibrary_songs$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            com.apple.android.music.mediaapi.models.QueryContext r0 = r3.queryContext
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.mediaapi.models.QueryContext$$serializer r0 = com.apple.android.music.mediaapi.models.QueryContext$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.QueryContext r1 = r3.queryContext
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.top
            if (r0 == 0) goto L26
        L1e:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.top
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.artist
            if (r0 == 0) goto L39
        L31:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.artist
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.album
            if (r0 == 0) goto L4c
        L44:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.album
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L53
            goto L57
        L53:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.song
            if (r0 == 0) goto L5f
        L57:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.song
            r2 = 4
            r4.Z(r5, r2, r0, r1)
        L5f:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L66
            goto L6a
        L66:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.playlist
            if (r0 == 0) goto L72
        L6a:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.playlist
            r2 = 5
            r4.Z(r5, r2, r0, r1)
        L72:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L79
            goto L7d
        L79:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.radio_show
            if (r0 == 0) goto L85
        L7d:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.radio_show
            r2 = 6
            r4.Z(r5, r2, r0, r1)
        L85:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L8c
            goto L90
        L8c:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.radio_episode
            if (r0 == 0) goto L98
        L90:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.radio_episode
            r2 = 7
            r4.Z(r5, r2, r0, r1)
        L98:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L9f
            goto La3
        L9f:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.station
            if (r0 == 0) goto Lac
        La3:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.station
            r2 = 8
            r4.Z(r5, r2, r0, r1)
        Lac:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lb3
            goto Lb7
        Lb3:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.music_video
            if (r0 == 0) goto Lc0
        Lb7:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.music_video
            r2 = 9
            r4.Z(r5, r2, r0, r1)
        Lc0:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lc7
            goto Lcb
        Lc7:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.category
            if (r0 == 0) goto Ld4
        Lcb:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.category
            r2 = 10
            r4.Z(r5, r2, r0, r1)
        Ld4:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Ldb
            goto Ldf
        Ldb:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.curator
            if (r0 == 0) goto Le8
        Ldf:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.curator
            r2 = 11
            r4.Z(r5, r2, r0, r1)
        Le8:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lef
            goto Lf3
        Lef:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.video_extra
            if (r0 == 0) goto Lfc
        Lf3:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.video_extra
            r2 = 12
            r4.Z(r5, r2, r0, r1)
        Lfc:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L103
            goto L107
        L103:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.record_label
            if (r0 == 0) goto L110
        L107:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.record_label
            r2 = 13
            r4.Z(r5, r2, r0, r1)
        L110:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L117
            goto L11b
        L117:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.profile
            if (r0 == 0) goto L124
        L11b:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.profile
            r2 = 14
            r4.Z(r5, r2, r0, r1)
        L124:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L12b
            goto L12f
        L12b:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.shared_playlist
            if (r0 == 0) goto L138
        L12f:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.shared_playlist
            r2 = 15
            r4.Z(r5, r2, r0, r1)
        L138:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L13f
            goto L143
        L13f:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.shared_top
            if (r0 == 0) goto L14c
        L143:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.shared_top
            r2 = 16
            r4.Z(r5, r2, r0, r1)
        L14c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L153
            goto L157
        L153:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.composer
            if (r0 == 0) goto L160
        L157:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.composer
            r2 = 17
            r4.Z(r5, r2, r0, r1)
        L160:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L167
            goto L16b
        L167:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.genre
            if (r0 == 0) goto L174
        L16b:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.genre
            r2 = 18
            r4.Z(r5, r2, r0, r1)
        L174:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L17b
            goto L17f
        L17b:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.episode
            if (r0 == 0) goto L188
        L17f:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.episode
            r2 = 19
            r4.Z(r5, r2, r0, r1)
        L188:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L18f
            goto L193
        L18f:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.seasons
            if (r0 == 0) goto L19c
        L193:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.seasons
            r2 = 20
            r4.Z(r5, r2, r0, r1)
        L19c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a3
            goto L1a7
        L1a3:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.tv_movies
            if (r0 == 0) goto L1b0
        L1a7:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.tv_movies
            r2 = 21
            r4.Z(r5, r2, r0, r1)
        L1b0:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1b7
            goto L1bb
        L1b7:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.library_playlists
            if (r0 == 0) goto L1c4
        L1bb:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.library_playlists
            r2 = 22
            r4.Z(r5, r2, r0, r1)
        L1c4:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1cb
            goto L1cf
        L1cb:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.library_albums
            if (r0 == 0) goto L1d8
        L1cf:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.library_albums
            r2 = 23
            r4.Z(r5, r2, r0, r1)
        L1d8:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1df
            goto L1e3
        L1df:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.library_songs
            if (r0 == 0) goto L1ec
        L1e3:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r1 = r3.library_songs
            r2 = 24
            r4.Z(r5, r2, r0, r1)
        L1ec:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1f3
            goto L1f7
        L1f3:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r3.library_artists
            if (r0 == 0) goto L200
        L1f7:
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer r0 = com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r3 = r3.library_artists
            r1 = 25
            r4.Z(r5, r1, r0, r3)
        L200:
            return
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getAlbum() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.album
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getArtist() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.artist
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getCategory() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.category
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getComposer() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.composer
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getCurator() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.curator
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getEpisode() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.episode
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getGenre() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.genre
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getLibrary_albums() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.library_albums
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getLibrary_artists() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.library_artists
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getLibrary_playlists() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.library_playlists
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getLibrary_songs() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.library_songs
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getMusic_video() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.music_video
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getPlaylist() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.playlist
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getProfile() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.profile
            return r0
    }

    public final com.apple.android.music.mediaapi.models.QueryContext getQueryContext() {
            r0 = this;
            com.apple.android.music.mediaapi.models.QueryContext r0 = r0.queryContext
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getRadio_episode() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.radio_episode
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getRadio_show() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.radio_show
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getRecord_label() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.record_label
            return r0
    }

    public com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getResponseOfType(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getSeasons() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.seasons
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getShared_playlist() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.shared_playlist
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getShared_top() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.shared_top
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getSong() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.song
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getStation() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.station
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getTop() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.top
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getTv_movies() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.tv_movies
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse getVideo_extra() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r0 = r0.video_extra
            return r0
    }

    public final void setAlbum(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.album = r1
            return
    }

    public final void setArtist(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.artist = r1
            return
    }

    public final void setCategory(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.category = r1
            return
    }

    public final void setComposer(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.composer = r1
            return
    }

    public final void setCurator(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.curator = r1
            return
    }

    public final void setEpisode(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.episode = r1
            return
    }

    public final void setGenre(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.genre = r1
            return
    }

    public final void setLibrary_albums(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.library_albums = r1
            return
    }

    public final void setLibrary_artists(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.library_artists = r1
            return
    }

    public final void setLibrary_playlists(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.library_playlists = r1
            return
    }

    public final void setLibrary_songs(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.library_songs = r1
            return
    }

    public final void setMusic_video(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.music_video = r1
            return
    }

    public final void setPlaylist(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.playlist = r1
            return
    }

    public final void setProfile(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.profile = r1
            return
    }

    public final void setQueryContext(com.apple.android.music.mediaapi.models.QueryContext r1) {
            r0 = this;
            r0.queryContext = r1
            return
    }

    public final void setRadio_episode(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.radio_episode = r1
            return
    }

    public final void setRadio_show(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.radio_show = r1
            return
    }

    public final void setRecord_label(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.record_label = r1
            return
    }

    public final void setSeasons(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.seasons = r1
            return
    }

    public final void setShared_playlist(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.shared_playlist = r1
            return
    }

    public final void setShared_top(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.shared_top = r1
            return
    }

    public final void setSong(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.song = r1
            return
    }

    public final void setStation(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.station = r1
            return
    }

    public final void setTop(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.top = r1
            return
    }

    public final void setTv_movies(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.tv_movies = r1
            return
    }

    public final void setVideo_extra(com.apple.android.music.mediaapi.models.internals.SearchResultsResponse.SearchSectionResultResponse r1) {
            r0 = this;
            r0.video_extra = r1
            return
    }
}
