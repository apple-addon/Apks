.class public final Lzb/e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/l<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.requests.DeveloperTokenRequestKt$getDeveloperToken$2"
    f = "DeveloperTokenRequest.kt"
    l = {
        0x18
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/storeapi/model/responses/DeveloperToken$Companion;

.field public b:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Lzb/e;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-direct {p0, v0, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lzb/e;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lzb/e;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lzb/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lzb/e;->b:I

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
    iget-object p0, p0, Lzb/e;->a:Lcom/apple/android/music/storeapi/model/responses/DeveloperToken$Companion;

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
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;->Companion:Lcom/apple/android/music/storeapi/model/responses/DeveloperToken$Companion;

    .line 28
    .line 29
    new-instance v1, Ltb/c$a;

    .line 30
    .line 31
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v3, "sf-api-token-service-url"

    .line 35
    .line 36
    iput-object v3, v1, Ltb/c$a;->a:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    iget-object v3, v3, Llb/a;->a:LCk/b0;

    .line 43
    .line 44
    if-eqz v3, :cond_3

    .line 45
    .line 46
    const-string v3, "musicAndroid"

    .line 47
    .line 48
    const-string v4, "clientId"

    .line 49
    .line 50
    invoke-virtual {v1, v4, v3}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v3, "version"

    .line 54
    .line 55
    const-string v4, "1"

    .line 56
    .line 57
    invoke-virtual {v1, v3, v4}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v3, "x-dsid"

    .line 61
    .line 62
    invoke-static {v3}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    iput-object v3, v1, Ltb/c$a;->i:Ljava/util/Set;

    .line 67
    .line 68
    invoke-virtual {v1}, Ltb/c$a;->a()Ltb/b;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iput-object p1, p0, Lzb/e;->a:Lcom/apple/android/music/storeapi/model/responses/DeveloperToken$Companion;

    .line 73
    .line 74
    iput v2, p0, Lzb/e;->b:I

    .line 75
    .line 76
    invoke-static {v1, p0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    if-ne p0, v0, :cond_2

    .line 81
    .line 82
    return-object v0

    .line 83
    :cond_2
    move-object v5, p1

    .line 84
    move-object p1, p0

    .line 85
    move-object p0, v5

    .line 86
    :goto_0
    check-cast p1, Ltb/f;

    .line 87
    .line 88
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken$Companion;->toDeveloperToken(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_3
    const-string p0, "applicationConnector"

    .line 97
    .line 98
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const/4 p0, 0x0

    .line 102
    throw p0
.end method
