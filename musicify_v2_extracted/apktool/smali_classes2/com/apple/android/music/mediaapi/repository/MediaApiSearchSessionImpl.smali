.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0017\n\u0002\u0010!\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0018\u0000 f2\u00020\u0001:\u0001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J?\u0010\u0018\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J;\u0010\u001f\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\'\u0010\"J\u0015\u0010*\u001a\u0008\u0012\u0004\u0012\u00020)0(H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u0015\u0010,\u001a\u0008\u0012\u0004\u0012\u00020)0(H\u0016\u00a2\u0006\u0004\u0008,\u0010+J\u0015\u0010-\u001a\u0008\u0012\u0004\u0012\u00020)0(H\u0016\u00a2\u0006\u0004\u0008-\u0010+J\u0015\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0(H\u0016\u00a2\u0006\u0004\u0008/\u0010+J\u000f\u00100\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u00080\u0010\"J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0002\u00a2\u0006\u0004\u00084\u00105J\u000f\u00106\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u00086\u0010\"J\u0017\u00108\u001a\u00020\u00122\u0006\u00107\u001a\u00020.H\u0002\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010:\u001a\u00020\u00122\u0006\u00107\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008:\u0010;J\u0017\u0010<\u001a\u00020\u00122\u0006\u00107\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008<\u0010;J3\u0010:\u001a\u00020\u00122\u0008\u0010=\u001a\u0004\u0018\u00010)2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008:\u0010>J\u0019\u0010?\u001a\u0002032\u0008\u00102\u001a\u0004\u0018\u000101H\u0002\u00a2\u0006\u0004\u0008?\u0010@J+\u0010A\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\n2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015H\u0002\u00a2\u0006\u0004\u0008A\u0010BR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010C\u001a\u0004\u0008D\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010FR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010G\u001a\u0004\u0008H\u0010IR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010JR\u001c\u0010L\u001a\u0008\u0012\u0004\u0012\u00020#0K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008O\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Q\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010PR\u0014\u0010T\u001a\u00020S8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008V\u0010JR\u001a\u0010X\u001a\u0008\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u001a\u0010Z\u001a\u0008\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u001a\u0010\\\u001a\u0008\u0012\u0004\u0012\u00020.0W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\\\u0010YR\u001a\u0010]\u001a\u0008\u0012\u0004\u0012\u00020.0(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008]\u0010[R\u001a\u0010^\u001a\u0008\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010YR\u001a\u0010_\u001a\u0008\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010[R\u001a\u0010`\u001a\u0008\u0012\u0004\u0012\u00020)0W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010YR\u001a\u0010a\u001a\u0008\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010[R\u0018\u0010b\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008b\u0010PR\u0018\u0010c\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010PR\u0018\u0010d\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010PR\u0018\u0010e\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008e\u0010P\u00a8\u0006g"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "searchSessionType",
        "Lw9/a;",
        "mediaApi",
        "LNj/G;",
        "scope",
        "<init>",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lw9/a;LNj/G;)V",
        "",
        "currentSearchQueryPattern",
        "()Ljava/lang/String;",
        "searchTerm",
        "LN6/g;",
        "mediaLibraryQueryParams",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
        "entityType",
        "",
        "searchLibrary",
        "(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V",
        "",
        "storeQueryParams",
        "socialQueryParams",
        "searchStoreWithSocial",
        "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V",
        "Lz9/f;",
        "sectionType",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;",
        "catalogueType",
        "queryParams",
        "searchCatalogue",
        "(Ljava/lang/String;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/util/Map;)V",
        "getRecentlySearched",
        "()V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "addRecentlySearched",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "clearRecentlySearched",
        "LQj/n0;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
        "searchRecentlySearchedSharedFlow",
        "()LQj/n0;",
        "searchResultsResponseSharedFlow",
        "searchResultsLoadMoreResponseSharedFlow",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;",
        "searchResultsHintsResponseSharedFlow",
        "cancelAllSearches",
        "",
        "contentType",
        "",
        "queryEntityForContentType",
        "(I)Z",
        "postRecentlySearchedValue",
        "response",
        "postHintsSearchValue",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V",
        "postSearchCatalogueResults",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V",
        "postSearchCatalogueLoadMoreResults",
        "searchResults",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V",
        "getContentTypeToLookInML",
        "(Ljava/lang/Integer;)Z",
        "searchCatalogueHints",
        "(Ljava/lang/String;Ljava/util/Map;)V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "getSearchSessionType",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "Lw9/a;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Ljava/lang/String;",
        "",
        "recentlySearchedList",
        "Ljava/util/List;",
        "LNj/r0;",
        "genericStoreJob",
        "LNj/r0;",
        "storeHintsJob",
        "libraryResultsJob",
        "Ls9/c;",
        "mediaApiSharedPreferences",
        "Ls9/c;",
        "lastSearchedTerm",
        "LQj/i0;",
        "recentlySearchedEvents",
        "LQj/i0;",
        "recentSearchedSharedFlow",
        "LQj/n0;",
        "hintsSearchEvents",
        "hintsSearchSharedFlow",
        "searchResultsEvents",
        "searchResultsSharedFlow",
        "searchResultsLoadMoreEvents",
        "searchResultsLoadMoreSharedFlow",
        "postHintsSearchJob",
        "postRecentlySearchedJob",
        "searchResultsJob",
        "searchResultsLoadMoreJob",
        "Companion",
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private currentSearchQueryPattern:Ljava/lang/String;

.field private genericStoreJob:LNj/r0;

.field private final hintsSearchEvents:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private final hintsSearchSharedFlow:LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private lastSearchedTerm:Ljava/lang/String;

.field private libraryResultsJob:LNj/r0;

.field private final mediaApi:Lw9/a;

.field private final mediaApiSharedPreferences:Ls9/c;

.field private postHintsSearchJob:LNj/r0;

.field private postRecentlySearchedJob:LNj/r0;

.field private final recentSearchedSharedFlow:LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private final recentlySearchedEvents:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private recentlySearchedList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private final scope:LNj/G;

.field private final searchResultsEvents:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private searchResultsJob:LNj/r0;

.field private final searchResultsLoadMoreEvents:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private searchResultsLoadMoreJob:LNj/r0;

.field private final searchResultsLoadMoreSharedFlow:LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private final searchResultsSharedFlow:LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private final searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

.field private storeHintsJob:LNj/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;

    .line 8
    .line 9
    const-string v0, "MediaApiSearchSessionImpl"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;Lw9/a;LNj/G;)V
    .locals 1

    .line 1
    const-string v0, "searchSessionType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mediaApi"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "scope"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->mediaApi:Lw9/a;

    .line 22
    .line 23
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 24
    .line 25
    const-string p1, ""

    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->currentSearchQueryPattern:Ljava/lang/String;

    .line 28
    .line 29
    new-instance p1, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 35
    .line 36
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiSharedPreferences$SV_MediaApi_release()Ls9/c;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->mediaApiSharedPreferences:Ls9/c;

    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    const/4 p2, 0x0

    .line 46
    const/4 p3, 0x7

    .line 47
    invoke-static {p1, p1, p2, p3}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedEvents:LQj/i0;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentSearchedSharedFlow:LQj/n0;

    .line 58
    .line 59
    invoke-static {p1, p1, p2, p3}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->hintsSearchEvents:LQj/i0;

    .line 64
    .line 65
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->hintsSearchSharedFlow:LQj/n0;

    .line 70
    .line 71
    invoke-static {p1, p1, p2, p3}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsEvents:LQj/i0;

    .line 76
    .line 77
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsSharedFlow:LQj/n0;

    .line 82
    .line 83
    invoke-static {p1, p1, p2, p3}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsLoadMoreEvents:LQj/i0;

    .line 88
    .line 89
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsLoadMoreSharedFlow:LQj/n0;

    .line 94
    .line 95
    return-void
.end method

.method public static final synthetic access$getContentTypeToLookInML(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/Integer;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->getContentTypeToLookInML(Ljava/lang/Integer;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$getHintsSearchEvents$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)LQj/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->hintsSearchEvents:LQj/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLastSearchedTerm$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->lastSearchedTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLibraryResultsJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->libraryResultsJob:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMediaApi$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->mediaApi:Lw9/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMediaApiSharedPreferences$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ls9/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->mediaApiSharedPreferences:Ls9/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getRecentlySearchedEvents$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)LQj/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedEvents:LQj/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getRecentlySearchedList$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSearchResultsEvents$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)LQj/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsEvents:LQj/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSearchResultsLoadMoreEvents$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)LQj/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsLoadMoreEvents:LQj/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$postHintsSearchValue(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postHintsSearchValue(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$postRecentlySearchedValue(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postRecentlySearchedValue()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$postSearchCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postSearchCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$queryEntityForContentType(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;I)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->queryEntityForContentType(I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$setRecentlySearchedList$p(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method private final getContentTypeToLookInML(Ljava/lang/Integer;)Z
    .locals 2

    .line 1
    const/4 p0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x6

    .line 10
    if-eq v0, v1, :cond_8

    .line 11
    .line 12
    :goto_0
    if-nez p1, :cond_1

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x4

    .line 20
    if-eq v0, v1, :cond_8

    .line 21
    .line 22
    :goto_1
    if-nez p1, :cond_2

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x3

    .line 30
    if-eq v0, v1, :cond_8

    .line 31
    .line 32
    :goto_2
    if-nez p1, :cond_3

    .line 33
    .line 34
    goto :goto_3

    .line 35
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eq v0, p0, :cond_8

    .line 40
    .line 41
    :goto_3
    if-nez p1, :cond_4

    .line 42
    .line 43
    goto :goto_4

    .line 44
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/16 v1, 0x1b

    .line 49
    .line 50
    if-eq v0, v1, :cond_8

    .line 51
    .line 52
    :goto_4
    if-nez p1, :cond_5

    .line 53
    .line 54
    goto :goto_5

    .line 55
    :cond_5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    const/16 v1, 0x1e

    .line 60
    .line 61
    if-eq v0, v1, :cond_8

    .line 62
    .line 63
    :goto_5
    if-nez p1, :cond_6

    .line 64
    .line 65
    goto :goto_6

    .line 66
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    const/4 v0, 0x2

    .line 71
    if-ne p1, v0, :cond_7

    .line 72
    .line 73
    goto :goto_7

    .line 74
    :cond_7
    :goto_6
    const/4 p0, 0x0

    .line 75
    :cond_8
    :goto_7
    return p0
.end method

.method private final postHintsSearchValue(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postHintsSearchJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postHintsSearchJob:LNj/r0;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postHintsSearchValue$1;

    .line 23
    .line 24
    invoke-direct {v2, p0, p1, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postHintsSearchValue$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x3

    .line 28
    invoke-static {v0, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postHintsSearchJob:LNj/r0;

    .line 33
    .line 34
    return-void
.end method

.method private final postRecentlySearchedValue()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postRecentlySearchedJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postRecentlySearchedJob:LNj/r0;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postRecentlySearchedValue$1;

    .line 23
    .line 24
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postRecentlySearchedValue$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    invoke-static {v0, v1, v1, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postRecentlySearchedJob:LNj/r0;

    .line 33
    .line 34
    return-void
.end method

.method private final postSearchCatalogueLoadMoreResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsLoadMoreJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsLoadMoreJob:LNj/r0;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;

    .line 23
    .line 24
    invoke-direct {v2, p0, p1, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueLoadMoreResults$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x3

    .line 28
    invoke-static {v0, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsLoadMoreJob:LNj/r0;

    .line 33
    .line 34
    return-void
.end method

.method private final postSearchCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsJob:LNj/r0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0}, LNj/r0;->isActive()Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsJob:LNj/r0;

    if-eqz v0, :cond_0

    .line 3
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueResults$1;

    invoke-direct {v2, p0, p1, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$postSearchCatalogueResults$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lkotlin/coroutines/Continuation;)V

    const/4 p1, 0x3

    invoke-static {v0, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsJob:LNj/r0;

    return-void
.end method

.method private final postSearchCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p1, p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchSessionType(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V

    :cond_0
    if-eqz p1, :cond_1

    .line 6
    invoke-virtual {p1, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchSessionCatalogueType(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;)V

    :cond_1
    if-eqz p1, :cond_2

    .line 7
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchSectionType(Lz9/f;)V

    :cond_2
    if-eqz p1, :cond_3

    .line 8
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postSearchCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    :cond_3
    return-void
.end method

.method public static synthetic postSearchCatalogueResults$default(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p4, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->CATALOGUE:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 6
    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postSearchCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final queryEntityForContentType(I)Z
    .locals 1

    .line 1
    const/4 p0, 0x1

    .line 2
    if-eq p1, p0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x6

    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    const/16 v0, 0x1b

    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    const/16 v0, 0x1e

    .line 21
    .line 22
    if-eq p1, v0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    :cond_0
    return p0
.end method

.method private final searchCatalogueHints(Ljava/lang/String;Ljava/util/Map;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->storeHintsJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 10
    .line 11
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 12
    .line 13
    sget-object v2, LXj/b;->b:LXj/b;

    .line 14
    .line 15
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;

    .line 16
    .line 17
    invoke-direct {v3, p0, p1, p2, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogueHints$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x2

    .line 21
    invoke-static {v0, v2, v1, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->storeHintsJob:LNj/r0;

    .line 26
    .line 27
    return-void
.end method

.method public static final transformSearchResultsToMediaApi(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$Companion;->transformSearchResultsToMediaApi(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public addRecentlySearched(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 5

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->mediaApiSharedPreferences:Ls9/c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, Ls9/c;->e()Ljava/util/ArrayList;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    new-instance v0, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 41
    .line 42
    check-cast v0, Ljava/util/Collection;

    .line 43
    .line 44
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_4

    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 51
    .line 52
    check-cast v0, Ljava/lang/Iterable;

    .line 53
    .line 54
    new-instance v1, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-eqz v2, :cond_3

    .line 68
    .line 69
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    move-object v3, v2

    .line 74
    check-cast v3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_2

    .line 89
    .line 90
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_4

    .line 99
    .line 100
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v0, v1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 103
    .line 104
    .line 105
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 106
    .line 107
    const/4 v1, 0x0

    .line 108
    invoke-interface {v0, v1, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 112
    .line 113
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    const/16 v0, 0x14

    .line 118
    .line 119
    if-le p1, v0, :cond_5

    .line 120
    .line 121
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 122
    .line 123
    invoke-static {p1}, Lbi/v;->W(Ljava/util/List;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Ljava/util/Collection;

    .line 128
    .line 129
    invoke-static {p1}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 134
    .line 135
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 136
    .line 137
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 138
    .line 139
    .line 140
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->mediaApiSharedPreferences:Ls9/c;

    .line 141
    .line 142
    if-eqz p1, :cond_6

    .line 143
    .line 144
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 145
    .line 146
    invoke-interface {p1, v0}, Ls9/c;->h(Ljava/util/List;)V

    .line 147
    .line 148
    .line 149
    :cond_6
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postRecentlySearchedValue()V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public cancelAllSearches()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->genericStoreJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->storeHintsJob:LNj/r0;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->libraryResultsJob:LNj/r0;

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 21
    .line 22
    .line 23
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postRecentlySearchedJob:LNj/r0;

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-ne v0, v2, :cond_3

    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postRecentlySearchedJob:LNj/r0;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postHintsSearchJob:LNj/r0;

    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-ne v0, v2, :cond_4

    .line 50
    .line 51
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postHintsSearchJob:LNj/r0;

    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 56
    .line 57
    .line 58
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsJob:LNj/r0;

    .line 59
    .line 60
    if-eqz v0, :cond_5

    .line 61
    .line 62
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-ne v0, v2, :cond_5

    .line 67
    .line 68
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsJob:LNj/r0;

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 73
    .line 74
    .line 75
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsLoadMoreJob:LNj/r0;

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-ne v0, v2, :cond_6

    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsLoadMoreJob:LNj/r0;

    .line 86
    .line 87
    if-eqz p0, :cond_6

    .line 88
    .line 89
    invoke-interface {p0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 90
    .line 91
    .line 92
    :cond_6
    return-void
.end method

.method public clearRecentlySearched()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentlySearchedList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->mediaApiSharedPreferences:Ls9/c;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, Ls9/c;->c()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->postRecentlySearchedValue()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public currentSearchQueryPattern()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->currentSearchQueryPattern:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRecentlySearched()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->genericStoreJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 10
    .line 11
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 12
    .line 13
    sget-object v2, LXj/b;->b:LXj/b;

    .line 14
    .line 15
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;

    .line 16
    .line 17
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$getRecentlySearched$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x2

    .line 21
    invoke-static {v0, v2, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->genericStoreJob:LNj/r0;

    .line 26
    .line 27
    return-void
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchSessionType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchSessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    return-object p0
.end method

.method public searchCatalogue(Ljava/lang/String;Lz9/f;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Ljava/util/Map;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lz9/f;",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "searchTerm"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sectionType"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "catalogueType"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "queryParams"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;->HINTS:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;

    .line 22
    .line 23
    if-ne p3, v0, :cond_0

    .line 24
    .line 25
    invoke-direct {p0, p1, p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchCatalogueHints(Ljava/lang/String;Ljava/util/Map;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 30
    .line 31
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 32
    .line 33
    sget-object v1, LXj/b;->b:LXj/b;

    .line 34
    .line 35
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;

    .line 36
    .line 37
    const/4 v8, 0x0

    .line 38
    move-object v4, p0

    .line 39
    move-object v5, p1

    .line 40
    move-object v7, p2

    .line 41
    move-object v3, p3

    .line 42
    move-object v6, p4

    .line 43
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchCatalogue$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Lz9/f;Lkotlin/coroutines/Continuation;)V

    .line 44
    .line 45
    .line 46
    const/4 p0, 0x2

    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-static {v0, v1, p1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    iput-object p0, v4, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->genericStoreJob:LNj/r0;

    .line 53
    .line 54
    return-void
.end method

.method public searchLibrary(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;)V
    .locals 10

    .line 1
    const-string v0, "searchTerm"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mediaLibraryQueryParams"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "entityType"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v5, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 17
    .line 18
    invoke-direct {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->libraryResultsJob:LNj/r0;

    .line 22
    .line 23
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->libraryResultsJob:LNj/r0;

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-interface {v0, v8}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->lastSearchedTerm:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 37
    .line 38
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 39
    .line 40
    sget-object v9, LXj/b;->b:LXj/b;

    .line 41
    .line 42
    new-instance v1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;

    .line 43
    .line 44
    const/4 v7, 0x0

    .line 45
    move-object v6, p0

    .line 46
    move-object v2, p1

    .line 47
    move-object v3, p2

    .line 48
    move-object v4, p3

    .line 49
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchLibrary$1;-><init>(Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/MediaLibrary$e;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x2

    .line 53
    invoke-static {v0, v9, v8, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    iput-object p0, v6, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->libraryResultsJob:LNj/r0;

    .line 58
    .line 59
    return-void
.end method

.method public searchRecentlySearchedSharedFlow()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->recentSearchedSharedFlow:LQj/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method public searchResultsHintsResponseSharedFlow()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchHintsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->hintsSearchSharedFlow:LQj/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method public searchResultsLoadMoreResponseSharedFlow()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsLoadMoreSharedFlow:LQj/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method public searchResultsResponseSharedFlow()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->searchResultsSharedFlow:LQj/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method public searchStoreWithSocial(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "searchTerm"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "storeQueryParams"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "socialQueryParams"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->scope:LNj/G;

    .line 17
    .line 18
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 19
    .line 20
    sget-object v1, LXj/b;->b:LXj/b;

    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;

    .line 23
    .line 24
    const/4 v7, 0x0

    .line 25
    move-object v3, p0

    .line 26
    move-object v4, p1

    .line 27
    move-object v5, p2

    .line 28
    move-object v6, p3

    .line 29
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl$searchStoreWithSocial$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x2

    .line 33
    const/4 p1, 0x0

    .line 34
    invoke-static {v0, v1, p1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    iput-object p0, v3, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSessionImpl;->genericStoreJob:LNj/r0;

    .line 39
    .line 40
    return-void
.end method
