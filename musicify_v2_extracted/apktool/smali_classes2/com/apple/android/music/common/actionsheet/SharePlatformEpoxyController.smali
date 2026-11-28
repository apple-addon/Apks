.class public final Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/TypedEpoxyController<",
        "Lcom/apple/android/music/common/actionsheet/V;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 \u00132\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0014\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0012\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "Lcom/apple/android/music/common/actionsheet/V;",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/common/R0;",
        "mViewCtrl",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/common/R0;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "data",
        "buildModels",
        "(Lcom/apple/android/music/common/actionsheet/V;)V",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/common/R0;",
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

.field public static final Companion:Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController$a;

.field public static final DEFAULT_NUM_DESTINATIONS_ON_SCREEN:F = 4.5f

.field private static final DIVIDER_ID:Ljava/lang/String; = "divider"

.field private static final SHARE_DESTINATIONS_CAROUSEL_ID:Ljava/lang/String; = "share destinations carousel"


# instance fields
.field private final mCtx:Landroid/content/Context;

.field private final mViewCtrl:Lcom/apple/android/music/common/R0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;->Companion:Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/R0;)V
    .locals 1

    .line 1
    const-string v0, "mCtx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mViewCtrl"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/airbnb/epoxy/TypedEpoxyController;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;->mCtx:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;->mViewCtrl:Lcom/apple/android/music/common/R0;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$getMViewCtrl$p(Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;)Lcom/apple/android/music/common/R0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;->mViewCtrl:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public buildModels(Lcom/apple/android/music/common/actionsheet/V;)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v1, :cond_6

    .line 2
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 3
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 4
    iget-object v7, v1, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    move v8, v3

    :goto_0
    if-ge v8, v7, :cond_2

    .line 5
    invoke-virtual {v1, v8}, Lcom/apple/android/music/common/actionsheet/V;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v9

    .line 6
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v10

    sget-object v11, Lcom/apple/android/music/utils/G;->b:Ljava/lang/String;

    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_0

    .line 7
    new-instance v10, Lcom/apple/android/music/a1;

    invoke-direct {v10}, Lcom/apple/android/music/a1;-><init>()V

    .line 8
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v11

    .line 9
    invoke-virtual {v10, v11}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 10
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v9

    .line 11
    invoke-virtual {v10}, Lcom/airbnb/epoxy/w;->t()V

    .line 12
    iput-object v9, v10, Lcom/apple/android/music/a1;->k:Ljava/lang/String;

    .line 13
    invoke-interface {v0, v10}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto :goto_1

    .line 14
    :cond_0
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v10

    const/16 v11, 0x11

    if-ne v10, v11, :cond_1

    .line 15
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 16
    :cond_1
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/2addr v8, v4

    goto :goto_0

    .line 17
    :cond_2
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    const-string v8, "share destinations carousel"

    const-string v9, "divider"

    if-nez v7, :cond_5

    .line 18
    new-instance v7, Lcom/apple/android/music/V;

    invoke-direct {v7}, Lcom/apple/android/music/V;-><init>()V

    .line 19
    new-array v10, v2, [Ljava/lang/CharSequence;

    aput-object v9, v10, v3

    const-string v11, "top"

    aput-object v11, v10, v4

    .line 20
    invoke-virtual {v7, v8, v10}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 21
    invoke-interface {v0, v7}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 22
    new-instance v7, Lc8/a;

    invoke-direct {v7}, Lc8/a;-><init>()V

    .line 23
    invoke-virtual {v7, v8}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    const/high16 v10, 0x40900000    # 4.5f

    .line 24
    invoke-virtual {v7, v10}, Lc8/a;->G(F)Lc8/a;

    .line 25
    iget-object v10, v0, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    const v11, 0x7f07005d

    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v13

    .line 26
    iget-object v10, v0, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    const v11, 0x7f0705ab

    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v14

    .line 27
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_3

    move/from16 v16, v3

    goto :goto_2

    :cond_3
    move/from16 v16, v14

    .line 28
    :goto_2
    new-instance v12, Lcom/airbnb/epoxy/Carousel$b;

    move v15, v13

    move/from16 v17, v14

    invoke-direct/range {v12 .. v17}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    .line 29
    invoke-virtual {v7, v12}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 30
    new-array v10, v3, [Lcom/apple/android/music/model/CollectionItemView;

    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v6

    .line 31
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 32
    array-length v11, v6

    move v12, v3

    :goto_3
    if-ge v12, v11, :cond_4

    aget-object v13, v6, v12

    .line 33
    check-cast v13, Lcom/apple/android/music/model/CollectionItemView;

    .line 34
    new-instance v14, Lcom/apple/android/music/g1;

    invoke-direct {v14}, Lcom/apple/android/music/g1;-><init>()V

    .line 35
    invoke-interface {v13}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v15

    .line 36
    invoke-virtual {v14, v15}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 37
    invoke-interface {v13}, Lcom/apple/android/music/model/CollectionItemView;->getIconDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v15

    .line 38
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 39
    iput-object v15, v14, Lcom/apple/android/music/g1;->l:Landroid/graphics/drawable/Drawable;

    .line 40
    invoke-interface {v13}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v15

    .line 41
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 42
    iput-object v15, v14, Lcom/apple/android/music/g1;->x:Ljava/lang/String;

    .line 43
    new-instance v15, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController$b;

    invoke-direct {v15, v0, v13}, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController$b;-><init>(Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 44
    invoke-virtual {v14}, Lcom/airbnb/epoxy/w;->t()V

    .line 45
    iput-object v15, v14, Lcom/apple/android/music/g1;->k:Lcom/airbnb/epoxy/b0;

    .line 46
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/2addr v12, v4

    goto :goto_3

    .line 47
    :cond_4
    invoke-virtual {v7, v10}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 48
    invoke-interface {v0, v7}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 49
    :cond_5
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_6

    .line 50
    new-instance v6, Lcom/apple/android/music/J1;

    invoke-direct {v6}, Lcom/apple/android/music/J1;-><init>()V

    .line 51
    new-array v2, v2, [Ljava/lang/CharSequence;

    aput-object v9, v2, v3

    const-string v3, "bottom"

    aput-object v3, v2, v4

    .line 52
    invoke-virtual {v6, v8, v2}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 53
    invoke-interface {v0, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 54
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/model/CollectionItemView;

    .line 55
    new-instance v4, Lcom/apple/android/music/j1;

    invoke-direct {v4}, Lcom/apple/android/music/j1;-><init>()V

    .line 56
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v5

    .line 57
    invoke-virtual {v4, v5}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 58
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 59
    iput-object v3, v4, Lcom/apple/android/music/j1;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 60
    iget-object v5, v0, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;->mViewCtrl:Lcom/apple/android/music/common/R0;

    .line 61
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 62
    iput-object v5, v4, Lcom/apple/android/music/j1;->l:Lcom/apple/android/music/common/R0;

    .line 63
    invoke-virtual {v1, v3}, Lcom/apple/android/music/common/actionsheet/V;->getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I

    move-result v3

    .line 64
    invoke-virtual {v4}, Lcom/airbnb/epoxy/w;->t()V

    .line 65
    iput v3, v4, Lcom/apple/android/music/j1;->x:I

    .line 66
    invoke-interface {v0, v4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto :goto_4

    :cond_6
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/actionsheet/V;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/SharePlatformEpoxyController;->buildModels(Lcom/apple/android/music/common/actionsheet/V;)V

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
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/r;->onAttachedToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    instance-of p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    :goto_0
    if-eqz p0, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->b0:Z

    .line 25
    .line 26
    :cond_1
    return-void
.end method
