.class public final Lcom/apple/android/music/player/h0;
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
    c = "com.apple.android.music.player.MediaSessionCallbacks$removeCurrentItemFromLibrary$1"
    f = "MediaSessionCallbacks.kt"
    l = {
        0x31c,
        0x31e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/player/e0;

.field public final synthetic c:Lcom/apple/android/music/playback/model/PlayerMediaItem;

.field public final synthetic d:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public final synthetic e:LM6/d;

.field public final synthetic f:LJ4/q2;


# direct methods
.method public constructor <init>(LJ4/q2;LM6/d;Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/player/e0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p5, p0, Lcom/apple/android/music/player/h0;->b:Lcom/apple/android/music/player/e0;

    .line 2
    .line 3
    iput-object p4, p0, Lcom/apple/android/music/player/h0;->c:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/h0;->d:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 6
    .line 7
    iput-object p2, p0, Lcom/apple/android/music/player/h0;->e:LM6/d;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/h0;->f:LJ4/q2;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/player/h0;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/player/h0;->e:LM6/d;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/h0;->f:LJ4/q2;

    .line 6
    .line 7
    iget-object v5, p0, Lcom/apple/android/music/player/h0;->b:Lcom/apple/android/music/player/e0;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/player/h0;->c:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/player/h0;->d:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player/h0;-><init>(LJ4/q2;LM6/d;Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/player/e0;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/h0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/h0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/h0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/h0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/player/h0;->b:Lcom/apple/android/music/player/e0;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :try_start_2
    iget-object p1, v2, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 35
    .line 36
    const-string v1, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Lcom/apple/android/music/player/m0;->e(Ljava/lang/String;)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/apple/android/music/player/h0;->d:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/player/h0;->e:LM6/d;

    .line 44
    .line 45
    iput v4, p0, Lcom/apple/android/music/player/h0;->a:I

    .line 46
    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-interface {p1, v1, v4}, Lcom/apple/android/medialibrary/library/MediaLibrary;->m(LM6/d;Z)Lzh/m;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_3

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/player/h0;->c:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 60
    .line 61
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    iget-object p1, v2, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 65
    .line 66
    iget-object p1, p1, Lcom/apple/android/music/player/m0;->y:LOj/d;

    .line 67
    .line 68
    new-instance v1, Lcom/apple/android/music/player/h0$a;

    .line 69
    .line 70
    iget-object v4, p0, Lcom/apple/android/music/player/h0;->f:LJ4/q2;

    .line 71
    .line 72
    const/4 v5, 0x0

    .line 73
    invoke-direct {v1, v2, v4, v5}, Lcom/apple/android/music/player/h0$a;-><init>(Lcom/apple/android/music/player/e0;LJ4/q2;Lkotlin/coroutines/Continuation;)V

    .line 74
    .line 75
    .line 76
    iput v3, p0, Lcom/apple/android/music/player/h0;->a:I

    .line 77
    .line 78
    invoke-static {p1, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 82
    if-ne p0, v0, :cond_4

    .line 83
    .line 84
    :goto_1
    return-object v0

    .line 85
    :catch_0
    move-exception p0

    .line 86
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0
.end method
