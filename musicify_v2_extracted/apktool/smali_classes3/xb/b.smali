.class public final Lxb/b;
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
    c = "com.apple.android.music.storeapi.protocolactions.engine.ProcessExternalResponseApiKt$processExternalResponse$1"
    f = "ProcessExternalResponseApi.kt"
    l = {
        0x32
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Ljava/util/ArrayList;

.field public b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/commerce/fragments/J;


# direct methods
.method public constructor <init>(Ljava/util/Map;Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/J;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxb/b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, Lxb/b;->d:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lxb/b;->e:Lcom/apple/android/music/commerce/fragments/J;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lxb/b;

    .line 2
    .line 3
    iget-object v0, p0, Lxb/b;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v1, p0, Lxb/b;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lxb/b;->e:Lcom/apple/android/music/commerce/fragments/J;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lxb/b;-><init>(Ljava/util/Map;Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/J;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lxb/b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lxb/b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lxb/b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lxb/b;->b:I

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
    iget-object p0, p0, Lxb/b;->a:Ljava/util/ArrayList;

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
    new-instance p1, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 28
    .line 29
    invoke-direct {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v3, p0, Lxb/b;->c:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->putAll(Ljava/util/Map;)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, Lxb/b;->d:Ljava/lang/String;

    .line 42
    .line 43
    sget-object v3, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 44
    .line 45
    invoke-virtual {v1, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v3, "getBytes(...)"

    .line 50
    .line 51
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->setBody([B)V

    .line 55
    .line 56
    .line 57
    new-instance v4, Lxb/a;

    .line 58
    .line 59
    new-instance v1, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 60
    .line 61
    invoke-direct {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    new-instance v6, Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 69
    .line 70
    invoke-direct {v6}, Lcom/apple/android/music/storeapi/modelprivate/Response;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v9, p0, Lxb/b;->e:Lcom/apple/android/music/commerce/fragments/J;

    .line 74
    .line 75
    const/4 v7, 0x0

    .line 76
    const/4 v8, 0x0

    .line 77
    invoke-direct/range {v4 .. v9}, Lxb/a;-><init>(Lcom/apple/android/music/storeapi/modelprivate/Request;Lcom/apple/android/music/storeapi/modelprivate/Response;ILtb/g;Lcom/apple/android/music/commerce/fragments/J;)V

    .line 78
    .line 79
    .line 80
    sget-object v1, Lxb/h;->a:Ljava/util/List;

    .line 81
    .line 82
    invoke-static {v1, p1}, Lxb/h;->a(Ljava/util/List;Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/ArrayList;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    new-instance v1, Lxb/g;

    .line 87
    .line 88
    invoke-direct {v1}, Lxb/g;-><init>()V

    .line 89
    .line 90
    .line 91
    iput-object p1, p0, Lxb/b;->a:Ljava/util/ArrayList;

    .line 92
    .line 93
    iput v2, p0, Lxb/b;->b:I

    .line 94
    .line 95
    invoke-virtual {v1, p1, v4, p0}, Lxb/g;->a(Ljava/util/ArrayList;Lxb/a;Lgi/c;)Ljava/lang/Enum;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-ne p0, v0, :cond_2

    .line 100
    .line 101
    return-object v0

    .line 102
    :cond_2
    move-object v10, p1

    .line 103
    move-object p1, p0

    .line 104
    move-object p0, v10

    .line 105
    :goto_0
    check-cast p1, Lxb/d$a;

    .line 106
    .line 107
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 108
    .line 109
    .line 110
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0
.end method
