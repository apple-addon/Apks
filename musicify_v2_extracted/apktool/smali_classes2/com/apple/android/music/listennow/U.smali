.class public final synthetic Lcom/apple/android/music/listennow/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/internals/Offer;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/U;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/listennow/U;->b:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/U;->c:Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/android/music/listennow/U;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lcom/apple/android/music/H1;

    .line 3
    .line 4
    move-object v5, p2

    .line 5
    check-cast v5, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/listennow/U;->a:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/listennow/U;->b:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/listennow/U;->c:Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 12
    .line 13
    iget-boolean v3, p0, Lcom/apple/android/music/listennow/U;->d:Z

    .line 14
    .line 15
    move v6, p3

    .line 16
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->e(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLcom/apple/android/music/H1;Lcom/airbnb/epoxy/l$a;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
