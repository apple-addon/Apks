.class public final Lq9/l;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lq9/l;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lq9/l;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public static f(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lr9/b;
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v1, v0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-static {v1, v0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-static {v1, v0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Error;->getTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-static {v1, v0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 64
    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Error;->getMeta()Lcom/apple/android/music/mediaapi/models/ErrorMeta;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/ErrorMeta;->getReason()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/4 v2, 0x0

    .line 81
    if-eqz v0, :cond_4

    .line 82
    .line 83
    invoke-static {v1, v0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 88
    .line 89
    if-eqz v0, :cond_4

    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    goto :goto_0

    .line 96
    :cond_4
    move-object v0, v2

    .line 97
    :goto_0
    if-nez v0, :cond_5

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    const/16 v4, 0x190

    .line 105
    .line 106
    if-ne v3, v4, :cond_7

    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_6

    .line 113
    .line 114
    invoke-static {v1, v0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 119
    .line 120
    if-eqz v0, :cond_6

    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    goto :goto_1

    .line 127
    :cond_6
    move-object v0, v2

    .line 128
    :goto_1
    const-string v3, "40017"

    .line 129
    .line 130
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_d

    .line 135
    .line 136
    const-string v0, "CAN_JOIN_COLLABORATION_INVITE_EXPIRED"

    .line 137
    .line 138
    :goto_2
    move-object v6, v0

    .line 139
    goto :goto_7

    .line 140
    :cond_7
    :goto_3
    if-nez v0, :cond_8

    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    const/16 v3, 0x199

    .line 148
    .line 149
    if-ne v0, v3, :cond_d

    .line 150
    .line 151
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_9

    .line 156
    .line 157
    invoke-static {v1, v0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 162
    .line 163
    if-eqz v0, :cond_9

    .line 164
    .line 165
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/Error;->getMeta()Lcom/apple/android/music/mediaapi/models/ErrorMeta;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    if-eqz v0, :cond_9

    .line 170
    .line 171
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/ErrorMeta;->getReason()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    goto :goto_4

    .line 176
    :cond_9
    move-object v0, v2

    .line 177
    :goto_4
    if-eqz v0, :cond_b

    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 180
    .line 181
    .line 182
    move-result v3

    .line 183
    if-nez v3, :cond_a

    .line 184
    .line 185
    goto :goto_5

    .line 186
    :cond_a
    const-string v3, "max-collaborators-reached"

    .line 187
    .line 188
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-eqz v3, :cond_b

    .line 193
    .line 194
    const-string v0, "COLLABORATION_MAX_ACTIVE_COLLABORATORS"

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_b
    :goto_5
    if-eqz v0, :cond_d

    .line 198
    .line 199
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    if-nez v3, :cond_c

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_c
    const-string v3, "max-pending-collaborators-reached"

    .line 207
    .line 208
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_d

    .line 213
    .line 214
    const-string v0, "COLLABORATION_MAX_PENDING_REQUEST"

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_d
    :goto_6
    const-string v0, "CAN_JOIN_COLLABORATION_ERROR"

    .line 218
    .line 219
    goto :goto_2

    .line 220
    :goto_7
    new-instance v0, Lr9/b;

    .line 221
    .line 222
    new-instance v3, Lcom/apple/android/music/mediaapi/models/Error;

    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    if-eqz v4, :cond_e

    .line 229
    .line 230
    invoke-static {v1, v4}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v4

    .line 234
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Error;

    .line 235
    .line 236
    if-eqz v4, :cond_e

    .line 237
    .line 238
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    move-object v5, v4

    .line 243
    goto :goto_8

    .line 244
    :cond_e
    move-object v5, v2

    .line 245
    :goto_8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    if-eqz v4, :cond_f

    .line 250
    .line 251
    invoke-static {v1, v4}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v4

    .line 255
    check-cast v4, Lcom/apple/android/music/mediaapi/models/Error;

    .line 256
    .line 257
    if-eqz v4, :cond_f

    .line 258
    .line 259
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Error;->getTitle()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    move-object v7, v4

    .line 264
    goto :goto_9

    .line 265
    :cond_f
    move-object v7, v2

    .line 266
    :goto_9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    if-eqz p0, :cond_10

    .line 271
    .line 272
    invoke-static {v1, p0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 277
    .line 278
    if-eqz p0, :cond_10

    .line 279
    .line 280
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Error;->getDetail()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object p0

    .line 284
    move-object v8, p0

    .line 285
    goto :goto_a

    .line 286
    :cond_10
    move-object v8, v2

    .line 287
    :goto_a
    const/4 v4, 0x0

    .line 288
    const/4 v9, 0x0

    .line 289
    const/16 v10, 0x21

    .line 290
    .line 291
    const/4 v11, 0x0

    .line 292
    invoke-direct/range {v3 .. v11}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 293
    .line 294
    .line 295
    const/4 p0, 0x6

    .line 296
    invoke-direct {v0, v3, v2, v2, p0}, Lr9/b;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Boolean;Lx6/b;I)V

    .line 297
    .line 298
    .line 299
    return-object v0
.end method


# virtual methods
.method public final a(J[Lkotlin/Pair;Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string v0, " : approveCollaboration: MediaLibrary is null"

    .line 2
    .line 3
    instance-of v1, p4, Lq9/b;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, p4

    .line 8
    check-cast v1, Lq9/b;

    .line 9
    .line 10
    iget v2, v1, Lq9/b;->d:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lq9/b;->d:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lq9/b;

    .line 23
    .line 24
    invoke-direct {v1, p0, p4}, Lq9/b;-><init>(Lq9/l;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p4, v1, Lq9/b;->b:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Lq9/b;->d:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v1, Lq9/b;->a:Lq9/l;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p3}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p4

    .line 59
    const-string v3, "toString(...)"

    .line 60
    .line 61
    invoke-static {p4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    array-length p4, p3

    .line 65
    if-eqz p4, :cond_a

    .line 66
    .line 67
    sget-object p4, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 68
    .line 69
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 70
    .line 71
    new-instance v5, LM6/d;

    .line 72
    .line 73
    invoke-direct {v5, p4, v3, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 74
    .line 75
    .line 76
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-eqz p1, :cond_9

    .line 81
    .line 82
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 83
    .line 84
    invoke-virtual {p1, v5, p3}, Lcom/apple/android/medialibrary/library/a;->U(LM6/d;[Lkotlin/Pair;)Lzh/m;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p0, v1, Lq9/b;->a:Lq9/l;

    .line 89
    .line 90
    iput v4, v1, Lq9/b;->d:I

    .line 91
    .line 92
    invoke-static {p1, v1}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p4

    .line 96
    if-ne p4, v2, :cond_3

    .line 97
    .line 98
    return-object v2

    .line 99
    :cond_3
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 100
    .line 101
    invoke-static {p4, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    check-cast p4, Lx6/a;

    .line 105
    .line 106
    iget-object p1, p4, Lx6/a;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    if-eqz p2, :cond_8

    .line 113
    .line 114
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    sget-object p3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 119
    .line 120
    if-ne p2, p3, :cond_4

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :cond_4
    iget-object p0, p0, Lq9/l;->a:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    iget p0, p4, Lx6/a;->f:I

    .line 140
    .line 141
    if-nez p0, :cond_5

    .line 142
    .line 143
    new-instance p0, Lr9/a;

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 162
    .line 163
    new-instance v2, Ljava/lang/Integer;

    .line 164
    .line 165
    invoke-direct {v2, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 166
    .line 167
    .line 168
    const-string v3, "APPROVE_COLLABORATION_ERROR"

    .line 169
    .line 170
    const/4 v4, 0x0

    .line 171
    const/4 v6, 0x0

    .line 172
    const/16 v7, 0x29

    .line 173
    .line 174
    const/4 v8, 0x0

    .line 175
    const/4 v1, 0x0

    .line 176
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 177
    .line 178
    .line 179
    invoke-direct {p0, v0}, Lr9/a;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 180
    .line 181
    .line 182
    return-object p0

    .line 183
    :cond_5
    if-eq p0, v4, :cond_7

    .line 184
    .line 185
    const/4 p1, 0x2

    .line 186
    if-eq p0, p1, :cond_6

    .line 187
    .line 188
    const-string p0, "UNKNOWN_ERROR"

    .line 189
    .line 190
    :goto_2
    move-object v3, p0

    .line 191
    goto :goto_3

    .line 192
    :cond_6
    const-string p0, "COLLABORATION_MAX_PENDING_REQUEST"

    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_7
    const-string p0, "COLLABORATION_MAX_ACTIVE_COLLABORATORS"

    .line 196
    .line 197
    goto :goto_2

    .line 198
    :goto_3
    new-instance p0, Lr9/a;

    .line 199
    .line 200
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 201
    .line 202
    const/4 p1, 0x0

    .line 203
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    const-string v5, ""

    .line 208
    .line 209
    const/4 v1, 0x0

    .line 210
    const/4 v4, 0x0

    .line 211
    const/4 v6, 0x0

    .line 212
    const/16 v7, 0x29

    .line 213
    .line 214
    const/4 v8, 0x0

    .line 215
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 216
    .line 217
    .line 218
    invoke-direct {p0, v0}, Lr9/a;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 219
    .line 220
    .line 221
    return-object p0

    .line 222
    :cond_8
    :goto_4
    new-instance p0, Lr9/a;

    .line 223
    .line 224
    const/4 p1, 0x0

    .line 225
    invoke-direct {p0, p1}, Lr9/a;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 226
    .line 227
    .line 228
    return-object p0

    .line 229
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 230
    .line 231
    iget-object p0, p0, Lq9/l;->a:Ljava/lang/String;

    .line 232
    .line 233
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object p0

    .line 237
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 245
    :catch_0
    move-exception v0

    .line 246
    move-object p0, v0

    .line 247
    new-instance p1, Lr9/a;

    .line 248
    .line 249
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 250
    .line 251
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    const/4 v4, 0x0

    .line 256
    const/4 v6, 0x0

    .line 257
    const/4 v1, 0x0

    .line 258
    const/4 v2, 0x0

    .line 259
    const-string v3, "MEDIA_LIBRARY_ERROR"

    .line 260
    .line 261
    const/16 v7, 0x2b

    .line 262
    .line 263
    const/4 v8, 0x0

    .line 264
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 265
    .line 266
    .line 267
    invoke-direct {p1, v0}, Lr9/a;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 268
    .line 269
    .line 270
    return-object p1

    .line 271
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 272
    .line 273
    const-string p1, "No profile to approve or deny"

    .line 274
    .line 275
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    throw p0
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    instance-of v2, v0, Lq9/c;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Lq9/c;

    .line 11
    .line 12
    iget v3, v2, Lq9/c;->d:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lq9/c;->d:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lq9/c;

    .line 25
    .line 26
    invoke-direct {v2, v1, v0}, Lq9/c;-><init>(Lq9/l;Lgi/c;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, v2, Lq9/c;->b:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lq9/c;->d:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const/4 v6, 0x0

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    if-ne v4, v5, :cond_1

    .line 40
    .line 41
    iget-object v1, v2, Lq9/c;->a:Lq9/l;

    .line 42
    .line 43
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :catch_0
    move-exception v0

    .line 48
    goto/16 :goto_6

    .line 49
    .line 50
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw v0

    .line 58
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_b

    .line 66
    .line 67
    :try_start_1
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v1, v2, Lq9/c;->a:Lq9/l;

    .line 72
    .line 73
    iput v5, v2, Lq9/c;->d:I

    .line 74
    .line 75
    check-cast v0, Lw9/Q;

    .line 76
    .line 77
    move-object/from16 v4, p1

    .line 78
    .line 79
    move-object/from16 v7, p2

    .line 80
    .line 81
    invoke-virtual {v0, v4, v7, v2}, Lw9/Q;->r0(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-ne v0, v3, :cond_3

    .line 86
    .line 87
    return-object v3

    .line 88
    :cond_3
    :goto_1
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 89
    .line 90
    if-eqz v0, :cond_a

    .line 91
    .line 92
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    if-eqz v2, :cond_5

    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    array-length v2, v2

    .line 106
    if-nez v2, :cond_4

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    invoke-static {v0}, Lq9/l;->f(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lr9/b;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    return-object v0

    .line 117
    :cond_5
    :goto_2
    iget-object v2, v1, Lq9/l;->a:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    const/4 v3, 0x0

    .line 124
    if-eqz v2, :cond_6

    .line 125
    .line 126
    aget-object v2, v2, v3

    .line 127
    .line 128
    if-eqz v2, :cond_6

    .line 129
    .line 130
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    if-eqz v2, :cond_6

    .line 135
    .line 136
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getJoinedStatus()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    goto :goto_3

    .line 141
    :cond_6
    move-object v2, v6

    .line 142
    :goto_3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    if-eqz v0, :cond_7

    .line 147
    .line 148
    aget-object v0, v0, v3

    .line 149
    .line 150
    if-eqz v0, :cond_7

    .line 151
    .line 152
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_7

    .line 157
    .line 158
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getOpenInvitation()Ljava/lang/Boolean;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    goto :goto_4

    .line 163
    :cond_7
    move-object v0, v6

    .line 164
    :goto_4
    invoke-static {}, Lx6/b;->values()[Lx6/b;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    array-length v7, v4

    .line 169
    :goto_5
    if-ge v3, v7, :cond_9

    .line 170
    .line 171
    aget-object v8, v4, v3

    .line 172
    .line 173
    invoke-virtual {v8}, Lx6/b;->a()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v9

    .line 177
    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v9

    .line 181
    if-eqz v9, :cond_8

    .line 182
    .line 183
    new-instance v2, Lr9/b;

    .line 184
    .line 185
    invoke-direct {v2, v6, v0, v8, v5}, Lr9/b;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Boolean;Lx6/b;I)V

    .line 186
    .line 187
    .line 188
    return-object v2

    .line 189
    :cond_8
    add-int/lit8 v3, v3, 0x1

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_9
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 193
    .line 194
    const-string v2, "Array contains no element matching the predicate."

    .line 195
    .line 196
    invoke-direct {v0, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw v0

    .line 200
    :cond_a
    new-instance v0, Ljava/io/IOException;

    .line 201
    .line 202
    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    .line 203
    .line 204
    .line 205
    throw v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 206
    :goto_6
    iget-object v1, v1, Lq9/l;->a:Ljava/lang/String;

    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    new-instance v1, Lr9/b;

    .line 212
    .line 213
    new-instance v7, Lcom/apple/android/music/mediaapi/models/Error;

    .line 214
    .line 215
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v12

    .line 219
    const/4 v11, 0x0

    .line 220
    const/4 v13, 0x0

    .line 221
    const/4 v8, 0x0

    .line 222
    const/4 v9, 0x0

    .line 223
    const-string v10, "MEDIA_LIBRARY_ERROR"

    .line 224
    .line 225
    const/16 v14, 0x2b

    .line 226
    .line 227
    const/4 v15, 0x0

    .line 228
    invoke-direct/range {v7 .. v15}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 229
    .line 230
    .line 231
    const/4 v0, 0x6

    .line 232
    invoke-direct {v1, v7, v6, v6, v0}, Lr9/b;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Boolean;Lx6/b;I)V

    .line 233
    .line 234
    .line 235
    return-object v1

    .line 236
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 237
    .line 238
    const-string v1, "playlist global id is empty"

    .line 239
    .line 240
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    throw v0
.end method

.method public final c(JZLgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string v0, " : changeCollaborationInviteType: MediaLibrary is null"

    .line 2
    .line 3
    instance-of v1, p4, Lq9/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, p4

    .line 8
    check-cast v1, Lq9/d;

    .line 9
    .line 10
    iget v2, v1, Lq9/d;->d:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lq9/d;->d:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lq9/d;

    .line 23
    .line 24
    invoke-direct {v1, p0, p4}, Lq9/d;-><init>(Lq9/l;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p4, v1, Lq9/d;->b:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Lq9/d;->d:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v1, Lq9/d;->a:Lq9/l;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception v0

    .line 45
    move-object p1, v0

    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sget-object p4, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 60
    .line 61
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 62
    .line 63
    new-instance v5, LM6/d;

    .line 64
    .line 65
    invoke-direct {v5, p4, v3, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 66
    .line 67
    .line 68
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_9

    .line 73
    .line 74
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 75
    .line 76
    invoke-virtual {p1, v5, p3}, Lcom/apple/android/medialibrary/library/a;->V(LM6/d;Z)Lzh/m;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p0, v1, Lq9/d;->a:Lq9/l;

    .line 81
    .line 82
    iput v4, v1, Lq9/d;->d:I

    .line 83
    .line 84
    invoke-static {p1, v1}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p4

    .line 88
    if-ne p4, v2, :cond_3

    .line 89
    .line 90
    return-object v2

    .line 91
    :cond_3
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 92
    .line 93
    invoke-static {p4, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    check-cast p4, Lx6/a;

    .line 97
    .line 98
    iget-object p1, p4, Lx6/a;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-eqz p2, :cond_8

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    sget-object p3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 111
    .line 112
    if-ne p2, p3, :cond_4

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_4
    iget-object p2, p0, Lq9/l;->a:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    iget p2, p4, Lx6/a;->f:I

    .line 132
    .line 133
    if-nez p2, :cond_5

    .line 134
    .line 135
    new-instance p2, Lr9/e;

    .line 136
    .line 137
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 138
    .line 139
    .line 140
    move-result-object p3

    .line 141
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 142
    .line 143
    .line 144
    move-result p3

    .line 145
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 154
    .line 155
    new-instance v2, Ljava/lang/Integer;

    .line 156
    .line 157
    invoke-direct {v2, p3}, Ljava/lang/Integer;-><init>(I)V

    .line 158
    .line 159
    .line 160
    const-string v3, "CHANGE_INVITE_COLLABORATION_ERROR"

    .line 161
    .line 162
    const/4 v4, 0x0

    .line 163
    const/4 v6, 0x0

    .line 164
    const/16 v7, 0x29

    .line 165
    .line 166
    const/4 v8, 0x0

    .line 167
    const/4 v1, 0x0

    .line 168
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 169
    .line 170
    .line 171
    invoke-direct {p2, v0}, Lr9/e;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 172
    .line 173
    .line 174
    return-object p2

    .line 175
    :cond_5
    if-eq p2, v4, :cond_7

    .line 176
    .line 177
    const/4 p1, 0x2

    .line 178
    if-eq p2, p1, :cond_6

    .line 179
    .line 180
    const-string p1, "UNKNOWN_ERROR"

    .line 181
    .line 182
    :goto_2
    move-object v3, p1

    .line 183
    goto :goto_3

    .line 184
    :cond_6
    const-string p1, "COLLABORATION_MAX_PENDING_REQUEST"

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_7
    const-string p1, "COLLABORATION_MAX_ACTIVE_COLLABORATORS"

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :goto_3
    new-instance p1, Lr9/e;

    .line 191
    .line 192
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 193
    .line 194
    const/4 p2, 0x0

    .line 195
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    const-string v5, ""

    .line 200
    .line 201
    const/4 v1, 0x0

    .line 202
    const/4 v4, 0x0

    .line 203
    const/4 v6, 0x0

    .line 204
    const/16 v7, 0x29

    .line 205
    .line 206
    const/4 v8, 0x0

    .line 207
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 208
    .line 209
    .line 210
    invoke-direct {p1, v0}, Lr9/e;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 211
    .line 212
    .line 213
    return-object p1

    .line 214
    :cond_8
    :goto_4
    new-instance p1, Lr9/e;

    .line 215
    .line 216
    const/4 p2, 0x0

    .line 217
    invoke-direct {p1, p2}, Lr9/e;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 218
    .line 219
    .line 220
    return-object p1

    .line 221
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 222
    .line 223
    iget-object p2, p0, Lq9/l;->a:Ljava/lang/String;

    .line 224
    .line 225
    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 237
    :goto_5
    iget-object p0, p0, Lq9/l;->a:Ljava/lang/String;

    .line 238
    .line 239
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    new-instance p0, Lr9/e;

    .line 243
    .line 244
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 245
    .line 246
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    const/4 v4, 0x0

    .line 251
    const/4 v6, 0x0

    .line 252
    const/4 v1, 0x0

    .line 253
    const/4 v2, 0x0

    .line 254
    const-string v3, "MEDIA_LIBRARY_ERROR"

    .line 255
    .line 256
    const/16 v7, 0x2b

    .line 257
    .line 258
    const/4 v8, 0x0

    .line 259
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 260
    .line 261
    .line 262
    invoke-direct {p0, v0}, Lr9/e;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 263
    .line 264
    .line 265
    return-object p0
.end method

.method public final d(JLgi/c;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    instance-of v5, v3, Lq9/e;

    .line 9
    .line 10
    if-eqz v5, :cond_0

    .line 11
    .line 12
    move-object v5, v3

    .line 13
    check-cast v5, Lq9/e;

    .line 14
    .line 15
    iget v6, v5, Lq9/e;->k:I

    .line 16
    .line 17
    const/high16 v7, -0x80000000

    .line 18
    .line 19
    and-int v8, v6, v7

    .line 20
    .line 21
    if-eqz v8, :cond_0

    .line 22
    .line 23
    sub-int/2addr v6, v7

    .line 24
    iput v6, v5, Lq9/e;->k:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v5, Lq9/e;

    .line 28
    .line 29
    invoke-direct {v5, v0, v3}, Lq9/e;-><init>(Lq9/l;Lgi/c;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v3, v5, Lq9/e;->h:Ljava/lang/Object;

    .line 33
    .line 34
    sget-object v6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    iget v7, v5, Lq9/e;->k:I

    .line 37
    .line 38
    const/4 v8, 0x5

    .line 39
    const/4 v9, 0x4

    .line 40
    const/4 v11, 0x3

    .line 41
    const/4 v12, 0x2

    .line 42
    const/4 v13, 0x0

    .line 43
    if-eqz v7, :cond_6

    .line 44
    .line 45
    if-eq v7, v4, :cond_5

    .line 46
    .line 47
    if-eq v7, v12, :cond_4

    .line 48
    .line 49
    if-eq v7, v11, :cond_3

    .line 50
    .line 51
    if-eq v7, v9, :cond_2

    .line 52
    .line 53
    if-ne v7, v8, :cond_1

    .line 54
    .line 55
    iget-wide v0, v5, Lq9/e;->g:J

    .line 56
    .line 57
    iget-object v2, v5, Lq9/e;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v2, LI9/d;

    .line 60
    .line 61
    iget-object v4, v5, Lq9/e;->a:Lq9/l;

    .line 62
    .line 63
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_e

    .line 67
    .line 68
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 69
    .line 70
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 71
    .line 72
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw v0

    .line 76
    :cond_2
    iget-wide v0, v5, Lq9/e;->f:J

    .line 77
    .line 78
    iget-object v2, v5, Lq9/e;->e:LI9/d;

    .line 79
    .line 80
    iget-object v7, v5, Lq9/e;->d:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    iget-object v9, v5, Lq9/e;->c:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v9, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 87
    .line 88
    iget-object v12, v5, Lq9/e;->b:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v12, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 91
    .line 92
    iget-object v14, v5, Lq9/e;->a:Lq9/l;

    .line 93
    .line 94
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    move-object/from16 v21, v9

    .line 98
    .line 99
    move-object/from16 v26, v12

    .line 100
    .line 101
    const/16 p3, 0x0

    .line 102
    .line 103
    :goto_1
    move-wide/from16 v22, v0

    .line 104
    .line 105
    goto/16 :goto_6

    .line 106
    .line 107
    :cond_3
    iget-wide v0, v5, Lq9/e;->f:J

    .line 108
    .line 109
    iget-object v2, v5, Lq9/e;->e:LI9/d;

    .line 110
    .line 111
    iget-object v7, v5, Lq9/e;->d:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v7, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 114
    .line 115
    iget-object v12, v5, Lq9/e;->c:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v12, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 118
    .line 119
    iget-object v14, v5, Lq9/e;->b:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v14, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 122
    .line 123
    iget-object v15, v5, Lq9/e;->a:Lq9/l;

    .line 124
    .line 125
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    const/16 p3, 0x0

    .line 129
    .line 130
    goto/16 :goto_5

    .line 131
    .line 132
    :cond_4
    iget-wide v0, v5, Lq9/e;->f:J

    .line 133
    .line 134
    iget-object v2, v5, Lq9/e;->d:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v2, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 137
    .line 138
    iget-object v7, v5, Lq9/e;->c:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v7, LNj/G;

    .line 141
    .line 142
    iget-object v14, v5, Lq9/e;->b:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v14, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 145
    .line 146
    iget-object v15, v5, Lq9/e;->a:Lq9/l;

    .line 147
    .line 148
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    move-object/from16 p3, v14

    .line 152
    .line 153
    move-object v14, v2

    .line 154
    move-object v2, v15

    .line 155
    move-object v15, v7

    .line 156
    move-object/from16 v7, p3

    .line 157
    .line 158
    const/16 p3, 0x0

    .line 159
    .line 160
    goto/16 :goto_3

    .line 161
    .line 162
    :cond_5
    iget-wide v0, v5, Lq9/e;->f:J

    .line 163
    .line 164
    iget-object v2, v5, Lq9/e;->c:Ljava/lang/Object;

    .line 165
    .line 166
    check-cast v2, LNj/G;

    .line 167
    .line 168
    iget-object v7, v5, Lq9/e;->b:Ljava/lang/Object;

    .line 169
    .line 170
    check-cast v7, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 171
    .line 172
    iget-object v14, v5, Lq9/e;->a:Lq9/l;

    .line 173
    .line 174
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    const/16 p3, 0x0

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_6
    invoke-static {v3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    if-eqz v7, :cond_16

    .line 188
    .line 189
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 190
    .line 191
    invoke-static {v3}, LNj/H;->a(Lei/e;)LUj/d;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    sget-object v14, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 196
    .line 197
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 198
    .line 199
    .line 200
    move-result-object v14

    .line 201
    new-instance v15, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 202
    .line 203
    const/16 p3, 0x0

    .line 204
    .line 205
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v10

    .line 209
    invoke-direct {v15, v10}, Lcom/apple/android/music/mediaapi/models/Playlist;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v15, v1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 213
    .line 214
    .line 215
    new-instance v10, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 216
    .line 217
    invoke-direct {v10}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v10, v15}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 221
    .line 222
    .line 223
    move-result-object v10

    .line 224
    new-instance v15, Ljava/lang/Integer;

    .line 225
    .line 226
    invoke-direct {v15, v12}, Ljava/lang/Integer;-><init>(I)V

    .line 227
    .line 228
    .line 229
    invoke-static {v15}, LG/b;->m(Ljava/lang/Object;)Ljava/util/Set;

    .line 230
    .line 231
    .line 232
    move-result-object v15

    .line 233
    invoke-virtual {v10, v15}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 234
    .line 235
    .line 236
    move-result-object v10

    .line 237
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 238
    .line 239
    .line 240
    move-result-object v10

    .line 241
    invoke-interface {v14, v10}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;

    .line 242
    .line 243
    .line 244
    move-result-object v10

    .line 245
    iput-object v0, v5, Lq9/e;->a:Lq9/l;

    .line 246
    .line 247
    iput-object v7, v5, Lq9/e;->b:Ljava/lang/Object;

    .line 248
    .line 249
    iput-object v3, v5, Lq9/e;->c:Ljava/lang/Object;

    .line 250
    .line 251
    iput-wide v1, v5, Lq9/e;->f:J

    .line 252
    .line 253
    iput v4, v5, Lq9/e;->k:I

    .line 254
    .line 255
    invoke-static {v10, v13, v5}, Lcom/apple/android/music/common/views/G;->g(Landroidx/lifecycle/H;Landroidx/lifecycle/C;Lgi/c;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    if-ne v10, v6, :cond_7

    .line 260
    .line 261
    goto/16 :goto_d

    .line 262
    .line 263
    :cond_7
    move-object v14, v0

    .line 264
    move-wide v0, v1

    .line 265
    move-object v2, v3

    .line 266
    move-object v3, v10

    .line 267
    :goto_2
    check-cast v3, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 268
    .line 269
    move-object v15, v2

    .line 270
    move-object v2, v14

    .line 271
    move-object v14, v3

    .line 272
    :goto_3
    if-eqz v14, :cond_9

    .line 273
    .line 274
    invoke-virtual {v14}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->hasAdditionalPages()Z

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    if-ne v3, v4, :cond_9

    .line 279
    .line 280
    iput-object v2, v5, Lq9/e;->a:Lq9/l;

    .line 281
    .line 282
    iput-object v7, v5, Lq9/e;->b:Ljava/lang/Object;

    .line 283
    .line 284
    iput-object v15, v5, Lq9/e;->c:Ljava/lang/Object;

    .line 285
    .line 286
    iput-object v14, v5, Lq9/e;->d:Ljava/lang/Object;

    .line 287
    .line 288
    iput-wide v0, v5, Lq9/e;->f:J

    .line 289
    .line 290
    iput v12, v5, Lq9/e;->k:I

    .line 291
    .line 292
    const/16 v18, 0x2

    .line 293
    .line 294
    const/16 v19, 0x0

    .line 295
    .line 296
    const/16 v16, 0x0

    .line 297
    .line 298
    move-object/from16 v17, v5

    .line 299
    .line 300
    invoke-static/range {v14 .. v19}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->loadNextPage$default(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;LNj/G;Loi/p;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    move-object v5, v14

    .line 305
    move-object/from16 v10, v17

    .line 306
    .line 307
    if-ne v3, v6, :cond_8

    .line 308
    .line 309
    goto/16 :goto_d

    .line 310
    .line 311
    :cond_8
    move-object v14, v5

    .line 312
    move-object v5, v10

    .line 313
    goto :goto_3

    .line 314
    :cond_9
    move-object v10, v5

    .line 315
    move-object v5, v14

    .line 316
    if-eqz v5, :cond_a

    .line 317
    .line 318
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    if-eqz v3, :cond_a

    .line 323
    .line 324
    aget-object v3, v3, p3

    .line 325
    .line 326
    goto :goto_4

    .line 327
    :cond_a
    move-object v3, v13

    .line 328
    :goto_4
    const-string v12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.LibraryPlaylist"

    .line 329
    .line 330
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    check-cast v3, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 334
    .line 335
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;->getPlaylistItems()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 336
    .line 337
    .line 338
    move-result-object v12

    .line 339
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    new-instance v14, LI9/d;

    .line 344
    .line 345
    move-object/from16 v16, v15

    .line 346
    .line 347
    sget-object v15, LJ9/a$b;->NEW:LJ9/a$b;

    .line 348
    .line 349
    const/16 v20, 0x0

    .line 350
    .line 351
    const/16 v21, 0x0

    .line 352
    .line 353
    const/16 v17, 0x0

    .line 354
    .line 355
    const-wide/16 v18, 0x0

    .line 356
    .line 357
    const/16 v23, 0x3c

    .line 358
    .line 359
    move-object/from16 v22, v7

    .line 360
    .line 361
    invoke-direct/range {v14 .. v23}, LI9/d;-><init>(LJ9/a$b;LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;JLcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/MediaLibrary;I)V

    .line 362
    .line 363
    .line 364
    new-instance v15, Ljava/lang/StringBuilder;

    .line 365
    .line 366
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    const-string v3, " Copy"

    .line 373
    .line 374
    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 375
    .line 376
    .line 377
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    invoke-virtual {v14, v3}, LI9/d;->F(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v14, v5}, LI9/d;->A(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V

    .line 385
    .line 386
    .line 387
    array-length v3, v12

    .line 388
    iget-object v15, v14, LI9/d;->e:Landroidx/lifecycle/MutableLiveData;

    .line 389
    .line 390
    new-instance v8, Lq9/a;

    .line 391
    .line 392
    invoke-direct {v8, v2, v14, v3}, Lq9/a;-><init>(Lq9/l;LI9/d;I)V

    .line 393
    .line 394
    .line 395
    iput-object v2, v10, Lq9/e;->a:Lq9/l;

    .line 396
    .line 397
    iput-object v7, v10, Lq9/e;->b:Ljava/lang/Object;

    .line 398
    .line 399
    iput-object v5, v10, Lq9/e;->c:Ljava/lang/Object;

    .line 400
    .line 401
    iput-object v12, v10, Lq9/e;->d:Ljava/lang/Object;

    .line 402
    .line 403
    iput-object v14, v10, Lq9/e;->e:LI9/d;

    .line 404
    .line 405
    iput-wide v0, v10, Lq9/e;->f:J

    .line 406
    .line 407
    iput v11, v10, Lq9/e;->k:I

    .line 408
    .line 409
    new-instance v3, LNj/l;

    .line 410
    .line 411
    invoke-static {v10}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 412
    .line 413
    .line 414
    move-result-object v13

    .line 415
    invoke-direct {v3, v4, v13}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v3}, LNj/l;->s()V

    .line 419
    .line 420
    .line 421
    new-instance v13, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1;

    .line 422
    .line 423
    invoke-direct {v13, v8, v15, v3}, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1;-><init>(Loi/a;Landroidx/lifecycle/H;LNj/j;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v15, v13}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 427
    .line 428
    .line 429
    new-instance v8, Lcom/apple/android/music/common/views/C;

    .line 430
    .line 431
    invoke-direct {v8, v15, v13}, Lcom/apple/android/music/common/views/C;-><init>(Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitUntilCondition$2$observer$1;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v3, v8}, LNj/l;->u(Loi/l;)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v3}, LNj/l;->r()Ljava/lang/Object;

    .line 438
    .line 439
    .line 440
    move-result-object v3

    .line 441
    sget-object v8, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 442
    .line 443
    if-ne v3, v6, :cond_b

    .line 444
    .line 445
    goto/16 :goto_d

    .line 446
    .line 447
    :cond_b
    move-object v15, v2

    .line 448
    move-object v2, v14

    .line 449
    move-object v14, v7

    .line 450
    move-object v7, v12

    .line 451
    move-object v12, v5

    .line 452
    move-object v5, v10

    .line 453
    :goto_5
    iget-object v3, v15, Lq9/l;->a:Ljava/lang/String;

    .line 454
    .line 455
    iget-object v3, v2, LI9/d;->i:LK9/j;

    .line 456
    .line 457
    invoke-virtual {v3}, LK9/j;->b()LK9/i;

    .line 458
    .line 459
    .line 460
    move-result-object v3

    .line 461
    invoke-virtual {v3}, LK9/i;->a()I

    .line 462
    .line 463
    .line 464
    iget-object v3, v2, LI9/d;->h:LI9/y;

    .line 465
    .line 466
    invoke-virtual {v3}, LI9/y;->g()I

    .line 467
    .line 468
    .line 469
    invoke-virtual {v2}, LI9/d;->a()V

    .line 470
    .line 471
    .line 472
    iput-object v15, v5, Lq9/e;->a:Lq9/l;

    .line 473
    .line 474
    iput-object v14, v5, Lq9/e;->b:Ljava/lang/Object;

    .line 475
    .line 476
    iput-object v12, v5, Lq9/e;->c:Ljava/lang/Object;

    .line 477
    .line 478
    iput-object v7, v5, Lq9/e;->d:Ljava/lang/Object;

    .line 479
    .line 480
    iput-object v2, v5, Lq9/e;->e:LI9/d;

    .line 481
    .line 482
    iput-wide v0, v5, Lq9/e;->f:J

    .line 483
    .line 484
    iput v9, v5, Lq9/e;->k:I

    .line 485
    .line 486
    invoke-virtual {v2, v5}, LI9/d;->x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object v3

    .line 490
    if-ne v3, v6, :cond_c

    .line 491
    .line 492
    goto/16 :goto_d

    .line 493
    .line 494
    :cond_c
    move-object/from16 v21, v12

    .line 495
    .line 496
    move-object/from16 v26, v14

    .line 497
    .line 498
    move-object v14, v15

    .line 499
    goto/16 :goto_1

    .line 500
    .line 501
    :goto_6
    invoke-virtual {v2}, LI9/d;->release()V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v2}, LI9/d;->playlistPersistentID()J

    .line 505
    .line 506
    .line 507
    move-result-wide v0

    .line 508
    iget-object v2, v14, Lq9/l;->a:Ljava/lang/String;

    .line 509
    .line 510
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 511
    .line 512
    invoke-static {v2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 513
    .line 514
    .line 515
    move-result-object v20

    .line 516
    new-instance v18, LI9/d;

    .line 517
    .line 518
    sget-object v19, LJ9/a$b;->EXISTING:LJ9/a$b;

    .line 519
    .line 520
    const/16 v24, 0x0

    .line 521
    .line 522
    const/16 v25, 0x0

    .line 523
    .line 524
    const/16 v27, 0x20

    .line 525
    .line 526
    invoke-direct/range {v18 .. v27}, LI9/d;-><init>(LJ9/a$b;LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;JLcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/MediaLibrary;I)V

    .line 527
    .line 528
    .line 529
    move-object/from16 v2, v18

    .line 530
    .line 531
    move-wide/from16 v8, v22

    .line 532
    .line 533
    iget-object v3, v2, LI9/d;->h:LI9/y;

    .line 534
    .line 535
    new-instance v10, Lkotlin/jvm/internal/D;

    .line 536
    .line 537
    invoke-direct {v10}, Lkotlin/jvm/internal/D;-><init>()V

    .line 538
    .line 539
    .line 540
    array-length v12, v7

    .line 541
    move/from16 v13, p3

    .line 542
    .line 543
    move v15, v13

    .line 544
    :goto_7
    if-ge v13, v12, :cond_14

    .line 545
    .line 546
    aget-object v18, v7, v13

    .line 547
    .line 548
    add-int/lit8 v19, v15, 0x1

    .line 549
    .line 550
    move/from16 v20, v4

    .line 551
    .line 552
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 553
    .line 554
    .line 555
    move-result-object v4

    .line 556
    instance-of v11, v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 557
    .line 558
    if-eqz v11, :cond_d

    .line 559
    .line 560
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 561
    .line 562
    goto :goto_8

    .line 563
    :cond_d
    const/4 v4, 0x0

    .line 564
    :goto_8
    if-eqz v4, :cond_e

    .line 565
    .line 566
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 567
    .line 568
    .line 569
    move-result-object v4

    .line 570
    goto :goto_9

    .line 571
    :cond_e
    const/4 v4, 0x0

    .line 572
    :goto_9
    if-nez v4, :cond_f

    .line 573
    .line 574
    goto :goto_b

    .line 575
    :cond_f
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 576
    .line 577
    .line 578
    move-result v4

    .line 579
    const/4 v11, 0x3

    .line 580
    if-ne v4, v11, :cond_12

    .line 581
    .line 582
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 583
    .line 584
    .line 585
    move-result-object v4

    .line 586
    instance-of v11, v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 587
    .line 588
    if-eqz v11, :cond_10

    .line 589
    .line 590
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 591
    .line 592
    goto :goto_a

    .line 593
    :cond_10
    const/4 v4, 0x0

    .line 594
    :goto_a
    if-eqz v4, :cond_13

    .line 595
    .line 596
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getAssetAdamId()J

    .line 597
    .line 598
    .line 599
    move-result-wide v21

    .line 600
    const-wide/16 v23, 0x0

    .line 601
    .line 602
    cmp-long v4, v21, v23

    .line 603
    .line 604
    if-nez v4, :cond_13

    .line 605
    .line 606
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v4

    .line 610
    if-eqz v4, :cond_13

    .line 611
    .line 612
    invoke-static {v4}, LGj/v;->r(Ljava/lang/String;)Ljava/lang/Long;

    .line 613
    .line 614
    .line 615
    move-result-object v4

    .line 616
    if-nez v4, :cond_11

    .line 617
    .line 618
    goto :goto_c

    .line 619
    :cond_11
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 620
    .line 621
    .line 622
    move-result-wide v21

    .line 623
    cmp-long v4, v21, v23

    .line 624
    .line 625
    if-nez v4, :cond_13

    .line 626
    .line 627
    :cond_12
    :goto_b
    iget v4, v10, Lkotlin/jvm/internal/D;->a:I

    .line 628
    .line 629
    sub-int/2addr v15, v4

    .line 630
    invoke-virtual {v2, v15}, LI9/d;->removeItemAtIdx(I)V

    .line 631
    .line 632
    .line 633
    invoke-virtual/range {v18 .. v18}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 634
    .line 635
    .line 636
    invoke-virtual {v3}, LI9/y;->g()I

    .line 637
    .line 638
    .line 639
    iget v4, v10, Lkotlin/jvm/internal/D;->a:I

    .line 640
    .line 641
    add-int/lit8 v4, v4, 0x1

    .line 642
    .line 643
    iput v4, v10, Lkotlin/jvm/internal/D;->a:I

    .line 644
    .line 645
    :cond_13
    :goto_c
    add-int/lit8 v13, v13, 0x1

    .line 646
    .line 647
    move/from16 v15, v19

    .line 648
    .line 649
    move/from16 v4, v20

    .line 650
    .line 651
    const/4 v11, 0x3

    .line 652
    goto :goto_7

    .line 653
    :cond_14
    iget-object v4, v2, LI9/d;->i:LK9/j;

    .line 654
    .line 655
    invoke-virtual {v4}, LK9/j;->b()LK9/i;

    .line 656
    .line 657
    .line 658
    move-result-object v4

    .line 659
    invoke-virtual {v4}, LK9/i;->a()I

    .line 660
    .line 661
    .line 662
    invoke-virtual {v3}, LI9/y;->g()I

    .line 663
    .line 664
    .line 665
    invoke-virtual {v2}, LI9/d;->a()V

    .line 666
    .line 667
    .line 668
    iput-object v14, v5, Lq9/e;->a:Lq9/l;

    .line 669
    .line 670
    iput-object v2, v5, Lq9/e;->b:Ljava/lang/Object;

    .line 671
    .line 672
    const/4 v3, 0x0

    .line 673
    iput-object v3, v5, Lq9/e;->c:Ljava/lang/Object;

    .line 674
    .line 675
    iput-object v3, v5, Lq9/e;->d:Ljava/lang/Object;

    .line 676
    .line 677
    iput-object v3, v5, Lq9/e;->e:LI9/d;

    .line 678
    .line 679
    iput-wide v8, v5, Lq9/e;->f:J

    .line 680
    .line 681
    iput-wide v0, v5, Lq9/e;->g:J

    .line 682
    .line 683
    const/4 v3, 0x5

    .line 684
    iput v3, v5, Lq9/e;->k:I

    .line 685
    .line 686
    invoke-virtual {v2, v5}, LI9/d;->x(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 687
    .line 688
    .line 689
    move-result-object v3

    .line 690
    if-ne v3, v6, :cond_15

    .line 691
    .line 692
    :goto_d
    return-object v6

    .line 693
    :cond_15
    move-object v4, v14

    .line 694
    :goto_e
    invoke-virtual {v2}, LI9/d;->release()V

    .line 695
    .line 696
    .line 697
    iget-object v2, v4, Lq9/l;->a:Ljava/lang/String;

    .line 698
    .line 699
    new-instance v2, Ljava/lang/Long;

    .line 700
    .line 701
    invoke-direct {v2, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 702
    .line 703
    .line 704
    return-object v2

    .line 705
    :cond_16
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 706
    .line 707
    iget-object v0, v0, Lq9/l;->a:Ljava/lang/String;

    .line 708
    .line 709
    const-string v2, " : convertToCatalogPlaylist: MediaLibrary is null"

    .line 710
    .line 711
    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v0

    .line 719
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 720
    .line 721
    .line 722
    throw v1
.end method

.method public final e(JLgi/c;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const-string v2, " : endCollaboration: MediaLibrary is null"

    .line 6
    .line 7
    instance-of v3, v1, Lq9/f;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v1

    .line 12
    check-cast v3, Lq9/f;

    .line 13
    .line 14
    iget v4, v3, Lq9/f;->d:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lq9/f;->d:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lq9/f;

    .line 27
    .line 28
    invoke-direct {v3, v0, v1}, Lq9/f;-><init>(Lq9/l;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v1, v3, Lq9/f;->b:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, Lq9/f;->d:I

    .line 36
    .line 37
    const/4 v6, 0x2

    .line 38
    const/4 v7, 0x1

    .line 39
    const/4 v8, 0x0

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    if-ne v5, v7, :cond_1

    .line 43
    .line 44
    iget-object v0, v3, Lq9/f;->a:Lq9/l;

    .line 45
    .line 46
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catch_0
    move-exception v0

    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0

    .line 61
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 65
    .line 66
    sget-object v5, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 67
    .line 68
    new-instance v9, LM6/d;

    .line 69
    .line 70
    move-wide/from16 v10, p1

    .line 71
    .line 72
    invoke-direct {v9, v1, v5, v10, v11}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 73
    .line 74
    .line 75
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_6

    .line 80
    .line 81
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 82
    .line 83
    invoke-virtual {v1, v9}, Lcom/apple/android/medialibrary/library/a;->b0(LM6/d;)Lzh/m;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iput-object v0, v3, Lq9/f;->a:Lq9/l;

    .line 88
    .line 89
    iput v7, v3, Lq9/f;->d:I

    .line 90
    .line 91
    invoke-static {v1, v3}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-ne v1, v4, :cond_3

    .line 96
    .line 97
    return-object v4

    .line 98
    :cond_3
    :goto_1
    const-string v2, "toSuspendable(...)"

    .line 99
    .line 100
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    check-cast v1, Lx6/a;

    .line 104
    .line 105
    iget-object v2, v1, Lx6/a;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    if-eqz v3, :cond_5

    .line 112
    .line 113
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    sget-object v4, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 118
    .line 119
    if-ne v3, v4, :cond_4

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_4
    iget-object v0, v0, Lq9/l;->a:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    new-instance v0, Lr9/d;

    .line 139
    .line 140
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v14

    .line 156
    new-instance v9, Lcom/apple/android/music/mediaapi/models/Error;

    .line 157
    .line 158
    new-instance v11, Ljava/lang/Integer;

    .line 159
    .line 160
    invoke-direct {v11, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 161
    .line 162
    .line 163
    const-string v12, "END_COLLABORATION_ERROR"

    .line 164
    .line 165
    const/4 v13, 0x0

    .line 166
    const/4 v15, 0x0

    .line 167
    const/16 v16, 0x29

    .line 168
    .line 169
    const/16 v17, 0x0

    .line 170
    .line 171
    const/4 v10, 0x0

    .line 172
    invoke-direct/range {v9 .. v17}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 173
    .line 174
    .line 175
    invoke-direct {v0, v9, v8, v6}, Lr9/d;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Long;I)V

    .line 176
    .line 177
    .line 178
    return-object v0

    .line 179
    :cond_5
    :goto_2
    new-instance v0, Lr9/d;

    .line 180
    .line 181
    iget-wide v1, v1, Lx6/a;->d:J

    .line 182
    .line 183
    new-instance v3, Ljava/lang/Long;

    .line 184
    .line 185
    invoke-direct {v3, v1, v2}, Ljava/lang/Long;-><init>(J)V

    .line 186
    .line 187
    .line 188
    invoke-direct {v0, v8, v3, v7}, Lr9/d;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Long;I)V

    .line 189
    .line 190
    .line 191
    return-object v0

    .line 192
    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 193
    .line 194
    iget-object v0, v0, Lq9/l;->a:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    throw v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 208
    :goto_3
    new-instance v1, Lr9/d;

    .line 209
    .line 210
    new-instance v9, Lcom/apple/android/music/mediaapi/models/Error;

    .line 211
    .line 212
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v14

    .line 216
    const/4 v13, 0x0

    .line 217
    const/4 v15, 0x0

    .line 218
    const/4 v10, 0x0

    .line 219
    const/4 v11, 0x0

    .line 220
    const-string v12, "MEDIA_LIBRARY_ERROR"

    .line 221
    .line 222
    const/16 v16, 0x2b

    .line 223
    .line 224
    const/16 v17, 0x0

    .line 225
    .line 226
    invoke-direct/range {v9 .. v17}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 227
    .line 228
    .line 229
    invoke-direct {v1, v9, v8, v6}, Lr9/d;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Long;I)V

    .line 230
    .line 231
    .line 232
    return-object v1
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p3

    .line 4
    .line 5
    const-string v2, " : joinCollaboration: MediaLibrary is null"

    .line 6
    .line 7
    instance-of v3, v0, Lq9/g;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v0

    .line 12
    check-cast v3, Lq9/g;

    .line 13
    .line 14
    iget v4, v3, Lq9/g;->d:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lq9/g;->d:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lq9/g;

    .line 27
    .line 28
    invoke-direct {v3, v1, v0}, Lq9/g;-><init>(Lq9/l;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v0, v3, Lq9/g;->b:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, Lq9/g;->d:I

    .line 36
    .line 37
    const/4 v6, 0x1

    .line 38
    const/4 v7, 0x6

    .line 39
    const/4 v8, 0x0

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    if-ne v5, v6, :cond_1

    .line 43
    .line 44
    iget-object v1, v3, Lq9/g;->a:Lq9/l;

    .line 45
    .line 46
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catch_0
    move-exception v0

    .line 51
    goto/16 :goto_5

    .line 52
    .line 53
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0

    .line 61
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->length()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_a

    .line 69
    .line 70
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_9

    .line 75
    .line 76
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 77
    .line 78
    move-object/from16 v2, p1

    .line 79
    .line 80
    move-object/from16 v5, p2

    .line 81
    .line 82
    invoke-virtual {v0, v2, v5}, Lcom/apple/android/medialibrary/library/a;->g0(Ljava/lang/String;Ljava/lang/String;)Lzh/m;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    iput-object v1, v3, Lq9/g;->a:Lq9/l;

    .line 87
    .line 88
    iput v6, v3, Lq9/g;->d:I

    .line 89
    .line 90
    invoke-static {v0, v3}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    if-ne v0, v4, :cond_3

    .line 95
    .line 96
    return-object v4

    .line 97
    :cond_3
    :goto_1
    const-string v2, "toSuspendable(...)"

    .line 98
    .line 99
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    check-cast v0, Lx6/a;

    .line 103
    .line 104
    iget-object v2, v0, Lx6/a;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 105
    .line 106
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    if-eqz v3, :cond_8

    .line 111
    .line 112
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    sget-object v4, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 117
    .line 118
    if-ne v3, v4, :cond_4

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_4
    iget-object v3, v1, Lq9/l;->a:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    iget v0, v0, Lx6/a;->f:I

    .line 138
    .line 139
    if-nez v0, :cond_5

    .line 140
    .line 141
    new-instance v0, Lr9/f;

    .line 142
    .line 143
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-virtual {v3}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v14

    .line 159
    new-instance v9, Lcom/apple/android/music/mediaapi/models/Error;

    .line 160
    .line 161
    new-instance v11, Ljava/lang/Integer;

    .line 162
    .line 163
    invoke-direct {v11, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 164
    .line 165
    .line 166
    const-string v12, "JOIN_COLLABORATION_ERROR_CLOSED_INVITE_LINK"

    .line 167
    .line 168
    const/4 v13, 0x0

    .line 169
    const/4 v15, 0x0

    .line 170
    const/16 v16, 0x29

    .line 171
    .line 172
    const/16 v17, 0x0

    .line 173
    .line 174
    const/4 v10, 0x0

    .line 175
    invoke-direct/range {v9 .. v17}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 176
    .line 177
    .line 178
    invoke-direct {v0, v9, v8, v8, v7}, Lr9/f;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Lx6/b;Ljava/lang/Long;I)V

    .line 179
    .line 180
    .line 181
    return-object v0

    .line 182
    :cond_5
    if-eq v0, v6, :cond_7

    .line 183
    .line 184
    const/4 v2, 0x2

    .line 185
    if-eq v0, v2, :cond_6

    .line 186
    .line 187
    const-string v0, "UNKNOWN_ERROR"

    .line 188
    .line 189
    :goto_2
    move-object v12, v0

    .line 190
    goto :goto_3

    .line 191
    :cond_6
    const-string v0, "COLLABORATION_MAX_PENDING_REQUEST"

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_7
    const-string v0, "COLLABORATION_MAX_ACTIVE_COLLABORATORS"

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :goto_3
    new-instance v0, Lr9/f;

    .line 198
    .line 199
    new-instance v9, Lcom/apple/android/music/mediaapi/models/Error;

    .line 200
    .line 201
    const/4 v2, 0x0

    .line 202
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object v11

    .line 206
    const-string v14, ""

    .line 207
    .line 208
    const/4 v10, 0x0

    .line 209
    const/4 v13, 0x0

    .line 210
    const/4 v15, 0x0

    .line 211
    const/16 v16, 0x29

    .line 212
    .line 213
    const/16 v17, 0x0

    .line 214
    .line 215
    invoke-direct/range {v9 .. v17}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 216
    .line 217
    .line 218
    invoke-direct {v0, v9, v8, v8, v7}, Lr9/f;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Lx6/b;Ljava/lang/Long;I)V

    .line 219
    .line 220
    .line 221
    return-object v0

    .line 222
    :cond_8
    :goto_4
    new-instance v2, Lr9/f;

    .line 223
    .line 224
    iget-object v3, v0, Lx6/a;->e:Lx6/b;

    .line 225
    .line 226
    iget-wide v4, v0, Lx6/a;->d:J

    .line 227
    .line 228
    new-instance v0, Ljava/lang/Long;

    .line 229
    .line 230
    invoke-direct {v0, v4, v5}, Ljava/lang/Long;-><init>(J)V

    .line 231
    .line 232
    .line 233
    invoke-direct {v2, v8, v3, v0, v6}, Lr9/f;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Lx6/b;Ljava/lang/Long;I)V

    .line 234
    .line 235
    .line 236
    return-object v2

    .line 237
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 238
    .line 239
    iget-object v3, v1, Lq9/l;->a:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    throw v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 253
    :goto_5
    iget-object v1, v1, Lq9/l;->a:Ljava/lang/String;

    .line 254
    .line 255
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    new-instance v1, Lr9/f;

    .line 259
    .line 260
    new-instance v9, Lcom/apple/android/music/mediaapi/models/Error;

    .line 261
    .line 262
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v14

    .line 266
    const/4 v13, 0x0

    .line 267
    const/4 v15, 0x0

    .line 268
    const/4 v10, 0x0

    .line 269
    const/4 v11, 0x0

    .line 270
    const-string v12, "MEDIA_LIBRARY_ERROR"

    .line 271
    .line 272
    const/16 v16, 0x2b

    .line 273
    .line 274
    const/16 v17, 0x0

    .line 275
    .line 276
    invoke-direct/range {v9 .. v17}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 277
    .line 278
    .line 279
    invoke-direct {v1, v9, v8, v8, v7}, Lr9/f;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Lx6/b;Ljava/lang/Long;I)V

    .line 280
    .line 281
    .line 282
    return-object v1

    .line 283
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 284
    .line 285
    const-string v1, "playlist global id is empty"

    .line 286
    .line 287
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    throw v0
.end method

.method public final h(JLgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string v0, " : leaveCollaboration: MediaLibrary is null"

    .line 2
    .line 3
    instance-of v1, p3, Lq9/h;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, p3

    .line 8
    check-cast v1, Lq9/h;

    .line 9
    .line 10
    iget v2, v1, Lq9/h;->d:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lq9/h;->d:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lq9/h;

    .line 23
    .line 24
    invoke-direct {v1, p0, p3}, Lq9/h;-><init>(Lq9/l;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p3, v1, Lq9/h;->b:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Lq9/h;->d:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v1, Lq9/h;->a:Lq9/l;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    sget-object p3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 56
    .line 57
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 58
    .line 59
    new-instance v5, LM6/d;

    .line 60
    .line 61
    invoke-direct {v5, p3, v3, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 62
    .line 63
    .line 64
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    if-eqz p1, :cond_6

    .line 69
    .line 70
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 71
    .line 72
    invoke-virtual {p1, v5}, Lcom/apple/android/medialibrary/library/a;->i0(LM6/d;)Lzh/m;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p0, v1, Lq9/h;->a:Lq9/l;

    .line 77
    .line 78
    iput v4, v1, Lq9/h;->d:I

    .line 79
    .line 80
    invoke-static {p1, v1}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    if-ne p3, v2, :cond_3

    .line 85
    .line 86
    return-object v2

    .line 87
    :cond_3
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 88
    .line 89
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    check-cast p3, Lx6/a;

    .line 93
    .line 94
    iget-object p1, p3, Lx6/a;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    if-eqz p2, :cond_5

    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    sget-object p3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 107
    .line 108
    if-ne p2, p3, :cond_4

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_4
    iget-object p0, p0, Lq9/l;->a:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    new-instance p0, Lr9/g;

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 146
    .line 147
    new-instance v2, Ljava/lang/Integer;

    .line 148
    .line 149
    invoke-direct {v2, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 150
    .line 151
    .line 152
    const-string v3, "LEAVE_COLLABORATION_ERROR"

    .line 153
    .line 154
    const/4 v4, 0x0

    .line 155
    const/4 v6, 0x0

    .line 156
    const/16 v7, 0x29

    .line 157
    .line 158
    const/4 v8, 0x0

    .line 159
    const/4 v1, 0x0

    .line 160
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 161
    .line 162
    .line 163
    invoke-direct {p0, v0}, Lr9/g;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 164
    .line 165
    .line 166
    return-object p0

    .line 167
    :cond_5
    :goto_2
    new-instance p0, Lr9/g;

    .line 168
    .line 169
    const/4 p1, 0x0

    .line 170
    invoke-direct {p0, p1}, Lr9/g;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 171
    .line 172
    .line 173
    return-object p0

    .line 174
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 175
    .line 176
    iget-object p0, p0, Lq9/l;->a:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 190
    :catch_0
    move-exception v0

    .line 191
    move-object p0, v0

    .line 192
    new-instance p1, Lr9/g;

    .line 193
    .line 194
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 195
    .line 196
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    const/4 v4, 0x0

    .line 201
    const/4 v6, 0x0

    .line 202
    const/4 v1, 0x0

    .line 203
    const/4 v2, 0x0

    .line 204
    const-string v3, "MEDIA_LIBRARY_ERROR"

    .line 205
    .line 206
    const/16 v7, 0x2b

    .line 207
    .line 208
    const/4 v8, 0x0

    .line 209
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 210
    .line 211
    .line 212
    invoke-direct {p1, v0}, Lr9/g;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 213
    .line 214
    .line 215
    return-object p1
.end method

.method public final i(JLgi/c;Ljava/lang/String;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string v0, " : removeCollaboration: MediaLibrary is null"

    .line 2
    .line 3
    instance-of v1, p3, Lq9/i;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, p3

    .line 8
    check-cast v1, Lq9/i;

    .line 9
    .line 10
    iget v2, v1, Lq9/i;->d:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lq9/i;->d:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lq9/i;

    .line 23
    .line 24
    invoke-direct {v1, p0, p3}, Lq9/i;-><init>(Lq9/l;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p3, v1, Lq9/i;->b:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Lq9/i;->d:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v1, Lq9/i;->a:Lq9/l;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result p3

    .line 59
    if-eqz p3, :cond_7

    .line 60
    .line 61
    sget-object p3, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 62
    .line 63
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 64
    .line 65
    new-instance v5, LM6/d;

    .line 66
    .line 67
    invoke-direct {v5, p3, v3, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 68
    .line 69
    .line 70
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_6

    .line 75
    .line 76
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 77
    .line 78
    invoke-virtual {p1, v5, p4}, Lcom/apple/android/medialibrary/library/a;->n0(LM6/d;Ljava/lang/String;)Lzh/m;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iput-object p0, v1, Lq9/i;->a:Lq9/l;

    .line 83
    .line 84
    iput v4, v1, Lq9/i;->d:I

    .line 85
    .line 86
    invoke-static {p1, v1}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    if-ne p3, v2, :cond_3

    .line 91
    .line 92
    return-object v2

    .line 93
    :cond_3
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 94
    .line 95
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    check-cast p3, Lx6/a;

    .line 99
    .line 100
    iget-object p1, p3, Lx6/a;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-eqz p2, :cond_5

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    sget-object p3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 113
    .line 114
    if-ne p2, p3, :cond_4

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_4
    iget-object p0, p0, Lq9/l;->a:Ljava/lang/String;

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    new-instance p0, Lr9/h;

    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 152
    .line 153
    new-instance v2, Ljava/lang/Integer;

    .line 154
    .line 155
    invoke-direct {v2, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 156
    .line 157
    .line 158
    const-string v3, "REMOVE_COLLABORATION_ERROR"

    .line 159
    .line 160
    const/4 v4, 0x0

    .line 161
    const/4 v6, 0x0

    .line 162
    const/16 v7, 0x29

    .line 163
    .line 164
    const/4 v8, 0x0

    .line 165
    const/4 v1, 0x0

    .line 166
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 167
    .line 168
    .line 169
    invoke-direct {p0, v0}, Lr9/h;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 170
    .line 171
    .line 172
    return-object p0

    .line 173
    :cond_5
    :goto_2
    new-instance p0, Lr9/h;

    .line 174
    .line 175
    const/4 p1, 0x0

    .line 176
    invoke-direct {p0, p1}, Lr9/h;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 177
    .line 178
    .line 179
    return-object p0

    .line 180
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 181
    .line 182
    iget-object p0, p0, Lq9/l;->a:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 196
    :catch_0
    move-exception v0

    .line 197
    move-object p0, v0

    .line 198
    new-instance p1, Lr9/h;

    .line 199
    .line 200
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 201
    .line 202
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    const/4 v4, 0x0

    .line 207
    const/4 v6, 0x0

    .line 208
    const/4 v1, 0x0

    .line 209
    const/4 v2, 0x0

    .line 210
    const-string v3, "MEDIA_LIBRARY_ERROR"

    .line 211
    .line 212
    const/16 v7, 0x2b

    .line 213
    .line 214
    const/4 v8, 0x0

    .line 215
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 216
    .line 217
    .line 218
    invoke-direct {p1, v0}, Lr9/h;-><init>(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 219
    .line 220
    .line 221
    return-object p1

    .line 222
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 223
    .line 224
    const-string p1, "social profile id is empty"

    .line 225
    .line 226
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    throw p0
.end method

.method public final j(JLgi/c;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const-string v2, " : resetPlaylistCollaborationInviteUrl: MediaLibrary is null"

    .line 6
    .line 7
    instance-of v3, v1, Lq9/j;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v1

    .line 12
    check-cast v3, Lq9/j;

    .line 13
    .line 14
    iget v4, v3, Lq9/j;->d:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lq9/j;->d:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lq9/j;

    .line 27
    .line 28
    invoke-direct {v3, v0, v1}, Lq9/j;-><init>(Lq9/l;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v1, v3, Lq9/j;->b:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, Lq9/j;->d:I

    .line 36
    .line 37
    const/4 v6, 0x6

    .line 38
    const/4 v7, 0x1

    .line 39
    const/4 v8, 0x0

    .line 40
    if-eqz v5, :cond_2

    .line 41
    .line 42
    if-ne v5, v7, :cond_1

    .line 43
    .line 44
    iget-object v0, v3, Lq9/j;->a:Lq9/l;

    .line 45
    .line 46
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :catch_0
    move-exception v0

    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0

    .line 61
    :cond_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 65
    .line 66
    sget-object v5, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 67
    .line 68
    new-instance v9, LM6/d;

    .line 69
    .line 70
    move-wide/from16 v10, p1

    .line 71
    .line 72
    invoke-direct {v9, v1, v5, v10, v11}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 73
    .line 74
    .line 75
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    if-eqz v1, :cond_6

    .line 80
    .line 81
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 82
    .line 83
    invoke-virtual {v1, v9}, Lcom/apple/android/medialibrary/library/a;->p0(LM6/d;)Lzh/m;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iput-object v0, v3, Lq9/j;->a:Lq9/l;

    .line 88
    .line 89
    iput v7, v3, Lq9/j;->d:I

    .line 90
    .line 91
    invoke-static {v1, v3}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-ne v1, v4, :cond_3

    .line 96
    .line 97
    return-object v4

    .line 98
    :cond_3
    :goto_1
    const-string v2, "toSuspendable(...)"

    .line 99
    .line 100
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    check-cast v1, Lx6/a;

    .line 104
    .line 105
    iget-object v2, v1, Lx6/a;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 106
    .line 107
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    if-eqz v3, :cond_5

    .line 112
    .line 113
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    sget-object v4, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 118
    .line 119
    if-ne v3, v4, :cond_4

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_4
    iget-object v0, v0, Lq9/l;->a:Ljava/lang/String;

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    new-instance v0, Lr9/i;

    .line 139
    .line 140
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v14

    .line 156
    new-instance v9, Lcom/apple/android/music/mediaapi/models/Error;

    .line 157
    .line 158
    new-instance v11, Ljava/lang/Integer;

    .line 159
    .line 160
    invoke-direct {v11, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 161
    .line 162
    .line 163
    const-string v12, "RESET_INVITE_LINK_COLLABORATION_ERROR"

    .line 164
    .line 165
    const/4 v13, 0x0

    .line 166
    const/4 v15, 0x0

    .line 167
    const/16 v16, 0x29

    .line 168
    .line 169
    const/16 v17, 0x0

    .line 170
    .line 171
    const/4 v10, 0x0

    .line 172
    invoke-direct/range {v9 .. v17}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 173
    .line 174
    .line 175
    invoke-direct {v0, v9, v8, v8, v6}, Lr9/i;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/Long;I)V

    .line 176
    .line 177
    .line 178
    return-object v0

    .line 179
    :cond_5
    :goto_2
    new-instance v0, Lr9/i;

    .line 180
    .line 181
    iget-object v2, v1, Lx6/a;->b:Ljava/lang/String;

    .line 182
    .line 183
    iget-wide v3, v1, Lx6/a;->c:J

    .line 184
    .line 185
    new-instance v1, Ljava/lang/Long;

    .line 186
    .line 187
    invoke-direct {v1, v3, v4}, Ljava/lang/Long;-><init>(J)V

    .line 188
    .line 189
    .line 190
    invoke-direct {v0, v8, v2, v1, v7}, Lr9/i;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/Long;I)V

    .line 191
    .line 192
    .line 193
    return-object v0

    .line 194
    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 195
    .line 196
    iget-object v0, v0, Lq9/l;->a:Ljava/lang/String;

    .line 197
    .line 198
    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    throw v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 210
    :goto_3
    new-instance v1, Lr9/i;

    .line 211
    .line 212
    new-instance v9, Lcom/apple/android/music/mediaapi/models/Error;

    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v14

    .line 218
    const/4 v13, 0x0

    .line 219
    const/4 v15, 0x0

    .line 220
    const/4 v10, 0x0

    .line 221
    const/4 v11, 0x0

    .line 222
    const-string v12, "MEDIA_LIBRARY_ERROR"

    .line 223
    .line 224
    const/16 v16, 0x2b

    .line 225
    .line 226
    const/16 v17, 0x0

    .line 227
    .line 228
    invoke-direct/range {v9 .. v17}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 229
    .line 230
    .line 231
    invoke-direct {v1, v9, v8, v8, v6}, Lr9/i;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/Long;I)V

    .line 232
    .line 233
    .line 234
    return-object v1
.end method

.method public final k(JZLgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    const-string v0, " : startCollaboration: MediaLibrary is null"

    .line 2
    .line 3
    instance-of v1, p4, Lq9/k;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    move-object v1, p4

    .line 8
    check-cast v1, Lq9/k;

    .line 9
    .line 10
    iget v2, v1, Lq9/k;->d:I

    .line 11
    .line 12
    const/high16 v3, -0x80000000

    .line 13
    .line 14
    and-int v4, v2, v3

    .line 15
    .line 16
    if-eqz v4, :cond_0

    .line 17
    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Lq9/k;->d:I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v1, Lq9/k;

    .line 23
    .line 24
    invoke-direct {v1, p0, p4}, Lq9/k;-><init>(Lq9/l;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p4, v1, Lq9/k;->b:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v3, v1, Lq9/k;->d:I

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    if-ne v3, v4, :cond_1

    .line 37
    .line 38
    iget-object p0, v1, Lq9/k;->a:Lq9/l;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catchall_0
    move-exception v0

    .line 45
    move-object p1, v0

    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    sget-object p4, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 60
    .line 61
    sget-object v3, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 62
    .line 63
    new-instance v5, LM6/d;

    .line 64
    .line 65
    invoke-direct {v5, p4, v3, p1, p2}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 66
    .line 67
    .line 68
    :try_start_1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_6

    .line 73
    .line 74
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 75
    .line 76
    invoke-virtual {p1, v5, p3}, Lcom/apple/android/medialibrary/library/a;->t0(LM6/d;Z)Lzh/m;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p0, v1, Lq9/k;->a:Lq9/l;

    .line 81
    .line 82
    iput v4, v1, Lq9/k;->d:I

    .line 83
    .line 84
    invoke-static {p1, v1}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p4

    .line 88
    if-ne p4, v2, :cond_3

    .line 89
    .line 90
    return-object v2

    .line 91
    :cond_3
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 92
    .line 93
    invoke-static {p4, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    check-cast p4, Lx6/a;

    .line 97
    .line 98
    iget-object p1, p4, Lx6/a;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-eqz p2, :cond_5

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    sget-object p3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 111
    .line 112
    if-ne p2, p3, :cond_4

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    iget-object p2, p0, Lq9/l;->a:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    new-instance v0, Lr9/j;

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->a()I

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    new-instance v1, Lcom/apple/android/music/mediaapi/models/Error;

    .line 150
    .line 151
    new-instance v3, Ljava/lang/Integer;

    .line 152
    .line 153
    invoke-direct {v3, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 154
    .line 155
    .line 156
    const-string v4, "START_COLLABORATION_ERROR"

    .line 157
    .line 158
    const/4 v5, 0x0

    .line 159
    const/4 v7, 0x0

    .line 160
    const/16 v8, 0x29

    .line 161
    .line 162
    const/4 v9, 0x0

    .line 163
    const/4 v2, 0x0

    .line 164
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 165
    .line 166
    .line 167
    const/4 v3, 0x0

    .line 168
    const/4 v4, 0x0

    .line 169
    const/16 v5, 0x1e

    .line 170
    .line 171
    const/4 v2, 0x0

    .line 172
    invoke-direct/range {v0 .. v5}, Lr9/j;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;I)V

    .line 173
    .line 174
    .line 175
    return-object v0

    .line 176
    :cond_5
    :goto_2
    new-instance v0, Lr9/j;

    .line 177
    .line 178
    iget-object v2, p4, Lx6/a;->b:Ljava/lang/String;

    .line 179
    .line 180
    iget-wide p1, p4, Lx6/a;->c:J

    .line 181
    .line 182
    new-instance v3, Ljava/lang/Long;

    .line 183
    .line 184
    invoke-direct {v3, p1, p2}, Ljava/lang/Long;-><init>(J)V

    .line 185
    .line 186
    .line 187
    iget-wide p1, p4, Lx6/a;->d:J

    .line 188
    .line 189
    new-instance v4, Ljava/lang/Long;

    .line 190
    .line 191
    invoke-direct {v4, p1, p2}, Ljava/lang/Long;-><init>(J)V

    .line 192
    .line 193
    .line 194
    const/4 v5, 0x1

    .line 195
    const/4 v1, 0x0

    .line 196
    invoke-direct/range {v0 .. v5}, Lr9/j;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;I)V

    .line 197
    .line 198
    .line 199
    return-object v0

    .line 200
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 201
    .line 202
    iget-object p2, p0, Lq9/l;->a:Ljava/lang/String;

    .line 203
    .line 204
    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p2

    .line 212
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 216
    :goto_3
    iget-object p0, p0, Lq9/l;->a:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    new-instance v0, Lr9/j;

    .line 222
    .line 223
    new-instance v1, Lcom/apple/android/music/mediaapi/models/Error;

    .line 224
    .line 225
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    const/4 v5, 0x0

    .line 230
    const/4 v7, 0x0

    .line 231
    const/4 v2, 0x0

    .line 232
    const/4 v3, 0x0

    .line 233
    const-string v4, "MEDIA_LIBRARY_ERROR"

    .line 234
    .line 235
    const/16 v8, 0x2b

    .line 236
    .line 237
    const/4 v9, 0x0

    .line 238
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 239
    .line 240
    .line 241
    const/4 v4, 0x0

    .line 242
    const/16 v5, 0x1e

    .line 243
    .line 244
    invoke-direct/range {v0 .. v5}, Lr9/j;-><init>(Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;I)V

    .line 245
    .line 246
    .line 247
    return-object v0
.end method
