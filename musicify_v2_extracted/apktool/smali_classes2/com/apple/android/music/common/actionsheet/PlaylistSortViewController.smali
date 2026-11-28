.class public final Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;
.super Lcom/airbnb/epoxy/TypedEpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/TypedEpoxyController<",
        "[",
        "Lcom/apple/android/music/common/actionsheet/M$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000c\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\"\u0010\u0013\u001a\u0010\u0012\u000c\u0012\n \u0012*\u0004\u0018\u00010\u00040\u00040\u00118\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;",
        "Lcom/airbnb/epoxy/TypedEpoxyController;",
        "",
        "Lcom/apple/android/music/common/actionsheet/M$a;",
        "Landroid/content/Context;",
        "context",
        "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;",
        "viewModel",
        "<init>",
        "(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;)V",
        "playlistSortOptions",
        "",
        "buildModels",
        "([Lcom/apple/android/music/common/actionsheet/M$a;)V",
        "Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;",
        "getViewModel",
        "()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;",
        "Ljava/lang/ref/WeakReference;",
        "kotlin.jvm.PlatformType",
        "contextRef",
        "Ljava/lang/ref/WeakReference;",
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
.field private final contextRef:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private final viewModel:Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;)V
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
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->viewModel:Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 15
    .line 16
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->contextRef:Ljava/lang/ref/WeakReference;

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/actionsheet/M$a;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->buildModels$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/common/actionsheet/M$a;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/common/actionsheet/M$a;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->buildModels$lambda$4$lambda$3$lambda$2$lambda$1(Lcom/apple/android/music/common/actionsheet/M$a;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/common/actionsheet/M$a;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p2, p3, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 4
    .line 5
    new-instance p3, Lcom/apple/android/music/common/actionsheet/P;

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    invoke-direct {p3, p0, p4, p1}, Lcom/apple/android/music/common/actionsheet/P;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static final buildModels$lambda$4$lambda$3$lambda$2$lambda$1(Lcom/apple/android/music/common/actionsheet/M$a;Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->viewModel:Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string p2, "viewModel"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/M$a;->e()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->setSortSelection(Ljava/lang/Integer;)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->postEvent(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, [Lcom/apple/android/music/common/actionsheet/M$a;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->buildModels([Lcom/apple/android/music/common/actionsheet/M$a;)V

    return-void
.end method

.method public buildModels([Lcom/apple/android/music/common/actionsheet/M$a;)V
    .locals 9

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->contextRef:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/Context;

    if-nez v2, :cond_0

    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v2

    .line 3
    :cond_0
    new-instance v3, Lcom/apple/android/music/t0;

    invoke-direct {v3}, Lcom/apple/android/music/t0;-><init>()V

    const v4, 0x7f140804

    .line 4
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    const-string v5, "getString(...)"

    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 6
    iput-object v4, v3, Lcom/apple/android/music/t0;->k:Ljava/lang/String;

    .line 7
    const-string v4, "title"

    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 8
    invoke-interface {p0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    if-eqz p1, :cond_3

    .line 9
    array-length v3, p1

    move v4, v0

    :goto_0
    if-ge v4, v3, :cond_3

    aget-object v5, p1, v4

    .line 10
    new-instance v6, Lcom/apple/android/music/s0;

    invoke-direct {v6}, Lcom/apple/android/music/s0;-><init>()V

    .line 11
    invoke-virtual {v5}, Lcom/apple/android/music/common/actionsheet/M$a;->g()I

    move-result v7

    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v7

    .line 12
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 13
    iput-object v7, v6, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 14
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-array v8, v1, [Ljava/lang/Number;

    aput-object v7, v8, v0

    .line 15
    invoke-virtual {v6, v8}, Lcom/airbnb/epoxy/w;->r([Ljava/lang/Number;)V

    .line 16
    iget-object v7, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->viewModel:Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    invoke-virtual {v7}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->getSortDescriptor()Ljava/lang/Integer;

    move-result-object v7

    if-eqz v7, :cond_2

    .line 17
    invoke-virtual {v5}, Lcom/apple/android/music/common/actionsheet/M$a;->e()I

    move-result v7

    iget-object v8, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->viewModel:Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    invoke-virtual {v8}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->getSortDescriptor()Ljava/lang/Integer;

    move-result-object v8

    if-nez v8, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    if-ne v7, v8, :cond_2

    .line 18
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 19
    iput-boolean v1, v6, Lcom/apple/android/music/s0;->x:Z

    .line 20
    iget-object v7, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->viewModel:Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    invoke-virtual {v7}, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;->getSortOrdering()Ljava/lang/Integer;

    move-result-object v7

    .line 21
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 22
    iput-object v7, v6, Lcom/apple/android/music/s0;->y:Ljava/lang/Integer;

    .line 23
    :cond_2
    :goto_1
    new-instance v7, LXg/e;

    invoke-direct {v7, v5, p0}, LXg/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    invoke-virtual {v6}, Lcom/airbnb/epoxy/w;->t()V

    .line 25
    iput-object v7, v6, Lcom/apple/android/music/s0;->k:Lcom/airbnb/epoxy/b0;

    .line 26
    invoke-interface {p0, v6}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    add-int/2addr v4, v1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final getViewModel()Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/PlaylistSortViewController;->viewModel:Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;

    .line 2
    .line 3
    return-object p0
.end method
