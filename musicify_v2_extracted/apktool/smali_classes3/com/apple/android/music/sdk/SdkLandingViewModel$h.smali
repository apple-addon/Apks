.class public final Lcom/apple/android/music/sdk/SdkLandingViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/sdk/SdkLandingViewModel;->fetchMusicUserToken(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lkotlin/Pair<",
        "+",
        "Ljava/lang/String;",
        "+",
        "Ljava/lang/String;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1"
    f = "SdkLandingViewModel.kt"
    l = {
        0xd1,
        0xd1
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/sdk/SdkLandingViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->c:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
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
    new-instance v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->c:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->b:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v2, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->b:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    iget-object v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, LNj/N;

    .line 30
    .line 31
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, LNj/G;

    .line 41
    .line 42
    new-instance v1, Lcom/apple/android/music/sdk/SdkLandingViewModel$h$b;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->c:Ljava/lang/String;

    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    invoke-direct {v1, v4, v5}, Lcom/apple/android/music/sdk/SdkLandingViewModel$h$b;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    const/4 v4, 0x3

    .line 51
    invoke-static {p1, v5, v5, v1, v4}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v6, Lcom/apple/android/music/sdk/SdkLandingViewModel$h$a;

    .line 56
    .line 57
    invoke-direct {v6, v3, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p1, v5, v5, v6, v4}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->b:Ljava/lang/Object;

    .line 65
    .line 66
    iput v2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->a:I

    .line 67
    .line 68
    invoke-virtual {v1, p0}, LNj/x0;->O(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    if-ne v1, v0, :cond_3

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    move-object v7, v1

    .line 76
    move-object v1, p1

    .line 77
    move-object p1, v7

    .line 78
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->b:Ljava/lang/Object;

    .line 79
    .line 80
    iput v3, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$h;->a:I

    .line 81
    .line 82
    invoke-interface {v1, p0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-ne p0, v0, :cond_4

    .line 87
    .line 88
    :goto_1
    return-object v0

    .line 89
    :cond_4
    move-object v7, p1

    .line 90
    move-object p1, p0

    .line 91
    move-object p0, v7

    .line 92
    :goto_2
    new-instance v0, Lkotlin/Pair;

    .line 93
    .line 94
    invoke-direct {v0, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    return-object v0
.end method
