.class public final LSb/i5$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/i5;->j()V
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$refreshEntityAndUpdateState$1"
    f = "TrackActionButtonStateHolder.kt"
    l = {
        0x193,
        0x198
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic e:LSb/i5;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;LSb/i5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "LSb/i5;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LSb/i5$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LSb/i5$b;->b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 2
    .line 3
    iput-object p2, p0, LSb/i5$b;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LSb/i5$b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    iput-object p4, p0, LSb/i5$b;->e:LSb/i5;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, LSb/i5$b;

    .line 2
    .line 3
    iget-object v3, p0, LSb/i5$b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget-object v4, p0, LSb/i5$b;->e:LSb/i5;

    .line 6
    .line 7
    iget-object v1, p0, LSb/i5$b;->b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 8
    .line 9
    iget-object v2, p0, LSb/i5$b;->c:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LSb/i5$b;-><init>(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;LSb/i5;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, LSb/i5$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LSb/i5$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LSb/i5$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LSb/i5$b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_2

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
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput v3, p0, LSb/i5$b;->a:I

    .line 33
    .line 34
    const-wide/16 v4, 0x96

    .line 35
    .line 36
    invoke-static {v4, v5, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_3

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_3
    :goto_0
    :try_start_1
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v1, p0, LSb/i5$b;->b:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 50
    .line 51
    invoke-interface {p1, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    new-instance v1, LSb/i5$b$a;

    .line 56
    .line 57
    invoke-direct {v1, p1}, LSb/i5$b$a;-><init>(LQj/g;)V

    .line 58
    .line 59
    .line 60
    iput v2, p0, LSb/i5$b;->a:I

    .line 61
    .line 62
    invoke-static {v1, p0}, Lcom/apple/android/music/library3/Q0;->x(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    if-ne p1, v0, :cond_4

    .line 67
    .line 68
    :goto_1
    return-object v0

    .line 69
    :cond_4
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    if-eqz p1, :cond_5

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_5

    .line 79
    .line 80
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_5
    move-object p1, v0

    .line 88
    :goto_3
    if-nez p1, :cond_6

    .line 89
    .line 90
    iget-object p0, p0, LSb/i5$b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_6
    iget-object v1, p0, LSb/i5$b;->e:LSb/i5;

    .line 99
    .line 100
    sget-object v2, LSb/i5;->o:Ljava/util/Set;

    .line 101
    .line 102
    invoke-virtual {v1}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    if-eqz v1, :cond_7

    .line 107
    .line 108
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    :cond_7
    iget-object v1, p0, LSb/i5$b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 113
    .line 114
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-nez v0, :cond_9

    .line 123
    .line 124
    iget-object v0, p0, LSb/i5$b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 125
    .line 126
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    iget-object p0, p0, LSb/i5$b;->e:LSb/i5;

    .line 130
    .line 131
    invoke-virtual {p0}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-eqz p0, :cond_8

    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0

    .line 146
    :cond_9
    iget-object v0, p0, LSb/i5$b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 147
    .line 148
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    iget-object v2, p0, LSb/i5$b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 157
    .line 158
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 165
    .line 166
    .line 167
    if-eqz v1, :cond_a

    .line 168
    .line 169
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 170
    .line 171
    .line 172
    :cond_a
    if-eqz v1, :cond_b

    .line 173
    .line 174
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 175
    .line 176
    .line 177
    :cond_b
    if-eqz v1, :cond_c

    .line 178
    .line 179
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getActionButtonState()I

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    new-instance v2, Ljava/lang/Integer;

    .line 184
    .line 185
    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 186
    .line 187
    .line 188
    :cond_c
    if-eqz v0, :cond_d

    .line 189
    .line 190
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 191
    .line 192
    .line 193
    :cond_d
    if-eqz v0, :cond_e

    .line 194
    .line 195
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->isDownloaded()Z

    .line 196
    .line 197
    .line 198
    :cond_e
    iget-object v0, p0, LSb/i5$b;->e:LSb/i5;

    .line 199
    .line 200
    iget-object v0, v0, LSb/i5;->e:Lz0/C0;

    .line 201
    .line 202
    invoke-virtual {v0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    if-eqz v0, :cond_f

    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 212
    .line 213
    .line 214
    move-result-wide v0

    .line 215
    goto :goto_4

    .line 216
    :cond_f
    const-wide/16 v0, 0x0

    .line 217
    .line 218
    :goto_4
    iget-object v2, p0, LSb/i5$b;->e:LSb/i5;

    .line 219
    .line 220
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    iget-object v2, v2, LSb/i5;->d:Lz0/C0;

    .line 225
    .line 226
    invoke-virtual {v2, v4}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    iget-object v2, p0, LSb/i5$b;->e:LSb/i5;

    .line 230
    .line 231
    iput-wide v0, v2, LSb/i5;->h:J

    .line 232
    .line 233
    iget-object v0, p0, LSb/i5$b;->e:LSb/i5;

    .line 234
    .line 235
    invoke-virtual {v0, p1}, LSb/i5;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 236
    .line 237
    .line 238
    iget-object v0, p0, LSb/i5$b;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 239
    .line 240
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    iget-object v0, p0, LSb/i5$b;->e:LSb/i5;

    .line 244
    .line 245
    iget-object v0, v0, LSb/i5;->a:Lz0/A0;

    .line 246
    .line 247
    invoke-virtual {v0}, Lz0/q1;->p()I

    .line 248
    .line 249
    .line 250
    iget-object v0, p0, LSb/i5$b;->e:LSb/i5;

    .line 251
    .line 252
    iget-boolean v0, v0, LSb/i5;->n:Z

    .line 253
    .line 254
    if-eqz v0, :cond_10

    .line 255
    .line 256
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    if-eqz p1, :cond_10

    .line 261
    .line 262
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getInMyLibrary()Z

    .line 263
    .line 264
    .line 265
    move-result p1

    .line 266
    if-ne p1, v3, :cond_10

    .line 267
    .line 268
    iget-object p0, p0, LSb/i5$b;->e:LSb/i5;

    .line 269
    .line 270
    const/4 p1, 0x0

    .line 271
    invoke-virtual {p0, p1}, LSb/i5;->n(Z)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 272
    .line 273
    .line 274
    goto :goto_5

    .line 275
    :catch_0
    move-exception p0

    .line 276
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    :cond_10
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 280
    .line 281
    return-object p0

    .line 282
    :catch_1
    move-exception p0

    .line 283
    throw p0
.end method
