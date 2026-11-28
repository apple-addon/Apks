.class public final Lcom/apple/android/music/player/e0$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/e0;->s(LJ4/q2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "com.apple.android.music.player.MediaSessionCallbacks$toggleCurrentItemFavoriteState$1"
    f = "MediaSessionCallbacks.kt"
    l = {
        0x1d1,
        0x1d8
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public final synthetic c:LM6/d;

.field public final synthetic d:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic e:Lcom/apple/android/music/player/e0;

.field public final synthetic f:LJ4/q2;

.field public final synthetic g:Ljava/lang/Integer;

.field public final synthetic h:Lcom/apple/android/medialibrary/library/MediaLibrary$f;


# direct methods
.method public constructor <init>(Lcom/apple/android/medialibrary/library/MediaLibrary;LM6/d;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/player/e0;LJ4/q2;Ljava/lang/Integer;Lcom/apple/android/medialibrary/library/MediaLibrary$f;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary;",
            "LM6/d;",
            "Lcom/apple/android/music/model/PlaybackItem;",
            "Lcom/apple/android/music/player/e0;",
            "LJ4/q2;",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$f;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/e0$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/e0$d;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/e0$d;->c:LM6/d;

    .line 4
    .line 5
    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/player/e0$d;->d:Lcom/apple/android/music/model/BaseContentItem;

    .line 8
    .line 9
    iput-object p4, p0, Lcom/apple/android/music/player/e0$d;->e:Lcom/apple/android/music/player/e0;

    .line 10
    .line 11
    iput-object p5, p0, Lcom/apple/android/music/player/e0$d;->f:LJ4/q2;

    .line 12
    .line 13
    iput-object p6, p0, Lcom/apple/android/music/player/e0$d;->g:Ljava/lang/Integer;

    .line 14
    .line 15
    iput-object p7, p0, Lcom/apple/android/music/player/e0$d;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lcom/apple/android/music/player/e0$d;

    .line 2
    .line 3
    iget-object v7, p0, Lcom/apple/android/music/player/e0$d;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/e0$d;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/player/e0$d;->c:LM6/d;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/apple/android/music/player/e0$d;->d:Lcom/apple/android/music/model/BaseContentItem;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/apple/android/music/player/e0$d;->e:Lcom/apple/android/music/player/e0;

    .line 12
    .line 13
    iget-object v5, p0, Lcom/apple/android/music/player/e0$d;->f:LJ4/q2;

    .line 14
    .line 15
    iget-object v6, p0, Lcom/apple/android/music/player/e0$d;->g:Ljava/lang/Integer;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/player/e0$d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary;LM6/d;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/player/e0;LJ4/q2;Ljava/lang/Integer;Lcom/apple/android/medialibrary/library/MediaLibrary$f;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/e0$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/e0$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e0$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/e0$d;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/player/e0$d;->b:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/android/music/player/e0$d;->c:LM6/d;

    .line 35
    .line 36
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iget-object v4, p0, Lcom/apple/android/music/player/e0$d;->d:Lcom/apple/android/music/model/BaseContentItem;

    .line 41
    .line 42
    invoke-static {v4}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-interface {p1, v1, v4}, Lcom/apple/android/medialibrary/library/MediaLibrary;->b(Ljava/util/List;Ljava/util/List;)Lzh/m;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput v3, p0, Lcom/apple/android/music/player/e0$d;->a:I

    .line 51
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
    iget-object v4, p0, Lcom/apple/android/music/player/e0$d;->e:Lcom/apple/android/music/player/e0;

    .line 60
    .line 61
    iget-object p1, v4, Lcom/apple/android/music/player/e0;->a:Lcom/apple/android/music/player/m0;

    .line 62
    .line 63
    iget-object p1, p1, Lcom/apple/android/music/player/m0;->y:LOj/d;

    .line 64
    .line 65
    new-instance v3, Lcom/apple/android/music/player/e0$d$a;

    .line 66
    .line 67
    iget-object v5, p0, Lcom/apple/android/music/player/e0$d;->f:LJ4/q2;

    .line 68
    .line 69
    iget-object v6, p0, Lcom/apple/android/music/player/e0$d;->g:Ljava/lang/Integer;

    .line 70
    .line 71
    iget-object v7, p0, Lcom/apple/android/music/player/e0$d;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$f;

    .line 72
    .line 73
    const/4 v8, 0x0

    .line 74
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/player/e0$d$a;-><init>(Lcom/apple/android/music/player/e0;LJ4/q2;Ljava/lang/Integer;Lcom/apple/android/medialibrary/library/MediaLibrary$f;Lkotlin/coroutines/Continuation;)V

    .line 75
    .line 76
    .line 77
    iput v2, p0, Lcom/apple/android/music/player/e0$d;->a:I

    .line 78
    .line 79
    invoke-static {p1, v3, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-ne p1, v0, :cond_4

    .line 84
    .line 85
    :goto_1
    return-object v0

    .line 86
    :cond_4
    :goto_2
    check-cast p1, Ljava/lang/Number;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_3

    .line 92
    :catch_0
    move-exception v0

    .line 93
    move-object p0, v0

    .line 94
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method
