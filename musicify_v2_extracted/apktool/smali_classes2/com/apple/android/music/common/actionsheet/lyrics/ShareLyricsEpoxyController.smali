.class public final Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;",
        "Ljava/util/SortedSet<",
        "Ljava/lang/Integer;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040\u00030\u0001B!\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0014\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0016R\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0017R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;",
        "Ljava/util/SortedSet;",
        "",
        "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;",
        "mLineStateViewModel",
        "Landroid/content/Context;",
        "mCtx",
        "Lcom/apple/android/music/common/R0;",
        "mViewCtrl",
        "<init>",
        "(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;Landroid/content/Context;Lcom/apple/android/music/common/R0;)V",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "",
        "onAttachedToRecyclerView",
        "(Landroidx/recyclerview/widget/RecyclerView;)V",
        "songInfo",
        "selectedLines",
        "buildModels",
        "(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/util/SortedSet;)V",
        "Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;",
        "Landroid/content/Context;",
        "Lcom/apple/android/music/common/R0;",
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
.field private final mCtx:Landroid/content/Context;

.field private mLineStateViewModel:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

.field private final mViewCtrl:Lcom/apple/android/music/common/R0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;Landroid/content/Context;Lcom/apple/android/music/common/R0;)V
    .locals 1

    .line 1
    const-string v0, "mCtx"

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
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mLineStateViewModel:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mCtx:Landroid/content/Context;

    .line 17
    .line 18
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mViewCtrl:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    return-void
.end method

.method public static final synthetic access$getMCtx$p(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mCtx:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMLineStateViewModel$p(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;)Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mLineStateViewModel:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public buildModels(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/util/SortedSet;)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;",
            "Ljava/util/SortedSet<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    const-string v2, "songInfo"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "selectedLines"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getSections()Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;

    move-result-object v2

    .line 3
    new-instance v4, Lcom/apple/android/music/ttml/j;

    invoke-direct {v4, v2}, Lcom/apple/android/music/ttml/j;-><init>(Lcom/apple/android/music/ttml/javanative/model/LyricsSectionVector;)V

    .line 4
    invoke-virtual {v4}, Lcom/apple/android/music/ttml/j;->b()I

    move-result v2

    .line 5
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    move-result-object v5

    if-eqz v5, :cond_0

    .line 6
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsShareCharLimit()I

    move-result v5

    goto :goto_0

    :cond_0
    const/16 v5, 0x95

    :goto_0
    const/4 v6, 0x0

    move v7, v6

    :goto_1
    if-ge v7, v2, :cond_11

    .line 7
    invoke-virtual {v4, v7}, Lcom/apple/android/music/ttml/j;->a(I)Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;

    move-result-object v8

    invoke-virtual {v8}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLinePtr;->get()Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;

    move-result-object v8

    .line 8
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-static {v8}, Lcom/apple/android/music/common/actionsheet/lyrics/a;->a(Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;)Ljava/lang/String;

    move-result-object v9

    .line 9
    iget-object v10, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mLineStateViewModel:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    if-eqz v10, :cond_2

    .line 10
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_1

    goto :goto_2

    .line 11
    :cond_1
    invoke-interface {v1}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Integer;

    invoke-interface {v1}, Ljava/util/SortedSet;->last()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Integer;

    invoke-virtual {v10, v11, v12}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->sumCharacterCount(Ljava/lang/Integer;Ljava/lang/Integer;)I

    move-result v10

    goto :goto_3

    :cond_2
    :goto_2
    move v10, v6

    .line 12
    :goto_3
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    move-result v11

    const/4 v12, 0x1

    const/4 v13, 0x0

    if-eqz v11, :cond_3

    if-eqz v9, :cond_6

    .line 13
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    goto :goto_4

    .line 14
    :cond_3
    invoke-interface {v1}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    if-ge v7, v11, :cond_4

    .line 15
    iget-object v11, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mLineStateViewModel:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    if-eqz v11, :cond_6

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-interface {v1}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/Number;

    invoke-virtual {v14}, Ljava/lang/Number;->intValue()I

    move-result v14

    sub-int/2addr v14, v12

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v11, v13, v14}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->sumCharacterCount(Ljava/lang/Integer;Ljava/lang/Integer;)I

    move-result v11

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    goto :goto_4

    .line 16
    :cond_4
    invoke-interface {v1}, Ljava/util/SortedSet;->last()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    move-result v11

    if-le v7, v11, :cond_5

    .line 17
    iget-object v11, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mLineStateViewModel:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    if-eqz v11, :cond_6

    invoke-interface {v1}, Ljava/util/SortedSet;->last()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Number;

    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    move-result v13

    add-int/2addr v13, v12

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v11, v13, v14}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->sumCharacterCount(Ljava/lang/Integer;Ljava/lang/Integer;)I

    move-result v11

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    goto :goto_4

    .line 18
    :cond_5
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    :cond_6
    :goto_4
    if-eqz v13, :cond_7

    .line 19
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v11

    goto :goto_5

    :cond_7
    move v11, v6

    .line 20
    :goto_5
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    move-result v13

    const v14, 0x7f070591

    if-nez v13, :cond_d

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v13

    if-eq v13, v12, :cond_d

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-interface {v1, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_8

    goto/16 :goto_b

    .line 21
    :cond_8
    invoke-interface {v1}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Integer;

    const v15, 0x7f070590

    if-nez v13, :cond_9

    goto :goto_8

    :cond_9
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    if-ne v13, v7, :cond_a

    .line 22
    iget-object v13, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v13

    .line 23
    iget-object v14, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v14}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v14

    invoke-virtual {v14, v15}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v14

    const v15, 0x7f080820

    const v16, 0x7f080825

    const v17, 0x7f1502c5

    :goto_6
    move/from16 v18, v2

    :goto_7
    move/from16 v6, v16

    move/from16 v12, v17

    goto :goto_c

    .line 24
    :cond_a
    :goto_8
    invoke-interface {v1}, Ljava/util/SortedSet;->last()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Integer;

    if-nez v13, :cond_b

    goto :goto_9

    :cond_b
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    if-ne v13, v7, :cond_c

    .line 25
    iget-object v13, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    invoke-virtual {v13, v15}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v13

    .line 26
    iget-object v15, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v15

    invoke-virtual {v15, v14}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v14

    const v15, 0x7f08081e

    const v16, 0x7f080823

    const v17, 0x7f1502c3

    goto :goto_6

    .line 27
    :cond_c
    :goto_9
    iget-object v13, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    invoke-virtual {v13, v15}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v13

    const v15, 0x7f08081f

    const v16, 0x7f080824

    const v17, 0x7f1502c4

    :goto_a
    move/from16 v18, v2

    move v14, v13

    goto :goto_7

    .line 28
    :cond_d
    :goto_b
    iget-object v13, v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->mCtx:Landroid/content/Context;

    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v13

    const v15, 0x7f080821

    const v16, 0x7f080822

    const v17, 0x7f1502c6

    goto :goto_a

    .line 29
    :goto_c
    new-instance v2, Lcom/apple/android/music/b1;

    invoke-direct {v2}, Lcom/apple/android/music/b1;-><init>()V

    .line 30
    invoke-virtual {v3}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAdamId()J

    move-result-wide v19

    invoke-static/range {v19 .. v20}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v19, v4

    invoke-virtual {v8}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    move-result v4

    move/from16 v20, v10

    move/from16 v21, v11

    int-to-long v10, v4

    invoke-virtual {v2, v10, v11, v3}, Lcom/apple/android/music/b1;->N(JLjava/lang/String;)Lcom/apple/android/music/b1;

    .line 31
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 32
    iput-object v9, v2, Lcom/apple/android/music/b1;->y:Ljava/lang/String;

    if-nez v7, :cond_e

    const/4 v3, 0x1

    goto :goto_d

    :cond_e
    const/4 v3, 0x0

    .line 33
    :goto_d
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 34
    iput-boolean v3, v2, Lcom/apple/android/music/b1;->l:Z

    add-int/lit8 v3, v18, -0x1

    if-ne v7, v3, :cond_f

    const/4 v3, 0x1

    goto :goto_e

    :cond_f
    const/4 v3, 0x0

    .line 35
    :goto_e
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 36
    iput-boolean v3, v2, Lcom/apple/android/music/b1;->x:Z

    .line 37
    invoke-virtual {v8}, Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;->getLineId()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v3

    .line 38
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 39
    iput-boolean v3, v2, Lcom/apple/android/music/b1;->L:Z

    add-int v11, v21, v20

    if-gt v11, v5, :cond_10

    const/4 v3, 0x1

    goto :goto_f

    :cond_10
    const/4 v3, 0x0

    .line 40
    :goto_f
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 41
    iput-boolean v3, v2, Lcom/apple/android/music/b1;->H:Z

    .line 42
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 43
    iput v15, v2, Lcom/apple/android/music/b1;->U:I

    .line 44
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 45
    iput v6, v2, Lcom/apple/android/music/b1;->V:I

    .line 46
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 47
    iput v12, v2, Lcom/apple/android/music/b1;->M:I

    .line 48
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 49
    iput v13, v2, Lcom/apple/android/music/b1;->Q:F

    .line 50
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 51
    iput v14, v2, Lcom/apple/android/music/b1;->T:F

    .line 52
    new-instance v3, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController$a;

    invoke-direct {v3, v0, v8}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController$a;-><init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;Lcom/apple/android/music/ttml/javanative/model/LyricsLine$LyricsLineNative;)V

    .line 53
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 54
    iput-object v3, v2, Lcom/apple/android/music/b1;->k:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController$a;

    .line 55
    invoke-interface {v0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v3, p1

    move/from16 v2, v18

    move-object/from16 v4, v19

    const/4 v6, 0x0

    goto/16 :goto_1

    :cond_11
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    check-cast p2, Ljava/util/SortedSet;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;->buildModels(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/util/SortedSet;)V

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
