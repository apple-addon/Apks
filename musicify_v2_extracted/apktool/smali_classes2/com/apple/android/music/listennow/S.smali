.class public final synthetic Lcom/apple/android/music/listennow/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

.field public final synthetic b:Landroid/content/Context;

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
    iput-object p2, p0, Lcom/apple/android/music/listennow/S;->a:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/listennow/S;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/listennow/S;->c:Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/android/music/listennow/S;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/S;->b:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/listennow/S;->a:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/listennow/S;->c:Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 6
    .line 7
    iget-boolean p0, p0, Lcom/apple/android/music/listennow/S;->d:Z

    .line 8
    .line 9
    invoke-static {v1, v0, v2, p0, p1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;->a(Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;ZLandroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
