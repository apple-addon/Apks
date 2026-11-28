.class public final synthetic Lcom/apple/android/music/listennow/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Recommendation;

.field public final synthetic c:I

.field public final synthetic d:LN8/c$b;

.field public final synthetic e:Lc8/b;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/d;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/d;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/listennow/d;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/listennow/d;->d:LN8/c$b;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/listennow/d;->e:Lc8/b;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lc8/a;

    .line 3
    .line 4
    move-object v6, p2

    .line 5
    check-cast v6, Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/listennow/d;->a:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/listennow/d;->b:Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/apple/android/music/listennow/d;->e:Lc8/b;

    .line 12
    .line 13
    iget v2, p0, Lcom/apple/android/music/listennow/d;->c:I

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/listennow/d;->d:LN8/c$b;

    .line 16
    .line 17
    move v7, p3

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->k(Lcom/apple/android/music/listennow/ListenNowEpoxyController;Lcom/apple/android/music/mediaapi/models/Recommendation;ILN8/c$b;Lc8/b;Lc8/a;Lcom/apple/android/music/common/recyclerview/AbsolutePeekCarousel;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
