.class public final LC9/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC9/e$a;
    }
.end annotation


# direct methods
.method public static final a(Lcom/apple/android/medialibrary/results/l;Lz9/e;)Lcom/apple/android/music/mediaapi/models/Recommendation;
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x14

    .line 5
    .line 6
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPage;-><init>(II)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0, v0}, LC9/G;->q(Lcom/apple/android/medialibrary/results/l;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 14
    .line 15
    const-string v1, "offline"

    .line 16
    .line 17
    invoke-direct {v0, p1, p0, v1}, Lcom/apple/android/music/mediaapi/models/Recommendation;-><init>(Lz9/e;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public static final b()LN6/f;
    .locals 4

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, LN6/h$a;->h:Z

    .line 8
    .line 9
    sget-object v1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 10
    .line 11
    iput-object v1, v0, LN6/h$a;->c:LN6/g$a;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-boolean v1, v0, LN6/h$a;->f:Z

    .line 15
    .line 16
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, LN6/l$a;->BY_PLAYBACK_INFO:LN6/l$a;

    .line 22
    .line 23
    sget-object v2, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 24
    .line 25
    new-instance v3, LN6/l;

    .line 26
    .line 27
    invoke-direct {v3, v1, v2}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 28
    .line 29
    .line 30
    iput-object v3, v0, LN6/h$a;->a:LN6/l;

    .line 31
    .line 32
    new-instance v1, LN6/f;

    .line 33
    .line 34
    invoke-direct {v1, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 35
    .line 36
    .line 37
    return-object v1
.end method

.method public static final c()LN6/f;
    .locals 4

    .line 1
    new-instance v0, LN6/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 7
    .line 8
    iput-object v1, v0, LN6/h$a;->c:LN6/g$a;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, v0, LN6/h$a;->h:Z

    .line 12
    .line 13
    iput-boolean v1, v0, LN6/h$a;->f:Z

    .line 14
    .line 15
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 18
    .line 19
    .line 20
    sget-object v1, LN6/l$a;->BY_PLAYBACK_INFO:LN6/l$a;

    .line 21
    .line 22
    sget-object v2, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 23
    .line 24
    new-instance v3, LN6/l;

    .line 25
    .line 26
    invoke-direct {v3, v1, v2}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 27
    .line 28
    .line 29
    iput-object v3, v0, LN6/h$a;->a:LN6/l;

    .line 30
    .line 31
    new-instance v1, LN6/f;

    .line 32
    .line 33
    invoke-direct {v1, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public static final d(LNj/G;Ljava/util/List;)LNj/O;
    .locals 3

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "itemInfo"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 12
    .line 13
    sget-object v0, LXj/b;->b:LXj/b;

    .line 14
    .line 15
    new-instance v1, LC9/f;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, p1, v2}, LC9/f;-><init>(Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x2

    .line 22
    invoke-static {p0, v0, v2, v1, p1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final e(I)LN6/a;
    .locals 2

    .line 1
    new-instance v0, LN6/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 7
    .line 8
    iput-object v1, v0, LN6/a$b;->o:LN6/g$a;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, v0, LN6/h$a;->h:Z

    .line 12
    .line 13
    iput-boolean v1, v0, LN6/h$a;->f:Z

    .line 14
    .line 15
    iput p0, v0, LN6/h$a;->i:I

    .line 16
    .line 17
    sget-object p0, LN6/a$a;->ALBUM:LN6/a$a;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, LN6/a$b;->d(LN6/a$a;)V

    .line 20
    .line 21
    .line 22
    sget-object p0, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 23
    .line 24
    invoke-virtual {v0, p0}, LN6/a$b;->b(LN6/a$a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, LN6/a;

    .line 32
    .line 33
    return-object p0
.end method

.method public static final f(LM6/d;LN6/g;ZLgi/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p3, LC9/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LC9/g;

    .line 7
    .line 8
    iget v1, v0, LC9/g;->c:I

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
    iput v1, v0, LC9/g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/g;

    .line 21
    .line 22
    invoke-direct {v0, p3}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LC9/g;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/g;->c:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const-string v4, "toSuspendable(...)"

    .line 33
    .line 34
    const/4 v5, 0x3

    .line 35
    const/4 v6, 0x4

    .line 36
    const/4 v7, 0x1

    .line 37
    const/4 v8, 0x0

    .line 38
    if-eqz v2, :cond_4

    .line 39
    .line 40
    if-eq v2, v7, :cond_3

    .line 41
    .line 42
    if-eq v2, v3, :cond_2

    .line 43
    .line 44
    if-ne v2, v5, :cond_1

    .line 45
    .line 46
    iget-boolean p2, v0, LC9/g;->a:Z

    .line 47
    .line 48
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :catch_0
    move-exception p0

    .line 53
    goto/16 :goto_6

    .line 54
    .line 55
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    .line 59
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    iget-boolean p2, v0, LC9/g;->a:Z

    .line 64
    .line 65
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 66
    .line 67
    .line 68
    goto/16 :goto_3

    .line 69
    .line 70
    :cond_3
    iget-boolean p2, v0, LC9/g;->a:Z

    .line 71
    .line 72
    :try_start_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 73
    .line 74
    .line 75
    goto/16 :goto_5

    .line 76
    .line 77
    :cond_4
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :try_start_3
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    if-eqz p3, :cond_14

    .line 85
    .line 86
    check-cast p3, Lcom/apple/android/medialibrary/library/a;

    .line 87
    .line 88
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-ne v2, v7, :cond_14

    .line 93
    .line 94
    if-eqz p0, :cond_5

    .line 95
    .line 96
    invoke-virtual {p0}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    if-nez v2, :cond_6

    .line 101
    .line 102
    :cond_5
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 103
    .line 104
    :cond_6
    sget-object v9, LC9/e$a;->a:[I

    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    aget v2, v9, v2

    .line 111
    .line 112
    if-eq v2, v5, :cond_10

    .line 113
    .line 114
    if-eq v2, v6, :cond_10

    .line 115
    .line 116
    const/4 v7, 0x5

    .line 117
    if-eq v2, v7, :cond_c

    .line 118
    .line 119
    const/4 v3, 0x6

    .line 120
    if-eq v2, v3, :cond_8

    .line 121
    .line 122
    if-eqz p0, :cond_7

    .line 123
    .line 124
    invoke-virtual {p0}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    goto :goto_1

    .line 129
    :cond_7
    move-object p0, v8

    .line 130
    :goto_1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    return-object v8

    .line 134
    :cond_8
    invoke-virtual {p3, p0, p1}, Lcom/apple/android/medialibrary/library/a;->M(LM6/d;LN6/g;)Lzh/m;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    iput-boolean p2, v0, LC9/g;->a:Z

    .line 139
    .line 140
    iput v5, v0, LC9/g;->c:I

    .line 141
    .line 142
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p3

    .line 146
    if-ne p3, v1, :cond_9

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_9
    :goto_2
    invoke-static {p3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    check-cast p3, Lcom/apple/android/medialibrary/results/l;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 153
    .line 154
    :try_start_4
    invoke-static {p3, p2, v8, v6}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 155
    .line 156
    .line 157
    move-result-object p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 158
    if-nez p2, :cond_a

    .line 159
    .line 160
    :try_start_5
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 161
    .line 162
    .line 163
    :cond_a
    return-object p0

    .line 164
    :catchall_0
    move-exception p0

    .line 165
    if-nez p2, :cond_b

    .line 166
    .line 167
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 168
    .line 169
    .line 170
    :cond_b
    throw p0

    .line 171
    :cond_c
    invoke-virtual {p3, p0, p1}, Lcom/apple/android/medialibrary/library/a;->H(LM6/d;LN6/g;)Lzh/m;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    iput-boolean p2, v0, LC9/g;->a:Z

    .line 176
    .line 177
    iput v3, v0, LC9/g;->c:I

    .line 178
    .line 179
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    if-ne p3, v1, :cond_d

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_d
    :goto_3
    invoke-static {p3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    check-cast p3, Lcom/apple/android/medialibrary/results/l;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 190
    .line 191
    :try_start_6
    invoke-static {p3, p2, v8, v6}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 192
    .line 193
    .line 194
    move-result-object p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 195
    if-nez p2, :cond_e

    .line 196
    .line 197
    :try_start_7
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 198
    .line 199
    .line 200
    :cond_e
    return-object p0

    .line 201
    :catchall_1
    move-exception p0

    .line 202
    if-nez p2, :cond_f

    .line 203
    .line 204
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 205
    .line 206
    .line 207
    :cond_f
    throw p0

    .line 208
    :cond_10
    invoke-virtual {p3, p0, p1}, Lcom/apple/android/medialibrary/library/a;->t(LM6/d;LN6/g;)Lzh/m;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    iput-boolean p2, v0, LC9/g;->a:Z

    .line 213
    .line 214
    iput v7, v0, LC9/g;->c:I

    .line 215
    .line 216
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p3

    .line 220
    if-ne p3, v1, :cond_11

    .line 221
    .line 222
    :goto_4
    return-object v1

    .line 223
    :cond_11
    :goto_5
    invoke-static {p3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    check-cast p3, Lcom/apple/android/medialibrary/results/l;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 227
    .line 228
    :try_start_8
    invoke-static {p3, p2, v8, v6}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 229
    .line 230
    .line 231
    move-result-object p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 232
    if-nez p2, :cond_12

    .line 233
    .line 234
    :try_start_9
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 235
    .line 236
    .line 237
    :cond_12
    return-object p0

    .line 238
    :catchall_2
    move-exception p0

    .line 239
    if-nez p2, :cond_13

    .line 240
    .line 241
    invoke-virtual {p3}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 242
    .line 243
    .line 244
    :cond_13
    throw p0
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    .line 245
    :goto_6
    instance-of p1, p0, Ljava/util/concurrent/CancellationException;

    .line 246
    .line 247
    if-nez p1, :cond_15

    .line 248
    .line 249
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 250
    .line 251
    .line 252
    :cond_14
    return-object v8

    .line 253
    :cond_15
    throw p0
.end method

.method public static final g(LM6/d;LN6/g;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p4, LC9/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LC9/h;

    .line 7
    .line 8
    iget v1, v0, LC9/h;->d:I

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
    iput v1, v0, LC9/h;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/h;

    .line 21
    .line 22
    invoke-direct {v0, p4}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LC9/h;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/h;->d:I

    .line 30
    .line 31
    const-string v3, "toSuspendable(...)"

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x1

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    if-eq v2, v6, :cond_2

    .line 39
    .line 40
    if-ne v2, v4, :cond_1

    .line 41
    .line 42
    iget-boolean p2, v0, LC9/h;->a:Z

    .line 43
    .line 44
    iget-object p3, v0, LC9/h;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catch_0
    move-exception p0

    .line 51
    goto/16 :goto_5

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
    iget-boolean p2, v0, LC9/h;->a:Z

    .line 62
    .line 63
    iget-object p3, v0, LC9/h;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 64
    .line 65
    :try_start_1
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 66
    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :try_start_2
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 73
    .line 74
    .line 75
    move-result-object p4

    .line 76
    if-eqz p4, :cond_f

    .line 77
    .line 78
    check-cast p4, Lcom/apple/android/medialibrary/library/a;

    .line 79
    .line 80
    invoke-virtual {p4}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-ne v2, v6, :cond_f

    .line 85
    .line 86
    if-eqz p0, :cond_4

    .line 87
    .line 88
    invoke-virtual {p0}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    if-nez v2, :cond_5

    .line 93
    .line 94
    :cond_4
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeUnknown:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 95
    .line 96
    :cond_5
    sget-object v7, LC9/e$a;->a:[I

    .line 97
    .line 98
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    aget v2, v7, v2

    .line 103
    .line 104
    if-eq v2, v6, :cond_b

    .line 105
    .line 106
    if-eq v2, v4, :cond_7

    .line 107
    .line 108
    if-eqz p0, :cond_6

    .line 109
    .line 110
    invoke-virtual {p0}, LM6/d;->c()Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    goto :goto_1

    .line 115
    :cond_6
    move-object p0, v5

    .line 116
    :goto_1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    return-object v5

    .line 120
    :cond_7
    invoke-virtual {p4, p0, p1}, Lcom/apple/android/medialibrary/library/a;->e(LM6/d;LN6/g;)Lzh/m;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    iput-object p3, v0, LC9/h;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 125
    .line 126
    iput-boolean p2, v0, LC9/h;->a:Z

    .line 127
    .line 128
    iput v4, v0, LC9/h;->d:I

    .line 129
    .line 130
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p4

    .line 134
    if-ne p4, v1, :cond_8

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_8
    :goto_2
    invoke-static {p4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    check-cast p4, Lcom/apple/android/medialibrary/results/l;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 141
    .line 142
    :try_start_3
    invoke-static {p4, p2, p3}, LC9/G;->o(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 143
    .line 144
    .line 145
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 146
    if-nez p2, :cond_9

    .line 147
    .line 148
    :try_start_4
    invoke-virtual {p4}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 149
    .line 150
    .line 151
    :cond_9
    return-object p0

    .line 152
    :catchall_0
    move-exception p0

    .line 153
    if-nez p2, :cond_a

    .line 154
    .line 155
    invoke-virtual {p4}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 156
    .line 157
    .line 158
    :cond_a
    throw p0

    .line 159
    :cond_b
    invoke-virtual {p4, p0, p1}, Lcom/apple/android/medialibrary/library/a;->d(LM6/d;LN6/g;)Lzh/m;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    iput-object p3, v0, LC9/h;->b:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

    .line 164
    .line 165
    iput-boolean p2, v0, LC9/h;->a:Z

    .line 166
    .line 167
    iput v6, v0, LC9/h;->d:I

    .line 168
    .line 169
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p4

    .line 173
    if-ne p4, v1, :cond_c

    .line 174
    .line 175
    :goto_3
    return-object v1

    .line 176
    :cond_c
    :goto_4
    invoke-static {p4, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    check-cast p4, Lcom/apple/android/medialibrary/results/l;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 180
    .line 181
    :try_start_5
    invoke-static {p4, p2, p3}, LC9/G;->o(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 182
    .line 183
    .line 184
    move-result-object p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 185
    if-nez p2, :cond_d

    .line 186
    .line 187
    :try_start_6
    invoke-virtual {p4}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 188
    .line 189
    .line 190
    :cond_d
    return-object p0

    .line 191
    :catchall_1
    move-exception p0

    .line 192
    if-nez p2, :cond_e

    .line 193
    .line 194
    invoke-virtual {p4}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 195
    .line 196
    .line 197
    :cond_e
    throw p0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 198
    :goto_5
    instance-of p1, p0, Ljava/util/concurrent/CancellationException;

    .line 199
    .line 200
    if-nez p1, :cond_10

    .line 201
    .line 202
    :cond_f
    return-object v5

    .line 203
    :cond_10
    throw p0
.end method

.method public static final h(Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    instance-of v0, p1, LC9/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC9/i;

    .line 7
    .line 8
    iget v1, v0, LC9/i;->b:I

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
    iput v1, v0, LC9/i;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC9/i;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC9/i;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LC9/i;->b:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v4, :cond_1

    .line 36
    .line 37
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-eqz p1, :cond_5

    .line 57
    .line 58
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-ne v2, v4, :cond_5

    .line 65
    .line 66
    invoke-virtual {p1, p0, v3}, Lcom/apple/android/medialibrary/library/a;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    new-instance p1, LC9/d;

    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-direct {p1, v2}, LC9/d;-><init>(I)V

    .line 74
    .line 75
    .line 76
    iput v4, v0, LC9/i;->b:I

    .line 77
    .line 78
    invoke-static {p0, p1, v0}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-ne p1, v1, :cond_3

    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 86
    .line 87
    if-nez p1, :cond_4

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_4
    const/4 p0, 0x4

    .line 91
    const/4 v0, 0x0

    .line 92
    invoke-static {p1, v0, v3, p0}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_5
    :goto_2
    return-object v3
.end method

.method public static final i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v1, v0

    .line 14
    :goto_0
    if-nez v1, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x1

    .line 22
    if-eq v2, v3, :cond_21

    .line 23
    .line 24
    :goto_1
    if-nez v1, :cond_2

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    const/16 v3, 0x24

    .line 32
    .line 33
    if-ne v2, v3, :cond_3

    .line 34
    .line 35
    goto/16 :goto_12

    .line 36
    .line 37
    :cond_3
    :goto_2
    if-nez v1, :cond_4

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x2

    .line 45
    if-ne v2, v3, :cond_5

    .line 46
    .line 47
    new-instance v0, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 48
    .line 49
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.MusicVideo"

    .line 50
    .line 51
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    check-cast p0, Lcom/apple/android/music/model/MusicVideo;

    .line 55
    .line 56
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/MusicVideo;-><init>(Lcom/apple/android/music/model/MusicVideo;)V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_5
    :goto_3
    if-nez v1, :cond_6

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    const/16 v3, 0x1b

    .line 68
    .line 69
    if-ne v2, v3, :cond_7

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/mediaapi/models/TvEpisode;

    .line 72
    .line 73
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.TvEpisode"

    .line 74
    .line 75
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    check-cast p0, Lcom/apple/android/music/model/TvEpisode;

    .line 79
    .line 80
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/TvEpisode;-><init>(Lcom/apple/android/music/model/TvEpisode;)V

    .line 81
    .line 82
    .line 83
    return-object v0

    .line 84
    :cond_7
    :goto_4
    if-nez v1, :cond_8

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_8
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    const/16 v3, 0x1e

    .line 92
    .line 93
    if-ne v2, v3, :cond_9

    .line 94
    .line 95
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Movie;

    .line 96
    .line 97
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.Movie"

    .line 98
    .line 99
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    check-cast p0, Lcom/apple/android/music/model/Movie;

    .line 103
    .line 104
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/Movie;-><init>(Lcom/apple/android/music/model/Movie;)V

    .line 105
    .line 106
    .line 107
    return-object v0

    .line 108
    :cond_9
    :goto_5
    if-nez v1, :cond_a

    .line 109
    .line 110
    goto :goto_6

    .line 111
    :cond_a
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    const/4 v3, 0x3

    .line 116
    if-eq v2, v3, :cond_20

    .line 117
    .line 118
    :goto_6
    if-nez v1, :cond_b

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_b
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    const/4 v3, 0x5

    .line 126
    if-ne v2, v3, :cond_c

    .line 127
    .line 128
    goto/16 :goto_11

    .line 129
    .line 130
    :cond_c
    :goto_7
    if-nez v1, :cond_d

    .line 131
    .line 132
    goto :goto_8

    .line 133
    :cond_d
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    const/16 v3, 0x1a

    .line 138
    .line 139
    if-ne v2, v3, :cond_e

    .line 140
    .line 141
    new-instance v0, Lcom/apple/android/music/mediaapi/models/TvSeason;

    .line 142
    .line 143
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.TvSeason"

    .line 144
    .line 145
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    check-cast p0, Lcom/apple/android/music/model/TvSeason;

    .line 149
    .line 150
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/TvSeason;-><init>(Lcom/apple/android/music/model/TvSeason;)V

    .line 151
    .line 152
    .line 153
    return-object v0

    .line 154
    :cond_e
    :goto_8
    if-nez v1, :cond_f

    .line 155
    .line 156
    goto :goto_9

    .line 157
    :cond_f
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    const/4 v3, 0x6

    .line 162
    if-ne v2, v3, :cond_10

    .line 163
    .line 164
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 165
    .line 166
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.ArtistCollectionItem"

    .line 167
    .line 168
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    check-cast p0, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 172
    .line 173
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>(Lcom/apple/android/music/model/ArtistCollectionItem;)V

    .line 174
    .line 175
    .line 176
    return-object v0

    .line 177
    :cond_10
    :goto_9
    if-nez v1, :cond_11

    .line 178
    .line 179
    goto :goto_a

    .line 180
    :cond_11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    const/4 v3, 0x4

    .line 185
    if-ne v2, v3, :cond_12

    .line 186
    .line 187
    new-instance v0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 188
    .line 189
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.PlaylistCollectionItem"

    .line 190
    .line 191
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    check-cast p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 195
    .line 196
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;-><init>(Lcom/apple/android/music/model/PlaylistCollectionItem;)V

    .line 197
    .line 198
    .line 199
    return-object v0

    .line 200
    :cond_12
    :goto_a
    if-nez v1, :cond_13

    .line 201
    .line 202
    goto :goto_b

    .line 203
    :cond_13
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    const/16 v3, 0x8

    .line 208
    .line 209
    if-ne v2, v3, :cond_14

    .line 210
    .line 211
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Genre;

    .line 212
    .line 213
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.Genre"

    .line 214
    .line 215
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    check-cast p0, Lcom/apple/android/music/model/Genre;

    .line 219
    .line 220
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/Genre;-><init>(Lcom/apple/android/music/model/Genre;)V

    .line 221
    .line 222
    .line 223
    return-object v0

    .line 224
    :cond_14
    :goto_b
    if-nez v1, :cond_15

    .line 225
    .line 226
    goto :goto_c

    .line 227
    :cond_15
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    const/4 v3, 0x7

    .line 232
    if-ne v2, v3, :cond_16

    .line 233
    .line 234
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Composer;

    .line 235
    .line 236
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.Composer"

    .line 237
    .line 238
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    check-cast p0, Lcom/apple/android/music/model/Composer;

    .line 242
    .line 243
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/Composer;-><init>(Lcom/apple/android/music/model/Composer;)V

    .line 244
    .line 245
    .line 246
    return-object v0

    .line 247
    :cond_16
    :goto_c
    if-nez v1, :cond_17

    .line 248
    .line 249
    goto :goto_d

    .line 250
    :cond_17
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    const/16 v3, 0xe

    .line 255
    .line 256
    if-ne v2, v3, :cond_18

    .line 257
    .line 258
    new-instance v0, Lcom/apple/android/music/mediaapi/models/UploadedVideo;

    .line 259
    .line 260
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.UploadedVideo"

    .line 261
    .line 262
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    check-cast p0, Lcom/apple/android/music/model/UploadedVideo;

    .line 266
    .line 267
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/UploadedVideo;-><init>(Lcom/apple/android/music/model/UploadedVideo;)V

    .line 268
    .line 269
    .line 270
    return-object v0

    .line 271
    :cond_18
    :goto_d
    if-nez v1, :cond_19

    .line 272
    .line 273
    goto :goto_e

    .line 274
    :cond_19
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    const/16 v3, 0x34

    .line 279
    .line 280
    if-ne v2, v3, :cond_1a

    .line 281
    .line 282
    new-instance v0, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 283
    .line 284
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.Collaborator"

    .line 285
    .line 286
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    check-cast p0, Lcom/apple/android/music/model/Collaborator;

    .line 290
    .line 291
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/SocialProfile;-><init>(Lcom/apple/android/music/model/Collaborator;)V

    .line 292
    .line 293
    .line 294
    return-object v0

    .line 295
    :cond_1a
    :goto_e
    if-nez v1, :cond_1b

    .line 296
    .line 297
    goto :goto_f

    .line 298
    :cond_1b
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    const/16 v3, 0x35

    .line 303
    .line 304
    if-ne v2, v3, :cond_1c

    .line 305
    .line 306
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Reaction;

    .line 307
    .line 308
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.Reaction"

    .line 309
    .line 310
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    check-cast p0, Lcom/apple/android/music/model/Reaction;

    .line 314
    .line 315
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/Reaction;-><init>(Lcom/apple/android/music/model/Reaction;)V

    .line 316
    .line 317
    .line 318
    return-object v0

    .line 319
    :cond_1c
    :goto_f
    if-nez v1, :cond_1d

    .line 320
    .line 321
    goto :goto_10

    .line 322
    :cond_1d
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 323
    .line 324
    .line 325
    move-result v1

    .line 326
    const/16 v2, 0x9

    .line 327
    .line 328
    if-ne v1, v2, :cond_1e

    .line 329
    .line 330
    new-instance v0, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 331
    .line 332
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.RadioStation"

    .line 333
    .line 334
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    check-cast p0, Lcom/apple/android/music/model/RadioStation;

    .line 338
    .line 339
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/RadioStation;-><init>(Lcom/apple/android/music/model/RadioStation;)V

    .line 340
    .line 341
    .line 342
    return-object v0

    .line 343
    :cond_1e
    :goto_10
    new-instance v1, Ljava/io/InvalidObjectException;

    .line 344
    .line 345
    if-eqz p0, :cond_1f

    .line 346
    .line 347
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    :cond_1f
    new-instance v2, Ljava/lang/StringBuilder;

    .line 356
    .line 357
    const-string v3, "Invalid contentType: "

    .line 358
    .line 359
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    const-string v0, " item "

    .line 366
    .line 367
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object p0

    .line 377
    invoke-direct {v1, p0}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    throw v1

    .line 381
    :cond_20
    :goto_11
    new-instance v0, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 382
    .line 383
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.AlbumCollectionItem"

    .line 384
    .line 385
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    check-cast p0, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 389
    .line 390
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;-><init>(Lcom/apple/android/music/model/AlbumCollectionItem;)V

    .line 391
    .line 392
    .line 393
    return-object v0

    .line 394
    :cond_21
    :goto_12
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 395
    .line 396
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.model.Song"

    .line 397
    .line 398
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    check-cast p0, Lcom/apple/android/music/model/Song;

    .line 402
    .line 403
    invoke-direct {v0, p0}, Lcom/apple/android/music/mediaapi/models/Song;-><init>(Lcom/apple/android/music/model/Song;)V

    .line 404
    .line 405
    .line 406
    return-object v0
.end method
