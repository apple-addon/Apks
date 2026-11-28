.class public final Lcom/apple/android/music/mediaapi/models/internals/Relationship;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/Relationship$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/Relationship$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010#\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008.\u0008\u0007\u0018\u0000 L2\u00020\u0001:\u0002LMB\u0097\u0001\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0008\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u0012\u001c\u0008\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016B\u0097\u0001\u0008\u0010\u0012\u0006\u0010\u0017\u001a\u00020\r\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0008\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c\u0018\u00010\u000b\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\u0008\u0015\u0010\u001aJ\'\u0010#\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001\u00a2\u0006\u0004\u0008!\u0010\"R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010$\u001a\u0004\u0008%\u0010&\"\u0004\u0008\'\u0010(R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010$\u001a\u0004\u0008)\u0010&\"\u0004\u0008*\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010$\u001a\u0004\u0008+\u0010&\"\u0004\u0008,\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010$\u001a\u0004\u0008-\u0010&\"\u0004\u0008.\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010$\u001a\u0004\u0008/\u0010&\"\u0004\u00080\u0010(R0\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00088\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\n\u00101\u0012\u0004\u00086\u00107\u001a\u0004\u00082\u00103\"\u0004\u00084\u00105R6\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u00108\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010=\u001a\u0004\u0008>\u0010?\"\u0004\u0008@\u0010AR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010B\u001a\u0004\u0008C\u0010D\"\u0004\u0008E\u0010FR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010G\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010K\u00a8\u0006N"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "Ljava/io/Serializable;",
        "",
        "href",
        "next",
        "title",
        "shortTitle",
        "subtitle",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entities",
        "",
        "",
        "",
        "idsToIndex",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "page",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "meta",
        "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "attributes",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getHref",
        "()Ljava/lang/String;",
        "setHref",
        "(Ljava/lang/String;)V",
        "getNext",
        "setNext",
        "getTitle",
        "setTitle",
        "getShortTitle",
        "setShortTitle",
        "getSubtitle",
        "setSubtitle",
        "[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getEntities",
        "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setEntities",
        "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "getEntities$annotations",
        "()V",
        "Ljava/util/Map;",
        "getIdsToIndex",
        "()Ljava/util/Map;",
        "setIdsToIndex",
        "(Ljava/util/Map;)V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "getPage",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
        "setPage",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "getMeta",
        "()Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "setMeta",
        "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "getAttributes",
        "()Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
        "setAttributes",
        "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V",
        "Companion",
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
.field private static final $childSerializers:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final ALBUMS_RELATIONSHIP_KEY:Ljava/lang/String; = "albums"

.field public static final ALBUM_RELATIONSHIP_KEY:Ljava/lang/String; = "album"

.field public static final ARTISTS_RELATIONSHIP_KEY:Ljava/lang/String; = "artists"

.field public static final ARTIST_BIOGRAPHY_CANVAS:Ljava/lang/String; = "artist-biography-canvas"

.field public static final ARTIST_RELATIONSHIP_KEY:Ljava/lang/String; = "artist"

.field public static final AUDIO_ANALYSIS_RELATIONSHIP_KEY:Ljava/lang/String; = "audio-analysis"

.field public static final CANVAS_RELATIONSHIP_KEY:Ljava/lang/String; = "canvas"

.field public static final CATALOG_RELATIONSHIP_KEY:Ljava/lang/String; = "catalog"

.field public static final CHILDREN_RELATIONSHIP_KEY:Ljava/lang/String; = "children"

.field public static final COLLABORATORS_RELATIONSHIP_KEY:Ljava/lang/String; = "collaborators"

.field public static final CREDITS_RELATIONSHIP_KEY:Ljava/lang/String; = "credits"

.field public static final CREDIT_ARTISTS_RELATIONSHIP_KEY:Ljava/lang/String; = "credit-artists"

.field public static final CURATOR_RELATIONSHIP_KEY:Ljava/lang/String; = "curator"

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/Relationship$Companion;

.field public static final DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY:Ljava/lang/String; = "default-playable-content"

.field public static final FEATURED_ARTISTS_RELATIONSHIP_KEY:Ljava/lang/String; = "featured-artists"

.field public static final GROUPING_RELATIONSHIP_KEY:Ljava/lang/String; = "grouping"

.field public static final PLAYLISTS_RELATIONSHIP_KEY:Ljava/lang/String; = "playlists"

.field public static final PLAYLIST_RELATIONSHIP_KEY:Ljava/lang/String; = "playlist"

.field public static final PRIMARY_CONTENT:Ljava/lang/String; = "primary-content"

.field public static final RECOMMENDATION_RELATIONSHIP_KEY:Ljava/lang/String; = "contents"

.field public static final RECORD_LABEL_RELATIONSHIP_KEY:Ljava/lang/String; = "record-labels"

.field public static final SEE_ALL_RELATIONSHIP_KEY:Ljava/lang/String; = "see-all"

.field public static final SONG_RELATIONSHIP_KEY:Ljava/lang/String; = "song"

.field public static final STATION_RELATIONSHIP_KEY:Ljava/lang/String; = "station"

.field public static final TRACKS_RELATIONSHIP_KEY:Ljava/lang/String; = "tracks"

.field public static final VENUES_RELATIONSHIP_KEY:Ljava/lang/String; = "venues"

.field public static final WORKS_RELATIONSHIP_KEY:Ljava/lang/String; = "works"


# instance fields
.field private attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

.field private entities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private href:Ljava/lang/String;

.field private idsToIndex:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

.field private next:Ljava/lang/String;

.field private page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

.field private shortTitle:Ljava/lang/String;

.field private subtitle:Ljava/lang/String;

.field private title:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Relationship$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/i0;

    .line 10
    .line 11
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 20
    .line 21
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-direct {v0, v2, v3}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 26
    .line 27
    .line 28
    new-instance v2, Lfk/L;

    .line 29
    .line 30
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    .line 31
    .line 32
    new-instance v4, Lfk/N;

    .line 33
    .line 34
    sget-object v5, Lfk/J;->a:Lfk/J;

    .line 35
    .line 36
    invoke-direct {v4, v5}, Lfk/N;-><init>(Lbk/c;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {v2, v3, v4}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 40
    .line 41
    .line 42
    const/16 v3, 0xa

    .line 43
    .line 44
    new-array v3, v3, [Lbk/c;

    .line 45
    .line 46
    const/4 v4, 0x0

    .line 47
    aput-object v1, v3, v4

    .line 48
    .line 49
    const/4 v4, 0x1

    .line 50
    aput-object v1, v3, v4

    .line 51
    .line 52
    const/4 v4, 0x2

    .line 53
    aput-object v1, v3, v4

    .line 54
    .line 55
    const/4 v4, 0x3

    .line 56
    aput-object v1, v3, v4

    .line 57
    .line 58
    const/4 v4, 0x4

    .line 59
    aput-object v1, v3, v4

    .line 60
    .line 61
    const/4 v4, 0x5

    .line 62
    aput-object v0, v3, v4

    .line 63
    .line 64
    const/4 v0, 0x6

    .line 65
    aput-object v2, v3, v0

    .line 66
    .line 67
    const/4 v0, 0x7

    .line 68
    aput-object v1, v3, v0

    .line 69
    .line 70
    const/16 v0, 0x8

    .line 71
    .line 72
    aput-object v1, v3, v0

    .line 73
    .line 74
    const/16 v0, 0x9

    .line 75
    .line 76
    aput-object v1, v3, v0

    .line 77
    .line 78
    sput-object v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->$childSerializers:[Lbk/c;

    .line 79
    .line 80
    return-void
.end method

.method public constructor <init>()V
    .locals 13

    .line 1
    const/16 v11, 0x3ff

    const/4 v12, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v12}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p12, p1, 0x1

    const/4 v0, 0x0

    if-nez p12, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->href:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->href:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->next:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->next:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->title:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->title:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->shortTitle:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->shortTitle:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->subtitle:Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->subtitle:Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->entities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->entities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->idsToIndex:Ljava/util/Map;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->idsToIndex:Ljava/util/Map;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    :goto_8
    and-int/lit16 p1, p1, 0x200

    if-nez p1, :cond_9

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    return-void

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;",
            "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
            "Lcom/apple/android/music/mediaapi/models/internals/Attributes;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->href:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->next:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->title:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->shortTitle:Ljava/lang/String;

    .line 8
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->subtitle:Ljava/lang/String;

    .line 9
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->entities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->idsToIndex:Ljava/util/Map;

    .line 11
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 12
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 13
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p12, p11, 0x1

    const/4 v0, 0x0

    if-eqz p12, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p12, p11, 0x2

    if-eqz p12, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p12, p11, 0x4

    if-eqz p12, :cond_2

    move-object p3, v0

    :cond_2
    and-int/lit8 p12, p11, 0x8

    if-eqz p12, :cond_3

    move-object p4, v0

    :cond_3
    and-int/lit8 p12, p11, 0x10

    if-eqz p12, :cond_4

    move-object p5, v0

    :cond_4
    and-int/lit8 p12, p11, 0x20

    if-eqz p12, :cond_5

    move-object p6, v0

    :cond_5
    and-int/lit8 p12, p11, 0x40

    if-eqz p12, :cond_6

    move-object p7, v0

    :cond_6
    and-int/lit16 p12, p11, 0x80

    if-eqz p12, :cond_7

    move-object p8, v0

    :cond_7
    and-int/lit16 p12, p11, 0x100

    if-eqz p12, :cond_8

    move-object p9, v0

    :cond_8
    and-int/lit16 p11, p11, 0x200

    if-eqz p11, :cond_9

    move-object p10, v0

    .line 14
    :cond_9
    invoke-direct/range {p0 .. p10}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getEntities$annotations()V
    .locals 0
    .annotation runtime Lgk/v;
        names = {
            "data",
            "entities"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->href:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->href:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->next:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->next:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->title:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->title:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v3, 0x2

    .line 57
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->shortTitle:Ljava/lang/String;

    .line 68
    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    :goto_3
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->shortTitle:Ljava/lang/String;

    .line 74
    .line 75
    const/4 v3, 0x3

    .line 76
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_8

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->subtitle:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v1, :cond_9

    .line 89
    .line 90
    :goto_4
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 91
    .line 92
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->subtitle:Ljava/lang/String;

    .line 93
    .line 94
    const/4 v3, 0x4

    .line 95
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_a

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->entities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 106
    .line 107
    if-eqz v1, :cond_b

    .line 108
    .line 109
    :goto_5
    const/4 v1, 0x5

    .line 110
    aget-object v2, v0, v1

    .line 111
    .line 112
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->entities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 113
    .line 114
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_c

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->idsToIndex:Ljava/util/Map;

    .line 125
    .line 126
    if-eqz v1, :cond_d

    .line 127
    .line 128
    :goto_6
    const/4 v1, 0x6

    .line 129
    aget-object v0, v0, v1

    .line 130
    .line 131
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->idsToIndex:Ljava/util/Map;

    .line 132
    .line 133
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_e

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 144
    .line 145
    if-eqz v0, :cond_f

    .line 146
    .line 147
    :goto_7
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/repository/MediaApiPage$$serializer;

    .line 148
    .line 149
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 150
    .line 151
    const/4 v2, 0x7

    .line 152
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_10

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 163
    .line 164
    if-eqz v0, :cond_11

    .line 165
    .line 166
    :goto_8
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 167
    .line 168
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 169
    .line 170
    const/16 v2, 0x8

    .line 171
    .line 172
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_12

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 183
    .line 184
    if-eqz v0, :cond_13

    .line 185
    .line 186
    :goto_9
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;

    .line 187
    .line 188
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 189
    .line 190
    const/16 v1, 0x9

    .line 191
    .line 192
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_13
    return-void
.end method


# virtual methods
.method public final getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->entities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHref()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->href:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIdsToIndex()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNext()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->next:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPage()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShortTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->shortTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setAttributes(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->attributes:Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    return-void
.end method

.method public final setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->entities:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setHref(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->href:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setIdsToIndex(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->idsToIndex:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public final setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-void
.end method

.method public final setNext(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->next:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPage(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->page:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 2
    .line 3
    return-void
.end method

.method public final setShortTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->shortTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setSubtitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
