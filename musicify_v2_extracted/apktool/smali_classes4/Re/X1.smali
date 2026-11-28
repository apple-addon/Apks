.class public final LRe/X1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LZf/l<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LRe/O3;

.field public final synthetic b:LRe/I1;


# direct methods
.method public constructor <init>(LRe/I1;LRe/O3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/X1;->a:LRe/O3;

    .line 5
    .line 6
    iput-object p1, p0, LRe/X1;->b:LRe/I1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    iget-object v0, p0, LRe/X1;->b:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, LRe/I1;->j:Z

    .line 8
    .line 9
    iget-object v2, v0, LRe/u1;->a:LRe/R0;

    .line 10
    .line 11
    iget-object v3, v2, LRe/R0;->g:LRe/j;

    .line 12
    .line 13
    sget-object v4, LRe/I;->Y0:LRe/S;

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    invoke-virtual {v3, v5, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x2

    .line 21
    const/4 v6, 0x1

    .line 22
    if-eqz v3, :cond_3

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    iput-boolean v1, v0, LRe/I1;->H:Z

    .line 29
    .line 30
    if-eqz v3, :cond_3

    .line 31
    .line 32
    instance-of v1, p1, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    const-string v1, "garbage collected"

    .line 37
    .line 38
    invoke-virtual {v3, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const-string v7, "ServiceUnavailableException"

    .line 53
    .line 54
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    instance-of v1, p1, Ljava/lang/SecurityException;

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    const-string v1, "READ_DEVICE_CONFIG"

    .line 66
    .line 67
    invoke-virtual {v3, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_3

    .line 72
    .line 73
    const/4 v1, 0x3

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    :goto_0
    const-string v1, "Background"

    .line 76
    .line 77
    invoke-virtual {v3, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_2

    .line 82
    .line 83
    iput-boolean v6, v0, LRe/I1;->H:Z

    .line 84
    .line 85
    :cond_2
    move v1, v6

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    move v1, v4

    .line 88
    :goto_1
    sub-int/2addr v1, v6

    .line 89
    iget-object v3, p0, LRe/X1;->a:LRe/O3;

    .line 90
    .line 91
    if-eqz v1, :cond_8

    .line 92
    .line 93
    if-eq v1, v6, :cond_5

    .line 94
    .line 95
    if-eq v1, v4, :cond_4

    .line 96
    .line 97
    return-void

    .line 98
    :cond_4
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v2}, LRe/b0;->p()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-static {v2}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 115
    .line 116
    const-string v3, "registerTriggerAsync failed. Dropping URI. App ID, Throwable"

    .line 117
    .line 118
    invoke-virtual {v1, v3, v2, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, LRe/X1;->b()V

    .line 122
    .line 123
    .line 124
    iput v6, v0, LRe/I1;->k:I

    .line 125
    .line 126
    invoke-virtual {v0}, LRe/I1;->H()V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_5
    invoke-virtual {v0}, LRe/I1;->C()Ljava/util/PriorityQueue;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-virtual {p0, v3}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    iget p0, v0, LRe/I1;->k:I

    .line 138
    .line 139
    sget-object v1, LRe/I;->u0:LRe/S;

    .line 140
    .line 141
    invoke-virtual {v1, v5}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    check-cast v1, Ljava/lang/Integer;

    .line 146
    .line 147
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-le p0, v1, :cond_6

    .line 152
    .line 153
    iput v6, v0, LRe/I1;->k:I

    .line 154
    .line 155
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, LRe/b0;->p()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-static {v0}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 180
    .line 181
    const-string v1, "registerTriggerAsync failed. May try later. App ID, throwable"

    .line 182
    .line 183
    invoke-virtual {p0, v1, v0, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :cond_6
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {v1}, LRe/b0;->p()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    iget v3, v0, LRe/I1;->k:I

    .line 204
    .line 205
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    invoke-static {v3}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 222
    .line 223
    const-string v4, "registerTriggerAsync failed. App ID, delay in seconds, throwable"

    .line 224
    .line 225
    invoke-virtual {p0, v4, v1, v3, p1}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    iget p0, v0, LRe/I1;->k:I

    .line 229
    .line 230
    iget-object p1, v0, LRe/I1;->l:LRe/a2;

    .line 231
    .line 232
    if-nez p1, :cond_7

    .line 233
    .line 234
    new-instance p1, LRe/a2;

    .line 235
    .line 236
    invoke-direct {p1, v0, v2}, LRe/a2;-><init>(LRe/I1;LRe/w1;)V

    .line 237
    .line 238
    .line 239
    iput-object p1, v0, LRe/I1;->l:LRe/a2;

    .line 240
    .line 241
    :cond_7
    iget-object p1, v0, LRe/I1;->l:LRe/a2;

    .line 242
    .line 243
    int-to-long v1, p0

    .line 244
    const-wide/16 v3, 0x3e8

    .line 245
    .line 246
    mul-long/2addr v1, v3

    .line 247
    invoke-virtual {p1, v1, v2}, LRe/v;->b(J)V

    .line 248
    .line 249
    .line 250
    iget p0, v0, LRe/I1;->k:I

    .line 251
    .line 252
    shl-int/2addr p0, v6

    .line 253
    iput p0, v0, LRe/I1;->k:I

    .line 254
    .line 255
    return-void

    .line 256
    :cond_8
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 257
    .line 258
    .line 259
    move-result-object p0

    .line 260
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {v1}, LRe/b0;->p()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-static {v1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    invoke-static {p1}, LRe/m0;->m(Ljava/lang/String;)LRe/n0;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 281
    .line 282
    const-string v2, "registerTriggerAsync failed with retriable error. Will try later. App ID, throwable"

    .line 283
    .line 284
    invoke-virtual {p0, v2, v1, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    iput v6, v0, LRe/I1;->k:I

    .line 288
    .line 289
    invoke-virtual {v0}, LRe/I1;->C()Ljava/util/PriorityQueue;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    invoke-virtual {p0, v3}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    return-void
.end method

.method public final b()V
    .locals 6

    .line 1
    iget-object v0, p0, LRe/X1;->b:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, LRe/x0;->r()Landroid/util/SparseArray;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object p0, p0, LRe/X1;->a:LRe/O3;

    .line 12
    .line 13
    iget v2, p0, LRe/O3;->c:I

    .line 14
    .line 15
    iget-wide v3, p0, LRe/O3;->b:J

    .line 16
    .line 17
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v1, v2, p0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    new-array v0, v0, [I

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    new-array v2, v2, [J

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    :goto_0
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-ge v3, v4, :cond_0

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->keyAt(I)I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    aput v4, v0, v3

    .line 52
    .line 53
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Ljava/lang/Long;

    .line 58
    .line 59
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 60
    .line 61
    .line 62
    move-result-wide v4

    .line 63
    aput-wide v4, v2, v3

    .line 64
    .line 65
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_0
    new-instance v1, Landroid/os/Bundle;

    .line 69
    .line 70
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v3, "uriSources"

    .line 74
    .line 75
    invoke-virtual {v1, v3, v0}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 76
    .line 77
    .line 78
    const-string v0, "uriTimestamps"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, LRe/x0;->L:LRe/z0;

    .line 84
    .line 85
    invoke-virtual {p0, v1}, LRe/z0;->b(Landroid/os/Bundle;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object p1, p0, LRe/X1;->b:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {p1}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LRe/X1;->b()V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p1, LRe/I1;->j:Z

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput v0, p1, LRe/I1;->k:I

    .line 14
    .line 15
    invoke-virtual {p1}, LRe/u1;->j()LRe/m0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object p0, p0, LRe/X1;->a:LRe/O3;

    .line 20
    .line 21
    iget-object p0, p0, LRe/O3;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 24
    .line 25
    const-string v1, "Successfully registered trigger URI"

    .line 26
    .line 27
    invoke-virtual {v0, p0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, LRe/I1;->H()V

    .line 31
    .line 32
    .line 33
    return-void
.end method
