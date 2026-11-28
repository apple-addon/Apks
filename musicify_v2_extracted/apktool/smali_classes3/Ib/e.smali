.class public final LIb/e;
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
        "Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.requests.radio.RadioStreamPeekRequestKt$peekRadioStream$2"
    f = "RadioStreamPeekRequest.kt"
    l = {
        0x2b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;

.field public b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Ljava/lang/String;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LIb/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LIb/e;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, LIb/e;->d:I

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
    new-instance p1, LIb/e;

    .line 2
    .line 3
    iget-object v0, p0, LIb/e;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget p0, p0, LIb/e;->d:I

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, LIb/e;-><init>(Ljava/lang/String;ILkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LIb/e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LIb/e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LIb/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LIb/e;->b:I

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
    iget-object v0, p0, LIb/e;->a:Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;->Companion:Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;

    .line 28
    .line 29
    new-instance v1, Ltb/c$a;

    .line 30
    .line 31
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 32
    .line 33
    .line 34
    iget-object v3, p0, LIb/e;->c:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v1, v3}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object v3, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 40
    .line 41
    invoke-virtual {v1, v3}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    iput-boolean v3, v1, Ltb/c$a;->b:Z

    .line 46
    .line 47
    iput-boolean v3, v1, Ltb/c$a;->c:Z

    .line 48
    .line 49
    iput-boolean v3, v1, Ltb/c$a;->d:Z

    .line 50
    .line 51
    iget-object v4, v1, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 52
    .line 53
    invoke-virtual {v4, v3}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->includeDefaultCookies(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode()Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 57
    .line 58
    .line 59
    const/16 v3, 0x1388

    .line 60
    .line 61
    invoke-virtual {v4, v3}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setReadTimeout(I)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Ltb/c$a;->a()Ltb/b;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iput-object p1, p0, LIb/e;->a:Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;

    .line 69
    .line 70
    iput v2, p0, LIb/e;->b:I

    .line 71
    .line 72
    invoke-static {v1, p0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    if-ne v1, v0, :cond_2

    .line 77
    .line 78
    return-object v0

    .line 79
    :cond_2
    move-object v0, p1

    .line 80
    move-object p1, v1

    .line 81
    :goto_0
    check-cast p1, Ltb/f;

    .line 82
    .line 83
    iget p0, p0, LIb/e;->d:I

    .line 84
    .line 85
    invoke-virtual {v0, p1, p0}, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;->toStreamPeekResult(Ltb/f;I)Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;->getBody()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;->getContentType()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    return-object p0
.end method
