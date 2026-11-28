.class public final Lzb/i;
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
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.requests.LookupPlaybackItemsRequestKt$lookupPlaybackItems$2"
    f = "LookupPlaybackItemsRequest.kt"
    l = {
        0x45
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lzb/i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lzb/i;->b:Ljava/util/List;

    .line 2
    .line 3
    iput-boolean p2, p0, Lzb/i;->c:Z

    .line 4
    .line 5
    iput-object p3, p0, Lzb/i;->d:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lzb/i;->e:Ljava/lang/String;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lzb/i;

    .line 2
    .line 3
    iget-object v3, p0, Lzb/i;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v4, p0, Lzb/i;->e:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lzb/i;->b:Ljava/util/List;

    .line 8
    .line 9
    iget-boolean v2, p0, Lzb/i;->c:Z

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lzb/i;-><init>(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lzb/i;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lzb/i;

    .line 8
    .line 9
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lzb/i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lzb/i;->a:I

    .line 5
    .line 6
    if-eqz v2, :cond_1

    .line 7
    .line 8
    if-ne v2, v0, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto/16 :goto_4

    .line 14
    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lzb/i;->b:Ljava/util/List;

    .line 27
    .line 28
    move-object v2, p1

    .line 29
    check-cast v2, Ljava/lang/Iterable;

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    const-string v3, ","

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    const/16 v7, 0x3e

    .line 37
    .line 38
    invoke-static/range {v2 .. v7}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-boolean v2, p0, Lzb/i;->c:Z

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    const-string v3, "storeplatform-lookup-url"

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const-string v3, "storeplatform-lookup-url-unpersonalized"

    .line 50
    .line 51
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    const/16 v6, 0x3e8

    .line 56
    .line 57
    int-to-long v6, v6

    .line 58
    div-long/2addr v4, v6

    .line 59
    iget-object v6, p0, Lzb/i;->d:Ljava/lang/String;

    .line 60
    .line 61
    const-string v7, "caller"

    .line 62
    .line 63
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v8, "itemIds"

    .line 67
    .line 68
    invoke-static {p1, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    iget-object v8, p0, Lzb/i;->e:Ljava/lang/String;

    .line 72
    .line 73
    const-string v9, "lookupType"

    .line 74
    .line 75
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    invoke-virtual {v9}, Llb/b;->k()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    new-instance v10, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v10, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v10, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    invoke-static {v9}, Lzb/j;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    new-instance v10, Ltb/c$a;

    .line 115
    .line 116
    invoke-direct {v10}, Ltb/c$a;-><init>()V

    .line 117
    .line 118
    .line 119
    sget-object v11, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 120
    .line 121
    invoke-virtual {v10, v11}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 122
    .line 123
    .line 124
    iput-object v3, v10, Ltb/c$a;->a:Ljava/lang/String;

    .line 125
    .line 126
    const-string v3, "id"

    .line 127
    .line 128
    invoke-virtual {v10, v3, p1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const-string p1, "p"

    .line 132
    .line 133
    invoke-virtual {v10, p1, v8}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v10, v7, v6}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    const-string p1, "version"

    .line 140
    .line 141
    const-string v3, "2"

    .line 142
    .line 143
    invoke-virtual {v10, p1, v3}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    xor-int/lit8 p1, v2, 0x1

    .line 147
    .line 148
    iget-object v3, v10, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 149
    .line 150
    invoke-virtual {v3, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->includeDefaultCookies(Z)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 151
    .line 152
    .line 153
    const/4 p1, 0x0

    .line 154
    if-eqz v2, :cond_3

    .line 155
    .line 156
    move-object v4, p1

    .line 157
    goto :goto_1

    .line 158
    :cond_3
    const-string v6, "X-JS-TIMESTAMP="

    .line 159
    .line 160
    invoke-static {v4, v5, v6}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    :goto_1
    if-eqz v4, :cond_5

    .line 165
    .line 166
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    if-lez v5, :cond_4

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_4
    move-object v4, p1

    .line 174
    :goto_2
    if-eqz v4, :cond_5

    .line 175
    .line 176
    invoke-virtual {v3, v4}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setPerRequestCookie(Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 177
    .line 178
    .line 179
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 180
    .line 181
    :cond_5
    if-eqz v2, :cond_6

    .line 182
    .line 183
    move-object v2, p1

    .line 184
    goto :goto_3

    .line 185
    :cond_6
    const-string v2, "X-JS-SP-TOKEN="

    .line 186
    .line 187
    invoke-static {v2, v9}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    :goto_3
    if-eqz v2, :cond_8

    .line 192
    .line 193
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 194
    .line 195
    .line 196
    move-result v4

    .line 197
    if-lez v4, :cond_7

    .line 198
    .line 199
    move-object p1, v2

    .line 200
    :cond_7
    if-eqz p1, :cond_8

    .line 201
    .line 202
    invoke-virtual {v3, p1}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setPerRequestCookie(Ljava/lang/String;)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 203
    .line 204
    .line 205
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 206
    .line 207
    :cond_8
    const/4 p1, 0x0

    .line 208
    iput-boolean p1, v10, Ltb/c$a;->d:Z

    .line 209
    .line 210
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->streamMode()Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v10}, Ltb/c$a;->a()Ltb/b;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    iput v0, p0, Lzb/i;->a:I

    .line 218
    .line 219
    invoke-static {p1, p0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    if-ne p1, v1, :cond_9

    .line 224
    .line 225
    return-object v1

    .line 226
    :cond_9
    :goto_4
    check-cast p1, Ltb/f;

    .line 227
    .line 228
    invoke-static {p1}, LH1/n;->i(Ltb/f;)V

    .line 229
    .line 230
    .line 231
    iget-object p0, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 232
    .line 233
    return-object p0
.end method
