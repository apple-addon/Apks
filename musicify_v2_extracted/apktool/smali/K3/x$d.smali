.class public final LK3/x$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation


# instance fields
.field public final a:Landroid/os/Handler;

.field public final b:LK3/x$d$a;

.field public final synthetic c:LK3/x;


# direct methods
.method public constructor <init>(LK3/x;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/x$d;->c:LK3/x;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {v0}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, LK3/x$d;->a:Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v1, LK3/x$d$a;

    .line 14
    .line 15
    invoke-direct {v1, p0}, LK3/x$d$a;-><init>(LK3/x$d;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, LK3/x$d;->b:LK3/x$d$a;

    .line 19
    .line 20
    iget-object p0, p1, LK3/x;->a:Landroid/media/AudioTrack;

    .line 21
    .line 22
    new-instance p1, LK3/A;

    .line 23
    .line 24
    invoke-direct {p1, v0}, LK3/A;-><init>(Landroid/os/Handler;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1, v1}, Landroid/media/AudioTrack;->registerStreamEventCallback(Ljava/util/concurrent/Executor;Landroid/media/AudioTrack$StreamEventCallback;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
