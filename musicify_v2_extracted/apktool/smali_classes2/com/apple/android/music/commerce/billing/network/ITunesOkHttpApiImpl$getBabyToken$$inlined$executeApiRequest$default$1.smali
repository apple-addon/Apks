.class public final Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;->getBabyToken(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2"
    f = "MediaApiOkHttpUtils.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0006\u0008\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n"
    }
    d2 = {
        "T",
        "LNj/G;",
        "kotlin.jvm.PlatformType",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $identifier:Ljava/lang/String;

.field final synthetic $response:Ljk/D;

.field final synthetic $statusCode:Ljava/lang/Integer;

.field label:I


# direct methods
.method public constructor <init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$response:Ljk/D;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$identifier:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$statusCode:Ljava/lang/Integer;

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
    new-instance p1, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$response:Ljk/D;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$identifier:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$statusCode:Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_6

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$response:Ljk/D;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p1, Ljk/D;->g:Ljk/F;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljk/F;->a()Ljava/io/InputStream;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    sget-object v0, Lx9/d1;->a:Lx9/d1;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 30
    .line 31
    const-class v1, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v2, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$response:Ljk/D;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    iget-object v2, v2, Ljk/D;->g:Ljk/F;

    .line 42
    .line 43
    if-eqz v2, :cond_1

    .line 44
    .line 45
    invoke-virtual {v2}, Ljk/F;->b()J

    .line 46
    .line 47
    .line 48
    move-result-wide v2

    .line 49
    new-instance v4, Ljava/lang/Long;

    .line 50
    .line 51
    invoke-direct {v4, v2, v3}, Ljava/lang/Long;-><init>(J)V

    .line 52
    .line 53
    .line 54
    :cond_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$response:Ljk/D;

    .line 63
    .line 64
    iget-object v0, v0, Ljk/D;->g:Ljk/F;

    .line 65
    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, Ljk/F;->b()J

    .line 69
    .line 70
    .line 71
    move-result-wide v2

    .line 72
    const-wide/16 v4, 0x0

    .line 73
    .line 74
    cmp-long v0, v2, v4

    .line 75
    .line 76
    if-nez v0, :cond_2

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    :try_start_0
    sget-object p0, Lx9/d1$a;->a:Lgk/r;

    .line 80
    .line 81
    sget-object v0, Lgk/b;->AUTO_DETECT:Lgk/b;

    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    sget-object v1, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->Companion:Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;

    .line 87
    .line 88
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;->serializer()Lbk/c;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-static {p0, p1, v1, v0}, LFd/d;->f(Lgk/r;Ljava/io/InputStream;Lbk/c;Lgk/b;)LFj/i;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-static {p0}, LFj/t;->D(LFj/i;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 101
    .line 102
    .line 103
    return-object p0

    .line 104
    :catchall_0
    move-exception p0

    .line 105
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 106
    :catchall_1
    move-exception v0

    .line 107
    invoke-static {p1, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 112
    new-array v0, p1, [Ljava/lang/Class;

    .line 113
    .line 114
    invoke-virtual {v1, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    new-array v1, p1, [Ljava/lang/Object;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1;->$statusCode:Ljava/lang/Integer;

    .line 125
    .line 126
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 127
    .line 128
    if-eqz v1, :cond_5

    .line 129
    .line 130
    move-object v1, v0

    .line 131
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 132
    .line 133
    if-nez p0, :cond_4

    .line 134
    .line 135
    new-instance p0, Ljava/lang/Integer;

    .line 136
    .line 137
    invoke-direct {p0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 138
    .line 139
    .line 140
    :cond_4
    invoke-virtual {v1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setHttpStatusCode(Ljava/lang/Integer;)V

    .line 141
    .line 142
    .line 143
    return-object v0

    .line 144
    :cond_5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    return-object v0

    .line 148
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 149
    .line 150
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 151
    .line 152
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw p0
.end method
