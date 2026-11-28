.class public final Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;
.super Lcom/airbnb/epoxy/Typed2EpoxyController;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/airbnb/epoxy/Typed2EpoxyController<",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MarketingItems;",
        ">;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \u00172\u0016\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0018B\u0015\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\'\u0010\u0014\u001a\u00020\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0014\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;",
        "Lcom/airbnb/epoxy/Typed2EpoxyController;",
        "",
        "Lcom/apple/android/music/mediaapi/models/MarketingItems;",
        "",
        "Ljava/lang/ref/WeakReference;",
        "Landroid/content/Context;",
        "mCtx",
        "<init>",
        "(Ljava/lang/ref/WeakReference;)V",
        "Landroid/view/View;",
        "view",
        "context",
        "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
        "offer",
        "isCarrier",
        "",
        "callOfferLink",
        "(Landroid/view/View;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V",
        "data",
        "buildModels",
        "(Ljava/util/List;Z)V",
        "Ljava/lang/ref/WeakReference;",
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

.field public static final Companion:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController$a;

.field private static final TAG:Ljava/lang/String; = "ListenNowUnsubscribedEpoxyController"


# instance fields
.field private final mCtx:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->Companion:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "mCtx"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/airbnb/epoxy/Typed2EpoxyController;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->mCtx:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->buildModels$lambda$7$lambda$2(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$13$lambda$12$lambda$11(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLcom/apple/android/music/H1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 2

    .line 1
    const/4 p4, 0x0

    .line 2
    if-eqz p5, :cond_0

    .line 3
    .line 4
    iget-object p5, p5, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move-object p5, p4

    .line 8
    :goto_0
    instance-of p6, p5, Lq8/Cf;

    .line 9
    .line 10
    if-eqz p6, :cond_1

    .line 11
    .line 12
    check-cast p5, Lq8/Cf;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object p5, p4

    .line 16
    :goto_1
    if-eqz p5, :cond_2

    .line 17
    .line 18
    const p6, 0x7f08064b

    .line 19
    .line 20
    .line 21
    invoke-static {p0, p6}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object p6

    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const v1, 0x7f0705ab

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    float-to-int v0, v0

    .line 37
    iget-object v1, p5, Lq8/Cf;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p4, p4, p6, p4}, Lq/A;->setCompoundDrawablesRelativeWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 43
    .line 44
    .line 45
    new-instance p4, Lcom/apple/android/music/listennow/Q;

    .line 46
    .line 47
    invoke-direct {p4, p0, p1, p2, p3}, Lcom/apple/android/music/listennow/Q;-><init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    new-instance p4, Lcom/apple/android/music/listennow/S;

    .line 54
    .line 55
    invoke-direct {p4, p0, p1, p2, p3}, Lcom/apple/android/music/listennow/S;-><init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V

    .line 56
    .line 57
    .line 58
    iget-object p0, p5, Lq8/Cf;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 59
    .line 60
    invoke-virtual {p0, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p4, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->callOfferLink(Landroid/view/View;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static final buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p4, p1, p2, p3}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->callOfferLink(Landroid/view/View;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private static final buildModels$lambda$7$lambda$2(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/S8;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    check-cast p1, Lq8/S8;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-eqz p1, :cond_2

    .line 12
    .line 13
    if-eqz p0, :cond_2

    .line 14
    .line 15
    iget-object p0, p1, Lq8/S8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const p3, 0x7f0a0884

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    const-string p2, "headerPageCListenNowContainer"

    .line 32
    .line 33
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    iput p1, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 53
    .line 54
    invoke-virtual {p0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 59
    .line 60
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    return-void
.end method

.method private static final buildModels$lambda$7$lambda$6(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V
    .locals 1

    .line 1
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    instance-of p2, p1, Lq8/S8;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    check-cast p1, Lq8/S8;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p1, v0

    .line 12
    :goto_0
    if-eqz p1, :cond_3

    .line 13
    .line 14
    if-eqz p0, :cond_3

    .line 15
    .line 16
    const p0, 0x7f0a0884

    .line 17
    .line 18
    .line 19
    iget-object p1, p1, Lq8/S8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 20
    .line 21
    invoke-virtual {p1, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    instance-of p2, p0, Ljava/lang/Integer;

    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    move-object v0, p0

    .line 30
    check-cast v0, Ljava/lang/Integer;

    .line 31
    .line 32
    :cond_1
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    const-string p2, "headerPageCListenNowContainer"

    .line 39
    .line 40
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    if-eqz p2, :cond_2

    .line 48
    .line 49
    iput p0, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 56
    .line 57
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_3
    return-void
.end method

.method public static synthetic c(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->buildModels$lambda$7$lambda$6(ZLcom/apple/android/music/x0;Lcom/airbnb/epoxy/l$a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final callOfferLink(Landroid/view/View;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V
    .locals 22

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->TAG:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getUrl()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getProductCode()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    new-instance v6, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v7, "carrier? "

    .line 20
    .line 21
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v7, " offer url "

    .line 28
    .line 29
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v4, " context "

    .line 36
    .line 37
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v4, " productCode = "

    .line 44
    .line 45
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-static {v3, v4}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getUrl()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    if-eqz v4, :cond_8

    .line 63
    .line 64
    instance-of v4, v1, Landroidx/fragment/app/t;

    .line 65
    .line 66
    if-eqz v4, :cond_8

    .line 67
    .line 68
    sget-object v4, LM9/p;->a:LM9/p;

    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    const/4 v4, 0x1

    .line 74
    invoke-static {v0, v4}, LM9/p;->f(Landroid/view/View;Z)LO4/w;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    if-nez v5, :cond_0

    .line 79
    .line 80
    new-instance v1, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v2, "callOfferLink: no NavController for view "

    .line 83
    .line 84
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v0, " \u2014 skipping offer navigation"

    .line 91
    .line 92
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {v3, v0}, Lcom/google/android/exoplayer2/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_0
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getProductCode()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {v0}, Lja/a1;->l(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-static {v1}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_1

    .line 115
    .line 116
    if-nez v2, :cond_1

    .line 117
    .line 118
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getProductCode()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-nez v0, :cond_1

    .line 123
    .line 124
    const-string v0, "callOfferLink: loading PANAMA"

    .line 125
    .line 126
    invoke-static {v3, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    const/4 v8, 0x0

    .line 130
    const/4 v9, 0x0

    .line 131
    const v6, 0x7f0a0861

    .line 132
    .line 133
    .line 134
    const/4 v7, 0x0

    .line 135
    const/16 v10, 0xe

    .line 136
    .line 137
    invoke-static/range {v5 .. v10}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_1
    const-string v0, "callOfferLink:  loading non panama"

    .line 142
    .line 143
    invoke-static {v3, v0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    new-instance v7, Landroid/os/Bundle;

    .line 147
    .line 148
    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 149
    .line 150
    .line 151
    const-string v0, "url"

    .line 152
    .line 153
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getUrl()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {v7, v0, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    const-string v0, "fragment_requestcode"

    .line 161
    .line 162
    const/16 v2, 0x3e9

    .line 163
    .line 164
    invoke-virtual {v7, v0, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 165
    .line 166
    .line 167
    const/4 v8, 0x0

    .line 168
    const/4 v9, 0x0

    .line 169
    const v6, 0x7f0a0a5b

    .line 170
    .line 171
    .line 172
    const/16 v10, 0xc

    .line 173
    .line 174
    invoke-static/range {v5 .. v10}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 175
    .line 176
    .line 177
    :goto_0
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 178
    .line 179
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 180
    .line 181
    .line 182
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    if-eqz v2, :cond_2

    .line 187
    .line 188
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getPlacementType()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    if-eqz v2, :cond_2

    .line 193
    .line 194
    const-string v3, "placementType"

    .line 195
    .line 196
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    :cond_2
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    if-eqz v2, :cond_3

    .line 204
    .line 205
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getPlacement()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    if-eqz v2, :cond_3

    .line 210
    .line 211
    const-string v3, "placement"

    .line 212
    .line 213
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    :cond_3
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    if-eqz v2, :cond_4

    .line 221
    .line 222
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getChannelPartner()Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    if-eqz v2, :cond_4

    .line 227
    .line 228
    const-string v3, "channelPartner"

    .line 229
    .line 230
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    :cond_4
    const-string v2, "upsellType"

    .line 234
    .line 235
    const-string v3, "generic"

    .line 236
    .line 237
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 241
    .line 242
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    const/4 v4, 0x0

    .line 250
    if-eqz v3, :cond_5

    .line 251
    .line 252
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getMarketingItemId()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    goto :goto_1

    .line 257
    :cond_5
    move-object v3, v4

    .line 258
    :goto_1
    const-string v5, "marketingItemId"

    .line 259
    .line 260
    invoke-interface {v2, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    if-eqz v3, :cond_6

    .line 268
    .line 269
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getMessageId()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    if-eqz v3, :cond_6

    .line 274
    .line 275
    const-string v5, "messageId"

    .line 276
    .line 277
    invoke-interface {v2, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    :cond_6
    const-string v3, "marketing"

    .line 281
    .line 282
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    instance-of v2, v1, LN8/q;

    .line 286
    .line 287
    if-eqz v2, :cond_8

    .line 288
    .line 289
    move-object v11, v1

    .line 290
    check-cast v11, LN8/q;

    .line 291
    .line 292
    sget-object v12, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->posterItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 293
    .line 294
    sget-object v13, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 295
    .line 296
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    if-eqz v1, :cond_7

    .line 301
    .line 302
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getTargetId()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    :cond_7
    move-object v14, v4

    .line 307
    const/16 v18, 0x0

    .line 308
    .line 309
    const/16 v19, 0x0

    .line 310
    .line 311
    const/4 v15, 0x0

    .line 312
    const/16 v16, 0x0

    .line 313
    .line 314
    const/16 v17, 0x0

    .line 315
    .line 316
    const/16 v21, 0x1f0

    .line 317
    .line 318
    move-object/from16 v20, v0

    .line 319
    .line 320
    invoke-static/range {v11 .. v21}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 321
    .line 322
    .line 323
    :cond_8
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLcom/apple/android/music/H1;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->buildModels$lambda$13$lambda$12$lambda$11(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLcom/apple/android/music/H1;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic buildModels(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->buildModels(Ljava/util/List;Z)V

    return-void
.end method

.method public buildModels(Ljava/util/List;Z)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MarketingItems;",
            ">;Z)V"
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->TAG:Ljava/lang/String;

    const-string v1, "BUILD Models!!"

    invoke-static {v0, v1}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->mCtx:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    if-nez v0, :cond_0

    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object v0

    .line 4
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050015

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v1

    .line 5
    new-instance v2, Lcom/apple/android/music/x0;

    invoke-direct {v2}, Lcom/apple/android/music/x0;-><init>()V

    .line 6
    const-string v3, "header"

    invoke-virtual {v2, v3}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    const/4 v3, 0x0

    if-nez v1, :cond_1

    const v4, 0x7f140627

    .line 7
    invoke-virtual {v0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v4

    goto :goto_0

    :cond_1
    move-object v4, v3

    .line 8
    :goto_0
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 9
    iput-object v4, v2, Lcom/apple/android/music/x0;->y:Ljava/lang/String;

    .line 10
    new-instance v4, Lcom/apple/android/music/listennow/T;

    invoke-direct {v4, v1}, Lcom/apple/android/music/listennow/T;-><init>(Z)V

    .line 11
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 12
    iput-object v4, v2, Lcom/apple/android/music/x0;->k:Lcom/airbnb/epoxy/b0;

    .line 13
    new-instance v4, Lcom/apple/android/music/listennow/f;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v5}, Lcom/apple/android/music/listennow/f;-><init>(ZI)V

    .line 14
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 15
    iput-object v4, v2, Lcom/apple/android/music/x0;->l:Lcom/airbnb/epoxy/g0;

    .line 16
    invoke-interface {p0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    if-eqz p1, :cond_7

    .line 17
    check-cast p1, Ljava/lang/Iterable;

    .line 18
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/mediaapi/models/MarketingItems;

    .line 19
    new-instance v2, Lcom/apple/android/music/H1;

    invoke-direct {v2}, Lcom/apple/android/music/H1;-><init>()V

    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    move-result-object v4

    .line 21
    invoke-virtual {v2, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 22
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    move-result v4

    if-eqz v4, :cond_2

    const-string v4, "superHeroWide"

    goto :goto_2

    :cond_2
    const-string v4, "superHeroTall"

    .line 23
    :goto_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getMarketingArtwork()Ljava/util/Map;

    move-result-object v5

    if-eqz v5, :cond_3

    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getUrl()Ljava/lang/String;

    move-result-object v4

    goto :goto_3

    :cond_3
    move-object v4, v3

    .line 24
    :goto_3
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 25
    iput-object v4, v2, Lcom/apple/android/music/H1;->l:Ljava/lang/String;

    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MarketingItems;->getTitle()Ljava/lang/String;

    move-result-object v4

    .line 27
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 28
    iput-object v4, v2, Lcom/apple/android/music/H1;->x:Ljava/lang/String;

    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MarketingItems;->getSubtitle()Ljava/lang/String;

    move-result-object v4

    .line 30
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 31
    iput-object v4, v2, Lcom/apple/android/music/H1;->y:Ljava/lang/String;

    .line 32
    sget-object v4, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->TAG:Ljava/lang/String;

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v5

    if-eqz v5, :cond_4

    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getCampaignId()Ljava/lang/String;

    move-result-object v5

    goto :goto_4

    :cond_4
    move-object v5, v3

    :goto_4
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "marketingItem.attributes?.campaignId? "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "campaign id contains carrier? "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOffers()Ljava/util/Map;

    move-result-object v1

    if-eqz v1, :cond_5

    const-string v5, "link"

    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    goto :goto_5

    :cond_5
    move-object v1, v3

    :goto_5
    if-eqz v1, :cond_6

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getCallToActionLabel()Ljava/lang/String;

    move-result-object v5

    .line 36
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 37
    iput-object v5, v2, Lcom/apple/android/music/H1;->H:Ljava/lang/String;

    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getCallToActionLabel()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Offer cta "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    new-instance v4, Lcom/apple/android/music/listennow/U;

    invoke-direct {v4, v0, p0, v1, p2}, Lcom/apple/android/music/listennow/U;-><init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V

    .line 40
    invoke-virtual {v2}, Lcom/airbnb/epoxy/w;->t()V

    .line 41
    iput-object v4, v2, Lcom/apple/android/music/H1;->k:Lcom/apple/android/music/listennow/U;

    .line 42
    :cond_6
    invoke-interface {p0, v2}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    goto/16 :goto_1

    :cond_7
    return-void
.end method
