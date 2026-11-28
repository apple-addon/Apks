.class public final Lcom/apple/android/music/player/a0;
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
    c = "com.apple.android.music.player.MediaSessionCallbacks$addCurrentItemToLibrary$1"
    f = "MediaSessionCallbacks.kt"
    l = {
        0x2f6,
        0x2f8
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/playback/model/PlayerMediaItem;

.field public final synthetic c:Lcom/apple/android/music/player/e0;

.field public final synthetic d:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public final synthetic e:LM6/d;

.field public final synthetic f:LJ4/q2;


# direct methods
.method public constructor <init>(LJ4/q2;LM6/d;Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/player/e0;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p4, p0, Lcom/apple/android/music/player/a0;->b:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 2
    .line 3
    iput-object p5, p0, Lcom/apple/android/music/player/a0;->c:Lcom/apple/android/music/player/e0;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/a0;->d:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 6
    .line 7
    iput-object p2, p0, Lcom/apple/android/music/player/a0;->e:LM6/d;

    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/player/a0;->f:LJ4/q2;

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
    new-instance v0, Lcom/apple/android/music/player/a0;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/player/a0;->e:LM6/d;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/a0;->f:LJ4/q2;

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/player/a0;->b:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 8
    .line 9
    iget-object v5, p0, Lcom/apple/android/music/player/a0;->c:Lcom/apple/android/music/player/e0;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/player/a0;->d:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player/a0;-><init>(LJ4/q2;LM6/d;Lcom/apple/android/medialibrary/library/MediaLibrary;Lcom/apple/android/music/playback/model/PlayerMediaItem;Lcom/apple/android/music/player/e0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/a0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/a0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/a0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/player/a0;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :try_start_2
    iget-object p1, p0, Lcom/apple/android/music/player/a0;->d:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/android/music/player/a0;->e:LM6/d;

    .line 35
    .line 36
    iput v3, p0, Lcom/apple/android/music/player/a0;->a:I

    .line 37
    .line 38
    filled-new-array {v1}, [LM6/d;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {p1, v1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->a(Ljava/util/ArrayList;)Lzh/m;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_3

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/player/a0;->b:Lcom/apple/android/music/playback/model/PlayerMediaItem;

    .line 58
    .line 59
    invoke-interface {p1}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->getTitle()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/android/music/player/a0;->c:Lcom/apple/android/music/player/e0;

    .line 63
    .line 64
    iget-object v1, p1, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 65
    .line 66
    iget-object v1, v1, Lcom/apple/android/music/player/m0;->y:LOj/d;

    .line 67
    .line 68
    new-instance v3, Lcom/apple/android/music/player/a0$a;

    .line 69
    .line 70
    iget-object v4, p0, Lcom/apple/android/music/player/a0;->f:LJ4/q2;

    .line 71
    .line 72
    const/4 v5, 0x0

    .line 73
    invoke-direct {v3, p1, v4, v5}, Lcom/apple/android/music/player/a0$a;-><init>(Lcom/apple/android/music/player/e0;LJ4/q2;Lkotlin/coroutines/Continuation;)V

    .line 74
    .line 75
    .line 76
    iput v2, p0, Lcom/apple/android/music/player/a0;->a:I

    .line 77
    .line 78
    invoke-static {v1, v3, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
