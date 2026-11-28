.class public final Lcom/apple/android/music/common/views/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/x$a;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LNj/l;


# direct methods
.method public constructor <init>(Ljava/lang/String;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/B;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/B;->b:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/B;",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "args"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p2, LJ4/r4;->b:Ljava/lang/String;

    .line 12
    .line 13
    iget-object p2, p0, Lcom/apple/android/music/common/views/B;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-static {p0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/common/views/B;->b:LNj/l;

    .line 25
    .line 26
    invoke-virtual {p0}, LNj/l;->isActive()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    const/4 p0, 0x0

    .line 38
    invoke-static {p0}, LF9/i;->e(I)LZf/o;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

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
    invoke-static {p0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Ljava/util/concurrent/CancellationException;

    .line 10
    .line 11
    const-string v0, "MediaController session disconnected. Cancel coroutine"

    .line 12
    .line 13
    invoke-direct {p1, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/common/views/B;->b:LNj/l;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, LNj/l;->q(Ljava/lang/Throwable;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method
