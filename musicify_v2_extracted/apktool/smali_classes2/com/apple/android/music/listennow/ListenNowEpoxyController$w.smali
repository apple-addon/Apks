.class public final Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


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
        "Lcom/airbnb/epoxy/i0<",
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


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;->d:LN8/c$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lc8/a;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 8
    .line 9
    iget-object p2, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 10
    .line 11
    iget p3, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;->c:I

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowEpoxyController$w;->d:LN8/c$b;

    .line 14
    .line 15
    invoke-static {p1, p2, p3, p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$logRecommendationImpression(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
