.class public final Lcom/apple/android/music/profiles/ArtistEpoxyController;
.super Lcom/apple/android/music/profiles/BaseProfileEpoxyController;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/profiles/ArtistEpoxyController$b;,
        Lcom/apple/android/music/profiles/ArtistEpoxyController$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ac\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 U2\u00020\u0001:\u0002VWB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\'\u0010\u0017\u001a\u00020\u0010*\u00020\u00132\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J9\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u001e2\u000c\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00192\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008#\u0010$J\r\u0010%\u001a\u00020\u0010\u00a2\u0006\u0004\u0008%\u0010&J\r\u0010\'\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\'\u0010&J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0014\u00a2\u0006\u0004\u0008*\u0010+J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0014\u00a2\u0006\u0004\u0008,\u0010+J-\u00102\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u000c\u00101\u001a\u0008\u0012\u0004\u0012\u00020\u001400H\u0014\u00a2\u0006\u0004\u00082\u00103J\u000f\u00104\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u00084\u0010&J\u0017\u00106\u001a\u0002052\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u00086\u00107J\u001f\u0010<\u001a\u00020\u00102\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u0019\u0010?\u001a\u00020.2\u0008\u0010>\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008?\u0010@JW\u0010H\u001a\u00020\u0010*\u00020A2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u00100B2\u0014\u0008\u0004\u0010F\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00100B2\u0014\u0008\u0004\u0010G\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00100BH\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008H\u0010IR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010J\u001a\u0004\u0008K\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Q\u0010RR\u0016\u0010S\u001a\u00020.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008S\u0010T\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006X"
    }
    d2 = {
        "Lcom/apple/android/music/profiles/ArtistEpoxyController;",
        "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "Landroid/content/Context;",
        "context",
        "LJ9/a;",
        "playlistSession",
        "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;",
        "controllerCallbacks",
        "<init>",
        "(Landroidx/lifecycle/C;Landroid/content/Context;LJ9/a;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V",
        "Lq8/y6;",
        "binding",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "artist",
        "",
        "centerCropMotionIfNecessary",
        "(Lq8/y6;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Landroid/view/TextureView;",
        "",
        "videoAssetUrl",
        "artistName",
        "createAndAssignMotionManager",
        "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "content",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "views",
        "",
        "filterFeaturedContent",
        "([Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;",
        "logConcertBadgeImpressions",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "getUberHeaderArtworkUrl",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;",
        "pauseMotion",
        "()V",
        "restartMotion",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "data",
        "",
        "isAddMusicMode",
        "",
        "selectedItemIds",
        "buildModels",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V",
        "addAboutSection",
        "Lcom/apple/android/music/common/t0;",
        "getViewController",
        "(Landroid/content/Context;)Lcom/apple/android/music/common/t0;",
        "",
        "targetViewId",
        "",
        "percentage",
        "onTitleScrolled",
        "(IF)V",
        "entity",
        "isActionbarOverlay",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "Lcom/airbnb/epoxy/X;",
        "Lkotlin/Function1;",
        "",
        "modelInitializer",
        "Lcom/airbnb/epoxy/l$a;",
        "handleViewAttached",
        "handleViewDetached",
        "headerPageHParamBasicTypes",
        "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;)V",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "Lcom/airbnb/epoxy/M;",
        "mVisibilityTracker",
        "Lcom/airbnb/epoxy/M;",
        "LY7/b;",
        "mMotionMgrRegistry",
        "LY7/b;",
        "isAboutSectionExpanded",
        "Z",
        "Companion",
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

.field public static final Companion:Lcom/apple/android/music/profiles/ArtistEpoxyController$c;

.field private static final HEADER_PARALLAX_MULTIPLIER:F = 0.7f

.field private static final TAG:Ljava/lang/String; = "ArtistEpoxyController"


# instance fields
.field private final context:Landroid/content/Context;

.field private isAboutSectionExpanded:Z

.field private final mMotionMgrRegistry:LY7/b;

.field private final mVisibilityTracker:Lcom/airbnb/epoxy/M;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/profiles/ArtistEpoxyController$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->Companion:Lcom/apple/android/music/profiles/ArtistEpoxyController$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/lifecycle/C;Landroid/content/Context;LJ9/a;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V
    .locals 8

    .line 1
    const-string v0, "viewLifecycleOwner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v6, 0x4

    .line 14
    move-object v1, p0

    .line 15
    move-object v2, p2

    .line 16
    move-object v3, p3

    .line 17
    move-object v5, p4

    .line 18
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;-><init>(Landroid/content/Context;LJ9/a;ILcom/apple/android/music/profiles/BaseProfileEpoxyController$b;ILkotlin/jvm/internal/g;)V

    .line 19
    .line 20
    .line 21
    iput-object v2, v1, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    .line 22
    .line 23
    new-instance p0, Lcom/airbnb/epoxy/M;

    .line 24
    .line 25
    invoke-direct {p0}, Lcom/airbnb/epoxy/M;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p0, v1, Lcom/apple/android/music/profiles/ArtistEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 29
    .line 30
    new-instance p0, LY7/b;

    .line 31
    .line 32
    invoke-direct {p0}, LY7/b;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object p0, v1, Lcom/apple/android/music/profiles/ArtistEpoxyController;->mMotionMgrRegistry:LY7/b;

    .line 36
    .line 37
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance p2, Lcom/apple/android/music/profiles/ArtistEpoxyController$a;

    .line 42
    .line 43
    invoke-direct {p2, p1, v1}, Lcom/apple/android/music/profiles/ArtistEpoxyController$a;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/profiles/ArtistEpoxyController;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public static synthetic D(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/m;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->addAboutSection$lambda$22$lambda$20(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/m;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/l;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->addAboutSection$lambda$22$lambda$19(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/l;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->buildModels$lambda$5$lambda$4$lambda$3$lambda$1(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/m;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->addAboutSection$lambda$22$lambda$21(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/m;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/ArtistEpoxyController;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->buildModels$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/ArtistEpoxyController;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic I(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/g0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->buildModels$lambda$5$lambda$4(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/g0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic J(LY7/d;Landroid/view/View;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->createAndAssignMotionManager$lambda$17$lambda$15(LY7/d;Landroid/view/View;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic K(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/l;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->addAboutSection$lambda$22$lambda$18(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/l;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$centerCropMotionIfNecessary(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lq8/y6;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->centerCropMotionIfNecessary(Lq8/y6;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$createAndAssignMotionManager(Lcom/apple/android/music/profiles/ArtistEpoxyController;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->createAndAssignMotionManager(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final addAboutSection$lambda$22$lambda$18(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/l;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->isAboutSectionExpanded:Z

    .line 2
    .line 3
    xor-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->isAboutSectionExpanded:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getSelectedItemIds()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p0, p1, p2, p3}, Lcom/airbnb/epoxy/Typed3EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private static final addAboutSection$lambda$22$lambda$19(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/l;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    const-string p2, "notes"

    .line 3
    .line 4
    if-ne p3, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureAboutImpression()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getImpressionLogger()LN8/d;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0, p2}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getImpressionLogger()LN8/d;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1, p2}, LN8/d;->j(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getImpressionLogger()LN8/d;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, p2}, LN8/d;->l(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
.end method

.method private static final addAboutSection$lambda$22$lambda$20(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/m;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->isAboutSectionExpanded:Z

    .line 2
    .line 3
    xor-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->isAboutSectionExpanded:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->isAddMusicMode()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getSelectedItemIds()Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p0, p1, p2, p3}, Lcom/airbnb/epoxy/Typed3EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private static final addAboutSection$lambda$22$lambda$21(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/m;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    const-string p2, "notes"

    .line 3
    .line 4
    if-ne p3, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->configureAboutImpression()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getImpressionLogger()LN8/d;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0, p2}, LN8/d;->b(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getImpressionLogger()LN8/d;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1, p2}, LN8/d;->j(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getImpressionLogger()LN8/d;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, p2}, LN8/d;->l(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/g0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 1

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
    instance-of v0, p3, Lq8/y6;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    move-object p2, p3

    .line 13
    check-cast p2, Lq8/y6;

    .line 14
    .line 15
    :cond_1
    if-eqz p2, :cond_2

    .line 16
    .line 17
    iget-object p3, p2, Lq8/y6;->c0:Landroid/widget/ImageButton;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lcom/apple/android/music/profiles/c;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/profiles/c;-><init>(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 29
    .line 30
    .line 31
    new-instance p3, Lcom/apple/android/music/profiles/d;

    .line 32
    .line 33
    invoke-direct {p3, p1, p0, p4}, Lcom/apple/android/music/profiles/d;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/ArtistEpoxyController;I)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p2, Lq8/y6;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 37
    .line 38
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->logConcertBadgeImpressions(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4$lambda$3$lambda$1(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 8

    .line 1
    new-instance p2, Lcom/apple/android/music/profiles/ArtistEpoxyController$b;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p2, v0}, Lcom/apple/android/music/profiles/ArtistEpoxyController$b;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getRecommendationId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "item"

    .line 13
    .line 14
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 26
    .line 27
    new-instance v7, Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    sget-object v2, LN8/c;->Companion:LN8/c$c;

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v2, "kind"

    .line 46
    .line 47
    invoke-virtual {v7, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 51
    .line 52
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 53
    .line 54
    const/4 v5, 0x0

    .line 55
    const/4 v6, 0x0

    .line 56
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_0

    .line 64
    .line 65
    const-string v0, "default-playable-content"

    .line 66
    .line 67
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 72
    .line 73
    if-eqz p1, :cond_0

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    goto :goto_0

    .line 80
    :cond_0
    const/4 p1, 0x0

    .line 81
    :goto_0
    if-eqz p1, :cond_2

    .line 82
    .line 83
    array-length v0, p1

    .line 84
    if-nez v0, :cond_1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    new-instance v0, LN8/f$a;

    .line 88
    .line 89
    invoke-direct {v0}, LN8/f$a;-><init>()V

    .line 90
    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    iput-boolean v1, v0, LN8/f$a;->a:Z

    .line 94
    .line 95
    iput-boolean v1, v0, LN8/f$a;->b:Z

    .line 96
    .line 97
    iput-object p0, v0, LN8/f$a;->c:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v0}, LN8/f$a;->a()LN8/f;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    sget-object v0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 104
    .line 105
    aget-object p1, p1, v1

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    iget-object p2, p2, Lcom/apple/android/music/profiles/ArtistEpoxyController$b;->Z:Landroid/content/Context;

    .line 111
    .line 112
    invoke-static {p1, p2, p0}, Lcom/apple/android/music/player/L0;->B(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/content/Context;LN8/f;)V

    .line 113
    .line 114
    .line 115
    :cond_2
    :goto_1
    return-void
.end method

.method private static final buildModels$lambda$5$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/ArtistEpoxyController;ILandroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const-string v1, "nearby-upcoming-concerts"

    .line 9
    .line 10
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p0, v0

    .line 18
    :goto_0
    if-eqz p0, :cond_3

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_3

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCount()Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/4 v2, 0x1

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-eqz p0, :cond_2

    .line 45
    .line 46
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move-object p0, v0

    .line 54
    :goto_1
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 55
    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    move-object v0, p0

    .line 59
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 60
    .line 61
    :cond_3
    :goto_2
    if-eqz v0, :cond_4

    .line 62
    .line 63
    new-instance p0, Landroid/os/Bundle;

    .line 64
    .line 65
    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getRecommendationId()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    const-string v2, "KEY_RECOMMENDATION_ID"

    .line 73
    .line 74
    invoke-virtual {p0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getProfilePageViewController()Lcom/apple/android/music/common/t0;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0, p3, p2, p0}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getControllerCallbacks()Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    if-eqz p0, :cond_5

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getFirstConcertShelfEpoxyIndex()I

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    invoke-interface {p0, p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;->A(I)V

    .line 99
    .line 100
    .line 101
    :cond_5
    return-void
.end method

.method private final centerCropMotionIfNecessary(Lq8/y6;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    sget-object v0, Lka/d;->a:Lai/t;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0, p2}, Lka/d$a;->c(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getAspectRatio()F

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    new-instance v0, Landroid/util/TypedValue;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const v1, 0x7f0701b1

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-virtual {p0, v1, v0, v2}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/util/TypedValue;->getFloat()F

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    cmpg-float v0, p2, p0

    .line 36
    .line 37
    const-string v1, "videoTexture"

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    iget-object p0, p1, Lq8/y6;->f0:Landroid/view/TextureView;

    .line 42
    .line 43
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object p1, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 47
    .line 48
    new-instance p1, Landroid/graphics/Matrix;

    .line 49
    .line 50
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Landroid/view/TextureView;->getTransform(Landroid/graphics/Matrix;)Landroid/graphics/Matrix;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2}, Landroid/graphics/Matrix;->isIdentity()Z

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    if-nez p2, :cond_0

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/graphics/Matrix;->reset()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, p1}, Landroid/view/TextureView;->setTransform(Landroid/graphics/Matrix;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 70
    .line 71
    .line 72
    :cond_0
    return-void

    .line 73
    :cond_1
    iget-object p1, p1, Lq8/y6;->f0:Landroid/view/TextureView;

    .line 74
    .line 75
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p1, p2, p0}, Lcom/apple/android/music/utils/i1;->r(Landroid/view/TextureView;FF)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method private final createAndAssignMotionManager(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LY7/d;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, LY7/d;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, LY7/d;->e()V

    .line 16
    .line 17
    .line 18
    :cond_1
    new-instance v1, LY7/d;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->mMotionMgrRegistry:LY7/b;

    .line 21
    .line 22
    const/16 v6, 0x34

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    move-object v2, p2

    .line 26
    move-object v5, p3

    .line 27
    invoke-direct/range {v1 .. v6}, LY7/d;-><init>(Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;I)V

    .line 28
    .line 29
    .line 30
    new-instance p0, LS/B0;

    .line 31
    .line 32
    const/4 p2, 0x5

    .line 33
    invoke-direct {p0, v1, p2}, LS/B0;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    if-lez p2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    if-lez p2, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0, p1}, LS/B0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_3

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/view/View;->isLayoutRequested()Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-nez p2, :cond_3

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    if-ne p2, v1, :cond_4

    .line 69
    .line 70
    invoke-virtual {p0, p1}, LS/B0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    new-instance p2, Lcom/apple/android/music/profiles/ArtistEpoxyController$f;

    .line 75
    .line 76
    invoke-direct {p2, p1, v1, p0}, Lcom/apple/android/music/profiles/ArtistEpoxyController$f;-><init>(Landroid/view/TextureView;LY7/d;LS/B0;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, p2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    :goto_1
    invoke-virtual {p1, v1}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method private static final createAndAssignMotionManager$lambda$17$lambda$15(LY7/d;Landroid/view/View;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0, v0, p1}, LY7/d;->f(II)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0
.end method

.method private final filterFeaturedContent([Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lbi/s;->E(Ljava/util/Collection;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "featured-release"

    .line 10
    .line 11
    invoke-static {p1, v0}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-ne p1, v2, :cond_2

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    :goto_0
    if-eqz p1, :cond_2

    .line 36
    .line 37
    array-length p1, p1

    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move p1, v2

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    :goto_1
    move p1, v1

    .line 44
    :goto_2
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    sub-int/2addr p2, v2

    .line 49
    if-ge v1, p2, :cond_4

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    check-cast p2, Ljava/lang/String;

    .line 56
    .line 57
    const-string v0, "latest-release"

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    if-eqz p2, :cond_3

    .line 64
    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    add-int/lit8 p2, v1, -0x1

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move v1, p2

    .line 73
    :cond_3
    add-int/2addr v1, v2

    .line 74
    goto :goto_2

    .line 75
    :cond_4
    invoke-static {}, Lj8/w;->c()Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_5

    .line 80
    .line 81
    const-string p1, "nearby-upcoming-concerts"

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    const-string p1, "all-upcoming-concerts"

    .line 87
    .line 88
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    :cond_5
    return-object p0
.end method

.method private final getUberHeaderArtworkUrl(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lka/d;->a:Lai/t;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    .line 4
    .line 5
    const-string v1, "mediaEntity"

    .line 6
    .line 7
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0, p1}, Lka/d$a;->c(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {}, Lja/u0;->c()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    sget-object v1, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 33
    .line 34
    invoke-static {v0, v1}, Li7/e;->j(Ljava/lang/String;Lj7/a;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {p0, p1}, Lka/d$a;->g(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_1
    return-object v0

    .line 48
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    .line 49
    .line 50
    invoke-static {p0, p1}, Lka/d$a;->g(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method

.method private final logConcertBadgeImpressions(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v2, "nearby-upcoming-concerts"

    .line 9
    .line 10
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCount()Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object v0, v1

    .line 30
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    const-string v3, "all-upcoming-concerts"

    .line 37
    .line 38
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCount()Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move-object v2, v1

    .line 58
    :goto_1
    if-eqz v0, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-lez v0, :cond_2

    .line 65
    .line 66
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 67
    .line 68
    new-instance v2, Lkotlin/Pair;

    .line 69
    .line 70
    const-string v3, "Nearby Shows"

    .line 71
    .line 72
    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v2}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    if-eqz v2, :cond_3

    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-lez v0, :cond_3

    .line 87
    .line 88
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 89
    .line 90
    new-instance v2, Lkotlin/Pair;

    .line 91
    .line 92
    const-string v3, "On Tour"

    .line 93
    .line 94
    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v2}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    goto :goto_2

    .line 102
    :cond_3
    move-object v0, v1

    .line 103
    :goto_2
    if-eqz v0, :cond_4

    .line 104
    .line 105
    new-instance v2, LN8/c$b;

    .line 106
    .line 107
    invoke-direct {v2}, LN8/c$b;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    iput-object v3, v2, LN8/c$b;->a:Ljava/lang/String;

    .line 115
    .line 116
    const-string v3, "button"

    .line 117
    .line 118
    iput-object v3, v2, LN8/c$b;->b:Ljava/lang/String;

    .line 119
    .line 120
    sget-object v3, LN8/c;->Companion:LN8/c$c;

    .line 121
    .line 122
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 127
    .line 128
    .line 129
    invoke-static {v4}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    iput-object v3, v2, LN8/c$b;->c:Ljava/lang/String;

    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    iput-object v3, v2, LN8/c$b;->i:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 142
    .line 143
    .line 144
    move-result-wide v3

    .line 145
    invoke-virtual {v2, v3, v4}, LN8/c$b;->b(J)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    iput-object p1, v2, LN8/c$b;->h:Ljava/lang/String;

    .line 153
    .line 154
    iput-object v0, v2, LN8/c$b;->o:Ljava/util/Map;

    .line 155
    .line 156
    const/4 p1, 0x0

    .line 157
    iput-boolean p1, v2, LN8/c$b;->m:Z

    .line 158
    .line 159
    iput-boolean p1, v2, LN8/c$b;->l:Z

    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getImpressionLogger()LN8/d;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    if-eqz p0, :cond_4

    .line 166
    .line 167
    invoke-virtual {v2}, LN8/c$b;->a()LN8/c;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p0, p1, v1}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_4
    return-void
.end method


# virtual methods
.method public addAboutSection()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCurrentData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 6
    .line 7
    if-eqz v1, :cond_c

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_c

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistBio()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_c

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreNames()[Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object v1, v2

    .line 34
    :goto_0
    if-eqz v1, :cond_2

    .line 35
    .line 36
    array-length v1, v1

    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreNames()[Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    aget-object v1, v1, v3

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    :goto_1
    move-object v1, v2

    .line 57
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getWidthRatio()F

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    const/high16 v4, 0x3f800000    # 1.0f

    .line 62
    .line 63
    cmpg-float v3, v3, v4

    .line 64
    .line 65
    const v4, 0x7f14010c

    .line 66
    .line 67
    .line 68
    const-string v5, "about_section"

    .line 69
    .line 70
    if-gez v3, :cond_7

    .line 71
    .line 72
    new-instance v3, Lcom/apple/android/music/l;

    .line 73
    .line 74
    invoke-direct {v3}, Lcom/apple/android/music/l;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    if-eqz v5, :cond_3

    .line 85
    .line 86
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistBio()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    move-object v5, v2

    .line 92
    :goto_3
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 93
    .line 94
    .line 95
    iput-object v5, v3, Lcom/apple/android/music/l;->x:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCtx()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v5, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 106
    .line 107
    .line 108
    iput-object v4, v3, Lcom/apple/android/music/l;->l:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    if-eqz v4, :cond_4

    .line 115
    .line 116
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isGroup()Ljava/lang/Boolean;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    goto :goto_4

    .line 121
    :cond_4
    move-object v4, v2

    .line 122
    :goto_4
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 123
    .line 124
    .line 125
    iput-object v4, v3, Lcom/apple/android/music/l;->H:Ljava/lang/Boolean;

    .line 126
    .line 127
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    if-eqz v4, :cond_5

    .line 132
    .line 133
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getBornOrFormed()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    goto :goto_5

    .line 138
    :cond_5
    move-object v4, v2

    .line 139
    :goto_5
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 140
    .line 141
    .line 142
    iput-object v4, v3, Lcom/apple/android/music/l;->L:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    if-eqz v0, :cond_6

    .line 149
    .line 150
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOrigin()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    :cond_6
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 155
    .line 156
    .line 157
    iput-object v2, v3, Lcom/apple/android/music/l;->y:Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 160
    .line 161
    .line 162
    iput-object v1, v3, Lcom/apple/android/music/l;->M:Ljava/lang/String;

    .line 163
    .line 164
    iget-boolean v0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->isAboutSectionExpanded:Z

    .line 165
    .line 166
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 171
    .line 172
    .line 173
    iput-object v0, v3, Lcom/apple/android/music/l;->T:Ljava/lang/Boolean;

    .line 174
    .line 175
    new-instance v0, LA6/j;

    .line 176
    .line 177
    invoke-direct {v0, p0}, LA6/j;-><init>(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 181
    .line 182
    .line 183
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 184
    .line 185
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 186
    .line 187
    .line 188
    iput-object v1, v3, Lcom/apple/android/music/l;->U:Lcom/airbnb/epoxy/q0;

    .line 189
    .line 190
    new-instance v0, LA6/k;

    .line 191
    .line 192
    invoke-direct {v0, p0}, LA6/k;-><init>(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 196
    .line 197
    .line 198
    iput-object v0, v3, Lcom/apple/android/music/l;->k:LA6/k;

    .line 199
    .line 200
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getWidthRatio()F

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 205
    .line 206
    .line 207
    iput v0, v3, Lcom/apple/android/music/l;->Q:F

    .line 208
    .line 209
    goto/16 :goto_9

    .line 210
    .line 211
    :cond_7
    new-instance v3, Lcom/apple/android/music/m;

    .line 212
    .line 213
    invoke-direct {v3}, Lcom/apple/android/music/m;-><init>()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v3, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    if-eqz v5, :cond_8

    .line 224
    .line 225
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistBio()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    goto :goto_6

    .line 230
    :cond_8
    move-object v5, v2

    .line 231
    :goto_6
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 232
    .line 233
    .line 234
    iput-object v5, v3, Lcom/apple/android/music/m;->x:Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCtx()Landroid/content/Context;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    invoke-virtual {v5, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 245
    .line 246
    .line 247
    iput-object v4, v3, Lcom/apple/android/music/m;->l:Ljava/lang/String;

    .line 248
    .line 249
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 250
    .line 251
    .line 252
    move-result-object v4

    .line 253
    if-eqz v4, :cond_9

    .line 254
    .line 255
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->isGroup()Ljava/lang/Boolean;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    goto :goto_7

    .line 260
    :cond_9
    move-object v4, v2

    .line 261
    :goto_7
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 262
    .line 263
    .line 264
    iput-object v4, v3, Lcom/apple/android/music/m;->H:Ljava/lang/Boolean;

    .line 265
    .line 266
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    if-eqz v4, :cond_a

    .line 271
    .line 272
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getBornOrFormed()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    goto :goto_8

    .line 277
    :cond_a
    move-object v4, v2

    .line 278
    :goto_8
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 279
    .line 280
    .line 281
    iput-object v4, v3, Lcom/apple/android/music/m;->L:Ljava/lang/String;

    .line 282
    .line 283
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    if-eqz v0, :cond_b

    .line 288
    .line 289
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOrigin()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    :cond_b
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 294
    .line 295
    .line 296
    iput-object v2, v3, Lcom/apple/android/music/m;->y:Ljava/lang/String;

    .line 297
    .line 298
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 299
    .line 300
    .line 301
    iput-object v1, v3, Lcom/apple/android/music/m;->M:Ljava/lang/String;

    .line 302
    .line 303
    iget-boolean v0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->isAboutSectionExpanded:Z

    .line 304
    .line 305
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 310
    .line 311
    .line 312
    iput-object v0, v3, Lcom/apple/android/music/m;->Q:Ljava/lang/Boolean;

    .line 313
    .line 314
    new-instance v0, LG4/E;

    .line 315
    .line 316
    const/4 v1, 0x6

    .line 317
    invoke-direct {v0, p0, v1}, LG4/E;-><init>(Ljava/lang/Object;I)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 321
    .line 322
    .line 323
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 324
    .line 325
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 326
    .line 327
    .line 328
    iput-object v1, v3, Lcom/apple/android/music/m;->T:Lcom/airbnb/epoxy/q0;

    .line 329
    .line 330
    new-instance v0, LI3/J;

    .line 331
    .line 332
    const/4 v1, 0x5

    .line 333
    invoke-direct {v0, p0, v1}, LI3/J;-><init>(Ljava/lang/Object;I)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 337
    .line 338
    .line 339
    iput-object v0, v3, Lcom/apple/android/music/m;->k:LI3/J;

    .line 340
    .line 341
    :goto_9
    invoke-virtual {p0, v3}, Lcom/airbnb/epoxy/r;->add(Lcom/airbnb/epoxy/w;)V

    .line 342
    .line 343
    .line 344
    :cond_c
    return-void
.end method

.method public buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Z",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x1

    const-string v1, "data"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "selectedItemIds"

    invoke-static {p3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V

    const/4 p3, 0x0

    const/4 v1, 0x0

    if-nez p2, :cond_10

    .line 3
    new-instance v2, Lcom/apple/android/music/profiles/ArtistEpoxyController$d;

    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/profiles/ArtistEpoxyController$d;-><init>(Lcom/apple/android/music/profiles/ArtistEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 4
    const-string v3, "header_artwork"

    invoke-virtual {v2, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 7
    iput-object v3, v2, Lcom/apple/android/music/g0;->x:Ljava/lang/String;

    .line 8
    iget-object v3, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    const v4, 0x7f06010f

    .line 9
    invoke-virtual {v3, v4}, Landroid/content/Context;->getColor(I)I

    move-result v3

    .line 10
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 11
    iput v3, v2, Lcom/apple/android/music/g0;->M:I

    .line 12
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->getUberHeaderArtworkUrl(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object v3

    .line 13
    sget-object v4, Lka/d;->a:Lai/t;

    iget-object v4, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    invoke-static {v4, p1}, Lka/d$a;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object v4

    if-nez v3, :cond_0

    .line 14
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    const/16 v5, 0x8

    .line 15
    iput v5, v2, Lcom/apple/android/music/g0;->Q:I

    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 17
    iput-object v3, v2, Lcom/apple/android/music/g0;->y:Ljava/lang/String;

    .line 18
    :goto_0
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 19
    iput-object v4, v2, Lcom/apple/android/music/g0;->L:Ljava/lang/String;

    .line 20
    invoke-static {}, Lja/u0;->c()Z

    move-result v4

    if-eqz v4, :cond_2

    .line 21
    iget-object v4, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    .line 22
    invoke-static {v4, p1}, Lka/d$a;->c(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    move-result-object v4

    invoke-virtual {p1, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    move-result-object v4

    if-eqz v4, :cond_1

    .line 23
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    :cond_1
    move-object v4, v1

    .line 24
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object v4, v1

    .line 25
    :goto_2
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 26
    iput-object v4, v2, Lcom/apple/android/music/g0;->H:Ljava/lang/String;

    if-eqz v3, :cond_3

    .line 27
    iget-object v3, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    const v4, 0x7f060452

    .line 28
    invoke-virtual {v3, v4}, Landroid/content/Context;->getColor(I)I

    move-result v3

    .line 29
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 30
    iput v3, v2, Lcom/apple/android/music/g0;->M:I

    .line 31
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    move-result-object v3

    if-eqz v3, :cond_4

    const-string v4, "all-upcoming-concerts"

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCount()Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_3

    :cond_4
    move v3, p3

    .line 32
    :goto_3
    invoke-static {}, Lj8/w;->c()Z

    move-result v4

    if-eqz v4, :cond_f

    if-lez v3, :cond_f

    .line 33
    invoke-static {}, Lja/r;->c()Ljava/lang/String;

    move-result-object v3

    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    move-result-object v4

    const-string v5, "nearby-upcoming-concerts"

    if-eqz v4, :cond_5

    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getCount()Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_5

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    goto :goto_4

    :cond_5
    move v4, p3

    .line 35
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    move-result-object v6

    if-eqz v6, :cond_6

    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v5, :cond_6

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v5

    if-eqz v5, :cond_6

    invoke-static {v5}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    goto :goto_5

    :cond_6
    move-object v5, v1

    :goto_5
    instance-of v6, v5, Lcom/apple/android/music/mediaapi/models/Concert;

    if-eqz v6, :cond_7

    check-cast v5, Lcom/apple/android/music/mediaapi/models/Concert;

    goto :goto_6

    :cond_7
    move-object v5, v1

    :goto_6
    if-eqz v5, :cond_8

    .line 36
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Concert;->getVenue()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v6

    if-eqz v6, :cond_8

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v6

    if-eqz v6, :cond_8

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStructuredAddress()Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;

    move-result-object v6

    if-eqz v6, :cond_8

    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;->getCity()Ljava/lang/String;

    move-result-object v6

    goto :goto_7

    :cond_8
    move-object v6, v1

    .line 37
    :goto_7
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_9

    goto :goto_8

    :cond_9
    if-nez v4, :cond_a

    .line 38
    :goto_8
    iget-object v3, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f140b86

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    goto/16 :goto_b

    :cond_a
    if-ne v4, v0, :cond_e

    if-eqz v5, :cond_e

    if-eqz v6, :cond_e

    .line 39
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Concert;->getStartLocalDateTime()Ljava/time/LocalDateTime;

    move-result-object v3

    if-eqz v3, :cond_b

    .line 40
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Concert;->getZoneId()Ljava/time/ZoneId;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/time/LocalDateTime;->atZone(Ljava/time/ZoneId;)Ljava/time/ZonedDateTime;

    move-result-object v3

    goto :goto_9

    :cond_b
    move-object v3, v1

    :goto_9
    if-eqz v3, :cond_c

    .line 41
    invoke-interface {v3}, Ljava/time/chrono/ChronoZonedDateTime;->toInstant()Ljava/time/Instant;

    move-result-object v3

    goto :goto_a

    :cond_c
    move-object v3, v1

    .line 42
    :goto_a
    const-string v7, " \u2022 "

    if-eqz v3, :cond_d

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->getCtx()Landroid/content/Context;

    move-result-object v4

    invoke-static {v3}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    move-result-object v3

    const-string v8, "from(...)"

    invoke-static {v3, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v8, Lcom/apple/android/music/utils/J$a;->MONTH_AND_DAY:Lcom/apple/android/music/utils/J$a;

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/Concert;->getZoneId()Ljava/time/ZoneId;

    move-result-object v5

    invoke-static {v4, v3, v8, v5}, Lcom/apple/android/music/utils/J;->s(Landroid/content/Context;Ljava/util/Date;Lcom/apple/android/music/utils/J$a;Ljava/time/ZoneId;)Ljava/lang/String;

    move-result-object v3

    .line 44
    invoke-static {v3, v7, v6}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_b

    .line 45
    :cond_d
    iget-object v3, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    const v8, 0x7f12000d

    invoke-virtual {v3, v8, v4, v5}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "getQuantityString(...)"

    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_b

    .line 47
    :cond_e
    iget-object v3, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f140373

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 48
    :goto_b
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 49
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 50
    iput-object v3, v2, Lcom/apple/android/music/g0;->T:Ljava/lang/String;

    .line 51
    :cond_f
    new-instance v3, LJ4/i1;

    invoke-direct {v3, p1, p0}, LJ4/i1;-><init>(Ljava/io/Serializable;Ljava/lang/Object;)V

    .line 52
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 53
    iput-object v3, v2, Lcom/apple/android/music/g0;->k:LJ4/i1;

    .line 54
    new-instance v3, Lcom/apple/android/music/profiles/ArtistEpoxyController$e;

    invoke-direct {v3, p2}, Lcom/apple/android/music/profiles/ArtistEpoxyController$e;-><init>(Z)V

    .line 55
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 56
    iput-object v3, v2, Lcom/apple/android/music/g0;->l:Lcom/apple/android/music/profiles/ArtistEpoxyController$e;

    .line 57
    invoke-interface {p0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 58
    :cond_10
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object p2

    if-eqz p2, :cond_11

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    move-result-object p2

    if-eqz p2, :cond_11

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    move-result-object p2

    goto :goto_c

    :cond_11
    move-object p2, v1

    :goto_c
    if-eqz p2, :cond_15

    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    move-result-object p2

    if-eqz p2, :cond_12

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;

    move-result-object p2

    if-eqz p2, :cond_12

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Views;->getOrder()[Ljava/lang/String;

    move-result-object p2

    goto :goto_d

    :cond_12
    move-object p2, v1

    :goto_d
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    move-result-object v2

    invoke-direct {p0, p2, v2}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->filterFeaturedContent([Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;

    move-result-object p2

    if-eqz p2, :cond_15

    .line 60
    check-cast p2, Ljava/lang/Iterable;

    .line 61
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_e
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_15

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v3, p3, 0x1

    if-ltz p3, :cond_14

    check-cast v2, Ljava/lang/String;

    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    move-result-object v4

    if-eqz v4, :cond_13

    invoke-interface {v4, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v4, :cond_13

    invoke-virtual {p0, v2, v4, p3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->populateViews(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;I)V

    :cond_13
    move p3, v3

    goto :goto_e

    .line 63
    :cond_14
    invoke-static {}, Lbi/o;->z()V

    throw v1

    :cond_15
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    check-cast p3, Ljava/util/Set;

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V

    return-void
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public getViewController(Landroid/content/Context;)Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    const-string p0, "context"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$b;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/ArtistEpoxyController$b;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final headerPageHParamBasicTypes(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/X;",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/airbnb/epoxy/l$a;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/airbnb/epoxy/l$a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "modelInitializer"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "handleViewAttached"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "handleViewDetached"

    .line 17
    .line 18
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance p0, Lcom/apple/android/music/profiles/ArtistEpoxyController$g;

    .line 22
    .line 23
    invoke-direct {p0, p3, p4}, Lcom/apple/android/music/profiles/ArtistEpoxyController$g;-><init>(Loi/l;Loi/l;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, p0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public isActionbarOverlay(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->getUberHeaderArtworkUrl(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    return v0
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
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 9
    .line 10
    .line 11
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
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onTitleScrolled(IF)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/airbnb/epoxy/s;->H()Lcom/airbnb/epoxy/w;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iget-object v0, v0, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 16
    .line 17
    iget-wide v1, p0, Lcom/airbnb/epoxy/w;->a:J

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, LF/u;->b(J)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Lcom/airbnb/epoxy/J;

    .line 24
    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 28
    .line 29
    if-eqz p0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    int-to-float p1, p1

    .line 42
    sget v0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->HEADER_PARALLAX_MULTIPLIER:F

    .line 43
    .line 44
    mul-float/2addr p1, v0

    .line 45
    mul-float/2addr p1, p2

    .line 46
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
.end method

.method public final pauseMotion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->mMotionMgrRegistry:LY7/b;

    .line 2
    .line 3
    invoke-virtual {p0}, LY7/b;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final restartMotion()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/airbnb/epoxy/M;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;->mVisibilityTracker:Lcom/airbnb/epoxy/M;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/M;->d(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
