.class public final synthetic Lcom/apple/android/music/listennow/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic c:I

.field public final synthetic d:LN8/c$b;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/e;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/e;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/listennow/e;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/e;->d:LN8/c$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lc8/a;

    .line 3
    .line 4
    move-object v5, p2

    .line 5
    check-cast v5, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/listennow/e;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/listennow/e;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 10
    .line 11
    iget v2, p0, Lcom/apple/android/music/listennow/e;->c:I

    .line 12
    .line 13
    iget-object v3, p0, Lcom/apple/android/music/listennow/e;->d:LN8/c$b;

    .line 14
    .line 15
    move v6, p3

    .line 16
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->y(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
