.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildModels(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/x0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/SocialProfile;

.field public final synthetic c:Z

.field public final synthetic d:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/SocialProfile;ZLcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;->b:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;->d:Lcom/apple/android/music/common/S0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/x0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p2, p1

    .line 12
    :goto_0
    instance-of p3, p2, Lq8/S8;

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/S8;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_4

    .line 20
    .line 21
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 22
    .line 23
    invoke-static {p2}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    invoke-static {}, LXa/c;->e()Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;->b:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 33
    .line 34
    if-eqz p2, :cond_2

    .line 35
    .line 36
    new-instance p3, Lcom/apple/android/music/listennow/q;

    .line 37
    .line 38
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;->d:Lcom/apple/android/music/common/S0;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-direct {p3, v0, p2, v1}, Lcom/apple/android/music/listennow/q;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p1, Lq8/S8;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 45
    .line 46
    invoke-virtual {v1, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 47
    .line 48
    .line 49
    new-instance p3, Lcom/apple/android/music/listennow/r;

    .line 50
    .line 51
    invoke-direct {p3, v0, p2}, Lcom/apple/android/music/listennow/r;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/SocialProfile;)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p1, Lq8/S8;->b0:Lcom/apple/android/music/common/views/Monogram;

    .line 55
    .line 56
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-boolean p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$t;->c:Z

    .line 60
    .line 61
    if-eqz p0, :cond_4

    .line 62
    .line 63
    iget-object p0, p1, Lq8/S8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    const p3, 0x7f0a0884

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    if-eqz p2, :cond_3

    .line 84
    .line 85
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-static {p1}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    iput p1, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 96
    .line 97
    invoke-virtual {p0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_3
    new-instance p0, Ljava/lang/NullPointerException;

    .line 102
    .line 103
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 104
    .line 105
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p0

    .line 109
    :cond_4
    return-void
.end method
