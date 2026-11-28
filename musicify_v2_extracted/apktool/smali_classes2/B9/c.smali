.class public final LB9/c;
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
    c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperToken$2"
    f = "MediaApiTokenProviderImpl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:LB9/h;


# direct methods
.method public constructor <init>(LB9/h;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LB9/h;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LB9/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LB9/c;->b:LB9/h;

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
    new-instance v0, LB9/c;

    .line 2
    .line 3
    iget-object p0, p0, LB9/c;->b:LB9/h;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, LB9/c;-><init>(LB9/h;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LB9/c;->a:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, LB9/c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LB9/c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LB9/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LB9/c;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, LNj/G;

    .line 9
    .line 10
    iget-object p0, p0, LB9/c;->b:LB9/h;

    .line 11
    .line 12
    iget-object p1, p0, LB9/h;->b:Ljava/lang/String;

    .line 13
    .line 14
    new-instance p1, Lkotlin/jvm/internal/F;

    .line 15
    .line 16
    invoke-direct {p1}, Lkotlin/jvm/internal/F;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LB9/h;->a:Ls9/c;

    .line 20
    .line 21
    const-string v1, "musicAndroid"

    .line 22
    .line 23
    invoke-interface {v0, v1}, Ls9/c;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 39
    .line 40
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 47
    :try_start_0
    new-instance v2, LB9/c$a;

    .line 48
    .line 49
    invoke-direct {v2, p0, v0}, LB9/c$a;-><init>(LB9/h;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    sget-object v3, Lei/f;->a:Lei/f;

    .line 53
    .line 54
    invoke-static {v3, v2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;

    .line 59
    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/DeveloperToken;->getToken()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    if-eqz v2, :cond_2

    .line 67
    .line 68
    iput-object v2, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :catch_0
    move-exception v2

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    return-object p0

    .line 76
    :goto_1
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 80
    .line 81
    .line 82
    :goto_2
    iget-object v2, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 83
    .line 84
    if-nez v2, :cond_3

    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_3
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    iget-object v0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, Ljava/lang/String;

    .line 93
    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    iget-object p0, p0, LB9/h;->a:Ls9/c;

    .line 97
    .line 98
    invoke-interface {p0, v1, v0}, Ls9/c;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :cond_4
    iget-object p0, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 102
    .line 103
    return-object p0
.end method
