.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse$$serializer;,
        Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008!\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\u0007\u0018\u0000 T2\u00020\u0001:\u0002UTB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Bq\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u00a2\u0006\u0004\u0008\u0002\u0010\u0019J\'\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0001\u00a2\u0006\u0004\u0008 \u0010!R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0007\u0010#\u0012\u0004\u0008(\u0010\u0003\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R*\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\t\u0010)\u0012\u0004\u0008.\u0010\u0003\u001a\u0004\u0008*\u0010+\"\u0004\u0008,\u0010-R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000b\u0010/\u0012\u0004\u00084\u0010\u0003\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R*\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\r\u00105\u0012\u0004\u0008:\u0010\u0003\u001a\u0004\u00086\u00107\"\u0004\u00088\u00109R*\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000f\u0010;\u0012\u0004\u0008@\u0010\u0003\u001a\u0004\u0008<\u0010=\"\u0004\u0008>\u0010?R5\u0010\u0012\u001a\u000f\u0012\t\u0012\u00070\u0011\u00a2\u0006\u0002\u0008A\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0012\u0010B\u0012\u0004\u0008G\u0010\u0003\u001a\u0004\u0008C\u0010D\"\u0004\u0008E\u0010FR(\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0014\u0010H\u0012\u0004\u0008M\u0010\u0003\u001a\u0004\u0008I\u0010J\"\u0004\u0008K\u0010LR*\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0016\u0010N\u0012\u0004\u0008S\u0010\u0003\u001a\u0004\u0008O\u0010P\"\u0004\u0008Q\u0010R\u00a8\u0006V"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "results",
        "Lcom/apple/android/music/mediaapi/models/Error;",
        "error",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "searchSessionType",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;",
        "searchSessionCatalogueType",
        "",
        "searchTerm",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "recentlySearchedList",
        "Lz9/f;",
        "searchSectionType",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "meta",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Lcom/apple/android/music/mediaapi/models/Error;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/lang/String;Ljava/util/List;Lz9/f;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "getResults",
        "()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "setResults",
        "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V",
        "getResults$annotations",
        "Lcom/apple/android/music/mediaapi/models/Error;",
        "getError",
        "()Lcom/apple/android/music/mediaapi/models/Error;",
        "setError",
        "(Lcom/apple/android/music/mediaapi/models/Error;)V",
        "getError$annotations",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "getSearchSessionType",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "setSearchSessionType",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V",
        "getSearchSessionType$annotations",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;",
        "getSearchSessionCatalogueType",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;",
        "setSearchSessionCatalogueType",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;)V",
        "getSearchSessionCatalogueType$annotations",
        "Ljava/lang/String;",
        "getSearchTerm",
        "()Ljava/lang/String;",
        "setSearchTerm",
        "(Ljava/lang/String;)V",
        "getSearchTerm$annotations",
        "Lbk/e;",
        "Ljava/util/List;",
        "getRecentlySearchedList",
        "()Ljava/util/List;",
        "setRecentlySearchedList",
        "(Ljava/util/List;)V",
        "getRecentlySearchedList$annotations",
        "Lz9/f;",
        "getSearchSectionType",
        "()Lz9/f;",
        "setSearchSectionType",
        "(Lz9/f;)V",
        "getSearchSectionType$annotations",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "getMeta",
        "()Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "setMeta",
        "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V",
        "getMeta$annotations",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse$Companion;


# instance fields
.field private error:Lcom/apple/android/music/mediaapi/models/Error;

.field private meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

.field private recentlySearchedList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private results:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

.field private searchSectionType:Lz9/f;

.field private searchSessionCatalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

.field private searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

.field private searchTerm:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse$Companion;

    .line 8
    .line 9
    const-string v0, "com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType"

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->values()[Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {v0, v2}, LL0/a;->k(Ljava/lang/String;[Ljava/lang/Enum;)Lfk/y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE$Companion;

    .line 20
    .line 21
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE$Companion;->serializer()Lbk/c;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Lfk/e;

    .line 26
    .line 27
    sget-object v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 28
    .line 29
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-direct {v3, v4}, Lfk/e;-><init>(Lbk/c;)V

    .line 34
    .line 35
    .line 36
    sget-object v4, Lz9/f;->Companion:Lz9/f$a;

    .line 37
    .line 38
    invoke-virtual {v4}, Lz9/f$a;->serializer()Lbk/c;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const/16 v5, 0x8

    .line 43
    .line 44
    new-array v5, v5, [Lbk/c;

    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    aput-object v1, v5, v6

    .line 48
    .line 49
    const/4 v6, 0x1

    .line 50
    aput-object v1, v5, v6

    .line 51
    .line 52
    const/4 v6, 0x2

    .line 53
    aput-object v0, v5, v6

    .line 54
    .line 55
    const/4 v0, 0x3

    .line 56
    aput-object v2, v5, v0

    .line 57
    .line 58
    const/4 v0, 0x4

    .line 59
    aput-object v1, v5, v0

    .line 60
    .line 61
    const/4 v0, 0x5

    .line 62
    aput-object v3, v5, v0

    .line 63
    .line 64
    const/4 v0, 0x6

    .line 65
    aput-object v4, v5, v0

    .line 66
    .line 67
    const/4 v0, 0x7

    .line 68
    aput-object v1, v5, v0

    .line 69
    .line 70
    sput-object v5, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->$childSerializers:[Lbk/c;

    .line 71
    .line 72
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lz9/f;->NONE:Lz9/f;

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSectionType:Lz9/f;

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;Lcom/apple/android/music/mediaapi/models/Error;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/lang/String;Ljava/util/List;Lz9/f;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lfk/k0;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p10, p1, 0x1

    const/4 v0, 0x0

    if-nez p10, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->error:Lcom/apple/android/music/mediaapi/models/Error;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->error:Lcom/apple/android/music/mediaapi/models/Error;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionCatalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionCatalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchTerm:Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchTerm:Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->recentlySearchedList:Ljava/util/List;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->recentlySearchedList:Ljava/util/List;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    .line 4
    sget-object p2, Lz9/f;->NONE:Lz9/f;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSectionType:Lz9/f;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSectionType:Lz9/f;

    :goto_6
    and-int/lit16 p1, p1, 0x80

    if-nez p1, :cond_7

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    return-void

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getError$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMeta$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getRecentlySearchedList$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getResults$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSearchSectionType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSearchSessionCatalogueType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSearchSessionType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSearchTerm$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$$serializer;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->error:Lcom/apple/android/music/mediaapi/models/Error;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Error$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/Error$$serializer;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->error:Lcom/apple/android/music/mediaapi/models/Error;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    const/4 v1, 0x2

    .line 53
    aget-object v2, v0, v1

    .line 54
    .line 55
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 56
    .line 57
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionCatalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 68
    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    :goto_3
    const/4 v1, 0x3

    .line 72
    aget-object v2, v0, v1

    .line 73
    .line 74
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionCatalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 75
    .line 76
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchTerm:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v1, :cond_9

    .line 89
    .line 90
    :goto_4
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 91
    .line 92
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchTerm:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->recentlySearchedList:Ljava/util/List;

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
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->recentlySearchedList:Ljava/util/List;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSectionType:Lz9/f;

    .line 125
    .line 126
    sget-object v2, Lz9/f;->NONE:Lz9/f;

    .line 127
    .line 128
    if-eq v1, v2, :cond_d

    .line 129
    .line 130
    :goto_6
    const/4 v1, 0x6

    .line 131
    aget-object v0, v0, v1

    .line 132
    .line 133
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSectionType:Lz9/f;

    .line 134
    .line 135
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_e

    .line 143
    .line 144
    goto :goto_7

    .line 145
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 146
    .line 147
    if-eqz v0, :cond_f

    .line 148
    .line 149
    :goto_7
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 150
    .line 151
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 152
    .line 153
    const/4 v1, 0x7

    .line 154
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_f
    return-void
.end method


# virtual methods
.method public final getError()Lcom/apple/android/music/mediaapi/models/Error;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->error:Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecentlySearchedList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->recentlySearchedList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResults()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchSectionType()Lz9/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSectionType:Lz9/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchSessionCatalogueType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionCatalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchSessionType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setError(Lcom/apple/android/music/mediaapi/models/Error;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->error:Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-void
.end method

.method public final setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-void
.end method

.method public final setRecentlySearchedList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->recentlySearchedList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public final setResults(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 2
    .line 3
    return-void
.end method

.method public final setSearchSectionType(Lz9/f;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSectionType:Lz9/f;

    .line 7
    .line 8
    return-void
.end method

.method public final setSearchSessionCatalogueType(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionCatalogueType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 2
    .line 3
    return-void
.end method

.method public final setSearchSessionType(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    return-void
.end method

.method public final setSearchTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->searchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
