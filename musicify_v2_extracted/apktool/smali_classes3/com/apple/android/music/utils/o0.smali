.class public final Lcom/apple/android/music/utils/o0;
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
    c = "com.apple.android.music.utils.LyricsCoroutinesKt$handleReceivedLyricsShareDeepLink$1"
    f = "LyricsCoroutines.kt"
    l = {
        0x97
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/common/activity/PlayerActivity;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LJ4/x;

.field public final synthetic f:Lcom/apple/android/music/model/CollectionItemView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;Ljava/lang/String;LJ4/x;Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/activity/PlayerActivity;",
            "Ljava/lang/String;",
            "LJ4/x;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/utils/o0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/o0;->c:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/utils/o0;->d:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/utils/o0;->e:LJ4/x;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/utils/o0;->f:Lcom/apple/android/music/model/CollectionItemView;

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
    new-instance v0, Lcom/apple/android/music/utils/o0;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/utils/o0;->e:LJ4/x;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/utils/o0;->f:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/utils/o0;->c:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/utils/o0;->d:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/utils/o0;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;Ljava/lang/String;LJ4/x;Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, v0, Lcom/apple/android/music/utils/o0;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/utils/o0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/utils/o0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/o0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/utils/o0;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/utils/o0;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LNj/G;

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LNj/Q0; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :catch_0
    move-exception v0

    .line 19
    move-object p1, v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/utils/o0;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, LNj/G;

    .line 35
    .line 36
    :try_start_1
    new-instance v3, Lcom/apple/android/music/utils/o0$a;

    .line 37
    .line 38
    iget-object v4, p0, Lcom/apple/android/music/utils/o0;->c:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 39
    .line 40
    iget-object v5, p0, Lcom/apple/android/music/utils/o0;->d:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v6, p0, Lcom/apple/android/music/utils/o0;->e:LJ4/x;

    .line 43
    .line 44
    iget-object v7, p0, Lcom/apple/android/music/utils/o0;->f:Lcom/apple/android/music/model/CollectionItemView;

    .line 45
    .line 46
    const/4 v8, 0x0

    .line 47
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/utils/o0$a;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity;Ljava/lang/String;LJ4/x;Lcom/apple/android/music/model/CollectionItemView;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    iput-object p1, p0, Lcom/apple/android/music/utils/o0;->b:Ljava/lang/Object;

    .line 51
    .line 52
    iput v2, p0, Lcom/apple/android/music/utils/o0;->a:I

    .line 53
    .line 54
    const-wide/16 v1, 0x7530

    .line 55
    .line 56
    invoke-static {v1, v2, v3, p0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_1

    .line 60
    if-ne p0, v0, :cond_2

    .line 61
    .line 62
    return-object v0

    .line 63
    :catch_1
    move-exception v0

    .line 64
    move-object p0, v0

    .line 65
    move-object v9, p1

    .line 66
    move-object p1, p0

    .line 67
    move-object p0, v9

    .line 68
    :goto_0
    const-string v0, "handleReceivedLyricsShareDeepLink(): Handling the lyrics share deeplink did not complete within the timeout (30000 ms)"

    .line 69
    .line 70
    invoke-static {p0, v0, p1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0
.end method
