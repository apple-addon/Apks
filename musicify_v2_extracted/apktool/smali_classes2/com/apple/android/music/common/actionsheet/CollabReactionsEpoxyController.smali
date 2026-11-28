.class public final Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/TypedEpoxyController<",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0018\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "context",
        "Landroid/content/Context;",
        "viewModel",
        "Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V",
        "getContext",
        "()Landroid/content/Context;",
        "getViewModel",
        "()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;",
        "TAG",
        "",
        "buildModels",
        "",
        "data",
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
.field private final TAG:Ljava/lang/String;

.field private final context:Landroid/content/Context;

.field private final viewModel:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;)V
    .locals 1

    .line 1
    const-string v0, "context"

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
    invoke-direct {p0}, Lcom/airbnb/epoxy/TypedEpoxyController;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;->context:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 17
    .line 18
    const-string p1, "CollabReactionsEpoxyController"

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;->buildModels(Ljava/util/List;)V

    return-void
.end method

.method public buildModels(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_5

    .line 2
    check-cast p1, Ljava/lang/Iterable;

    .line 3
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    new-instance v1, Lcom/apple/android/music/w0;

    invoke-direct {v1}, Lcom/apple/android/music/w0;-><init>()V

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_0
    move-object v2, v3

    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 6
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 8
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    move-result-object v2

    .line 9
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 10
    iput-object v2, v1, Lcom/apple/android/music/w0;->k:Ljava/lang/String;

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_2
    move-object v2, v3

    .line 12
    :goto_2
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 13
    iput-object v2, v1, Lcom/apple/android/music/w0;->l:Ljava/lang/String;

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    move-result-object v0

    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;

    if-eqz v2, :cond_3

    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;

    goto :goto_3

    :cond_3
    move-object v0, v3

    :goto_3
    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;->getPersonArtworkURL()Ljava/lang/String;

    move-result-object v3

    .line 15
    :cond_4
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 16
    iput-object v3, v1, Lcom/apple/android/music/w0;->x:Ljava/lang/String;

    .line 17
    invoke-interface {p0, v1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto :goto_0

    :cond_5
    return-void
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getViewModel()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/CollabReactionsEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 2
    .line 3
    return-object p0
.end method
