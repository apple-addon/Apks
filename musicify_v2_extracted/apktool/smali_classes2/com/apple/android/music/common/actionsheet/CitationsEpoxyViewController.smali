.class public final Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/TypedEpoxyController<",
        "[",
        "Lcom/apple/android/music/mediaapi/models/internals/Citation;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0011\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0014\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Citation;",
        "Lcom/apple/android/music/common/actionsheet/T$a;",
        "onItemClickListener",
        "<init>",
        "(Lcom/apple/android/music/common/actionsheet/T$a;)V",
        "citations",
        "",
        "buildModels",
        "([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V",
        "Lcom/apple/android/music/common/actionsheet/T$a;",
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
.field private final onItemClickListener:Lcom/apple/android/music/common/actionsheet/T$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/T$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/TypedEpoxyController;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;->onItemClickListener:Lcom/apple/android/music/common/actionsheet/T$a;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;Lcom/apple/android/music/mediaapi/models/internals/Citation;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;->buildModels$lambda$4$lambda$3$lambda$2$lambda$1(Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;Lcom/apple/android/music/mediaapi/models/internals/Citation;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;Lcom/apple/android/music/mediaapi/models/internals/Citation;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;->buildModels$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;Lcom/apple/android/music/mediaapi/models/internals/Citation;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;Lcom/apple/android/music/mediaapi/models/internals/Citation;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 4
    .line 5
    new-instance p3, Lcom/apple/android/music/common/actionsheet/F;

    .line 6
    .line 7
    invoke-direct {p3, p0, p1}, Lcom/apple/android/music/common/actionsheet/F;-><init>(Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;Lcom/apple/android/music/mediaapi/models/internals/Citation;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static final buildModels$lambda$4$lambda$3$lambda$2$lambda$1(Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;Lcom/apple/android/music/mediaapi/models/internals/Citation;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;->onItemClickListener:Lcom/apple/android/music/common/actionsheet/T$a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/common/actionsheet/T$a;->a(Lcom/apple/android/music/mediaapi/models/internals/Citation;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/internals/Citation;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;->buildModels([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V

    return-void
.end method

.method public buildModels([Lcom/apple/android/music/mediaapi/models/internals/Citation;)V
    .locals 5

    const-string v0, "citations"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/apple/android/music/t0;

    invoke-direct {v0}, Lcom/apple/android/music/t0;-><init>()V

    .line 3
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f140840

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "getString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {v0}, Lcom/airbnb/epoxy/w;->t()V

    .line 5
    iput-object v1, v0, Lcom/apple/android/music/t0;->k:Ljava/lang/String;

    .line 6
    const-string v1, "title"

    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 7
    invoke-interface {p0, v0}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 8
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    .line 9
    new-instance v3, Lcom/apple/android/music/s0;

    invoke-direct {v3}, Lcom/apple/android/music/s0;-><init>()V

    .line 10
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    move-result-object v4

    .line 11
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 12
    iput-object v4, v3, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 13
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getId()Ljava/lang/String;

    move-result-object v4

    .line 14
    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 15
    new-instance v4, Lcom/apple/android/music/common/actionsheet/G;

    invoke-direct {v4, p0, v2}, Lcom/apple/android/music/common/actionsheet/G;-><init>(Lcom/apple/android/music/common/actionsheet/CitationsEpoxyViewController;Lcom/apple/android/music/mediaapi/models/internals/Citation;)V

    .line 16
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 17
    iput-object v4, v3, Lcom/apple/android/music/s0;->k:Lcom/airbnb/epoxy/b0;

    .line 18
    invoke-interface {p0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
