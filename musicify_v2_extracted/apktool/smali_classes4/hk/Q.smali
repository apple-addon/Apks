.class public final Lhk/Q;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lhk/a;

.field public final b:Z

.field public c:I


# direct methods
.method public constructor <init>(Lgk/i;Lhk/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lhk/Q;->a:Lhk/a;

    .line 5
    .line 6
    iget-boolean p1, p1, Lgk/i;->c:Z

    .line 7
    .line 8
    iput-boolean p1, p0, Lhk/Q;->b:Z

    .line 9
    .line 10
    return-void
.end method

.method public static final a(Lhk/Q;Lai/b;Lgi/a;)Ljava/lang/Object;
    .locals 12

    .line 1
    instance-of v0, p2, Lhk/P;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lhk/P;

    .line 7
    .line 8
    iget v1, v0, Lhk/P;->g:I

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
    iput v1, v0, Lhk/P;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lhk/P;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lhk/P;-><init>(Lhk/Q;Lgi/a;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lhk/P;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lhk/P;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x6

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x7

    .line 35
    const/4 v7, 0x4

    .line 36
    const/4 v8, 0x1

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    if-ne v2, v8, :cond_1

    .line 40
    .line 41
    iget-object p0, v0, Lhk/P;->d:Ljava/lang/String;

    .line 42
    .line 43
    iget-object p1, v0, Lhk/P;->c:Ljava/util/LinkedHashMap;

    .line 44
    .line 45
    iget-object v2, v0, Lhk/P;->b:Lhk/Q;

    .line 46
    .line 47
    iget-object v9, v0, Lhk/P;->a:Lai/b;

    .line 48
    .line 49
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    move-object v11, v0

    .line 53
    move-object v0, p1

    .line 54
    move-object p1, v9

    .line 55
    :goto_1
    move-object v9, v11

    .line 56
    goto :goto_4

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
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p2, p0, Lhk/Q;->a:Lhk/a;

    .line 69
    .line 70
    invoke-virtual {p2, v4}, Lhk/a;->g(B)B

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    invoke-virtual {p2}, Lhk/a;->w()B

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-eq v9, v7, :cond_a

    .line 79
    .line 80
    new-instance p2, Ljava/util/LinkedHashMap;

    .line 81
    .line 82
    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 83
    .line 84
    .line 85
    :goto_2
    iget-object v9, p0, Lhk/Q;->a:Lhk/a;

    .line 86
    .line 87
    invoke-virtual {v9}, Lhk/a;->c()Z

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    if-eqz v10, :cond_7

    .line 92
    .line 93
    iget-boolean v2, p0, Lhk/Q;->b:Z

    .line 94
    .line 95
    if-eqz v2, :cond_3

    .line 96
    .line 97
    invoke-virtual {v9}, Lhk/a;->l()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    goto :goto_3

    .line 102
    :cond_3
    invoke-virtual {v9}, Lhk/a;->j()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    :goto_3
    const/4 v10, 0x5

    .line 107
    invoke-virtual {v9, v10}, Lhk/a;->g(B)B

    .line 108
    .line 109
    .line 110
    sget-object v9, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    iput-object p1, v0, Lhk/P;->a:Lai/b;

    .line 113
    .line 114
    iput-object p0, v0, Lhk/P;->b:Lhk/Q;

    .line 115
    .line 116
    iput-object p2, v0, Lhk/P;->c:Ljava/util/LinkedHashMap;

    .line 117
    .line 118
    iput-object v2, v0, Lhk/P;->d:Ljava/lang/String;

    .line 119
    .line 120
    iput v8, v0, Lhk/P;->g:I

    .line 121
    .line 122
    invoke-virtual {p1, v9, v0}, Lai/b;->a(Lkotlin/Unit;Lhk/P;)Lfi/a;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    if-ne v9, v1, :cond_4

    .line 127
    .line 128
    return-object v1

    .line 129
    :cond_4
    move-object v11, v2

    .line 130
    move-object v2, p0

    .line 131
    move-object p0, v11

    .line 132
    move-object v11, v0

    .line 133
    move-object v0, p2

    .line 134
    move-object p2, v9

    .line 135
    goto :goto_1

    .line 136
    :goto_4
    check-cast p2, Lgk/l;

    .line 137
    .line 138
    invoke-interface {v0, p0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    iget-object p0, v2, Lhk/Q;->a:Lhk/a;

    .line 142
    .line 143
    invoke-virtual {p0}, Lhk/a;->f()B

    .line 144
    .line 145
    .line 146
    move-result p0

    .line 147
    if-eq p0, v7, :cond_6

    .line 148
    .line 149
    if-ne p0, v6, :cond_5

    .line 150
    .line 151
    move-object p2, v2

    .line 152
    move v2, p0

    .line 153
    move-object p0, p2

    .line 154
    move-object p2, v0

    .line 155
    goto :goto_5

    .line 156
    :cond_5
    iget-object p0, v2, Lhk/Q;->a:Lhk/a;

    .line 157
    .line 158
    const-string p1, "Expected end of the object or comma"

    .line 159
    .line 160
    invoke-static {p0, p1, v3, v5, v4}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    throw v5

    .line 164
    :cond_6
    move-object p2, v2

    .line 165
    move v2, p0

    .line 166
    move-object p0, p2

    .line 167
    move-object p2, v0

    .line 168
    move-object v0, v9

    .line 169
    goto :goto_2

    .line 170
    :cond_7
    :goto_5
    iget-object p0, p0, Lhk/Q;->a:Lhk/a;

    .line 171
    .line 172
    if-ne v2, v4, :cond_8

    .line 173
    .line 174
    invoke-virtual {p0, v6}, Lhk/a;->g(B)B

    .line 175
    .line 176
    .line 177
    goto :goto_6

    .line 178
    :cond_8
    if-eq v2, v7, :cond_9

    .line 179
    .line 180
    :goto_6
    new-instance p0, Lgk/y;

    .line 181
    .line 182
    invoke-direct {p0, p2}, Lgk/y;-><init>(Ljava/util/Map;)V

    .line 183
    .line 184
    .line 185
    return-object p0

    .line 186
    :cond_9
    const-string p1, "object"

    .line 187
    .line 188
    invoke-static {p0, p1}, LO1/q;->l(Lhk/a;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw v5

    .line 192
    :cond_a
    const-string p0, "Unexpected leading comma"

    .line 193
    .line 194
    invoke-static {p2, p0, v3, v5, v4}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 195
    .line 196
    .line 197
    throw v5
.end method


# virtual methods
.method public final b()Lgk/l;
    .locals 9

    .line 1
    iget-object v0, p0, Lhk/Q;->a:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lhk/a;->w()B

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v2}, Lhk/Q;->d(Z)Lgk/B;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    const/4 v3, 0x0

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, v3}, Lhk/Q;->d(Z)Lgk/B;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    const/4 v4, 0x6

    .line 24
    const/4 v5, 0x0

    .line 25
    if-ne v1, v4, :cond_f

    .line 26
    .line 27
    iget v1, p0, Lhk/Q;->c:I

    .line 28
    .line 29
    add-int/2addr v1, v2

    .line 30
    iput v1, p0, Lhk/Q;->c:I

    .line 31
    .line 32
    const/16 v2, 0xc8

    .line 33
    .line 34
    if-ne v1, v2, :cond_7

    .line 35
    .line 36
    new-instance v0, Lhk/O;

    .line 37
    .line 38
    invoke-direct {v0, p0, v5}, Lhk/O;-><init>(Lhk/Q;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    sget-object v2, Lai/a;->a:Lfi/a;

    .line 44
    .line 45
    const-string v2, "<this>"

    .line 46
    .line 47
    new-instance v6, Lai/c;

    .line 48
    .line 49
    invoke-direct {v6}, Lai/b;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object v0, v6, Lai/c;->a:Lhk/O;

    .line 53
    .line 54
    iput-object v1, v6, Lai/c;->b:Lkotlin/Unit;

    .line 55
    .line 56
    iput-object v6, v6, Lai/c;->c:Lkotlin/coroutines/Continuation;

    .line 57
    .line 58
    sget-object v1, Lai/a;->a:Lfi/a;

    .line 59
    .line 60
    iput-object v1, v6, Lai/c;->d:Ljava/lang/Object;

    .line 61
    .line 62
    :cond_2
    :goto_0
    iget-object v0, v6, Lai/c;->d:Ljava/lang/Object;

    .line 63
    .line 64
    iget-object v3, v6, Lai/c;->c:Lkotlin/coroutines/Continuation;

    .line 65
    .line 66
    if-nez v3, :cond_3

    .line 67
    .line 68
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    check-cast v0, Lgk/l;

    .line 72
    .line 73
    goto/16 :goto_6

    .line 74
    .line 75
    :cond_3
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-eqz v4, :cond_6

    .line 80
    .line 81
    :try_start_0
    iget-object v0, v6, Lai/c;->a:Lhk/O;

    .line 82
    .line 83
    iget-object v4, v6, Lai/c;->b:Lkotlin/Unit;

    .line 84
    .line 85
    const/4 v5, 0x3

    .line 86
    if-nez v0, :cond_5

    .line 87
    .line 88
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {v3}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    sget-object v8, Lei/f;->a:Lei/f;

    .line 96
    .line 97
    if-ne v7, v8, :cond_4

    .line 98
    .line 99
    new-instance v7, Lfi/d;

    .line 100
    .line 101
    invoke-direct {v7, v3}, Lfi/d;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_4
    new-instance v8, Lfi/e;

    .line 106
    .line 107
    invoke-direct {v8, v3, v7}, Lfi/e;-><init>(Lkotlin/coroutines/Continuation;Lei/e;)V

    .line 108
    .line 109
    .line 110
    move-object v7, v8

    .line 111
    :goto_1
    invoke-static {v5, v0}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v6, v4, v7}, Lhk/O;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    goto :goto_2

    .line 119
    :cond_5
    invoke-static {v5, v0}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v6, v4, v3}, Lhk/O;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    :goto_2
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 127
    .line 128
    if-eq v0, v4, :cond_2

    .line 129
    .line 130
    invoke-interface {v3, v0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    goto :goto_0

    .line 134
    :catchall_0
    move-exception v0

    .line 135
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-interface {v3, v0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_6
    iput-object v1, v6, Lai/c;->d:Ljava/lang/Object;

    .line 144
    .line 145
    invoke-interface {v3, v0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_7
    invoke-virtual {v0, v4}, Lhk/a;->g(B)B

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    invoke-virtual {v0}, Lhk/a;->w()B

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    const/4 v6, 0x4

    .line 158
    if-eq v2, v6, :cond_e

    .line 159
    .line 160
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 161
    .line 162
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 163
    .line 164
    .line 165
    :cond_8
    invoke-virtual {v0}, Lhk/a;->c()Z

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    const/4 v8, 0x7

    .line 170
    if-eqz v7, :cond_b

    .line 171
    .line 172
    iget-boolean v1, p0, Lhk/Q;->b:Z

    .line 173
    .line 174
    if-eqz v1, :cond_9

    .line 175
    .line 176
    invoke-virtual {v0}, Lhk/a;->l()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    goto :goto_3

    .line 181
    :cond_9
    invoke-virtual {v0}, Lhk/a;->j()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    :goto_3
    const/4 v7, 0x5

    .line 186
    invoke-virtual {v0, v7}, Lhk/a;->g(B)B

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, Lhk/Q;->b()Lgk/l;

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    invoke-interface {v2, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v0}, Lhk/a;->f()B

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    if-eq v1, v6, :cond_8

    .line 201
    .line 202
    if-ne v1, v8, :cond_a

    .line 203
    .line 204
    goto :goto_4

    .line 205
    :cond_a
    const-string p0, "Expected end of the object or comma"

    .line 206
    .line 207
    invoke-static {v0, p0, v3, v5, v4}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 208
    .line 209
    .line 210
    throw v5

    .line 211
    :cond_b
    :goto_4
    if-ne v1, v4, :cond_c

    .line 212
    .line 213
    invoke-virtual {v0, v8}, Lhk/a;->g(B)B

    .line 214
    .line 215
    .line 216
    goto :goto_5

    .line 217
    :cond_c
    if-eq v1, v6, :cond_d

    .line 218
    .line 219
    :goto_5
    new-instance v0, Lgk/y;

    .line 220
    .line 221
    invoke-direct {v0, v2}, Lgk/y;-><init>(Ljava/util/Map;)V

    .line 222
    .line 223
    .line 224
    :goto_6
    iget v1, p0, Lhk/Q;->c:I

    .line 225
    .line 226
    add-int/lit8 v1, v1, -0x1

    .line 227
    .line 228
    iput v1, p0, Lhk/Q;->c:I

    .line 229
    .line 230
    return-object v0

    .line 231
    :cond_d
    const-string p0, "object"

    .line 232
    .line 233
    invoke-static {v0, p0}, LO1/q;->l(Lhk/a;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw v5

    .line 237
    :cond_e
    const-string p0, "Unexpected leading comma"

    .line 238
    .line 239
    invoke-static {v0, p0, v3, v5, v4}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 240
    .line 241
    .line 242
    throw v5

    .line 243
    :cond_f
    const/16 v2, 0x8

    .line 244
    .line 245
    if-ne v1, v2, :cond_10

    .line 246
    .line 247
    invoke-virtual {p0}, Lhk/Q;->c()Lgk/d;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    return-object p0

    .line 252
    :cond_10
    invoke-static {v1}, LRe/e;->e(B)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    const-string v1, "Cannot read Json element because of unexpected "

    .line 257
    .line 258
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    invoke-static {v0, p0, v3, v5, v4}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 263
    .line 264
    .line 265
    throw v5
.end method

.method public final c()Lgk/d;
    .locals 8

    .line 1
    iget-object v0, p0, Lhk/Q;->a:Lhk/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lhk/a;->f()B

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Lhk/a;->w()B

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x4

    .line 14
    if-eq v2, v5, :cond_6

    .line 15
    .line 16
    new-instance v2, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lhk/a;->c()Z

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    const/16 v7, 0x9

    .line 26
    .line 27
    if-eqz v6, :cond_3

    .line 28
    .line 29
    invoke-virtual {p0}, Lhk/Q;->b()Lgk/l;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Lhk/a;->f()B

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eq v1, v5, :cond_0

    .line 41
    .line 42
    if-ne v1, v7, :cond_1

    .line 43
    .line 44
    const/4 v6, 0x1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move v6, v3

    .line 47
    :goto_1
    iget v7, v0, Lhk/a;->a:I

    .line 48
    .line 49
    if-eqz v6, :cond_2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const-string p0, "Expected end of the array or comma"

    .line 53
    .line 54
    invoke-static {v0, p0, v7, v4, v5}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 55
    .line 56
    .line 57
    throw v4

    .line 58
    :cond_3
    const/16 p0, 0x8

    .line 59
    .line 60
    if-ne v1, p0, :cond_4

    .line 61
    .line 62
    invoke-virtual {v0, v7}, Lhk/a;->g(B)B

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    if-eq v1, v5, :cond_5

    .line 67
    .line 68
    :goto_2
    new-instance p0, Lgk/d;

    .line 69
    .line 70
    invoke-direct {p0, v2}, Lgk/d;-><init>(Ljava/util/List;)V

    .line 71
    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_5
    const-string p0, "array"

    .line 75
    .line 76
    invoke-static {v0, p0}, LO1/q;->l(Lhk/a;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw v4

    .line 80
    :cond_6
    const-string p0, "Unexpected leading comma"

    .line 81
    .line 82
    const/4 v1, 0x6

    .line 83
    invoke-static {v0, p0, v3, v4, v1}, Lhk/a;->r(Lhk/a;Ljava/lang/String;ILjava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    throw v4
.end method

.method public final d(Z)Lgk/B;
    .locals 2

    .line 1
    iget-object v0, p0, Lhk/Q;->a:Lhk/a;

    .line 2
    .line 3
    iget-boolean p0, p0, Lhk/Q;->b:Z

    .line 4
    .line 5
    if-nez p0, :cond_1

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Lhk/a;->j()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lhk/a;->l()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :goto_1
    if-nez p1, :cond_2

    .line 20
    .line 21
    const-string v0, "null"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_2
    new-instance v0, Lgk/t;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {v0, p0, p1, v1}, Lgk/t;-><init>(Ljava/io/Serializable;ZLdk/e;)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method
