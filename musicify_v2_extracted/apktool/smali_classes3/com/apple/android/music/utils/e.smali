.class public final Lcom/apple/android/music/utils/e;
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
        "Lai/q<",
        "+",
        "Lkotlin/Unit;",
        ">;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.utils.AppIntegrityManager$requestIntegrityToken$2"
    f = "AppIntegrityManager.kt"
    l = {
        0x2a,
        0x2d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/utils/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/e;->c:Lkotlin/jvm/internal/F;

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
    new-instance v0, Lcom/apple/android/music/utils/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/utils/e;->c:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/utils/e;-><init>(Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/utils/e;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/utils/e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/utils/e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/utils/e;->a:I

    .line 5
    .line 6
    const/4 v3, 0x2

    .line 7
    if-eqz v2, :cond_2

    .line 8
    .line 9
    if-eq v2, v0, :cond_1

    .line 10
    .line 11
    if-ne v2, v3, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/utils/e;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, Lkotlin/jvm/internal/F;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    .line 19
    .line 20
    goto/16 :goto_3

    .line 21
    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/utils/e;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Lkotlin/jvm/internal/F;

    .line 33
    .line 34
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 35
    .line 36
    .line 37
    move-object v6, v0

    .line 38
    move-object v0, p1

    .line 39
    move-object p1, v6

    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/apple/android/music/utils/e;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p1, LNj/G;

    .line 48
    .line 49
    iget-object p1, p0, Lcom/apple/android/music/utils/e;->c:Lkotlin/jvm/internal/F;

    .line 50
    .line 51
    :try_start_2
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 52
    .line 53
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const-class v4, LMf/e;

    .line 58
    .line 59
    monitor-enter v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 60
    :try_start_3
    sget-object v5, LMf/e;->b:LMf/c;

    .line 61
    .line 62
    if-nez v5, :cond_4

    .line 63
    .line 64
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    if-eqz v5, :cond_3

    .line 69
    .line 70
    move-object v2, v5

    .line 71
    :cond_3
    new-instance v5, LMf/c;

    .line 72
    .line 73
    invoke-direct {v5, v2}, LMf/c;-><init>(Landroid/content/Context;)V

    .line 74
    .line 75
    .line 76
    sput-object v5, LMf/e;->b:LMf/c;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catchall_0
    move-exception p0

    .line 80
    goto/16 :goto_4

    .line 81
    .line 82
    :cond_4
    :goto_0
    sget-object v2, LMf/e;->b:LMf/c;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 83
    .line 84
    :try_start_4
    monitor-exit v4

    .line 85
    iget-object v2, v2, LMf/c;->a:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v2, LRf/p;

    .line 88
    .line 89
    invoke-virtual {v2}, LRf/p;->o()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, LMf/b;

    .line 94
    .line 95
    const-string v4, "createStandard(...)"

    .line 96
    .line 97
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    int-to-byte v4, v3

    .line 101
    sget-object v5, Lcom/apple/android/music/utils/G;->a:Ljava/lang/String;

    .line 102
    .line 103
    or-int/2addr v4, v0

    .line 104
    int-to-byte v4, v4

    .line 105
    const/4 v5, 0x3

    .line 106
    if-eq v4, v5, :cond_7

    .line 107
    .line 108
    new-instance p0, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    and-int/lit8 p1, v4, 0x1

    .line 114
    .line 115
    if-nez p1, :cond_5

    .line 116
    .line 117
    const-string p1, " cloudProjectNumber"

    .line 118
    .line 119
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    :cond_5
    and-int/lit8 p1, v4, 0x2

    .line 123
    .line 124
    if-nez p1, :cond_6

    .line 125
    .line 126
    const-string p1, " webViewRequestMode"

    .line 127
    .line 128
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 132
    .line 133
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    const-string v0, "Missing required properties:"

    .line 138
    .line 139
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p1

    .line 147
    :cond_7
    new-instance v4, LMf/u;

    .line 148
    .line 149
    invoke-direct {v4}, LMf/u;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-interface {v2, v4}, LMf/b;->a(LMf/u;)LVe/k;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    const-string v4, "prepareIntegrityToken(...)"

    .line 157
    .line 158
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iput-object p1, p0, Lcom/apple/android/music/utils/e;->b:Ljava/lang/Object;

    .line 162
    .line 163
    iput v0, p0, Lcom/apple/android/music/utils/e;->a:I

    .line 164
    .line 165
    invoke-static {v2, p0}, LJi/e;->e(LVe/k;Lgi/c;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    if-ne v0, v1, :cond_8

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_8
    :goto_1
    check-cast v0, LMf/b$c;

    .line 173
    .line 174
    sget v2, LRf/m;->c:I

    .line 175
    .line 176
    sget-object v2, LRf/o;->g:LRf/o;

    .line 177
    .line 178
    if-eqz v2, :cond_a

    .line 179
    .line 180
    new-instance v4, LMf/v;

    .line 181
    .line 182
    invoke-direct {v4, v2}, LMf/v;-><init>(LRf/o;)V

    .line 183
    .line 184
    .line 185
    invoke-interface {v0, v4}, LMf/b$c;->a(LMf/v;)LVe/F;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    const-string v2, "request(...)"

    .line 190
    .line 191
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    iput-object p1, p0, Lcom/apple/android/music/utils/e;->b:Ljava/lang/Object;

    .line 195
    .line 196
    iput v3, p0, Lcom/apple/android/music/utils/e;->a:I

    .line 197
    .line 198
    invoke-static {v0, p0}, LJi/e;->e(LVe/k;Lgi/c;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    if-ne p0, v1, :cond_9

    .line 203
    .line 204
    :goto_2
    return-object v1

    .line 205
    :cond_9
    move-object v6, p1

    .line 206
    move-object p1, p0

    .line 207
    move-object p0, v6

    .line 208
    :goto_3
    check-cast p1, LMf/b$b;

    .line 209
    .line 210
    invoke-virtual {p1}, LMf/b$b;->a()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 215
    .line 216
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_a
    new-instance p0, Ljava/lang/NullPointerException;

    .line 220
    .line 221
    const-string p1, "Null verdictOptOut"

    .line 222
    .line 223
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 227
    :goto_4
    :try_start_5
    monitor-exit v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 228
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 229
    :catchall_1
    move-exception p0

    .line 230
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    :goto_5
    invoke-static {p0}, Lai/q;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    if-eqz p1, :cond_c

    .line 239
    .line 240
    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    .line 241
    .line 242
    if-nez v0, :cond_b

    .line 243
    .line 244
    goto :goto_6

    .line 245
    :cond_b
    throw p1

    .line 246
    :cond_c
    :goto_6
    new-instance p1, Lai/q;

    .line 247
    .line 248
    invoke-direct {p1, p0}, Lai/q;-><init>(Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    return-object p1
.end method
