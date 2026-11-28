.class public final Lcom/apple/android/music/search2/SearchLandingEpoxyController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search2/SearchLandingEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "Ljava/util/ArrayList<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000f\n\u0002\u0010#\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005*\u0001Y\u0008\u0007\u0018\u0000 a20\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u0001:\u0001bB!\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJC\u0010\u0012\u001a\u00020\u00112\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u0014\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J9\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010\u0017\u001a\u0006\u0012\u0002\u0008\u00030\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u000c\u0010\u001a\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0016H\u0014\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00112\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008 \u0010!J\r\u0010\"\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0014\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0014\u00a2\u0006\u0004\u0008(\u0010\'J!\u0010*\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010)H\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u001f\u0010/\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008/\u00100J\u001f\u00104\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00072\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u00084\u00105J\u001f\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u00087\u00108J\u0019\u0010<\u001a\u00020;2\u0008\u0010:\u001a\u0004\u0018\u000109H\u0002\u00a2\u0006\u0004\u0008<\u0010=J\u001b\u0010>\u001a\u00020\u00112\n\u0010\u0017\u001a\u0006\u0012\u0002\u0008\u00030\u0016H\u0002\u00a2\u0006\u0004\u0008>\u0010?R\u0016\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010@R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010AR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR*\u0010E\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR$\u0010G\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008G\u0010D\u001a\u0004\u0008H\u0010I\"\u0004\u0008J\u0010!R!\u0010P\u001a\u0008\u0012\u0004\u0012\u00020$0K8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008L\u0010M\u001a\u0004\u0008N\u0010OR.\u0010S\u001a\u0004\u0018\u00010Q2\u0008\u0010R\u001a\u0004\u0018\u00010Q8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008S\u0010T\u001a\u0004\u0008U\u0010V\"\u0004\u0008W\u0010XR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008_\u0010`\u00a8\u0006c"
    }
    d2 = {
        "Lcom/apple/android/music/search2/SearchLandingEpoxyController;",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "Ljava/util/ArrayList;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lkotlin/collections/ArrayList;",
        "",
        "",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/search2/SearchLandingViewModel;",
        "viewModel",
        "LGa/c;",
        "mViewCtrl",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/search2/SearchLandingViewModel;LGa/c;)V",
        "searchLandingItems",
        "idsToRecommendationId",
        "",
        "buildModels",
        "(Ljava/util/ArrayList;Ljava/util/Map;)V",
        "Lcom/airbnb/epoxy/J;",
        "holder",
        "Lcom/airbnb/epoxy/w;",
        "boundModel",
        "",
        "position",
        "previouslyBoundModel",
        "onModelBound",
        "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V",
        "getItemCount",
        "()I",
        "searchUpsell",
        "logSearchUpsellImpressions",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "logDisplayDurationTimes",
        "()V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "",
        "getSearchUpsellItem",
        "(Ljava/util/List;)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Landroid/view/View;",
        "view",
        "clickField",
        "searchUpsellBuyOfferClick",
        "(Landroid/view/View;Ljava/lang/String;)V",
        "context",
        "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
        "offer",
        "logClickEvent",
        "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V",
        "mediaEntity",
        "logTitleImpression",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V",
        "Lcom/apple/android/music/model/CollectionItemView;",
        "item",
        "",
        "isConcertHost",
        "(Lcom/apple/android/music/model/CollectionItemView;)Z",
        "logImpressions",
        "(Lcom/airbnb/epoxy/w;)V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/search2/SearchLandingViewModel;",
        "LGa/c;",
        "mRecommendation",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mLandingSearchItems",
        "Ljava/util/ArrayList;",
        "mSearchUpsell",
        "getMSearchUpsell",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setMSearchUpsell",
        "",
        "mImpressionRecyclerViews$delegate",
        "Lai/k;",
        "getMImpressionRecyclerViews",
        "()Ljava/util/Set;",
        "mImpressionRecyclerViews",
        "LN8/d;",
        "logger",
        "impressionLogger",
        "LN8/d;",
        "getImpressionLogger",
        "()LN8/d;",
        "setImpressionLogger",
        "(LN8/d;)V",
        "com/apple/android/music/search2/SearchLandingEpoxyController$b",
        "mRecyclerViewAttachStateChangeListener",
        "Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;",
        "categoriesParentId",
        "Ljava/lang/String;",
        "Lcom/airbnb/epoxy/M;",
        "visibilityTracker",
        "Lcom/airbnb/epoxy/M;",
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

.field public static final Companion:Lcom/apple/android/music/search2/SearchLandingEpoxyController$a;

.field public static final LOADER_FORCE_SHOW:Ljava/lang/String; = "force_show_loader"

.field public static final LOADER_HIDE_NO_REFRESH_DATA:Ljava/lang/String; = "hide_loader_dont_refresh_data"

.field private static final TAG:Ljava/lang/String; = "SearchLandingEpoxyController"


# instance fields
.field private categoriesParentId:Ljava/lang/String;

.field private impressionLogger:LN8/d;

.field private final mCtx:Landroid/content/Context;

.field private final mImpressionRecyclerViews$delegate:Lai/k;

.field private mLandingSearchItems:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private mRecommendation:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;

.field private mSearchUpsell:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private final mViewCtrl:LGa/c;

.field private final viewModel:Lcom/apple/android/music/search2/SearchLandingViewModel;

.field private final visibilityTracker:Lcom/airbnb/epoxy/M;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/search2/SearchLandingEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->Companion:Lcom/apple/android/music/search2/SearchLandingEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/search2/SearchLandingViewModel;LGa/c;)V
    .locals 1

    .line 1
    const-string v0, "viewModel"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mViewCtrl"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->viewModel:Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mViewCtrl:LGa/c;

    .line 19
    .line 20
    new-instance p1, LK/C0;

    .line 21
    .line 22
    const/4 p2, 0x3

    .line 23
    invoke-direct {p1, p2}, LK/C0;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mImpressionRecyclerViews$delegate:Lai/k;

    .line 31
    .line 32
    new-instance p1, Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;-><init>(Lcom/apple/android/music/search2/SearchLandingEpoxyController;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;

    .line 38
    .line 39
    new-instance p1, Lcom/airbnb/epoxy/M;

    .line 40
    .line 41
    invoke-direct {p1}, Lcom/airbnb/epoxy/M;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->visibilityTracker:Lcom/airbnb/epoxy/M;

    .line 45
    .line 46
    return-void
.end method

.method public static synthetic a()Ljava/util/Set;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mImpressionRecyclerViews_delegate$lambda$0()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getMImpressionRecyclerViews(Lcom/apple/android/music/search2/SearchLandingEpoxyController;)Ljava/util/Set;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getMImpressionRecyclerViews()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/a$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->onModelBound$lambda$20(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/a$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$14$lambda$13$lambda$12$lambda$11(Ljava/util/List;Lcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/Y0;Lcom/airbnb/epoxy/l$a;)V
    .locals 2

    .line 1
    check-cast p0, Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 p2, 0x0

    .line 8
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_2

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    add-int/lit8 v0, p2, 0x1

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    if-ltz p2, :cond_1

    .line 22
    .line 23
    check-cast p3, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    iget-object p2, p1, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->impressionLogger:LN8/d;

    .line 26
    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    invoke-virtual {p2, p3, v1}, LN8/d;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    move p2, v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-static {}, Lbi/o;->z()V

    .line 35
    .line 36
    .line 37
    throw v1

    .line 38
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$14$lambda$13$lambda$12$lambda$7$lambda$5(Lkotlin/jvm/internal/D;IIILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    iget p0, p0, Lkotlin/jvm/internal/D;->a:I

    .line 2
    .line 3
    mul-int/2addr p1, p2

    .line 4
    add-int/2addr p1, p0

    .line 5
    add-int/2addr p1, p3

    .line 6
    iget-object p0, p4, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mViewCtrl:LGa/c;

    .line 7
    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-virtual {p0, p5, p6, p1, p2}, LGa/c;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private static final buildModels$lambda$14$lambda$13$lambda$12$lambda$9(Ljava/util/List;Lkotlin/jvm/internal/D;IILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/Y0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 2

    .line 1
    check-cast p0, Ljava/lang/Iterable;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 p5, 0x0

    .line 8
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result p6

    .line 12
    if-eqz p6, :cond_1

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p6

    .line 18
    add-int/lit8 p7, p5, 0x1

    .line 19
    .line 20
    if-ltz p5, :cond_0

    .line 21
    .line 22
    check-cast p6, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    iget v0, p1, Lkotlin/jvm/internal/D;->a:I

    .line 25
    .line 26
    mul-int v1, p2, p3

    .line 27
    .line 28
    add-int/2addr v1, v0

    .line 29
    add-int/2addr v1, p5

    .line 30
    invoke-direct {p4, p6, v1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->logTitleImpression(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 31
    .line 32
    .line 33
    move p5, p7

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-static {}, Lbi/o;->z()V

    .line 36
    .line 37
    .line 38
    const/4 p0, 0x0

    .line 39
    throw p0

    .line 40
    :cond_1
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/o$a;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->onModelBound$lambda$15(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/o$a;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ljava/util/List;Lcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/Y0;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->buildModels$lambda$14$lambda$13$lambda$12$lambda$11(Ljava/util/List;Lcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/Y0;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Ljava/util/List;Lkotlin/jvm/internal/D;IILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/Y0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->buildModels$lambda$14$lambda$13$lambda$12$lambda$9(Ljava/util/List;Lkotlin/jvm/internal/D;IILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/Y0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lkotlin/jvm/internal/D;IIILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->buildModels$lambda$14$lambda$13$lambda$12$lambda$7$lambda$5(Lkotlin/jvm/internal/D;IIILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/a$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->onModelBound$lambda$17(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/a$a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getMImpressionRecyclerViews()Ljava/util/Set;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mImpressionRecyclerViews$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/Set;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getSearchUpsellItem(Ljava/util/List;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    sget-object p0, LQb/a;->a:LQb/a;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, LQb/a;->j()Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-nez p0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Lcom/apple/android/music/mediaapi/models/Type;->MARKETING_ITEMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-static {v0, v1, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    return-object p1

    .line 54
    :cond_1
    const/4 p0, 0x0

    .line 55
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/android/music/search2/SearchLandingEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->onModelBound$lambda$18(Lcom/apple/android/music/search2/SearchLandingEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/apple/android/music/search2/SearchLandingEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->onModelBound$lambda$16(Lcom/apple/android/music/search2/SearchLandingEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final isConcertHost(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x10

    .line 9
    .line 10
    if-ne v0, v1, :cond_2

    .line 11
    .line 12
    instance-of v0, p1, Lcom/apple/android/music/model/Link;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    check-cast p1, Lcom/apple/android/music/model/Link;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/model/Link;->getUrl()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    const-string v0, "concerts"

    .line 37
    .line 38
    invoke-static {p1, v0, p0}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    :cond_2
    :goto_0
    return p0
.end method

.method private final logClickEvent(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V
    .locals 11

    .line 1
    new-instance v9, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v9}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getPlacementType()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const-string v0, "placementType"

    .line 19
    .line 20
    invoke-interface {v9, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getPlacement()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    const-string v0, "placement"

    .line 36
    .line 37
    invoke-interface {v9, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-eqz p0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getChannelPartner()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    const-string v0, "channelPartner"

    .line 53
    .line 54
    invoke-interface {v9, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    :cond_2
    const-string p0, "upsellType"

    .line 58
    .line 59
    const-string v0, "generic"

    .line 60
    .line 61
    invoke-interface {v9, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    new-instance p0, Ljava/util/LinkedHashMap;

    .line 65
    .line 66
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const/4 v1, 0x0

    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getMarketingItemId()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    move-object v0, v1

    .line 82
    :goto_0
    const-string v2, "marketingItemId"

    .line 83
    .line 84
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getMessageId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    if-eqz v0, :cond_4

    .line 98
    .line 99
    const-string v2, "messageId"

    .line 100
    .line 101
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    :cond_4
    const-string v0, "marketing"

    .line 105
    .line 106
    invoke-interface {v9, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    instance-of p0, p1, LN8/q;

    .line 110
    .line 111
    if-eqz p0, :cond_6

    .line 112
    .line 113
    move-object v0, p1

    .line 114
    check-cast v0, LN8/q;

    .line 115
    .line 116
    move-object p0, v1

    .line 117
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->posterItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 118
    .line 119
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 120
    .line 121
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    if-eqz p1, :cond_5

    .line 126
    .line 127
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getTargetId()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    :cond_5
    move-object v3, p0

    .line 132
    const/4 v7, 0x0

    .line 133
    const/4 v8, 0x0

    .line 134
    const/4 v4, 0x0

    .line 135
    const/4 v5, 0x0

    .line 136
    const/4 v6, 0x0

    .line 137
    const/16 v10, 0x1f0

    .line 138
    .line 139
    invoke-static/range {v0 .. v10}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 140
    .line 141
    .line 142
    :cond_6
    return-void
.end method

.method private final logImpressions(Lcom/airbnb/epoxy/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LFa/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LFa/b;

    .line 6
    .line 7
    iget-object p1, p1, LFa/a;->k:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->logSearchUpsellImpressions(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private final logTitleImpression(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 3

    .line 1
    new-instance v0, LN8/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN8/c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iput-object v1, v0, LN8/c$b;->a:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-static {p1, v1, v2, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-direct {p0, v2}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->isConcertHost(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const-string v2, "Category"

    .line 25
    .line 26
    iput-object v2, v0, LN8/c$b;->b:Ljava/lang/String;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const-string v2, "SearchLandingItem"

    .line 30
    .line 31
    iput-object v2, v0, LN8/c$b;->b:Ljava/lang/String;

    .line 32
    .line 33
    :goto_0
    iput p2, v0, LN8/c$b;->d:I

    .line 34
    .line 35
    invoke-static {p1}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    iput-object p2, v0, LN8/c$b;->h:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iput-object p2, v0, LN8/c$b;->n:Ljava/lang/String;

    .line 46
    .line 47
    sget-object p2, LN8/c;->Companion:LN8/c$c;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    instance-of p1, p1, Lcom/apple/android/music/mediaapi/models/AppleCurator;

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    const-string v1, "Genre"

    .line 57
    .line 58
    :cond_1
    iput-object v1, v0, LN8/c$b;->i:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 61
    .line 62
    .line 63
    move-result-wide p1

    .line 64
    invoke-virtual {v0, p1, p2}, LN8/c$b;->b(J)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, LN8/c$b;->a()LN8/c;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object p2, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->impressionLogger:LN8/d;

    .line 72
    .line 73
    if-eqz p2, :cond_3

    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->categoriesParentId:Ljava/lang/String;

    .line 76
    .line 77
    if-nez p0, :cond_2

    .line 78
    .line 79
    const-string p0, "0"

    .line 80
    .line 81
    :cond_2
    invoke-virtual {p2, p1, p0}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    return-void
.end method

.method private static final mImpressionRecyclerViews_delegate$lambda$0()Ljava/util/Set;
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static final onModelBound$lambda$15(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/o$a;ILandroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mViewCtrl:LGa/c;

    .line 2
    .line 3
    new-instance p3, Lcom/apple/android/music/mediaapi/models/Curator;

    .line 4
    .line 5
    invoke-direct {p3}, Lcom/apple/android/music/mediaapi/models/Curator;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, LFa/o$a;->a:Landroidx/appcompat/widget/SearchView;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p3, p1, p2, v0}, LGa/c;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const-string p0, "searchView"

    .line 18
    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw v0
.end method

.method private static final onModelBound$lambda$16(Lcom/apple/android/music/search2/SearchLandingEpoxyController;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "artwork"

    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->searchUpsellBuyOfferClick(Landroid/view/View;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final onModelBound$lambda$17(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/a$a;Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mSearchUpsell:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->viewModel:Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/search2/SearchLandingViewModel;->setSearchNonSubscriberUpsellVisible(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mViewCtrl:LGa/c;

    .line 13
    .line 14
    iget-object p1, p1, LFa/a$a;->f:Landroid/widget/ImageView;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v0, p2, p1, v2}, LGa/c;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mSearchUpsell:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide p0

    .line 29
    sget-object p2, Lja/M0;->a:Lja/M0;

    .line 30
    .line 31
    monitor-enter p2

    .line 32
    :try_start_0
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lja/M0;->f:Ljava/lang/Long;

    .line 37
    .line 38
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    monitor-exit p2

    .line 41
    invoke-static {}, Lja/M0;->c()Lja/E0;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    sget-object v0, Lja/M0;->c:LO2/e$a;

    .line 46
    .line 47
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p2, v0, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    monitor-exit p2

    .line 57
    throw p0

    .line 58
    :cond_1
    const-string p0, "closeButton"

    .line 59
    .line 60
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v1
.end method

.method private static final onModelBound$lambda$18(Lcom/apple/android/music/search2/SearchLandingEpoxyController;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "cta"

    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->searchUpsellBuyOfferClick(Landroid/view/View;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final onModelBound$lambda$20(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/a$a;Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mSearchUpsell:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const-string v1, "link"

    .line 19
    .line 20
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    new-instance v2, Landroid/os/Bundle;

    .line 29
    .line 30
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v3, "offerType"

    .line 34
    .line 35
    invoke-virtual {v2, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const-string v1, "offer"

    .line 39
    .line 40
    invoke-virtual {v2, v1, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mViewCtrl:LGa/c;

    .line 44
    .line 45
    invoke-virtual {p1}, LFa/a$a;->b()Landroid/widget/TextView;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, p2, p1, v2}, LGa/c;->z0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/os/Bundle;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method private final searchUpsellBuyOfferClick(Landroid/view/View;Ljava/lang/String;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mSearchUpsell:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "offer"

    .line 12
    .line 13
    const-string v3, "offerType"

    .line 14
    .line 15
    const-string v4, "getContext(...)"

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Map;->size()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v5, 0x2

    .line 30
    if-ne v1, v5, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    const-string v5, "buy"

    .line 45
    .line 46
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 51
    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    iget-object v6, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->viewModel:Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 55
    .line 56
    invoke-virtual {v6}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    new-instance v7, Lcom/apple/android/music/common/T0;

    .line 61
    .line 62
    sget-object v8, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 63
    .line 64
    new-instance v9, Ljava/lang/Throwable;

    .line 65
    .line 66
    const-string v10, "force_show_loader"

    .line 67
    .line 68
    invoke-direct {v9, v10}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const/4 v10, 0x0

    .line 72
    invoke-direct {v7, v8, v10, v9}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v6, v7}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object v6, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->viewModel:Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 79
    .line 80
    invoke-virtual {v6, v1}, Lcom/apple/android/music/search2/SearchLandingViewModel;->purchaseSubscription(Lcom/apple/android/music/mediaapi/models/internals/Offer;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-static {v6, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-direct {p0, v6, v1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->logClickEvent(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V

    .line 91
    .line 92
    .line 93
    new-instance v4, Landroid/os/Bundle;

    .line 94
    .line 95
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4, v3, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4, v2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 102
    .line 103
    .line 104
    const-string v1, "clickField"

    .line 105
    .line 106
    invoke-virtual {v4, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mViewCtrl:LGa/c;

    .line 110
    .line 111
    invoke-virtual {p0, v0, p1, v4}, LGa/c;->z0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/os/Bundle;)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    if-eqz p2, :cond_2

    .line 120
    .line 121
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    if-eqz p2, :cond_2

    .line 126
    .line 127
    invoke-interface {p2}, Ljava/util/Map;->size()I

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    const/4 v1, 0x1

    .line 132
    if-ne p2, v1, :cond_2

    .line 133
    .line 134
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    if-eqz p2, :cond_2

    .line 139
    .line 140
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    if-eqz p2, :cond_2

    .line 145
    .line 146
    const-string v1, "link"

    .line 147
    .line 148
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 153
    .line 154
    if-eqz p2, :cond_2

    .line 155
    .line 156
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-direct {p0, v5, p2}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->logClickEvent(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V

    .line 164
    .line 165
    .line 166
    new-instance v4, Landroid/os/Bundle;

    .line 167
    .line 168
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v4, v3, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4, v2, p2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 175
    .line 176
    .line 177
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mViewCtrl:LGa/c;

    .line 178
    .line 179
    invoke-virtual {p0, v0, p1, v4}, LGa/c;->z0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/os/Bundle;)V

    .line 180
    .line 181
    .line 182
    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/ArrayList;

    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->buildModels(Ljava/util/ArrayList;Ljava/util/Map;)V

    return-void
.end method

.method public buildModels(Ljava/util/ArrayList;Ljava/util/Map;)V
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v5, p0

    move-object/from16 v0, p1

    const/4 v8, 0x1

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 3
    :cond_0
    iget-object v1, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mViewCtrl:LGa/c;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v1, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mViewCtrl:LGa/c;

    move-object/from16 v2, p2

    .line 5
    iput-object v2, v1, LGa/c;->X:Ljava/util/Map;

    .line 6
    invoke-direct/range {p0 .. p1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getSearchUpsellItem(Ljava/util/List;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v1

    iput-object v1, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mSearchUpsell:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz v1, :cond_1

    if-eqz v0, :cond_1

    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 8
    :cond_1
    iput-object v0, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mLandingSearchItems:Ljava/util/ArrayList;

    .line 9
    iget-object v0, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    const/4 v9, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    if-eqz v0, :cond_2

    const v1, 0x7f050015

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v0

    if-ne v0, v8, :cond_2

    move v0, v8

    goto :goto_0

    :cond_2
    move v0, v9

    .line 10
    :goto_0
    new-instance v1, Lkotlin/jvm/internal/D;

    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    const/4 v2, 0x0

    const/4 v10, 0x0

    if-nez v0, :cond_4

    .line 11
    new-instance v0, Lcom/apple/android/music/x0;

    invoke-direct {v0}, Lcom/apple/android/music/x0;-><init>()V

    .line 12
    const-string v3, "header"

    invoke-virtual {v0, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 13
    iget-object v3, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    if-eqz v3, :cond_3

    const v4, 0x7f1408ce

    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    goto :goto_1

    :cond_3
    move-object v3, v10

    .line 14
    :goto_1
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 15
    iput-object v3, v0, Lcom/apple/android/music/x0;->y:Ljava/lang/String;

    .line 16
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    .line 17
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 18
    iput-object v3, v0, Lcom/apple/android/music/x0;->Q:Ljava/lang/Float;

    .line 19
    iget v3, v1, Lkotlin/jvm/internal/D;->a:I

    add-int/2addr v3, v8

    iput v3, v1, Lkotlin/jvm/internal/D;->a:I

    .line 20
    invoke-interface {v5, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto :goto_2

    .line 21
    :cond_4
    new-instance v0, Lcom/apple/android/music/I1;

    invoke-direct {v0}, Lcom/apple/android/music/I1;-><init>()V

    .line 22
    const-string v3, "blank-header"

    .line 23
    invoke-virtual {v0, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 24
    iget-object v3, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    if-nez v3, :cond_5

    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v3

    :cond_5
    invoke-static {v3}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    move-result v3

    int-to-float v3, v3

    .line 25
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 26
    iput v3, v0, Lcom/apple/android/music/I1;->k:F

    .line 27
    invoke-interface {v5, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 28
    :goto_2
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Album;

    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/Album;-><init>()V

    .line 29
    new-instance v3, LFa/p;

    .line 30
    invoke-direct {v3}, Lcom/airbnb/epoxy/D;-><init>()V

    .line 31
    iput-object v0, v3, LFa/o;->k:Lcom/apple/android/music/mediaapi/models/Album;

    .line 32
    iput-boolean v8, v3, LFa/o;->l:Z

    .line 33
    const-string v0, "search_view"

    invoke-virtual {v3, v0}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 34
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 35
    iput-boolean v9, v3, LFa/o;->l:Z

    .line 36
    iget v0, v1, Lkotlin/jvm/internal/D;->a:I

    add-int/2addr v0, v8

    iput v0, v1, Lkotlin/jvm/internal/D;->a:I

    .line 37
    invoke-interface {v5, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 38
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    move-result-object v0

    sget-object v3, Lcom/apple/android/music/utils/x;->HAS_CIP_LINKED_INDICATOR:Lcom/apple/android/music/utils/x;

    const/4 v4, 0x2

    if-eq v0, v3, :cond_8

    .line 39
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 40
    sget-object v0, Lja/M0;->f:Ljava/lang/Long;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v11

    goto :goto_3

    :cond_6
    sget-object v3, Lja/M0;->a:Lja/M0;

    monitor-enter v3

    .line 41
    :try_start_0
    sget-object v0, Lja/M0;->f:Ljava/lang/Long;

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_4

    .line 42
    :cond_7
    :try_start_1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 43
    sget-object v0, LXj/b;->b:LXj/b;

    .line 44
    new-instance v11, Lja/N0;

    .line 45
    invoke-direct {v11, v4, v10}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 46
    invoke-static {v0, v11}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v11

    .line 47
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    sput-object v0, Lja/M0;->f:Ljava/lang/Long;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    monitor-exit v3

    :goto_3
    sub-long/2addr v6, v11

    long-to-double v6, v6

    const-wide v11, 0x41c2064200000000L    # 6.048E8

    cmpl-double v0, v6, v11

    if-ltz v0, :cond_8

    move v0, v8

    goto :goto_5

    :goto_4
    monitor-exit v3

    throw v0

    :cond_8
    move v0, v9

    .line 49
    :goto_5
    iget-object v3, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mSearchUpsell:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz v3, :cond_9

    if-eqz v0, :cond_9

    .line 50
    new-instance v0, LFa/b;

    .line 51
    invoke-direct {v0}, Lcom/airbnb/epoxy/D;-><init>()V

    .line 52
    iput-object v3, v0, LFa/a;->k:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 53
    const-string v3, "search_non_subscribed_view"

    .line 54
    invoke-virtual {v0, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 55
    invoke-virtual {v5, v0}, Lcom/airbnb/epoxy/r;->addInternal(Lcom/airbnb/epoxy/w;)V

    .line 56
    invoke-virtual {v0, v5}, Lcom/airbnb/epoxy/w;->e(Lcom/airbnb/epoxy/r;)V

    .line 57
    iget v0, v1, Lkotlin/jvm/internal/D;->a:I

    add-int/2addr v0, v8

    iput v0, v1, Lkotlin/jvm/internal/D;->a:I

    .line 58
    iget-object v0, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    if-eqz v0, :cond_9

    const v2, 0x7f0703c2

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    int-to-float v2, v0

    :cond_9
    move v11, v2

    .line 59
    iget-object v0, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    .line 60
    :cond_a
    iget-object v0, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    .line 61
    :cond_b
    iget-object v0, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    if-eqz v0, :cond_c

    const v2, 0x7f0b0024

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v4

    :cond_c
    move v3, v4

    .line 62
    iget-object v0, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    if-eqz v0, :cond_d

    const v2, 0x7f07012d

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 63
    :cond_d
    iget-object v0, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    .line 64
    :cond_e
    iget-object v0, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mLandingSearchItems:Ljava/util/ArrayList;

    if-eqz v0, :cond_1a

    .line 65
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1a

    .line 66
    new-instance v12, Landroid/widget/LinearLayout;

    iget-object v2, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    invoke-direct {v12, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 67
    invoke-static {v0, v3}, Lbi/v;->S(Ljava/lang/Iterable;I)Ljava/util/ArrayList;

    move-result-object v13

    .line 68
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_f

    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v0

    sub-int/2addr v0, v8

    move v14, v0

    goto :goto_6

    :cond_f
    move v14, v9

    .line 69
    :goto_6
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v15

    move v2, v9

    :goto_7
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1a

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v16, v2, 0x1

    if-ltz v2, :cond_19

    move-object/from16 v17, v0

    check-cast v17, Ljava/util/List;

    .line 70
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 71
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 72
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    move-object/from16 v7, v17

    check-cast v7, Ljava/lang/Iterable;

    .line 74
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :goto_8
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_10

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move/from16 v20, v8

    .line 75
    invoke-virtual/range {v19 .. v19}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v8, v20

    goto :goto_8

    :cond_10
    move/from16 v20, v8

    .line 76
    new-instance v8, Lcom/apple/android/music/Y0;

    invoke-direct {v8}, Lcom/apple/android/music/Y0;-><init>()V

    move-object/from16 p1, v10

    .line 77
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v9, "search-landing-row-"

    invoke-direct {v10, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 78
    invoke-virtual {v8, v6}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    if-nez v2, :cond_11

    .line 79
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 80
    iput v11, v8, Lcom/apple/android/music/Y0;->H:F

    .line 81
    :cond_11
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    move-object v6, v4

    const/4 v4, 0x0

    :goto_9
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_16

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v18, v4, 0x1

    if-ltz v4, :cond_15

    check-cast v7, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 82
    iget-object v10, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    invoke-static {v10}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v10

    move-object/from16 v21, v0

    .line 83
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    move-object/from16 v22, v1

    move/from16 v19, v2

    const/4 v1, 0x0

    const v2, 0x7f0d0715

    invoke-static {v10, v2, v12, v1, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v0

    .line 84
    check-cast v0, Lq8/jc;

    .line 85
    invoke-virtual {v0, v4}, Lq8/jc;->setPosition(I)V

    add-int/lit8 v1, v3, -0x1

    .line 86
    invoke-virtual {v0, v1}, Lq8/jc;->s0(I)V

    .line 87
    invoke-static {v7}, Lcom/apple/android/music/search/fragments/viewpager/F$a;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    move-result-object v1

    .line 88
    invoke-virtual {v0, v1}, Lq8/jc;->q0(Ljava/lang/String;)V

    .line 89
    invoke-virtual {v0, v1}, Lq8/jc;->p0(Ljava/lang/String;)V

    .line 90
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    if-eqz v1, :cond_12

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialArtwork()Ljava/util/Map;

    move-result-object v1

    if-eqz v1, :cond_12

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_HERO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    if-eqz v1, :cond_12

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    move-result-object v1

    goto :goto_a

    :cond_12
    move-object/from16 v1, p1

    :goto_a
    invoke-virtual {v0, v1}, Lq8/jc;->r0(Ljava/lang/String;)V

    .line 91
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    if-eqz v1, :cond_13

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialArtwork()Ljava/util/Map;

    move-result-object v1

    if-eqz v1, :cond_13

    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->SUBSCRIPTION_HERO:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->getTitle()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    if-eqz v1, :cond_13

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getBgColor()Ljava/lang/String;

    move-result-object v1

    goto :goto_b

    :cond_13
    move-object/from16 v1, p1

    :goto_b
    invoke-virtual {v0, v1}, Lq8/jc;->o0(Ljava/lang/String;)V

    .line 92
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 93
    const-string v1, "getRoot(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v6

    move-object v6, v7

    move-object v7, v0

    .line 94
    new-instance v0, Lcom/apple/android/music/search2/g;

    move/from16 v2, v19

    move-object/from16 v10, v21

    move-object/from16 v19, v9

    move-object v9, v1

    move-object/from16 v1, v22

    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/search2/g;-><init>(Lkotlin/jvm/internal/D;IIILcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V

    invoke-virtual {v7, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 95
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_14

    .line 96
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    :cond_14
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v6, v9

    move-object v0, v10

    move/from16 v4, v18

    move-object/from16 v9, v19

    goto/16 :goto_9

    .line 98
    :cond_15
    invoke-static {}, Lbi/o;->z()V

    throw p1

    :cond_16
    move-object v10, v0

    move-object v9, v6

    .line 99
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    add-int/lit8 v0, v3, -0x1

    .line 100
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_17

    if-ne v14, v2, :cond_17

    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    move-result v4

    if-ge v4, v3, :cond_17

    .line 101
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    move-result v4

    sub-int v4, v0, v4

    if-ltz v4, :cond_17

    const/4 v6, 0x0

    .line 102
    :goto_c
    iget-object v7, v5, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mCtx:Landroid/content/Context;

    invoke-static {v7}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v7

    move-object/from16 v22, v1

    .line 103
    sget-object v1, Landroidx/databinding/g;->b:Lq8/W2;

    move/from16 v19, v2

    move/from16 v18, v11

    const v2, 0x7f0d0715

    const/4 v11, 0x0

    invoke-static {v7, v2, v12, v11, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    move-result-object v1

    .line 104
    check-cast v1, Lq8/jc;

    sub-int v7, v3, v6

    .line 105
    invoke-virtual {v1, v7}, Lq8/jc;->setPosition(I)V

    .line 106
    invoke-virtual {v1, v0}, Lq8/jc;->s0(I)V

    .line 107
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 108
    const-string v7, "getRoot(...)"

    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eq v6, v4, :cond_18

    add-int/lit8 v6, v6, 0x1

    move/from16 v11, v18

    move/from16 v2, v19

    move-object/from16 v1, v22

    goto :goto_c

    :cond_17
    move-object/from16 v22, v1

    move/from16 v19, v2

    move/from16 v18, v11

    const/4 v11, 0x0

    .line 110
    :cond_18
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 111
    iput-object v9, v8, Lcom/apple/android/music/Y0;->y:Ljava/util/ArrayList;

    .line 112
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 113
    iput-object v10, v8, Lcom/apple/android/music/Y0;->x:Ljava/util/ArrayList;

    .line 114
    new-instance v0, Lcom/apple/android/music/search2/h;

    move v4, v3

    move-object/from16 v1, v17

    move/from16 v3, v19

    move-object/from16 v2, v22

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/search2/h;-><init>(Ljava/util/List;Lkotlin/jvm/internal/D;IILcom/apple/android/music/search2/SearchLandingEpoxyController;)V

    move-object v3, v2

    move-object v2, v0

    move-object v0, v1

    move-object v1, v3

    move v3, v4

    .line 115
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 116
    iput-object v2, v8, Lcom/apple/android/music/Y0;->k:Lcom/apple/android/music/search2/h;

    .line 117
    new-instance v2, LJ4/X0;

    const/4 v4, 0x3

    invoke-direct {v2, v0, v4, v5}, LJ4/X0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 118
    invoke-virtual {v8}, Lcom/airbnb/epoxy/w;->t()V

    .line 119
    iput-object v2, v8, Lcom/apple/android/music/Y0;->l:LJ4/X0;

    .line 120
    invoke-interface {v5, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    move-object/from16 v10, p1

    move v9, v11

    move/from16 v2, v16

    move/from16 v11, v18

    move/from16 v8, v20

    goto/16 :goto_7

    :cond_19
    move-object/from16 p1, v10

    .line 121
    invoke-static {}, Lbi/o;->z()V

    throw p1

    :cond_1a
    return-void
.end method

.method public final getImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mLandingSearchItems:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public final getMSearchUpsell()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mSearchUpsell:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final logDisplayDurationTimes()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LN8/d;->a:LF/a;

    .line 6
    .line 7
    invoke-virtual {p0}, LF/a;->entrySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LF/a$a;

    .line 12
    .line 13
    invoke-virtual {p0}, LF/a$a;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :goto_0
    move-object v0, p0

    .line 18
    check-cast v0, LF/a$d;

    .line 19
    .line 20
    invoke-virtual {v0}, LF/a$d;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, LF/a$d;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    check-cast v0, Ljava/util/Map$Entry;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, LN8/c;

    .line 36
    .line 37
    invoke-static {v0}, LN8/d;->n(LN8/c;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public final logSearchUpsellImpressions(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    new-instance v0, LN8/c$b;

    .line 4
    .line 5
    invoke-direct {v0}, LN8/c$b;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getMarketingItemId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v1, v2

    .line 27
    :goto_0
    iput-object v1, v0, LN8/c$b;->a:Ljava/lang/String;

    .line 28
    .line 29
    const-string v1, "platter"

    .line 30
    .line 31
    iput-object v1, v0, LN8/c$b;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move-object v1, v2

    .line 51
    :goto_1
    iput-object v1, v0, LN8/c$b;->h:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getSubtitle()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    goto :goto_2

    .line 64
    :cond_2
    move-object v1, v2

    .line 65
    :goto_2
    iput-object v1, v0, LN8/c$b;->k:Ljava/lang/String;

    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    iput v1, v0, LN8/c$b;->d:I

    .line 69
    .line 70
    const-string v1, "upsell"

    .line 71
    .line 72
    iput-object v1, v0, LN8/c$b;->i:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 75
    .line 76
    .line 77
    move-result-wide v3

    .line 78
    invoke-virtual {v0, v3, v4}, LN8/c$b;->b(J)V

    .line 79
    .line 80
    .line 81
    new-instance v1, LN8/c$d;

    .line 82
    .line 83
    invoke-direct {v1}, LN8/c$d;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    if-eqz v3, :cond_3

    .line 91
    .line 92
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    if-eqz v3, :cond_3

    .line 97
    .line 98
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getMarketingItemId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    goto :goto_3

    .line 103
    :cond_3
    move-object v3, v2

    .line 104
    :goto_3
    iput-object v3, v1, LN8/c$d;->a:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-eqz p1, :cond_4

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-eqz p1, :cond_4

    .line 117
    .line 118
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getOfferDecisionId()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    :cond_4
    iput-object v2, v1, LN8/c$d;->b:Ljava/lang/String;

    .line 123
    .line 124
    iput-object v1, v0, LN8/c$b;->f:LN8/c$d;

    .line 125
    .line 126
    invoke-virtual {v0}, LN8/c$b;->a()LN8/c;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->impressionLogger:LN8/d;

    .line 131
    .line 132
    if-eqz p0, :cond_5

    .line 133
    .line 134
    const-string v0, "0"

    .line 135
    .line 136
    invoke-virtual {p0, p1, v0}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_5
    return-void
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
    iget-object v0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->impressionLogger:LN8/d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getMImpressionRecyclerViews()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->visibilityTracker:Lcom/airbnb/epoxy/M;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 29
    .line 30
    .line 31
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
    iget-object v0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->impressionLogger:LN8/d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getMImpressionRecyclerViews()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mRecyclerViewAttachStateChangeListener:Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->visibilityTracker:Lcom/airbnb/epoxy/M;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/M;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onModelBound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;I",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string p4, "holder"

    .line 2
    .line 3
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "boundModel"

    .line 7
    .line 8
    invoke-static {p2, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 12
    .line 13
    .line 14
    iget-object p4, p1, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 15
    .line 16
    instance-of p4, p4, LFa/o$a;

    .line 17
    .line 18
    if-eqz p4, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 21
    .line 22
    .line 23
    iget-object p4, p1, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 24
    .line 25
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.search.model.SingleSearchViewModel.SearchViewBaseHolder"

    .line 26
    .line 27
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    check-cast p4, LFa/o$a;

    .line 31
    .line 32
    invoke-virtual {p4}, LFa/o$a;->b()Lcom/apple/android/music/common/views/CustomTextView;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Lcom/apple/android/music/search2/i;

    .line 37
    .line 38
    invoke-direct {v1, p0, p4, p3}, Lcom/apple/android/music/search2/i;-><init>(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/o$a;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 45
    .line 46
    .line 47
    iget-object p3, p1, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 48
    .line 49
    instance-of p3, p3, LFa/a$a;

    .line 50
    .line 51
    if-eqz p3, :cond_4

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 54
    .line 55
    .line 56
    iget-object p1, p1, Lcom/airbnb/epoxy/J;->w:Lcom/airbnb/epoxy/u;

    .line 57
    .line 58
    const-string p3, "null cannot be cast to non-null type com.apple.android.music.search.model.NonSubscribedSearchViewModel.NonSubscribedSearchViewBaseHolder"

    .line 59
    .line 60
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p1, LFa/a$a;

    .line 64
    .line 65
    iget-object p3, p1, LFa/a$a;->a:Lcom/apple/android/music/common/CustomImageView;

    .line 66
    .line 67
    const/4 p4, 0x0

    .line 68
    if-eqz p3, :cond_3

    .line 69
    .line 70
    new-instance v0, LCa/a;

    .line 71
    .line 72
    const/4 v1, 0x1

    .line 73
    invoke-direct {v0, p0, v1}, LCa/a;-><init>(Ljava/lang/Object;I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    .line 78
    .line 79
    iget-object p3, p1, LFa/a$a;->f:Landroid/widget/ImageView;

    .line 80
    .line 81
    if-eqz p3, :cond_2

    .line 82
    .line 83
    new-instance v0, Lcom/apple/android/music/search2/j;

    .line 84
    .line 85
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/search2/j;-><init>(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/a$a;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 89
    .line 90
    .line 91
    iget-object p3, p1, LFa/a$a;->d:Landroid/widget/TextView;

    .line 92
    .line 93
    if-eqz p3, :cond_1

    .line 94
    .line 95
    new-instance p4, Lbb/g;

    .line 96
    .line 97
    const/4 v0, 0x1

    .line 98
    invoke-direct {p4, p0, v0}, Lbb/g;-><init>(Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, LFa/a$a;->b()Landroid/widget/TextView;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    new-instance p4, Lcom/apple/android/music/search2/k;

    .line 109
    .line 110
    invoke-direct {p4, p0, p1}, Lcom/apple/android/music/search2/k;-><init>(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/a$a;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p3, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    const-string p0, "ctaButton"

    .line 118
    .line 119
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p4

    .line 123
    :cond_2
    const-string p0, "closeButton"

    .line 124
    .line 125
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p4

    .line 129
    :cond_3
    const-string p0, "artworkImageView"

    .line 130
    .line 131
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw p4

    .line 135
    :cond_4
    :goto_0
    invoke-direct {p0, p2}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->logImpressions(Lcom/airbnb/epoxy/w;)V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public final setImpressionLogger(LN8/d;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->impressionLogger:LN8/d;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getMImpressionRecyclerViews()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->remove()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method public final setMSearchUpsell(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->mSearchUpsell:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method
