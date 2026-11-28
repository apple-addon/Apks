.class public final Lcom/apple/android/music/player/i0;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionEnded$1"
    f = "MediaSessionManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/m0;

.field public final synthetic b:Lcom/apple/android/music/player/m0$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/m0$a;Lcom/apple/android/music/player/m0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/player/i0;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/player/i0;->b:Lcom/apple/android/music/player/m0$a;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/player/i0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/i0;->a:Lcom/apple/android/music/player/m0;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/i0;->b:Lcom/apple/android/music/player/m0$a;

    .line 6
    .line 7
    invoke-direct {p1, p0, v0, p2}, Lcom/apple/android/music/player/i0;-><init>(Lcom/apple/android/music/player/m0$a;Lcom/apple/android/music/player/m0;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/i0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/i0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/i0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/player/i0;->a:Lcom/apple/android/music/player/m0;

    .line 12
    .line 13
    iget-object v1, v0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, v1, LJ4/q2;->a:LJ4/G2;

    .line 18
    .line 19
    iget-object v1, v1, LJ4/G2;->D:Landroid/os/Bundle;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    const-string v1, "com.apple.android.music.CAST_CONNECTION"

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v1, p1}, LJ4/q2;->e(Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/player/i0;->b:Lcom/apple/android/music/player/m0$a;

    .line 39
    .line 40
    iget-boolean p0, p0, Lcom/apple/android/music/player/m0$a;->b:Z

    .line 41
    .line 42
    xor-int/lit8 p0, p0, 0x1

    .line 43
    .line 44
    invoke-static {v0, p0}, Lcom/apple/android/music/player/m0;->i(Lcom/apple/android/music/player/m0;Z)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0
.end method
