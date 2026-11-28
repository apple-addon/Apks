.class public final Lcom/apple/android/music/utils/A;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/A;->a:Lcom/apple/android/music/utils/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/utils/A;->a:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/utils/y;->j:Landroid/net/ConnectivityManager;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, Lcom/apple/android/music/utils/y;->m:Lcom/apple/android/music/utils/y$e;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x190

    .line 14
    .line 15
    iput v1, v0, Lcom/apple/android/music/utils/y;->p:I

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/utils/y;->c()V

    .line 18
    .line 19
    .line 20
    iget-object v0, v0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
