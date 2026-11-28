.class public final Lcom/apple/android/music/room/MultiRoomEpoxyController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/MultiRoomEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/TypedEpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \u001b2\u0008\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0008\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007\u0012\u0010\u0008\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0019\u0010\u000e\u001a\u00020\u00082\u0008\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u0010H\u0014\u00a2\u0006\u0004\u0008\u0014\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0016R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0017R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/room/MultiRoomEpoxyController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Le/i;",
        "context",
        "",
        "recommendationId",
        "Lkotlin/Function0;",
        "",
        "onHeaderVisible",
        "onHeaderInvisible",
        "<init>",
        "(Le/i;Ljava/lang/String;Loi/a;Loi/a;)V",
        "data",
        "buildModels",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "onDetachedFromRecyclerView",
        "Le/i;",
        "Ljava/lang/String;",
        "Loi/a;",
        "LX8/m0;",
        "editorialModel",
        "LX8/m0;",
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

.field public static final Companion:Lcom/apple/android/music/room/MultiRoomEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "MultiRoomEpoxyController"


# instance fields
.field private final context:Le/i;

.field private final editorialModel:LX8/m0;

.field private final onHeaderInvisible:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final onHeaderVisible:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final recommendationId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/room/MultiRoomEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->Companion:Lcom/apple/android/music/room/MultiRoomEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Le/i;Ljava/lang/String;Loi/a;Loi/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le/i;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lcom/airbnb/epoxy/TypedEpoxyController;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->context:Le/i;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->recommendationId:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->onHeaderVisible:Loi/a;

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->onHeaderInvisible:Loi/a;

    .line 7
    new-instance p2, LX8/m0;

    invoke-direct {p2, p1}, LX8/m0;-><init>(Le/i;)V

    iput-object p2, p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    return-void
.end method

.method public synthetic constructor <init>(Le/i;Ljava/lang/String;Loi/a;Loi/a;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    move-object p4, v0

    .line 1
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/room/MultiRoomEpoxyController;-><init>(Le/i;Ljava/lang/String;Loi/a;Loi/a;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/room/MultiRoomEpoxyController;Lcom/apple/android/music/c0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/room/MultiRoomEpoxyController;->buildModels$lambda$1$lambda$0(Lcom/apple/android/music/room/MultiRoomEpoxyController;Lcom/apple/android/music/c0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$1(Lcom/apple/android/music/room/MultiRoomEpoxyController;Lcom/apple/android/music/b0;)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "$this$addHeaderBArtwork"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LJ4/G0;

    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    invoke-direct {v0, p0, v1}, LJ4/G0;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v0}, Lcom/apple/android/music/b0;->a(LJ4/G0;)Lcom/apple/android/music/c0;

    .line 13
    .line 14
    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    .line 17
    return-object p0
.end method

.method private static final buildModels$lambda$1$lambda$0(Lcom/apple/android/music/room/MultiRoomEpoxyController;Lcom/apple/android/music/c0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    if-eq p3, p1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->onHeaderInvisible:Loi/a;

    .line 8
    .line 9
    if-eqz p0, :cond_2

    .line 10
    .line 11
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->onHeaderVisible:Loi/a;

    .line 16
    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method public buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 33

    move-object/from16 v2, p0

    move-object/from16 v6, p1

    const/4 v9, 0x1

    if-eqz v6, :cond_3

    .line 2
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUber()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    new-instance v0, Lcom/apple/android/music/c0;

    invoke-direct {v0}, Lcom/apple/android/music/c0;-><init>()V

    .line 5
    const-string v1, "header_artwork"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 6
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getUber()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    .line 7
    :goto_1
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 8
    iput-object v1, v0, Lcom/apple/android/music/c0;->l:Ljava/lang/String;

    .line 9
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    .line 10
    :goto_2
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 11
    iput-object v1, v0, Lcom/apple/android/music/c0;->y:Ljava/lang/String;

    .line 12
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 13
    iput-boolean v9, v0, Lcom/apple/android/music/c0;->x:Z

    .line 14
    invoke-static {v2, v0}, Lcom/apple/android/music/room/MultiRoomEpoxyController;->buildModels$lambda$1(Lcom/apple/android/music/room/MultiRoomEpoxyController;Lcom/apple/android/music/b0;)Lkotlin/Unit;

    .line 15
    invoke-interface {v2, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    :cond_3
    if-eqz v6, :cond_8f

    .line 16
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_8f

    const-string v1, "children"

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v0, :cond_8f

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v11

    if-eqz v11, :cond_8f

    .line 17
    array-length v12, v11

    const/4 v13, 0x0

    move v3, v13

    move v14, v3

    :goto_3
    if-ge v14, v12, :cond_8f

    aget-object v1, v11, v14

    add-int/lit8 v15, v3, 0x1

    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialElementKind()Ljava/lang/String;

    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLockupStyle()Ljava/lang/String;

    .line 19
    :cond_6
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->context:Le/i;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v4, 0x7f050015

    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v0

    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    move-result-object v4

    const-string v5, "404"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    const/4 v5, 0x4

    if-eqz v4, :cond_9

    if-nez v3, :cond_7

    .line 21
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-static {v0, v6, v2, v5}, LX8/m0;->h(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;I)V

    .line 22
    :cond_7
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v3, 0xc

    invoke-static {v0, v1, v2, v3}, LX8/m0;->h(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;I)V

    :cond_8
    move/from16 v17, v9

    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v9, 0x3

    move v14, v13

    goto/16 :goto_62

    .line 23
    :cond_9
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    move-result-object v4

    const-string v8, "405"

    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_c

    .line 24
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v4

    if-eqz v4, :cond_8

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLinks()[Lcom/apple/android/music/mediaapi/models/Link;

    move-result-object v4

    if-eqz v4, :cond_8

    .line 27
    array-length v5, v4

    move v8, v13

    :goto_4
    if-ge v8, v5, :cond_8

    aget-object v10, v4, v8

    .line 28
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/Link;->getLabel()Ljava/lang/String;

    move-result-object v16

    if-eqz v16, :cond_a

    .line 29
    invoke-virtual/range {v16 .. v16}, Ljava/lang/String;->length()I

    move-result v16

    if-nez v16, :cond_b

    :cond_a
    move/from16 v17, v9

    goto :goto_5

    .line 30
    :cond_b
    new-instance v7, Lcom/apple/android/music/Y;

    invoke-direct {v7}, Lcom/apple/android/music/Y;-><init>()V

    move/from16 v17, v9

    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v9

    .line 32
    invoke-virtual {v7, v9}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 33
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/Link;->getLabel()Ljava/lang/String;

    move-result-object v9

    .line 34
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 35
    iput-object v9, v7, Lcom/apple/android/music/Y;->y:Ljava/lang/String;

    .line 36
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 37
    iput v3, v7, Lcom/apple/android/music/Y;->x:I

    .line 38
    new-instance v9, LJ4/W2;

    invoke-direct {v9, v10, v0}, LJ4/W2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 40
    iput-object v9, v7, Lcom/apple/android/music/Y;->k:LJ4/W2;

    .line 41
    new-instance v9, LCg/a;

    invoke-direct {v9, v0, v1}, LCg/a;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 42
    invoke-virtual {v7}, Lcom/airbnb/epoxy/w;->t()V

    .line 43
    iput-object v9, v7, Lcom/apple/android/music/Y;->l:LCg/a;

    .line 44
    invoke-interface {v2, v7}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    :goto_5
    add-int/lit8 v8, v8, 0x1

    move/from16 v9, v17

    goto :goto_4

    :cond_c
    move/from16 v17, v9

    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v4

    if-eqz v4, :cond_d

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialElementKind()Ljava/lang/String;

    move-result-object v4

    goto :goto_6

    :cond_d
    const/4 v4, 0x0

    :goto_6
    const-string v7, "345"

    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_8e

    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v4

    const-string v7, "contents"

    if-eqz v4, :cond_e

    invoke-interface {v4, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v4, :cond_e

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v4

    if-eqz v4, :cond_e

    invoke-static {v13, v4}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz v4, :cond_e

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_7

    :cond_e
    const/4 v4, 0x0

    .line 47
    :goto_7
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v8

    if-eqz v8, :cond_f

    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLockupStyle()Ljava/lang/String;

    :cond_f
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialTitle()Ljava/lang/String;

    .line 48
    iget-object v8, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    new-instance v9, Lcom/apple/android/music/V;

    invoke-direct {v9}, Lcom/apple/android/music/V;-><init>()V

    .line 50
    const-string v10, "multi-room-shelf-divider"

    invoke-virtual {v9, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 51
    iget-object v8, v8, LX8/m0;->a:Le/i;

    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    const v10, 0x7f07013a

    invoke-virtual {v8, v10}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v8

    .line 52
    invoke-virtual {v9, v8}, Lcom/apple/android/music/V;->O(F)Lcom/apple/android/music/V;

    const/4 v8, 0x0

    .line 53
    invoke-virtual {v9, v8}, Lcom/apple/android/music/V;->N(F)Lcom/apple/android/music/V;

    .line 54
    invoke-interface {v2, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 55
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v8

    if-eqz v8, :cond_10

    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLockupStyle()Ljava/lang/String;

    move-result-object v8

    move-object/from16 v32, v8

    move-object v8, v4

    move-object/from16 v4, v32

    goto :goto_8

    :cond_10
    move-object v8, v4

    const/4 v4, 0x0

    :goto_8
    if-eqz v4, :cond_7b

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v20

    const-string v10, ":relationship:"

    const-string v9, ":carousel"

    const-string v5, "element:"

    sparse-switch v20, :sswitch_data_0

    :goto_9
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v9, 0x3

    const/4 v14, 0x0

    goto/16 :goto_62

    :sswitch_0
    const-string v5, "Exclusive+Copy"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_11

    goto :goto_9

    :cond_11
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v14, 0x0

    goto/16 :goto_3e

    :sswitch_1
    const-string v5, "Spotlight+Copy"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_12

    goto :goto_9

    :cond_12
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v6, 0x2

    const/4 v14, 0x0

    goto/16 :goto_54

    :sswitch_2
    const-string v13, "Spotlight"

    invoke-virtual {v4, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_13

    goto :goto_9

    :cond_13
    move-object/from16 v23, v1

    move-object/from16 v24, v11

    move/from16 v25, v12

    goto/16 :goto_1f

    :sswitch_3
    const-string v13, "Grid+ShortCopy"

    invoke-virtual {v4, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_14

    goto :goto_9

    :sswitch_4
    const-string v13, "Grid"

    invoke-virtual {v4, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_14

    goto :goto_9

    :cond_14
    if-eqz v0, :cond_2a

    if-nez v8, :cond_15

    goto :goto_a

    .line 56
    :cond_15
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x6

    if-ne v0, v5, :cond_16

    .line 57
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v0, v1, v2, v3, v4}, LX8/m0;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;)V

    goto :goto_9

    :cond_16
    :goto_a
    if-nez v8, :cond_17

    goto :goto_b

    .line 58
    :cond_17
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x2a

    if-eq v0, v5, :cond_29

    :goto_b
    if-nez v8, :cond_18

    goto :goto_c

    .line 59
    :cond_18
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    move/from16 v5, v17

    if-ne v0, v5, :cond_19

    goto/16 :goto_1b

    :cond_19
    :goto_c
    if-nez v8, :cond_1a

    goto :goto_10

    .line 60
    :cond_1a
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x4

    if-ne v0, v5, :cond_1c

    .line 61
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    invoke-virtual {v0, v1, v2, v4}, LX8/m0;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;)V

    :cond_1b
    :goto_d
    move-object/from16 v24, v11

    move/from16 v25, v12

    :goto_e
    move/from16 v22, v14

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v9, 0x3

    const/4 v14, 0x0

    :goto_f
    const/16 v17, 0x1

    goto/16 :goto_62

    :cond_1c
    :goto_10
    if-nez v8, :cond_1d

    goto :goto_11

    .line 63
    :cond_1d
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0xe

    if-eq v0, v5, :cond_28

    :goto_11
    if-nez v8, :cond_1e

    goto :goto_12

    .line 64
    :cond_1e
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x2

    if-ne v0, v5, :cond_1f

    goto :goto_1a

    :cond_1f
    :goto_12
    if-nez v8, :cond_20

    goto :goto_15

    .line 65
    :cond_20
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x9

    if-ne v0, v5, :cond_22

    .line 66
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    instance-of v3, v1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    if-eqz v3, :cond_21

    check-cast v1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    :goto_13
    const/4 v3, 0x0

    goto :goto_14

    :cond_21
    const/4 v1, 0x0

    goto :goto_13

    .line 67
    :goto_14
    invoke-virtual {v0, v1, v2, v4, v3}, LX8/m0;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_d

    :cond_22
    :goto_15
    if-nez v8, :cond_23

    goto :goto_16

    .line 68
    :cond_23
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x3

    if-eq v0, v5, :cond_27

    :goto_16
    if-nez v8, :cond_24

    goto :goto_17

    .line 69
    :cond_24
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x21

    if-eq v0, v5, :cond_27

    :goto_17
    if-nez v8, :cond_25

    goto :goto_18

    .line 70
    :cond_25
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x1b

    if-ne v0, v5, :cond_26

    goto :goto_19

    .line 71
    :cond_26
    :goto_18
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto :goto_d

    .line 72
    :cond_27
    :goto_19
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v5, 0x0

    .line 73
    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_d

    .line 74
    :cond_28
    :goto_1a
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v5, 0x0

    .line 75
    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_d

    .line 76
    :cond_29
    :goto_1b
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v3, 0x0

    .line 77
    invoke-virtual {v0, v1, v2, v4, v3}, LX8/m0;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_d

    .line 78
    :cond_2a
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v3

    if-eqz v3, :cond_2b

    invoke-interface {v3, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v3, :cond_2b

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v3

    goto :goto_1c

    :cond_2b
    const/4 v3, 0x0

    .line 80
    :goto_1c
    iget-object v7, v0, LX8/m0;->a:Le/i;

    invoke-static {v7, v1}, LX8/m0;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;

    move-result-object v8

    .line 81
    move-object v13, v1

    check-cast v13, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    move-object/from16 v23, v1

    iget v1, v0, LX8/m0;->b:I

    invoke-virtual {v0, v13, v8, v1, v2}, LX8/m0;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/t0;ILcom/airbnb/epoxy/r;)V

    if-eqz v3, :cond_1b

    .line 82
    new-instance v13, LX8/b0;

    invoke-direct {v13, v0}, LX8/b0;-><init>(LX8/m0;)V

    .line 83
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v6

    move-object/from16 v19, v7

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 84
    invoke-virtual {v13, v6}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    int-to-float v1, v1

    .line 85
    invoke-virtual {v13, v1}, Lc8/a;->G(F)Lc8/a;

    .line 86
    iget v1, v0, LX8/m0;->j:I

    invoke-virtual {v13, v1}, Lc8/a;->L(I)Lc8/a;

    .line 87
    new-instance v24, Lcom/airbnb/epoxy/Carousel$b;

    .line 88
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v6, 0x7f0705cc

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v26

    .line 89
    invoke-virtual/range {v19 .. v19}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v6, 0x7f070130

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v28

    .line 90
    iget v1, v0, LX8/m0;->i:I

    .line 91
    iget v6, v0, LX8/m0;->h:I

    move/from16 v27, v6

    move/from16 v29, v1

    move/from16 v25, v6

    invoke-direct/range {v24 .. v29}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    move-object/from16 v1, v24

    .line 92
    invoke-virtual {v13, v1}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 93
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v13, v1}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 94
    new-instance v1, LJ3/E;

    const/4 v6, 0x2

    invoke-direct {v1, v6}, LJ3/E;-><init>(I)V

    invoke-virtual {v13, v1}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 95
    new-instance v1, LA6/m;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v13, v1}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 96
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 97
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 98
    array-length v6, v3

    const/4 v7, 0x0

    :goto_1d
    if-ge v7, v6, :cond_2e

    aget-object v9, v3, v7

    .line 99
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v19

    if-eqz v19, :cond_2c

    move-object/from16 v19, v3

    .line 100
    new-instance v3, Lcom/apple/android/music/D1;

    invoke-direct {v3}, Lcom/apple/android/music/D1;-><init>()V

    move/from16 v20, v6

    .line 101
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v6

    move/from16 v21, v7

    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v7

    move-object/from16 v24, v11

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 102
    invoke-virtual {v3, v6}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 103
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    move-result-object v6

    .line 104
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 105
    iput-object v6, v3, Lcom/apple/android/music/D1;->M:Ljava/lang/String;

    .line 106
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v6

    .line 107
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 108
    iput-object v6, v3, Lcom/apple/android/music/D1;->Q:Ljava/lang/String;

    .line 109
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    move-result v6

    .line 110
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 111
    iput v6, v3, Lcom/apple/android/music/D1;->L:F

    .line 112
    iget-object v6, v0, LX8/m0;->f:Lq8/W2;

    move/from16 v25, v12

    const/4 v7, 0x0

    const/4 v11, 0x0

    invoke-virtual {v9, v7, v11}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v12

    invoke-virtual {v6, v12}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    .line 113
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 114
    iput-object v6, v3, Lcom/apple/android/music/D1;->T:Ljava/lang/Integer;

    .line 115
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v6

    .line 116
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 117
    iput-object v6, v3, Lcom/apple/android/music/D1;->x:Ljava/lang/String;

    .line 118
    invoke-virtual {v0, v9, v4}, LX8/m0;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 119
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 120
    iput-object v6, v3, Lcom/apple/android/music/D1;->y:Ljava/lang/String;

    .line 121
    invoke-virtual {v0, v9, v4}, LX8/m0;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 122
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 123
    iput-object v6, v3, Lcom/apple/android/music/D1;->H:Ljava/lang/String;

    .line 124
    new-instance v6, LX8/N;

    invoke-direct {v6, v9, v0, v8}, LX8/N;-><init>(Ljava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 125
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 126
    iput-object v6, v3, Lcom/apple/android/music/D1;->k:LX8/N;

    .line 127
    new-instance v6, LH6/b;

    const/4 v7, 0x3

    invoke-direct {v6, v9, v7, v0}, LH6/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 128
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 129
    iput-object v6, v3, Lcom/apple/android/music/D1;->l:LH6/b;

    goto :goto_1e

    :cond_2c
    move-object/from16 v19, v3

    move/from16 v20, v6

    move/from16 v21, v7

    move-object/from16 v24, v11

    move/from16 v25, v12

    .line 130
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    const/4 v3, 0x0

    :goto_1e
    if-eqz v3, :cond_2d

    .line 131
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2d
    const/16 v17, 0x1

    add-int/lit8 v7, v21, 0x1

    move-object/from16 v3, v19

    move/from16 v6, v20

    move-object/from16 v11, v24

    move/from16 v12, v25

    goto/16 :goto_1d

    :cond_2e
    move-object/from16 v24, v11

    move/from16 v25, v12

    .line 132
    invoke-virtual {v13, v1}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 133
    invoke-interface {v2, v13}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto/16 :goto_e

    :sswitch_5
    move-object/from16 v23, v1

    move-object/from16 v24, v11

    move/from16 v25, v12

    .line 134
    const-string v1, "Spotlight+ShortCopy"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2f

    goto/16 :goto_e

    :cond_2f
    :goto_1f
    if-eqz v0, :cond_44

    if-nez v8, :cond_31

    :cond_30
    move-object/from16 v1, v23

    goto :goto_20

    .line 135
    :cond_31
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x4

    if-ne v0, v1, :cond_30

    .line 136
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v5, 0x0

    move-object/from16 v1, v23

    .line 137
    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_e

    :goto_20
    if-nez v8, :cond_32

    goto :goto_21

    .line 138
    :cond_32
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v6, 0x21

    if-eq v0, v6, :cond_39

    :goto_21
    if-nez v8, :cond_33

    goto :goto_22

    .line 139
    :cond_33
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v6, 0x1b

    if-eq v0, v6, :cond_39

    :goto_22
    if-nez v8, :cond_34

    goto :goto_23

    .line 140
    :cond_34
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v6, 0x9

    if-eq v0, v6, :cond_39

    :goto_23
    if-nez v8, :cond_35

    goto :goto_24

    .line 141
    :cond_35
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v6, 0x2a

    if-eq v0, v6, :cond_39

    :goto_24
    if-nez v8, :cond_36

    goto :goto_25

    .line 142
    :cond_36
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v6, 0x6

    if-eq v0, v6, :cond_39

    :goto_25
    if-nez v8, :cond_37

    goto :goto_26

    .line 143
    :cond_37
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v6, 0x1

    if-eq v0, v6, :cond_39

    :goto_26
    if-nez v8, :cond_38

    goto :goto_27

    .line 144
    :cond_38
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v6, 0x3

    if-ne v0, v6, :cond_3a

    :cond_39
    move/from16 v22, v14

    const/4 v14, 0x0

    goto/16 :goto_31

    :cond_3a
    :goto_27
    if-nez v8, :cond_3b

    goto :goto_28

    .line 145
    :cond_3b
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v6, 0xe

    if-eq v0, v6, :cond_3e

    :goto_28
    if-nez v8, :cond_3c

    goto :goto_29

    .line 146
    :cond_3c
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v6, 0x2

    if-ne v0, v6, :cond_3d

    goto :goto_2a

    .line 147
    :cond_3d
    :goto_29
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_e

    .line 148
    :cond_3e
    :goto_2a
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v3

    if-eqz v3, :cond_3f

    invoke-interface {v3, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v3, :cond_3f

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v3

    goto :goto_2b

    :cond_3f
    const/4 v3, 0x0

    .line 150
    :goto_2b
    iget-object v6, v0, LX8/m0;->a:Le/i;

    invoke-static {v6, v1}, LX8/m0;->l(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/common/t0;

    move-result-object v7

    .line 151
    move-object v8, v1

    check-cast v8, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    const/4 v11, 0x1

    invoke-virtual {v0, v8, v7, v11, v2}, LX8/m0;->d(Lcom/apple/android/music/mediaapi/models/EditorialElement;Lcom/apple/android/music/common/t0;ILcom/airbnb/epoxy/r;)V

    if-eqz v3, :cond_43

    .line 152
    new-instance v8, LX8/g0;

    invoke-direct {v8, v0}, LX8/g0;-><init>(LX8/m0;)V

    .line 153
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v11

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 154
    invoke-virtual {v8, v9}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    const/4 v11, 0x1

    int-to-float v9, v11

    .line 155
    invoke-virtual {v8, v9}, Lc8/a;->G(F)Lc8/a;

    .line 156
    iget v9, v0, LX8/m0;->j:I

    invoke-virtual {v8, v9}, Lc8/a;->L(I)Lc8/a;

    .line 157
    new-instance v26, Lcom/airbnb/epoxy/Carousel$b;

    .line 158
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    const v11, 0x7f0705cc

    invoke-virtual {v9, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v28

    .line 159
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v9, 0x7f070130

    invoke-virtual {v6, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v30

    .line 160
    iget v6, v0, LX8/m0;->i:I

    .line 161
    iget v9, v0, LX8/m0;->h:I

    move/from16 v29, v9

    move/from16 v31, v6

    move/from16 v27, v9

    invoke-direct/range {v26 .. v31}, Lcom/airbnb/epoxy/Carousel$b;-><init>(IIIII)V

    move-object/from16 v6, v26

    .line 162
    invoke-virtual {v8, v6}, Lc8/a;->K(Lcom/airbnb/epoxy/Carousel$b;)V

    .line 163
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v8, v6}, Lc8/a;->E(Ljava/lang/String;)Lc8/a;

    .line 164
    new-instance v6, Lcom/google/android/gms/internal/measurement/j2;

    const/4 v9, 0x5

    .line 165
    invoke-direct {v6, v9}, Lcom/google/android/gms/internal/measurement/j2;-><init>(I)V

    .line 166
    invoke-virtual {v8, v6}, Lc8/a;->H(Lcom/airbnb/epoxy/b0;)Lc8/a;

    .line 167
    new-instance v6, Lcom/apple/android/music/library3/X0;

    .line 168
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 169
    invoke-virtual {v8, v6}, Lc8/a;->J(Lcom/airbnb/epoxy/i0;)Lc8/a;

    .line 170
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 171
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 172
    array-length v9, v3

    const/4 v11, 0x0

    :goto_2c
    if-ge v11, v9, :cond_42

    aget-object v12, v3, v11

    .line 173
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v13

    if-eqz v13, :cond_40

    .line 174
    invoke-static {v12, v4}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    move-object/from16 v19, v3

    .line 175
    new-instance v3, Lcom/apple/android/music/E1;

    invoke-direct {v3}, Lcom/apple/android/music/E1;-><init>()V

    move/from16 v20, v9

    .line 176
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v9

    move/from16 v21, v11

    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v11

    move/from16 v22, v14

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 177
    invoke-virtual {v3, v9}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 178
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    move-result-object v9

    .line 179
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 180
    iput-object v9, v3, Lcom/apple/android/music/E1;->M:Ljava/lang/String;

    .line 181
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    move-result-object v9

    .line 182
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 183
    iput-object v9, v3, Lcom/apple/android/music/E1;->Q:Ljava/lang/String;

    .line 184
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    move-result v9

    .line 185
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 186
    iput v9, v3, Lcom/apple/android/music/E1;->L:F

    .line 187
    iget-object v9, v0, LX8/m0;->f:Lq8/W2;

    move-object/from16 v18, v5

    const/4 v11, 0x0

    const/4 v14, 0x0

    invoke-virtual {v12, v11, v14}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v5

    invoke-virtual {v9, v5}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 188
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 189
    iput-object v5, v3, Lcom/apple/android/music/E1;->T:Ljava/lang/Integer;

    .line 190
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v5

    .line 191
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 192
    iput-object v5, v3, Lcom/apple/android/music/E1;->x:Ljava/lang/String;

    .line 193
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    move-result-object v5

    .line 194
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 195
    iput-object v5, v3, Lcom/apple/android/music/E1;->y:Ljava/lang/String;

    .line 196
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 197
    iput-object v13, v3, Lcom/apple/android/music/E1;->H:Ljava/lang/String;

    .line 198
    new-instance v5, LX8/e0;

    invoke-direct {v5, v12, v0, v7}, LX8/e0;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LX8/m0;Lcom/apple/android/music/common/t0;)V

    .line 199
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 200
    iput-object v5, v3, Lcom/apple/android/music/E1;->k:LX8/e0;

    .line 201
    new-instance v5, LX8/f0;

    invoke-direct {v5, v0, v12}, LX8/f0;-><init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 202
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 203
    iput-object v5, v3, Lcom/apple/android/music/E1;->l:LX8/f0;

    goto :goto_2d

    :cond_40
    move-object/from16 v19, v3

    move-object/from16 v18, v5

    move/from16 v20, v9

    move/from16 v21, v11

    move/from16 v22, v14

    const/4 v14, 0x0

    .line 204
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    const/4 v3, 0x0

    :goto_2d
    if-eqz v3, :cond_41

    .line 205
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_41
    const/16 v17, 0x1

    add-int/lit8 v11, v21, 0x1

    move-object/from16 v5, v18

    move-object/from16 v3, v19

    move/from16 v9, v20

    move/from16 v14, v22

    goto/16 :goto_2c

    :cond_42
    move/from16 v22, v14

    const/4 v14, 0x0

    .line 206
    invoke-virtual {v8, v6}, Lc8/a;->F(Ljava/util/ArrayList;)Lc8/a;

    .line 207
    invoke-interface {v2, v8}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto :goto_2e

    :cond_43
    move/from16 v22, v14

    const/4 v14, 0x0

    :goto_2e
    const/4 v6, 0x2

    :goto_2f
    const/4 v7, 0x0

    :goto_30
    const/4 v9, 0x3

    goto/16 :goto_f

    .line 208
    :goto_31
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v0, v1, v2, v3, v4}, LX8/m0;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;)V

    goto :goto_2e

    :cond_44
    move/from16 v22, v14

    move-object/from16 v1, v23

    const/4 v14, 0x0

    .line 209
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v0, v1, v2, v4}, LX8/m0;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;)V

    goto :goto_2e

    :sswitch_6
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v14, 0x0

    .line 210
    const-string v5, "Default+Copy"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_45

    goto :goto_2e

    :cond_45
    if-eqz v0, :cond_55

    if-nez v8, :cond_46

    goto :goto_32

    .line 211
    :cond_46
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x9

    if-eq v0, v5, :cond_54

    :goto_32
    if-nez v8, :cond_47

    goto :goto_33

    .line 212
    :cond_47
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0xe

    if-eq v0, v5, :cond_54

    :goto_33
    if-nez v8, :cond_48

    goto :goto_34

    .line 213
    :cond_48
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x2a

    if-eq v0, v5, :cond_54

    :goto_34
    if-nez v8, :cond_49

    goto :goto_35

    .line 214
    :cond_49
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v6, 0x2

    if-eq v0, v6, :cond_54

    :goto_35
    if-nez v8, :cond_4a

    goto :goto_36

    .line 215
    :cond_4a
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x4

    if-eq v0, v5, :cond_54

    :goto_36
    if-nez v8, :cond_4b

    goto :goto_37

    .line 216
    :cond_4b
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x3

    if-ne v0, v5, :cond_4c

    goto :goto_3d

    :cond_4c
    :goto_37
    if-nez v8, :cond_4d

    goto :goto_38

    .line 217
    :cond_4d
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v11, 0x1

    if-ne v0, v11, :cond_4e

    .line 218
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v3, 0x0

    .line 219
    invoke-virtual {v0, v1, v2, v4, v3}, LX8/m0;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2e

    :cond_4e
    :goto_38
    if-nez v8, :cond_4f

    goto :goto_39

    .line 220
    :cond_4f
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x6

    if-eq v0, v5, :cond_53

    :goto_39
    if-nez v8, :cond_50

    goto :goto_3a

    .line 221
    :cond_50
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x21

    if-eq v0, v5, :cond_53

    :goto_3a
    if-nez v8, :cond_51

    goto :goto_3b

    .line 222
    :cond_51
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x1b

    if-ne v0, v5, :cond_52

    goto :goto_3c

    .line 223
    :cond_52
    :goto_3b
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_2e

    .line 224
    :cond_53
    :goto_3c
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v5, 0x0

    .line 225
    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2e

    .line 226
    :cond_54
    :goto_3d
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v5, 0x0

    .line 227
    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2e

    .line 228
    :cond_55
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_2e

    :sswitch_7
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v14, 0x0

    .line 229
    const-string v5, "Exclusive"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_56

    goto/16 :goto_2e

    :cond_56
    :goto_3e
    if-eqz v0, :cond_5b

    if-nez v8, :cond_57

    goto :goto_3f

    .line 230
    :cond_57
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0xe

    if-ne v0, v5, :cond_58

    .line 231
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v0, v1, v2, v4}, LX8/m0;->i(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;)V

    goto/16 :goto_2e

    :cond_58
    :goto_3f
    if-nez v8, :cond_59

    goto :goto_40

    .line 232
    :cond_59
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v6, 0x2

    if-ne v0, v6, :cond_5a

    .line 233
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v5, 0x0

    .line 234
    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2e

    .line 235
    :cond_5a
    :goto_40
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_2e

    .line 236
    :cond_5b
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_5c

    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    if-eqz v0, :cond_5c

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object v0

    if-eqz v0, :cond_5c

    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    if-eqz v0, :cond_5c

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    goto :goto_41

    :cond_5c
    const/4 v0, 0x0

    :goto_41
    if-nez v0, :cond_5d

    goto :goto_42

    .line 237
    :cond_5d
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    const/4 v6, 0x2

    if-eq v5, v6, :cond_61

    :goto_42
    if-nez v0, :cond_5e

    goto :goto_43

    .line 238
    :cond_5e
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    const/16 v6, 0xe

    if-eq v5, v6, :cond_61

    :goto_43
    if-nez v0, :cond_5f

    goto :goto_44

    .line 239
    :cond_5f
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x9

    if-ne v0, v5, :cond_60

    goto :goto_45

    .line 240
    :cond_60
    :goto_44
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v3, 0x0

    .line 241
    invoke-virtual {v0, v1, v2, v3}, LX8/m0;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;)V

    goto/16 :goto_2e

    .line 242
    :cond_61
    :goto_45
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_2e

    :sswitch_8
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v14, 0x0

    .line 243
    const-string v5, "SmallStack"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_62

    goto/16 :goto_2e

    :cond_62
    if-eqz v0, :cond_6e

    if-nez v8, :cond_63

    goto :goto_46

    .line 244
    :cond_63
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x9

    if-eq v0, v5, :cond_66

    :goto_46
    if-nez v8, :cond_64

    goto :goto_47

    .line 245
    :cond_64
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x4

    if-eq v0, v5, :cond_66

    :goto_47
    if-nez v8, :cond_65

    goto :goto_48

    .line 246
    :cond_65
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x3

    if-ne v0, v5, :cond_67

    :cond_66
    const/4 v6, 0x2

    goto :goto_4d

    :cond_67
    :goto_48
    if-nez v8, :cond_68

    goto :goto_49

    .line 247
    :cond_68
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v11, 0x1

    if-ne v0, v11, :cond_69

    .line 248
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v3, 0x0

    .line 249
    invoke-virtual {v0, v1, v2, v4, v3}, LX8/m0;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2e

    :cond_69
    :goto_49
    if-nez v8, :cond_6a

    goto :goto_4a

    .line 250
    :cond_6a
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0xe

    if-eq v0, v5, :cond_6d

    :goto_4a
    if-nez v8, :cond_6b

    const/4 v6, 0x2

    goto :goto_4b

    .line 251
    :cond_6b
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v6, 0x2

    if-ne v0, v6, :cond_6c

    goto :goto_4c

    .line 252
    :cond_6c
    :goto_4b
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_2f

    :cond_6d
    const/4 v6, 0x2

    .line 253
    :goto_4c
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v5, 0x0

    .line 254
    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2f

    .line 255
    :goto_4d
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v5, 0x0

    .line 256
    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2f

    :cond_6e
    const/4 v6, 0x2

    .line 257
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_2f

    :sswitch_9
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v6, 0x2

    const/4 v14, 0x0

    .line 258
    const-string v5, "Default"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6f

    goto/16 :goto_2f

    :cond_6f
    if-eqz v0, :cond_78

    if-nez v8, :cond_70

    goto :goto_4e

    .line 259
    :cond_70
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v11, 0x1

    if-ne v0, v11, :cond_71

    .line 260
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v3, 0x0

    .line 261
    invoke-virtual {v0, v1, v2, v4, v3}, LX8/m0;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2f

    :cond_71
    :goto_4e
    if-nez v8, :cond_72

    goto :goto_4f

    .line 262
    :cond_72
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x2a

    if-eq v0, v5, :cond_77

    :goto_4f
    if-nez v8, :cond_73

    goto :goto_50

    .line 263
    :cond_73
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x4

    if-eq v0, v5, :cond_77

    :goto_50
    if-nez v8, :cond_74

    goto :goto_51

    .line 264
    :cond_74
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x21

    if-eq v0, v5, :cond_77

    :goto_51
    if-nez v8, :cond_75

    goto :goto_52

    .line 265
    :cond_75
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x1b

    if-ne v0, v5, :cond_76

    goto :goto_53

    .line 266
    :cond_76
    :goto_52
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_2f

    .line 267
    :cond_77
    :goto_53
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v5, 0x0

    .line 268
    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2f

    .line 269
    :cond_78
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x18

    const/4 v4, 0x0

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_2f

    :sswitch_a
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v6, 0x2

    const/4 v14, 0x0

    .line 270
    const-string v5, "Exclusive+ShortCopy"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_79

    goto/16 :goto_2f

    :cond_79
    :goto_54
    if-eqz v0, :cond_7a

    .line 271
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/16 v5, 0x10

    invoke-static/range {v0 .. v5}, LX8/m0;->c(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;I)V

    goto/16 :goto_2f

    .line 272
    :cond_7a
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v7, 0x0

    .line 273
    invoke-virtual {v0, v1, v2, v7}, LX8/m0;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;)V

    goto/16 :goto_30

    :cond_7b
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v14, 0x0

    if-eqz v0, :cond_89

    if-nez v8, :cond_7c

    goto :goto_55

    .line 274
    :cond_7c
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x9

    if-eq v0, v5, :cond_87

    :goto_55
    if-nez v8, :cond_7d

    goto :goto_56

    .line 275
    :cond_7d
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x2a

    if-eq v0, v5, :cond_87

    :goto_56
    if-nez v8, :cond_7e

    goto :goto_57

    .line 276
    :cond_7e
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v5, 0x4

    if-eq v0, v5, :cond_87

    :goto_57
    if-nez v8, :cond_7f

    const/4 v9, 0x3

    goto :goto_58

    .line 277
    :cond_7f
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v9, 0x3

    if-eq v0, v9, :cond_88

    :goto_58
    if-nez v8, :cond_80

    goto :goto_59

    .line 278
    :cond_80
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x21

    if-eq v0, v5, :cond_88

    :goto_59
    if-nez v8, :cond_81

    goto :goto_5a

    .line 279
    :cond_81
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v5, 0x1b

    if-ne v0, v5, :cond_82

    goto :goto_5e

    :cond_82
    :goto_5a
    if-nez v8, :cond_83

    goto :goto_5c

    .line 280
    :cond_83
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v11, 0x1

    if-ne v0, v11, :cond_85

    .line 281
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v3

    if-eqz v3, :cond_84

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLockupStyle()Ljava/lang/String;

    move-result-object v3

    goto :goto_5b

    :cond_84
    move-object v3, v7

    :goto_5b
    iget-object v4, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->recommendationId:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v3, v4}, LX8/m0;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_f

    .line 282
    :cond_85
    :goto_5c
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v4

    if-eqz v4, :cond_86

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLockupStyle()Ljava/lang/String;

    move-result-object v4

    goto :goto_5d

    :cond_86
    move-object v4, v7

    :goto_5d
    iget-object v5, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->recommendationId:Ljava/lang/String;

    invoke-virtual/range {v0 .. v5}, LX8/m0;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_f

    :cond_87
    const/4 v9, 0x3

    .line 283
    :cond_88
    :goto_5e
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    const/4 v4, 0x0

    iget-object v5, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->recommendationId:Ljava/lang/String;

    invoke-virtual/range {v0 .. v5}, LX8/m0;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_f

    :cond_89
    const/4 v9, 0x3

    if-nez v8, :cond_8a

    goto :goto_60

    .line 284
    :cond_8a
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v11, 0x1

    if-ne v0, v11, :cond_8c

    .line 285
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v3

    if-eqz v3, :cond_8b

    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLockupStyle()Ljava/lang/String;

    move-result-object v3

    goto :goto_5f

    :cond_8b
    move-object v3, v7

    :goto_5f
    iget-object v4, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->recommendationId:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v3, v4}, LX8/m0;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_f

    .line 286
    :cond_8c
    :goto_60
    iget-object v0, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v4

    if-eqz v4, :cond_8d

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getLockupStyle()Ljava/lang/String;

    move-result-object v4

    goto :goto_61

    :cond_8d
    move-object v4, v7

    :goto_61
    iget-object v5, v2, Lcom/apple/android/music/room/MultiRoomEpoxyController;->recommendationId:Ljava/lang/String;

    invoke-virtual/range {v0 .. v5}, LX8/m0;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/room/MultiRoomEpoxyController;ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_f

    :cond_8e
    move-object/from16 v24, v11

    move/from16 v25, v12

    move/from16 v22, v14

    const/4 v6, 0x2

    const/4 v7, 0x0

    const/4 v9, 0x3

    move v14, v13

    goto/16 :goto_f

    :goto_62
    add-int/lit8 v0, v22, 0x1

    move-object/from16 v2, p0

    move-object/from16 v6, p1

    move v13, v14

    move v3, v15

    move/from16 v9, v17

    move-object/from16 v11, v24

    move/from16 v12, v25

    move v14, v0

    goto/16 :goto_3

    :cond_8f
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x64d47cdc -> :sswitch_a
        -0x40b391df -> :sswitch_9
        -0x4086da1f -> :sswitch_8
        -0x24062182 -> :sswitch_7
        -0x1fe9ab41 -> :sswitch_6
        -0x4419a6 -> :sswitch_5
        0x21ff66 -> :sswitch_4
        0x32eda20c -> :sswitch_3
        0x409cad34 -> :sswitch_2
        0x5281898c -> :sswitch_1
        0x65019682 -> :sswitch_0
    .end sparse-switch
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/MultiRoomEpoxyController;->buildModels(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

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
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    .line 7
    .line 8
    iget-object p0, p0, LX8/m0;->g:Lcom/apple/android/music/room/h;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/room/h;->b:Lc8/b;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lc8/b;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lc8/b;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/room/h;->a:Ljava/util/LinkedHashSet;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/room/h;->c:Lcom/apple/android/music/room/h$a;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    instance-of p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 39
    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    check-cast p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 p0, 0x0

    .line 46
    :goto_0
    if-eqz p0, :cond_1

    .line 47
    .line 48
    const/4 p1, 0x1

    .line 49
    iput-boolean p1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;->b0:Z

    .line 50
    .line 51
    :cond_1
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
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomEpoxyController;->editorialModel:LX8/m0;

    .line 7
    .line 8
    iget-object p0, p0, LX8/m0;->g:Lcom/apple/android/music/room/h;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/room/h;->b:Lc8/b;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lc8/b;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/room/h;->a:Ljava/util/LinkedHashSet;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/room/h;->c:Lcom/apple/android/music/room/h$a;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
