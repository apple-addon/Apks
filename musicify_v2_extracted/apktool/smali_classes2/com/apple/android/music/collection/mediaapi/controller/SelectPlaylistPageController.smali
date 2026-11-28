.class public final Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;
.super Lcom/airbnb/epoxy/Typed4EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$a;,
        Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed4EpoxyController<",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;",
        "Lcom/apple/android/medialibrary/results/l;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "Ljava/util/Set<",
        "+",
        "Ljava/lang/Long;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 *24\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0001:\u0002+,B\'\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJI\u0010!\u001a\u00020\u00142\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0014\u00a2\u0006\u0004\u0008!\u0010\"R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010$R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010&R\u0014\u0010(\u001a\u00020\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)\u00a8\u0006-"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;",
        "Lcom/airbnb/epoxy/Typed4EpoxyController;",
        "",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "Lcom/apple/android/medialibrary/results/l;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "",
        "",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;",
        "mViewModel",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;",
        "viewCallback",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;)V",
        "",
        "sectionTitle",
        "",
        "buildSectionHeader",
        "(Ljava/lang/String;)V",
        "playlist",
        "sectionName",
        "",
        "playlistAlreadyContainsItem",
        "buildPlaylist",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V",
        "suggestedPlaylists",
        "allUserPlaylists",
        "searchResults",
        "redundantPlaylistPids",
        "buildModels",
        "(Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Ljava/util/Set;)V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;",
        "Landroidx/lifecycle/C;",
        "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;",
        "Lq8/W2;",
        "bindingComp",
        "Lq8/W2;",
        "Companion",
        "a",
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

.field private static final ALL_PLAYLISTS_SECTION_NAME:Ljava/lang/String; = "All Playlists"

.field public static final Companion:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$a;

.field private static final NEW_PLAYLIST_MODEL_ID:Ljava/lang/String; = "new playlist"

.field private static final NEW_PLAYLIST_TARGET_ID:Ljava/lang/String; = "newPlaylist"

.field private static final RECENTS_SECTION_NAME:Ljava/lang/String; = "Recents"

.field private static final SEARCH_SECTION_NAME:Ljava/lang/String; = "Search"

.field private static final TAG:Ljava/lang/String; = "PlaylistPageController"


# instance fields
.field private final bindingComp:Lq8/W2;

.field private final mCtx:Landroid/content/Context;

.field private final mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

.field private final viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;

.field private final viewLifecycleOwner:Landroidx/lifecycle/C;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->Companion:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;)V
    .locals 2

    .line 1
    const-string v0, "mCtx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mViewModel"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "viewLifecycleOwner"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "viewCallback"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/airbnb/epoxy/r;->defaultModelBuildingHandler:Landroid/os/Handler;

    .line 22
    .line 23
    invoke-static {}, Lcom/airbnb/epoxy/q;->a()Landroid/os/Handler;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {p0, v0, v1}, Lcom/airbnb/epoxy/Typed4EpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->mCtx:Landroid/content/Context;

    .line 31
    .line 32
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 33
    .line 34
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 35
    .line 36
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;

    .line 37
    .line 38
    new-instance p1, Lq8/W2;

    .line 39
    .line 40
    invoke-direct {p1}, Lq8/W2;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->bindingComp:Lq8/W2;

    .line 44
    .line 45
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/Z0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildPlaylist$lambda$14$lambda$13(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/Z0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getMCtx$p(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->mCtx:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getViewCallback$p(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/o0;Lcom/apple/android/music/o0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildModels$lambda$5$lambda$4(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/n0;Lcom/apple/android/music/o0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/n0;Lcom/apple/android/music/o0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 3
    .line 4
    iget-object p3, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p3, p2

    .line 8
    :goto_0
    instance-of p4, p3, Lq8/b8;

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    move-object p2, p3

    .line 13
    check-cast p2, Lq8/b8;

    .line 14
    .line 15
    :cond_1
    if-eqz p2, :cond_2

    .line 16
    .line 17
    iget-object p3, p2, Lq8/b8;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 18
    .line 19
    const/4 p4, 0x1

    .line 20
    invoke-virtual {p3, p4}, Landroid/view/View;->setClipToOutline(Z)V

    .line 21
    .line 22
    .line 23
    new-instance p3, Lo7/s0;

    .line 24
    .line 25
    invoke-direct {p3, p0, p1}, Lo7/s0;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/n0;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p2, Lq8/b8;->X:Landroid/widget/LinearLayout;

    .line 29
    .line 30
    invoke-virtual {p0, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/n0;Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->viewCallback:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;

    .line 2
    .line 3
    invoke-interface {p1}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;->v()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->mViewModel:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getItemToAddToPlaylist()Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->mCtx:Landroid/content/Context;

    .line 15
    .line 16
    sget-object p2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    const-string v1, "newPlaylist"

    .line 20
    .line 21
    invoke-static {p0, p1, v1, p2, v0}, Lcom/apple/android/music/metrics/b;->G(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private final buildPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V
    .locals 6

    .line 1
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    new-instance v1, Lcom/apple/android/music/Z0;

    .line 20
    .line 21
    invoke-direct {v1}, Lcom/apple/android/music/Z0;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    new-instance v3, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v4, ":"

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 56
    .line 57
    .line 58
    iput-object v2, v1, Lcom/apple/android/music/Z0;->x:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 69
    .line 70
    .line 71
    iput-object v2, v1, Lcom/apple/android/music/Z0;->M:Ljava/lang/Integer;

    .line 72
    .line 73
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 74
    .line 75
    .line 76
    iput-object v0, v1, Lcom/apple/android/music/Z0;->l:Landroidx/lifecycle/MutableLiveData;

    .line 77
    .line 78
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->bindingComp:Lq8/W2;

    .line 79
    .line 80
    const/4 v3, 0x0

    .line 81
    const/4 v4, 0x0

    .line 82
    invoke-virtual {p1, v3, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v2, v5}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 95
    .line 96
    .line 97
    iput-object v2, v1, Lcom/apple/android/music/Z0;->y:Ljava/lang/Integer;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 104
    .line 105
    .line 106
    iput-object v2, v1, Lcom/apple/android/music/Z0;->H:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    const/4 v5, 0x1

    .line 113
    if-eqz v2, :cond_1

    .line 114
    .line 115
    move v2, v5

    .line 116
    goto :goto_0

    .line 117
    :cond_1
    move v2, v4

    .line 118
    :goto_0
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 119
    .line 120
    .line 121
    iput-boolean v2, v1, Lcom/apple/android/music/Z0;->L:Z

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 128
    .line 129
    .line 130
    iput-object v2, v1, Lcom/apple/android/music/Z0;->Q:Ljava/lang/String;

    .line 131
    .line 132
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 137
    .line 138
    .line 139
    iput-boolean v2, v1, Lcom/apple/android/music/Z0;->W:Z

    .line 140
    .line 141
    if-eqz p3, :cond_2

    .line 142
    .line 143
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->mCtx:Landroid/content/Context;

    .line 144
    .line 145
    const v2, 0x7f14090e

    .line 146
    .line 147
    .line 148
    invoke-virtual {p3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p3

    .line 152
    goto :goto_1

    .line 153
    :cond_2
    move-object p3, v3

    .line 154
    :goto_1
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 155
    .line 156
    .line 157
    iput-object p3, v1, Lcom/apple/android/music/Z0;->T:Ljava/lang/String;

    .line 158
    .line 159
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    .line 160
    .line 161
    .line 162
    move-result p3

    .line 163
    if-eqz p3, :cond_4

    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 166
    .line 167
    .line 168
    move-result-object p3

    .line 169
    instance-of v2, p3, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 170
    .line 171
    if-eqz v2, :cond_3

    .line 172
    .line 173
    move-object v3, p3

    .line 174
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 175
    .line 176
    :cond_3
    if-eqz v3, :cond_4

    .line 177
    .line 178
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isCollaborative()Z

    .line 179
    .line 180
    .line 181
    move-result p3

    .line 182
    if-ne p3, v5, :cond_4

    .line 183
    .line 184
    move v4, v5

    .line 185
    :cond_4
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 186
    .line 187
    .line 188
    move-result-object p3

    .line 189
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 190
    .line 191
    .line 192
    iput-object p3, v1, Lcom/apple/android/music/Z0;->V:Ljava/lang/Boolean;

    .line 193
    .line 194
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$c;

    .line 195
    .line 196
    invoke-direct {p3, p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$c;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 200
    .line 201
    .line 202
    new-instance p2, Lcom/airbnb/epoxy/q0;

    .line 203
    .line 204
    invoke-direct {p2, p3}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 205
    .line 206
    .line 207
    iput-object p2, v1, Lcom/apple/android/music/Z0;->U:Lcom/airbnb/epoxy/q0;

    .line 208
    .line 209
    new-instance p2, Lo7/t0;

    .line 210
    .line 211
    invoke-direct {p2, p1, p0, v0}, Lo7/t0;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Landroidx/lifecycle/MutableLiveData;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 215
    .line 216
    .line 217
    iput-object p2, v1, Lcom/apple/android/music/Z0;->k:Lo7/t0;

    .line 218
    .line 219
    invoke-interface {p0, v1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 220
    .line 221
    .line 222
    return-void
.end method

.method public static synthetic buildPlaylist$default(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ZILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final buildPlaylist$lambda$14$lambda$13(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/Z0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 6

    .line 1
    const/4 p3, 0x0

    .line 2
    if-eqz p4, :cond_0

    .line 3
    .line 4
    iget-object p4, p4, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p4, p3

    .line 8
    :goto_0
    instance-of p5, p4, Lq8/sc;

    .line 9
    .line 10
    if-eqz p5, :cond_1

    .line 11
    .line 12
    check-cast p4, Lq8/sc;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p4, p3

    .line 16
    :goto_1
    if-eqz p4, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object p5

    .line 22
    if-eqz p5, :cond_2

    .line 23
    .line 24
    iget-object p1, p1, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 25
    .line 26
    invoke-virtual {p4, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    invoke-virtual {p0, p3, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    new-instance v0, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 37
    .line 38
    const/4 v5, 0x0

    .line 39
    const/4 v3, 0x0

    .line 40
    const/4 v4, 0x4

    .line 41
    move-object v2, p2

    .line 42
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    return-void
.end method

.method private final buildSectionHeader(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/F0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/F0;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v2, "extra:header:"

    .line 9
    .line 10
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Landroid/text/SpannableString;

    .line 24
    .line 25
    invoke-direct {v1, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/apple/android/music/F0;->O(Landroid/text/SpannableString;)Lcom/apple/android/music/F0;

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    invoke-virtual {v0, p1}, Lcom/apple/android/music/F0;->N(Z)Lcom/apple/android/music/F0;

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->mCtx:Landroid/content/Context;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const v1, 0x7f070527

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 53
    .line 54
    .line 55
    iput-object p1, v0, Lcom/apple/android/music/F0;->M:Ljava/lang/Float;

    .line 56
    .line 57
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/n0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildModels$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/n0;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    check-cast p2, Lcom/apple/android/medialibrary/results/l;

    check-cast p3, Ljava/util/List;

    check-cast p4, Ljava/util/Set;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildModels(Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Ljava/util/Set;)V

    return-void
.end method

.method public buildModels(Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Ljava/util/Set;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "Lcom/apple/android/medialibrary/results/l;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    if-nez p4, :cond_0

    .line 2
    sget-object p4, Lbi/z;->a:Lbi/z;

    .line 3
    :cond_0
    new-instance v0, Lcom/apple/android/music/o0;

    invoke-direct {v0}, Lcom/apple/android/music/o0;-><init>()V

    .line 4
    const-string v1, "new playlist"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 5
    new-instance v1, LNd/j;

    invoke-direct {v1, p0, v0}, LNd/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 7
    iput-object v1, v0, Lcom/apple/android/music/o0;->k:LNd/j;

    .line 8
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 9
    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    const-string v1, "getString(...)"

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    .line 10
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->mCtx:Landroid/content/Context;

    const v2, 0x7f140863

    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildSectionHeader(Ljava/lang/String;)V

    :cond_2
    :goto_0
    if-eqz p1, :cond_3

    .line 11
    check-cast p1, Ljava/lang/Iterable;

    .line 12
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    invoke-static {v0}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v2

    .line 14
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p4, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    .line 15
    const-string v3, "Recents"

    invoke-direct {p0, v2, v3, v0}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    if-eqz p2, :cond_4

    .line 16
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    move-result v0

    goto :goto_2

    :cond_4
    move v0, p1

    :goto_2
    if-lez v0, :cond_5

    .line 17
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->mCtx:Landroid/content/Context;

    const v3, 0x7f14018f

    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, v2}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildSectionHeader(Ljava/lang/String;)V

    :cond_5
    :goto_3
    if-ge p1, v0, :cond_7

    if-eqz p2, :cond_6

    .line 18
    invoke-virtual {p2, p1}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 19
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->isEditable()Z

    move-result v2

    if-eqz v2, :cond_6

    .line 20
    invoke-static {v1}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v2

    .line 21
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {p4, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    .line 22
    const-string v3, "All Playlists"

    invoke-direct {p0, v2, v3, v1}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V

    :cond_6
    add-int/lit8 p1, p1, 0x1

    goto :goto_3

    :cond_7
    if-eqz p3, :cond_8

    .line 23
    check-cast p3, Ljava/lang/Iterable;

    .line 24
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 25
    move-object p3, p4

    check-cast p3, Ljava/lang/Iterable;

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v0

    invoke-static {p3, v0}, Lbi/v;->T(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result p3

    .line 26
    const-string v0, "Search"

    invoke-direct {p0, p2, v0, p3}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V

    goto :goto_4

    :cond_8
    return-void
.end method
