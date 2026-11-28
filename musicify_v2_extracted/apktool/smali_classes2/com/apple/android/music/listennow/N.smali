.class public final Lcom/apple/android/music/listennow/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/N;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/listennow/N;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->reload(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
