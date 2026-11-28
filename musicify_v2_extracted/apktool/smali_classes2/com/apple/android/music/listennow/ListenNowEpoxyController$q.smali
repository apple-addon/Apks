.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildFriendsUpsell(Lcom/apple/android/music/mediaapi/models/Recommendation;ILcom/apple/android/music/common/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/K1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic e:Lcom/apple/android/music/common/S0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->e:Lcom/apple/android/music/common/S0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/music/K1;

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
    instance-of v0, p2, Lq8/Tf;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/Tf;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    new-instance p2, Lcom/apple/android/music/listennow/n;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->e:Lcom/apple/android/music/common/S0;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 26
    .line 27
    invoke-direct {p2, v0, v1, p3}, Lcom/apple/android/music/listennow/n;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 28
    .line 29
    .line 30
    iget-object v2, p1, Lq8/Tf;->X:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 31
    .line 32
    invoke-virtual {v2, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 33
    .line 34
    .line 35
    new-instance p2, Lcom/apple/android/music/listennow/o;

    .line 36
    .line 37
    invoke-direct {p2, v0, v1, p3}, Lcom/apple/android/music/listennow/o;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 38
    .line 39
    .line 40
    iget-object p3, p1, Lq8/Tf;->Z:Landroid/widget/ImageView;

    .line 41
    .line 42
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 43
    .line 44
    .line 45
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->c:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 46
    .line 47
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const-string v4, "EditorialHero"

    .line 52
    .line 53
    const/16 v7, 0x60

    .line 54
    .line 55
    iget-object v2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 56
    .line 57
    iget v3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->b:I

    .line 58
    .line 59
    const/4 v6, 0x0

    .line 60
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/c;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)LN8/c$b;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRecommendationId()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    iput-object p3, p1, LN8/c$b;->n:Ljava/lang/String;

    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$q;->d:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->getImpressionLogger()LN8/d;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-eqz p0, :cond_2

    .line 77
    .line 78
    invoke-virtual {p1}, LN8/c$b;->a()LN8/c;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p0, p1, p2}, LN8/d;->k(LN8/c;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_2
    return-void
.end method
