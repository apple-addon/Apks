.class public final Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController$a;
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
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000b\u0008\u0007\u0018\u0000 \u00162\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\r2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0014\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0014R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "Lcom/apple/android/music/common/actionsheet/V;",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/common/R0;",
        "mViewCtrl",
        "",
        "mSpreadItems",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/common/R0;Z)V",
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
        "Z",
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

.field public static final Companion:Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController$a;

.field private static final LAST_ID:Ljava/lang/String; = "last"

.field private static final SPACER_ID:Ljava/lang/String; = "spacer"


# instance fields
.field private final mCtx:Landroid/content/Context;

.field private final mSpreadItems:Z

.field private final mViewCtrl:Lcom/apple/android/music/common/R0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;->Companion:Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/R0;Z)V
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
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;->mCtx:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;->mViewCtrl:Lcom/apple/android/music/common/R0;

    .line 17
    .line 18
    iput-boolean p3, p0, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;->mSpreadItems:Z

    .line 19
    .line 20
    return-void
.end method

.method public static final synthetic access$getMViewCtrl$p(Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;)Lcom/apple/android/music/common/R0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;->mViewCtrl:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public buildModels(Lcom/apple/android/music/common/actionsheet/V;)V
    .locals 9

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_5

    .line 2
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 3
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 4
    iget-object v4, p1, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    move v5, v1

    :goto_0
    if-ge v5, v4, :cond_2

    .line 5
    invoke-virtual {p1, v5}, Lcom/apple/android/music/common/actionsheet/V;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v6

    .line 6
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v7

    sget-object v8, Lcom/apple/android/music/utils/G;->b:Ljava/lang/String;

    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 7
    new-instance v7, Lcom/apple/android/music/a1;

    invoke-direct {v7}, Lcom/apple/android/music/a1;-><init>()V

    .line 8
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v8

    .line 9
    invoke-virtual {v7, v8}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 10
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v6

    .line 11
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 12
    iput-object v6, v7, Lcom/apple/android/music/a1;->k:Ljava/lang/String;

    .line 13
    invoke-interface {p0, v7}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto :goto_1

    .line 14
    :cond_0
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v7

    const/16 v8, 0x11

    if-ne v7, v8, :cond_1

    .line 15
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 16
    :cond_1
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1
    add-int/2addr v5, v0

    goto :goto_0

    .line 17
    :cond_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const-string v3, "spacer"

    if-eqz v2, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    iget-boolean v4, p0, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;->mSpreadItems:Z

    if-eqz v4, :cond_3

    .line 19
    new-instance v4, Lcom/apple/android/music/h1;

    invoke-direct {v4}, Lcom/apple/android/music/h1;-><init>()V

    .line 20
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v5

    new-array v6, v0, [Ljava/lang/CharSequence;

    aput-object v3, v6, v1

    .line 21
    invoke-virtual {v4, v5, v6}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 22
    invoke-interface {p0, v4}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 23
    :cond_3
    new-instance v3, Lcom/apple/android/music/g1;

    invoke-direct {v3}, Lcom/apple/android/music/g1;-><init>()V

    .line 24
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v4

    .line 25
    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 26
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getIconDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    .line 27
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 28
    iput-object v4, v3, Lcom/apple/android/music/g1;->l:Landroid/graphics/drawable/Drawable;

    .line 29
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    move-result-object v4

    .line 30
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 31
    iput-object v4, v3, Lcom/apple/android/music/g1;->x:Ljava/lang/String;

    .line 32
    new-instance v4, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController$b;

    invoke-direct {v4, p0, v2}, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController$b;-><init>(Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 33
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 34
    iput-object v4, v3, Lcom/apple/android/music/g1;->k:Lcom/airbnb/epoxy/b0;

    .line 35
    invoke-interface {p0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto :goto_2

    .line 36
    :cond_4
    iget-boolean p1, p0, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;->mSpreadItems:Z

    if-eqz p1, :cond_5

    .line 37
    new-instance p1, Lcom/apple/android/music/h1;

    invoke-direct {p1}, Lcom/apple/android/music/h1;-><init>()V

    .line 38
    new-array v0, v0, [Ljava/lang/CharSequence;

    aput-object v3, v0, v1

    .line 39
    const-string v1, "last"

    invoke-virtual {p1, v1, v0}, Lcom/airbnb/epoxy/w;->q(Ljava/lang/CharSequence;[Ljava/lang/CharSequence;)V

    .line 40
    invoke-interface {p0, p1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    :cond_5
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/actionsheet/V;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/SimpleShareDestinationEpoxyController;->buildModels(Lcom/apple/android/music/common/actionsheet/V;)V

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
