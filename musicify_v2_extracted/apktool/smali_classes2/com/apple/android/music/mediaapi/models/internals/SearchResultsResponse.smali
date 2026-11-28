.class public Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$Companion;,
        Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0019\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008D\u0008\u0017\u0018\u0000 o2\u00020\u0001:\u0003pqoB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u009f\u0002\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010 \u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010!\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010#\u001a\u0004\u0018\u00010\"\u00a2\u0006\u0004\u0008\u0002\u0010$J\u0019\u0010\'\u001a\u0004\u0018\u00010\u00082\u0006\u0010&\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\'\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0007\u00a2\u0006\u0004\u0008/\u00100R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u00101\u001a\u0004\u00082\u00103\"\u0004\u00084\u00105R$\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u00106\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:R$\u0010\n\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u00106\u001a\u0004\u0008;\u00108\"\u0004\u0008<\u0010:R$\u0010\u000b\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u00106\u001a\u0004\u0008=\u00108\"\u0004\u0008>\u0010:R$\u0010\u000c\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u00106\u001a\u0004\u0008?\u00108\"\u0004\u0008@\u0010:R$\u0010\r\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u00106\u001a\u0004\u0008A\u00108\"\u0004\u0008B\u0010:R$\u0010\u000e\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u00106\u001a\u0004\u0008C\u00108\"\u0004\u0008D\u0010:R$\u0010\u000f\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u00106\u001a\u0004\u0008E\u00108\"\u0004\u0008F\u0010:R$\u0010\u0010\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u00106\u001a\u0004\u0008G\u00108\"\u0004\u0008H\u0010:R$\u0010\u0011\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u00106\u001a\u0004\u0008I\u00108\"\u0004\u0008J\u0010:R$\u0010\u0012\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u00106\u001a\u0004\u0008K\u00108\"\u0004\u0008L\u0010:R$\u0010\u0013\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u00106\u001a\u0004\u0008M\u00108\"\u0004\u0008N\u0010:R$\u0010\u0014\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u00106\u001a\u0004\u0008O\u00108\"\u0004\u0008P\u0010:R$\u0010\u0015\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u00106\u001a\u0004\u0008Q\u00108\"\u0004\u0008R\u0010:R$\u0010\u0016\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u00106\u001a\u0004\u0008S\u00108\"\u0004\u0008T\u0010:R$\u0010\u0017\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u00106\u001a\u0004\u0008U\u00108\"\u0004\u0008V\u0010:R$\u0010\u0018\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u00106\u001a\u0004\u0008W\u00108\"\u0004\u0008X\u0010:R$\u0010\u0019\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u00106\u001a\u0004\u0008Y\u00108\"\u0004\u0008Z\u0010:R$\u0010\u001a\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u00106\u001a\u0004\u0008[\u00108\"\u0004\u0008\\\u0010:R$\u0010\u001b\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u00106\u001a\u0004\u0008]\u00108\"\u0004\u0008^\u0010:R$\u0010\u001c\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u00106\u001a\u0004\u0008_\u00108\"\u0004\u0008`\u0010:R$\u0010\u001d\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u00106\u001a\u0004\u0008a\u00108\"\u0004\u0008b\u0010:R*\u0010\u001e\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u001e\u00106\u0012\u0004\u0008e\u0010\u0003\u001a\u0004\u0008c\u00108\"\u0004\u0008d\u0010:R*\u0010\u001f\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u001f\u00106\u0012\u0004\u0008h\u0010\u0003\u001a\u0004\u0008f\u00108\"\u0004\u0008g\u0010:R*\u0010 \u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008 \u00106\u0012\u0004\u0008k\u0010\u0003\u001a\u0004\u0008i\u00108\"\u0004\u0008j\u0010:R*\u0010!\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008!\u00106\u0012\u0004\u0008n\u0010\u0003\u001a\u0004\u0008l\u00108\"\u0004\u0008m\u0010:\u00a8\u0006r"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "Lcom/apple/android/music/mediaapi/models/QueryContext;",
        "queryContext",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "top",
        "artist",
        "album",
        "song",
        "playlist",
        "radio_show",
        "radio_episode",
        "station",
        "music_video",
        "category",
        "curator",
        "video_extra",
        "record_label",
        "profile",
        "shared_playlist",
        "shared_top",
        "composer",
        "genre",
        "episode",
        "seasons",
        "tv_movies",
        "library_playlists",
        "library_albums",
        "library_songs",
        "library_artists",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/mediaapi/models/QueryContext;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lfk/k0;)V",
        "",
        "type",
        "getResponseOfType",
        "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Lek/b;Ldk/e;)V",
        "Lcom/apple/android/music/mediaapi/models/QueryContext;",
        "getQueryContext",
        "()Lcom/apple/android/music/mediaapi/models/QueryContext;",
        "setQueryContext",
        "(Lcom/apple/android/music/mediaapi/models/QueryContext;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "getTop",
        "()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "setTop",
        "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V",
        "getArtist",
        "setArtist",
        "getAlbum",
        "setAlbum",
        "getSong",
        "setSong",
        "getPlaylist",
        "setPlaylist",
        "getRadio_show",
        "setRadio_show",
        "getRadio_episode",
        "setRadio_episode",
        "getStation",
        "setStation",
        "getMusic_video",
        "setMusic_video",
        "getCategory",
        "setCategory",
        "getCurator",
        "setCurator",
        "getVideo_extra",
        "setVideo_extra",
        "getRecord_label",
        "setRecord_label",
        "getProfile",
        "setProfile",
        "getShared_playlist",
        "setShared_playlist",
        "getShared_top",
        "setShared_top",
        "getComposer",
        "setComposer",
        "getGenre",
        "setGenre",
        "getEpisode",
        "setEpisode",
        "getSeasons",
        "setSeasons",
        "getTv_movies",
        "setTv_movies",
        "getLibrary_playlists",
        "setLibrary_playlists",
        "getLibrary_playlists$annotations",
        "getLibrary_albums",
        "setLibrary_albums",
        "getLibrary_albums$annotations",
        "getLibrary_songs",
        "setLibrary_songs",
        "getLibrary_songs$annotations",
        "getLibrary_artists",
        "setLibrary_artists",
        "getLibrary_artists$annotations",
        "Companion",
        "SearchSectionResultResponse",
        "$serializer",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$Companion;


# instance fields
.field private album:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private artist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private category:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private composer:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private curator:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private genre:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private library_albums:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private library_artists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private library_playlists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private library_songs:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private music_video:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private profile:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

.field private radio_episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private radio_show:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private record_label:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private seasons:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private shared_playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private shared_top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private song:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private station:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private tv_movies:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

.field private video_extra:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->Companion:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/QueryContext;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lfk/k0;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->artist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->artist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->album:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->album:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->song:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->song:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_show:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_show:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->station:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->station:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->music_video:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->music_video:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->category:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_a

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->category:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_a
    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->curator:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_b

    :cond_b
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->curator:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_b
    and-int/lit16 p2, p1, 0x1000

    if-nez p2, :cond_c

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->video_extra:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_c

    :cond_c
    move-object/from16 p2, p14

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->video_extra:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_c
    and-int/lit16 p2, p1, 0x2000

    if-nez p2, :cond_d

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->record_label:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_d

    :cond_d
    move-object/from16 p2, p15

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->record_label:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_d
    and-int/lit16 p2, p1, 0x4000

    if-nez p2, :cond_e

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->profile:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_e

    :cond_e
    move-object/from16 p2, p16

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->profile:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_e
    const p2, 0x8000

    and-int/2addr p2, p1

    if-nez p2, :cond_f

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_f

    :cond_f
    move-object/from16 p2, p17

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_f
    const/high16 p2, 0x10000

    and-int/2addr p2, p1

    if-nez p2, :cond_10

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_10

    :cond_10
    move-object/from16 p2, p18

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_10
    const/high16 p2, 0x20000

    and-int/2addr p2, p1

    if-nez p2, :cond_11

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->composer:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_11

    :cond_11
    move-object/from16 p2, p19

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->composer:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_11
    const/high16 p2, 0x40000

    and-int/2addr p2, p1

    if-nez p2, :cond_12

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->genre:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_12

    :cond_12
    move-object/from16 p2, p20

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->genre:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_12
    const/high16 p2, 0x80000

    and-int/2addr p2, p1

    if-nez p2, :cond_13

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_13

    :cond_13
    move-object/from16 p2, p21

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_13
    const/high16 p2, 0x100000

    and-int/2addr p2, p1

    if-nez p2, :cond_14

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->seasons:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_14

    :cond_14
    move-object/from16 p2, p22

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->seasons:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_14
    const/high16 p2, 0x200000

    and-int/2addr p2, p1

    if-nez p2, :cond_15

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->tv_movies:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_15

    :cond_15
    move-object/from16 p2, p23

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->tv_movies:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_15
    const/high16 p2, 0x400000

    and-int/2addr p2, p1

    if-nez p2, :cond_16

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_playlists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_16

    :cond_16
    move-object/from16 p2, p24

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_playlists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_16
    const/high16 p2, 0x800000

    and-int/2addr p2, p1

    if-nez p2, :cond_17

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_albums:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_17

    :cond_17
    move-object/from16 p2, p25

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_albums:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_17
    const/high16 p2, 0x1000000

    and-int/2addr p2, p1

    if-nez p2, :cond_18

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_songs:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    goto :goto_18

    :cond_18
    move-object/from16 p2, p26

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_songs:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    :goto_18
    const/high16 p2, 0x2000000

    and-int/2addr p1, p2

    if-nez p1, :cond_19

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_artists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    return-void

    :cond_19
    move-object/from16 p1, p27

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_artists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    return-void
.end method

.method public static synthetic getLibrary_albums$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getLibrary_artists$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getLibrary_playlists$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getLibrary_songs$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->artist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 47
    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    :goto_2
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->artist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 53
    .line 54
    const/4 v2, 0x2

    .line 55
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->album:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 66
    .line 67
    if-eqz v0, :cond_7

    .line 68
    .line 69
    :goto_3
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->album:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 72
    .line 73
    const/4 v2, 0x3

    .line 74
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_8

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->song:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 85
    .line 86
    if-eqz v0, :cond_9

    .line 87
    .line 88
    :goto_4
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->song:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 91
    .line 92
    const/4 v2, 0x4

    .line 93
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_a

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 104
    .line 105
    if-eqz v0, :cond_b

    .line 106
    .line 107
    :goto_5
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 108
    .line 109
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 110
    .line 111
    const/4 v2, 0x5

    .line 112
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_c

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_show:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 123
    .line 124
    if-eqz v0, :cond_d

    .line 125
    .line 126
    :goto_6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 127
    .line 128
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_show:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 129
    .line 130
    const/4 v2, 0x6

    .line 131
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_e

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 142
    .line 143
    if-eqz v0, :cond_f

    .line 144
    .line 145
    :goto_7
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 146
    .line 147
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 148
    .line 149
    const/4 v2, 0x7

    .line 150
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_10

    .line 158
    .line 159
    goto :goto_8

    .line 160
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->station:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 161
    .line 162
    if-eqz v0, :cond_11

    .line 163
    .line 164
    :goto_8
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->station:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 167
    .line 168
    const/16 v2, 0x8

    .line 169
    .line 170
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_12

    .line 178
    .line 179
    goto :goto_9

    .line 180
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->music_video:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 181
    .line 182
    if-eqz v0, :cond_13

    .line 183
    .line 184
    :goto_9
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 185
    .line 186
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->music_video:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 187
    .line 188
    const/16 v2, 0x9

    .line 189
    .line 190
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_14

    .line 198
    .line 199
    goto :goto_a

    .line 200
    :cond_14
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->category:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 201
    .line 202
    if-eqz v0, :cond_15

    .line 203
    .line 204
    :goto_a
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 205
    .line 206
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->category:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 207
    .line 208
    const/16 v2, 0xa

    .line 209
    .line 210
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :cond_15
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_16

    .line 218
    .line 219
    goto :goto_b

    .line 220
    :cond_16
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->curator:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 221
    .line 222
    if-eqz v0, :cond_17

    .line 223
    .line 224
    :goto_b
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 225
    .line 226
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->curator:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 227
    .line 228
    const/16 v2, 0xb

    .line 229
    .line 230
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    :cond_17
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_18

    .line 238
    .line 239
    goto :goto_c

    .line 240
    :cond_18
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->video_extra:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 241
    .line 242
    if-eqz v0, :cond_19

    .line 243
    .line 244
    :goto_c
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 245
    .line 246
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->video_extra:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 247
    .line 248
    const/16 v2, 0xc

    .line 249
    .line 250
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    :cond_19
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_1a

    .line 258
    .line 259
    goto :goto_d

    .line 260
    :cond_1a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->record_label:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 261
    .line 262
    if-eqz v0, :cond_1b

    .line 263
    .line 264
    :goto_d
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 265
    .line 266
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->record_label:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 267
    .line 268
    const/16 v2, 0xd

    .line 269
    .line 270
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    :cond_1b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_1c

    .line 278
    .line 279
    goto :goto_e

    .line 280
    :cond_1c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->profile:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 281
    .line 282
    if-eqz v0, :cond_1d

    .line 283
    .line 284
    :goto_e
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 285
    .line 286
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->profile:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 287
    .line 288
    const/16 v2, 0xe

    .line 289
    .line 290
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    :cond_1d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    if-eqz v0, :cond_1e

    .line 298
    .line 299
    goto :goto_f

    .line 300
    :cond_1e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 301
    .line 302
    if-eqz v0, :cond_1f

    .line 303
    .line 304
    :goto_f
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 305
    .line 306
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 307
    .line 308
    const/16 v2, 0xf

    .line 309
    .line 310
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    :cond_1f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-eqz v0, :cond_20

    .line 318
    .line 319
    goto :goto_10

    .line 320
    :cond_20
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 321
    .line 322
    if-eqz v0, :cond_21

    .line 323
    .line 324
    :goto_10
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 325
    .line 326
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 327
    .line 328
    const/16 v2, 0x10

    .line 329
    .line 330
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    :cond_21
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 334
    .line 335
    .line 336
    move-result v0

    .line 337
    if-eqz v0, :cond_22

    .line 338
    .line 339
    goto :goto_11

    .line 340
    :cond_22
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->composer:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 341
    .line 342
    if-eqz v0, :cond_23

    .line 343
    .line 344
    :goto_11
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 345
    .line 346
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->composer:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 347
    .line 348
    const/16 v2, 0x11

    .line 349
    .line 350
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    :cond_23
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    if-eqz v0, :cond_24

    .line 358
    .line 359
    goto :goto_12

    .line 360
    :cond_24
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->genre:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 361
    .line 362
    if-eqz v0, :cond_25

    .line 363
    .line 364
    :goto_12
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 365
    .line 366
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->genre:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 367
    .line 368
    const/16 v2, 0x12

    .line 369
    .line 370
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    :cond_25
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    if-eqz v0, :cond_26

    .line 378
    .line 379
    goto :goto_13

    .line 380
    :cond_26
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 381
    .line 382
    if-eqz v0, :cond_27

    .line 383
    .line 384
    :goto_13
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 385
    .line 386
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 387
    .line 388
    const/16 v2, 0x13

    .line 389
    .line 390
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    :cond_27
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    if-eqz v0, :cond_28

    .line 398
    .line 399
    goto :goto_14

    .line 400
    :cond_28
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->seasons:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 401
    .line 402
    if-eqz v0, :cond_29

    .line 403
    .line 404
    :goto_14
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 405
    .line 406
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->seasons:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 407
    .line 408
    const/16 v2, 0x14

    .line 409
    .line 410
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 411
    .line 412
    .line 413
    :cond_29
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-eqz v0, :cond_2a

    .line 418
    .line 419
    goto :goto_15

    .line 420
    :cond_2a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->tv_movies:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 421
    .line 422
    if-eqz v0, :cond_2b

    .line 423
    .line 424
    :goto_15
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 425
    .line 426
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->tv_movies:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 427
    .line 428
    const/16 v2, 0x15

    .line 429
    .line 430
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 431
    .line 432
    .line 433
    :cond_2b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    if-eqz v0, :cond_2c

    .line 438
    .line 439
    goto :goto_16

    .line 440
    :cond_2c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_playlists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 441
    .line 442
    if-eqz v0, :cond_2d

    .line 443
    .line 444
    :goto_16
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 445
    .line 446
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_playlists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 447
    .line 448
    const/16 v2, 0x16

    .line 449
    .line 450
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    :cond_2d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 454
    .line 455
    .line 456
    move-result v0

    .line 457
    if-eqz v0, :cond_2e

    .line 458
    .line 459
    goto :goto_17

    .line 460
    :cond_2e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_albums:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 461
    .line 462
    if-eqz v0, :cond_2f

    .line 463
    .line 464
    :goto_17
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 465
    .line 466
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_albums:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 467
    .line 468
    const/16 v2, 0x17

    .line 469
    .line 470
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    :cond_2f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 474
    .line 475
    .line 476
    move-result v0

    .line 477
    if-eqz v0, :cond_30

    .line 478
    .line 479
    goto :goto_18

    .line 480
    :cond_30
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_songs:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 481
    .line 482
    if-eqz v0, :cond_31

    .line 483
    .line 484
    :goto_18
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 485
    .line 486
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_songs:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 487
    .line 488
    const/16 v2, 0x18

    .line 489
    .line 490
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    :cond_31
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    if-eqz v0, :cond_32

    .line 498
    .line 499
    goto :goto_19

    .line 500
    :cond_32
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_artists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 501
    .line 502
    if-eqz v0, :cond_33

    .line 503
    .line 504
    :goto_19
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse$$serializer;

    .line 505
    .line 506
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_artists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 507
    .line 508
    const/16 v1, 0x19

    .line 509
    .line 510
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    :cond_33
    return-void
.end method


# virtual methods
.method public final getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->album:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getArtist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->artist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCategory()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->category:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getComposer()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->composer:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurator()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->curator:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEpisode()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getGenre()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->genre:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibrary_albums()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_albums:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibrary_artists()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_artists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibrary_playlists()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_playlists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibrary_songs()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_songs:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->music_video:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getProfile()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->profile:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getQueryContext()Lcom/apple/android/music/mediaapi/models/QueryContext;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRadio_episode()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRadio_show()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_show:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecord_label()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->record_label:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public getResponseOfType(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    const-string p0, "type"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public final getSeasons()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->seasons:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShared_playlist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShared_top()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSong()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->song:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStation()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->station:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTv_movies()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->tv_movies:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVideo_extra()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->video_extra:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setAlbum(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->album:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setArtist(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->artist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setCategory(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->category:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setComposer(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->composer:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setCurator(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->curator:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setEpisode(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setGenre(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->genre:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setLibrary_albums(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_albums:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setLibrary_artists(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_artists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setLibrary_playlists(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_playlists:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setLibrary_songs(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->library_songs:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setMusic_video(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->music_video:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setPlaylist(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setProfile(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->profile:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setQueryContext(Lcom/apple/android/music/mediaapi/models/QueryContext;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 2
    .line 3
    return-void
.end method

.method public final setRadio_episode(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_episode:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setRadio_show(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->radio_show:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setRecord_label(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->record_label:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setSeasons(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->seasons:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setShared_playlist(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_playlist:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setShared_top(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->shared_top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setSong(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->song:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setStation(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->station:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setTop(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->top:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setTv_movies(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->tv_movies:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setVideo_extra(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->video_extra:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 2
    .line 3
    return-void
.end method
