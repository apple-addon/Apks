.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$s;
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
        "Lcom/apple/android/music/j0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/S0;

.field public final synthetic b:Lcom/apple/android/music/model/BaseCollectionItemView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/model/BaseCollectionItemView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$s;->a:Lcom/apple/android/music/common/S0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$s;->b:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/j0;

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
    instance-of p3, p2, Lq8/g7;

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    move-object p1, p2

    .line 17
    check-cast p1, Lq8/g7;

    .line 18
    .line 19
    :cond_1
    if-eqz p1, :cond_2

    .line 20
    .line 21
    new-instance p2, Lcom/apple/android/music/listennow/p;

    .line 22
    .line 23
    iget-object p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$s;->b:Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$s;->a:Lcom/apple/android/music/common/S0;

    .line 26
    .line 27
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/listennow/p;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/model/BaseCollectionItemView;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p1, Lq8/g7;->X:Landroid/widget/LinearLayout;

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method
