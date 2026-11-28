.class public final Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;
.super Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController<",
        "[",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJI\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022(\u0010\u0013\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00110\u0010\u0018\u00010\u000fH\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0017R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0018R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;",
        "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;",
        "viewModel",
        "Lya/t;",
        "mAccumulatorFactory",
        "",
        "pageTitle",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;Lya/t;Ljava/lang/String;)V",
        "entities",
        "",
        "",
        "Lcom/apple/android/music/utils/t0;",
        "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
        "badgingMap",
        "",
        "buildModels",
        "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V",
        "Landroid/content/Context;",
        "Lya/t;",
        "Ljava/lang/String;",
        "",
        "mModelIndex",
        "I",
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


# instance fields
.field private final mAccumulatorFactory:Lya/t;

.field private final mCtx:Landroid/content/Context;

.field private mModelIndex:I

.field private final pageTitle:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;Lya/t;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "mCtx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewModel"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "mAccumulatorFactory"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p2, p3}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;-><init>(Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;Lya/k;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mCtx:Landroid/content/Context;

    .line 20
    .line 21
    iput-object p3, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    .line 22
    .line 23
    iput-object p4, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->pageTitle:Ljava/lang/String;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    check-cast p2, Ljava/util/Map;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->buildModels([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V

    return-void
.end method

.method public buildModels([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;)V"
        }
    .end annotation

    .line 2
    new-instance v3, Lcom/apple/android/music/common/t0;

    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mCtx:Landroid/content/Context;

    new-instance v1, Lp7/a;

    const/4 v2, 0x0

    .line 3
    invoke-direct {v1, p1, v2, v2}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 4
    invoke-direct {v3, v0, v1}, Lcom/apple/android/music/common/t0;-><init>(Landroid/content/Context;Lp7/a;)V

    const/4 v8, 0x0

    .line 5
    iput v8, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mModelIndex:I

    .line 6
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->pageTitle:Ljava/lang/String;

    const/4 v9, 0x1

    if-eqz v0, :cond_1

    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->pageTitle:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->buildTitleModel(Ljava/lang/String;)V

    .line 8
    iget v0, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mModelIndex:I

    add-int/2addr v0, v9

    iput v0, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mModelIndex:I

    .line 9
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getModelCountBuiltSoFar()I

    move-result v1

    .line 10
    iput v1, v0, Lya/k;->i:I

    if-eqz p1, :cond_9

    .line 11
    array-length v10, p1

    move v11, v8

    move v12, v11

    :goto_1
    if-ge v11, v10, :cond_8

    aget-object v2, p1, v11

    .line 12
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v0

    if-eqz v0, :cond_7

    .line 13
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    move-result-object v0

    .line 14
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 15
    iget v1, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mModelIndex:I

    if-le v0, v1, :cond_2

    move v0, v9

    goto :goto_2

    :cond_2
    move v0, v8

    .line 16
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mAccumulatorFactory:Lya/t;

    .line 17
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getSpanCount()I

    move-result v4

    if-eq v4, v9, :cond_4

    if-nez v0, :cond_3

    goto :goto_4

    .line 18
    :cond_3
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getSpanSizeLookup()Landroidx/recyclerview/widget/GridLayoutManager$c;

    move-result-object v0

    iget v4, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mModelIndex:I

    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getSpanCount()I

    move-result v5

    invoke-virtual {v0, v4, v5}, Landroidx/recyclerview/widget/GridLayoutManager$c;->d(II)I

    move-result v0

    :goto_3
    move v6, v0

    goto :goto_5

    .line 19
    :cond_4
    :goto_4
    iget v0, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mModelIndex:I

    goto :goto_3

    .line 20
    :goto_5
    invoke-virtual {p0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->getMViewModel()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->isAddMusicMode()Z

    move-result v7

    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->getMViewModel()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;

    move-result-object v0

    invoke-virtual {v0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->getRecommendationId()Ljava/lang/String;

    move-result-object v5

    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    iget-object v0, v1, Lya/t;->m:LJ9/a;

    if-eqz v0, :cond_5

    .line 24
    iput-object v0, v3, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 25
    :cond_5
    new-instance v0, Lya/m;

    move-object v4, p2

    invoke-direct/range {v0 .. v7}, Lya/m;-><init>(Lya/t;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/common/t0;Ljava/util/Map;Ljava/lang/String;IZ)V

    .line 26
    invoke-virtual {v0, p0}, Lya/m;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_6

    move v12, v9

    .line 27
    :cond_6
    iget p2, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mModelIndex:I

    add-int/2addr p2, v9

    iput p2, p0, Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;->mModelIndex:I

    goto :goto_6

    :cond_7
    move-object v4, p2

    :goto_6
    add-int/lit8 v11, v11, 0x1

    move-object p2, v4

    goto :goto_1

    :cond_8
    move v8, v12

    :cond_9
    if-eqz v8, :cond_a

    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;->listenToMediaLibraryState()V

    :cond_a
    return-void
.end method
