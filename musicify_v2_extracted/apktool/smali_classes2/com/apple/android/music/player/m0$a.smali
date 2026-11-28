.class public final Lcom/apple/android/music/player/m0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lce/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lce/k<",
        "Lce/e;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public b:Z

.field public final synthetic c:Lcom/apple/android/music/player/m0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/m0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/m0$a;->c:Lcom/apple/android/music/player/m0;

    .line 5
    .line 6
    const-class p1, Lcom/apple/android/music/player/m0$a;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/apple/android/music/player/m0$a;->a:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onSessionEnded(Lce/i;I)V
    .locals 2

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    const-string p2, "castSession"

    .line 4
    .line 5
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/player/m0$a;->c:Lcom/apple/android/music/player/m0;

    .line 9
    .line 10
    iget-object p2, p1, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/player/i0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/player/i0;-><init>(Lcom/apple/android/music/player/m0$a;Lcom/apple/android/music/player/m0;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    invoke-static {p2, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onSessionEnding(Lce/i;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    const-string p0, "castSession"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSessionResumeFailed(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    const-string p0, "castSession"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSessionResumed(Lce/i;Z)V
    .locals 2

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    const-string p2, "castSession"

    .line 4
    .line 5
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/player/m0$a;->c:Lcom/apple/android/music/player/m0;

    .line 9
    .line 10
    iget-object p2, p1, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/player/j0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/player/j0;-><init>(Lcom/apple/android/music/player/m0$a;Lcom/apple/android/music/player/m0;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    invoke-static {p2, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onSessionResuming(Lce/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    const-string p0, "castSession"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "s"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onSessionStartFailed(Lce/i;I)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    const-string p0, "castSession"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSessionStarted(Lce/i;Ljava/lang/String;)V
    .locals 2

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    const-string v0, "castSession"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "s"

    .line 9
    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lce/e;->j()Lcom/google/android/gms/cast/CastDevice;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 p2, 0x0

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p1, Lcom/google/android/gms/cast/CastDevice;->d:Ljava/lang/String;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object p1, p2

    .line 24
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/m0$a;->c:Lcom/apple/android/music/player/m0;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 27
    .line 28
    new-instance v1, Lcom/apple/android/music/player/k0;

    .line 29
    .line 30
    invoke-direct {v1, p0, p1, p2}, Lcom/apple/android/music/player/k0;-><init>(Lcom/apple/android/music/player/m0;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x3

    .line 34
    invoke-static {v0, p2, p2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 35
    .line 36
    .line 37
    invoke-static {p0}, Lcom/apple/android/music/player/m0;->a(Lcom/apple/android/music/player/m0;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onSessionStarting(Lce/i;)V
    .locals 0

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    const-string p0, "castSession"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSessionSuspended(Lce/i;I)V
    .locals 2

    .line 1
    check-cast p1, Lce/e;

    .line 2
    .line 3
    const-string p2, "castSession"

    .line 4
    .line 5
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/player/m0$a;->c:Lcom/apple/android/music/player/m0;

    .line 9
    .line 10
    iget-object p2, p1, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/player/l0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/player/l0;-><init>(Lcom/apple/android/music/player/m0$a;Lcom/apple/android/music/player/m0;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x3

    .line 19
    invoke-static {p2, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method
