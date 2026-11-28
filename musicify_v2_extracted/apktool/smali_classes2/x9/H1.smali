.class public final Lx9/H1;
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
        "Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;",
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


# instance fields
.field public final synthetic a:Ljk/D;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx9/H1;->a:Ljk/D;

    .line 2
    .line 3
    iput-object p2, p0, Lx9/H1;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lx9/H1;->c:Ljava/lang/Integer;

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
    new-instance p1, Lx9/H1;

    .line 2
    .line 3
    iget-object v0, p0, Lx9/H1;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lx9/H1;->c:Ljava/lang/Integer;

    .line 6
    .line 7
    iget-object p0, p0, Lx9/H1;->a:Ljk/D;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lx9/H1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lx9/H1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lx9/H1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lx9/H1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lx9/H1;->a:Ljk/D;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object v0, p1, Ljk/D;->g:Ljk/F;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljk/F;->a()Ljava/io/InputStream;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    sget-object v1, Lx9/d1;->a:Lx9/d1;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 26
    .line 27
    const-class v2, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-object v3, p1, Ljk/D;->g:Ljk/F;

    .line 36
    .line 37
    if-eqz v3, :cond_1

    .line 38
    .line 39
    invoke-virtual {v3}, Ljk/F;->b()J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    new-instance v5, Ljava/lang/Long;

    .line 44
    .line 45
    invoke-direct {v5, v3, v4}, Ljava/lang/Long;-><init>(J)V

    .line 46
    .line 47
    .line 48
    :cond_1
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    iget-object p1, p1, Ljk/D;->g:Ljk/F;

    .line 57
    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p1}, Ljk/F;->b()J

    .line 61
    .line 62
    .line 63
    move-result-wide v3

    .line 64
    const-wide/16 v5, 0x0

    .line 65
    .line 66
    cmp-long p1, v3, v5

    .line 67
    .line 68
    if-nez p1, :cond_2

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    :try_start_0
    sget-object p0, Lx9/d1$a;->a:Lgk/r;

    .line 72
    .line 73
    sget-object p1, Lgk/b;->AUTO_DETECT:Lgk/b;

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse;->Companion:Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Companion;

    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/SocialRecommendedFriendsApiResponse$Companion;->serializer()Lbk/c;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-static {p0, v0, v1, p1}, LFd/d;->f(Lgk/r;Ljava/io/InputStream;Lbk/c;Lgk/b;)LFj/i;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0}, LFj/t;->D(LFj/i;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 92
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 93
    .line 94
    .line 95
    return-object p0

    .line 96
    :catchall_0
    move-exception p0

    .line 97
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 98
    :catchall_1
    move-exception p1

    .line 99
    invoke-static {v0, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    throw p1

    .line 103
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 104
    new-array v0, p1, [Ljava/lang/Class;

    .line 105
    .line 106
    invoke-virtual {v2, v0}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-array v1, p1, [Ljava/lang/Object;

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    instance-of v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 117
    .line 118
    if-eqz v1, :cond_5

    .line 119
    .line 120
    move-object v1, v0

    .line 121
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 122
    .line 123
    iget-object p0, p0, Lx9/H1;->c:Ljava/lang/Integer;

    .line 124
    .line 125
    if-nez p0, :cond_4

    .line 126
    .line 127
    new-instance p0, Ljava/lang/Integer;

    .line 128
    .line 129
    invoke-direct {p0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 130
    .line 131
    .line 132
    :cond_4
    invoke-virtual {v1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setHttpStatusCode(Ljava/lang/Integer;)V

    .line 133
    .line 134
    .line 135
    return-object v0

    .line 136
    :cond_5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    return-object v0
.end method
