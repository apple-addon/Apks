.class public final Lcom/apple/android/music/player/T;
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
    c = "com.apple.android.music.player.MediaPlaybackManager$lookupCurrentItemInLibrary$1"
    f = "MediaPlaybackManager.kt"
    l = {
        0x596
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public final synthetic c:LM6/d;

.field public final synthetic d:Lcom/apple/android/music/player/Q;

.field public final synthetic e:LM6/d$b;

.field public final synthetic f:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/library/MediaLibrary;LM6/d;Lcom/apple/android/music/player/Q;LM6/d$b;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary;",
            "LM6/d;",
            "Lcom/apple/android/music/player/Q;",
            "LM6/d$b;",
            "Ljava/lang/Long;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/T;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/T;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/T;->c:LM6/d;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/T;->d:Lcom/apple/android/music/player/Q;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/player/T;->e:LM6/d$b;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/player/T;->f:Ljava/lang/Long;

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
    new-instance v0, Lcom/apple/android/music/player/T;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/apple/android/music/player/T;->e:LM6/d$b;

    .line 4
    .line 5
    iget-object v5, p0, Lcom/apple/android/music/player/T;->f:Ljava/lang/Long;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/player/T;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/player/T;->c:LM6/d;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/player/T;->d:Lcom/apple/android/music/player/Q;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/player/T;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;LM6/d;Lcom/apple/android/music/player/Q;LM6/d$b;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/T;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/T;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/T;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/T;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    move-object p0, v0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :try_start_1
    iget-object p1, p0, Lcom/apple/android/music/player/T;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/player/T;->c:LM6/d;

    .line 32
    .line 33
    invoke-interface {p1, v1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->P(LM6/d;)Lzh/m;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput v2, p0, Lcom/apple/android/music/player/T;->a:I

    .line 38
    .line 39
    new-instance v1, LNj/l;

    .line 40
    .line 41
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-direct {v1, v2, v4}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, LNj/l;->s()V

    .line 49
    .line 50
    .line 51
    new-instance v2, Llh/f;

    .line 52
    .line 53
    invoke-direct {v2, v1}, Llh/f;-><init>(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v2}, Lzh/m;->b(Lzh/o;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, LNj/l;->r()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-ne p1, v0, :cond_2

    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/medialibrary/results/l;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    .line 68
    :try_start_2
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-lez v0, :cond_3

    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    invoke-virtual {p1, v0}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    move-object v8, v0

    .line 80
    goto :goto_1

    .line 81
    :catchall_1
    move-exception v0

    .line 82
    move-object p0, v0

    .line 83
    move-object v3, p1

    .line 84
    goto :goto_2

    .line 85
    :catch_0
    move-object v3, p1

    .line 86
    goto :goto_3

    .line 87
    :cond_3
    move-object v8, v3

    .line 88
    :goto_1
    iget-object v5, p0, Lcom/apple/android/music/player/T;->d:Lcom/apple/android/music/player/Q;

    .line 89
    .line 90
    iget-object v0, v5, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 91
    .line 92
    new-instance v4, Lcom/apple/android/music/player/T$a;

    .line 93
    .line 94
    iget-object v6, p0, Lcom/apple/android/music/player/T;->e:LM6/d$b;

    .line 95
    .line 96
    iget-object v7, p0, Lcom/apple/android/music/player/T;->f:Ljava/lang/Long;

    .line 97
    .line 98
    const/4 v9, 0x0

    .line 99
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/player/T$a;-><init>(Lcom/apple/android/music/player/Q;LM6/d$b;Ljava/lang/Long;Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V

    .line 100
    .line 101
    .line 102
    const/4 p0, 0x3

    .line 103
    invoke-static {v0, v3, v3, v4, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 107
    .line 108
    .line 109
    goto :goto_4

    .line 110
    :goto_2
    if-eqz v3, :cond_4

    .line 111
    .line 112
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 113
    .line 114
    .line 115
    :cond_4
    throw p0

    .line 116
    :catch_1
    :goto_3
    if-eqz v3, :cond_5

    .line 117
    .line 118
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 119
    .line 120
    .line 121
    :cond_5
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0
.end method
