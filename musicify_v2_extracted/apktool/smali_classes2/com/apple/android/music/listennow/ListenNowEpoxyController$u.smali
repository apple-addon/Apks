.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowEpoxyController;->buildPowerSwoosh(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;Ljava/util/Map;ILcom/apple/android/music/common/S0;ZZ)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lc8/a;",
        "Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic c:I

.field public final synthetic d:LN8/c$b;

.field public final synthetic e:Lc8/b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->d:LN8/c$b;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->e:Lc8/b;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->e:Lc8/b;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lc8/b;->c(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Lc8/b;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 16
    .line 17
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 18
    .line 19
    iget p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->c:I

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$u;->d:LN8/c$b;

    .line 22
    .line 23
    invoke-static {p1, p2, p3, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$logRecommendationImpression(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
