.class public final Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$a;,
        Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;,
        Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;,
        Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;,
        Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ba\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0007\u0018\u0000 j2\u00020\u0001:\u0005klmnoB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00082\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0014\u0010\nJC\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00080\u001a\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00082\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020 0\u001cH\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0082@\u00a2\u0006\u0004\u0008%\u0010&J6\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020,0+0\u001c2\u0012\u0010*\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020)0(0\'H\u0082@\u00a2\u0006\u0004\u0008-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010 H\u0082@\u00a2\u0006\u0004\u0008/\u0010&J\u0017\u00100\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002\u00a2\u0006\u0004\u00080\u00101J\u001f\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002\u00a2\u0006\u0004\u00083\u00104J\u0019\u00105\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002\u00a2\u0006\u0004\u00085\u00101J\u0019\u00106\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020,H\u0002\u00a2\u0006\u0004\u00086\u00101J\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u000207H\u0002\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010;\u001a\u0002072\u0006\u0010\u0010\u001a\u00020,H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008=\u0010\nJ\u0017\u0010?\u001a\u00020>2\u0006\u0010\u0010\u001a\u00020,H\u0002\u00a2\u0006\u0004\u0008?\u0010@J\u000f\u0010A\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008A\u0010\nJ\u000f\u0010B\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008B\u0010\nJ\u0017\u0010D\u001a\u00020\u00082\u0006\u0010C\u001a\u000207H\u0002\u00a2\u0006\u0004\u0008D\u0010ER\u0017\u0010G\u001a\u00020F8\u0006\u00a2\u0006\u000c\n\u0004\u0008G\u0010H\u001a\u0004\u0008I\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0014\u0010N\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0019\u0010P\u001a\u0004\u0018\u00010\u00188\u0006\u00a2\u0006\u000c\n\u0004\u0008P\u0010Q\u001a\u0004\u0008R\u0010SR\u001a\u0010U\u001a\u0008\u0012\u0004\u0012\u00020\u00150T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR\u001d\u0010X\u001a\u0008\u0012\u0004\u0012\u00020\u00150W8\u0006\u00a2\u0006\u000c\n\u0004\u0008X\u0010Y\u001a\u0004\u0008Z\u0010[R&\u0010\\\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170T8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\\\u0010VR)\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00170W8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010Y\u001a\u0004\u0008]\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u0010`R\"\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020,0\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u0016\u0010f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008f\u0010gR\u0014\u0010h\u001a\u00020\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010i\u00a8\u0006p"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "Landroidx/lifecycle/SavedStateHandle;",
        "savedStateHandle",
        "<init>",
        "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V",
        "",
        "refresh",
        "()V",
        "",
        "isEditMode",
        "setEditMode",
        "(Z)V",
        "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;",
        "item",
        "isSelected",
        "setSelection",
        "(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)V",
        "deleteSelected",
        "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;",
        "currentState",
        "",
        "",
        "artworkUrls",
        "Lkotlin/Function1;",
        "onContainerClick",
        "",
        "Lcom/apple/android/music/settings2/model/b;",
        "getPreferenceItems",
        "(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/Map;Loi/l;)Ljava/util/List;",
        "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;",
        "sections",
        "onSectionsLoaded",
        "(Ljava/util/List;)V",
        "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;",
        "querySections",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/Function0;",
        "Lzh/m;",
        "Lcom/apple/android/medialibrary/results/l;",
        "query",
        "Lkotlin/Pair;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "rowsOf",
        "(Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "allDownloadsSection",
        "keyOf",
        "(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;",
        "key",
        "toRow",
        "(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;",
        "subtitleOf",
        "sizeTextOf",
        "",
        "contentType",
        "isContainerType",
        "(I)Z",
        "downloadCountOf",
        "(Lcom/apple/android/music/model/CollectionItemView;)I",
        "resolveArtwork",
        "Lcom/apple/android/music/model/ArtworkVariantType;",
        "artworkVariantOf",
        "(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/ArtworkVariantType;",
        "selectAll",
        "clearSelection",
        "removedCount",
        "postRemovedSnackBar",
        "(I)V",
        "Lja/E0;",
        "settingsManager",
        "Lja/E0;",
        "getSettingsManager",
        "()Lja/E0;",
        "",
        "pageContentId",
        "J",
        "pageContentType",
        "I",
        "pageTitle",
        "Ljava/lang/String;",
        "getPageTitle",
        "()Ljava/lang/String;",
        "LQj/j0;",
        "_state",
        "LQj/j0;",
        "LQj/x0;",
        "state",
        "LQj/x0;",
        "getState",
        "()LQj/x0;",
        "_artworkUrls",
        "getArtworkUrls",
        "LNj/r0;",
        "artworkJob",
        "LNj/r0;",
        "itemsByKey",
        "Ljava/util/Map;",
        "Lcom/apple/android/music/library/model/LibraryQueryHelper;",
        "libraryQueryHelper",
        "Lcom/apple/android/music/library/model/LibraryQueryHelper;",
        "isLoading",
        "Z",
        "isMainPage",
        "()Z",
        "Companion",
        "a",
        "b",
        "e",
        "c",
        "d",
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

.field private static final ALL_DOWNLOADS_KEY:Ljava/lang/String; = "all_downloads"

.field public static final Companion:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$a;

.field private static final DELETE_REASON:Ljava/lang/String; = "deleteLocalFilesForSelectedItems"

.field private static final TAG:Ljava/lang/String; = "DownloadedMusicViewModel"


# instance fields
.field private final _artworkUrls:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private final _state:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;",
            ">;"
        }
    .end annotation
.end field

.field private artworkJob:LNj/r0;

.field private final artworkUrls:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private isLoading:Z

.field private itemsByKey:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field private final libraryQueryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field private final pageContentId:J

.field private final pageContentType:I

.field private final pageTitle:Ljava/lang/String;

.field private final settingsManager:Lja/E0;

.field private final state:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->Companion:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "savedStateHandle"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 12
    .line 13
    .line 14
    check-cast p1, Lcom/apple/android/music/AppleMusicApplication;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->settingsManager:Lja/E0;

    .line 21
    .line 22
    const-string p1, "medialibrary_pid"

    .line 23
    .line 24
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Long;

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-wide/16 v0, 0x0

    .line 38
    .line 39
    :goto_0
    iput-wide v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageContentId:J

    .line 40
    .line 41
    const-string p1, "intent_key_content_type"

    .line 42
    .line 43
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Ljava/lang/Integer;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move p1, v0

    .line 58
    :goto_1
    iput p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageContentType:I

    .line 59
    .line 60
    const-string p1, "titleOfPage"

    .line 61
    .line 62
    invoke-virtual {p2, p1}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Ljava/lang/String;

    .line 67
    .line 68
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageTitle:Ljava/lang/String;

    .line 69
    .line 70
    new-instance p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 71
    .line 72
    invoke-direct {p1, v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;-><init>(I)V

    .line 73
    .line 74
    .line 75
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 80
    .line 81
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->state:LQj/x0;

    .line 86
    .line 87
    sget-object p1, Lbi/y;->a:Lbi/y;

    .line 88
    .line 89
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_artworkUrls:LQj/j0;

    .line 94
    .line 95
    invoke-static {p2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->artworkUrls:LQj/x0;

    .line 100
    .line 101
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->itemsByKey:Ljava/util/Map;

    .line 102
    .line 103
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 104
    .line 105
    const/4 p2, 0x1

    .line 106
    invoke-direct {p1, p2, v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(ZZ)V

    .line 107
    .line 108
    .line 109
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->libraryQueryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 110
    .line 111
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$lambda$10(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$allDownloadsSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->allDownloadsSection(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$artworkVariantOf(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/ArtworkVariantType;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->artworkVariantOf(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/ArtworkVariantType;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_artworkUrls$p(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_artworkUrls:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_state$p(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$onSectionsLoaded(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->onSectionsLoaded(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$postRemovedSnackBar(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->postRemovedSnackBar(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$querySections(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$resolveArtwork(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->resolveArtwork()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$rowsOf(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->rowsOf(Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setItemsByKey$p(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/Map;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->itemsByKey:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setLoading$p(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->isLoading:Z

    .line 2
    .line 3
    return-void
.end method

.method private final allDownloadsSection(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;->d:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;->d:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;->b:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;->d:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    iget-object v0, v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;->a:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 41
    .line 42
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object v1, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->libraryQueryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getAllDownloadedSongsFileSize()Lzh/m;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iput-object v0, v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;->a:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 64
    .line 65
    iput v5, v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$f;->d:I

    .line 66
    .line 67
    invoke-static {v1, v2}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-ne v1, v3, :cond_3

    .line 72
    .line 73
    return-object v3

    .line 74
    :cond_3
    :goto_1
    const-string v2, "toSuspendable(...)"

    .line 75
    .line 76
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    check-cast v1, Ljava/lang/Number;

    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    .line 82
    .line 83
    .line 84
    move-result-wide v1

    .line 85
    const-wide/16 v3, 0x0

    .line 86
    .line 87
    cmp-long v3, v1, v3

    .line 88
    .line 89
    if-nez v3, :cond_4

    .line 90
    .line 91
    const/4 v0, 0x0

    .line 92
    return-object v0

    .line 93
    :cond_4
    invoke-virtual {v0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    new-instance v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;

    .line 102
    .line 103
    const v4, 0x7f14038f

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    const-string v5, "getString(...)"

    .line 111
    .line 112
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    new-instance v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 116
    .line 117
    const v7, 0x7f140488

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    invoke-static {v8, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const/16 v5, 0x400

    .line 128
    .line 129
    int-to-long v9, v5

    .line 130
    mul-long/2addr v1, v9

    .line 131
    invoke-static {v0, v1, v2}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v10

    .line 135
    const/4 v14, 0x0

    .line 136
    const-wide/16 v15, 0x0

    .line 137
    .line 138
    const-string v7, "all_downloads"

    .line 139
    .line 140
    const/4 v9, 0x0

    .line 141
    const/4 v11, 0x0

    .line 142
    const/4 v12, 0x0

    .line 143
    const/4 v13, 0x0

    .line 144
    const/16 v17, 0x374

    .line 145
    .line 146
    invoke-direct/range {v6 .. v17}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSa/M;IZIJI)V

    .line 147
    .line 148
    .line 149
    invoke-static {v6}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-direct {v3, v4, v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 154
    .line 155
    .line 156
    return-object v3
.end method

.method private final artworkVariantOf(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/model/ArtworkVariantType;
    .locals 1

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getAllArtworkTokens()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 8
    .line 9
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, 0x1

    .line 14
    if-ne p0, v0, :cond_0

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 18
    .line 19
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$lambda$11(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$lambda$7(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final clearSelection()V
    .locals 10

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 9
    .line 10
    sget-object v4, Lbi/z;->a:Lbi/z;

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/16 v9, 0x73

    .line 19
    .line 20
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/List;ZLjava/util/Set;ZZZZI)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    return-void
.end method

.method public static synthetic d(Loi/l;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->getPreferenceItems$lambda$27$lambda$26$lambda$24(Loi/l;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final downloadCountOf(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_5

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    if-eq p0, v0, :cond_4

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq p0, v1, :cond_4

    .line 12
    .line 13
    const/4 v1, 0x6

    .line 14
    const/4 v2, 0x0

    .line 15
    if-eq p0, v1, :cond_2

    .line 16
    .line 17
    const/16 v1, 0x11

    .line 18
    .line 19
    if-eq p0, v1, :cond_5

    .line 20
    .line 21
    const/16 v1, 0x1b

    .line 22
    .line 23
    if-eq p0, v1, :cond_4

    .line 24
    .line 25
    const/16 v1, 0x1e

    .line 26
    .line 27
    if-eq p0, v1, :cond_4

    .line 28
    .line 29
    instance-of p0, p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    move-object v2, p1

    .line 34
    check-cast v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 35
    .line 36
    :cond_0
    if-eqz v2, :cond_1

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getDownloadedItemCount()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    return p0

    .line 43
    :cond_1
    return v0

    .line 44
    :cond_2
    instance-of p0, p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 45
    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    move-object v2, p1

    .line 49
    check-cast v2, Lcom/apple/android/music/model/BaseContentItem;

    .line 50
    .line 51
    :cond_3
    if-eqz v2, :cond_4

    .line 52
    .line 53
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getItemCount()I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    return p0

    .line 58
    :cond_4
    return v0

    .line 59
    :cond_5
    const/4 p0, 0x0

    .line 60
    return p0
.end method

.method public static synthetic e(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$lambda$12(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->getPreferenceItems$lambda$27$lambda$26$lambda$25(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$lambda$8(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$27$lambda$26$lambda$24(Loi/l;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final getPreferenceItems$lambda$27$lambda$26$lambda$25(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->setSelection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$lambda$9(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final isContainerType(I)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    if-eq p1, p0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x1b

    .line 10
    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x1e

    .line 14
    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    const/16 v0, 0x1f

    .line 18
    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method private final isMainPage()Z
    .locals 4

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageContentId:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageContentType:I

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private final keyOf(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    new-instance p1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string p0, ":"

    .line 18
    .line 19
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private final onSectionsLoaded(Ljava/util/List;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Ljava/lang/Iterable;

    .line 3
    .line 4
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;

    .line 24
    .line 25
    iget-object v2, v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;->b:Ljava/util/List;

    .line 26
    .line 27
    check-cast v2, Ljava/lang/Iterable;

    .line 28
    .line 29
    invoke-static {v2, v1}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 34
    .line 35
    const/16 v2, 0xa

    .line 36
    .line 37
    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_1

    .line 53
    .line 54
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 59
    .line 60
    iget-object v2, v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->a:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    invoke-static {v0}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 71
    .line 72
    :goto_2
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    move-object v3, v2

    .line 77
    check-cast v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 78
    .line 79
    iget-object v4, v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 80
    .line 81
    check-cast v4, Ljava/lang/Iterable;

    .line 82
    .line 83
    move-object v5, v0

    .line 84
    check-cast v5, Ljava/lang/Iterable;

    .line 85
    .line 86
    invoke-static {v4, v5}, Lbi/v;->f0(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    iget-boolean v6, v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->d:Z

    .line 91
    .line 92
    const/4 v7, 0x0

    .line 93
    const/4 v8, 0x1

    .line 94
    if-eqz v6, :cond_5

    .line 95
    .line 96
    move-object v6, v0

    .line 97
    check-cast v6, Ljava/util/Collection;

    .line 98
    .line 99
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    if-nez v6, :cond_5

    .line 104
    .line 105
    instance-of v6, v5, Ljava/util/Collection;

    .line 106
    .line 107
    if-eqz v6, :cond_2

    .line 108
    .line 109
    move-object v6, v5

    .line 110
    check-cast v6, Ljava/util/Collection;

    .line 111
    .line 112
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    if-eqz v6, :cond_2

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_2
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    :cond_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    if-eqz v6, :cond_4

    .line 128
    .line 129
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    check-cast v6, Ljava/lang/String;

    .line 134
    .line 135
    invoke-interface {v4, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-nez v6, :cond_3

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_4
    :goto_3
    move v5, v7

    .line 143
    move v7, v8

    .line 144
    goto :goto_5

    .line 145
    :cond_5
    :goto_4
    move v5, v7

    .line 146
    :goto_5
    if-eqz v7, :cond_6

    .line 147
    .line 148
    :goto_6
    move-object v6, v4

    .line 149
    goto :goto_7

    .line 150
    :cond_6
    const-string v6, "all_downloads"

    .line 151
    .line 152
    invoke-static {v4, v6}, Lbi/L;->r(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    goto :goto_6

    .line 157
    :goto_7
    iget-boolean v4, v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 158
    .line 159
    if-eqz v4, :cond_7

    .line 160
    .line 161
    move-object v4, p1

    .line 162
    check-cast v4, Ljava/util/Collection;

    .line 163
    .line 164
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    if-nez v4, :cond_7

    .line 169
    .line 170
    move v4, v5

    .line 171
    move v5, v8

    .line 172
    goto :goto_8

    .line 173
    :cond_7
    move v4, v5

    .line 174
    :goto_8
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 175
    .line 176
    .line 177
    move-result v9

    .line 178
    if-eqz v9, :cond_8

    .line 179
    .line 180
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->isMainPage()Z

    .line 181
    .line 182
    .line 183
    move-result v9

    .line 184
    if-eqz v9, :cond_8

    .line 185
    .line 186
    move v9, v8

    .line 187
    goto :goto_9

    .line 188
    :cond_8
    move v9, v4

    .line 189
    :goto_9
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    if-eqz v10, :cond_9

    .line 194
    .line 195
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->isMainPage()Z

    .line 196
    .line 197
    .line 198
    move-result v10

    .line 199
    if-nez v10, :cond_9

    .line 200
    .line 201
    move v10, v8

    .line 202
    goto :goto_a

    .line 203
    :cond_9
    move v10, v4

    .line 204
    :goto_a
    const/16 v11, 0x10

    .line 205
    .line 206
    const/4 v8, 0x0

    .line 207
    move-object v4, p1

    .line 208
    invoke-static/range {v3 .. v11}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/List;ZLjava/util/Set;ZZZZI)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    invoke-interface {v1, v2, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    if-eqz p1, :cond_a

    .line 217
    .line 218
    return-void

    .line 219
    :cond_a
    move-object p1, v4

    .line 220
    goto/16 :goto_2
.end method

.method private final postRemovedSnackBar(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const v1, 0x7f12002f

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const p1, 0x7f140a58

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const p1, 0x7f140a53

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance v0, Lcom/apple/android/music/events/SnackBarEvent;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private final querySections(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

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
    iput v1, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->e:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 32
    .line 33
    const/4 v7, 0x6

    .line 34
    const/4 v8, 0x3

    .line 35
    const-string v9, "getString(...)"

    .line 36
    .line 37
    const/4 v10, 0x0

    .line 38
    packed-switch v1, :pswitch_data_0

    .line 39
    .line 40
    .line 41
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :pswitch_0
    iget-object p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 50
    .line 51
    check-cast p0, Ljava/util/List;

    .line 52
    .line 53
    iget-object v1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 54
    .line 55
    iget-object v2, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v2, Landroid/content/Context;

    .line 58
    .line 59
    iget-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 62
    .line 63
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-object p1, v3

    .line 67
    move-object v3, v1

    .line 68
    move-object v1, p1

    .line 69
    move-object p1, v2

    .line 70
    move-object v2, p0

    .line 71
    goto/16 :goto_6

    .line 72
    .line 73
    :pswitch_1
    iget-object p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast p0, Ljava/util/List;

    .line 76
    .line 77
    iget-object v0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Ljava/util/LinkedHashMap;

    .line 80
    .line 81
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_5

    .line 85
    .line 86
    :pswitch_2
    iget-object p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 87
    .line 88
    check-cast p0, Ljava/util/List;

    .line 89
    .line 90
    iget-object v1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 91
    .line 92
    iget-object v2, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v2, Landroid/content/Context;

    .line 95
    .line 96
    iget-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 99
    .line 100
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    move-object v11, v2

    .line 104
    move-object v2, p0

    .line 105
    move-object p0, v11

    .line 106
    move-object v11, v3

    .line 107
    move-object v3, v1

    .line 108
    move-object v1, v11

    .line 109
    goto/16 :goto_4

    .line 110
    .line 111
    :pswitch_3
    iget-object p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 112
    .line 113
    check-cast p0, Ljava/util/List;

    .line 114
    .line 115
    iget-object v1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 116
    .line 117
    iget-object v2, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v2, Landroid/content/Context;

    .line 120
    .line 121
    iget-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 124
    .line 125
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    move-object v11, v2

    .line 129
    move-object v2, p0

    .line 130
    move-object p0, v11

    .line 131
    move-object v11, v3

    .line 132
    move-object v3, v1

    .line 133
    move-object v1, v11

    .line 134
    goto/16 :goto_3

    .line 135
    .line 136
    :pswitch_4
    iget-object p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 137
    .line 138
    check-cast p0, Ljava/util/List;

    .line 139
    .line 140
    iget-object v1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 141
    .line 142
    iget-object v2, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v2, Landroid/content/Context;

    .line 145
    .line 146
    iget-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 149
    .line 150
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    move-object v11, v2

    .line 154
    move-object v2, p0

    .line 155
    move-object p0, v11

    .line 156
    move-object v11, v3

    .line 157
    move-object v3, v1

    .line 158
    move-object v1, v11

    .line 159
    goto :goto_2

    .line 160
    :pswitch_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    invoke-static {}, LF9/o;->t()Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-nez p1, :cond_1

    .line 168
    .line 169
    new-instance p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;

    .line 170
    .line 171
    const/4 p1, 0x0

    .line 172
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;-><init>(I)V

    .line 173
    .line 174
    .line 175
    return-object p0

    .line 176
    :cond_1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 185
    .line 186
    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 187
    .line 188
    .line 189
    new-instance v2, Ljava/util/ArrayList;

    .line 190
    .line 191
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 192
    .line 193
    .line 194
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->isMainPage()Z

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    if-eqz v1, :cond_7

    .line 199
    .line 200
    iput-object p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 201
    .line 202
    iput-object p1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 203
    .line 204
    iput-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 205
    .line 206
    iput-object v2, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 207
    .line 208
    const/4 v1, 0x1

    .line 209
    iput v1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 210
    .line 211
    invoke-direct {p0, v6}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->allDownloadsSection(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    if-ne v1, v0, :cond_2

    .line 216
    .line 217
    goto/16 :goto_7

    .line 218
    .line 219
    :cond_2
    move-object v11, v1

    .line 220
    move-object v1, p0

    .line 221
    move-object p0, p1

    .line 222
    move-object p1, v11

    .line 223
    :goto_2
    check-cast p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;

    .line 224
    .line 225
    if-eqz p1, :cond_3

    .line 226
    .line 227
    move-object v4, v2

    .line 228
    check-cast v4, Ljava/util/Collection;

    .line 229
    .line 230
    invoke-interface {v4, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 231
    .line 232
    .line 233
    :cond_3
    const p1, 0x7f140a0a

    .line 234
    .line 235
    .line 236
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    new-instance v5, LSa/r;

    .line 244
    .line 245
    const/4 p1, 0x0

    .line 246
    invoke-direct {v5, v1, p1}, LSa/r;-><init>(Ljava/lang/Object;I)V

    .line 247
    .line 248
    .line 249
    iput-object v1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 250
    .line 251
    iput-object p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 252
    .line 253
    iput-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 254
    .line 255
    move-object p1, v2

    .line 256
    check-cast p1, Ljava/util/List;

    .line 257
    .line 258
    iput-object p1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 259
    .line 260
    const/4 p1, 0x2

    .line 261
    iput p1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 262
    .line 263
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    if-ne p1, v0, :cond_4

    .line 268
    .line 269
    goto/16 :goto_7

    .line 270
    .line 271
    :cond_4
    :goto_3
    const p1, 0x7f140a02

    .line 272
    .line 273
    .line 274
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    new-instance v5, LSa/s;

    .line 282
    .line 283
    const/4 p1, 0x0

    .line 284
    invoke-direct {v5, v1, p1}, LSa/s;-><init>(Ljava/lang/Object;I)V

    .line 285
    .line 286
    .line 287
    iput-object v1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 288
    .line 289
    iput-object p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 290
    .line 291
    iput-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 292
    .line 293
    move-object p1, v2

    .line 294
    check-cast p1, Ljava/util/List;

    .line 295
    .line 296
    iput-object p1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 297
    .line 298
    iput v8, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 299
    .line 300
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    if-ne p1, v0, :cond_5

    .line 305
    .line 306
    goto/16 :goto_7

    .line 307
    .line 308
    :cond_5
    :goto_4
    const p1, 0x7f14020f

    .line 309
    .line 310
    .line 311
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    new-instance v5, LN5/B;

    .line 319
    .line 320
    const/4 p0, 0x2

    .line 321
    invoke-direct {v5, v1, p0}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 322
    .line 323
    .line 324
    iput-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 325
    .line 326
    iput-object v2, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 327
    .line 328
    iput-object v10, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 329
    .line 330
    iput-object v10, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 331
    .line 332
    const/4 p0, 0x4

    .line 333
    iput p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 334
    .line 335
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    if-ne p0, v0, :cond_6

    .line 340
    .line 341
    goto/16 :goto_7

    .line 342
    .line 343
    :cond_6
    move-object p0, v2

    .line 344
    move-object v0, v3

    .line 345
    :goto_5
    move-object v2, p0

    .line 346
    move-object v3, v0

    .line 347
    goto/16 :goto_8

    .line 348
    .line 349
    :cond_7
    iget v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageContentType:I

    .line 350
    .line 351
    const/4 v4, 0x5

    .line 352
    if-ne v1, v7, :cond_9

    .line 353
    .line 354
    const v1, 0x7f14018d

    .line 355
    .line 356
    .line 357
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    new-instance v5, LSa/t;

    .line 365
    .line 366
    const/4 v8, 0x0

    .line 367
    invoke-direct {v5, p0, v8}, LSa/t;-><init>(Ljava/lang/Object;I)V

    .line 368
    .line 369
    .line 370
    iput-object p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 371
    .line 372
    iput-object p1, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 373
    .line 374
    iput-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 375
    .line 376
    iput-object v2, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 377
    .line 378
    iput v4, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 379
    .line 380
    move-object v4, v1

    .line 381
    move-object v1, p0

    .line 382
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object p0

    .line 386
    move-object v5, v1

    .line 387
    if-ne p0, v0, :cond_8

    .line 388
    .line 389
    goto :goto_7

    .line 390
    :cond_8
    move-object v1, v5

    .line 391
    :goto_6
    const p0, 0x7f140b04

    .line 392
    .line 393
    .line 394
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v4

    .line 398
    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    new-instance v5, LO/l;

    .line 402
    .line 403
    const/4 p0, 0x1

    .line 404
    invoke-direct {v5, v1, p0}, LO/l;-><init>(Ljava/lang/Object;I)V

    .line 405
    .line 406
    .line 407
    iput-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 408
    .line 409
    iput-object v2, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 410
    .line 411
    iput-object v10, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->c:Ljava/util/LinkedHashMap;

    .line 412
    .line 413
    iput-object v10, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->d:Ljava/util/List;

    .line 414
    .line 415
    iput v7, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 416
    .line 417
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object p0

    .line 421
    if-ne p0, v0, :cond_6

    .line 422
    .line 423
    goto :goto_7

    .line 424
    :cond_9
    move-object v5, p0

    .line 425
    if-eq v1, v8, :cond_a

    .line 426
    .line 427
    if-ne v1, v4, :cond_b

    .line 428
    .line 429
    :cond_a
    const p0, 0x7f140b09

    .line 430
    .line 431
    .line 432
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v4

    .line 436
    invoke-static {v4, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    move-object v1, v5

    .line 440
    new-instance v5, LCk/d0;

    .line 441
    .line 442
    const/4 p0, 0x3

    .line 443
    invoke-direct {v5, v1, p0}, LCk/d0;-><init>(Ljava/lang/Object;I)V

    .line 444
    .line 445
    .line 446
    iput-object v3, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->a:Ljava/lang/Object;

    .line 447
    .line 448
    iput-object v2, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->b:Ljava/lang/Object;

    .line 449
    .line 450
    const/4 p0, 0x7

    .line 451
    iput p0, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$h;->g:I

    .line 452
    .line 453
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object p0

    .line 457
    if-ne p0, v0, :cond_6

    .line 458
    .line 459
    :goto_7
    return-object v0

    .line 460
    :cond_b
    :goto_8
    new-instance p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;

    .line 461
    .line 462
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$d;-><init>(Ljava/util/List;Ljava/util/Map;)V

    .line 463
    .line 464
    .line 465
    return-object p0

    .line 466
    nop

    .line 467
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method private static final querySections$addSection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;",
            ">;",
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "Ljava/lang/String;",
            "Loi/a<",
            "+",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p5, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->f:I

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
    iput v1, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;

    .line 21
    .line 22
    invoke-direct {v0, p5}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->f:I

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
    iget-object p3, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->d:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p2, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->c:Ljava/util/LinkedHashMap;

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->b:Ljava/util/List;

    .line 41
    .line 42
    move-object p1, p0

    .line 43
    check-cast p1, Ljava/util/List;

    .line 44
    .line 45
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->a:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 46
    .line 47
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iput-object p0, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->a:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 63
    .line 64
    move-object p5, p1

    .line 65
    check-cast p5, Ljava/util/List;

    .line 66
    .line 67
    iput-object p5, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->b:Ljava/util/List;

    .line 68
    .line 69
    iput-object p2, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->c:Ljava/util/LinkedHashMap;

    .line 70
    .line 71
    iput-object p3, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->d:Ljava/lang/String;

    .line 72
    .line 73
    iput v3, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$i;->f:I

    .line 74
    .line 75
    invoke-direct {p0, p4, v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->rowsOf(Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p5

    .line 79
    if-ne p5, v1, :cond_3

    .line 80
    .line 81
    return-object v1

    .line 82
    :cond_3
    :goto_1
    check-cast p5, Ljava/util/List;

    .line 83
    .line 84
    invoke-interface {p5}, Ljava/util/List;->isEmpty()Z

    .line 85
    .line 86
    .line 87
    move-result p4

    .line 88
    if-eqz p4, :cond_4

    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :cond_4
    check-cast p5, Ljava/lang/Iterable;

    .line 94
    .line 95
    invoke-interface {p5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object p4

    .line 99
    :goto_2
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_5

    .line 104
    .line 105
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Lkotlin/Pair;

    .line 110
    .line 111
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v1, Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 122
    .line 123
    invoke-interface {p2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_5
    check-cast p1, Ljava/util/Collection;

    .line 128
    .line 129
    new-instance p2, Ljava/util/ArrayList;

    .line 130
    .line 131
    const/16 p4, 0xa

    .line 132
    .line 133
    invoke-static {p5, p4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 134
    .line 135
    .line 136
    move-result p4

    .line 137
    invoke-direct {p2, p4}, Ljava/util/ArrayList;-><init>(I)V

    .line 138
    .line 139
    .line 140
    invoke-interface {p5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 141
    .line 142
    .line 143
    move-result-object p4

    .line 144
    :goto_3
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 145
    .line 146
    .line 147
    move-result p5

    .line 148
    if-eqz p5, :cond_6

    .line 149
    .line 150
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p5

    .line 154
    check-cast p5, Lkotlin/Pair;

    .line 155
    .line 156
    invoke-virtual {p5}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {p5}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p5

    .line 166
    check-cast p5, Lcom/apple/android/music/model/CollectionItemView;

    .line 167
    .line 168
    invoke-direct {p0, v0, p5}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->toRow(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 169
    .line 170
    .line 171
    move-result-object p5

    .line 172
    invoke-virtual {p2, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_6
    new-instance p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;

    .line 177
    .line 178
    invoke-direct {p0, p3, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 179
    .line 180
    .line 181
    invoke-interface {p1, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 185
    .line 186
    return-object p0
.end method

.method private static final querySections$lambda$10(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->libraryQueryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageContentId:J

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getArtistAlbums(J)Lzh/m;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "getArtistAlbums(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method private static final querySections$lambda$11(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->libraryQueryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageContentId:J

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    invoke-virtual {v0, v1, v2, p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getMusicVideosForArtist(JZ)Lzh/m;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "getMusicVideosForArtist(...)"

    .line 11
    .line 12
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method private static final querySections$lambda$12(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->libraryQueryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageContentId:J

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getDownloadedSongsForAlbum(J)Lzh/m;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "getDownloadedSongsForAlbum(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method private static final querySections$lambda$7(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->libraryQueryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getAllDownloadedEpisodes()Lzh/m;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getAllDownloadedEpisodes(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method private static final querySections$lambda$8(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->libraryQueryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getAllDownloadedMovies()Lzh/m;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getAllDownloadedMovies(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method private static final querySections$lambda$9(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->libraryQueryHelper:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getAllDownloadedArtists()Lzh/m;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getAllDownloadedArtists(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method private final resolveArtwork()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->artworkJob:LNj/r0;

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
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->itemsByKey:Ljava/util/Map;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_artworkUrls:LQj/j0;

    .line 12
    .line 13
    :cond_1
    invoke-interface {v2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    move-object v4, v3

    .line 18
    check-cast v4, Ljava/util/Map;

    .line 19
    .line 20
    new-instance v5, Ljava/util/LinkedHashMap;

    .line 21
    .line 22
    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    :cond_2
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_3

    .line 38
    .line 39
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    check-cast v6, Ljava/util/Map$Entry;

    .line 44
    .line 45
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    check-cast v7, Ljava/lang/String;

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-interface {v8, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_2

    .line 60
    .line 61
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    invoke-virtual {v5, v7, v6}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    invoke-interface {v2, v3, v5}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_1

    .line 78
    .line 79
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_4

    .line 84
    .line 85
    return-void

    .line 86
    :cond_4
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    new-instance v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;

    .line 91
    .line 92
    invoke-direct {v3, v0, p0, v1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$k;-><init>(Ljava/util/Map;Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V

    .line 93
    .line 94
    .line 95
    const/4 v0, 0x3

    .line 96
    invoke-static {v2, v1, v1, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->artworkJob:LNj/r0;

    .line 101
    .line 102
    return-void
.end method

.method private final rowsOf(Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "+",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;->d:I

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
    iput v1, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;->d:I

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
    iget-object p0, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;->a:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lzh/m;

    .line 58
    .line 59
    iput-object p0, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;->a:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 60
    .line 61
    iput v3, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$l;->d:I

    .line 62
    .line 63
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    if-ne p2, v1, :cond_3

    .line 68
    .line 69
    return-object v1

    .line 70
    :cond_3
    :goto_1
    check-cast p2, Lcom/apple/android/medialibrary/results/l;

    .line 71
    .line 72
    :try_start_0
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    const/4 v0, 0x0

    .line 77
    invoke-static {v0, p1}, Lui/j;->n(II)Lui/f;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance v0, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    :cond_4
    :goto_2
    move-object v1, p1

    .line 91
    check-cast v1, Lui/e;

    .line 92
    .line 93
    iget-boolean v1, v1, Lui/e;->c:Z

    .line 94
    .line 95
    if-eqz v1, :cond_7

    .line 96
    .line 97
    move-object v1, p1

    .line 98
    check-cast v1, Lbi/D;

    .line 99
    .line 100
    invoke-virtual {v1}, Lbi/D;->a()I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    invoke-virtual {p2, v1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    const/4 v2, 0x0

    .line 109
    if-nez v1, :cond_5

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_5
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    const/16 v4, 0x11

    .line 117
    .line 118
    if-ne v3, v4, :cond_6

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_6
    invoke-direct {p0, v1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->keyOf(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    new-instance v3, Lkotlin/Pair;

    .line 126
    .line 127
    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    move-object v2, v3

    .line 131
    :goto_3
    if-eqz v2, :cond_4

    .line 132
    .line 133
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :catchall_0
    move-exception p0

    .line 138
    goto :goto_4

    .line 139
    :cond_7
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 140
    .line 141
    .line 142
    return-object v0

    .line 143
    :goto_4
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 144
    .line 145
    .line 146
    throw p0
.end method

.method private final selectAll()V
    .locals 10

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :cond_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 9
    .line 10
    iget-object v2, v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 11
    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 15
    .line 16
    :cond_1
    check-cast v2, Ljava/lang/Iterable;

    .line 17
    .line 18
    new-instance v3, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;

    .line 38
    .line 39
    iget-object v4, v4, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;->b:Ljava/util/List;

    .line 40
    .line 41
    check-cast v4, Ljava/lang/Iterable;

    .line 42
    .line 43
    invoke-static {v4, v3}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    new-instance v2, Ljava/util/ArrayList;

    .line 48
    .line 49
    const/16 v4, 0xa

    .line 50
    .line 51
    invoke-static {v3, v4}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_3

    .line 67
    .line 68
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 73
    .line 74
    iget-object v4, v4, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->a:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_3
    invoke-static {v2}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    const/4 v7, 0x0

    .line 85
    const/4 v8, 0x0

    .line 86
    const/4 v2, 0x0

    .line 87
    const/4 v3, 0x0

    .line 88
    const/4 v5, 0x1

    .line 89
    const/4 v6, 0x0

    .line 90
    const/16 v9, 0x73

    .line 91
    .line 92
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/List;ZLjava/util/Set;ZZZZI)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_0

    .line 101
    .line 102
    return-void
.end method

.method private final sizeTextOf(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getFileSize()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 p1, 0x3e8

    .line 6
    .line 7
    int-to-long v2, p1

    .line 8
    div-long/2addr v0, v2

    .line 9
    const/16 p1, 0x400

    .line 10
    .line 11
    int-to-long v2, p1

    .line 12
    mul-long/2addr v0, v2

    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    cmp-long p1, v0, v2

    .line 16
    .line 17
    if-gtz p1, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return-object p0

    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0, v0, v1}, Landroid/text/format/Formatter;->formatFileSize(Landroid/content/Context;J)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method private final subtitleOf(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x3

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x5

    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v1, 0x6

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->downloadCountOf(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const v1, 0x7f120030

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v1, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_1
    const/4 p0, 0x0

    .line 55
    return-object p0
.end method

.method private final toRow(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;
    .locals 13

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->isContainerType(I)Z

    .line 6
    .line 7
    .line 8
    move-result v8

    .line 9
    new-instance v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 10
    .line 11
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string v0, ""

    .line 18
    .line 19
    :cond_0
    move-object v3, v0

    .line 20
    invoke-direct {p0, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->subtitleOf(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-direct {p0, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->sizeTextOf(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    new-instance v6, LSa/M;

    .line 29
    .line 30
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/4 v7, 0x6

    .line 39
    const/4 v9, 0x0

    .line 40
    if-ne v2, v7, :cond_1

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move v2, v9

    .line 45
    :goto_0
    const/4 v7, 0x0

    .line 46
    invoke-direct {v6, v7, v0, v2}, LSa/M;-><init>(Ljava/lang/String;FZ)V

    .line 47
    .line 48
    .line 49
    invoke-direct {p0, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->downloadCountOf(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 50
    .line 51
    .line 52
    move-result v7

    .line 53
    if-eqz v8, :cond_2

    .line 54
    .line 55
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    :cond_2
    if-eqz v8, :cond_3

    .line 60
    .line 61
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 62
    .line 63
    .line 64
    move-result-wide v10

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    const-wide/16 v10, 0x0

    .line 67
    .line 68
    :goto_1
    const/16 v12, 0x80

    .line 69
    .line 70
    move-object v2, p1

    .line 71
    invoke-direct/range {v1 .. v12}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSa/M;IZIJI)V

    .line 72
    .line 73
    .line 74
    return-object v1
.end method


# virtual methods
.method public final deleteSelected()V
    .locals 15

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 8
    .line 9
    iget-object v2, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 10
    .line 11
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_9

    .line 16
    .line 17
    iget-boolean v2, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->e:Z

    .line 18
    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    goto/16 :goto_4

    .line 22
    .line 23
    :cond_0
    iget-object v2, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 28
    .line 29
    :cond_1
    check-cast v2, Ljava/lang/Iterable;

    .line 30
    .line 31
    new-instance v3, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;

    .line 51
    .line 52
    iget-object v4, v4, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;->b:Ljava/util/List;

    .line 53
    .line 54
    check-cast v4, Ljava/lang/Iterable;

    .line 55
    .line 56
    invoke-static {v4, v3}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    new-instance v2, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    iget-object v5, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 74
    .line 75
    if-eqz v4, :cond_4

    .line 76
    .line 77
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    move-object v6, v4

    .line 82
    check-cast v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 83
    .line 84
    iget-object v6, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->a:Ljava/lang/String;

    .line 85
    .line 86
    invoke-interface {v5, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    if-eqz v5, :cond_3

    .line 91
    .line 92
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    const/4 v3, 0x0

    .line 101
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-eqz v4, :cond_5

    .line 106
    .line 107
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 112
    .line 113
    iget v4, v4, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->f:I

    .line 114
    .line 115
    add-int/2addr v3, v4

    .line 116
    goto :goto_2

    .line 117
    :cond_5
    check-cast v5, Ljava/lang/Iterable;

    .line 118
    .line 119
    new-instance v4, Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 122
    .line 123
    .line 124
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    :cond_6
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_7

    .line 133
    .line 134
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    check-cast v5, Ljava/lang/String;

    .line 139
    .line 140
    iget-object v6, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->itemsByKey:Ljava/util/Map;

    .line 141
    .line 142
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    check-cast v5, Lcom/apple/android/music/model/CollectionItemView;

    .line 147
    .line 148
    if-eqz v5, :cond_6

    .line 149
    .line 150
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_7
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 155
    .line 156
    :cond_8
    invoke-interface {v2}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    move-object v6, v5

    .line 161
    check-cast v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 162
    .line 163
    const/4 v12, 0x0

    .line 164
    const/4 v13, 0x0

    .line 165
    const/4 v7, 0x0

    .line 166
    const/4 v8, 0x0

    .line 167
    const/4 v9, 0x0

    .line 168
    const/4 v10, 0x0

    .line 169
    const/4 v11, 0x1

    .line 170
    const/16 v14, 0x6f

    .line 171
    .line 172
    invoke-static/range {v6 .. v14}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/List;ZLjava/util/Set;ZZZZI)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 173
    .line 174
    .line 175
    move-result-object v6

    .line 176
    invoke-interface {v2, v5, v6}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    if-eqz v5, :cond_8

    .line 181
    .line 182
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    new-instance v2, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;

    .line 187
    .line 188
    const/4 v5, 0x0

    .line 189
    move-object v7, v2

    .line 190
    move v2, v3

    .line 191
    iget-boolean v3, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->d:Z

    .line 192
    .line 193
    move-object v1, p0

    .line 194
    move-object v0, v7

    .line 195
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;IZLjava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    .line 196
    .line 197
    .line 198
    const/4 v1, 0x3

    .line 199
    const/4 v2, 0x0

    .line 200
    invoke-static {v6, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 201
    .line 202
    .line 203
    :cond_9
    :goto_4
    return-void
.end method

.method public final getArtworkUrls()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->artworkUrls:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->pageTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreferenceItems(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/Map;Loi/l;)Ljava/util/List;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/b;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const-string v3, "currentState"

    .line 8
    .line 9
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v3, "artworkUrls"

    .line 13
    .line 14
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v3, "onContainerClick"

    .line 18
    .line 19
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v3, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 23
    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 27
    .line 28
    :cond_0
    check-cast v3, Ljava/lang/Iterable;

    .line 29
    .line 30
    new-instance v4, Ljava/util/ArrayList;

    .line 31
    .line 32
    const/16 v5, 0xa

    .line 33
    .line 34
    invoke-static {v3, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_4

    .line 50
    .line 51
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    check-cast v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;

    .line 56
    .line 57
    iget-object v7, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;->a:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v6, v6, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;->b:Ljava/util/List;

    .line 60
    .line 61
    check-cast v6, Ljava/lang/Iterable;

    .line 62
    .line 63
    new-instance v8, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-static {v6, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    .line 78
    .line 79
    move-result v9

    .line 80
    const/4 v10, 0x0

    .line 81
    if-eqz v9, :cond_3

    .line 82
    .line 83
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v9

    .line 87
    check-cast v9, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;

    .line 88
    .line 89
    iget-object v11, v9, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->e:LSa/M;

    .line 90
    .line 91
    iget-object v12, v9, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->a:Ljava/lang/String;

    .line 92
    .line 93
    if-eqz v11, :cond_1

    .line 94
    .line 95
    invoke-interface {v1, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v10

    .line 99
    check-cast v10, Ljava/lang/String;

    .line 100
    .line 101
    new-instance v13, LSa/M;

    .line 102
    .line 103
    iget v14, v11, LSa/M;->b:F

    .line 104
    .line 105
    iget-boolean v11, v11, LSa/M;->c:Z

    .line 106
    .line 107
    invoke-direct {v13, v10, v14, v11}, LSa/M;-><init>(Ljava/lang/String;FZ)V

    .line 108
    .line 109
    .line 110
    move-object/from16 v19, v13

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_1
    move-object/from16 v19, v10

    .line 114
    .line 115
    :goto_2
    iget-object v10, v9, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->b:Ljava/lang/String;

    .line 116
    .line 117
    iget-boolean v11, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 118
    .line 119
    if-nez v11, :cond_2

    .line 120
    .line 121
    iget-boolean v13, v9, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->g:Z

    .line 122
    .line 123
    if-eqz v13, :cond_2

    .line 124
    .line 125
    new-instance v15, Lcom/apple/android/music/settings2/model/b$b$b;

    .line 126
    .line 127
    new-instance v11, LSa/u;

    .line 128
    .line 129
    const/4 v12, 0x0

    .line 130
    invoke-direct {v11, v2, v12, v9}, LSa/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    const/16 v18, 0x0

    .line 134
    .line 135
    iget-object v12, v9, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->d:Ljava/lang/String;

    .line 136
    .line 137
    iget-object v9, v9, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->c:Ljava/lang/String;

    .line 138
    .line 139
    const/16 v22, 0x14a

    .line 140
    .line 141
    move-object/from16 v17, v9

    .line 142
    .line 143
    move-object/from16 v16, v10

    .line 144
    .line 145
    move-object/from16 v21, v11

    .line 146
    .line 147
    move-object/from16 v20, v19

    .line 148
    .line 149
    move-object/from16 v19, v12

    .line 150
    .line 151
    invoke-direct/range {v15 .. v22}, Lcom/apple/android/music/settings2/model/b$b$b;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;LSa/M;Loi/a;I)V

    .line 152
    .line 153
    .line 154
    move-object/from16 v13, p0

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_2
    move-object/from16 v16, v10

    .line 158
    .line 159
    iget-object v10, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 160
    .line 161
    invoke-interface {v10, v12}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v21

    .line 165
    new-instance v15, Lcom/apple/android/music/settings2/model/b$b$c;

    .line 166
    .line 167
    new-instance v10, LSa/v;

    .line 168
    .line 169
    const/4 v12, 0x0

    .line 170
    move-object/from16 v13, p0

    .line 171
    .line 172
    invoke-direct {v10, v13, v12, v9}, LSa/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    iget-object v12, v9, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->c:Ljava/lang/String;

    .line 176
    .line 177
    iget-object v9, v9, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->d:Ljava/lang/String;

    .line 178
    .line 179
    const/16 v23, 0x2

    .line 180
    .line 181
    move-object/from16 v18, v9

    .line 182
    .line 183
    move-object/from16 v22, v10

    .line 184
    .line 185
    move/from16 v20, v11

    .line 186
    .line 187
    move-object/from16 v17, v12

    .line 188
    .line 189
    invoke-direct/range {v15 .. v23}, Lcom/apple/android/music/settings2/model/b$b$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSa/M;ZZLoi/l;I)V

    .line 190
    .line 191
    .line 192
    :goto_3
    invoke-virtual {v8, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_3
    move-object/from16 v13, p0

    .line 197
    .line 198
    new-instance v6, Lcom/apple/android/music/settings2/model/b$a;

    .line 199
    .line 200
    const/16 v9, 0x3a

    .line 201
    .line 202
    invoke-direct {v6, v7, v8, v10, v9}, Lcom/apple/android/music/settings2/model/b$a;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    goto/16 :goto_0

    .line 209
    .line 210
    :cond_4
    return-object v4
.end method

.method public final getSettingsManager()Lja/E0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->settingsManager:Lja/E0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getState()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->state:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final refresh()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->isLoading:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 6
    .line 7
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 12
    .line 13
    iget-boolean v0, v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->e:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->isLoading:Z

    .line 20
    .line 21
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$j;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x3

    .line 32
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    return-void
.end method

.method public final setEditMode(Z)V
    .locals 10

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 2
    .line 3
    :goto_0
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object v2, v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 13
    .line 14
    :goto_1
    move-object v4, v2

    .line 15
    goto :goto_2

    .line 16
    :cond_0
    sget-object v2, Lbi/z;->a:Lbi/z;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :goto_2
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-boolean v2, v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->d:Z

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    :goto_3
    move v5, v2

    .line 27
    goto :goto_4

    .line 28
    :cond_1
    const/4 v2, 0x0

    .line 29
    goto :goto_3

    .line 30
    :goto_4
    const/4 v7, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    const/16 v9, 0x71

    .line 35
    .line 36
    move v3, p1

    .line 37
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/List;ZLjava/util/Set;ZZZZI)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {p0, v0, p1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    move p1, v3

    .line 49
    goto :goto_0
.end method

.method public final setSelection(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;Z)V
    .locals 10

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->h:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->selectAll()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->clearSelection()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->_state:LQj/j0;

    .line 21
    .line 22
    :cond_2
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    move-object v1, v0

    .line 27
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 28
    .line 29
    iget-object v2, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$b;->a:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz p2, :cond_3

    .line 32
    .line 33
    iget-object v3, v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 34
    .line 35
    invoke-static {v3, v2}, Lbi/L;->v(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const/4 v7, 0x0

    .line 40
    const/4 v8, 0x0

    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v6, 0x0

    .line 45
    const/16 v9, 0x7b

    .line 46
    .line 47
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/List;ZLjava/util/Set;ZZZZI)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    iget-object v3, v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 53
    .line 54
    invoke-static {v3, v2}, Lbi/L;->r(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const-string v3, "all_downloads"

    .line 59
    .line 60
    invoke-static {v2, v3}, Lbi/L;->r(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    const/4 v7, 0x0

    .line 65
    const/4 v8, 0x0

    .line 66
    const/4 v2, 0x0

    .line 67
    const/4 v3, 0x0

    .line 68
    const/4 v5, 0x0

    .line 69
    const/4 v6, 0x0

    .line 70
    const/16 v9, 0x73

    .line 71
    .line 72
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/List;ZLjava/util/Set;ZZZZI)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    :goto_0
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-eqz v0, :cond_2

    .line 81
    .line 82
    return-void
.end method
