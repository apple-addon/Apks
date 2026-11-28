.class final Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0013\u0010\r\u001a\u00020\u000c*\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001e\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00132\u0006\u0010\u0012\u001a\u00020\u000bH\u0097@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J$\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u00132\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0016H\u0097@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u0013H\u0097@\u00a2\u0006\u0004\u0008\u001a\u0010\u0011J\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0\u00160\u0013H\u0097@\u00a2\u0006\u0004\u0008\u001b\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001cR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u001dR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u001e\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;",
        "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;",
        "LZj/a;",
        "mutex",
        "Lai/z;",
        "Lcom/apple/mediaservices/amskit/accounts/DSID;",
        "accountDSID",
        "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;",
        "storage",
        "<init>",
        "(LZj/a;JLcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lkotlin/jvm/internal/g;)V",
        "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
        "",
        "makeKey",
        "(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Ljava/lang/String;",
        "",
        "removeExpiredCookies",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "httpCookie",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "addCookie",
        "(Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "cookies",
        "addCookies",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "clear",
        "getCookies",
        "LZj/a;",
        "J",
        "Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final accountDSID:J

.field private final mutex:LZj/a;

.field private final storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;


# direct methods
.method private constructor <init>(LZj/a;JLcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;)V
    .locals 1

    const-string v0, "mutex"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storage"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->mutex:LZj/a;

    .line 4
    iput-wide p2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->accountDSID:J

    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    return-void
.end method

.method public synthetic constructor <init>(LZj/a;JLcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;-><init>(LZj/a;JLcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;)V

    return-void
.end method

.method public static final synthetic access$removeExpiredCookies(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->removeExpiredCookies(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final makeKey(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getDomain()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const/16 v0, 0x7c

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getPath()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method private final removeExpiredCookies(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-wide v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->J$0:J

    .line 40
    .line 41
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v2, Ljava/util/Iterator;

    .line 44
    .line 45
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-wide v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->J$0:J

    .line 58
    .line 59
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    sget p1, LHj/a;->d:I

    .line 67
    .line 68
    new-instance p1, Ljava/util/Date;

    .line 69
    .line 70
    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 74
    .line 75
    .line 76
    move-result-wide v5

    .line 77
    sget-object p1, LHj/c;->MILLISECONDS:LHj/c;

    .line 78
    .line 79
    invoke-static {v5, v6, p1}, LGj/a;->v(JLHj/c;)J

    .line 80
    .line 81
    .line 82
    move-result-wide v5

    .line 83
    sget-object p1, LHj/c;->SECONDS:LHj/c;

    .line 84
    .line 85
    invoke-static {v5, v6, p1}, LHj/a;->t(JLHj/c;)J

    .line 86
    .line 87
    .line 88
    move-result-wide v5

    .line 89
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 90
    .line 91
    iget-wide v7, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->accountDSID:J

    .line 92
    .line 93
    iput-wide v5, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->J$0:J

    .line 94
    .line 95
    iput v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->label:I

    .line 96
    .line 97
    invoke-interface {p1, v7, v8, v0}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->getCookieForAccount-4PLdz1A(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-ne p1, v1, :cond_4

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_4
    move-wide v4, v5

    .line 105
    :goto_1
    check-cast p1, Ljava/util/List;

    .line 106
    .line 107
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    :cond_5
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_6

    .line 116
    .line 117
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/Cookie;->getExpirationTimePoint()Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    if-eqz v6, :cond_5

    .line 128
    .line 129
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 130
    .line 131
    .line 132
    move-result-wide v6

    .line 133
    cmp-long v6, v6, v4

    .line 134
    .line 135
    if-gtz v6, :cond_5

    .line 136
    .line 137
    iget-object v6, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 138
    .line 139
    iget-wide v7, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->accountDSID:J

    .line 140
    .line 141
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->makeKey(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->L$0:Ljava/lang/Object;

    .line 146
    .line 147
    iput-wide v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->J$0:J

    .line 148
    .line 149
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$removeExpiredCookies$1;->label:I

    .line 150
    .line 151
    invoke-interface {v6, v7, v8, p1, v0}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->removeCookieForAccount-E0BElUM(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-ne p1, v1, :cond_5

    .line 156
    .line 157
    :goto_3
    return-object v1

    .line 158
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 159
    .line 160
    return-object p0
.end method


# virtual methods
.method public addCookie(Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->label:I

    .line 32
    .line 33
    const/4 v7, 0x3

    .line 34
    const/4 v2, 0x2

    .line 35
    const/4 v3, 0x1

    .line 36
    const/4 v8, 0x0

    .line 37
    if-eqz v1, :cond_4

    .line 38
    .line 39
    if-eq v1, v3, :cond_3

    .line 40
    .line 41
    if-eq v1, v2, :cond_2

    .line 42
    .line 43
    if-ne v1, v7, :cond_1

    .line 44
    .line 45
    iget-object p0, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->L$0:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, LZj/a;

    .line 48
    .line 49
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto :goto_5

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    move-object p1, v0

    .line 55
    goto/16 :goto_7

    .line 56
    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    iget-object p1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->L$0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p1, LZj/a;

    .line 68
    .line 69
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    .line 71
    .line 72
    goto :goto_3

    .line 73
    :catchall_1
    move-exception v0

    .line 74
    move-object p0, v0

    .line 75
    goto :goto_6

    .line 76
    :cond_3
    iget-object p1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->L$1:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p1, LZj/a;

    .line 79
    .line 80
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 83
    .line 84
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    move-object v5, v1

    .line 88
    goto :goto_2

    .line 89
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->mutex:LZj/a;

    .line 93
    .line 94
    iput-object p1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->L$0:Ljava/lang/Object;

    .line 95
    .line 96
    iput-object p2, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->L$1:Ljava/lang/Object;

    .line 97
    .line 98
    iput v3, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->label:I

    .line 99
    .line 100
    invoke-interface {p2, v6}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    if-ne v1, v0, :cond_5

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_5
    move-object v5, p1

    .line 108
    move-object p1, p2

    .line 109
    :goto_2
    :try_start_2
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 110
    .line 111
    move p2, v2

    .line 112
    iget-wide v2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->accountDSID:J

    .line 113
    .line 114
    invoke-direct {p0, v5}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->makeKey(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    iput-object p1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->L$0:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object v8, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->L$1:Ljava/lang/Object;

    .line 121
    .line 122
    iput p2, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->label:I

    .line 123
    .line 124
    invoke-interface/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->addCookieForAccount-v3sQxsQ(JLjava/lang/String;Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    if-ne p2, v0, :cond_6

    .line 129
    .line 130
    goto :goto_4

    .line 131
    :cond_6
    :goto_3
    iput-object p1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->L$0:Ljava/lang/Object;

    .line 132
    .line 133
    iput v7, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookie$1;->label:I

    .line 134
    .line 135
    invoke-direct {p0, v6}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->removeExpiredCookies(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 139
    if-ne p0, v0, :cond_7

    .line 140
    .line 141
    :goto_4
    return-object v0

    .line 142
    :cond_7
    move-object p0, p1

    .line 143
    :goto_5
    :try_start_3
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 144
    .line 145
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 148
    .line 149
    .line 150
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 151
    invoke-interface {p0, v8}, LZj/a;->b(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    return-object p1

    .line 155
    :goto_6
    move-object v9, p1

    .line 156
    move-object p1, p0

    .line 157
    move-object p0, v9

    .line 158
    :goto_7
    invoke-interface {p0, v8}, LZj/a;->b(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    throw p1
.end method

.method public addCookies(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->label:I

    .line 32
    .line 33
    const/4 v7, 0x3

    .line 34
    const/4 v8, 0x2

    .line 35
    const/4 v2, 0x1

    .line 36
    const/4 v9, 0x0

    .line 37
    if-eqz v1, :cond_4

    .line 38
    .line 39
    if-eq v1, v2, :cond_3

    .line 40
    .line 41
    if-eq v1, v8, :cond_2

    .line 42
    .line 43
    if-ne v1, v7, :cond_1

    .line 44
    .line 45
    iget-object p0, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$0:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, LZj/a;

    .line 48
    .line 49
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    .line 51
    .line 52
    goto/16 :goto_5

    .line 53
    .line 54
    :catchall_0
    move-exception v0

    .line 55
    move-object p1, v0

    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 61
    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    iget-object p1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$1:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p1, Ljava/util/Iterator;

    .line 69
    .line 70
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v1, LZj/a;

    .line 73
    .line 74
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 75
    .line 76
    .line 77
    move-object p2, v1

    .line 78
    goto :goto_3

    .line 79
    :catchall_1
    move-exception v0

    .line 80
    move-object p0, v0

    .line 81
    goto/16 :goto_7

    .line 82
    .line 83
    :cond_3
    iget-object p1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$1:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast p1, LZj/a;

    .line 86
    .line 87
    iget-object v1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$0:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v1, Ljava/util/List;

    .line 90
    .line 91
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    move-object p2, p1

    .line 95
    move-object p1, v1

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->mutex:LZj/a;

    .line 101
    .line 102
    iput-object p1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$0:Ljava/lang/Object;

    .line 103
    .line 104
    iput-object p2, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$1:Ljava/lang/Object;

    .line 105
    .line 106
    iput v2, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->label:I

    .line 107
    .line 108
    invoke-interface {p2, v6}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    if-ne v1, v0, :cond_5

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_5
    :goto_2
    :try_start_2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 119
    :cond_6
    :goto_3
    :try_start_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_7

    .line 124
    .line 125
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    move-object v5, v1

    .line 130
    check-cast v5, Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 131
    .line 132
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 133
    .line 134
    iget-wide v2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->accountDSID:J

    .line 135
    .line 136
    invoke-direct {p0, v5}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->makeKey(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    iput-object p2, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$0:Ljava/lang/Object;

    .line 141
    .line 142
    iput-object p1, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$1:Ljava/lang/Object;

    .line 143
    .line 144
    iput v8, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->label:I

    .line 145
    .line 146
    invoke-interface/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->addCookieForAccount-v3sQxsQ(JLjava/lang/String;Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    if-ne v1, v0, :cond_6

    .line 151
    .line 152
    goto :goto_4

    .line 153
    :catchall_2
    move-exception v0

    .line 154
    move-object p0, v0

    .line 155
    move-object v1, p2

    .line 156
    goto :goto_7

    .line 157
    :cond_7
    iput-object p2, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$0:Ljava/lang/Object;

    .line 158
    .line 159
    iput-object v9, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->L$1:Ljava/lang/Object;

    .line 160
    .line 161
    iput v7, v6, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$addCookies$1;->label:I

    .line 162
    .line 163
    invoke-direct {p0, v6}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->removeExpiredCookies(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 167
    if-ne p0, v0, :cond_8

    .line 168
    .line 169
    :goto_4
    return-object v0

    .line 170
    :cond_8
    move-object p0, p2

    .line 171
    :goto_5
    :try_start_4
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 172
    .line 173
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 174
    .line 175
    invoke-virtual {p1, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 176
    .line 177
    .line 178
    move-result-object p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 179
    invoke-interface {p0, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    return-object p1

    .line 183
    :goto_6
    move-object p2, p0

    .line 184
    goto :goto_8

    .line 185
    :goto_7
    move-object p1, p0

    .line 186
    move-object p2, v1

    .line 187
    goto :goto_8

    .line 188
    :catchall_3
    move-exception v0

    .line 189
    move-object p1, v0

    .line 190
    :goto_8
    invoke-interface {p2, v9}, LZj/a;->b(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    throw p1
.end method

.method public clear(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LZj/a;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    goto :goto_4

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p0

    .line 58
    :cond_2
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->L$0:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v2, LZj/a;

    .line 61
    .line 62
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object p1, v2

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->mutex:LZj/a;

    .line 71
    .line 72
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->L$0:Ljava/lang/Object;

    .line 73
    .line 74
    iput v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->label:I

    .line 75
    .line 76
    invoke-interface {p1, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-ne v2, v1, :cond_4

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    :goto_1
    :try_start_1
    iget-object v2, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 84
    .line 85
    iget-wide v6, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->accountDSID:J

    .line 86
    .line 87
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->L$0:Ljava/lang/Object;

    .line 88
    .line 89
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$clear$1;->label:I

    .line 90
    .line 91
    invoke-interface {v2, v6, v7, v0}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->removeAllCookieForAccount-4PLdz1A(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 95
    if-ne p0, v1, :cond_5

    .line 96
    .line 97
    :goto_2
    return-object v1

    .line 98
    :cond_5
    move-object p0, p1

    .line 99
    :goto_3
    :try_start_2
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 100
    .line 101
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 104
    .line 105
    .line 106
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 107
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    return-object p1

    .line 111
    :goto_4
    move-object v8, p1

    .line 112
    move-object p1, p0

    .line 113
    move-object p0, v8

    .line 114
    goto :goto_5

    .line 115
    :catchall_1
    move-exception p0

    .line 116
    :goto_5
    invoke-interface {p1, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    throw p0
.end method

.method public getCookies(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
            ">;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;-><init>(Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v5, :cond_3

    .line 38
    .line 39
    if-eq v2, v4, :cond_2

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->L$1:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 46
    .line 47
    iget-object v0, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->L$0:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, LZj/a;

    .line 50
    .line 51
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    goto :goto_4

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    goto :goto_6

    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->L$0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v2, LZj/a;

    .line 68
    .line 69
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :catchall_1
    move-exception p0

    .line 74
    goto :goto_5

    .line 75
    :cond_3
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->L$0:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, LZj/a;

    .line 78
    .line 79
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->mutex:LZj/a;

    .line 87
    .line 88
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->L$0:Ljava/lang/Object;

    .line 89
    .line 90
    iput v5, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->label:I

    .line 91
    .line 92
    invoke-interface {p1, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    if-ne v2, v1, :cond_5

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_5
    move-object v2, p1

    .line 100
    :goto_1
    :try_start_2
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->L$0:Ljava/lang/Object;

    .line 101
    .line 102
    iput v4, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->label:I

    .line 103
    .line 104
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->removeExpiredCookies(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    if-ne p1, v1, :cond_6

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_6
    :goto_2
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 112
    .line 113
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->storage:Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;

    .line 114
    .line 115
    iget-wide v7, p0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider;->accountDSID:J

    .line 116
    .line 117
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->L$0:Ljava/lang/Object;

    .line 118
    .line 119
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->L$1:Ljava/lang/Object;

    .line 120
    .line 121
    iput v3, v0, Lcom/apple/mediaservices/amskit/accounts/BasicAccountProviderCookieProvider$getCookies$1;->label:I

    .line 122
    .line 123
    invoke-interface {v4, v7, v8, v0}, Lcom/apple/mediaservices/amskit/accounts/IBasicAccountProviderStorage;->getCookieForAccount-4PLdz1A(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 127
    if-ne p0, v1, :cond_7

    .line 128
    .line 129
    :goto_3
    return-object v1

    .line 130
    :cond_7
    move-object v0, p1

    .line 131
    move-object p1, p0

    .line 132
    move-object p0, v0

    .line 133
    move-object v0, v2

    .line 134
    :goto_4
    :try_start_3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 135
    .line 136
    .line 137
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 138
    invoke-interface {v0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    return-object p0

    .line 142
    :goto_5
    move-object v0, v2

    .line 143
    :goto_6
    invoke-interface {v0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    throw p0
.end method
