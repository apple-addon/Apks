.class public final Lb7/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/BrowserMediaProvider;
.implements Lcom/apple/android/music/playback/PlaybackMediaIdHandler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb7/b$a;
    }
.end annotation


# static fields
.field public static final g:Ljava/util/LinkedHashMap;

.field public static final h:Ljava/util/LinkedHashMap;


# instance fields
.field public final a:Lcom/apple/android/music/player/MediaPlaybackService;

.field public final b:Lai/t;

.field public final c:Lai/t;

.field public final d:Lai/t;

.field public final e:Lai/t;

.field public final f:Lb7/H;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lb7/b;->g:Ljava/util/LinkedHashMap;

    .line 7
    .line 8
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lb7/b;->h:Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/player/MediaPlaybackService;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb7/b;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 5
    .line 6
    new-instance v0, Lb7/a;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, v1}, Lb7/a;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lb7/b;->b:Lai/t;

    .line 17
    .line 18
    new-instance v0, LCk/h0;

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    invoke-direct {v0, p0, v1}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lb7/b;->c:Lai/t;

    .line 29
    .line 30
    new-instance v0, LQ9/f;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-direct {v0, p0, v1}, LQ9/f;-><init>(Ljava/lang/Object;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lb7/b;->d:Lai/t;

    .line 41
    .line 42
    new-instance v0, LRb/i;

    .line 43
    .line 44
    const/4 v1, 0x2

    .line 45
    invoke-direct {v0, v1}, LRb/i;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lb7/b;->e:Lai/t;

    .line 53
    .line 54
    new-instance v1, Lb7/H;

    .line 55
    .line 56
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Lw9/a;

    .line 61
    .line 62
    invoke-direct {v1, p1, v0}, Lb7/H;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;Lw9/a;)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lb7/b;->f:Lb7/H;

    .line 66
    .line 67
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lb7/b$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/b$b;

    .line 7
    .line 8
    iget v1, v0, Lb7/b$b;->c:I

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
    iput v1, v0, Lb7/b$b;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/b$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb7/b$b;-><init>(Lb7/b;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lb7/b$b;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lb7/b$b;->c:I

    .line 30
    .line 31
    const/4 v3, 0x5

    .line 32
    const/4 v4, 0x4

    .line 33
    const/4 v5, 0x3

    .line 34
    const/4 v6, 0x1

    .line 35
    const/4 v7, 0x2

    .line 36
    if-eqz v2, :cond_6

    .line 37
    .line 38
    if-eq v2, v6, :cond_5

    .line 39
    .line 40
    if-eq v2, v7, :cond_4

    .line 41
    .line 42
    if-eq v2, v5, :cond_3

    .line 43
    .line 44
    if-eq v2, v4, :cond_2

    .line 45
    .line 46
    if-ne v2, v3, :cond_1

    .line 47
    .line 48
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_6

    .line 52
    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_4

    .line 65
    .line 66
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_3

    .line 70
    .line 71
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    goto/16 :goto_2

    .line 75
    .line 76
    :cond_5
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_6
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 88
    .line 89
    if-eqz p2, :cond_7

    .line 90
    .line 91
    return-object v2

    .line 92
    :cond_7
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    check-cast p2, Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v8

    .line 102
    check-cast v8, Ljava/lang/CharSequence;

    .line 103
    .line 104
    new-instance v9, LGj/n;

    .line 105
    .line 106
    const-string v10, "-"

    .line 107
    .line 108
    invoke-direct {v9, v10}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v9, v7, v8}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    check-cast v8, Ljava/util/Collection;

    .line 116
    .line 117
    const/4 v9, 0x0

    .line 118
    new-array v10, v9, [Ljava/lang/String;

    .line 119
    .line 120
    invoke-interface {v8, v10}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    check-cast v8, [Ljava/lang/String;

    .line 125
    .line 126
    array-length v10, v8

    .line 127
    iget-object v11, p0, Lb7/b;->c:Lai/t;

    .line 128
    .line 129
    if-ne v10, v7, :cond_9

    .line 130
    .line 131
    iget-object v10, p0, Lb7/b;->f:Lb7/H;

    .line 132
    .line 133
    aget-object v8, v8, v9

    .line 134
    .line 135
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    invoke-static {v8}, Lb7/H;->k(Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    if-eqz v8, :cond_9

    .line 143
    .line 144
    invoke-virtual {v11}, Lai/t;->getValue()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    check-cast p0, Lb7/B;

    .line 149
    .line 150
    iput v6, v0, Lb7/b$b;->c:I

    .line 151
    .line 152
    invoke-virtual {p0, p1, v0}, Lb7/B;->q(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    if-ne p2, v1, :cond_8

    .line 157
    .line 158
    goto/16 :goto_5

    .line 159
    .line 160
    :cond_8
    :goto_1
    move-object v2, p2

    .line 161
    check-cast v2, Ljava/util/List;

    .line 162
    .line 163
    goto/16 :goto_7

    .line 164
    .line 165
    :cond_9
    const-string v6, "recently_played"

    .line 166
    .line 167
    invoke-static {p2, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    iget-object v8, p0, Lb7/b;->d:Lai/t;

    .line 172
    .line 173
    if-eqz v6, :cond_b

    .line 174
    .line 175
    invoke-virtual {v8}, Lai/t;->getValue()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    check-cast p0, Lb7/i;

    .line 180
    .line 181
    iput v7, v0, Lb7/b$b;->c:I

    .line 182
    .line 183
    const/4 p2, 0x0

    .line 184
    invoke-virtual {p0, v0, p2, p1}, Lb7/i;->c(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/io/Serializable;

    .line 185
    .line 186
    .line 187
    move-result-object p2

    .line 188
    if-ne p2, v1, :cond_a

    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_a
    :goto_2
    move-object v2, p2

    .line 192
    check-cast v2, Ljava/util/List;

    .line 193
    .line 194
    goto :goto_7

    .line 195
    :cond_b
    const-string v6, "home"

    .line 196
    .line 197
    invoke-static {p2, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    if-eqz v6, :cond_d

    .line 202
    .line 203
    invoke-virtual {v8}, Lai/t;->getValue()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    check-cast p0, Lb7/i;

    .line 208
    .line 209
    iput v5, v0, Lb7/b$b;->c:I

    .line 210
    .line 211
    invoke-virtual {p0, v7, v0, p1}, Lb7/i;->f(ILgi/c;Ljava/util/List;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    if-ne p2, v1, :cond_c

    .line 216
    .line 217
    goto :goto_5

    .line 218
    :cond_c
    :goto_3
    move-object v2, p2

    .line 219
    check-cast v2, Ljava/util/List;

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_d
    const-string v5, "radio"

    .line 223
    .line 224
    invoke-static {p2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_f

    .line 229
    .line 230
    iget-object p0, p0, Lb7/b;->b:Lai/t;

    .line 231
    .line 232
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    check-cast p0, Lb7/Y;

    .line 237
    .line 238
    iput v4, v0, Lb7/b$b;->c:I

    .line 239
    .line 240
    invoke-virtual {p0, v7, v0, p1}, Lb7/Y;->n(ILgi/c;Ljava/util/List;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    if-ne p2, v1, :cond_e

    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_e
    :goto_4
    move-object v2, p2

    .line 248
    check-cast v2, Ljava/util/List;

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_f
    const-string p0, "library"

    .line 252
    .line 253
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result p0

    .line 257
    if-eqz p0, :cond_11

    .line 258
    .line 259
    invoke-virtual {v11}, Lai/t;->getValue()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    check-cast p0, Lb7/B;

    .line 264
    .line 265
    iput v3, v0, Lb7/b$b;->c:I

    .line 266
    .line 267
    invoke-virtual {p0, v7, v0, p1}, Lb7/B;->k(ILgi/c;Ljava/util/List;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    if-ne p2, v1, :cond_10

    .line 272
    .line 273
    :goto_5
    return-object v1

    .line 274
    :cond_10
    :goto_6
    move-object v2, p2

    .line 275
    check-cast v2, Ljava/util/List;

    .line 276
    .line 277
    :cond_11
    :goto_7
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 278
    .line 279
    .line 280
    return-object v2
.end method

.method public final canProvideMediaForParentId(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string p0, "parentId"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    const-string v0, "__AUTO_ROOT__"

    .line 8
    .line 9
    invoke-static {p1, v0, p0}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final createProviderForMediaId(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_5

    .line 9
    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    const-string v2, "/"

    .line 13
    .line 14
    filled-new-array {v2}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x6

    .line 19
    invoke-static {p1, v2, v3}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/util/Collection;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    new-array v3, v2, [Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {p1, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, [Ljava/lang/String;

    .line 33
    .line 34
    array-length v3, p1

    .line 35
    invoke-static {p1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Ljava/util/Collection;

    .line 44
    .line 45
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_c

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    const/4 v3, 0x2

    .line 59
    if-ge p1, v3, :cond_1

    .line 60
    .line 61
    goto/16 :goto_5

    .line 62
    .line 63
    :cond_1
    invoke-static {v0}, Lbi/v;->W(Ljava/util/List;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Ljava/lang/CharSequence;

    .line 72
    .line 73
    new-instance v4, LGj/n;

    .line 74
    .line 75
    const-string v5, "-"

    .line 76
    .line 77
    invoke-direct {v4, v5}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v4, v3, p1}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Ljava/util/Collection;

    .line 85
    .line 86
    new-array v4, v2, [Ljava/lang/String;

    .line 87
    .line 88
    invoke-interface {p1, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    array-length p1, p1

    .line 93
    const/4 v4, 0x1

    .line 94
    if-ne p1, v3, :cond_2

    .line 95
    .line 96
    move v2, v4

    .line 97
    :cond_2
    const-string p1, "offline_content"

    .line 98
    .line 99
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    const-string v6, "library"

    .line 108
    .line 109
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-nez v5, :cond_3

    .line 114
    .line 115
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    const-string v6, "home"

    .line 120
    .line 121
    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v5

    .line 125
    const-string v7, "recently_played"

    .line 126
    .line 127
    if-eqz v5, :cond_4

    .line 128
    .line 129
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v7, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_4

    .line 138
    .line 139
    if-eqz v2, :cond_4

    .line 140
    .line 141
    :cond_3
    move-object v10, p2

    .line 142
    goto/16 :goto_4

    .line 143
    .line 144
    :cond_4
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    const-string v2, "radio"

    .line 149
    .line 150
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-eqz p1, :cond_5

    .line 155
    .line 156
    iget-object p0, p0, Lb7/b;->b:Lai/t;

    .line 157
    .line 158
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    check-cast p0, Lb7/Y;

    .line 163
    .line 164
    invoke-static {v4, v0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    check-cast p1, Ljava/lang/String;

    .line 169
    .line 170
    invoke-static {v0}, Lb7/b$a;->a(Ljava/util/ArrayList;)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {p0, p1, v0, p2}, Lb7/Y;->c(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    return-object p0

    .line 179
    :cond_5
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {v6, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    if-nez p1, :cond_6

    .line 188
    .line 189
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-virtual {v7, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    if-eqz p1, :cond_c

    .line 198
    .line 199
    :cond_6
    iget-object p0, p0, Lb7/b;->d:Lai/t;

    .line 200
    .line 201
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    move-object v5, p0

    .line 206
    check-cast v5, Lb7/i;

    .line 207
    .line 208
    invoke-static {v4, v0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    move-object v6, p0

    .line 213
    check-cast v6, Ljava/lang/String;

    .line 214
    .line 215
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 216
    .line 217
    .line 218
    move-result p0

    .line 219
    if-ge p0, v3, :cond_8

    .line 220
    .line 221
    :cond_7
    :goto_0
    move-object v7, v1

    .line 222
    goto :goto_1

    .line 223
    :cond_8
    sget-object p0, Lb7/b;->g:Ljava/util/LinkedHashMap;

    .line 224
    .line 225
    if-eqz p0, :cond_7

    .line 226
    .line 227
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    if-eqz p1, :cond_9

    .line 232
    .line 233
    goto :goto_0

    .line 234
    :cond_9
    invoke-static {v3, v0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    check-cast p1, Ljava/lang/String;

    .line 239
    .line 240
    if-eqz p1, :cond_7

    .line 241
    .line 242
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    check-cast p0, Ljava/lang/String;

    .line 247
    .line 248
    if-eqz p0, :cond_7

    .line 249
    .line 250
    move-object v7, p0

    .line 251
    :goto_1
    invoke-static {v0}, Lb7/b$a;->a(Ljava/util/ArrayList;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 256
    .line 257
    .line 258
    move-result p0

    .line 259
    if-ge p0, v3, :cond_b

    .line 260
    .line 261
    :cond_a
    :goto_2
    move-object v10, p2

    .line 262
    move-object v9, v1

    .line 263
    goto :goto_3

    .line 264
    :cond_b
    sget-object p0, Lb7/b;->h:Ljava/util/LinkedHashMap;

    .line 265
    .line 266
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 267
    .line 268
    .line 269
    move-result p1

    .line 270
    if-nez p1, :cond_a

    .line 271
    .line 272
    invoke-static {v4, v0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    check-cast p1, Ljava/lang/String;

    .line 277
    .line 278
    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    move-object v1, p0

    .line 283
    check-cast v1, Ljava/lang/String;

    .line 284
    .line 285
    goto :goto_2

    .line 286
    :goto_3
    invoke-virtual/range {v5 .. v10}, Lb7/i;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    return-object p0

    .line 291
    :goto_4
    iget-object p0, p0, Lb7/b;->c:Lai/t;

    .line 292
    .line 293
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p0

    .line 297
    check-cast p0, Lb7/B;

    .line 298
    .line 299
    invoke-static {v4, v0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p2

    .line 303
    check-cast p2, Ljava/lang/String;

    .line 304
    .line 305
    invoke-static {v0}, Lb7/b$a;->a(Ljava/util/ArrayList;)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-virtual {p0, p2, v0, p1, v10}, Lb7/B;->e(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/io/Serializable;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    return-object p0

    .line 314
    :cond_c
    :goto_5
    return-object v1
.end method

.method public final provideMediaForParentId(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string v0, "/"

    .line 11
    .line 12
    filled-new-array {v0}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x6

    .line 17
    invoke-static {p1, v0, v1}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/4 v0, 0x1

    .line 26
    if-ne p1, v0, :cond_5

    .line 27
    .line 28
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    new-instance p1, Ljava/util/ArrayList;

    .line 32
    .line 33
    const/4 p2, 0x3

    .line 34
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 35
    .line 36
    .line 37
    sget-object p2, LQb/a;->a:LQb/a;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {}, LQb/a;->h()Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    iget-object v0, p0, Lb7/b;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 47
    .line 48
    if-eqz p2, :cond_1

    .line 49
    .line 50
    const p2, 0x7f140627

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    iget-object p2, p0, Lb7/b;->f:Lb7/H;

    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    const-string v4, "home"

    .line 64
    .line 65
    const/4 v6, 0x1

    .line 66
    const/4 v7, 0x1

    .line 67
    const v8, 0x7f080377

    .line 68
    .line 69
    .line 70
    const/4 v9, 0x0

    .line 71
    invoke-static/range {v2 .. v9}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    :cond_1
    invoke-static {}, LA/b;->g()Z

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    if-nez p2, :cond_2

    .line 83
    .line 84
    invoke-static {}, LQb/a;->k()Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-eqz p2, :cond_3

    .line 89
    .line 90
    :cond_2
    const p2, 0x7f14084d

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    iget-object p2, p0, Lb7/b;->f:Lb7/H;

    .line 98
    .line 99
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    const/4 v2, 0x0

    .line 103
    const-string v4, "radio"

    .line 104
    .line 105
    const/4 v6, 0x2

    .line 106
    const/4 v7, 0x1

    .line 107
    const v8, 0x7f08074e

    .line 108
    .line 109
    .line 110
    const/4 v9, 0x0

    .line 111
    invoke-static/range {v2 .. v9}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    :cond_3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    if-eqz p2, :cond_4

    .line 123
    .line 124
    const p2, 0x7f14092e

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    iget-object p0, p0, Lb7/b;->f:Lb7/H;

    .line 132
    .line 133
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    const/4 v2, 0x0

    .line 137
    const-string v4, "library"

    .line 138
    .line 139
    const/4 v6, 0x1

    .line 140
    const/4 v7, 0x1

    .line 141
    const v8, 0x7f08074d

    .line 142
    .line 143
    .line 144
    const/4 v9, 0x0

    .line 145
    invoke-static/range {v2 .. v9}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    :cond_4
    return-object p1

    .line 153
    :cond_5
    invoke-virtual {p0, v3, p2}, Lb7/b;->a(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    return-object p0
.end method

.method public final supportsMediaId(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string p0, "mediaId"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    const-string v0, "__AUTO_ROOT__"

    .line 8
    .line 9
    invoke-static {p1, v0, p0}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
