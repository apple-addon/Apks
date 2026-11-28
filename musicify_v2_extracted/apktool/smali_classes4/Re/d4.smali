.class public final LRe/d4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/c4;


# direct methods
.method public constructor <init>(LRe/c4;LE5/b;)V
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
    iput-object p1, p0, LRe/d4;->a:LRe/c4;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget-object p0, p0, LRe/d4;->a:LRe/c4;

    .line 2
    .line 3
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 8
    .line 9
    .line 10
    new-instance v0, LRe/C0;

    .line 11
    .line 12
    invoke-direct {v0, p0}, LRe/C0;-><init>(LRe/c4;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LRe/c4;->l:LRe/C0;

    .line 16
    .line 17
    new-instance v0, LRe/o;

    .line 18
    .line 19
    invoke-direct {v0, p0}, LRe/o;-><init>(LRe/c4;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LRe/Y3;->n()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LRe/c4;->c:LRe/o;

    .line 26
    .line 27
    invoke-virtual {p0}, LRe/c4;->Y()LRe/j;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, LRe/c4;->a:LRe/G0;

    .line 32
    .line 33
    invoke-static {v1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iput-object v1, v0, LRe/j;->d:LRe/l;

    .line 37
    .line 38
    new-instance v0, LRe/t3;

    .line 39
    .line 40
    invoke-direct {v0, p0}, LRe/t3;-><init>(LRe/c4;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, LRe/Y3;->n()V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, LRe/c4;->j:LRe/t3;

    .line 47
    .line 48
    new-instance v0, LRe/s4;

    .line 49
    .line 50
    invoke-direct {v0, p0}, LRe/Y3;-><init>(LRe/c4;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0}, LRe/Y3;->n()V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, LRe/c4;->f:LRe/s4;

    .line 57
    .line 58
    new-instance v0, LRe/A2;

    .line 59
    .line 60
    invoke-direct {v0, p0}, LRe/Y3;-><init>(LRe/c4;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, LRe/Y3;->n()V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, LRe/c4;->h:LRe/A2;

    .line 67
    .line 68
    new-instance v0, LRe/Q3;

    .line 69
    .line 70
    invoke-direct {v0, p0}, LRe/Q3;-><init>(LRe/c4;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, LRe/Y3;->n()V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, LRe/c4;->e:LRe/Q3;

    .line 77
    .line 78
    new-instance v0, LRe/v0;

    .line 79
    .line 80
    invoke-direct {v0, p0}, LRe/v0;-><init>(LRe/c4;)V

    .line 81
    .line 82
    .line 83
    iput-object v0, p0, LRe/c4;->d:LRe/v0;

    .line 84
    .line 85
    iget v0, p0, LRe/c4;->T:I

    .line 86
    .line 87
    iget v1, p0, LRe/c4;->U:I

    .line 88
    .line 89
    if-eq v0, v1, :cond_0

    .line 90
    .line 91
    invoke-virtual {p0}, LRe/c4;->j()LRe/m0;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iget v1, p0, LRe/c4;->T:I

    .line 96
    .line 97
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    iget v2, p0, LRe/c4;->U:I

    .line 102
    .line 103
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 108
    .line 109
    const-string v3, "Not all upload components initialized"

    .line 110
    .line 111
    invoke-virtual {v0, v3, v1, v2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_0
    iget-object v0, p0, LRe/c4;->y:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 115
    .line 116
    const/4 v1, 0x1

    .line 117
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, LRe/c4;->k()LRe/O0;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 128
    .line 129
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0}, LRe/o;->y0()V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, LRe/c4;->c:LRe/o;

    .line 136
    .line 137
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0}, LRe/Y3;->m()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0}, LRe/o;->U()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    const-wide/16 v2, 0x0

    .line 151
    .line 152
    if-eqz v1, :cond_2

    .line 153
    .line 154
    sget-object v1, LRe/I;->t0:LRe/S;

    .line 155
    .line 156
    const/4 v4, 0x0

    .line 157
    invoke-virtual {v1, v4}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    check-cast v5, Ljava/lang/Long;

    .line 162
    .line 163
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 164
    .line 165
    .line 166
    move-result-wide v5

    .line 167
    cmp-long v5, v5, v2

    .line 168
    .line 169
    if-nez v5, :cond_1

    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_1
    invoke-virtual {v0}, LRe/o;->p()Landroid/database/sqlite/SQLiteDatabase;

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    iget-object v6, v0, LRe/u1;->a:LRe/R0;

    .line 177
    .line 178
    iget-object v6, v6, LRe/R0;->H:Lse/a;

    .line 179
    .line 180
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 184
    .line 185
    .line 186
    move-result-wide v6

    .line 187
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-virtual {v1, v4}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    filled-new-array {v6, v1}, [Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    const-string v4, "trigger_uris"

    .line 204
    .line 205
    const-string v6, "abs(timestamp_millis - ?) > cast(? as integer)"

    .line 206
    .line 207
    invoke-virtual {v5, v4, v6, v1}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    if-lez v1, :cond_2

    .line 212
    .line 213
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 222
    .line 223
    const-string v4, "Deleted stale trigger uris. rowsDeleted"

    .line 224
    .line 225
    invoke-virtual {v0, v1, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    :cond_2
    :goto_0
    iget-object v0, p0, LRe/c4;->j:LRe/t3;

    .line 229
    .line 230
    iget-object v0, v0, LRe/t3;->h:LRe/y0;

    .line 231
    .line 232
    invoke-virtual {v0}, LRe/y0;->a()J

    .line 233
    .line 234
    .line 235
    move-result-wide v0

    .line 236
    cmp-long v0, v0, v2

    .line 237
    .line 238
    if-nez v0, :cond_3

    .line 239
    .line 240
    iget-object v0, p0, LRe/c4;->j:LRe/t3;

    .line 241
    .line 242
    iget-object v0, v0, LRe/t3;->h:LRe/y0;

    .line 243
    .line 244
    invoke-virtual {p0}, LRe/c4;->b()Lse/a;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    .line 250
    .line 251
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 252
    .line 253
    .line 254
    move-result-wide v1

    .line 255
    invoke-virtual {v0, v1, v2}, LRe/y0;->b(J)V

    .line 256
    .line 257
    .line 258
    :cond_3
    invoke-virtual {p0}, LRe/c4;->K()V

    .line 259
    .line 260
    .line 261
    return-void
.end method
