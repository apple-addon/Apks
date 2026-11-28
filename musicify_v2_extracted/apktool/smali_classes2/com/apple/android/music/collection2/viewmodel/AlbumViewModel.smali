.class public final Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;
.super Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00da\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u0000 z2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001{B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0011H\u0014\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00022\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0014\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001d\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008#\u0010$J%\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0%2\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u001cH\u0014\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010+\u001a\u00020*H\u0014\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008-\u0010,J\u000f\u0010/\u001a\u0004\u0018\u00010.\u00a2\u0006\u0004\u0008/\u00100J\u0017\u00103\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u00083\u00104J\u0017\u00105\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016\u00a2\u0006\u0004\u00085\u00104J\u0011\u00107\u001a\u0004\u0018\u000106H\u0014\u00a2\u0006\u0004\u00087\u00108J\u0017\u0010:\u001a\u00020*2\u0006\u00102\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u000f\u0010<\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008<\u0010,J\u000f\u0010=\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008=\u0010,J\u0017\u0010?\u001a\u00020*2\u0006\u0010>\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008?\u0010@J\"\u0010C\u001a\u00020*2\u0008\u0010A\u001a\u0004\u0018\u00010\u001c2\u0006\u0010B\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0004\u0008C\u0010DJ\u000f\u0010E\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008E\u0010,J\u0012\u0010G\u001a\u0004\u0018\u00010FH\u0096@\u00a2\u0006\u0004\u0008G\u0010HJ\u0017\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010J\u001a\u00020I\u00a2\u0006\u0004\u0008L\u0010MJ\u0019\u0010O\u001a\u0004\u0018\u00010\u000e2\u0006\u0010N\u001a\u00020IH\u0016\u00a2\u0006\u0004\u0008O\u0010PJ\u001b\u0010S\u001a\u0004\u0018\u00010\u00022\u0008\u0010R\u001a\u0004\u0018\u00010QH\u0002\u00a2\u0006\u0004\u0008S\u0010TJ\u000f\u0010U\u001a\u000206H\u0002\u00a2\u0006\u0004\u0008U\u00108J\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008V\u0010)J\u000f\u0010W\u001a\u00020*H\u0002\u00a2\u0006\u0004\u0008W\u0010,J\u0019\u0010Y\u001a\u00020\u000e2\u0008\u0010X\u001a\u0004\u0018\u00010\u001eH\u0002\u00a2\u0006\u0004\u0008Y\u0010ZJ\u0019\u0010\\\u001a\u00020*2\u0008\u0010[\u001a\u0004\u0018\u00010IH\u0002\u00a2\u0006\u0004\u0008\\\u0010]J\u001f\u0010`\u001a\u0008\u0012\u0004\u0012\u00020_0!2\u0008\u0010^\u001a\u0004\u0018\u00010\u0002H\u0002\u00a2\u0006\u0004\u0008`\u0010$R \u0010b\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020I0a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR\u0016\u0010d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR!\u0010n\u001a\u0008\u0012\u0004\u0012\u00020\u000e0i8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008j\u0010k\u001a\u0004\u0008l\u0010mR!\u0010s\u001a\u0008\u0012\u0004\u0012\u00020\u000e0o8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008p\u0010k\u001a\u0004\u0008q\u0010rR\'\u0010v\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020_0!0o8FX\u0086\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008t\u0010k\u001a\u0004\u0008u\u0010rR\u0013\u0010y\u001a\u0004\u0018\u00010\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008w\u0010x\u00a8\u0006|"
    }
    d2 = {
        "Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;",
        "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;",
        "Lcom/apple/android/music/mediaapi/models/Album;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;",
        "pageRenderEvent",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V",
        "",
        "shouldLogPageEvent",
        "()Z",
        "Landroidx/lifecycle/H;",
        "loadDataFromRepo",
        "()Landroidx/lifecycle/H;",
        "entity",
        "LB7/d;",
        "transformToHeaderMetadata",
        "(Lcom/apple/android/music/mediaapi/models/Album;)LB7/d;",
        "LA7/a;",
        "transformToFooter",
        "(Lcom/apple/android/music/mediaapi/models/Album;)LA7/a;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entityTracks",
        "",
        "getTrackCount",
        "(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "",
        "LD7/h;",
        "transformToTrackList",
        "(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/util/List;",
        "Lkotlin/Pair;",
        "getLibraryItemCounts",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;",
        "hasPlayableTracks",
        "(Lcom/apple/android/music/mediaapi/models/Album;)Z",
        "",
        "onPageDataSourceInitiated",
        "()V",
        "playInAddMusicMode",
        "LJ9/a;",
        "getPlaylistSession",
        "()LJ9/a;",
        "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;",
        "e",
        "onContainerRemovedFromLibrary",
        "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V",
        "onTracksRemovedFromLibrary",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "buildResyncQueryCmd",
        "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
        "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;",
        "onTracksOfflineRemoved",
        "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V",
        "onContainerOfflineRemoved",
        "onContainerDownloadsSettled",
        "likeState",
        "onContainerFavoriteUpdated",
        "(I)V",
        "item",
        "pos",
        "onTrackAddedToLibrary",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "onCollectionAddedToMediaLibrary",
        "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
        "fetchLibraryAttributesFromSource",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "key",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "getViewRelationship",
        "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "viewKey",
        "isDirectlyRelatedContent",
        "(Ljava/lang/String;)Ljava/lang/Boolean;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "mediaApiResponse",
        "handleAlbumResponse",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;",
        "buildAlbumQueryCmd",
        "shouldShowCompleteAlbumRow",
        "publishShowCompleteAlbumRow",
        "contentType",
        "allowsFavoriteState",
        "(Ljava/lang/Integer;)Z",
        "adamId",
        "removeTracksFromData",
        "(Ljava/lang/String;)V",
        "album",
        "LC7/a;",
        "buildSortedViews",
        "",
        "extraMap",
        "Ljava/util/Map;",
        "hasLoggedPageEvent",
        "Z",
        "Lz7/a;",
        "mapper",
        "Lz7/a;",
        "LQj/j0;",
        "_showCompleteAlbumRowVisible$delegate",
        "Lai/k;",
        "get_showCompleteAlbumRowVisible",
        "()LQj/j0;",
        "_showCompleteAlbumRowVisible",
        "LQj/x0;",
        "showCompleteAlbumRowVisible$delegate",
        "getShowCompleteAlbumRowVisible",
        "()LQj/x0;",
        "showCompleteAlbumRowVisible",
        "sortedViews$delegate",
        "getSortedViews",
        "sortedViews",
        "getCurrentAlbum",
        "()Lcom/apple/android/music/mediaapi/models/Album;",
        "currentAlbum",
        "Companion",
        "a",
        "app_fuseRelease"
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
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$a;

.field private static final TAG:Ljava/lang/String; = "AlbumViewModel"


# instance fields
.field private final _showCompleteAlbumRowVisible$delegate:Lai/k;

.field private final extraMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private hasLoggedPageEvent:Z

.field private final mapper:Lz7/a;

.field private final showCompleteAlbumRowVisible$delegate:Lai/k;

.field private final sortedViews$delegate:Lai/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->Companion:Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 6

    .line 1
    const-string v0, "activityLevelAttributesReaderInterface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerLevelAttributesReaderInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notifyActivityOfChanges"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 17
    .line 18
    .line 19
    const-string p1, "popularity"

    .line 20
    .line 21
    const-string p2, "offers"

    .line 22
    .line 23
    const-string p3, "extendedAssetUrls"

    .line 24
    .line 25
    const-string p4, "editorialArtwork"

    .line 26
    .line 27
    const-string p5, "editorialVideo"

    .line 28
    .line 29
    filled-new-array {p3, p1, p2, p4, p5}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    move-object v0, p1

    .line 38
    check-cast v0, Ljava/lang/Iterable;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    const-string v1, ","

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    const/16 v5, 0x3e

    .line 46
    .line 47
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance p2, Lkotlin/Pair;

    .line 52
    .line 53
    const-string p3, "extend"

    .line 54
    .line 55
    invoke-direct {p2, p3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const-string p1, "record-labels"

    .line 59
    .line 60
    const-string p3, "works"

    .line 61
    .line 62
    filled-new-array {p1, p3}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    move-object v0, p1

    .line 71
    check-cast v0, Ljava/lang/Iterable;

    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    const/4 v4, 0x0

    .line 75
    const-string v1, ","

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    const/16 v5, 0x3e

    .line 79
    .line 80
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    new-instance p3, Lkotlin/Pair;

    .line 85
    .line 86
    const-string p4, "include"

    .line 87
    .line 88
    invoke-direct {p3, p4, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    new-instance p1, Lkotlin/Pair;

    .line 92
    .line 93
    const-string p4, "relate[works]"

    .line 94
    .line 95
    const-string p5, "tracks"

    .line 96
    .line 97
    invoke-direct {p1, p4, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    filled-new-array {p2, p3, p1}, [Lkotlin/Pair;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {p1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->extraMap:Ljava/util/Map;

    .line 109
    .line 110
    new-instance p1, Lz7/a;

    .line 111
    .line 112
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 113
    .line 114
    .line 115
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->mapper:Lz7/a;

    .line 116
    .line 117
    new-instance p1, LF7/a;

    .line 118
    .line 119
    const/4 p2, 0x0

    .line 120
    invoke-direct {p1, p2}, LF7/a;-><init>(I)V

    .line 121
    .line 122
    .line 123
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->_showCompleteAlbumRowVisible$delegate:Lai/k;

    .line 128
    .line 129
    new-instance p1, LF7/b;

    .line 130
    .line 131
    const/4 p2, 0x0

    .line 132
    invoke-direct {p1, p0, p2}, LF7/b;-><init>(Ljava/lang/Object;I)V

    .line 133
    .line 134
    .line 135
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->showCompleteAlbumRowVisible$delegate:Lai/k;

    .line 140
    .line 141
    new-instance p1, LF7/c;

    .line 142
    .line 143
    invoke-direct {p1, p0, p2}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 144
    .line 145
    .line 146
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->sortedViews$delegate:Lai/k;

    .line 151
    .line 152
    return-void
.end method

.method private static final _showCompleteAlbumRowVisible_delegate$lambda$0()LQj/j0;
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static final synthetic access$buildSortedViews(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/models/Album;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->buildSortedViews(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final allowsFavoriteState(Ljava/lang/Integer;)Z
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
    const/4 v1, 0x4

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
    const/4 v1, 0x6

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
    const/16 v1, 0x24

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
    const/4 v1, 0x2

    .line 60
    if-eq v0, v1, :cond_8

    .line 61
    .line 62
    :goto_5
    if-nez p1, :cond_6

    .line 63
    .line 64
    goto :goto_6

    .line 65
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    const/4 v0, 0x5

    .line 70
    if-ne p1, v0, :cond_7

    .line 71
    .line 72
    goto :goto_7

    .line 73
    :cond_7
    :goto_6
    const/4 p0, 0x0

    .line 74
    :cond_8
    :goto_7
    return p0
.end method

.method private final buildAlbumQueryCmd()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->extraMap:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {v0}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    sget-object v1, LC7/b;->b:Ljava/util/List;

    .line 24
    .line 25
    move-object v2, v1

    .line 26
    check-cast v2, Ljava/lang/Iterable;

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    const-string v3, ","

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    const/16 v7, 0x3e

    .line 34
    .line 35
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, Lja/T0;->d()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    sget-object v1, LC7/b;->c:Ljava/util/List;

    .line 47
    .line 48
    move-object v2, v1

    .line 49
    check-cast v2, Ljava/lang/Iterable;

    .line 50
    .line 51
    const/4 v5, 0x0

    .line 52
    const/4 v6, 0x0

    .line 53
    const-string v3, ","

    .line 54
    .line 55
    const/4 v4, 0x0

    .line 56
    const/16 v7, 0x3e

    .line 57
    .line 58
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    sget-object v1, LC7/b;->a:Ljava/util/List;

    .line 64
    .line 65
    move-object v2, v1

    .line 66
    check-cast v2, Ljava/lang/Iterable;

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    const/4 v6, 0x0

    .line 70
    const-string v3, ","

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    const/16 v7, 0x3e

    .line 74
    .line 75
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    :goto_0
    const-string v2, "views"

    .line 80
    .line 81
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    new-instance v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 85
    .line 86
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/models/Album;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    if-eqz v2, :cond_3

    .line 94
    .line 95
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    if-lez v3, :cond_2

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_2
    const/4 v2, 0x0

    .line 103
    :goto_1
    if-nez v2, :cond_4

    .line 104
    .line 105
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getCloudId()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    :cond_4
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getPersistentId()Ljava/lang/Long;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    if-eqz v2, :cond_5

    .line 117
    .line 118
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 119
    .line 120
    .line 121
    move-result-wide v2

    .line 122
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 123
    .line 124
    .line 125
    :cond_5
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->ALBUMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 126
    .line 127
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    new-instance v2, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 135
    .line 136
    invoke-direct {v2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    new-instance v1, LN6/f$a;

    .line 148
    .line 149
    invoke-direct {v1}, LN6/f$a;-><init>()V

    .line 150
    .line 151
    .line 152
    new-instance v2, LN6/j;

    .line 153
    .line 154
    const/16 v3, 0x1f4

    .line 155
    .line 156
    invoke-direct {v2, v3}, LN6/j;-><init>(I)V

    .line 157
    .line 158
    .line 159
    iput-object v2, v1, LN6/h$a;->b:LN6/j;

    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    const/16 v3, 0x8

    .line 166
    .line 167
    const/4 v4, 0x2

    .line 168
    const/4 v5, 0x1

    .line 169
    if-ne v2, v5, :cond_8

    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v2, Ljava/lang/Boolean;

    .line 180
    .line 181
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-nez v2, :cond_8

    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly()Z

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    if-eqz v2, :cond_6

    .line 192
    .line 193
    sget-object v2, LN6/g$a;->Downloaded:LN6/g$a;

    .line 194
    .line 195
    iput-object v2, v1, LN6/h$a;->c:LN6/g$a;

    .line 196
    .line 197
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getFilterByEntity()LF9/a;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    if-eqz v2, :cond_7

    .line 202
    .line 203
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getFilterByEntity()LF9/a;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    invoke-static {p0}, LF9/o;->c(LF9/a;)LM6/d;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    if-eqz p0, :cond_7

    .line 212
    .line 213
    new-instance v2, LM6/c;

    .line 214
    .line 215
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    const-string v6, "singletonList(...)"

    .line 220
    .line 221
    invoke-static {p0, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-direct {v2, p0}, LM6/c;-><init>(Ljava/util/List;)V

    .line 225
    .line 226
    .line 227
    iput-object v2, v1, LN6/f$a;->q:LM6/c;

    .line 228
    .line 229
    :cond_7
    new-instance p0, LN6/f;

    .line 230
    .line 231
    invoke-direct {p0, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-static {v1}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 255
    .line 256
    .line 257
    move-result-object p0

    .line 258
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    invoke-static {v1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    invoke-virtual {p0, v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 279
    .line 280
    .line 281
    goto :goto_2

    .line 282
    :cond_8
    const/4 p0, 0x0

    .line 283
    iput-boolean p0, v1, LN6/h$a;->f:Z

    .line 284
    .line 285
    new-instance p0, LN6/f;

    .line 286
    .line 287
    invoke-direct {p0, v1}, LN6/f;-><init>(LN6/f$a;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 291
    .line 292
    .line 293
    move-result-object p0

    .line 294
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    filled-new-array {v1, v2}, [Ljava/lang/Integer;

    .line 303
    .line 304
    .line 305
    move-result-object v1

    .line 306
    invoke-static {v1}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 315
    .line 316
    .line 317
    move-result-object v1

    .line 318
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    filled-new-array {v1, v2, v3}, [Ljava/lang/Integer;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    invoke-static {v1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 335
    .line 336
    .line 337
    move-result-object p0

    .line 338
    invoke-virtual {p0, v5}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 339
    .line 340
    .line 341
    :goto_2
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    return-object p0
.end method

.method private final buildSortedViews(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            ")",
            "Ljava/util/List<",
            "LC7/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    if-eqz p1, :cond_d

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_8

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_d

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_d

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    goto/16 :goto_8

    .line 32
    .line 33
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    array-length v2, p1

    .line 39
    const/4 v3, 0x0

    .line 40
    move v4, v3

    .line 41
    :goto_0
    if-ge v4, v2, :cond_d

    .line 42
    .line 43
    aget-object v5, p1, v4

    .line 44
    .line 45
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    check-cast v6, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 50
    .line 51
    const/4 v7, 0x0

    .line 52
    if-nez v6, :cond_2

    .line 53
    .line 54
    goto/16 :goto_7

    .line 55
    .line 56
    :cond_2
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    if-eqz v8, :cond_b

    .line 61
    .line 62
    new-instance v9, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    array-length v10, v8

    .line 68
    move v11, v3

    .line 69
    :goto_1
    if-ge v11, v10, :cond_4

    .line 70
    .line 71
    aget-object v12, v8, v11

    .line 72
    .line 73
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 74
    .line 75
    .line 76
    move-result-object v13

    .line 77
    if-eqz v13, :cond_3

    .line 78
    .line 79
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    :cond_3
    add-int/lit8 v11, v11, 0x1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    if-nez v8, :cond_5

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_5
    move-object v9, v7

    .line 93
    :goto_2
    if-eqz v9, :cond_b

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-interface {v8}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    check-cast v8, Ljava/lang/Boolean;

    .line 104
    .line 105
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    if-eqz v8, :cond_8

    .line 110
    .line 111
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    if-eqz v8, :cond_6

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_6
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 123
    .line 124
    .line 125
    move-result v10

    .line 126
    if-eqz v10, :cond_8

    .line 127
    .line 128
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    check-cast v10, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 133
    .line 134
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 135
    .line 136
    .line 137
    move-result v10

    .line 138
    const/4 v11, 0x6

    .line 139
    if-eq v10, v11, :cond_7

    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_7
    move-object v9, v7

    .line 143
    :cond_8
    :goto_4
    if-eqz v9, :cond_b

    .line 144
    .line 145
    new-instance v7, LC7/a;

    .line 146
    .line 147
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getNext()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v6

    .line 155
    const/4 v10, 0x1

    .line 156
    if-eqz v6, :cond_a

    .line 157
    .line 158
    invoke-static {v6}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 159
    .line 160
    .line 161
    move-result v6

    .line 162
    if-eqz v6, :cond_9

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :cond_9
    move v6, v3

    .line 166
    goto :goto_6

    .line 167
    :cond_a
    :goto_5
    move v6, v10

    .line 168
    :goto_6
    xor-int/2addr v6, v10

    .line 169
    invoke-direct {v7, v5, v8, v9, v6}, LC7/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 170
    .line 171
    .line 172
    :cond_b
    :goto_7
    if-eqz v7, :cond_c

    .line 173
    .line 174
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    :cond_c
    add-int/lit8 v4, v4, 0x1

    .line 178
    .line 179
    goto/16 :goto_0

    .line 180
    .line 181
    :cond_d
    :goto_8
    return-object v0
.end method

.method private final get_showCompleteAlbumRowVisible()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->_showCompleteAlbumRowVisible$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/j0;

    .line 8
    .line 9
    return-object p0
.end method

.method private final handleAlbumResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->recordPageResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 5
    .line 6
    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move-object v2, v1

    .line 16
    :goto_0
    const/4 v3, 0x0

    .line 17
    if-eqz v2, :cond_b

    .line 18
    .line 19
    array-length v4, v2

    .line 20
    if-nez v4, :cond_2

    .line 21
    .line 22
    goto/16 :goto_4

    .line 23
    .line 24
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getMetricsPageRenderEvent()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_4

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getFromCache()Ljava/lang/Boolean;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    move p1, v3

    .line 42
    :goto_1
    invoke-virtual {v0, p1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataResponseCached(Z)V

    .line 43
    .line 44
    .line 45
    :cond_4
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 50
    .line 51
    if-eqz v0, :cond_5

    .line 52
    .line 53
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_5
    move-object p1, v1

    .line 57
    :goto_2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 58
    .line 59
    .line 60
    if-eqz p1, :cond_6

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-eqz p1, :cond_6

    .line 67
    .line 68
    const-string v0, "tracks"

    .line 69
    .line 70
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 75
    .line 76
    if-eqz p1, :cond_6

    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getIdsToIndex()Ljava/util/Map;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    goto :goto_3

    .line 83
    :cond_6
    move-object p1, v1

    .line 84
    :goto_3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setIdsToIndex(Ljava/util/Map;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getUrl()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-nez p1, :cond_8

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 98
    .line 99
    if-eqz p1, :cond_7

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    :cond_7
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setUrl(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getMetricsPageRenderEvent()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_9

    .line 113
    .line 114
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 115
    .line 116
    .line 117
    move-result-wide v0

    .line 118
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataParseEndTime(J)V

    .line 119
    .line 120
    .line 121
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->onPageDataSourceInitiated()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 129
    .line 130
    if-eqz p1, :cond_a

    .line 131
    .line 132
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    if-eqz p1, :cond_a

    .line 137
    .line 138
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHasExtendedUrls()Ljava/lang/Boolean;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    if-eqz p1, :cond_a

    .line 143
    .line 144
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    :cond_a
    if-eqz v3, :cond_13

    .line 149
    .line 150
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    if-eqz p1, :cond_13

    .line 155
    .line 156
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 161
    .line 162
    if-eqz p1, :cond_13

    .line 163
    .line 164
    sget-object v0, LW9/b;->a:Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackCache;

    .line 165
    .line 166
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-static {v0, p1}, LW9/b;->b(LNj/G;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_a

    .line 174
    .line 175
    :cond_b
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 180
    .line 181
    if-eqz v2, :cond_c

    .line 182
    .line 183
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    :cond_c
    if-eqz v1, :cond_e

    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    if-nez v1, :cond_d

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_d
    move v1, v3

    .line 197
    goto :goto_6

    .line 198
    :cond_e
    :goto_5
    move v1, v0

    .line 199
    :goto_6
    if-eqz v1, :cond_12

    .line 200
    .line 201
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 206
    .line 207
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 208
    .line 209
    .line 210
    move-result v4

    .line 211
    if-nez v4, :cond_11

    .line 212
    .line 213
    if-eqz p1, :cond_11

    .line 214
    .line 215
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    if-eqz p1, :cond_11

    .line 220
    .line 221
    array-length v4, p1

    .line 222
    move v5, v3

    .line 223
    :goto_7
    if-ge v5, v4, :cond_11

    .line 224
    .line 225
    aget-object v6, p1, v5

    .line 226
    .line 227
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 228
    .line 229
    .line 230
    move-result-object v6

    .line 231
    if-eqz v6, :cond_f

    .line 232
    .line 233
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 234
    .line 235
    .line 236
    move-result v6

    .line 237
    goto :goto_8

    .line 238
    :cond_f
    move v6, v3

    .line 239
    :goto_8
    const/16 v7, 0x190

    .line 240
    .line 241
    if-gt v7, v6, :cond_10

    .line 242
    .line 243
    const/16 v7, 0x1f4

    .line 244
    .line 245
    if-ge v6, v7, :cond_10

    .line 246
    .line 247
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTENT_NOT_AVAILABLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_10
    add-int/2addr v5, v0

    .line 251
    goto :goto_7

    .line 252
    :cond_11
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->GENERIC_ERROR_WITH_RETRY:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 253
    .line 254
    :goto_9
    invoke-direct {v2, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v1, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 258
    .line 259
    .line 260
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 261
    .line 262
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/Album;-><init>()V

    .line 263
    .line 264
    .line 265
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setData(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 266
    .line 267
    .line 268
    goto :goto_a

    .line 269
    :cond_12
    invoke-static {}, LC3/k;->e()V

    .line 270
    .line 271
    .line 272
    :cond_13
    :goto_a
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 277
    .line 278
    return-object p0
.end method

.method private static final loadDataFromRepo$lambda$2(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->handleAlbumResponse(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->sortedViews_delegate$lambda$14(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;)LQj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->showCompleteAlbumRowVisible_delegate$lambda$1(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;)LQj/x0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final publishShowCompleteAlbumRow()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->get_showCompleteAlbumRowVisible()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, v1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->shouldShowCompleteAlbumRow(Lcom/apple/android/music/mediaapi/models/Album;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {v0, p0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static synthetic q()LQj/j0;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->_showCompleteAlbumRowVisible_delegate$lambda$0()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic r(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->loadDataFromRepo$lambda$2(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final removeTracksFromData(Ljava/lang/String;)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getItemIndexesById(Ljava/lang/String;)Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object p1, v0

    .line 10
    :goto_0
    move-object v1, p1

    .line 11
    check-cast v1, Ljava/util/Collection;

    .line 12
    .line 13
    if-eqz v1, :cond_6

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 27
    .line 28
    if-eqz v1, :cond_6

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_6

    .line 35
    .line 36
    const-string v2, "tracks"

    .line 37
    .line 38
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 43
    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-nez v2, :cond_3

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    new-instance v3, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    array-length v4, v2

    .line 60
    const/4 v5, 0x0

    .line 61
    move v6, v5

    .line 62
    move v7, v6

    .line 63
    :goto_1
    if-ge v6, v4, :cond_5

    .line 64
    .line 65
    aget-object v8, v2, v6

    .line 66
    .line 67
    add-int/lit8 v9, v7, 0x1

    .line 68
    .line 69
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v7

    .line 73
    invoke-interface {p1, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-nez v7, :cond_4

    .line 78
    .line 79
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 83
    .line 84
    move v7, v9

    .line 85
    goto :goto_1

    .line 86
    :cond_5
    new-array v2, v5, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 87
    .line 88
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    check-cast v2, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 93
    .line 94
    invoke-static {v2, v0}, LC9/G;->h([Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/fragment/m0;)Ljava/util/LinkedHashMap;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setEntities([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->setIdsToIndex(Ljava/util/Map;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->setIdsToIndex(Ljava/util/Map;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p1}, Ljava/util/Set;->size()I

    .line 108
    .line 109
    .line 110
    array-length p0, v2

    .line 111
    :cond_6
    :goto_2
    return-void
.end method

.method public static synthetic s(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/Album;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->sortedViews_delegate$lambda$14$lambda$12(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/Album;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final shouldShowCompleteAlbumRow(Lcom/apple/android/music/mediaapi/models/Album;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->mapper:Lz7/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lz7/a;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Number;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object v2, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->mapper:Lz7/a;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object p1, v2

    .line 44
    :goto_0
    instance-of v3, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    move-object v2, p1

    .line 49
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 50
    .line 51
    :cond_1
    const/4 p1, 0x0

    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getDownloadedItemCount()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move v2, p1

    .line 60
    :goto_1
    const/4 v3, 0x1

    .line 61
    if-le v0, v2, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_4

    .line 68
    .line 69
    :cond_3
    if-le v0, v1, :cond_5

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-ne v0, v3, :cond_5

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Ljava/lang/Boolean;

    .line 86
    .line 87
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 88
    .line 89
    .line 90
    move-result p0

    .line 91
    if-nez p0, :cond_5

    .line 92
    .line 93
    :cond_4
    return v3

    .line 94
    :cond_5
    return p1
.end method

.method private static final showCompleteAlbumRowVisible_delegate$lambda$1(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;)LQj/x0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->get_showCompleteAlbumRowVisible()LQj/j0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static final sortedViews_delegate$lambda$14(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;)LQj/x0;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getResult()Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/lifecycle/n;->a(Landroidx/lifecycle/H;)LQj/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$d;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$d;-><init>(LQj/g;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, LF7/d;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    sget-object v2, LQj/t;->a:LK/o;

    .line 20
    .line 21
    const/4 v3, 0x2

    .line 22
    invoke-static {v3, v0}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v1, v2, v0}, LQj/t;->a(LQj/g;Loi/l;Loi/p;)LQj/e;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$e;

    .line 30
    .line 31
    invoke-direct {v1, v0, p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$e;-><init>(LQj/e;Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {v3}, LQj/u0$a;->a(I)LQj/w0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 43
    .line 44
    invoke-static {v1, p0, v0, v2}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method private static final sortedViews_delegate$lambda$14$lambda$12(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/Album;)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method


# virtual methods
.method public buildResyncQueryCmd()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->buildAlbumQueryCmd()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method

.method public fetchLibraryAttributesFromSource(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$b;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$b;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$b;-><init>(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$b;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$b;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput v3, v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$b;->c:I

    .line 56
    .line 57
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/BaseViewModel;->queryLibraryAttributesFromSource(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v1, :cond_3

    .line 62
    .line 63
    return-object v1

    .line 64
    :cond_3
    :goto_1
    instance-of p0, p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 65
    .line 66
    if-eqz p0, :cond_4

    .line 67
    .line 68
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 69
    .line 70
    return-object p1

    .line 71
    :cond_4
    const/4 p0, 0x0

    .line 72
    return-object p0
.end method

.method public final getCurrentAlbum()Lcom/apple/android/music/mediaapi/models/Album;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 6
    .line 7
    return-object p0
.end method

.method public getLibraryItemCounts(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->mapper:Lz7/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lz7/a;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final getPlaylistSession()LJ9/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    const-class v1, LJ9/a;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LJ9/a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getShowCompleteAlbumRowVisible()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->showCompleteAlbumRowVisible$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/x0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getSortedViews()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/util/List<",
            "LC7/a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->sortedViews$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LQj/x0;

    .line 8
    .line 9
    return-object p0
.end method

.method public getTrackCount(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 2

    const-string v0, "entity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->mapper:Lz7/a;

    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    move-result v1

    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    move-result-object p0

    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p2, v1, p0}, Lz7/a;->b(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)I

    move-result p0

    return p0
.end method

.method public bridge synthetic getTrackCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->getTrackCount(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    move-result p0

    return p0
.end method

.method public final getViewRelationship(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public hasPlayableTracks(Lcom/apple/android/music/mediaapi/models/Album;)Z
    .locals 0

    const-string p0, "entity"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Album;->getTrackEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p0

    const/4 p1, 0x1

    if-eqz p0, :cond_1

    array-length p0, p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    move p0, p1

    :goto_1
    xor-int/2addr p0, p1

    return p0
.end method

.method public bridge synthetic hasPlayableTracks(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->hasPlayableTracks(Lcom/apple/android/music/mediaapi/models/Album;)Z

    move-result p0

    return p0
.end method

.method public isDirectlyRelatedContent(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    const-string v0, "viewKey"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object p0, LC7/b;->d:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    sget-object p0, LC7/b;->c:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {p0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_2

    .line 41
    .line 42
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method public loadDataFromRepo()Landroidx/lifecycle/H;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->buildAlbumQueryCmd()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getMetricsPageRenderEvent()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPrimaryDataRequestStartTime(J)V

    .line 16
    .line 17
    .line 18
    :cond_0
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, LF7/e;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-direct {v1, p0, v2}, LF7/e;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1}, Landroidx/lifecycle/Transformations;->a(Landroidx/lifecycle/H;Loi/l;)Landroidx/lifecycle/MediatorLiveData;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public onCollectionAddedToMediaLibrary()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseViewModel;->updateLibraryAttributesForItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onContainerDownloadsSettled()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reloadData()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public onContainerFavoriteUpdated(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p0, v0

    .line 16
    :goto_0
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    move-object v0, p0

    .line 21
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 22
    .line 23
    :cond_1
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->setLikedState(I)V

    .line 26
    .line 27
    .line 28
    :cond_2
    return-void
.end method

.method public onContainerOfflineRemoved()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTAINER_REMOVED_FROM_LIB:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 17
    .line 18
    invoke-direct {v0, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public onContainerRemovedFromLibrary(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 3

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-static {p1, v1, v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p1, v1

    .line 22
    :goto_0
    instance-of v2, p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    move-object v1, p1

    .line 27
    check-cast v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 28
    .line 29
    :cond_1
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->l()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-static {v1}, Lcom/apple/android/music/download/controller/a;->n(Lcom/apple/android/music/model/BaseContentItem;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->p()V

    .line 42
    .line 43
    .line 44
    :try_start_0
    invoke-static {v1}, Lcom/apple/android/music/download/controller/a;->b(Lcom/apple/android/music/model/BaseContentItem;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->r()V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->r()V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-ne p1, v0, :cond_3

    .line 61
    .line 62
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 63
    .line 64
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTAINER_REMOVED_FROM_LIB:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 65
    .line 66
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reloadData()V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public onPageDataSourceInitiated()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->onPageDataSourceInitiated()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->publishShowCompleteAlbumRow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onTrackAddedToLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p2, p3, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move-object p2, p3

    .line 6
    check-cast p2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;

    .line 7
    .line 8
    iget v0, p2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;->d:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;

    .line 21
    .line 22
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;-><init>(Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, p2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v0, p2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;->d:I

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    if-ne v0, v1, :cond_1

    .line 35
    .line 36
    iget-object p1, p2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    move-object v0, p0

    .line 63
    :goto_1
    instance-of v2, v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 64
    .line 65
    if-eqz v2, :cond_4

    .line 66
    .line 67
    move-object p0, v0

    .line 68
    check-cast p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 69
    .line 70
    :cond_4
    if-nez p0, :cond_7

    .line 71
    .line 72
    if-eqz p1, :cond_5

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    :cond_5
    if-eqz p1, :cond_6

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_7
    invoke-static {p0}, LF9/o;->n(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    iput-object p1, p2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 90
    .line 91
    iput v1, p2, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel$c;->d:I

    .line 92
    .line 93
    invoke-static {p0, p2}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-ne p0, p3, :cond_8

    .line 98
    .line 99
    return-object p3

    .line 100
    :cond_8
    :goto_2
    const-string p2, "toSuspendable(...)"

    .line 101
    .line 102
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    check-cast p0, Ljava/lang/Number;

    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 108
    .line 109
    .line 110
    move-result-wide p2

    .line 111
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-eqz p0, :cond_9

    .line 116
    .line 117
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setPersistentId(J)V

    .line 118
    .line 119
    .line 120
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0
.end method

.method public onTracksOfflineRemoved(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isShowOfflineContentOnly()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->reloadData()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onTracksRemovedFromLibrary(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 3

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object v0, v1

    .line 29
    :goto_0
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move-object v0, v1

    .line 37
    :goto_1
    if-eqz v0, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryItemCount()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_3
    if-nez v1, :cond_4

    .line 48
    .line 49
    return-void

    .line 50
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-gtz v0, :cond_5

    .line 55
    .line 56
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 57
    .line 58
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTAINER_REMOVED_FROM_LIB:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 59
    .line 60
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->postError(Lcom/apple/android/music/collection/mediaapi/viewmodel/i;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_5
    iget-object p1, p1, LE9/b;->a:Ljava/lang/String;

    .line 68
    .line 69
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->removeTracksFromData(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->refreshData()V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public playInAddMusicMode()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getPlaybackHelper()LE7/i;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Album;->getTrackEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->getPlaylistSession()LJ9/a;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    if-eqz v2, :cond_3

    .line 33
    .line 34
    array-length v1, v2

    .line 35
    if-nez v1, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    new-instance v1, LE7/h;

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-direct {v1, v3, v2, v0, v4}, LE7/h;-><init>(LJ9/a;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/Album;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x3

    .line 45
    invoke-static {p0, v4, v4, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    :cond_3
    :goto_0
    return-void
.end method

.method public final shouldLogPageEvent()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->hasLoggedPageEvent:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->getCurrentAlbum()Lcom/apple/android/music/mediaapi/models/Album;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->hasLoggedPageEvent:Z

    .line 28
    .line 29
    return v0

    .line 30
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method public transformToFooter(Lcom/apple/android/music/mediaapi/models/Album;)LA7/a;
    .locals 12

    const-string v0, "entity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->mapper:Lz7/a;

    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getLaunchMode()I

    move-result v1

    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->isAddMusicMode()LQj/x0;

    move-result-object p0

    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const-string v3, "tracks"

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    invoke-static {p1, v0, v1, p0}, Lz7/a;->b(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;IZ)I

    move-result v4

    const/4 v0, 0x1

    const-wide/16 v5, 0x0

    if-ne v1, v0, :cond_2

    if-nez p0, :cond_2

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v3

    instance-of v3, v3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    if-eqz v3, :cond_2

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v3

    instance-of v7, v3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    if-eqz v7, :cond_1

    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    goto :goto_1

    :cond_1
    move-object v3, v2

    :goto_1
    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getLibraryDurationInMillis()J

    move-result-wide v5

    goto :goto_2

    .line 6
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    :cond_3
    :goto_2
    const/4 v3, 0x0

    if-nez p0, :cond_a

    if-eqz v1, :cond_4

    if-ne v1, v0, :cond_a

    .line 7
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object p0

    if-eqz p0, :cond_a

    const-string v1, "record-labels"

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz p0, :cond_a

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p0

    if-eqz p0, :cond_a

    .line 8
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    array-length v7, p0

    move v8, v3

    :goto_3
    if-ge v8, v7, :cond_9

    aget-object v9, p0, v8

    .line 10
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_6

    :cond_5
    :goto_4
    move-object v11, v2

    goto :goto_5

    .line 11
    :cond_6
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v9

    if-eqz v9, :cond_5

    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_7

    goto :goto_4

    .line 12
    :cond_7
    new-instance v11, LA7/b;

    invoke-direct {v11, v10, v9}, LA7/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :goto_5
    if-eqz v11, :cond_8

    .line 13
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_8
    add-int/lit8 v8, v8, 0x1

    goto :goto_3

    :cond_9
    move-object v10, v1

    goto :goto_6

    :cond_a
    move-object v10, v2

    .line 14
    :goto_6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p0

    if-eqz p0, :cond_b

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isMasteredForItunes()Ljava/lang/Boolean;

    move-result-object p0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    :cond_b
    move v7, v3

    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p0

    if-eqz p0, :cond_c

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    move-result-object p0

    if-eqz p0, :cond_c

    .line 16
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v1

    invoke-static {v0, v1}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    move-result-object v0

    invoke-virtual {v0, p0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "format(...)"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v8, p0

    goto :goto_7

    :cond_c
    move-object v8, v2

    .line 17
    :goto_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p0

    if-eqz p0, :cond_d

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCopyright()Ljava/lang/String;

    move-result-object v2

    :cond_d
    move-object v9, v2

    .line 18
    new-instance v3, LA7/a$a;

    invoke-direct/range {v3 .. v10}, LA7/a$a;-><init>(IJZLjava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V

    return-object v3
.end method

.method public bridge synthetic transformToFooter(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LA7/a;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->transformToFooter(Lcom/apple/android/music/mediaapi/models/Album;)LA7/a;

    move-result-object p0

    return-object p0
.end method

.method public transformToHeaderMetadata(Lcom/apple/android/music/mediaapi/models/Album;)LB7/d;
    .locals 12

    const-string v0, "entity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->mapper:Lz7/a;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    move-result-object p0

    goto :goto_0

    :cond_0
    move-object p0, v0

    .line 4
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    const-string v2, ""

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    move-object v4, v1

    goto :goto_2

    :cond_2
    :goto_1
    move-object v4, v2

    .line 5
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_3

    goto :goto_3

    :cond_3
    move-object v5, v1

    goto :goto_4

    :cond_4
    :goto_3
    move-object v5, v2

    .line 6
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreNames()[Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-static {v2, v1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_5

    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_5

    move-object v6, v1

    goto :goto_5

    :cond_5
    move-object v6, v0

    :goto_5
    const/4 v1, 0x1

    if-eqz p0, :cond_6

    .line 7
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v3

    .line 8
    invoke-virtual {v3, p0}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 9
    invoke-virtual {v3, v1}, Ljava/util/Calendar;->get(I)I

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    move-object v7, v3

    goto :goto_6

    :cond_6
    move-object v7, v0

    :goto_6
    if-eqz p0, :cond_7

    .line 10
    new-instance v3, Ljava/util/Date;

    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    invoke-virtual {p0, v3}, Ljava/util/Date;->after(Ljava/util/Date;)Z

    move-result p0

    if-ne p0, v1, :cond_7

    move v8, v1

    goto :goto_7

    :cond_7
    move v8, v2

    .line 11
    :goto_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p0

    if-eqz p0, :cond_8

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    move-result-object p0

    if-eqz p0, :cond_8

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getStandard()Ljava/lang/String;

    move-result-object p0

    move-object v9, p0

    goto :goto_8

    :cond_8
    move-object v9, v0

    .line 12
    :goto_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object p0

    if-eqz p0, :cond_9

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getAudioTraits()Ljava/lang/Integer;

    move-result-object v0

    :cond_9
    move-object v10, v0

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    move-result v11

    .line 14
    new-instance v3, LB7/d$a;

    invoke-direct/range {v3 .. v11}, LB7/d$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Z)V

    return-object v3
.end method

.method public bridge synthetic transformToHeaderMetadata(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LB7/d;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->transformToHeaderMetadata(Lcom/apple/android/music/mediaapi/models/Album;)LB7/d;

    move-result-object p0

    return-object p0
.end method

.method public transformToTrackList(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/util/List;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/Album;",
            ")",
            "Ljava/util/List<",
            "LD7/h;",
            ">;"
        }
    .end annotation

    const-string v0, "entity"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v0, p0

    .line 2
    iget-object v2, v0, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->mapper:Lz7/a;

    invoke-virtual {v0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getHighlightedTrackId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v2

    if-eqz v2, :cond_2d

    const-string v3, "tracks"

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v2, :cond_2d

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v2

    if-nez v2, :cond_0

    goto/16 :goto_20

    .line 4
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    move-result-object v1

    move-object v8, v1

    goto :goto_0

    :cond_1
    const/4 v8, 0x0

    .line 5
    :goto_0
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 6
    new-instance v4, Lci/c;

    invoke-direct {v4}, Lci/c;-><init>()V

    .line 7
    array-length v5, v2

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v5, :cond_4

    aget-object v7, v2, v6

    .line 8
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_2

    goto :goto_3

    .line 9
    :cond_2
    invoke-virtual {v1, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Integer;

    if-eqz v11, :cond_3

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    goto :goto_2

    :cond_3
    const/4 v11, 0x0

    :goto_2
    add-int/lit8 v12, v11, 0x1

    .line 10
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-virtual {v1, v9, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    new-instance v12, LD7/s;

    invoke-direct {v12, v9, v11}, LD7/s;-><init>(Ljava/lang/String;I)V

    .line 12
    invoke-virtual {v4, v12, v7}, Lci/c;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_3
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 13
    :cond_4
    invoke-virtual {v4}, Lci/c;->b()Lci/c;

    move-result-object v1

    .line 14
    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 15
    invoke-virtual {v1}, Lci/c;->entrySet()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Lci/d;

    invoke-virtual {v4}, Lci/d;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v5, 0x0

    :goto_4
    move-object v6, v4

    check-cast v6, Lci/c$d;

    invoke-virtual {v6}, Lci/c$d;->hasNext()Z

    move-result v6

    const/4 v11, 0x1

    if-eqz v6, :cond_b

    move-object v6, v4

    check-cast v6, Lci/c$b;

    invoke-virtual {v6}, Lci/c$b;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    .line 16
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LD7/s;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v9

    if-eqz v9, :cond_5

    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getWorkName()Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_5

    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v12

    if-nez v12, :cond_5

    goto :goto_5

    :cond_5
    const/4 v9, 0x0

    :goto_5
    if-eqz v9, :cond_8

    if-eqz v5, :cond_6

    .line 18
    iget-object v12, v5, LD7/b;->a:Ljava/lang/String;

    goto :goto_6

    :cond_6
    const/4 v12, 0x0

    .line 19
    :goto_6
    invoke-virtual {v9, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_8

    .line 20
    new-instance v12, LD7/b;

    if-eqz v5, :cond_7

    iget v5, v5, LD7/b;->b:I

    goto :goto_7

    :cond_7
    const/4 v5, -0x1

    :goto_7
    add-int/2addr v5, v11

    invoke-direct {v12, v9, v5}, LD7/b;-><init>(Ljava/lang/String;I)V

    move-object v5, v12

    :cond_8
    if-nez v5, :cond_9

    goto :goto_4

    .line 21
    :cond_9
    invoke-virtual {v2, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-nez v9, :cond_a

    .line 22
    new-instance v9, Ljava/util/LinkedHashMap;

    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 23
    invoke-interface {v2, v5, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    :cond_a
    check-cast v9, Ljava/util/Map;

    .line 25
    invoke-interface {v9, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    .line 26
    :cond_b
    new-instance v12, Ljava/util/LinkedHashMap;

    invoke-direct {v12}, Ljava/util/LinkedHashMap;-><init>()V

    .line 27
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_13

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    .line 28
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD7/b;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v13, v4

    check-cast v13, Ljava/util/Map;

    .line 29
    invoke-interface {v13}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v4

    .line 30
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    iget v7, v5, LD7/b;->b:I

    .line 32
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, ":"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v5, LD7/b;->a:Ljava/lang/String;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 33
    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_f

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v9

    if-eqz v9, :cond_e

    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getComposerName()Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_e

    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_e

    goto :goto_8

    :cond_e
    const/4 v9, 0x0

    :goto_8
    if-eqz v9, :cond_d

    move-object v7, v9

    goto :goto_9

    :cond_f
    const/4 v7, 0x0

    .line 35
    :goto_9
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 36
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_10
    :goto_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_12

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    .line 37
    check-cast v14, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v14

    if-eqz v14, :cond_11

    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    move-result-object v14

    if-eqz v14, :cond_11

    invoke-static {v14}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v15

    if-nez v15, :cond_11

    goto :goto_b

    :cond_11
    const/4 v14, 0x0

    :goto_b
    if-eqz v14, :cond_10

    .line 39
    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    .line 40
    :cond_12
    invoke-static {v9}, Lbi/v;->U(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    .line 41
    new-instance v4, LD7/a;

    move-object/from16 v26, v6

    move-object v6, v5

    move-object/from16 v5, v26

    invoke-direct/range {v4 .. v9}, LD7/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 42
    invoke-interface {v13}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    .line 43
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LD7/s;

    .line 44
    invoke-interface {v12, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_c

    .line 45
    :cond_13
    invoke-virtual {v1}, Lci/c;->keySet()Ljava/util/Set;

    move-result-object v2

    .line 46
    check-cast v2, Lci/e;

    .line 47
    iget-object v4, v2, Lci/e;->a:Lci/c;

    invoke-virtual {v4}, Lci/c;->isEmpty()Z

    move-result v4

    const/16 v5, 0xa

    if-eqz v4, :cond_14

    goto :goto_e

    .line 48
    :cond_14
    invoke-virtual {v2}, Lci/e;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_15
    move-object v4, v2

    check-cast v4, Lci/c$d;

    invoke-virtual {v4}, Lci/c$d;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_18

    move-object v4, v2

    check-cast v4, Lci/c$e;

    invoke-virtual {v4}, Lci/c$e;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LD7/s;

    .line 49
    invoke-interface {v12, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_15

    .line 50
    invoke-virtual {v1}, Lci/c;->keySet()Ljava/util/Set;

    move-result-object v2

    .line 51
    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-static {v2, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-static {v6}, Lbi/G;->n(I)I

    move-result v6

    const/16 v7, 0x10

    if-ge v6, v7, :cond_16

    move v6, v7

    :cond_16
    invoke-direct {v4, v6}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 52
    check-cast v2, Lci/e;

    invoke-virtual {v2}, Lci/e;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_d
    move-object v6, v2

    check-cast v6, Lci/c$d;

    invoke-virtual {v6}, Lci/c$d;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_17

    move-object v6, v2

    check-cast v6, Lci/c$e;

    invoke-virtual {v6}, Lci/c$e;->next()Ljava/lang/Object;

    move-result-object v6

    .line 53
    move-object v7, v6

    check-cast v7, LD7/s;

    .line 54
    invoke-virtual {v12, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LD7/a;

    .line 55
    invoke-interface {v4, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_d

    .line 56
    :cond_17
    new-instance v2, LD7/l;

    const/4 v6, 0x0

    invoke-direct {v2, v6}, LD7/l;-><init>(I)V

    invoke-static {v4, v2}, LD7/m;->a(Ljava/util/LinkedHashMap;Loi/p;)Ljava/util/LinkedHashMap;

    move-result-object v2

    goto :goto_11

    .line 57
    :cond_18
    :goto_e
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 58
    iget v4, v1, Lci/c;->j:I

    .line 59
    invoke-static {v4}, Lbi/G;->n(I)I

    move-result v4

    invoke-direct {v2, v4}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 60
    invoke-virtual {v1}, Lci/c;->entrySet()Ljava/util/Set;

    move-result-object v4

    .line 61
    check-cast v4, Lci/d;

    invoke-virtual {v4}, Lci/d;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_f
    move-object v6, v4

    check-cast v6, Lci/c$d;

    invoke-virtual {v6}, Lci/c$d;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1a

    move-object v6, v4

    check-cast v6, Lci/c$b;

    invoke-virtual {v6}, Lci/c$b;->next()Ljava/lang/Object;

    move-result-object v6

    .line 62
    check-cast v6, Ljava/util/Map$Entry;

    .line 63
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    .line 64
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 65
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v6

    if-eqz v6, :cond_19

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDiscNumber()Ljava/lang/Integer;

    move-result-object v6

    if-eqz v6, :cond_19

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v9

    if-lt v9, v11, :cond_19

    goto :goto_10

    :cond_19
    const/4 v6, 0x0

    .line 66
    :goto_10
    invoke-interface {v2, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_f

    .line 67
    :cond_1a
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4}, Lbi/v;->Z(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v4

    invoke-static {v4}, Lbi/v;->U(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-gt v4, v11, :cond_1b

    sget-object v2, Lbi/y;->a:Lbi/y;

    goto :goto_11

    .line 68
    :cond_1b
    new-instance v4, LD7/k;

    const/4 v6, 0x0

    invoke-direct {v4, v6}, LD7/k;-><init>(I)V

    invoke-static {v2, v4}, LD7/m;->a(Ljava/util/LinkedHashMap;Loi/p;)Ljava/util/LinkedHashMap;

    move-result-object v2

    .line 69
    :goto_11
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 70
    invoke-virtual {v1}, Lci/c;->entrySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Lci/d;

    invoke-virtual {v1}, Lci/d;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1c
    :goto_12
    move-object v6, v1

    check-cast v6, Lci/c$d;

    invoke-virtual {v6}, Lci/c$d;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_28

    move-object v6, v1

    check-cast v6, Lci/c$b;

    invoke-virtual {v6}, Lci/c$b;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    .line 71
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    move-object v14, v7

    check-cast v14, LD7/s;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v7

    if-nez v7, :cond_1d

    :goto_13
    const/16 p0, 0x0

    const/4 v13, 0x0

    goto/16 :goto_1d

    .line 73
    :cond_1d
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    move-result-object v9

    if-nez v9, :cond_1e

    goto :goto_13

    .line 74
    :cond_1e
    invoke-virtual {v12, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LD7/a;

    .line 75
    iget-object v15, v14, LD7/s;->a:Ljava/lang/String;

    .line 76
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v16

    if-eqz v16, :cond_1f

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->longValue()J

    move-result-wide v17

    const-wide/16 v19, 0x0

    cmp-long v17, v17, v19

    if-eqz v17, :cond_1f

    move-object/from16 v17, v16

    goto :goto_14

    :cond_1f
    const/16 v17, 0x0

    :goto_14
    if-nez v13, :cond_20

    const/16 p0, 0x0

    goto :goto_16

    :cond_20
    const/16 p0, 0x0

    .line 77
    iget-object v3, v13, LD7/a;->b:Ljava/lang/String;

    const-string v10, ": "

    invoke-virtual {v3, v10}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v9, v3}, LGj/A;->V(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 78
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_21

    goto :goto_15

    :cond_21
    move-object/from16 v3, p0

    :goto_15
    if-nez v3, :cond_22

    :goto_16
    move-object/from16 v18, v9

    goto :goto_17

    :cond_22
    move-object/from16 v18, v3

    .line 79
    :goto_17
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_25

    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_23

    goto :goto_18

    :cond_23
    move-object/from16 v3, p0

    :goto_18
    if-eqz v3, :cond_25

    if-eqz v13, :cond_24

    .line 80
    iget-object v9, v13, LD7/a;->e:Ljava/util/List;

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v9

    if-le v9, v11, :cond_25

    :goto_19
    move-object/from16 v19, v3

    goto :goto_1a

    .line 81
    :cond_24
    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_25

    goto :goto_19

    :cond_25
    move-object/from16 v19, p0

    .line 82
    :goto_1a
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    move-result-object v21

    .line 83
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    move-result-object v3

    sget-object v9, Lcom/apple/android/music/mediaapi/models/Type;->MUSIC_VIDEOS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object v9

    invoke-static {v3, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v22

    .line 84
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v20

    .line 85
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    move-result v23

    .line 86
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isPopular()Z

    move-result v24

    if-eqz v13, :cond_26

    move/from16 v25, v11

    goto :goto_1b

    :cond_26
    const/16 v25, 0x0

    .line 87
    :goto_1b
    new-instance v16, LD7/n;

    move-object/from16 v26, v16

    move-object/from16 v16, v15

    move-object/from16 v15, v26

    invoke-direct/range {v15 .. v25}, LD7/n;-><init>(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Long;ZZZZ)V

    .line 88
    iget-object v3, v14, LD7/s;->a:Ljava/lang/String;

    .line 89
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_27

    .line 90
    iget v3, v14, LD7/s;->b:I

    if-nez v3, :cond_27

    move-object/from16 v16, v15

    move v15, v11

    goto :goto_1c

    :cond_27
    move-object/from16 v16, v15

    const/4 v15, 0x0

    .line 91
    :goto_1c
    invoke-interface {v2, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v18, v3

    check-cast v18, LD7/j;

    .line 92
    new-instance v3, LD7/t$c;

    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackNumber()Ljava/lang/Integer;

    move-result-object v6

    invoke-direct {v3, v6}, LD7/t$c;-><init>(Ljava/lang/Integer;)V

    .line 93
    new-instance v13, LD7/h;

    const/16 v19, 0x0

    move-object/from16 v17, v3

    .line 94
    invoke-direct/range {v13 .. v19}, LD7/h;-><init>(LD7/s;ZLD7/n;LD7/t;LD7/j;Z)V

    :goto_1d
    if-eqz v13, :cond_1c

    .line 95
    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_12

    :cond_28
    const/16 p0, 0x0

    .line 96
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {v4, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 97
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v10, 0x0

    :goto_1e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v3, v10, 0x1

    if-ltz v10, :cond_2b

    .line 98
    check-cast v2, LD7/h;

    .line 99
    invoke-static {v3, v4}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD7/h;

    if-eqz v5, :cond_29

    iget-object v5, v5, LD7/h;->e:LD7/j;

    goto :goto_1f

    :cond_29
    move-object/from16 v5, p0

    :goto_1f
    if-eqz v5, :cond_2a

    .line 100
    iget-object v7, v2, LD7/h;->a:LD7/s;

    .line 101
    iget-object v9, v2, LD7/h;->c:LD7/n;

    iget-object v10, v2, LD7/h;->d:LD7/t;

    new-instance v6, LD7/h;

    iget-boolean v8, v2, LD7/h;->b:Z

    iget-object v11, v2, LD7/h;->e:LD7/j;

    const/4 v12, 0x1

    invoke-direct/range {v6 .. v12}, LD7/h;-><init>(LD7/s;ZLD7/n;LD7/t;LD7/j;Z)V

    move-object v2, v6

    .line 102
    :cond_2a
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move v10, v3

    goto :goto_1e

    :cond_2b
    invoke-static {}, Lbi/o;->z()V

    throw p0

    :cond_2c
    return-object v0

    .line 103
    :cond_2d
    :goto_20
    sget-object v0, Lbi/x;->a:Lbi/x;

    return-object v0
.end method

.method public bridge synthetic transformToTrackList(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->transformToTrackList(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method
