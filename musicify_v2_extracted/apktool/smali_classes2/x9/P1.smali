.class public final Lx9/P1;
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
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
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
    iput-object p1, p0, Lx9/P1;->a:Ljk/D;

    .line 2
    .line 3
    iput-object p2, p0, Lx9/P1;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lx9/P1;->c:Ljava/lang/Integer;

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
    new-instance p1, Lx9/P1;

    .line 2
    .line 3
    iget-object v0, p0, Lx9/P1;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lx9/P1;->c:Ljava/lang/Integer;

    .line 6
    .line 7
    iget-object p0, p0, Lx9/P1;->a:Ljk/D;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lx9/P1;-><init>(Ljk/D;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lx9/P1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lx9/P1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lx9/P1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Lx9/P1;->a:Ljk/D;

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
    const-class v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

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
    iget-object p0, p0, Lx9/P1;->c:Ljava/lang/Integer;

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    iget-object v3, p1, Ljk/D;->g:Ljk/F;

    .line 60
    .line 61
    if-eqz v3, :cond_2

    .line 62
    .line 63
    invoke-virtual {v3}, Ljk/F;->b()J

    .line 64
    .line 65
    .line 66
    move-result-wide v3

    .line 67
    const-wide/16 v5, 0x0

    .line 68
    .line 69
    cmp-long v3, v3, v5

    .line 70
    .line 71
    if-nez v3, :cond_2

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_2
    :try_start_0
    sget-object v2, Lx9/d1$a;->a:Lgk/r;

    .line 75
    .line 76
    sget-object v3, Lgk/b;->AUTO_DETECT:Lgk/b;

    .line 77
    .line 78
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget-object v4, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;

    .line 82
    .line 83
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;->serializer()Lbk/c;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-static {v2, v0, v4, v3}, LFd/d;->f(Lgk/r;Ljava/io/InputStream;Lbk/c;Lgk/b;)LFj/i;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-static {v2}, LFj/t;->D(LFj/i;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 96
    .line 97
    if-nez p0, :cond_3

    .line 98
    .line 99
    new-instance p0, Ljava/lang/Integer;

    .line 100
    .line 101
    invoke-direct {p0, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 102
    .line 103
    .line 104
    :cond_3
    invoke-virtual {v2, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setHttpStatusCode(Ljava/lang/Integer;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    .line 106
    .line 107
    iget-object p0, p1, Ljk/D;->f:Ljk/t;

    .line 108
    .line 109
    :try_start_1
    const-string p1, "Cache-Control"

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Ljk/t;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    sget-object p1, Ljk/d;->n:Ljk/d;

    .line 118
    .line 119
    invoke-static {p0}, Ljk/d$b;->a(Ljk/t;)Ljk/d;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    iget p0, p0, Ljk/d;->c:I

    .line 124
    .line 125
    int-to-long p0, p0

    .line 126
    new-instance v1, Ljava/lang/Long;

    .line 127
    .line 128
    invoke-direct {v1, p0, p1}, Ljava/lang/Long;-><init>(J)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setExpiration(Ljava/lang/Long;)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :catchall_0
    move-exception p0

    .line 136
    goto :goto_2

    .line 137
    :cond_4
    :goto_1
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getExpiration()Ljava/lang/Long;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 138
    .line 139
    .line 140
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 141
    .line 142
    .line 143
    return-object v2

    .line 144
    :goto_2
    :try_start_2
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 145
    :catchall_1
    move-exception p1

    .line 146
    invoke-static {v0, p0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 147
    .line 148
    .line 149
    throw p1

    .line 150
    :cond_5
    :goto_3
    new-array p1, v1, [Ljava/lang/Class;

    .line 151
    .line 152
    invoke-virtual {v2, p1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    new-array v0, v1, [Ljava/lang/Object;

    .line 157
    .line 158
    invoke-virtual {p1, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 163
    .line 164
    if-eqz v0, :cond_7

    .line 165
    .line 166
    move-object v0, p1

    .line 167
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 168
    .line 169
    if-nez p0, :cond_6

    .line 170
    .line 171
    new-instance p0, Ljava/lang/Integer;

    .line 172
    .line 173
    invoke-direct {p0, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 174
    .line 175
    .line 176
    :cond_6
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->setHttpStatusCode(Ljava/lang/Integer;)V

    .line 177
    .line 178
    .line 179
    return-object p1

    .line 180
    :cond_7
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    return-object p1
.end method
