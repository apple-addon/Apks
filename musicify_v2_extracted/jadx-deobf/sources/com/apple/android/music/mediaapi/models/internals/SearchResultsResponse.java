package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.QueryContext;
import com.apple.android.music.mediaapi.models.QueryContext$$serializer;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18523L;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bD\b\u0017\u0018\u0000 o2\u00020\u0001:\u0003pqoB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u009f\u0002\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\b\u0010 \u001a\u0004\u0018\u00010\b\u0012\b\u0010!\u001a\u0004\u0018\u00010\b\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u0002\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010\b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J'\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b/\u00100R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010\n\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00106\u001a\u0004\b;\u00108\"\u0004\b<\u0010:R$\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00106\u001a\u0004\b=\u00108\"\u0004\b>\u0010:R$\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00106\u001a\u0004\b?\u00108\"\u0004\b@\u0010:R$\u0010\r\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00106\u001a\u0004\bA\u00108\"\u0004\bB\u0010:R$\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00106\u001a\u0004\bC\u00108\"\u0004\bD\u0010:R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00106\u001a\u0004\bE\u00108\"\u0004\bF\u0010:R$\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00106\u001a\u0004\bG\u00108\"\u0004\bH\u0010:R$\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00106\u001a\u0004\bI\u00108\"\u0004\bJ\u0010:R$\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00106\u001a\u0004\bK\u00108\"\u0004\bL\u0010:R$\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00106\u001a\u0004\bM\u00108\"\u0004\bN\u0010:R$\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00106\u001a\u0004\bO\u00108\"\u0004\bP\u0010:R$\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00106\u001a\u0004\bQ\u00108\"\u0004\bR\u0010:R$\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00106\u001a\u0004\bS\u00108\"\u0004\bT\u0010:R$\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00106\u001a\u0004\bU\u00108\"\u0004\bV\u0010:R$\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00106\u001a\u0004\bW\u00108\"\u0004\bX\u0010:R$\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u00106\u001a\u0004\bY\u00108\"\u0004\bZ\u0010:R$\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u00106\u001a\u0004\b[\u00108\"\u0004\b\\\u0010:R$\u0010\u001b\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00106\u001a\u0004\b]\u00108\"\u0004\b^\u0010:R$\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u00106\u001a\u0004\b_\u00108\"\u0004\b`\u0010:R$\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u00106\u001a\u0004\ba\u00108\"\u0004\bb\u0010:R*\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u00106\u0012\u0004\be\u0010\u0003\u001a\u0004\bc\u00108\"\u0004\bd\u0010:R*\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u00106\u0012\u0004\bh\u0010\u0003\u001a\u0004\bf\u00108\"\u0004\bg\u0010:R*\u0010 \u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u00106\u0012\u0004\bk\u0010\u0003\u001a\u0004\bi\u00108\"\u0004\bj\u0010:R*\u0010!\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u00106\u0012\u0004\bn\u0010\u0003\u001a\u0004\bl\u00108\"\u0004\bm\u0010:¨\u0006r"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/QueryContext;", "queryContext", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "top", "artist", Relationship.ALBUM_RELATIONSHIP_KEY, Relationship.SONG_RELATIONSHIP_KEY, Relationship.PLAYLIST_RELATIONSHIP_KEY, "radio_show", "radio_episode", Relationship.STATION_RELATIONSHIP_KEY, "music_video", "category", "curator", "video_extra", "record_label", "profile", "shared_playlist", "shared_top", "composer", "genre", "episode", "seasons", "tv_movies", "library_playlists", "library_albums", "library_songs", "library_artists", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/QueryContext;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lfk/k0;)V", "", "type", "getResponseOfType", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Lek/b;Ldk/e;)V", "Lcom/apple/android/music/mediaapi/models/QueryContext;", "getQueryContext", "()Lcom/apple/android/music/mediaapi/models/QueryContext;", "setQueryContext", "(Lcom/apple/android/music/mediaapi/models/QueryContext;)V", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "getTop", "()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "setTop", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "getArtist", "setArtist", "getAlbum", "setAlbum", "getSong", "setSong", "getPlaylist", "setPlaylist", "getRadio_show", "setRadio_show", "getRadio_episode", "setRadio_episode", "getStation", "setStation", "getMusic_video", "setMusic_video", "getCategory", "setCategory", "getCurator", "setCurator", "getVideo_extra", "setVideo_extra", "getRecord_label", "setRecord_label", "getProfile", "setProfile", "getShared_playlist", "setShared_playlist", "getShared_top", "setShared_top", "getComposer", "setComposer", "getGenre", "setGenre", "getEpisode", "setEpisode", "getSeasons", "setSeasons", "getTv_movies", "setTv_movies", "getLibrary_playlists", "setLibrary_playlists", "getLibrary_playlists$annotations", "getLibrary_albums", "setLibrary_albums", "getLibrary_albums$annotations", "getLibrary_songs", "setLibrary_songs", "getLibrary_songs$annotations", "getLibrary_artists", "setLibrary_artists", "getLibrary_artists$annotations", "Companion", "SearchSectionResultResponse", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public class SearchResultsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private SearchSectionResultResponse album;
    private SearchSectionResultResponse artist;
    private SearchSectionResultResponse category;
    private SearchSectionResultResponse composer;
    private SearchSectionResultResponse curator;
    private SearchSectionResultResponse episode;
    private SearchSectionResultResponse genre;
    private SearchSectionResultResponse library_albums;
    private SearchSectionResultResponse library_artists;
    private SearchSectionResultResponse library_playlists;
    private SearchSectionResultResponse library_songs;
    private SearchSectionResultResponse music_video;
    private SearchSectionResultResponse playlist;
    private SearchSectionResultResponse profile;
    private QueryContext queryContext;
    private SearchSectionResultResponse radio_episode;
    private SearchSectionResultResponse radio_show;
    private SearchSectionResultResponse record_label;
    private SearchSectionResultResponse seasons;
    private SearchSectionResultResponse shared_playlist;
    private SearchSectionResultResponse shared_top;
    private SearchSectionResultResponse song;
    private SearchSectionResultResponse station;
    private SearchSectionResultResponse top;
    private SearchSectionResultResponse tv_movies;
    private SearchSectionResultResponse video_extra;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<SearchResultsResponse> serializer() {
            return SearchResultsResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002/.Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eBi\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001f\u0010\u001e\"\u0004\b \u0010!R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b#\u0010\u001eR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R0\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00060"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "", "", "href", "next", "name", "groupId", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "data", "", "", "idsToIndex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getHref", "()Ljava/lang/String;", "getNext", "setNext", "(Ljava/lang/String;)V", "getName", "getGroupId", "Ljava/util/List;", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC10096h
    public static final class SearchSectionResultResponse {
        private List<? extends MediaEntity> data;
        private final String groupId;
        private final String href;
        private Map<String, Integer> idsToIndex;
        private final String name;
        private String next;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, new C18545e(MediaEntity.INSTANCE.serializer()), new C18523L(C18566o0.f59891a, C18521J.f59822a)};

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final InterfaceC10091c<SearchSectionResultResponse> serializer() {
                return SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }
        }

        public SearchSectionResultResponse() {
            this((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C19976g) null);
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(SearchSectionResultResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
            InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
            if (output.mo24452u0(serialDesc) || self.href != null) {
                output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.href);
            }
            if (output.mo24452u0(serialDesc) || self.next != null) {
                output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.next);
            }
            if (output.mo24452u0(serialDesc) || self.name != null) {
                output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.name);
            }
            if (output.mo24452u0(serialDesc) || self.groupId != null) {
                output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.groupId);
            }
            if (output.mo24452u0(serialDesc) || self.data != null) {
                output.mo3434Z(serialDesc, 4, interfaceC10091cArr[4], self.data);
            }
            if (!output.mo24452u0(serialDesc) && self.idsToIndex == null) {
                return;
            }
            output.mo3434Z(serialDesc, 5, interfaceC10091cArr[5], self.idsToIndex);
        }

        public final List<MediaEntity> getData() {
            return this.data;
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getHref() {
            return this.href;
        }

        public final Map<String, Integer> getIdsToIndex() {
            return this.idsToIndex;
        }

        public final String getName() {
            return this.name;
        }

        public final String getNext() {
            return this.next;
        }

        public final void setData(List<? extends MediaEntity> list) {
            this.data = list;
        }

        public final void setIdsToIndex(Map<String, Integer> map) {
            this.idsToIndex = map;
        }

        public final void setNext(String str) {
            this.next = str;
        }

        public /* synthetic */ SearchSectionResultResponse(int i10, String str, String str2, String str3, String str4, List list, Map map, C18558k0 c18558k0) {
            if ((i10 & 1) == 0) {
                this.href = null;
            } else {
                this.href = str;
            }
            if ((i10 & 2) == 0) {
                this.next = null;
            } else {
                this.next = str2;
            }
            if ((i10 & 4) == 0) {
                this.name = null;
            } else {
                this.name = str3;
            }
            if ((i10 & 8) == 0) {
                this.groupId = null;
            } else {
                this.groupId = str4;
            }
            if ((i10 & 16) == 0) {
                this.data = null;
            } else {
                this.data = list;
            }
            if ((i10 & 32) == 0) {
                this.idsToIndex = null;
            } else {
                this.idsToIndex = map;
            }
        }

        public SearchSectionResultResponse(String str, String str2, String str3, String str4, List<? extends MediaEntity> list, Map<String, Integer> map) {
            this.href = str;
            this.next = str2;
            this.name = str3;
            this.groupId = str4;
            this.data = list;
            this.idsToIndex = map;
        }

        public /* synthetic */ SearchSectionResultResponse(String str, String str2, String str3, String str4, List list, Map map, int i10, C19976g c19976g) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : map);
        }
    }

    public SearchResultsResponse() {
    }

    public static final /* synthetic */ void write$Self(SearchResultsResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.queryContext != null) {
            output.mo3434Z(serialDesc, 0, QueryContext$$serializer.INSTANCE, self.queryContext);
        }
        if (output.mo24452u0(serialDesc) || self.top != null) {
            output.mo3434Z(serialDesc, 1, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.top);
        }
        if (output.mo24452u0(serialDesc) || self.artist != null) {
            output.mo3434Z(serialDesc, 2, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.artist);
        }
        if (output.mo24452u0(serialDesc) || self.album != null) {
            output.mo3434Z(serialDesc, 3, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.album);
        }
        if (output.mo24452u0(serialDesc) || self.song != null) {
            output.mo3434Z(serialDesc, 4, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.song);
        }
        if (output.mo24452u0(serialDesc) || self.playlist != null) {
            output.mo3434Z(serialDesc, 5, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.playlist);
        }
        if (output.mo24452u0(serialDesc) || self.radio_show != null) {
            output.mo3434Z(serialDesc, 6, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.radio_show);
        }
        if (output.mo24452u0(serialDesc) || self.radio_episode != null) {
            output.mo3434Z(serialDesc, 7, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.radio_episode);
        }
        if (output.mo24452u0(serialDesc) || self.station != null) {
            output.mo3434Z(serialDesc, 8, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.station);
        }
        if (output.mo24452u0(serialDesc) || self.music_video != null) {
            output.mo3434Z(serialDesc, 9, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.music_video);
        }
        if (output.mo24452u0(serialDesc) || self.category != null) {
            output.mo3434Z(serialDesc, 10, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.category);
        }
        if (output.mo24452u0(serialDesc) || self.curator != null) {
            output.mo3434Z(serialDesc, 11, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.curator);
        }
        if (output.mo24452u0(serialDesc) || self.video_extra != null) {
            output.mo3434Z(serialDesc, 12, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.video_extra);
        }
        if (output.mo24452u0(serialDesc) || self.record_label != null) {
            output.mo3434Z(serialDesc, 13, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.record_label);
        }
        if (output.mo24452u0(serialDesc) || self.profile != null) {
            output.mo3434Z(serialDesc, 14, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.profile);
        }
        if (output.mo24452u0(serialDesc) || self.shared_playlist != null) {
            output.mo3434Z(serialDesc, 15, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.shared_playlist);
        }
        if (output.mo24452u0(serialDesc) || self.shared_top != null) {
            output.mo3434Z(serialDesc, 16, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.shared_top);
        }
        if (output.mo24452u0(serialDesc) || self.composer != null) {
            output.mo3434Z(serialDesc, 17, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.composer);
        }
        if (output.mo24452u0(serialDesc) || self.genre != null) {
            output.mo3434Z(serialDesc, 18, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.genre);
        }
        if (output.mo24452u0(serialDesc) || self.episode != null) {
            output.mo3434Z(serialDesc, 19, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.episode);
        }
        if (output.mo24452u0(serialDesc) || self.seasons != null) {
            output.mo3434Z(serialDesc, 20, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.seasons);
        }
        if (output.mo24452u0(serialDesc) || self.tv_movies != null) {
            output.mo3434Z(serialDesc, 21, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.tv_movies);
        }
        if (output.mo24452u0(serialDesc) || self.library_playlists != null) {
            output.mo3434Z(serialDesc, 22, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.library_playlists);
        }
        if (output.mo24452u0(serialDesc) || self.library_albums != null) {
            output.mo3434Z(serialDesc, 23, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.library_albums);
        }
        if (output.mo24452u0(serialDesc) || self.library_songs != null) {
            output.mo3434Z(serialDesc, 24, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.library_songs);
        }
        if (!output.mo24452u0(serialDesc) && self.library_artists == null) {
            return;
        }
        output.mo3434Z(serialDesc, 25, SearchResultsResponse$SearchSectionResultResponse$$serializer.INSTANCE, self.library_artists);
    }

    public final SearchSectionResultResponse getAlbum() {
        return this.album;
    }

    public final SearchSectionResultResponse getArtist() {
        return this.artist;
    }

    public final SearchSectionResultResponse getCategory() {
        return this.category;
    }

    public final SearchSectionResultResponse getComposer() {
        return this.composer;
    }

    public final SearchSectionResultResponse getCurator() {
        return this.curator;
    }

    public final SearchSectionResultResponse getEpisode() {
        return this.episode;
    }

    public final SearchSectionResultResponse getGenre() {
        return this.genre;
    }

    public final SearchSectionResultResponse getLibrary_albums() {
        return this.library_albums;
    }

    public final SearchSectionResultResponse getLibrary_artists() {
        return this.library_artists;
    }

    public final SearchSectionResultResponse getLibrary_playlists() {
        return this.library_playlists;
    }

    public final SearchSectionResultResponse getLibrary_songs() {
        return this.library_songs;
    }

    public final SearchSectionResultResponse getMusic_video() {
        return this.music_video;
    }

    public final SearchSectionResultResponse getPlaylist() {
        return this.playlist;
    }

    public final SearchSectionResultResponse getProfile() {
        return this.profile;
    }

    public final QueryContext getQueryContext() {
        return this.queryContext;
    }

    public final SearchSectionResultResponse getRadio_episode() {
        return this.radio_episode;
    }

    public final SearchSectionResultResponse getRadio_show() {
        return this.radio_show;
    }

    public final SearchSectionResultResponse getRecord_label() {
        return this.record_label;
    }

    public SearchSectionResultResponse getResponseOfType(String type) {
        C19981l.m26525g(type, "type");
        return null;
    }

    public final SearchSectionResultResponse getSeasons() {
        return this.seasons;
    }

    public final SearchSectionResultResponse getShared_playlist() {
        return this.shared_playlist;
    }

    public final SearchSectionResultResponse getShared_top() {
        return this.shared_top;
    }

    public final SearchSectionResultResponse getSong() {
        return this.song;
    }

    public final SearchSectionResultResponse getStation() {
        return this.station;
    }

    public final SearchSectionResultResponse getTop() {
        return this.top;
    }

    public final SearchSectionResultResponse getTv_movies() {
        return this.tv_movies;
    }

    public final SearchSectionResultResponse getVideo_extra() {
        return this.video_extra;
    }

    public final void setAlbum(SearchSectionResultResponse searchSectionResultResponse) {
        this.album = searchSectionResultResponse;
    }

    public final void setArtist(SearchSectionResultResponse searchSectionResultResponse) {
        this.artist = searchSectionResultResponse;
    }

    public final void setCategory(SearchSectionResultResponse searchSectionResultResponse) {
        this.category = searchSectionResultResponse;
    }

    public final void setComposer(SearchSectionResultResponse searchSectionResultResponse) {
        this.composer = searchSectionResultResponse;
    }

    public final void setCurator(SearchSectionResultResponse searchSectionResultResponse) {
        this.curator = searchSectionResultResponse;
    }

    public final void setEpisode(SearchSectionResultResponse searchSectionResultResponse) {
        this.episode = searchSectionResultResponse;
    }

    public final void setGenre(SearchSectionResultResponse searchSectionResultResponse) {
        this.genre = searchSectionResultResponse;
    }

    public final void setLibrary_albums(SearchSectionResultResponse searchSectionResultResponse) {
        this.library_albums = searchSectionResultResponse;
    }

    public final void setLibrary_artists(SearchSectionResultResponse searchSectionResultResponse) {
        this.library_artists = searchSectionResultResponse;
    }

    public final void setLibrary_playlists(SearchSectionResultResponse searchSectionResultResponse) {
        this.library_playlists = searchSectionResultResponse;
    }

    public final void setLibrary_songs(SearchSectionResultResponse searchSectionResultResponse) {
        this.library_songs = searchSectionResultResponse;
    }

    public final void setMusic_video(SearchSectionResultResponse searchSectionResultResponse) {
        this.music_video = searchSectionResultResponse;
    }

    public final void setPlaylist(SearchSectionResultResponse searchSectionResultResponse) {
        this.playlist = searchSectionResultResponse;
    }

    public final void setProfile(SearchSectionResultResponse searchSectionResultResponse) {
        this.profile = searchSectionResultResponse;
    }

    public final void setQueryContext(QueryContext queryContext) {
        this.queryContext = queryContext;
    }

    public final void setRadio_episode(SearchSectionResultResponse searchSectionResultResponse) {
        this.radio_episode = searchSectionResultResponse;
    }

    public final void setRadio_show(SearchSectionResultResponse searchSectionResultResponse) {
        this.radio_show = searchSectionResultResponse;
    }

    public final void setRecord_label(SearchSectionResultResponse searchSectionResultResponse) {
        this.record_label = searchSectionResultResponse;
    }

    public final void setSeasons(SearchSectionResultResponse searchSectionResultResponse) {
        this.seasons = searchSectionResultResponse;
    }

    public final void setShared_playlist(SearchSectionResultResponse searchSectionResultResponse) {
        this.shared_playlist = searchSectionResultResponse;
    }

    public final void setShared_top(SearchSectionResultResponse searchSectionResultResponse) {
        this.shared_top = searchSectionResultResponse;
    }

    public final void setSong(SearchSectionResultResponse searchSectionResultResponse) {
        this.song = searchSectionResultResponse;
    }

    public final void setStation(SearchSectionResultResponse searchSectionResultResponse) {
        this.station = searchSectionResultResponse;
    }

    public final void setTop(SearchSectionResultResponse searchSectionResultResponse) {
        this.top = searchSectionResultResponse;
    }

    public final void setTv_movies(SearchSectionResultResponse searchSectionResultResponse) {
        this.tv_movies = searchSectionResultResponse;
    }

    public final void setVideo_extra(SearchSectionResultResponse searchSectionResultResponse) {
        this.video_extra = searchSectionResultResponse;
    }

    public /* synthetic */ SearchResultsResponse(int i10, QueryContext queryContext, SearchSectionResultResponse searchSectionResultResponse, SearchSectionResultResponse searchSectionResultResponse2, SearchSectionResultResponse searchSectionResultResponse3, SearchSectionResultResponse searchSectionResultResponse4, SearchSectionResultResponse searchSectionResultResponse5, SearchSectionResultResponse searchSectionResultResponse6, SearchSectionResultResponse searchSectionResultResponse7, SearchSectionResultResponse searchSectionResultResponse8, SearchSectionResultResponse searchSectionResultResponse9, SearchSectionResultResponse searchSectionResultResponse10, SearchSectionResultResponse searchSectionResultResponse11, SearchSectionResultResponse searchSectionResultResponse12, SearchSectionResultResponse searchSectionResultResponse13, SearchSectionResultResponse searchSectionResultResponse14, SearchSectionResultResponse searchSectionResultResponse15, SearchSectionResultResponse searchSectionResultResponse16, SearchSectionResultResponse searchSectionResultResponse17, SearchSectionResultResponse searchSectionResultResponse18, SearchSectionResultResponse searchSectionResultResponse19, SearchSectionResultResponse searchSectionResultResponse20, SearchSectionResultResponse searchSectionResultResponse21, SearchSectionResultResponse searchSectionResultResponse22, SearchSectionResultResponse searchSectionResultResponse23, SearchSectionResultResponse searchSectionResultResponse24, SearchSectionResultResponse searchSectionResultResponse25, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.queryContext = null;
        } else {
            this.queryContext = queryContext;
        }
        if ((i10 & 2) == 0) {
            this.top = null;
        } else {
            this.top = searchSectionResultResponse;
        }
        if ((i10 & 4) == 0) {
            this.artist = null;
        } else {
            this.artist = searchSectionResultResponse2;
        }
        if ((i10 & 8) == 0) {
            this.album = null;
        } else {
            this.album = searchSectionResultResponse3;
        }
        if ((i10 & 16) == 0) {
            this.song = null;
        } else {
            this.song = searchSectionResultResponse4;
        }
        if ((i10 & 32) == 0) {
            this.playlist = null;
        } else {
            this.playlist = searchSectionResultResponse5;
        }
        if ((i10 & 64) == 0) {
            this.radio_show = null;
        } else {
            this.radio_show = searchSectionResultResponse6;
        }
        if ((i10 & 128) == 0) {
            this.radio_episode = null;
        } else {
            this.radio_episode = searchSectionResultResponse7;
        }
        if ((i10 & 256) == 0) {
            this.station = null;
        } else {
            this.station = searchSectionResultResponse8;
        }
        if ((i10 & 512) == 0) {
            this.music_video = null;
        } else {
            this.music_video = searchSectionResultResponse9;
        }
        if ((i10 & 1024) == 0) {
            this.category = null;
        } else {
            this.category = searchSectionResultResponse10;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.curator = null;
        } else {
            this.curator = searchSectionResultResponse11;
        }
        if ((i10 & 4096) == 0) {
            this.video_extra = null;
        } else {
            this.video_extra = searchSectionResultResponse12;
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.record_label = null;
        } else {
            this.record_label = searchSectionResultResponse13;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.profile = null;
        } else {
            this.profile = searchSectionResultResponse14;
        }
        if ((32768 & i10) == 0) {
            this.shared_playlist = null;
        } else {
            this.shared_playlist = searchSectionResultResponse15;
        }
        if ((65536 & i10) == 0) {
            this.shared_top = null;
        } else {
            this.shared_top = searchSectionResultResponse16;
        }
        if ((131072 & i10) == 0) {
            this.composer = null;
        } else {
            this.composer = searchSectionResultResponse17;
        }
        if ((262144 & i10) == 0) {
            this.genre = null;
        } else {
            this.genre = searchSectionResultResponse18;
        }
        if ((524288 & i10) == 0) {
            this.episode = null;
        } else {
            this.episode = searchSectionResultResponse19;
        }
        if ((1048576 & i10) == 0) {
            this.seasons = null;
        } else {
            this.seasons = searchSectionResultResponse20;
        }
        if ((2097152 & i10) == 0) {
            this.tv_movies = null;
        } else {
            this.tv_movies = searchSectionResultResponse21;
        }
        if ((4194304 & i10) == 0) {
            this.library_playlists = null;
        } else {
            this.library_playlists = searchSectionResultResponse22;
        }
        if ((8388608 & i10) == 0) {
            this.library_albums = null;
        } else {
            this.library_albums = searchSectionResultResponse23;
        }
        if ((16777216 & i10) == 0) {
            this.library_songs = null;
        } else {
            this.library_songs = searchSectionResultResponse24;
        }
        if ((i10 & 33554432) == 0) {
            this.library_artists = null;
        } else {
            this.library_artists = searchSectionResultResponse25;
        }
    }

    public static /* synthetic */ void getLibrary_albums$annotations() {
    }

    public static /* synthetic */ void getLibrary_artists$annotations() {
    }

    public static /* synthetic */ void getLibrary_playlists$annotations() {
    }

    public static /* synthetic */ void getLibrary_songs$annotations() {
    }
}
