.class public final Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;->buildPageContentModels(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/h0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic b:Lcom/apple/android/music/common/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/Recommendation;Lcom/apple/android/music/common/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$c;->a:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$c;->b:Lcom/apple/android/music/common/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/h0;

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
    instance-of p3, p2, Lq8/N6;

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    check-cast p2, Lq8/N6;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object p2, p1

    .line 20
    :goto_1
    if-eqz p2, :cond_3

    .line 21
    .line 22
    iget-object p3, p0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$c;->a:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 23
    .line 24
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/Recommendation;->hasSeeAll()Ljava/lang/Boolean;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    new-instance p1, Lcom/apple/android/music/common/actionsheet/z;

    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController$c;->b:Lcom/apple/android/music/common/t0;

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    invoke-direct {p1, p0, p3, v0}, Lcom/apple/android/music/common/actionsheet/z;-><init>(Lcom/apple/android/music/common/R0$a;Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object p0, p2, Lq8/N6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 47
    .line 48
    .line 49
    :cond_3
    return-void
.end method
