.class public final Le7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsfacade/DialogHandler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le7/c$a;
    }
.end annotation


# virtual methods
.method public final openUrl(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2
    .line 3
    return-object p0
.end method

.method public final presentAuthDialog(Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amsfacade/AmsApi$AuthType;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x2

    .line 2
    const/4 v0, 0x1

    .line 3
    sget-object v1, LX6/e;->a:LX6/e;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v1, LX6/e;->e:LQj/y0;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v1, v2}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, Le7/c$a;->a:[I

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    aget p1, v1, p1

    .line 21
    .line 22
    if-eq p1, v0, :cond_2

    .line 23
    .line 24
    if-eq p1, p0, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    if-ne p1, v1, :cond_0

    .line 28
    .line 29
    sget-object p1, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->Interactive:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p0, Lai/n;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    sget-object p1, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->SilentPreferred:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    sget-object p1, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;->Silent:Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 42
    .line 43
    :goto_0
    sget-object v1, Lcom/apple/android/music/utils/W;->a:LPj/c;

    .line 44
    .line 45
    new-instance v1, Lcom/apple/android/music/utils/L;

    .line 46
    .line 47
    invoke-direct {v1, p1}, Lcom/apple/android/music/utils/L;-><init>(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v1}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, LX6/e;->f:LQj/y0;

    .line 54
    .line 55
    invoke-static {p1, v0}, Lcom/apple/android/music/library3/Q0;->p(LQj/g;I)LQj/D;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    new-instance v1, Le7/c$b;

    .line 60
    .line 61
    invoke-direct {v1, p1}, Le7/c$b;-><init>(LQj/D;)V

    .line 62
    .line 63
    .line 64
    new-instance p1, Le7/c$c;

    .line 65
    .line 66
    invoke-direct {p1, v1}, Le7/c$c;-><init>(Le7/c$b;)V

    .line 67
    .line 68
    .line 69
    new-array p0, p0, [LQj/g;

    .line 70
    .line 71
    sget-object v1, LX6/e;->k:LQj/k0;

    .line 72
    .line 73
    const/4 v2, 0x0

    .line 74
    aput-object v1, p0, v2

    .line 75
    .line 76
    aput-object p1, p0, v0

    .line 77
    .line 78
    sget p1, LQj/O;->a:I

    .line 79
    .line 80
    invoke-static {p0}, Lbi/n;->K([Ljava/lang/Object;)Ljava/lang/Iterable;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    new-instance p1, LRj/l;

    .line 85
    .line 86
    sget-object v0, Lei/f;->a:Lei/f;

    .line 87
    .line 88
    sget-object v1, LPj/a;->SUSPEND:LPj/a;

    .line 89
    .line 90
    const/4 v2, -0x2

    .line 91
    invoke-direct {p1, p0, v0, v2, v1}, LRj/l;-><init>(Ljava/lang/Iterable;Lei/e;ILPj/a;)V

    .line 92
    .line 93
    .line 94
    invoke-static {p1, p2}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0
.end method
