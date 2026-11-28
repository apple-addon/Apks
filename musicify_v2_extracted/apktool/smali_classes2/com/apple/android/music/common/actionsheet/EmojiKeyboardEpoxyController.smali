.class public final Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/TypedEpoxyController<",
        "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0012\u0010\r\u001a\u00020\u000e2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u000cX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;",
        "context",
        "Landroid/content/Context;",
        "viewModel",
        "Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V",
        "getContext",
        "()Landroid/content/Context;",
        "TAG",
        "",
        "buildModels",
        "",
        "emojisResult",
        "populateModel",
        "emojiItems",
        "",
        "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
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

.field private final viewModel:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V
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
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->context:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 17
    .line 18
    const-string p1, "EmojiKeyboardEpoxyController"

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->populateModel$lambda$6$lambda$5$lambda$4$lambda$3(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/X;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->populateModel$lambda$6$lambda$5$lambda$4(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/X;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p1, p0, p2}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->populateModel$lambda$6$lambda$5$lambda$4$lambda$2(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final populateModel(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 20
    .line 21
    new-instance v1, Lcom/apple/android/music/X;

    .line 22
    .line 23
    invoke-direct {v1}, Lcom/apple/android/music/X;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getEmojiInUnicode()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 38
    .line 39
    .line 40
    iput-object v2, v1, Lcom/apple/android/music/X;->l:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getHasVariation()Z

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getVariationList()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getHasVariation()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 61
    .line 62
    .line 63
    iput-object v2, v1, Lcom/apple/android/music/X;->x:Ljava/lang/Boolean;

    .line 64
    .line 65
    new-instance v2, LOd/h;

    .line 66
    .line 67
    invoke-direct {v2, v0, p0}, LOd/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 71
    .line 72
    .line 73
    iput-object v2, v1, Lcom/apple/android/music/X;->k:LOd/h;

    .line 74
    .line 75
    invoke-interface {p0, v1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    return-void
.end method

.method private static final populateModel$lambda$6$lambda$5$lambda$4(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/X;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 4
    .line 5
    new-instance p4, Lcom/apple/android/music/common/actionsheet/H;

    .line 6
    .line 7
    invoke-direct {p4, p1, p0}, Lcom/apple/android/music/common/actionsheet/H;-><init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p4}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 14
    .line 15
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 16
    .line 17
    new-instance p3, Lcom/apple/android/music/common/actionsheet/I;

    .line 18
    .line 19
    invoke-direct {p3, p1, p0}, Lcom/apple/android/music/common/actionsheet/I;-><init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private static final populateModel$lambda$6$lambda$5$lambda$4$lambda$2(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Landroid/view/View;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getHasVariation()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/common/views/Y;

    .line 10
    .line 11
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/views/Y;-><init>(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->updateSelectedEmojiKeyVariation(Lcom/apple/android/music/common/views/Y;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method private static final populateModel$lambda$6$lambda$5$lambda$4$lambda$3(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getEmojiInUnicode()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->updateEmojiKeySelected(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public buildModels(Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->getEmojiItems()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->getEmojiItems()Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->populateModel(Ljava/util/List;)V

    :cond_0
    if-eqz p1, :cond_2

    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;->getEmojiGroups()Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    check-cast p1, Ljava/lang/Iterable;

    .line 5
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;->getSubGroups()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .line 7
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->getEmojis()Ljava/util/List;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->populateModel(Ljava/util/List;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->buildModels(Lcom/apple/android/music/data/emoji/providermodel/EmojiResult;)V

    return-void
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method
