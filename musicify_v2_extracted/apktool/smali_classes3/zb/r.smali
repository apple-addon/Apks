.class public final Lzb/r;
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
        "Lcom/apple/android/music/storeapi/model/responses/UserToken;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.requests.UserTokenRequestKt$getUserToken$2"
    f = "UserTokenRequest.kt"
    l = {
        0x1d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/storeapi/model/responses/UserToken$Companion;

.field public b:I

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lzb/r;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lzb/r;->c:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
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
    new-instance v0, Lzb/r;

    .line 2
    .line 3
    iget-object p0, p0, Lzb/r;->c:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lzb/r;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lzb/r;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lzb/r;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lzb/r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lzb/r;->b:I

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
    iget-object p0, p0, Lzb/r;->a:Lcom/apple/android/music/storeapi/model/responses/UserToken$Companion;

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/UserToken;->Companion:Lcom/apple/android/music/storeapi/model/responses/UserToken$Companion;

    .line 29
    .line 30
    new-instance v1, Ltb/c$a;

    .line 31
    .line 32
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 33
    .line 34
    .line 35
    sget-object v3, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 36
    .line 37
    invoke-virtual {v1, v3}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 38
    .line 39
    .line 40
    const-string v3, "createMusicToken"

    .line 41
    .line 42
    iput-object v3, v1, Ltb/c$a;->a:Ljava/lang/String;

    .line 43
    .line 44
    const-string v3, "Content-Type"

    .line 45
    .line 46
    const-string v4, "application/json; charset=UTF-8"

    .line 47
    .line 48
    invoke-virtual {v1, v3, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3}, Llb/a;->a()LCk/b0;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    iget-object v3, v3, LCk/b0;->a:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v3, Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    const-string v4, "getPackageName(...)"

    .line 68
    .line 69
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v4, "X-Apple-Requesting-Bundle-Id"

    .line 73
    .line 74
    invoke-virtual {v1, v4, v3}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 78
    .line 79
    .line 80
    invoke-static {}, Llb/a;->j()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    const-string v4, "X-Apple-Requesting-Bundle-Version"

    .line 85
    .line 86
    invoke-virtual {v1, v4, v3}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 90
    .line 91
    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-virtual {v4}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-virtual {v4}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    const-string v5, "guid"

    .line 107
    .line 108
    invoke-interface {v3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    iget-object v4, p0, Lzb/r;->c:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    if-nez v5, :cond_2

    .line 118
    .line 119
    const-string v4, "eyJraWQiOiIxMzIyMjIyMjI5IiwiYWxnIjoiRVMyNTYifQ.eyJpc3MiOiIxMjIyMjIyMjI5IiwiZXhwIjoxNTIxNDA5ODk5LCJpYXQiOjE1MDU4NTc4OTl9.ryCX_aZeHEC216zSDnJ-WKmQ_D-uZzLFfyrw-X18f0xS7ki_yJVegQE9QDmEBQyj4zbWcbDYTe5-jdwJUfX4FA"

    .line 120
    .line 121
    :cond_2
    const-string v5, "assertion"

    .line 122
    .line 123
    invoke-interface {v3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 127
    .line 128
    .line 129
    move-result-wide v4

    .line 130
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    const-string v5, "tcc-acceptance-date"

    .line 135
    .line 136
    invoke-interface {v3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    new-instance v4, Lcom/google/gson/Gson;

    .line 140
    .line 141
    invoke-direct {v4}, Lcom/google/gson/Gson;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4, v3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    const-string v4, "toJson(...)"

    .line 149
    .line 150
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    sget-object v4, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 154
    .line 155
    const-string v5, "getBytes(...)"

    .line 156
    .line 157
    invoke-static {v3, v4, v5, v1}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    iput-object p1, p0, Lzb/r;->a:Lcom/apple/android/music/storeapi/model/responses/UserToken$Companion;

    .line 162
    .line 163
    iput v2, p0, Lzb/r;->b:I

    .line 164
    .line 165
    invoke-static {v1, p0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    if-ne p0, v0, :cond_3

    .line 170
    .line 171
    return-object v0

    .line 172
    :cond_3
    move-object v6, p1

    .line 173
    move-object p1, p0

    .line 174
    move-object p0, v6

    .line 175
    :goto_0
    check-cast p1, Ltb/f;

    .line 176
    .line 177
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/responses/UserToken$Companion;->toUserToken(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/UserToken;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0
.end method
