.class public final LN9/g;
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
        "Ljava/lang/String;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$queueSongPaused$2"
    f = "LyricsShareDeepLinkHandler.kt"
    l = {
        0xb3,
        0xb7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LJ4/x;

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic d:I

.field public final synthetic e:Landroidx/fragment/app/t;


# direct methods
.method public constructor <init>(LJ4/x;Lcom/apple/android/music/model/CollectionItemView;ILandroidx/fragment/app/t;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/x;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "I",
            "Landroidx/fragment/app/t;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LN9/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN9/g;->b:LJ4/x;

    .line 2
    .line 3
    iput-object p2, p0, LN9/g;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    iput p3, p0, LN9/g;->d:I

    .line 6
    .line 7
    iput-object p4, p0, LN9/g;->e:Landroidx/fragment/app/t;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LN9/g;

    .line 2
    .line 3
    iget v3, p0, LN9/g;->d:I

    .line 4
    .line 5
    iget-object v4, p0, LN9/g;->e:Landroidx/fragment/app/t;

    .line 6
    .line 7
    iget-object v1, p0, LN9/g;->b:LJ4/x;

    .line 8
    .line 9
    iget-object v2, p0, LN9/g;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LN9/g;-><init>(LJ4/x;Lcom/apple/android/music/model/CollectionItemView;ILandroidx/fragment/app/t;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, LN9/g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LN9/g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LN9/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LN9/g;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LN9/g;->b:LJ4/x;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    iget-object v6, p0, LN9/g;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    if-eq v1, v5, :cond_1

    .line 15
    .line 16
    if-ne v1, v4, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_3

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance p1, LN9/f;

    .line 38
    .line 39
    iget v1, p0, LN9/g;->d:I

    .line 40
    .line 41
    iget-object v7, p0, LN9/g;->e:Landroidx/fragment/app/t;

    .line 42
    .line 43
    invoke-direct {p1, v6, v1, v7}, LN9/f;-><init>(Lcom/apple/android/music/model/CollectionItemView;ILandroidx/fragment/app/t;)V

    .line 44
    .line 45
    .line 46
    iput v5, p0, LN9/g;->a:I

    .line 47
    .line 48
    const-string v1, "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"

    .line 49
    .line 50
    invoke-static {v1, p1, p0}, Lcom/apple/android/music/common/views/G;->f(Ljava/lang/String;Loi/a;Lgi/c;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_3

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    :goto_0
    invoke-virtual {v2}, LJ4/B;->c()Lz3/w;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    iget-object p1, p1, Lz3/w;->a:Ljava/lang/String;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_4
    move-object p1, v3

    .line 67
    :goto_1
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_5

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_5
    iput v4, p0, LN9/g;->a:I

    .line 79
    .line 80
    invoke-static {v2, p0}, Lcom/apple/android/music/common/views/G;->a(LJ4/x;Lgi/i;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    if-ne p1, v0, :cond_6

    .line 85
    .line 86
    :goto_2
    return-object v0

    .line 87
    :cond_6
    :goto_3
    check-cast p1, Ljava/lang/String;

    .line 88
    .line 89
    :goto_4
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    if-nez p0, :cond_7

    .line 98
    .line 99
    sget-object p0, LN9/h;->a:LN9/h;

    .line 100
    .line 101
    return-object v3

    .line 102
    :cond_7
    return-object p1
.end method
