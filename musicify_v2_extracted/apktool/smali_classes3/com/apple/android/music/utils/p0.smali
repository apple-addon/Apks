.class public final Lcom/apple/android/music/utils/p0;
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
    c = "com.apple.android.music.utils.LyricsCoroutinesKt$scrollLyricsTo$1$1"
    f = "LyricsCoroutines.kt"
    l = {
        0x15f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/fragment/app/t;

.field public final synthetic d:Landroidx/lifecycle/C;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:I

.field public final synthetic g:Landroidx/recyclerview/widget/RecyclerView;

.field public final synthetic h:Lcom/apple/android/music/player/fragment/S;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;Landroidx/lifecycle/C;Ljava/lang/String;ILandroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/player/fragment/S;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/p0;->c:Landroidx/fragment/app/t;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/utils/p0;->d:Landroidx/lifecycle/C;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/utils/p0;->e:Ljava/lang/String;

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/utils/p0;->f:I

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/utils/p0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/utils/p0;->h:Lcom/apple/android/music/player/fragment/S;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/utils/p0;

    .line 2
    .line 3
    iget-object v6, p0, Lcom/apple/android/music/utils/p0;->h:Lcom/apple/android/music/player/fragment/S;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/utils/p0;->c:Landroidx/fragment/app/t;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/music/utils/p0;->d:Landroidx/lifecycle/C;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/apple/android/music/utils/p0;->e:Ljava/lang/String;

    .line 10
    .line 11
    iget v4, p0, Lcom/apple/android/music/utils/p0;->f:I

    .line 12
    .line 13
    iget-object v5, p0, Lcom/apple/android/music/utils/p0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/utils/p0;-><init>(Landroidx/fragment/app/t;Landroidx/lifecycle/C;Ljava/lang/String;ILandroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/player/fragment/S;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, v0, Lcom/apple/android/music/utils/p0;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/utils/p0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/utils/p0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/p0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/utils/p0;->a:I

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
    iget-object p0, p0, Lcom/apple/android/music/utils/p0;->b:Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/utils/p0;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p1, LNj/G;

    .line 35
    .line 36
    :try_start_1
    new-instance v3, Lcom/apple/android/music/utils/p0$a;

    .line 37
    .line 38
    iget-object v4, p0, Lcom/apple/android/music/utils/p0;->c:Landroidx/fragment/app/t;

    .line 39
    .line 40
    iget-object v5, p0, Lcom/apple/android/music/utils/p0;->d:Landroidx/lifecycle/C;

    .line 41
    .line 42
    iget-object v6, p0, Lcom/apple/android/music/utils/p0;->e:Ljava/lang/String;

    .line 43
    .line 44
    iget v7, p0, Lcom/apple/android/music/utils/p0;->f:I

    .line 45
    .line 46
    iget-object v8, p0, Lcom/apple/android/music/utils/p0;->g:Landroidx/recyclerview/widget/RecyclerView;

    .line 47
    .line 48
    iget-object v9, p0, Lcom/apple/android/music/utils/p0;->h:Lcom/apple/android/music/player/fragment/S;

    .line 49
    .line 50
    const/4 v10, 0x0

    .line 51
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/utils/p0$a;-><init>(Landroidx/fragment/app/t;Landroidx/lifecycle/C;Ljava/lang/String;ILandroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/player/fragment/S;Lkotlin/coroutines/Continuation;)V

    .line 52
    .line 53
    .line 54
    iput-object p1, p0, Lcom/apple/android/music/utils/p0;->b:Ljava/lang/Object;

    .line 55
    .line 56
    iput v2, p0, Lcom/apple/android/music/utils/p0;->a:I

    .line 57
    .line 58
    const-wide/16 v1, 0x7530

    .line 59
    .line 60
    invoke-static {v1, v2, v3, p0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0
    :try_end_1
    .catch LNj/Q0; {:try_start_1 .. :try_end_1} :catch_1

    .line 64
    if-ne p0, v0, :cond_2

    .line 65
    .line 66
    return-object v0

    .line 67
    :catch_1
    move-exception v0

    .line 68
    move-object p0, v0

    .line 69
    move-object v11, p1

    .line 70
    move-object p1, p0

    .line 71
    move-object p0, v11

    .line 72
    :goto_0
    const-string v0, "scrollLyricsTo(): Attempting to scroll to the position of the shared lyric line did not complete within the timeout (30000 ms)"

    .line 73
    .line 74
    invoke-static {p0, v0, p1}, LNj/H;->c(LNj/G;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
