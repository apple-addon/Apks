.class public final LN8/p;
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
    c = "com.apple.android.music.figarometrics.MetricsRxBridge$executeMetricsPost$1$1"
    f = "MetricsRxBridge.kt"
    l = {
        0x34
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/util/HashSet;

.field public final synthetic f:LMh/a$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/HashSet;LMh/a$a;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN8/p;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LN8/p;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-boolean p3, p0, LN8/p;->d:Z

    .line 6
    .line 7
    iput-object p4, p0, LN8/p;->e:Ljava/util/HashSet;

    .line 8
    .line 9
    iput-object p5, p0, LN8/p;->f:LMh/a$a;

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
    new-instance v0, LN8/p;

    .line 2
    .line 3
    iget-object v4, p0, LN8/p;->e:Ljava/util/HashSet;

    .line 4
    .line 5
    iget-object v5, p0, LN8/p;->f:LMh/a$a;

    .line 6
    .line 7
    iget-object v1, p0, LN8/p;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, LN8/p;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-boolean v3, p0, LN8/p;->d:Z

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, LN8/p;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/util/HashSet;LMh/a$a;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LN8/p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LN8/p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LN8/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object v0, p0, LN8/p;->e:Ljava/util/HashSet;

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, p0, LN8/p;->a:I

    .line 6
    .line 7
    iget-object v3, p0, LN8/p;->f:LMh/a$a;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    if-ne v2, v4, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :try_start_1
    new-instance p1, Ltb/c$a;

    .line 32
    .line 33
    invoke-direct {p1}, Ltb/c$a;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, LN8/p;->b:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1, v2}, Ltb/c$a;->f(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 42
    .line 43
    invoke-virtual {p1, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 44
    .line 45
    .line 46
    iget-object v2, p0, LN8/p;->c:Ljava/lang/String;

    .line 47
    .line 48
    sget-object v5, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 49
    .line 50
    invoke-virtual {v2, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    const-string v5, "getBytes(...)"

    .line 55
    .line 56
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v2}, Ltb/c$a;->b([B)V

    .line 60
    .line 61
    .line 62
    const-string v2, "Content-Type"

    .line 63
    .line 64
    const-string v5, "application/json"

    .line 65
    .line 66
    invoke-virtual {p1, v2, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-boolean v2, p0, LN8/p;->d:Z

    .line 70
    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    iget-object v2, p1, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 74
    .line 75
    const/4 v5, 0x0

    .line 76
    invoke-virtual {v2, v5}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->includeDefaultCookies(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 77
    .line 78
    .line 79
    :cond_2
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-nez v2, :cond_3

    .line 84
    .line 85
    iput-object v0, p1, Ltb/c$a;->i:Ljava/util/Set;

    .line 86
    .line 87
    :cond_3
    invoke-virtual {p1}, Ltb/c$a;->a()Ltb/b;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iput v4, p0, LN8/p;->a:I

    .line 92
    .line 93
    invoke-static {p1, p0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v1, :cond_4

    .line 98
    .line 99
    return-object v1

    .line 100
    :cond_4
    :goto_0
    check-cast p1, Ltb/f;

    .line 101
    .line 102
    invoke-virtual {v3}, LMh/a$a;->e()Z

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    if-nez p0, :cond_5

    .line 107
    .line 108
    iget-object p0, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 109
    .line 110
    invoke-virtual {v3, p0}, LMh/a$a;->a(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :goto_1
    invoke-virtual {v3}, LMh/a$a;->e()Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-nez p1, :cond_5

    .line 119
    .line 120
    invoke-virtual {v3, p0}, LMh/a$a;->c(Ljava/lang/Throwable;)Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-nez p1, :cond_5

    .line 125
    .line 126
    invoke-static {p0}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object p0
.end method
