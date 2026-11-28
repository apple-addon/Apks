.class public final Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;
.super Landroidx/recyclerview/widget/RecyclerView$n;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;",
        "Landroidx/recyclerview/widget/RecyclerView$n;",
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


# instance fields
.field public final M:F

.field public final Q:I

.field public final T:I

.field public final U:I

.field public final V:I

.field public final W:I

.field public final X:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(FLandroid/content/Context;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x1fc

    move-object v1, p0

    move v3, p1

    move-object v2, p2

    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(Landroid/content/Context;FILjava/lang/Integer;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;FIIIIILjava/lang/Integer;LR6/b;)V
    .locals 0

    const-string p9, "context"

    invoke-static {p1, p9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$n;-><init>()V

    .line 4
    iput p2, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->M:F

    .line 5
    iput p3, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->Q:I

    .line 6
    iput p4, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->T:I

    .line 7
    iput p5, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->U:I

    .line 8
    iput p6, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->V:I

    .line 9
    iput p7, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->W:I

    .line 10
    iput-object p8, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->X:Ljava/lang/Integer;

    const/4 p2, -0x1

    if-ne p7, p2, :cond_1

    .line 11
    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    move-result p4

    const p6, 0x7f0703f3

    if-eqz p4, :cond_0

    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    invoke-virtual {p4, p6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    invoke-virtual {p4, p6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    .line 14
    div-int/lit8 p4, p4, 0x2

    .line 15
    :goto_0
    iput p4, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->W:I

    :cond_1
    const p4, 0x7f07013a

    if-ne p3, p2, :cond_2

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p3

    .line 17
    iput p3, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->Q:I

    :cond_2
    if-ne p5, p2, :cond_3

    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    .line 19
    iput p2, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->U:I

    :cond_3
    if-nez p8, :cond_4

    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, p4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    .line 21
    div-int/lit8 p1, p1, 0x2

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;->X:Ljava/lang/Integer;

    :cond_4
    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;FILjava/lang/Integer;I)V
    .locals 10

    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_0

    const/4 p3, -0x1

    :cond_0
    move v3, p3

    and-int/lit16 p3, p5, 0x80

    if-eqz p3, :cond_1

    const/4 p4, 0x0

    :cond_1
    move-object v8, p4

    const/4 v4, 0x0

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, -0x1

    const/4 v9, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    .line 2
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/common/recyclerview/CarouselConfiguringLayoutManager;-><init>(Landroid/content/Context;FIIIIILjava/lang/Integer;LR6/b;)V

    return-void
.end method


# virtual methods
.method public final F()Landroidx/recyclerview/widget/RecyclerView$o;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "This is a dummy layout used ONLY to provide padding and peek values for an epoxy Carousel. DO NOT USE AS A NORMAL LAYOUT MANAGER!"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
