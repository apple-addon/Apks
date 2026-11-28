.class public final LK3/q;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/os/Handler;

.field public final b:Landroidx/media3/exoplayer/c$b;


# direct methods
.method public constructor <init>(Landroid/os/Handler;Landroidx/media3/exoplayer/c$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/q;->a:Landroid/os/Handler;

    .line 5
    .line 6
    iput-object p2, p0, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LI3/e;)V
    .locals 3

    .line 1
    monitor-enter p1

    .line 2
    monitor-exit p1

    .line 3
    iget-object v0, p0, LK3/q;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, LJ4/E1;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, p0, v2, p1}, LJ4/E1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
