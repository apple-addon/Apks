.class public final Lcom/apple/android/music/common/views/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/x$a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/k;

.field public final synthetic b:LNj/l;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/k;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/j;->a:Lcom/apple/android/music/common/views/k;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/j;->b:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final l(LJ4/B;)V
    .locals 1

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/common/views/j;->a:Lcom/apple/android/music/common/views/k;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/views/j;->b:LNj/l;

    .line 15
    .line 16
    invoke-virtual {p0}, LNj/l;->isActive()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    new-instance p1, Ljava/util/concurrent/CancellationException;

    .line 23
    .line 24
    const-string v0, "MediaController session disconnected while waiting for queue change at index 1"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, LNj/l;->q(Ljava/lang/Throwable;)Z

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method
