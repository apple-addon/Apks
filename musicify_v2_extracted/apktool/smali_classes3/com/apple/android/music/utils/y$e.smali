.class public final Lcom/apple/android/music/utils/y$e;
.super Landroid/net/ConnectivityManager$NetworkCallback;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/utils/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/utils/y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/y$e;->c:Lcom/apple/android/music/utils/y;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/net/ConnectivityManager$NetworkCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAvailable(Landroid/net/Network;)V
    .locals 4

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/utils/y$e;->c:Lcom/apple/android/music/utils/y;

    .line 7
    .line 8
    iget-boolean v1, v0, Lcom/apple/android/music/utils/y;->n:Z

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, v0, Lcom/apple/android/music/utils/y;->n:Z

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    iget-object v1, v0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 19
    .line 20
    iget-object v2, v0, Lcom/apple/android/music/utils/y;->r:Lcom/apple/android/music/utils/A;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lcom/apple/android/music/utils/y$e;->a:Ljava/lang/String;

    .line 26
    .line 27
    iget p0, p0, Lcom/apple/android/music/utils/y$e;->b:I

    .line 28
    .line 29
    new-instance v3, Lcom/apple/android/music/utils/D;

    .line 30
    .line 31
    invoke-direct {v3, v0, v2, p1}, Lcom/apple/android/music/utils/D;-><init>(Lcom/apple/android/music/utils/y;Ljava/lang/String;Landroid/net/Network;)V

    .line 32
    .line 33
    .line 34
    int-to-long p0, p0

    .line 35
    invoke-virtual {v1, v3, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V
    .locals 1

    .line 1
    const-string v0, "network"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "networkCapabilities"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2}, Landroid/net/ConnectivityManager$NetworkCallback;->onCapabilitiesChanged(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onLost(Landroid/net/Network;)V
    .locals 0

    .line 1
    const-string p0, "network"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onUnavailable()V
    .locals 1

    .line 1
    const/16 v0, 0x190

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/utils/y$e;->c:Lcom/apple/android/music/utils/y;

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/utils/y;->p:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->c()V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
