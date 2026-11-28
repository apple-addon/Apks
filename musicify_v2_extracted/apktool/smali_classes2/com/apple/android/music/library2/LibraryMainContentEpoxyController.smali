.class public Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;
.super Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;
.source "MusicApp"


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$a;,
        Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController<",
        "Lcom/apple/android/music/library2/I;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        ">;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "Lcom/apple/android/music/library2/a;",
        "LQ7/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0017\u0018\u0000 l26\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001:\u0001mB7\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013JM\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0014\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00192\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0014\u00a2\u0006\u0004\u0008\"\u0010#J\u0019\u0010&\u001a\u00020%2\u0008\u0010$\u001a\u0004\u0018\u00010\u0007H\u0014\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\'\u00101\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020%H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0019\u00103\u001a\u00020\u00192\u0008\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002\u00a2\u0006\u0004\u00083\u00104J?\u0010<\u001a\u00020\u00192\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0008\u00109\u001a\u0004\u0018\u00010\u001e2\u0008\u0010:\u001a\u0004\u0018\u00010\u001e2\n\u0008\u0002\u0010;\u001a\u0004\u0018\u00010\u001eH\u0002\u00a2\u0006\u0004\u0008<\u0010=R\u001a\u0010\t\u001a\u00020\u00088\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010>\u001a\u0004\u0008?\u0010@R\u001a\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010A\u001a\u0004\u0008B\u0010CR\u001a\u0010\r\u001a\u00020\u000c8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010D\u001a\u0004\u0008E\u0010FR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010GR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010M\"\u0004\u0008N\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010T\"\u0004\u0008U\u0010VR*\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010W8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u0010Y\u001a\u0004\u0008Z\u0010[\"\u0004\u0008\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010`R\u001b\u0010d\u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008a\u0010b\u001a\u0004\u0008c\u0010#R\u0016\u0010e\u001a\u00020P8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008e\u0010RR,\u0010j\u001a\u001a\u0012\u0004\u0012\u00020g\u0012\u0010\u0012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001e0i0h0f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008j\u0010k\u00a8\u0006p\u00b2\u0006\u000c\u0010o\u001a\u00020n8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;",
        "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;",
        "Lcom/apple/android/music/library2/I;",
        "",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lcom/apple/android/music/library2/a;",
        "LQ7/e;",
        "Le/i;",
        "context",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "viewModel",
        "Lcom/apple/android/music/common/banner/ActionBannerViewModel;",
        "actionBannerViewModel",
        "LN8/q;",
        "metricsProvider",
        "<init>",
        "(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/banner/ActionBannerViewModel;LN8/q;)V",
        "titles",
        "displayHeaders",
        "recentItems",
        "bannerProgress",
        "actionBanner",
        "",
        "buildModels",
        "(Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V",
        "buildPageTitleModel",
        "(Lcom/apple/android/music/library2/I;)V",
        "",
        "getRecentsSectionTitle",
        "()Ljava/lang/String;",
        "Lcom/apple/android/music/common/t0;",
        "createViewController",
        "()Lcom/apple/android/music/common/t0;",
        "banner",
        "",
        "shouldShowActionBanner",
        "(LQ7/e;)Z",
        "Lcom/apple/android/music/k0;",
        "model",
        "Landroid/view/View;",
        "clickedView",
        "onLinkClicked",
        "(Lcom/apple/android/music/k0;Landroid/view/View;)V",
        "Landroid/widget/CompoundButton;",
        "checkedView",
        "isChecked",
        "onLinkChecked",
        "(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V",
        "buildBannerModel",
        "(LQ7/e;)V",
        "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
        "targetType",
        "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;",
        "actionType",
        "targetId",
        "actionContext",
        "actionUrl",
        "logMetricsClickEvent",
        "(Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "Le/i;",
        "getContext",
        "()Le/i;",
        "Landroidx/lifecycle/C;",
        "getViewLifecycleOwner",
        "()Landroidx/lifecycle/C;",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "getViewModel",
        "()Lcom/apple/android/music/library2/LibraryViewModel;",
        "Lcom/apple/android/music/common/banner/ActionBannerViewModel;",
        "LN8/q;",
        "Landroidx/recyclerview/widget/p;",
        "itemTouchHelper",
        "Landroidx/recyclerview/widget/p;",
        "getItemTouchHelper",
        "()Landroidx/recyclerview/widget/p;",
        "setItemTouchHelper",
        "(Landroidx/recyclerview/widget/p;)V",
        "",
        "numModelsBeforeLibrarySections",
        "I",
        "getNumModelsBeforeLibrarySections",
        "()I",
        "setNumModelsBeforeLibrarySections",
        "(I)V",
        "Lkotlin/Function0;",
        "retryLibraryLoad",
        "Loi/a;",
        "getRetryLibraryLoad",
        "()Loi/a;",
        "setRetryLibraryLoad",
        "(Loi/a;)V",
        "Lq8/W2;",
        "bindingComp",
        "Lq8/W2;",
        "viewCtrl$delegate",
        "Lai/k;",
        "getViewCtrl",
        "viewCtrl",
        "numChecked",
        "Landroid/util/LruCache;",
        "",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "liveImageUrlsMap",
        "Landroid/util/LruCache;",
        "Companion",
        "a",
        "Lcom/apple/android/music/common/ActivityViewModel;",
        "activityViewModel",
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

.field public static final Companion:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "LibraryMainContentEpoxyController"


# instance fields
.field private final actionBannerViewModel:Lcom/apple/android/music/common/banner/ActionBannerViewModel;

.field private final bindingComp:Lq8/W2;

.field private final context:Le/i;

.field private itemTouchHelper:Landroidx/recyclerview/widget/p;

.field private final liveImageUrlsMap:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/Long;",
            "Landroidx/lifecycle/MutableLiveData<",
            "[",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field private final metricsProvider:LN8/q;

.field private numChecked:I

.field private numModelsBeforeLibrarySections:I

.field private retryLibraryLoad:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final viewCtrl$delegate:Lai/k;

.field private final viewLifecycleOwner:Landroidx/lifecycle/C;

.field private final viewModel:Lcom/apple/android/music/library2/LibraryViewModel;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->Companion:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/banner/ActionBannerViewModel;LN8/q;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewLifecycleOwner"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewModel"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x3

    .line 2
    invoke-direct {p0, v0, v0, v1, v0}, Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;ILkotlin/jvm/internal/g;)V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->actionBannerViewModel:Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 7
    iput-object p5, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->metricsProvider:LN8/q;

    .line 8
    new-instance p1, Lq8/W2;

    invoke-direct {p1}, Lq8/W2;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->bindingComp:Lq8/W2;

    .line 9
    new-instance p1, LO/l;

    const/4 p2, 0x4

    invoke-direct {p1, p0, p2}, LO/l;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewCtrl$delegate:Lai/k;

    .line 10
    new-instance p1, Landroid/util/LruCache;

    const/16 p2, 0x42

    invoke-direct {p1, p2}, Landroid/util/LruCache;-><init>(I)V

    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->liveImageUrlsMap:Landroid/util/LruCache;

    return-void
.end method

.method public synthetic constructor <init>(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/banner/ActionBannerViewModel;LN8/q;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p7, p6, 0x8

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move-object p4, v0

    :cond_0
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_1

    move-object p5, v0

    .line 1
    :cond_1
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;-><init>(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/banner/ActionBannerViewModel;LN8/q;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$14$lambda$13$lambda$11$lambda$10$lambda$9(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/w1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$24$lambda$23$lambda$22(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/w1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final buildBannerModel(LQ7/e;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object v3, p1, LQ7/e;->a:LQ7/e$a;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v3, v2

    .line 10
    :goto_0
    if-nez v3, :cond_1

    .line 11
    .line 12
    const/4 v3, -0x1

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    sget-object v4, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$b;->b:[I

    .line 15
    .line 16
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    aget v3, v4, v3

    .line 21
    .line 22
    :goto_1
    const v4, 0x7f07013a

    .line 23
    .line 24
    .line 25
    if-eq v3, v1, :cond_8

    .line 26
    .line 27
    const/4 v5, 0x2

    .line 28
    const v6, 0x7f060448

    .line 29
    .line 30
    .line 31
    if-eq v3, v5, :cond_5

    .line 32
    .line 33
    const/4 v5, 0x3

    .line 34
    if-eq v3, v5, :cond_4

    .line 35
    .line 36
    const/4 v5, 0x4

    .line 37
    if-eq v3, v5, :cond_3

    .line 38
    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    iget-object v2, p1, LQ7/e;->a:LQ7/e$a;

    .line 42
    .line 43
    :cond_2
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_3
    new-instance v2, Lcom/apple/android/music/M;

    .line 48
    .line 49
    invoke-direct {v2}, Lcom/apple/android/music/M;-><init>()V

    .line 50
    .line 51
    .line 52
    const v3, 0x7f0a079b

    .line 53
    .line 54
    .line 55
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    new-array v1, v1, [Ljava/lang/Number;

    .line 60
    .line 61
    aput-object v3, v1, v0

    .line 62
    .line 63
    invoke-virtual {v2, v1}, Lcom/airbnb/epoxy/w;->r([Ljava/lang/Number;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 67
    .line 68
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 77
    .line 78
    .line 79
    iput v0, v2, Lcom/apple/android/music/M;->k:F

    .line 80
    .line 81
    iget-object v0, p1, LQ7/e;->b:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 84
    .line 85
    .line 86
    iput-object v0, v2, Lcom/apple/android/music/M;->l:Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 89
    .line 90
    .line 91
    iget-object v0, p1, LQ7/e;->d:Ljava/lang/String;

    .line 92
    .line 93
    iput-object v0, v2, Lcom/apple/android/music/M;->x:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 96
    .line 97
    .line 98
    iget-object v0, p1, LQ7/e;->e:Ljava/lang/String;

    .line 99
    .line 100
    iput-object v0, v2, Lcom/apple/android/music/M;->y:Ljava/lang/String;

    .line 101
    .line 102
    new-instance v0, LJ4/X3;

    .line 103
    .line 104
    invoke-direct {v0, p1, p0}, LJ4/X3;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 108
    .line 109
    .line 110
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 111
    .line 112
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 113
    .line 114
    .line 115
    iput-object v1, v2, Lcom/apple/android/music/M;->H:Lcom/airbnb/epoxy/q0;

    .line 116
    .line 117
    new-instance v0, LJ4/J0;

    .line 118
    .line 119
    invoke-direct {v0, p1, p0}, LJ4/J0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 123
    .line 124
    .line 125
    new-instance p1, Lcom/airbnb/epoxy/q0;

    .line 126
    .line 127
    invoke-direct {p1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 128
    .line 129
    .line 130
    iput-object p1, v2, Lcom/apple/android/music/M;->L:Lcom/airbnb/epoxy/q0;

    .line 131
    .line 132
    new-instance p1, LJ3/j;

    .line 133
    .line 134
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 135
    .line 136
    .line 137
    iput-object p1, v2, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 138
    .line 139
    invoke-interface {p0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 140
    .line 141
    .line 142
    return-void

    .line 143
    :cond_4
    new-instance v2, Lcom/apple/android/music/J0;

    .line 144
    .line 145
    invoke-direct {v2}, Lcom/apple/android/music/J0;-><init>()V

    .line 146
    .line 147
    .line 148
    const v3, 0x7f0a079d

    .line 149
    .line 150
    .line 151
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    new-array v1, v1, [Ljava/lang/Number;

    .line 156
    .line 157
    aput-object v3, v1, v0

    .line 158
    .line 159
    invoke-virtual {v2, v1}, Lcom/airbnb/epoxy/w;->r([Ljava/lang/Number;)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 163
    .line 164
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 173
    .line 174
    .line 175
    iput v0, v2, Lcom/apple/android/music/J0;->k:F

    .line 176
    .line 177
    iget-object v0, p1, LQ7/e;->b:Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 180
    .line 181
    .line 182
    iput-object v0, v2, Lcom/apple/android/music/J0;->l:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 185
    .line 186
    .line 187
    iget-object p1, p1, LQ7/e;->d:Ljava/lang/String;

    .line 188
    .line 189
    iput-object p1, v2, Lcom/apple/android/music/J0;->x:Ljava/lang/String;

    .line 190
    .line 191
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 192
    .line 193
    .line 194
    iput v6, v2, Lcom/apple/android/music/J0;->y:I

    .line 195
    .line 196
    new-instance p1, LJ3/f;

    .line 197
    .line 198
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 199
    .line 200
    .line 201
    iput-object p1, v2, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 202
    .line 203
    invoke-interface {p0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :cond_5
    new-instance v2, Lcom/apple/android/music/O0;

    .line 208
    .line 209
    invoke-direct {v2}, Lcom/apple/android/music/O0;-><init>()V

    .line 210
    .line 211
    .line 212
    const v3, 0x7f0a079f

    .line 213
    .line 214
    .line 215
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    new-array v1, v1, [Ljava/lang/Number;

    .line 220
    .line 221
    aput-object v3, v1, v0

    .line 222
    .line 223
    invoke-virtual {v2, v1}, Lcom/airbnb/epoxy/w;->r([Ljava/lang/Number;)V

    .line 224
    .line 225
    .line 226
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 227
    .line 228
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 237
    .line 238
    .line 239
    iput v0, v2, Lcom/apple/android/music/O0;->k:F

    .line 240
    .line 241
    iget-object v0, p1, LQ7/e;->b:Ljava/lang/String;

    .line 242
    .line 243
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 244
    .line 245
    .line 246
    iput-object v0, v2, Lcom/apple/android/music/O0;->l:Ljava/lang/String;

    .line 247
    .line 248
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 249
    .line 250
    .line 251
    iget-object p1, p1, LQ7/e;->f:Ljava/lang/Float;

    .line 252
    .line 253
    iput-object p1, v2, Lcom/apple/android/music/O0;->x:Ljava/lang/Float;

    .line 254
    .line 255
    if-eqz p1, :cond_7

    .line 256
    .line 257
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 258
    .line 259
    .line 260
    move-result p1

    .line 261
    const/4 v0, 0x0

    .line 262
    cmpg-float p1, p1, v0

    .line 263
    .line 264
    if-gtz p1, :cond_6

    .line 265
    .line 266
    goto :goto_2

    .line 267
    :cond_6
    const v6, 0x7f06010f

    .line 268
    .line 269
    .line 270
    :goto_2
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 271
    .line 272
    .line 273
    iput v6, v2, Lcom/apple/android/music/O0;->y:I

    .line 274
    .line 275
    :cond_7
    new-instance p1, LJ3/e;

    .line 276
    .line 277
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 278
    .line 279
    .line 280
    iput-object p1, v2, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 281
    .line 282
    invoke-interface {p0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 283
    .line 284
    .line 285
    return-void

    .line 286
    :cond_8
    new-instance v2, Lcom/apple/android/music/n;

    .line 287
    .line 288
    invoke-direct {v2}, Lcom/apple/android/music/n;-><init>()V

    .line 289
    .line 290
    .line 291
    const v3, 0x7f0a079e

    .line 292
    .line 293
    .line 294
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    new-array v1, v1, [Ljava/lang/Number;

    .line 299
    .line 300
    aput-object v3, v1, v0

    .line 301
    .line 302
    invoke-virtual {v2, v1}, Lcom/airbnb/epoxy/w;->r([Ljava/lang/Number;)V

    .line 303
    .line 304
    .line 305
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 306
    .line 307
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 316
    .line 317
    .line 318
    iput v0, v2, Lcom/apple/android/music/n;->k:F

    .line 319
    .line 320
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 321
    .line 322
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    const v1, 0x7f0705f8

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 334
    .line 335
    .line 336
    iput v0, v2, Lcom/apple/android/music/n;->l:F

    .line 337
    .line 338
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 339
    .line 340
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 341
    .line 342
    .line 343
    move-result-object v0

    .line 344
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 349
    .line 350
    .line 351
    iput v0, v2, Lcom/apple/android/music/n;->x:F

    .line 352
    .line 353
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 354
    .line 355
    iget v1, p1, LQ7/e;->c:I

    .line 356
    .line 357
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 362
    .line 363
    .line 364
    iput-object v0, v2, Lcom/apple/android/music/n;->y:Landroid/graphics/drawable/Drawable;

    .line 365
    .line 366
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 367
    .line 368
    const v1, 0x7f060081

    .line 369
    .line 370
    .line 371
    invoke-virtual {v0, v1}, Landroid/content/Context;->getColor(I)I

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 376
    .line 377
    .line 378
    move-result-object v0

    .line 379
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 380
    .line 381
    .line 382
    iput-object v0, v2, Lcom/apple/android/music/n;->H:Ljava/lang/Integer;

    .line 383
    .line 384
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 385
    .line 386
    .line 387
    iget-object v0, p1, LQ7/e;->b:Ljava/lang/String;

    .line 388
    .line 389
    iput-object v0, v2, Lcom/apple/android/music/n;->L:Ljava/lang/String;

    .line 390
    .line 391
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 392
    .line 393
    .line 394
    iget-object v0, p1, LQ7/e;->d:Ljava/lang/String;

    .line 395
    .line 396
    iput-object v0, v2, Lcom/apple/android/music/n;->M:Ljava/lang/String;

    .line 397
    .line 398
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 399
    .line 400
    .line 401
    iget-object v0, p1, LQ7/e;->e:Ljava/lang/String;

    .line 402
    .line 403
    iput-object v0, v2, Lcom/apple/android/music/n;->Q:Ljava/lang/String;

    .line 404
    .line 405
    new-instance v0, LJ4/x2;

    .line 406
    .line 407
    invoke-direct {v0, p1, p0}, LJ4/x2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 411
    .line 412
    .line 413
    new-instance v1, Lcom/airbnb/epoxy/q0;

    .line 414
    .line 415
    invoke-direct {v1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 416
    .line 417
    .line 418
    iput-object v1, v2, Lcom/apple/android/music/n;->T:Lcom/airbnb/epoxy/q0;

    .line 419
    .line 420
    new-instance v0, LNd/j;

    .line 421
    .line 422
    invoke-direct {v0, p0, p1}, LNd/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 426
    .line 427
    .line 428
    new-instance p1, Lcom/airbnb/epoxy/q0;

    .line 429
    .line 430
    invoke-direct {p1, v0}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    .line 431
    .line 432
    .line 433
    iput-object p1, v2, Lcom/apple/android/music/n;->U:Lcom/airbnb/epoxy/q0;

    .line 434
    .line 435
    new-instance p1, LA/e;

    .line 436
    .line 437
    const/4 v0, 0x5

    .line 438
    invoke-direct {p1, v0}, LA/e;-><init>(I)V

    .line 439
    .line 440
    .line 441
    iput-object p1, v2, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 442
    .line 443
    invoke-interface {p0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 444
    .line 445
    .line 446
    return-void
.end method

.method private static final buildBannerModel$lambda$36$lambda$33(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/n;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 6

    .line 1
    iget-object p2, p0, LQ7/e;->g:Loi/a;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 9
    .line 10
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 11
    .line 12
    const-string v3, "GetStarted"

    .line 13
    .line 14
    const-string v4, "mli_start"

    .line 15
    .line 16
    iget-object v5, p0, LQ7/e;->j:Ljava/lang/String;

    .line 17
    .line 18
    move-object v0, p1

    .line 19
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->logMetricsClickEvent(Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->actionBannerViewModel:Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->dismissBanner()V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method private static final buildBannerModel$lambda$36$lambda$34(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;LQ7/e;Lcom/apple/android/music/n;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 8

    .line 1
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 2
    .line 3
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 4
    .line 5
    const/16 v6, 0x10

    .line 6
    .line 7
    const/4 v7, 0x0

    .line 8
    const-string v3, "Close"

    .line 9
    .line 10
    const-string v4, "mli_start"

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    move-object v0, p0

    .line 14
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->logMetricsClickEvent$default(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p1, LQ7/e;->h:Loi/a;

    .line 18
    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private static final buildBannerModel$lambda$36$lambda$35(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildBannerModel$lambda$39$lambda$38(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildBannerModel$lambda$41$lambda$40(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildBannerModel$lambda$45$lambda$42(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/M;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 8

    .line 1
    iget-object p2, p0, LQ7/e;->g:Loi/a;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 9
    .line 10
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 11
    .line 12
    const/16 v6, 0x10

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    iget-object v3, p0, LQ7/e;->i:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v4, p0, LQ7/e;->k:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    move-object v0, p1

    .line 21
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->logMetricsClickEvent$default(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private static final buildBannerModel$lambda$45$lambda$43(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/M;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 8

    .line 1
    iget-object p2, p0, LQ7/e;->h:Loi/a;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    :cond_0
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 9
    .line 10
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 11
    .line 12
    const/16 v6, 0x10

    .line 13
    .line 14
    const/4 v7, 0x0

    .line 15
    const-string v3, "Close"

    .line 16
    .line 17
    iget-object v4, p0, LQ7/e;->k:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    move-object v0, p1

    .line 21
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->logMetricsClickEvent$default(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private static final buildBannerModel$lambda$45$lambda$44(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildModels$lambda$14$lambda$13$lambda$11(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p3, p2, Lq8/z7;

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    check-cast p2, Lq8/z7;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p2, 0x0

    .line 11
    :goto_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    new-instance p3, Lcom/apple/android/music/library2/i;

    .line 14
    .line 15
    invoke-direct {p3, p0, p1}, Lcom/apple/android/music/library2/i;-><init>(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p2, Lq8/z7;->Y:Landroid/widget/ImageView;

    .line 19
    .line 20
    invoke-virtual {p0, p3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$14$lambda$13$lambda$11$lambda$10$lambda$9(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p3}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iget-object p2, p2, Lcom/airbnb/epoxy/f;->f:Lcom/airbnb/epoxy/h;

    .line 12
    .line 13
    iget-object p2, p2, Lcom/airbnb/epoxy/h;->a:LF/u;

    .line 14
    .line 15
    iget-wide v0, p1, Lcom/airbnb/epoxy/w;->a:J

    .line 16
    .line 17
    invoke-virtual {p2, v0, v1}, LF/u;->b(J)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Lcom/airbnb/epoxy/J;

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->itemTouchHelper:Landroidx/recyclerview/widget/p;

    .line 26
    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/p;->t(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p0, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 34
    .line 35
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 39
    return p0
.end method

.method private static final buildModels$lambda$14$lambda$13$lambda$12(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildModels$lambda$14$lambda$13$lambda$7(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->onLinkClicked(Lcom/apple/android/music/k0;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final buildModels$lambda$14$lambda$13$lambda$8(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/widget/CompoundButton;ZI)V
    .locals 0

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1, p3, p4}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->onLinkChecked(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static final buildModels$lambda$16$lambda$15(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildModels$lambda$24$lambda$23$lambda$22(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/w1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 7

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
    instance-of v0, p4, Lq8/Oe;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    check-cast p4, Lq8/Oe;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p4, p3

    .line 16
    :goto_1
    if-eqz p4, :cond_3

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p1, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 25
    .line 26
    invoke-virtual {p4, v0}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p0, p3, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    new-instance v1, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 37
    .line 38
    const/4 v6, 0x0

    .line 39
    const/4 v4, 0x0

    .line 40
    const/4 v5, 0x4

    .line 41
    move-object v3, p2

    .line 42
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    .line 43
    .line 44
    .line 45
    sget-object p2, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 46
    .line 47
    invoke-virtual {p2, v1}, Lcom/apple/android/music/common/N;->w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V

    .line 48
    .line 49
    .line 50
    :cond_2
    new-instance p2, Lcom/apple/android/music/library2/g;

    .line 51
    .line 52
    invoke-direct {p2, p1, p0, p5}, Lcom/apple/android/music/library2/g;-><init>(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 53
    .line 54
    .line 55
    iget-object p3, p4, Lq8/Oe;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 56
    .line 57
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 58
    .line 59
    .line 60
    new-instance p2, Lcom/apple/android/music/library2/h;

    .line 61
    .line 62
    invoke-direct {p2, p1, p0, p5}, Lcom/apple/android/music/library2/h;-><init>(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    return-void
.end method

.method private static final buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getViewCtrl()Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, p1, p3, p2, v0}, Lcom/apple/android/music/common/t0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private static final buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;->isAddMusicMode()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getViewCtrl()Lcom/apple/android/music/common/t0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p0, p1, p3, p2, v0}, Lcom/apple/android/music/common/t0;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0

    .line 30
    :cond_0
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method private static final buildModels$lambda$4$lambda$1(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/q0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->retryLibraryLoad:Loi/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private static final buildModels$lambda$4$lambda$2(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/q0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    invoke-virtual {p1, p2}, Lcom/apple/android/music/library2/LibraryViewModel;->setIgnoreAllLibraryImportUpdates(Z)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyProgressBannerChanged(Lcom/apple/android/music/library2/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static final buildModels$lambda$4$lambda$3(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildModels$lambda$6$lambda$5(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildPageTitleModel$lambda$31$lambda$25(III)I
    .locals 0

    .line 1
    return p0
.end method

.method private static final buildPageTitleModel$lambda$31$lambda$30(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/e0;Lcom/apple/android/music/f0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p3, p2, Lq8/o6;

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    check-cast p2, Lq8/o6;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p2, 0x0

    .line 11
    :goto_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    new-instance p3, Lcom/apple/android/music/common/activity/e;

    .line 14
    .line 15
    const/4 p4, 0x1

    .line 16
    invoke-direct {p3, p0, p4, p1}, Lcom/apple/android/music/common/activity/e;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p2, Lq8/o6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 20
    .line 21
    invoke-virtual {p0, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method private static final buildPageTitleModel$lambda$31$lambda$30$lambda$29$lambda$28(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/e0;Landroid/view/View;)V
    .locals 9

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/apple/android/music/library2/I;

    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    const/4 p2, 0x1

    .line 16
    iget-boolean p1, p1, Lcom/apple/android/music/library2/I;->b:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {v0, v1, p2, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->commitChangesToLibrarySections$default(Lcom/apple/android/music/library2/LibraryViewModel;Ljava/util/List;ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 27
    .line 28
    xor-int/lit8 v3, p1, 0x1

    .line 29
    .line 30
    const/16 v7, 0x8

    .line 31
    .line 32
    const/4 v8, 0x0

    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x0

    .line 36
    invoke-static/range {v2 .. v8}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged$default(Lcom/apple/android/music/library2/LibraryViewModel;ZZZZILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 41
    .line 42
    sget-object p1, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string p2, "generateState(...)"

    .line 49
    .line 50
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public static synthetic c(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/M;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildBannerModel$lambda$45$lambda$43(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/M;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildBannerModel$lambda$36$lambda$35(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic e(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildBannerModel$lambda$39$lambda$38(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildBannerModel$lambda$45$lambda$44(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic g(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getViewCtrl()Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewCtrl$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/t0;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic h(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildPageTitleModel$lambda$31$lambda$25(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic i(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$14$lambda$13$lambda$11(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$6$lambda$5(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic k(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/f0;Lcom/apple/android/music/f0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildPageTitleModel$lambda$31$lambda$30(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/e0;Lcom/apple/android/music/f0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$14$lambda$13$lambda$7(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final logMetricsClickEvent(Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->metricsProvider:LN8/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v7, 0x0

    .line 6
    const/4 v9, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    const/16 v10, 0x200

    .line 10
    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p2

    .line 13
    move-object v3, p3

    .line 14
    move-object v8, p4

    .line 15
    move-object/from16 v4, p5

    .line 16
    .line 17
    invoke-static/range {v0 .. v10}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public static synthetic logMetricsClickEvent$default(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 6

    .line 1
    if-nez p7, :cond_1

    .line 2
    .line 3
    and-int/lit8 p6, p6, 0x10

    .line 4
    .line 5
    if-eqz p6, :cond_0

    .line 6
    .line 7
    const/4 p5, 0x0

    .line 8
    :cond_0
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v2, p2

    .line 11
    move-object v3, p3

    .line 12
    move-object v4, p4

    .line 13
    move-object v5, p5

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->logMetricsClickEvent(Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 19
    .line 20
    const-string p1, "Super calls with default arguments not supported in this target, function: logMetricsClickEvent"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0
.end method

.method public static synthetic m(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic n(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/n;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 1

    .line 1
    move-object v0, p1

    .line 2
    move-object p1, p0

    .line 3
    move-object p0, v0

    .line 4
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildBannerModel$lambda$36$lambda$34(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;LQ7/e;Lcom/apple/android/music/n;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic o(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$14$lambda$13$lambda$12(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final onLinkChecked(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->numChecked:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-gt v0, v1, :cond_4

    .line 5
    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    instance-of p1, p0, Landroid/view/ContextThemeWrapper;

    .line 17
    .line 18
    const/4 p3, 0x0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    check-cast p0, Landroid/view/ContextThemeWrapper;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move-object p0, p3

    .line 25
    :goto_0
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    if-nez p0, :cond_3

    .line 32
    .line 33
    :cond_2
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    :cond_3
    new-instance p1, Landroidx/appcompat/app/d$a;

    .line 38
    .line 39
    invoke-direct {p1, p0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    const p0, 0x7f14061e

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p0}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 46
    .line 47
    .line 48
    const p0, 0x7f1407a7

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p0, p3}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_4
    :goto_1
    iget-object p2, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 60
    .line 61
    invoke-virtual {p2, p3}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->refreshHeaders()V

    .line 67
    .line 68
    .line 69
    iget-object p0, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 70
    .line 71
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 72
    .line 73
    if-ne p0, p1, :cond_5

    .line 74
    .line 75
    invoke-static {}, Lja/Y;->s()V

    .line 76
    .line 77
    .line 78
    :cond_5
    return-void
.end method

.method private final onLinkClicked(Lcom/apple/android/music/k0;Landroid/view/View;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq v0, v1, :cond_a

    .line 11
    .line 12
    new-instance v5, Landroid/os/Bundle;

    .line 13
    .line 14
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v3, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$b;->a:[I

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    aget v1, v3, v1

    .line 30
    .line 31
    :goto_0
    const-string v3, "intent_key_library_downloaded_music"

    .line 32
    .line 33
    const-string v4, "intent_destination_id"

    .line 34
    .line 35
    if-eq v1, v2, :cond_6

    .line 36
    .line 37
    const/4 v6, 0x2

    .line 38
    const/4 v7, 0x0

    .line 39
    if-eq v1, v6, :cond_3

    .line 40
    .line 41
    const v1, 0x7f0a06c8

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5, v4, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 48
    .line 49
    if-eq v0, v1, :cond_1

    .line 50
    .line 51
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 52
    .line 53
    if-ne v0, v1, :cond_2

    .line 54
    .line 55
    :cond_1
    move v7, v2

    .line 56
    :cond_2
    invoke-virtual {v5, v3, v7}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_3
    const v1, 0x7f0a06dd

    .line 61
    .line 62
    .line 63
    invoke-virtual {v5, v4, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 67
    .line 68
    if-eq v0, v1, :cond_4

    .line 69
    .line 70
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 71
    .line 72
    if-ne v0, v1, :cond_5

    .line 73
    .line 74
    :cond_4
    move v7, v2

    .line 75
    :cond_5
    invoke-virtual {v5, v3, v7}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_6
    const v1, 0x7f0a0071

    .line 80
    .line 81
    .line 82
    invoke-virtual {v5, v4, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->isDownloadedMusicMode()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_7

    .line 95
    .line 96
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 97
    .line 98
    new-instance v3, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$c;

    .line 99
    .line 100
    invoke-direct {v3, v1}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$c;-><init>(Le/i;)V

    .line 101
    .line 102
    .line 103
    new-instance v6, Landroidx/lifecycle/d0;

    .line 104
    .line 105
    sget-object v7, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 106
    .line 107
    const-class v8, Lcom/apple/android/music/common/ActivityViewModel;

    .line 108
    .line 109
    invoke-virtual {v7, v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    new-instance v8, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$d;

    .line 114
    .line 115
    invoke-direct {v8, v1}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$d;-><init>(Le/i;)V

    .line 116
    .line 117
    .line 118
    new-instance v9, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$e;

    .line 119
    .line 120
    invoke-direct {v9, v1}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$e;-><init>(Le/i;)V

    .line 121
    .line 122
    .line 123
    invoke-direct {v6, v7, v8, v3, v9}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v6}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->onLinkClicked$lambda$32(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 131
    .line 132
    const/16 v6, 0x46

    .line 133
    .line 134
    invoke-virtual {v1, v6, v3}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    :cond_7
    :goto_1
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    iget-object v3, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 142
    .line 143
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    const-string v3, "intent_key_library_detail_title"

    .line 152
    .line 153
    invoke-virtual {v5, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    iget-object v1, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 157
    .line 158
    invoke-virtual {v1}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    const-string v3, "intent_key_library_detail_pagetype_position"

    .line 163
    .line 164
    invoke-virtual {v5, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 165
    .line 166
    .line 167
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST:Lcom/apple/android/music/library/model/LibraryState;

    .line 168
    .line 169
    if-eq v0, v1, :cond_9

    .line 170
    .line 171
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC:Lcom/apple/android/music/library/model/LibraryState;

    .line 172
    .line 173
    if-ne v0, v1, :cond_8

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_8
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    new-instance v0, Lcom/apple/android/music/model/CommonHeaderCollectionItem;

    .line 181
    .line 182
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    iget-object p1, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 187
    .line 188
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-direct {v0, p1}, Lcom/apple/android/music/model/CommonHeaderCollectionItem;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-static {p0, v0}, Lcom/apple/android/music/metrics/b;->C(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 200
    .line 201
    .line 202
    goto :goto_3

    .line 203
    :cond_9
    :goto_2
    const-string p1, "intent_key_library_add_music"

    .line 204
    .line 205
    invoke-virtual {v5, p1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 206
    .line 207
    .line 208
    invoke-direct {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getViewCtrl()Lcom/apple/android/music/common/t0;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    iget p0, p0, Lcom/apple/android/music/common/r;->c:I

    .line 213
    .line 214
    const-string p1, "intent_key_playlist_track_count"

    .line 215
    .line 216
    invoke-virtual {v5, p1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 217
    .line 218
    .line 219
    :goto_3
    invoke-static {p2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    const p0, 0x7f0a02f3

    .line 224
    .line 225
    .line 226
    invoke-virtual {v5, v4, p0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 227
    .line 228
    .line 229
    move-result v4

    .line 230
    const/4 v6, 0x0

    .line 231
    const/4 v7, 0x0

    .line 232
    const/16 v8, 0xc

    .line 233
    .line 234
    invoke-static/range {v3 .. v8}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_a
    iget v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->numChecked:I

    .line 239
    .line 240
    if-gt v0, v2, :cond_c

    .line 241
    .line 242
    iget-object v0, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 243
    .line 244
    invoke-virtual {v0}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    if-nez v0, :cond_b

    .line 249
    .line 250
    goto :goto_4

    .line 251
    :cond_b
    new-instance p0, Landroidx/appcompat/app/d$a;

    .line 252
    .line 253
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    invoke-direct {p0, p1}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 258
    .line 259
    .line 260
    const p1, 0x7f14061e

    .line 261
    .line 262
    .line 263
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 264
    .line 265
    .line 266
    const p1, 0x7f1407a7

    .line 267
    .line 268
    .line 269
    const/4 p2, 0x0

    .line 270
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 271
    .line 272
    .line 273
    move-result-object p0

    .line 274
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    :cond_c
    :goto_4
    iget-object p2, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 279
    .line 280
    invoke-virtual {p2}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    xor-int/2addr v0, v2

    .line 285
    invoke-virtual {p2, v0}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 286
    .line 287
    .line 288
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 289
    .line 290
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->refreshHeaders()V

    .line 291
    .line 292
    .line 293
    iget-object p0, p1, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 294
    .line 295
    sget-object p1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 296
    .line 297
    if-ne p0, p1, :cond_d

    .line 298
    .line 299
    invoke-static {}, Lja/Y;->s()V

    .line 300
    .line 301
    .line 302
    :cond_d
    return-void
.end method

.method private static final onLinkClicked$lambda$32(Lai/k;)Lcom/apple/android/music/common/ActivityViewModel;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lai/k<",
            "+",
            "Lcom/apple/android/music/common/ActivityViewModel;",
            ">;)",
            "Lcom/apple/android/music/common/ActivityViewModel;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 6
    .line 7
    return-object p0
.end method

.method public static synthetic p(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/widget/CompoundButton;ZI)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$14$lambda$13$lambda$8(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Lcom/airbnb/epoxy/l$a;Landroid/widget/CompoundButton;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic q(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/e0;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildPageTitleModel$lambda$31$lambda$30$lambda$29$lambda$28(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/e0;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$16$lambda$15(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic s(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/q0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$4$lambda$1(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/q0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/n;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildBannerModel$lambda$36$lambda$33(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/n;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;)Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewCtrl_delegate$lambda$0(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;)Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic v(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$4$lambda$3(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final viewCtrl_delegate$lambda$0(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;)Lcom/apple/android/music/common/t0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->createViewController()Lcom/apple/android/music/common/t0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic w(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/q0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels$lambda$4$lambda$2(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/q0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(III)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildBannerModel$lambda$41$lambda$40(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic y(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/M;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildBannerModel$lambda$45$lambda$42(LQ7/e;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/M;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public buildModels(Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library2/I;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lcom/apple/android/music/library2/a;",
            "LQ7/e;",
            ")V"
        }
    .end annotation

    const/16 v0, 0x8

    const/4 v1, 0x1

    const/4 v2, 0x2

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildPageTitleModel(Lcom/apple/android/music/library2/I;)V

    if-eqz p4, :cond_0

    .line 3
    new-instance v3, Lcom/apple/android/music/q0;

    invoke-direct {v3}, Lcom/apple/android/music/q0;-><init>()V

    .line 4
    const-string v4, "library-update-banner"

    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 5
    iget-object v4, p4, Lcom/apple/android/music/library2/a;->a:Ljava/lang/String;

    .line 6
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 7
    iput-object v4, v3, Lcom/apple/android/music/q0;->k:Ljava/lang/String;

    .line 8
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 9
    iget-object v4, p4, Lcom/apple/android/music/library2/a;->b:Ljava/lang/Float;

    iput-object v4, v3, Lcom/apple/android/music/q0;->l:Ljava/lang/Float;

    .line 10
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 11
    iget-object v4, p4, Lcom/apple/android/music/library2/a;->c:Ljava/lang/String;

    iput-object v4, v3, Lcom/apple/android/music/q0;->x:Ljava/lang/String;

    .line 12
    new-instance v4, LJ4/m1;

    invoke-direct {v4, p0, v2}, LJ4/m1;-><init>(Ljava/lang/Object;I)V

    .line 13
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 14
    new-instance v5, Lcom/airbnb/epoxy/q0;

    invoke-direct {v5, v4}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    iput-object v5, v3, Lcom/apple/android/music/q0;->y:Lcom/airbnb/epoxy/q0;

    .line 15
    new-instance v4, LJ4/K;

    invoke-direct {v4, p0, v2}, LJ4/K;-><init>(Ljava/lang/Object;I)V

    .line 16
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 17
    new-instance v2, Lcom/airbnb/epoxy/q0;

    invoke-direct {v2, v4}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    iput-object v2, v3, Lcom/apple/android/music/q0;->H:Lcom/airbnb/epoxy/q0;

    .line 18
    new-instance v2, LJ4/w1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object v2, v3, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 20
    invoke-interface {p0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    :cond_0
    if-nez p4, :cond_2

    if-eqz p1, :cond_1

    .line 21
    iget-boolean p4, p1, Lcom/apple/android/music/library2/I;->b:Z

    if-ne p4, v1, :cond_1

    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {p0, p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->shouldShowActionBanner(LQ7/e;)Z

    move-result p4

    if-eqz p4, :cond_2

    .line 23
    invoke-direct {p0, p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildBannerModel(LQ7/e;)V

    goto :goto_1

    .line 24
    :cond_2
    :goto_0
    new-instance p4, Lcom/apple/android/music/V;

    invoke-direct {p4}, Lcom/apple/android/music/V;-><init>()V

    .line 25
    const-string p5, "header-divider"

    invoke-virtual {p4, p5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 26
    iget-object p5, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    invoke-virtual {p5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p5

    const v2, 0x7f07013a

    invoke-virtual {p5, v2}, Landroid/content/res/Resources;->getDimension(I)F

    move-result p5

    .line 27
    invoke-virtual {p4, p5}, Lcom/apple/android/music/V;->O(F)Lcom/apple/android/music/V;

    .line 28
    invoke-virtual {p4, p5}, Lcom/apple/android/music/V;->N(F)Lcom/apple/android/music/V;

    .line 29
    new-instance p5, LI3/d;

    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    .line 30
    iput-object p5, p4, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 31
    invoke-interface {p0, p4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    :goto_1
    const/4 p4, 0x0

    .line 32
    iput p4, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->numChecked:I

    const/4 p5, 0x0

    if-eqz p2, :cond_8

    .line 33
    move-object v2, p2

    check-cast v2, Ljava/lang/Iterable;

    .line 34
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v3, p4

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v5, v3, 0x1

    if-ltz v3, :cond_7

    check-cast v4, Lcom/apple/android/music/library/model/LibrarySections;

    if-nez v3, :cond_3

    .line 35
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getModelCountBuiltSoFar()I

    move-result v6

    iput v6, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->numModelsBeforeLibrarySections:I

    .line 36
    :cond_3
    invoke-virtual {v4}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    move-result v6

    if-eqz v6, :cond_4

    .line 37
    iget v6, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->numChecked:I

    add-int/2addr v6, v1

    iput v6, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->numChecked:I

    .line 38
    :cond_4
    new-instance v6, Lcom/apple/android/music/k0;

    invoke-direct {v6}, Lcom/apple/android/music/k0;-><init>()V

    .line 39
    invoke-virtual {v4}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    move-result v7

    invoke-virtual {v4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, "-"

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    .line 40
    invoke-virtual {v6, v7}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 41
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 42
    iput-object v4, v6, Lcom/apple/android/music/k0;->l:Lcom/apple/android/music/library/model/LibrarySections;

    .line 43
    invoke-static {p2}, Lbi/o;->s(Ljava/util/List;)I

    move-result v7

    if-ne v3, v7, :cond_5

    move v3, v1

    goto :goto_3

    :cond_5
    move v3, p4

    .line 44
    :goto_3
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 45
    iput-boolean v3, v6, Lcom/apple/android/music/k0;->x:Z

    if-eqz p1, :cond_6

    .line 46
    iget-boolean v3, p1, Lcom/apple/android/music/library2/I;->b:Z

    if-ne v3, v1, :cond_6

    move v3, v1

    goto :goto_4

    :cond_6
    move v3, p4

    .line 47
    :goto_4
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 48
    iput-boolean v3, v6, Lcom/apple/android/music/k0;->y:Z

    .line 49
    invoke-virtual {v4}, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled()Z

    move-result v3

    .line 50
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 51
    iput-boolean v3, v6, Lcom/apple/android/music/k0;->H:Z

    .line 52
    new-instance v3, LJ4/S;

    invoke-direct {v3, p0, v0}, LJ4/S;-><init>(Ljava/lang/Object;I)V

    .line 53
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 54
    new-instance v4, Lcom/airbnb/epoxy/q0;

    invoke-direct {v4, v3}, Lcom/airbnb/epoxy/q0;-><init>(Lcom/airbnb/epoxy/e0;)V

    iput-object v4, v6, Lcom/apple/android/music/k0;->M:Lcom/airbnb/epoxy/q0;

    .line 55
    new-instance v3, LG8/i;

    const/4 v4, 0x4

    invoke-direct {v3, p0, v4}, LG8/i;-><init>(Ljava/lang/Object;I)V

    .line 56
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 57
    new-instance v4, Lcom/airbnb/epoxy/p0;

    invoke-direct {v4, v3}, Lcom/airbnb/epoxy/p0;-><init>(Lcom/airbnb/epoxy/d0;)V

    iput-object v4, v6, Lcom/apple/android/music/k0;->Q:Lcom/airbnb/epoxy/p0;

    .line 58
    new-instance v3, LJ4/U;

    invoke-direct {v3, p0}, LJ4/U;-><init>(Ljava/lang/Object;)V

    .line 59
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 60
    iput-object v3, v6, Lcom/apple/android/music/k0;->k:Lcom/airbnb/epoxy/b0;

    .line 61
    new-instance v3, LJ3/r;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 62
    iput-object v3, v6, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 63
    invoke-interface {p0, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    move v3, v5

    goto/16 :goto_2

    .line 64
    :cond_7
    invoke-static {}, Lbi/o;->z()V

    throw p5

    :cond_8
    if-eqz p1, :cond_10

    .line 65
    iget-boolean p1, p1, Lcom/apple/android/music/library2/I;->b:Z

    if-nez p1, :cond_10

    .line 66
    move-object p1, p3

    check-cast p1, Ljava/util/Collection;

    if-eqz p1, :cond_a

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_9

    goto :goto_5

    .line 67
    :cond_9
    new-instance p1, Lcom/apple/android/music/F0;

    invoke-direct {p1}, Lcom/apple/android/music/F0;-><init>()V

    .line 68
    const-string p2, "librarySection:RECENTLY_ADDED:title"

    invoke-virtual {p1, p2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 69
    new-instance p2, Landroid/text/SpannableString;

    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getRecentsSectionTitle()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p2, v2}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    invoke-virtual {p1, p2}, Lcom/apple/android/music/F0;->O(Landroid/text/SpannableString;)Lcom/apple/android/music/F0;

    .line 70
    new-instance p2, LI/W;

    invoke-direct {p2, v0}, LI/W;-><init>(I)V

    .line 71
    iput-object p2, p1, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 72
    invoke-interface {p0, p1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    :cond_a
    :goto_5
    if-eqz p3, :cond_b

    .line 73
    invoke-interface {p3}, Ljava/util/List;->size()I

    :cond_b
    if-eqz p3, :cond_10

    .line 74
    check-cast p3, Ljava/lang/Iterable;

    .line 75
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_10

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 76
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object p3

    if-eqz p3, :cond_c

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    goto :goto_7

    :cond_c
    const-wide/16 v2, -0x1

    .line 77
    :goto_7
    iget-object p3, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->liveImageUrlsMap:Landroid/util/LruCache;

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/lifecycle/MutableLiveData;

    if-nez p3, :cond_d

    .line 78
    new-instance p3, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {p3}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 79
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->liveImageUrlsMap:Landroid/util/LruCache;

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v0, v2, p3}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    :cond_d
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 81
    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 82
    :cond_e
    new-instance v0, Lcom/apple/android/music/w1;

    invoke-direct {v0}, Lcom/apple/android/music/w1;-><init>()V

    .line 83
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v2

    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "type:"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ":pid:"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 84
    invoke-virtual {v0, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 85
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    move-result-object v2

    .line 86
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 87
    iput-object v2, v0, Lcom/apple/android/music/w1;->M:Ljava/lang/String;

    .line 88
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 89
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 90
    iput-object v2, v0, Lcom/apple/android/music/w1;->W:Ljava/lang/Integer;

    .line 91
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 92
    iput-object p3, v0, Lcom/apple/android/music/w1;->y:Landroidx/lifecycle/MutableLiveData;

    .line 93
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    move-result v2

    .line 94
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 95
    iput-boolean v2, v0, Lcom/apple/android/music/w1;->Y:Z

    .line 96
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isExplicit()Z

    move-result v2

    .line 97
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 98
    iput-boolean v2, v0, Lcom/apple/android/music/w1;->Z:Z

    .line 99
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    move-result v2

    .line 100
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 101
    iput v2, v0, Lcom/apple/android/music/w1;->X:F

    .line 102
    iget-object v2, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->bindingComp:Lq8/W2;

    invoke-virtual {p2, p5, p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v3

    invoke-virtual {v2, v3}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 103
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 104
    iput-object v2, v0, Lcom/apple/android/music/w1;->Q:Ljava/lang/Integer;

    .line 105
    invoke-static {p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object v2

    .line 106
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 107
    iput-object v2, v0, Lcom/apple/android/music/w1;->H:Ljava/lang/String;

    .line 108
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_f

    move v2, v1

    goto :goto_8

    :cond_f
    move v2, p4

    .line 109
    :goto_8
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 110
    iput-boolean v2, v0, Lcom/apple/android/music/w1;->L:Z

    .line 111
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v2

    .line 112
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 113
    iput-object v2, v0, Lcom/apple/android/music/w1;->U:Ljava/lang/String;

    .line 114
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    move-result-object v2

    .line 115
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 116
    iput-object v2, v0, Lcom/apple/android/music/w1;->V:Ljava/lang/String;

    .line 117
    new-instance v2, Lcom/apple/android/music/library2/k;

    invoke-direct {v2, p2, p0, p3}, Lcom/apple/android/music/library2/k;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Landroidx/lifecycle/MutableLiveData;)V

    .line 118
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 119
    iput-object v2, v0, Lcom/apple/android/music/w1;->k:Lcom/airbnb/epoxy/b0;

    .line 120
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto/16 :goto_6

    :cond_10
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/library2/I;

    check-cast p2, Ljava/util/List;

    check-cast p3, Ljava/util/List;

    check-cast p4, Lcom/apple/android/music/library2/a;

    check-cast p5, LQ7/e;

    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->buildModels(Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V

    return-void
.end method

.method public buildPageTitleModel(Lcom/apple/android/music/library2/I;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/f0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/f0;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "header"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object v2, p1, Lcom/apple/android/music/library2/I;->a:Ljava/lang/String;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v2, v1

    .line 18
    :goto_0
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 19
    .line 20
    .line 21
    iput-object v2, v0, Lcom/apple/android/music/f0;->x:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz p1, :cond_4

    .line 24
    .line 25
    invoke-static {}, LF9/o;->t()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_1
    iget-boolean v2, p1, Lcom/apple/android/music/library2/I;->d:Z

    .line 33
    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    iget-boolean v2, p1, Lcom/apple/android/music/library2/I;->b:Z

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    iget-boolean p1, p1, Lcom/apple/android/music/library2/I;->c:Z

    .line 42
    .line 43
    if-nez p1, :cond_4

    .line 44
    .line 45
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const v1, 0x7f14059e

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    :goto_1
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 60
    .line 61
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const v1, 0x7f1405d8

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :cond_4
    :goto_2
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 73
    .line 74
    .line 75
    iput-object v1, v0, Lcom/apple/android/music/f0;->y:Ljava/lang/String;

    .line 76
    .line 77
    new-instance p1, LJ3/k;

    .line 78
    .line 79
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object p1, v0, Lcom/airbnb/epoxy/w;->h:Lcom/airbnb/epoxy/w$b;

    .line 83
    .line 84
    new-instance p1, Lcom/apple/android/music/library2/j;

    .line 85
    .line 86
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library2/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 90
    .line 91
    .line 92
    iput-object p1, v0, Lcom/apple/android/music/f0;->k:Lcom/apple/android/music/library2/j;

    .line 93
    .line 94
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public createViewController()Lcom/apple/android/music/common/t0;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/library2/m;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0}, Lcom/apple/android/music/library2/m;-><init>(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final getContext()Le/i;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemTouchHelper()Landroidx/recyclerview/widget/p;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->itemTouchHelper:Landroidx/recyclerview/widget/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNumModelsBeforeLibrarySections()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->numModelsBeforeLibrarySections:I

    .line 2
    .line 3
    return p0
.end method

.method public getRecentsSectionTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->context:Le/i;

    .line 2
    .line 3
    const v0, 0x7f140861

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "getString(...)"

    .line 11
    .line 12
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public final getRetryLibraryLoad()Loi/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->retryLibraryLoad:Loi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getViewLifecycleOwner()Landroidx/lifecycle/C;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewLifecycleOwner:Landroidx/lifecycle/C;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getViewModel()Lcom/apple/android/music/library2/LibraryViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->viewModel:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setItemTouchHelper(Landroidx/recyclerview/widget/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->itemTouchHelper:Landroidx/recyclerview/widget/p;

    .line 2
    .line 3
    return-void
.end method

.method public final setNumModelsBeforeLibrarySections(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->numModelsBeforeLibrarySections:I

    .line 2
    .line 3
    return-void
.end method

.method public final setRetryLibraryLoad(Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->retryLibraryLoad:Loi/a;

    .line 2
    .line 3
    return-void
.end method

.method public shouldShowActionBanner(LQ7/e;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p1, LQ7/e;->a:LQ7/e$a;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    :goto_0
    if-nez p0, :cond_1

    .line 8
    .line 9
    const/4 p0, -0x1

    .line 10
    goto :goto_1

    .line 11
    :cond_1
    sget-object p1, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController$b;->b:[I

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    aget p0, p1, p0

    .line 18
    .line 19
    :goto_1
    const/4 p1, 0x1

    .line 20
    if-eq p0, p1, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-eq p0, v0, :cond_2

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    if-eq p0, v0, :cond_2

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    if-eq p0, v0, :cond_2

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    return p0

    .line 33
    :cond_2
    return p1
.end method
