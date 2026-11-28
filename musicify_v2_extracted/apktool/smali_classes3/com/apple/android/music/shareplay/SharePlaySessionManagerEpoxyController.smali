.class public final Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/TypedEpoxyController<",
        "[",
        "Lwc/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 \r2\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0014\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u000c\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "",
        "Lwc/a;",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Landroid/content/Context;)V",
        "participants",
        "",
        "buildModels",
        "([Lwc/a;)V",
        "Landroid/content/Context;",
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

.field public static final Companion:Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "SharePlaySessionManagerEpoxyController"


# instance fields
.field private final context:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;->Companion:Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/airbnb/epoxy/TypedEpoxyController;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;->context:Landroid/content/Context;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/c1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;->buildModels$lambda$3$lambda$2(Lcom/apple/android/music/c1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;->buildModels$lambda$3$lambda$2$lambda$1$lambda$0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$3$lambda$2(Lcom/apple/android/music/c1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p1, p0, Lq8/Dc;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    check-cast p0, Lq8/Dc;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    :goto_0
    if-eqz p0, :cond_1

    .line 12
    .line 13
    new-instance p1, LWa/a;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lq8/Dc;->Y:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method private static final buildModels$lambda$3$lambda$2$lambda$1$lambda$0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/player/X;->b()LZ9/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, LZ9/a;->b()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, [Lwc/a;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;->buildModels([Lwc/a;)V

    return-void
.end method

.method public buildModels([Lwc/a;)V
    .locals 8

    const-string v0, "participants"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    array-length v0, p1

    .line 3
    new-instance v1, Lcom/apple/android/music/c1;

    invoke-direct {v1}, Lcom/apple/android/music/c1;-><init>()V

    .line 4
    const-string v2, "active_users_item"

    invoke-virtual {v1, v2}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    const v2, 0x7f08077b

    .line 5
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 6
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 7
    iput-object v2, v1, Lcom/apple/android/music/c1;->l:Ljava/lang/Integer;

    .line 8
    iget-object v2, p0, Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;->context:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const v4, 0x7f12002b

    invoke-virtual {v2, v4, v0, v3}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 9
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 10
    iput-object v0, v1, Lcom/apple/android/music/c1;->x:Ljava/lang/String;

    .line 11
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 13
    iput-object v0, v1, Lcom/apple/android/music/c1;->H:Ljava/lang/Boolean;

    .line 14
    new-instance v0, LCg/a;

    const/4 v2, 0x3

    invoke-direct {v0, v2}, LCg/a;-><init>(I)V

    .line 15
    invoke-virtual {v1}, Lcom/airbnb/epoxy/w;->t()V

    .line 16
    iput-object v0, v1, Lcom/apple/android/music/c1;->k:LCg/a;

    .line 17
    invoke-interface {p0, v1}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 18
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_3

    aget-object v2, p1, v1

    .line 19
    new-instance v3, Lcom/apple/android/music/c1;

    invoke-direct {v3}, Lcom/apple/android/music/c1;-><init>()V

    .line 20
    iget-object v4, v2, Lwc/a;->a:Ljava/lang/String;

    .line 21
    sget-object v5, Lsi/c;->a:Lsi/c$a;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    sget-object v5, Lsi/c;->b:Lsi/a;

    .line 23
    invoke-virtual {v5}, Lsi/a;->b()I

    move-result v5

    .line 24
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "listItem"

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 25
    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 26
    iget-object v4, v2, Lwc/a;->d:Ljava/lang/String;

    .line 27
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 28
    iput-object v4, v3, Lcom/apple/android/music/c1;->x:Ljava/lang/String;

    .line 29
    iget-object v5, p0, Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;->context:Landroid/content/Context;

    const v6, 0x7f1409b9

    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 30
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 31
    iput-object v5, v3, Lcom/apple/android/music/c1;->y:Ljava/lang/String;

    .line 32
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    const/4 v5, 0x0

    .line 33
    iput-object v5, v3, Lcom/apple/android/music/c1;->l:Ljava/lang/Integer;

    .line 34
    iget-object v5, v2, Lwc/a;->h:Ljava/lang/String;

    .line 35
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 36
    iput-object v5, v3, Lcom/apple/android/music/c1;->M:Ljava/lang/String;

    .line 37
    iget-object v5, v2, Lwc/a;->h:Ljava/lang/String;

    if-eqz v5, :cond_0

    .line 38
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_1

    .line 39
    :cond_0
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 40
    iput-object v4, v3, Lcom/apple/android/music/c1;->Q:Ljava/lang/String;

    .line 41
    :cond_1
    invoke-static {p1, v2}, Lbi/n;->Y([Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v2

    array-length v4, p1

    add-int/lit8 v4, v4, -0x1

    if-ne v2, v4, :cond_2

    .line 42
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 43
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 44
    iput-object v2, v3, Lcom/apple/android/music/c1;->L:Ljava/lang/Boolean;

    .line 45
    :cond_2
    invoke-interface {p0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method
