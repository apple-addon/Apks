.class public final Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$a;,
        Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;,
        Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;,
        Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "Ljava/util/Set<",
        "+",
        "Ljava/lang/Integer;",
        ">;",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u0008\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0008\u0002\n\u0002\u0008\t*\u0002y\u007f\u0008\u0007\u0018\u0000 \u0082\u00012\u0018\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001:\u0008\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001B\'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0015\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0015\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J)\u0010\u0017\u001a\u00020\u00112\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0014\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\"\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00042\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0086@\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ&\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u00042\n\u0008\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0086@\u00a2\u0006\u0004\u0008!\u0010\u001fJ\r\u0010\"\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\"\u0010#J9\u0010+\u001a\u00020\u00112\u0008\u0010%\u001a\u0004\u0018\u00010$2\u0008\u0010&\u001a\u0004\u0018\u00010\u00042\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00040\'2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u0018\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0082@\u00a2\u0006\u0004\u0008/\u00100J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0002\u00a2\u0006\u0004\u00083\u00104J%\u00109\u001a\u0002082\u0006\u00106\u001a\u0002052\u000c\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u00040\'H\u0002\u00a2\u0006\u0004\u00089\u0010:J\u0017\u0010=\u001a\u00020\u00032\u0006\u0010<\u001a\u00020;H\u0002\u00a2\u0006\u0004\u0008=\u0010>J\"\u0010C\u001a\u0004\u0018\u00010\u001c2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0082@\u00a2\u0006\u0004\u0008C\u0010DR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010ER\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010FR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010GR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR(\u0010N\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008N\u0010O\u001a\u0004\u0008P\u0010Q\"\u0004\u0008R\u0010SR\"\u0010T\u001a\u00020$8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008T\u0010U\u001a\u0004\u0008V\u0010W\"\u0004\u0008X\u0010YR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\"\u0010b\u001a\u00020]8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008b\u0010_\u001a\u0004\u0008c\u0010d\"\u0004\u0008e\u0010fR\u001c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00040\'8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008(\u0010gR\u0016\u0010h\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008h\u0010iR\u0016\u0010j\u001a\u00020]8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008j\u0010_R\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008l\u0010mR\"\u0010n\u001a\u00020]8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008n\u0010_\u001a\u0004\u0008o\u0010d\"\u0004\u0008p\u0010fR\"\u0010q\u001a\u00020]8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008q\u0010_\u001a\u0004\u0008r\u0010d\"\u0004\u0008s\u0010fR\"\u0010t\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008t\u0010i\u001a\u0004\u0008u\u0010v\"\u0004\u0008w\u0010xR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008z\u0010{R\"\u0010}\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00030|8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008}\u0010~R\u0019\u0010\u0080\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0080\u0001\u0010\u0081\u0001\u00a8\u0006\u0087\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "",
        "",
        "",
        "Landroid/content/Context;",
        "ctx",
        "Lo7/J;",
        "callbacks",
        "Lcom/apple/android/music/collection/mediaapi/controller/b;",
        "playlistPresenter",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;",
        "viewModel",
        "<init>",
        "(Landroid/content/Context;Lo7/J;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "selectedItemsPositionIndex",
        "playlistTitle",
        "buildModels",
        "(Ljava/util/Set;Ljava/lang/String;)V",
        "savePlaylistExpression",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "imageFileName",
        "Landroid/graphics/Bitmap;",
        "composeViewBitmap",
        "cacheExpressionArtwork",
        "(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "artworkFileName",
        "getCoverArtworkBitmap",
        "cleanup",
        "()V",
        "LJ9/a;",
        "data",
        "title",
        "",
        "colors",
        "Ln7/a$d;",
        "initState",
        "buildModelsNewPlaylist",
        "(LJ9/a;Ljava/lang/String;Ljava/util/List;Ln7/a$d;)V",
        "Lcom/apple/android/music/common/views/CustomEditText;",
        "titleEditText",
        "registerTitleChangesListener",
        "(Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/google/android/material/tabs/TabLayout;",
        "tabLayout",
        "createTabLayout",
        "(Lcom/google/android/material/tabs/TabLayout;)V",
        "Ln7/a$a;",
        "artworkCover",
        "adapterColors",
        "Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "getRecipeForPosition",
        "(Ln7/a$a;Ljava/util/List;)Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "getInstanceCount",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I",
        "Landroidx/viewpager2/widget/ViewPager2;",
        "viewPager",
        "Lfc/d;",
        "expression9",
        "awaitExpression9Bitmap",
        "(Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroid/content/Context;",
        "Lo7/J;",
        "Lcom/apple/android/music/collection/mediaapi/controller/b;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;",
        "coverViewPager",
        "Landroidx/viewpager2/widget/ViewPager2;",
        "Lcom/google/android/material/tabs/c;",
        "artworkTabLayoutMediator",
        "Lcom/google/android/material/tabs/c;",
        "selectedItems",
        "Ljava/util/Set;",
        "getSelectedItems",
        "()Ljava/util/Set;",
        "setSelectedItems",
        "(Ljava/util/Set;)V",
        "session",
        "LJ9/a;",
        "getSession",
        "()LJ9/a;",
        "setSession",
        "(LJ9/a;)V",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "playlist",
        "Lcom/apple/android/music/mediaapi/models/Playlist;",
        "",
        "isPlaylistCollaborator",
        "Z",
        "firstItemId",
        "Ljava/lang/String;",
        "newPlaylistLook",
        "getNewPlaylistLook",
        "()Z",
        "setNewPlaylistLook",
        "(Z)V",
        "Ljava/util/List;",
        "currentGeneratedArt",
        "I",
        "isEditTextFocused",
        "LNj/r0;",
        "titleEditListenerJob",
        "LNj/r0;",
        "hidePublicSwitch",
        "getHidePublicSwitch",
        "setHidePublicSwitch",
        "shouldUpdateHeaderOnly",
        "getShouldUpdateHeaderOnly",
        "setShouldUpdateHeaderOnly",
        "RV_POSITION_ADJUSTMENT",
        "getRV_POSITION_ADJUSTMENT",
        "()I",
        "setRV_POSITION_ADJUSTMENT",
        "(I)V",
        "com/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k",
        "descTextWatcher",
        "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;",
        "",
        "mDuplicateIds",
        "Ljava/util/Map;",
        "com/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m",
        "mModelBuildLstnr",
        "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;",
        "Companion",
        "d",
        "a",
        "c",
        "b",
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

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$d;

.field private static final DISCOVERY_OFF_TARGET_ID:Ljava/lang/String; = "discoveryOff"

.field private static final DISCOVERY_ON_TARGET_ID:Ljava/lang/String; = "discoveryOn"

.field private static final EXPRESSION_9_BITMAP_TIMEOUT_MS:J = 0xbb8L

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private volatile RV_POSITION_ADJUSTMENT:I

.field private artworkTabLayoutMediator:Lcom/google/android/material/tabs/c;

.field private final callbacks:Lo7/J;

.field private colors:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private coverViewPager:Landroidx/viewpager2/widget/ViewPager2;

.field private final ctx:Landroid/content/Context;

.field private currentGeneratedArt:I

.field private final descTextWatcher:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;

.field private firstItemId:Ljava/lang/String;

.field private volatile hidePublicSwitch:Z

.field private isEditTextFocused:Z

.field private isPlaylistCollaborator:Z

.field private final mDuplicateIds:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;

.field private newPlaylistLook:Z

.field private playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

.field private final playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

.field public selectedItems:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public session:LJ9/a;

.field private volatile shouldUpdateHeaderOnly:Z

.field private titleEditListenerJob:LNj/r0;

.field private final viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$d;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->Companion:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$d;

    .line 7
    .line 8
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 9
    .line 10
    const-class v1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lo7/J;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;)V
    .locals 2

    .line 1
    const-string v0, "ctx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "callbacks"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "playlistPresenter"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "viewModel"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/airbnb/epoxy/q;->a()Landroid/os/Handler;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {}, Lcom/airbnb/epoxy/q;->a()Landroid/os/Handler;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {p0, v0, v1}, Lcom/airbnb/epoxy/Typed2EpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 33
    .line 34
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->callbacks:Lo7/J;

    .line 35
    .line 36
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 37
    .line 38
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 39
    .line 40
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 41
    .line 42
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->colors:Ljava/util/List;

    .line 43
    .line 44
    const/4 p1, -0x1

    .line 45
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->currentGeneratedArt:I

    .line 46
    .line 47
    const/4 p1, 0x3

    .line 48
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->RV_POSITION_ADJUSTMENT:I

    .line 49
    .line 50
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;

    .line 51
    .line 52
    invoke-direct {p1, p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->descTextWatcher:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;

    .line 56
    .line 57
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 58
    .line 59
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->mDuplicateIds:Ljava/util/Map;

    .line 63
    .line 64
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;

    .line 65
    .line 66
    invoke-direct {p1, p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;

    .line 70
    .line 71
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;ILq7/g;Lq7/f$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist$lambda$22$lambda$21(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;ILq7/g;Lq7/f$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$awaitExpression9Bitmap(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->awaitExpression9Bitmap(Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$createTabLayout(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/google/android/material/tabs/TabLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->createTabLayout(Lcom/google/android/material/tabs/TabLayout;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getCallbacks$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lo7/J;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->callbacks:Lo7/J;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCoverViewPager$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroidx/viewpager2/widget/ViewPager2;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->coverViewPager:Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCtx$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCurrentGeneratedArt$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->currentGeneratedArt:I

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$getMDuplicateIds$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->mDuplicateIds:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getViewModel$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isEditTextFocused$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isEditTextFocused:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$isPlaylistCollaborator$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isPlaylistCollaborator:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$registerTitleChangesListener(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->registerTitleChangesListener(Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setCoverViewPager$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroidx/viewpager2/widget/ViewPager2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->coverViewPager:Landroidx/viewpager2/widget/ViewPager2;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setCurrentGeneratedArt$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->currentGeneratedArt:I

    .line 2
    .line 3
    return-void
.end method

.method private final awaitExpression9Bitmap(Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/viewpager2/widget/ViewPager2;",
            "Lfc/d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->d:I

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
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->d:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    if-ne v1, v4, :cond_1

    .line 37
    .line 38
    iget-object p2, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->a:Lfc/d;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-nez p0, :cond_3

    .line 62
    .line 63
    return-object v2

    .line 64
    :cond_3
    iget-object p0, p2, Lfc/d;->k:LQj/y0;

    .line 65
    .line 66
    invoke-virtual {p0, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v4}, Lfc/d;->j(Z)V

    .line 70
    .line 71
    .line 72
    :try_start_1
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$f;

    .line 73
    .line 74
    invoke-direct {p0, p2, v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$f;-><init>(Lfc/d;Lkotlin/coroutines/Continuation;)V

    .line 75
    .line 76
    .line 77
    iput-object p2, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->a:Lfc/d;

    .line 78
    .line 79
    iput v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$e;->d:I

    .line 80
    .line 81
    const-wide/16 v4, 0xbb8

    .line 82
    .line 83
    invoke-static {v4, v5, p0, v0}, LNj/S0;->d(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    if-ne p0, p3, :cond_4

    .line 88
    .line 89
    return-object p3

    .line 90
    :cond_4
    :goto_1
    check-cast p0, Landroid/graphics/Bitmap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 91
    .line 92
    invoke-virtual {p2, v3}, Lfc/d;->j(Z)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p2, Lfc/d;->k:LQj/y0;

    .line 96
    .line 97
    invoke-virtual {p1, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    return-object p0

    .line 101
    :goto_2
    invoke-virtual {p2, v3}, Lfc/d;->j(Z)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p2, Lfc/d;->k:LQj/y0;

    .line 105
    .line 106
    invoke-virtual {p1, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    throw p0
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/D0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist$lambda$24$lambda$23(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/D0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final buildModelsNewPlaylist(LJ9/a;Ljava/lang/String;Ljava/util/List;Ln7/a$d;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ9/a;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ln7/a$d;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p2, :cond_1

    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v4, p2

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 14
    .line 15
    const v2, 0x7f1407f2

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    move-object v4, v1

    .line 26
    :goto_1
    new-instance v1, Lcom/apple/android/music/W;

    .line 27
    .line 28
    invoke-direct {v1}, Lcom/apple/android/music/W;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v2, "artwork_viewpager"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 37
    .line 38
    .line 39
    iput-object v4, v1, Lcom/apple/android/music/W;->l:Ljava/lang/String;

    .line 40
    .line 41
    iget-boolean v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isPlaylistCollaborator:Z

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 44
    .line 45
    .line 46
    iput-boolean v2, v1, Lcom/apple/android/music/W;->H:Z

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 49
    .line 50
    .line 51
    iput-object p3, v1, Lcom/apple/android/music/W;->y:Ljava/util/List;

    .line 52
    .line 53
    new-instance v7, Lkotlin/jvm/internal/F;

    .line 54
    .line 55
    invoke-direct {v7}, Lkotlin/jvm/internal/F;-><init>()V

    .line 56
    .line 57
    .line 58
    sget-object v2, Ln7/a$d;->CUSTOM_ARTWORK:Ln7/a$d;

    .line 59
    .line 60
    if-ne p4, v2, :cond_4

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    sget-object v3, LJ6/f$a;->PLAYLIST_ARTWORK_URL:LJ6/f$a;

    .line 67
    .line 68
    invoke-interface {v2, v3}, LJ9/a;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    if-eqz v2, :cond_2

    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-nez v3, :cond_3

    .line 79
    .line 80
    :cond_2
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 81
    .line 82
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistImageUrl()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    :cond_3
    if-eqz v2, :cond_6

    .line 87
    .line 88
    filled-new-array {v2}, [Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    iput-object v2, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    sget-object v2, Ln7/a$d;->FOUR_UP:Ln7/a$d;

    .line 96
    .line 97
    if-ne p4, v2, :cond_6

    .line 98
    .line 99
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 100
    .line 101
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistImageUrls()[Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    if-nez v2, :cond_5

    .line 106
    .line 107
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 108
    .line 109
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistImageUrl()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    if-eqz v2, :cond_6

    .line 114
    .line 115
    filled-new-array {v2}, [Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    iput-object v2, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistImageUrls()[Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    iput-object v2, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 129
    .line 130
    :cond_6
    :goto_2
    iget-object v2, v7, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 131
    .line 132
    if-eqz v2, :cond_7

    .line 133
    .line 134
    check-cast v2, [Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 137
    .line 138
    .line 139
    iput-object v2, v1, Lcom/apple/android/music/W;->x:[Ljava/lang/String;

    .line 140
    .line 141
    :cond_7
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$g;

    .line 142
    .line 143
    move-object v3, p0

    .line 144
    move-object v5, p3

    .line 145
    move-object v6, p4

    .line 146
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$g;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Ljava/lang/String;Ljava/util/List;Ln7/a$d;Lkotlin/jvm/internal/F;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 150
    .line 151
    .line 152
    iput-object v2, v1, Lcom/apple/android/music/W;->k:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$g;

    .line 153
    .line 154
    invoke-interface {v3, v1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 155
    .line 156
    .line 157
    new-instance p0, Lcom/apple/android/music/E0;

    .line 158
    .line 159
    invoke-direct {p0}, Lcom/apple/android/music/E0;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string p3, "Header"

    .line 163
    .line 164
    invoke-virtual {p0, p3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 165
    .line 166
    .line 167
    const/4 p3, 0x0

    .line 168
    const/4 p4, 0x0

    .line 169
    if-eqz p1, :cond_16

    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 172
    .line 173
    .line 174
    iput-object p2, p0, Lcom/apple/android/music/E0;->x:Ljava/lang/String;

    .line 175
    .line 176
    iget-boolean p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->newPlaylistLook:Z

    .line 177
    .line 178
    if-nez p2, :cond_9

    .line 179
    .line 180
    iget-boolean p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isPlaylistCollaborator:Z

    .line 181
    .line 182
    if-nez p2, :cond_8

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_8
    move p2, p3

    .line 186
    goto :goto_4

    .line 187
    :cond_9
    :goto_3
    move p2, v0

    .line 188
    :goto_4
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 189
    .line 190
    .line 191
    iput-boolean p2, p0, Lcom/apple/android/music/E0;->y:Z

    .line 192
    .line 193
    iget-boolean p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->newPlaylistLook:Z

    .line 194
    .line 195
    if-nez p2, :cond_10

    .line 196
    .line 197
    iget-boolean p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isPlaylistCollaborator:Z

    .line 198
    .line 199
    if-eqz p2, :cond_f

    .line 200
    .line 201
    iget-object p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 202
    .line 203
    if-eqz p2, :cond_a

    .line 204
    .line 205
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    goto :goto_5

    .line 210
    :cond_a
    move-object p2, p4

    .line 211
    :goto_5
    instance-of v1, p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 212
    .line 213
    if-eqz v1, :cond_b

    .line 214
    .line 215
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 216
    .line 217
    goto :goto_6

    .line 218
    :cond_b
    move-object p2, p4

    .line 219
    :goto_6
    if-eqz p2, :cond_c

    .line 220
    .line 221
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic()Z

    .line 222
    .line 223
    .line 224
    move-result p2

    .line 225
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    goto :goto_7

    .line 230
    :cond_c
    move-object p2, p4

    .line 231
    :goto_7
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 232
    .line 233
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result p2

    .line 237
    if-eqz p2, :cond_10

    .line 238
    .line 239
    iget-object p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 240
    .line 241
    if-eqz p2, :cond_d

    .line 242
    .line 243
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    if-eqz p2, :cond_d

    .line 248
    .line 249
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCuratorName()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    goto :goto_8

    .line 254
    :cond_d
    move-object p2, p4

    .line 255
    :goto_8
    if-eqz p2, :cond_e

    .line 256
    .line 257
    iget-object v1, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 258
    .line 259
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    const v2, 0x7f14034c

    .line 264
    .line 265
    .line 266
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    invoke-virtual {v1, v2, p2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object p2

    .line 274
    goto :goto_9

    .line 275
    :cond_e
    iget-object p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 276
    .line 277
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistDescription()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object p2

    .line 281
    :goto_9
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 285
    .line 286
    .line 287
    iput-object p2, p0, Lcom/apple/android/music/E0;->H:Ljava/lang/String;

    .line 288
    .line 289
    goto :goto_a

    .line 290
    :cond_f
    iget-object p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 291
    .line 292
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getUserPlaylistDescription()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object p2

    .line 296
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 297
    .line 298
    .line 299
    iput-object p2, p0, Lcom/apple/android/music/E0;->H:Ljava/lang/String;

    .line 300
    .line 301
    :cond_10
    :goto_a
    iget-boolean p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->newPlaylistLook:Z

    .line 302
    .line 303
    if-eqz p2, :cond_11

    .line 304
    .line 305
    new-instance p2, Lkotlin/Pair;

    .line 306
    .line 307
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 308
    .line 309
    invoke-direct {p2, v1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    goto :goto_e

    .line 313
    :cond_11
    iget-boolean p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isPlaylistCollaborator:Z

    .line 314
    .line 315
    if-eqz p2, :cond_15

    .line 316
    .line 317
    iget-object p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 318
    .line 319
    if-eqz p2, :cond_12

    .line 320
    .line 321
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 322
    .line 323
    .line 324
    move-result-object p2

    .line 325
    goto :goto_b

    .line 326
    :cond_12
    move-object p2, p4

    .line 327
    :goto_b
    instance-of v1, p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 328
    .line 329
    if-eqz v1, :cond_13

    .line 330
    .line 331
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 332
    .line 333
    goto :goto_c

    .line 334
    :cond_13
    move-object p2, p4

    .line 335
    :goto_c
    if-eqz p2, :cond_14

    .line 336
    .line 337
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isPublic()Z

    .line 338
    .line 339
    .line 340
    move-result p2

    .line 341
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    goto :goto_d

    .line 346
    :cond_14
    move-object p2, p4

    .line 347
    :goto_d
    new-instance v1, Lkotlin/Pair;

    .line 348
    .line 349
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 350
    .line 351
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result p2

    .line 355
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 356
    .line 357
    .line 358
    move-result-object p2

    .line 359
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 360
    .line 361
    invoke-direct {v1, p2, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    move-object p2, v1

    .line 365
    goto :goto_e

    .line 366
    :cond_15
    new-instance p2, Lkotlin/Pair;

    .line 367
    .line 368
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 369
    .line 370
    invoke-direct {p2, v1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    :goto_e
    invoke-virtual {p2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v1

    .line 377
    check-cast v1, Ljava/lang/Boolean;

    .line 378
    .line 379
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    invoke-virtual {p2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object p2

    .line 387
    check-cast p2, Ljava/lang/Boolean;

    .line 388
    .line 389
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 390
    .line 391
    .line 392
    move-result p2

    .line 393
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 394
    .line 395
    .line 396
    iput-boolean v1, p0, Lcom/apple/android/music/E0;->L:Z

    .line 397
    .line 398
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 399
    .line 400
    .line 401
    iput-boolean p2, p0, Lcom/apple/android/music/E0;->M:Z

    .line 402
    .line 403
    new-instance p2, LJ4/o3;

    .line 404
    .line 405
    const/4 v1, 0x5

    .line 406
    invoke-direct {p2, v3, v1}, LJ4/o3;-><init>(Ljava/lang/Object;I)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 410
    .line 411
    .line 412
    iput-object p2, p0, Lcom/apple/android/music/E0;->k:LJ4/o3;

    .line 413
    .line 414
    new-instance p2, LJ4/F0;

    .line 415
    .line 416
    invoke-direct {p2, v3}, LJ4/F0;-><init>(Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 420
    .line 421
    .line 422
    iput-object p2, p0, Lcom/apple/android/music/E0;->l:LJ4/F0;

    .line 423
    .line 424
    :cond_16
    invoke-interface {v3, p0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 425
    .line 426
    .line 427
    iget-boolean p0, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->hidePublicSwitch:Z

    .line 428
    .line 429
    if-nez p0, :cond_1e

    .line 430
    .line 431
    new-instance p0, Lcom/apple/android/music/k1;

    .line 432
    .line 433
    invoke-direct {p0}, Lcom/apple/android/music/k1;-><init>()V

    .line 434
    .line 435
    .line 436
    const-string p2, "social_switch"

    .line 437
    .line 438
    invoke-virtual {p0, p2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 439
    .line 440
    .line 441
    iget-object p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 442
    .line 443
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 444
    .line 445
    .line 446
    move-result-object p2

    .line 447
    const v1, 0x7f070527

    .line 448
    .line 449
    .line 450
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 451
    .line 452
    .line 453
    move-result p2

    .line 454
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 455
    .line 456
    .line 457
    move-result-object p2

    .line 458
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 459
    .line 460
    .line 461
    iput-object p2, p0, Lcom/apple/android/music/k1;->M:Ljava/lang/Float;

    .line 462
    .line 463
    iget-object p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 464
    .line 465
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 466
    .line 467
    .line 468
    move-result-object p2

    .line 469
    const v1, 0x7f140800

    .line 470
    .line 471
    .line 472
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object p2

    .line 476
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 477
    .line 478
    .line 479
    iput-object p2, p0, Lcom/apple/android/music/k1;->x:Ljava/lang/String;

    .line 480
    .line 481
    iget-object p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 482
    .line 483
    if-eqz p2, :cond_17

    .line 484
    .line 485
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 486
    .line 487
    .line 488
    move-result-object p2

    .line 489
    goto :goto_f

    .line 490
    :cond_17
    move-object p2, p4

    .line 491
    :goto_f
    instance-of v1, p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 492
    .line 493
    if-eqz v1, :cond_18

    .line 494
    .line 495
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 496
    .line 497
    goto :goto_10

    .line 498
    :cond_18
    move-object p2, p4

    .line 499
    :goto_10
    if-eqz p2, :cond_19

    .line 500
    .line 501
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isShareable()Z

    .line 502
    .line 503
    .line 504
    :cond_19
    if-eqz p2, :cond_1a

    .line 505
    .line 506
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSharedPlaylist()Z

    .line 507
    .line 508
    .line 509
    :cond_1a
    iget-object v1, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->callbacks:Lo7/J;

    .line 510
    .line 511
    invoke-interface {v1}, Lo7/J;->didUserChangePlaylistVisibility()Z

    .line 512
    .line 513
    .line 514
    move-result v1

    .line 515
    if-eqz v1, :cond_1c

    .line 516
    .line 517
    if-eqz p1, :cond_1b

    .line 518
    .line 519
    invoke-interface {p1}, LJ9/a;->isPlaylistVisible()Z

    .line 520
    .line 521
    .line 522
    move-result p2

    .line 523
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 524
    .line 525
    .line 526
    move-result-object p2

    .line 527
    goto :goto_11

    .line 528
    :cond_1b
    move-object p2, p4

    .line 529
    goto :goto_11

    .line 530
    :cond_1c
    if-nez p2, :cond_1d

    .line 531
    .line 532
    iget-object p2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 533
    .line 534
    invoke-virtual {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getInitialPlaylistVisibility()Z

    .line 535
    .line 536
    .line 537
    move-result p2

    .line 538
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    .line 539
    .line 540
    .line 541
    move-result-object v1

    .line 542
    invoke-interface {v1, p2}, LJ9/a;->makePlaylistVisible(Z)V

    .line 543
    .line 544
    .line 545
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 546
    .line 547
    .line 548
    move-result-object p2

    .line 549
    goto :goto_11

    .line 550
    :cond_1d
    iget-object v1, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 551
    .line 552
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSharedPlaylist()Z

    .line 553
    .line 554
    .line 555
    move-result v2

    .line 556
    invoke-virtual {v1, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->storeInitialPlaylistVisibility(Z)V

    .line 557
    .line 558
    .line 559
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSharedPlaylist()Z

    .line 560
    .line 561
    .line 562
    move-result p2

    .line 563
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 564
    .line 565
    .line 566
    move-result-object p2

    .line 567
    :goto_11
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 568
    .line 569
    .line 570
    iput-object p2, p0, Lcom/apple/android/music/k1;->H:Ljava/lang/Boolean;

    .line 571
    .line 572
    new-instance p2, LJ4/G0;

    .line 573
    .line 574
    const/4 v1, 0x7

    .line 575
    invoke-direct {p2, v3, v1}, LJ4/G0;-><init>(Ljava/lang/Object;I)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 579
    .line 580
    .line 581
    iput-object p2, p0, Lcom/apple/android/music/k1;->k:Lcom/airbnb/epoxy/b0;

    .line 582
    .line 583
    invoke-interface {v3, p0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 584
    .line 585
    .line 586
    :cond_1e
    if-eqz p1, :cond_1f

    .line 587
    .line 588
    invoke-interface {p1}, LJ9/a;->numOfItems()I

    .line 589
    .line 590
    .line 591
    :cond_1f
    if-eqz p1, :cond_36

    .line 592
    .line 593
    invoke-interface {p1}, LJ9/a;->numOfItems()I

    .line 594
    .line 595
    .line 596
    move-result p0

    .line 597
    if-lez p0, :cond_36

    .line 598
    .line 599
    invoke-interface {p1}, LJ9/a;->numOfItems()I

    .line 600
    .line 601
    .line 602
    move-result p0

    .line 603
    move p2, p3

    .line 604
    :goto_12
    if-ge p2, p0, :cond_36

    .line 605
    .line 606
    invoke-interface {p1, p2}, LJ9/a;->k(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 607
    .line 608
    .line 609
    move-result-object v1

    .line 610
    if-eqz v1, :cond_35

    .line 611
    .line 612
    iget-boolean v2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->shouldUpdateHeaderOnly:Z

    .line 613
    .line 614
    const-string v4, "-"

    .line 615
    .line 616
    const-string v5, "entity: "

    .line 617
    .line 618
    if-eqz v2, :cond_2d

    .line 619
    .line 620
    iget-object v2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->callbacks:Lo7/J;

    .line 621
    .line 622
    invoke-interface {v2}, Lo7/J;->lifecycleOwner()Landroidx/lifecycle/C;

    .line 623
    .line 624
    .line 625
    move-result-object v2

    .line 626
    new-instance v6, Lq7/e;

    .line 627
    .line 628
    invoke-direct {v6, v1}, Lq7/d;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 629
    .line 630
    .line 631
    iput-object v2, v6, Lc8/h;->l:Landroidx/lifecycle/C;

    .line 632
    .line 633
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getInstanceCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 634
    .line 635
    .line 636
    move-result v2

    .line 637
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v7

    .line 641
    new-instance v8, Ljava/lang/StringBuilder;

    .line 642
    .line 643
    invoke-direct {v8, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 644
    .line 645
    .line 646
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 647
    .line 648
    .line 649
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 650
    .line 651
    .line 652
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 653
    .line 654
    .line 655
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 656
    .line 657
    .line 658
    move-result-object v2

    .line 659
    invoke-virtual {v6, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 663
    .line 664
    .line 665
    move-result-object v2

    .line 666
    if-eqz v2, :cond_20

    .line 667
    .line 668
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    move-result-object v2

    .line 672
    if-eqz v2, :cond_20

    .line 673
    .line 674
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 675
    .line 676
    .line 677
    iput-object v2, v6, Lq7/d;->M:Ljava/lang/String;

    .line 678
    .line 679
    :cond_20
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 680
    .line 681
    .line 682
    move-result-object v2

    .line 683
    if-eqz v2, :cond_21

    .line 684
    .line 685
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v2

    .line 689
    if-eqz v2, :cond_21

    .line 690
    .line 691
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 692
    .line 693
    .line 694
    iput-object v2, v6, Lq7/d;->Q:Ljava/lang/String;

    .line 695
    .line 696
    :cond_21
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    if-eqz v2, :cond_22

    .line 701
    .line 702
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getContentRating()Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object v2

    .line 706
    goto :goto_13

    .line 707
    :cond_22
    move-object v2, p4

    .line 708
    :goto_13
    if-eqz v2, :cond_24

    .line 709
    .line 710
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 711
    .line 712
    .line 713
    move-result v2

    .line 714
    if-nez v2, :cond_23

    .line 715
    .line 716
    goto :goto_14

    .line 717
    :cond_23
    move v2, p3

    .line 718
    goto :goto_15

    .line 719
    :cond_24
    :goto_14
    move v2, v0

    .line 720
    :goto_15
    xor-int/2addr v2, v0

    .line 721
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 722
    .line 723
    .line 724
    iput-boolean v2, v6, Lq7/d;->V:Z

    .line 725
    .line 726
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 727
    .line 728
    .line 729
    move-result-object v2

    .line 730
    if-eqz v2, :cond_25

    .line 731
    .line 732
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isPlaying()Ljava/lang/Boolean;

    .line 733
    .line 734
    .line 735
    move-result-object v2

    .line 736
    if-eqz v2, :cond_25

    .line 737
    .line 738
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 739
    .line 740
    .line 741
    move-result v2

    .line 742
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 743
    .line 744
    .line 745
    iput-boolean v2, v6, Lq7/d;->U:Z

    .line 746
    .line 747
    :cond_25
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 748
    .line 749
    .line 750
    iput-boolean p3, v6, Lq7/d;->W:Z

    .line 751
    .line 752
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 753
    .line 754
    .line 755
    move-result v2

    .line 756
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 757
    .line 758
    .line 759
    iput-boolean v2, v6, Lq7/d;->Y:Z

    .line 760
    .line 761
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 762
    .line 763
    .line 764
    move-result-object v2

    .line 765
    if-eqz v2, :cond_26

    .line 766
    .line 767
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getDurationInMillis()Ljava/lang/Long;

    .line 768
    .line 769
    .line 770
    move-result-object v2

    .line 771
    if-eqz v2, :cond_26

    .line 772
    .line 773
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 774
    .line 775
    .line 776
    move-result-wide v4

    .line 777
    invoke-static {v4, v5}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->d(J)Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v2

    .line 781
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 782
    .line 783
    .line 784
    iput-object v2, v6, Lq7/d;->T:Ljava/lang/String;

    .line 785
    .line 786
    :cond_26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 787
    .line 788
    .line 789
    move-result v2

    .line 790
    const/16 v4, 0x64

    .line 791
    .line 792
    if-eqz v2, :cond_2b

    .line 793
    .line 794
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 795
    .line 796
    .line 797
    move-result-object v2

    .line 798
    if-eqz v2, :cond_2c

    .line 799
    .line 800
    iget-object v2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->playlistPresenter:Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 801
    .line 802
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 803
    .line 804
    .line 805
    move-result-object v5

    .line 806
    if-eqz v5, :cond_27

    .line 807
    .line 808
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 809
    .line 810
    .line 811
    move-result v5

    .line 812
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 813
    .line 814
    .line 815
    move-result-object v5

    .line 816
    goto :goto_16

    .line 817
    :cond_27
    move-object v5, p4

    .line 818
    :goto_16
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 819
    .line 820
    .line 821
    move-result-object v1

    .line 822
    if-eqz v1, :cond_28

    .line 823
    .line 824
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 825
    .line 826
    .line 827
    move-result v1

    .line 828
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 829
    .line 830
    .line 831
    move-result-object v1

    .line 832
    goto :goto_17

    .line 833
    :cond_28
    move-object v1, p4

    .line 834
    :goto_17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 835
    .line 836
    .line 837
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 841
    .line 842
    .line 843
    move-result v2

    .line 844
    if-eqz v2, :cond_2a

    .line 845
    .line 846
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 847
    .line 848
    .line 849
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 850
    .line 851
    .line 852
    move-result v1

    .line 853
    if-eqz v1, :cond_29

    .line 854
    .line 855
    goto :goto_18

    .line 856
    :cond_29
    move v4, v0

    .line 857
    goto :goto_18

    .line 858
    :cond_2a
    move v4, p3

    .line 859
    :goto_18
    invoke-virtual {v6, v4}, Lq7/e;->R(I)Lq7/e;

    .line 860
    .line 861
    .line 862
    goto :goto_19

    .line 863
    :cond_2b
    invoke-virtual {v6, v4}, Lq7/e;->R(I)Lq7/e;

    .line 864
    .line 865
    .line 866
    :cond_2c
    :goto_19
    invoke-virtual {v3, v6}, Lcom/airbnb/epoxy/r;->add(Lcom/airbnb/epoxy/w;)V

    .line 867
    .line 868
    .line 869
    goto/16 :goto_1e

    .line 870
    .line 871
    :cond_2d
    iget-boolean v2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->newPlaylistLook:Z

    .line 872
    .line 873
    if-nez v2, :cond_35

    .line 874
    .line 875
    iget-object v2, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->callbacks:Lo7/J;

    .line 876
    .line 877
    invoke-interface {v2}, Lo7/J;->lifecycleOwner()Landroidx/lifecycle/C;

    .line 878
    .line 879
    .line 880
    move-result-object v2

    .line 881
    new-instance v6, Lq7/g;

    .line 882
    .line 883
    invoke-direct {v6, v1}, Lq7/f;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 884
    .line 885
    .line 886
    iput-object v2, v6, Lc8/h;->l:Landroidx/lifecycle/C;

    .line 887
    .line 888
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getInstanceCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 889
    .line 890
    .line 891
    move-result v2

    .line 892
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v7

    .line 896
    new-instance v8, Ljava/lang/StringBuilder;

    .line 897
    .line 898
    invoke-direct {v8, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 899
    .line 900
    .line 901
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 902
    .line 903
    .line 904
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 905
    .line 906
    .line 907
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 908
    .line 909
    .line 910
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 911
    .line 912
    .line 913
    move-result-object v2

    .line 914
    invoke-virtual {v6, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 918
    .line 919
    .line 920
    move-result-object v2

    .line 921
    const-string v4, ""

    .line 922
    .line 923
    if-eqz v2, :cond_2e

    .line 924
    .line 925
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 926
    .line 927
    .line 928
    move-result-object v2

    .line 929
    if-nez v2, :cond_2f

    .line 930
    .line 931
    :cond_2e
    move-object v2, v4

    .line 932
    :cond_2f
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 933
    .line 934
    .line 935
    iput-object v2, v6, Lq7/f;->y:Ljava/lang/String;

    .line 936
    .line 937
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 938
    .line 939
    .line 940
    move-result-object v2

    .line 941
    if-eqz v2, :cond_31

    .line 942
    .line 943
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 944
    .line 945
    .line 946
    move-result-object v2

    .line 947
    if-nez v2, :cond_30

    .line 948
    .line 949
    goto :goto_1a

    .line 950
    :cond_30
    move-object v4, v2

    .line 951
    :cond_31
    :goto_1a
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 952
    .line 953
    .line 954
    iput-object v4, v6, Lq7/f;->H:Ljava/lang/String;

    .line 955
    .line 956
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 957
    .line 958
    .line 959
    move-result-object v1

    .line 960
    if-eqz v1, :cond_32

    .line 961
    .line 962
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getContentRating()Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v1

    .line 966
    goto :goto_1b

    .line 967
    :cond_32
    move-object v1, p4

    .line 968
    :goto_1b
    if-eqz v1, :cond_34

    .line 969
    .line 970
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 971
    .line 972
    .line 973
    move-result v1

    .line 974
    if-nez v1, :cond_33

    .line 975
    .line 976
    goto :goto_1c

    .line 977
    :cond_33
    move v1, p3

    .line 978
    goto :goto_1d

    .line 979
    :cond_34
    :goto_1c
    move v1, v0

    .line 980
    :goto_1d
    xor-int/2addr v1, v0

    .line 981
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 982
    .line 983
    .line 984
    iput-boolean v1, v6, Lq7/f;->L:Z

    .line 985
    .line 986
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 987
    .line 988
    .line 989
    iput p2, v6, Lq7/f;->M:I

    .line 990
    .line 991
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSelectedItems()Ljava/util/Set;

    .line 992
    .line 993
    .line 994
    move-result-object v1

    .line 995
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 996
    .line 997
    .line 998
    move-result-object v2

    .line 999
    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1000
    .line 1001
    .line 1002
    move-result v1

    .line 1003
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1004
    .line 1005
    .line 1006
    iput-boolean v1, v6, Lq7/f;->Q:Z

    .line 1007
    .line 1008
    new-instance v1, Lo7/I;

    .line 1009
    .line 1010
    invoke-direct {v1, v3, p2}, Lo7/I;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;I)V

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 1014
    .line 1015
    .line 1016
    iput-object v1, v6, Lq7/g;->U:Lo7/I;

    .line 1017
    .line 1018
    invoke-interface {v3, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 1019
    .line 1020
    .line 1021
    :cond_35
    :goto_1e
    add-int/2addr p2, v0

    .line 1022
    goto/16 :goto_12

    .line 1023
    .line 1024
    :cond_36
    iget-boolean p0, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->shouldUpdateHeaderOnly:Z

    .line 1025
    .line 1026
    if-nez p0, :cond_37

    .line 1027
    .line 1028
    iget-boolean p0, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->newPlaylistLook:Z

    .line 1029
    .line 1030
    if-nez p0, :cond_37

    .line 1031
    .line 1032
    new-instance p0, Lcom/apple/android/music/D0;

    .line 1033
    .line 1034
    invoke-direct {p0}, Lcom/apple/android/music/D0;-><init>()V

    .line 1035
    .line 1036
    .line 1037
    const-string p1, "add_music"

    .line 1038
    .line 1039
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 1040
    .line 1041
    .line 1042
    iget-object p1, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 1043
    .line 1044
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1045
    .line 1046
    .line 1047
    move-result-object p1

    .line 1048
    const p2, 0x7f1407f4

    .line 1049
    .line 1050
    .line 1051
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 1052
    .line 1053
    .line 1054
    move-result-object p1

    .line 1055
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1056
    .line 1057
    .line 1058
    iput-object p1, p0, Lcom/apple/android/music/D0;->k:Ljava/lang/String;

    .line 1059
    .line 1060
    new-instance p1, LFd/b;

    .line 1061
    .line 1062
    const/16 p2, 0x9

    .line 1063
    .line 1064
    invoke-direct {p1, v3, p2}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 1065
    .line 1066
    .line 1067
    invoke-virtual {p0}, Lcom/airbnb/epoxy/w;->t()V

    .line 1068
    .line 1069
    .line 1070
    new-instance p2, Lcom/airbnb/epoxy/q0;

    .line 1071
    .line 1072
    invoke-direct {p2, p1}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 1073
    .line 1074
    .line 1075
    iput-object p2, p0, Lcom/apple/android/music/D0;->l:Lcom/airbnb/epoxy/q0;

    .line 1076
    .line 1077
    invoke-interface {v3, p0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 1078
    .line 1079
    .line 1080
    :cond_37
    iget-object p0, v3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->mDuplicateIds:Ljava/util/Map;

    .line 1081
    .line 1082
    invoke-interface {p0}, Ljava/util/Map;->clear()V

    .line 1083
    .line 1084
    .line 1085
    return-void
.end method

.method private static final buildModelsNewPlaylist$lambda$10$lambda$7(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/E0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 3

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/sa;

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    check-cast p1, Lq8/sa;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p1, p3

    .line 12
    :goto_0
    if-eqz p1, :cond_5

    .line 13
    .line 14
    iget-object p2, p1, Lq8/sa;->Y:Lcom/apple/android/music/common/views/CustomEditText;

    .line 15
    .line 16
    const-string v0, "collectionHeaderTitle"

    .line 17
    .line 18
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2}, Lq/k;->getText()Landroid/text/Editable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x3

    .line 26
    const/4 v2, 0x1

    .line 27
    iget-object p1, p1, Lq8/sa;->X:Lcom/apple/android/music/common/views/CustomEditText;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isPlaylistCollaborator:Z

    .line 39
    .line 40
    if-nez v0, :cond_5

    .line 41
    .line 42
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->titleEditListenerJob:LNj/r0;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-ne v0, v2, :cond_2

    .line 51
    .line 52
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->titleEditListenerJob:LNj/r0;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-interface {v0, p3}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 60
    .line 61
    invoke-static {v0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$i;

    .line 66
    .line 67
    invoke-direct {v2, p0, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$i;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v0, p3, p3, v2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->titleEditListenerJob:LNj/r0;

    .line 75
    .line 76
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 77
    .line 78
    .line 79
    new-instance p3, Lcom/apple/android/music/search/fragments/viewpager/m;

    .line 80
    .line 81
    const/4 v0, 0x1

    .line 82
    invoke-direct {p3, p0, v0}, Lcom/apple/android/music/search/fragments/viewpager/m;-><init>(Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 86
    .line 87
    .line 88
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->descTextWatcher:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;

    .line 89
    .line 90
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->descTextWatcher:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;

    .line 94
    .line 95
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->titleEditListenerJob:LNj/r0;

    .line 100
    .line 101
    if-eqz v0, :cond_4

    .line 102
    .line 103
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-ne v0, v2, :cond_4

    .line 108
    .line 109
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->titleEditListenerJob:LNj/r0;

    .line 110
    .line 111
    if-eqz v0, :cond_4

    .line 112
    .line 113
    invoke-interface {v0, p3}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 114
    .line 115
    .line 116
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 117
    .line 118
    invoke-static {v0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$h;

    .line 123
    .line 124
    invoke-direct {v2, p0, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$h;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)V

    .line 125
    .line 126
    .line 127
    invoke-static {v0, p3, p3, v2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->titleEditListenerJob:LNj/r0;

    .line 132
    .line 133
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 134
    .line 135
    .line 136
    new-instance p3, Lo7/H;

    .line 137
    .line 138
    invoke-direct {p3, p0}, Lo7/H;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 142
    .line 143
    .line 144
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->callbacks:Lo7/J;

    .line 145
    .line 146
    invoke-interface {p3, p2}, Lo7/J;->openKeyboardForTitle(Landroid/view/View;)V

    .line 147
    .line 148
    .line 149
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->descTextWatcher:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;

    .line 150
    .line 151
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 152
    .line 153
    .line 154
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->descTextWatcher:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;

    .line 155
    .line 156
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 157
    .line 158
    .line 159
    :cond_5
    return-void
.end method

.method private static final buildModelsNewPlaylist$lambda$10$lambda$7$lambda$6$lambda$4(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;Z)V
    .locals 0

    .line 1
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isEditTextFocused:Z

    .line 2
    .line 3
    return-void
.end method

.method private static final buildModelsNewPlaylist$lambda$10$lambda$7$lambda$6$lambda$5(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;Z)V
    .locals 0

    .line 1
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isEditTextFocused:Z

    .line 2
    .line 3
    return-void
.end method

.method private static final buildModelsNewPlaylist$lambda$10$lambda$9(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/E0;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/sa;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    check-cast p1, Lq8/sa;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p1, v0

    .line 12
    :goto_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object p2, p1, Lq8/sa;->Y:Lcom/apple/android/music/common/views/CustomEditText;

    .line 15
    .line 16
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->descTextWatcher:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$k;

    .line 20
    .line 21
    iget-object p1, p1, Lq8/sa;->X:Lcom/apple/android/music/common/views/CustomEditText;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->titleEditListenerJob:LNj/r0;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-interface {p1}, LNj/r0;->isActive()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 p2, 0x1

    .line 35
    if-ne p1, p2, :cond_1

    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->titleEditListenerJob:LNj/r0;

    .line 38
    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    invoke-interface {p0, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method private static final buildModelsNewPlaylist$lambda$14$lambda$13(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p2, p1

    .line 8
    :goto_0
    instance-of p3, p2, Lq8/Pd;

    .line 9
    .line 10
    if-eqz p3, :cond_1

    .line 11
    .line 12
    move-object p1, p2

    .line 13
    check-cast p1, Lq8/Pd;

    .line 14
    .line 15
    :cond_1
    if-eqz p1, :cond_2

    .line 16
    .line 17
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 18
    .line 19
    const p3, 0x7f0603f2

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p3}, Landroid/content/Context;->getColor(I)I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    iget-object p3, p1, Lq8/Pd;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 32
    .line 33
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    const v0, 0x7f0700bf

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 45
    .line 46
    invoke-static {p2, v0}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 51
    .line 52
    .line 53
    new-instance p2, Lo7/F;

    .line 54
    .line 55
    invoke-direct {p2, p1, p0}, Lo7/F;-><init>(Lq8/Pd;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p1, Lq8/Pd;->Z:Landroidx/appcompat/widget/SwitchCompat;

    .line 59
    .line 60
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method private static final buildModelsNewPlaylist$lambda$14$lambda$13$lambda$12$lambda$11(Lq8/Pd;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object p0, p0, Lq8/Pd;->Z:Landroidx/appcompat/widget/SwitchCompat;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    iget-object p2, p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->callbacks:Lo7/J;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-interface {p2, v0}, Lo7/J;->setUserChangedPlaylistVisibility(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-interface {p2, p0}, LJ9/a;->makePlaylistVisible(Z)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 21
    .line 22
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->TOGGLE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    const-string p0, "discoveryOn"

    .line 27
    .line 28
    :goto_0
    move-object v3, p0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const-string p0, "discoveryOff"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 34
    .line 35
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v5, 0x0

    .line 40
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private static final buildModelsNewPlaylist$lambda$22$lambda$21(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;ILq7/g;Lq7/f$a;I)V
    .locals 0

    .line 1
    iget-object p2, p3, Lq7/f$a;->f:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    new-instance p3, Lo7/G;

    .line 6
    .line 7
    invoke-direct {p3, p0, p1}, Lo7/G;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p3}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const-string p0, "checkBox"

    .line 15
    .line 16
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    throw p0
.end method

.method private static final buildModelsNewPlaylist$lambda$22$lambda$21$lambda$20(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->callbacks:Lo7/J;

    .line 7
    .line 8
    invoke-interface {p0, p1, p3}, Lo7/J;->editPlaylistSelectItem(IZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private static final buildModelsNewPlaylist$lambda$24$lambda$23(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/D0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->callbacks:Lo7/J;

    .line 2
    .line 3
    invoke-interface {p0}, Lo7/J;->startAddMusicMode()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist$lambda$10$lambda$7$lambda$6$lambda$4(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final createTabLayout(Lcom/google/android/material/tabs/TabLayout;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isPlaylistCollaborator:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Landroidx/viewpager2/widget/b;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f0700e6

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, v1}, Landroidx/viewpager2/widget/b;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->coverViewPager:Landroidx/viewpager2/widget/ViewPager2;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroidx/viewpager2/widget/ViewPager2;->setPageTransformer(Landroidx/viewpager2/widget/ViewPager2$i;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->artworkTabLayoutMediator:Lcom/google/android/material/tabs/c;

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->coverViewPager:Landroidx/viewpager2/widget/ViewPager2;

    .line 35
    .line 36
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter"

    .line 44
    .line 45
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 49
    .line 50
    iget-object v0, v0, Landroidx/recyclerview/widget/v;->d:Landroidx/recyclerview/widget/e;

    .line 51
    .line 52
    iget-object v0, v0, Landroidx/recyclerview/widget/e;->f:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    const/4 v1, 0x1

    .line 59
    if-le v0, v1, :cond_1

    .line 60
    .line 61
    new-instance v0, Lcom/google/android/material/tabs/c;

    .line 62
    .line 63
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->coverViewPager:Landroidx/viewpager2/widget/ViewPager2;

    .line 64
    .line 65
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance v3, LJ4/I0;

    .line 69
    .line 70
    invoke-direct {v3, p0}, LJ4/I0;-><init>(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v0, p1, v2, v1, v3}, Lcom/google/android/material/tabs/c;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;ZLcom/google/android/material/tabs/c$b;)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->artworkTabLayoutMediator:Lcom/google/android/material/tabs/c;

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/google/android/material/tabs/c;->a()V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
.end method

.method private static final createTabLayout$lambda$25(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/google/android/material/tabs/TabLayout$g;I)V
    .locals 2

    .line 1
    const-string v0, "tab"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p1, Lcom/google/android/material/tabs/TabLayout$g;->g:Lcom/google/android/material/tabs/TabLayout$i;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 11
    .line 12
    const v1, 0x7f0803c2

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p2, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p2, p1, Lcom/google/android/material/tabs/TabLayout$g;->g:Lcom/google/android/material/tabs/TabLayout$i;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 26
    .line 27
    const v1, 0x7f080850

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p2, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    iget-object p1, p1, Lcom/google/android/material/tabs/TabLayout$g;->g:Lcom/google/android/material/tabs/TabLayout$i;

    .line 38
    .line 39
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const v0, 0x7f0705a4

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->ctx:Landroid/content/Context;

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    const/4 v0, 0x0

    .line 63
    invoke-virtual {p1, p2, v0, p0, v0}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public static synthetic d(Lq8/Pd;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist$lambda$14$lambda$13$lambda$12$lambda$11(Lq8/Pd;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist$lambda$10$lambda$7$lambda$6$lambda$5(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/google/android/material/tabs/TabLayout$g;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->createTabLayout$lambda$25(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/google/android/material/tabs/TabLayout$g;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/E0;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist$lambda$10$lambda$9(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/E0;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic getCoverArtworkBitmap$default(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getCoverArtworkBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final getInstanceCount(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->mDuplicateIds:Ljava/util/Map;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :cond_0
    check-cast v0, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->mDuplicateIds:Ljava/util/Map;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    return v0
.end method

.method private final getRecipeForPosition(Ln7/a$a;Ljava/util/List;)Lcom/apple/android/music/model/CoverArtworkRecipe;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln7/a$a;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/model/CoverArtworkRecipe;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 2
    .line 3
    iget p0, p1, Ln7/a$a;->b:I

    .line 4
    .line 5
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Lcom/apple/android/music/model/ColorInfo;

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    invoke-interface {p2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Ljava/lang/String;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-static {v1, p0}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v1, v4}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    const/4 v5, 0x2

    .line 34
    invoke-interface {p2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    check-cast v5, Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v1, v5}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    const/4 v6, 0x3

    .line 45
    invoke-interface {p2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p2, Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {v1, p2}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-direct {v3, p0, v4, v5, p2}, Lcom/apple/android/music/model/ColorInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p1, Ln7/a$a;->d:Ljava/lang/Integer;

    .line 59
    .line 60
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    const p1, 0xffffff

    .line 68
    .line 69
    .line 70
    and-int/2addr p0, p1

    .line 71
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-static {p0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    const-string p1, "#%06X"

    .line 84
    .line 85
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-static {v1, p0}, LGj/B;->m0(ILjava/lang/String;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    const/4 v5, 0x1

    .line 94
    const/4 v6, 0x0

    .line 95
    const/4 v1, 0x0

    .line 96
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/model/CoverArtworkRecipe;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 97
    .line 98
    .line 99
    return-object v0
.end method

.method public static synthetic h(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;ILandroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist$lambda$22$lambda$21$lambda$20(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;ILandroid/widget/CompoundButton;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist$lambda$14$lambda$13(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/k1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/E0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist$lambda$10$lambda$7(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/E0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final registerTitleChangesListener(Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/views/CustomEditText;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lo7/N;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 4
    .line 5
    invoke-static {v1}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, Lo7/N;-><init>(Lu3/a;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "editText"

    .line 13
    .line 14
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x7

    .line 20
    invoke-static {v1, v1, v2, v3}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iput-object v1, v0, Lo7/N;->c:LQj/o0;

    .line 25
    .line 26
    new-instance v1, Lo7/L;

    .line 27
    .line 28
    invoke-direct {v1, v0}, Lo7/L;-><init>(Lo7/N;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, v0, Lo7/N;->c:LQj/o0;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v0, v2

    .line 44
    :goto_0
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->o(LQj/g;)LQj/g;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;

    .line 53
    .line 54
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$n;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/common/views/CustomEditText;Lkotlin/coroutines/Continuation;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v0, v1, p2}, Lcom/apple/android/music/library3/Q0;->k(LQj/g;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 62
    .line 63
    if-ne p0, p1, :cond_1

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0

    .line 69
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/Set;

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModels(Ljava/util/Set;Ljava/lang/String;)V

    return-void
.end method

.method public buildModels(Ljava/util/Set;Ljava/lang/String;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistSession()LJ9/a;

    move-result-object v0

    if-eqz v0, :cond_1d

    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->setSession(LJ9/a;)V

    if-nez p1, :cond_0

    .line 4
    sget-object p1, Lbi/z;->a:Lbi/z;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->setSelectedItems(Ljava/util/Set;)V

    .line 5
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getExistingPlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p1

    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    goto :goto_0

    :cond_1
    move-object p1, v1

    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Playlist;->isCollaborator()Z

    move-result p1

    goto :goto_1

    :cond_2
    move p1, v0

    :goto_1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->isPlaylistCollaborator:Z

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    move-result-object p1

    invoke-interface {p1}, LJ9/a;->numOfItems()I

    move-result p1

    const/4 v2, 0x1

    if-nez p1, :cond_4

    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    :cond_3
    move-object p1, v1

    :goto_2
    if-nez p1, :cond_4

    move p1, v2

    goto :goto_3

    :cond_4
    move p1, v0

    :goto_3
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->newPlaylistLook:Z

    .line 8
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->playlist:Lcom/apple/android/music/mediaapi/models/Playlist;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object p1

    goto :goto_4

    :cond_5
    move-object p1, v1

    :goto_4
    instance-of v3, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    if-eqz v3, :cond_6

    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    goto :goto_5

    :cond_6
    move-object p1, v1

    :goto_5
    if-eqz p1, :cond_7

    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    move-result v3

    goto :goto_6

    :cond_7
    move v3, v0

    :goto_6
    if-nez v3, :cond_a

    if-eqz p1, :cond_8

    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmartGenius()Z

    move-result v3

    goto :goto_7

    :cond_8
    move v3, v0

    :goto_7
    if-eqz v3, :cond_9

    goto :goto_8

    :cond_9
    move v3, v0

    goto :goto_9

    :cond_a
    :goto_8
    move v3, v2

    .line 11
    :goto_9
    iput-boolean v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->shouldUpdateHeaderOnly:Z

    .line 12
    invoke-static {}, Lja/T0;->i()Z

    move-result v3

    if-eqz v3, :cond_f

    if-eqz p1, :cond_b

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    move-result v3

    goto :goto_a

    :cond_b
    move v3, v0

    :goto_a
    if-nez v3, :cond_f

    if-eqz p1, :cond_c

    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmartGenius()Z

    move-result v3

    goto :goto_b

    :cond_c
    move v3, v0

    :goto_b
    if-nez v3, :cond_f

    if-eqz p1, :cond_d

    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isOwner()Z

    move-result p1

    if-nez p1, :cond_d

    move p1, v2

    goto :goto_c

    :cond_d
    move p1, v0

    :goto_c
    if-eqz p1, :cond_e

    goto :goto_d

    :cond_e
    move p1, v0

    goto :goto_e

    :cond_f
    :goto_d
    move p1, v2

    .line 16
    :goto_e
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->hidePublicSwitch:Z

    .line 17
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->hidePublicSwitch:Z

    if-eqz p1, :cond_10

    const/4 p1, 0x2

    .line 18
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->RV_POSITION_ADJUSTMENT:I

    .line 19
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    move-result-object p1

    invoke-interface {p1, v0}, LJ9/a;->k(I)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p1

    if-eqz p1, :cond_14

    .line 20
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_13

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v3

    if-nez v3, :cond_11

    goto :goto_f

    :cond_11
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    const-wide/16 v5, 0x0

    cmp-long v3, v3, v5

    if-nez v3, :cond_12

    goto :goto_10

    .line 21
    :cond_12
    :goto_f
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    goto :goto_11

    .line 22
    :cond_13
    :goto_10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v3

    .line 23
    :goto_11
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->firstItemId:Ljava/lang/String;

    invoke-static {v4, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_14

    .line 24
    invoke-static {p1}, Ln7/a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->colors:Ljava/util/List;

    .line 25
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->firstItemId:Ljava/lang/String;

    .line 26
    :cond_14
    sget-object p1, Ln7/a$d;->NONE:Ln7/a$d;

    .line 27
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistImageUrl()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_15

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_16

    :cond_15
    move v0, v2

    :cond_16
    if-nez v0, :cond_1b

    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistImageUrl()Ljava/lang/String;

    move-result-object v0

    const-string v2, "error url"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b

    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    move-result-object p1

    invoke-interface {p1}, LJ9/a;->v()Lcom/apple/android/music/model/CoverArtworkRecipe;

    move-result-object p1

    if-eqz p1, :cond_17

    invoke-virtual {p1}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getVersion()Ljava/lang/String;

    move-result-object p1

    goto :goto_12

    :cond_17
    move-object p1, v1

    .line 29
    :goto_12
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    if-eqz p1, :cond_1a

    .line 30
    const-string v0, "1.0"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1a

    .line 31
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getTempArtwork()Z

    move-result p1

    if-eqz p1, :cond_18

    .line 32
    sget-object p1, Ln7/a$d;->CUSTOM_ARTWORK:Ln7/a$d;

    goto :goto_13

    .line 33
    :cond_18
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    move-result-object p1

    invoke-interface {p1}, LJ9/a;->v()Lcom/apple/android/music/model/CoverArtworkRecipe;

    move-result-object p1

    if-eqz p1, :cond_19

    invoke-virtual {p1}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getId()Ljava/lang/Integer;

    move-result-object v1

    :cond_19
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->currentGeneratedArt:I

    .line 34
    sget-object p1, Ln7/a$d;->GENERATED_ARTWORK:Ln7/a$d;

    goto :goto_13

    .line 35
    :cond_1a
    sget-object p1, Ln7/a$d;->CUSTOM_ARTWORK:Ln7/a$d;

    goto :goto_13

    .line 36
    :cond_1b
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->getPlaylistImageUrls()[Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1c

    .line 37
    sget-object p1, Ln7/a$d;->FOUR_UP:Ln7/a$d;

    .line 38
    :cond_1c
    :goto_13
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    move-result-object v0

    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->colors:Ljava/util/List;

    invoke-direct {p0, v0, p2, v1, p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->buildModelsNewPlaylist(LJ9/a;Ljava/lang/String;Ljava/util/List;Ln7/a$d;)V

    :cond_1d
    return-void
.end method

.method public final cacheExpressionArtwork(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;->d:I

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
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;->d:I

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
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 37
    .line 38
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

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
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :try_start_1
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 54
    .line 55
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$j;->d:I

    .line 56
    .line 57
    invoke-virtual {p0, p1, p2, v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getCoverArtworkBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    if-ne p3, v1, :cond_3

    .line 62
    .line 63
    return-object v1

    .line 64
    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/String;

    .line 65
    .line 66
    if-eqz p3, :cond_5

    .line 67
    .line 68
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_4

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    sget-object p1, LJ6/f$a;->PLAYLIST_ARTWORK_URL:LJ6/f$a;

    .line 80
    .line 81
    invoke-interface {p0, p1, p3}, LJ9/a;->setPlaylistProperty(LJ6/f$a;Ljava/lang/String;)Lcom/apple/android/medialibrary/results/SVMediaError;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 82
    .line 83
    .line 84
    :catch_0
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0
.end method

.method public final cleanup()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->artworkTabLayoutMediator:Lcom/google/android/material/tabs/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/android/material/tabs/c;->b()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->artworkTabLayoutMediator:Lcom/google/android/material/tabs/c;

    .line 10
    .line 11
    return-void
.end method

.method public final getCoverArtworkBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p3}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final getHidePublicSwitch()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->hidePublicSwitch:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getNewPlaylistLook()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->newPlaylistLook:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getRV_POSITION_ADJUSTMENT()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->RV_POSITION_ADJUSTMENT:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSelectedItems()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->selectedItems:Ljava/util/Set;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "selectedItems"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getSession()LJ9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->session:LJ9/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "session"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getShouldUpdateHeaderOnly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->shouldUpdateHeaderOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onDetachedFromRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->mModelBuildLstnr:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$m;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final savePlaylistExpression(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->f:I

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
    iput v1, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->f:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_6

    .line 44
    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->c:Lfc/d;

    .line 54
    .line 55
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->b:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 58
    .line 59
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    move-object v6, p0

    .line 63
    move-object p0, v4

    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->coverViewPager:Landroidx/viewpager2/widget/ViewPager2;

    .line 70
    .line 71
    if-eqz p1, :cond_d

    .line 72
    .line 73
    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    instance-of v6, v2, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 81
    .line 82
    if-eqz v6, :cond_4

    .line 83
    .line 84
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    move-object v2, v5

    .line 88
    :goto_1
    if-eqz v2, :cond_d

    .line 89
    .line 90
    iget-object v6, v2, Landroidx/recyclerview/widget/v;->d:Landroidx/recyclerview/widget/e;

    .line 91
    .line 92
    iget-object v7, v6, Landroidx/recyclerview/widget/e;->f:Ljava/util/List;

    .line 93
    .line 94
    const-string v8, "getCurrentList(...)"

    .line 95
    .line 96
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    check-cast v7, Ljava/util/Collection;

    .line 100
    .line 101
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-nez v7, :cond_d

    .line 106
    .line 107
    iget-object v6, v6, Landroidx/recyclerview/widget/e;->f:Ljava/util/List;

    .line 108
    .line 109
    invoke-virtual {p1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v6

    .line 117
    check-cast v6, Ln7/a$a;

    .line 118
    .line 119
    iget v7, v6, Ln7/a$a;->b:I

    .line 120
    .line 121
    if-lt v7, v4, :cond_a

    .line 122
    .line 123
    iget-object v2, v2, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;->e:Ljava/util/List;

    .line 124
    .line 125
    invoke-direct {p0, v6, v2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getRecipeForPosition(Ln7/a$a;Ljava/util/List;)Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    iget-object v7, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 130
    .line 131
    invoke-virtual {v7, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->saveCoverRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    invoke-interface {v7, v2}, LJ9/a;->w(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 139
    .line 140
    .line 141
    iget-object v7, v6, Ln7/a$a;->a:Ljava/lang/String;

    .line 142
    .line 143
    if-nez v7, :cond_5

    .line 144
    .line 145
    const-string v7, ""

    .line 146
    .line 147
    :cond_5
    invoke-static {v7}, Lcom/apple/android/music/utils/i;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    invoke-virtual {v2}, Lcom/apple/android/music/model/CoverArtworkRecipe;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-static {v2}, Lcom/apple/android/music/utils/i;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    invoke-interface {v8}, LJ9/a;->playlistPersistentID()J

    .line 164
    .line 165
    .line 166
    move-result-wide v8

    .line 167
    new-instance v10, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    const-string v11, "artwork_converted_"

    .line 170
    .line 171
    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v10, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const-string v8, "_"

    .line 178
    .line 179
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const-string v7, ".png"

    .line 186
    .line 187
    invoke-static {v10, v8, v2, v7}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    iget-object v6, v6, Ln7/a$a;->h:Lp1/a;

    .line 192
    .line 193
    instance-of v7, v6, Lfc/d;

    .line 194
    .line 195
    if-eqz v7, :cond_6

    .line 196
    .line 197
    check-cast v6, Lfc/d;

    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_6
    move-object v6, v5

    .line 201
    :goto_2
    if-eqz v6, :cond_8

    .line 202
    .line 203
    iput-object p0, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 204
    .line 205
    iput-object v2, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->b:Ljava/lang/String;

    .line 206
    .line 207
    iput-object v6, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->c:Lfc/d;

    .line 208
    .line 209
    iput v4, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->f:I

    .line 210
    .line 211
    invoke-direct {p0, p1, v6, v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->awaitExpression9Bitmap(Landroidx/viewpager2/widget/ViewPager2;Lfc/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    if-ne p1, v1, :cond_7

    .line 216
    .line 217
    goto :goto_5

    .line 218
    :cond_7
    :goto_3
    check-cast p1, Landroid/graphics/Bitmap;

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_8
    move-object p1, v5

    .line 222
    :goto_4
    if-eqz v6, :cond_9

    .line 223
    .line 224
    if-eqz p1, :cond_d

    .line 225
    .line 226
    :cond_9
    iput-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 227
    .line 228
    iput-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->b:Ljava/lang/String;

    .line 229
    .line 230
    iput-object v5, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->c:Lfc/d;

    .line 231
    .line 232
    iput v3, v0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$o;->f:I

    .line 233
    .line 234
    invoke-virtual {p0, v2, p1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->cacheExpressionArtwork(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    if-ne p0, v1, :cond_d

    .line 239
    .line 240
    :goto_5
    return-object v1

    .line 241
    :cond_a
    if-nez v7, :cond_c

    .line 242
    .line 243
    iget-object p1, v6, Ln7/a$a;->i:Ljava/util/List;

    .line 244
    .line 245
    if-eqz p1, :cond_b

    .line 246
    .line 247
    new-instance v0, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 248
    .line 249
    const/4 v3, 0x0

    .line 250
    const/4 v4, 0x0

    .line 251
    const-string v1, "0.0"

    .line 252
    .line 253
    const/4 v2, 0x0

    .line 254
    const/16 v5, 0xc

    .line 255
    .line 256
    const/4 v6, 0x0

    .line 257
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/model/CoverArtworkRecipe;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getSession()LJ9/a;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    invoke-interface {p1, v0}, LJ9/a;->w(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 265
    .line 266
    .line 267
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 268
    .line 269
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->saveCoverRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 270
    .line 271
    .line 272
    goto :goto_6

    .line 273
    :cond_b
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->newPlaylistLook:Z

    .line 274
    .line 275
    if-eqz p1, :cond_d

    .line 276
    .line 277
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 278
    .line 279
    new-instance v0, Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 280
    .line 281
    const/4 v3, 0x0

    .line 282
    const/4 v4, 0x0

    .line 283
    const-string v1, "0.1"

    .line 284
    .line 285
    const/4 v2, 0x0

    .line 286
    const/16 v5, 0xc

    .line 287
    .line 288
    const/4 v6, 0x0

    .line 289
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/model/CoverArtworkRecipe;-><init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/apple/android/music/model/ColorInfo;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->saveCoverRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 293
    .line 294
    .line 295
    goto :goto_6

    .line 296
    :cond_c
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->viewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 297
    .line 298
    invoke-virtual {p0, v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->saveCoverRecipe(Lcom/apple/android/music/model/CoverArtworkRecipe;)V

    .line 299
    .line 300
    .line 301
    :cond_d
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 302
    .line 303
    return-object p0
.end method

.method public final setHidePublicSwitch(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->hidePublicSwitch:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setNewPlaylistLook(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->newPlaylistLook:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setRV_POSITION_ADJUSTMENT(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->RV_POSITION_ADJUSTMENT:I

    .line 2
    .line 3
    return-void
.end method

.method public final setSelectedItems(Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->selectedItems:Ljava/util/Set;

    .line 7
    .line 8
    return-void
.end method

.method public final setSession(LJ9/a;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->session:LJ9/a;

    .line 7
    .line 8
    return-void
.end method

.method public final setShouldUpdateHeaderOnly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->shouldUpdateHeaderOnly:Z

    .line 2
    .line 3
    return-void
.end method
