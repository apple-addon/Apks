.class public abstract Lzd/l;
.super Lzd/T;
.source "MusicApp"

# interfaces
.implements Lxd/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzd/T<",
        "TT;>;",
        "Lxd/h;"
    }
.end annotation


# instance fields
.field public final c:Ljava/lang/Boolean;

.field public final d:Ljava/text/DateFormat;

.field public final e:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/text/DateFormat;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/Boolean;Ljava/text/DateFormat;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Boolean;",
            "Ljava/text/DateFormat;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lzd/l;->c:Ljava/lang/Boolean;

    .line 5
    .line 6
    iput-object p3, p0, Lzd/l;->d:Ljava/text/DateFormat;

    .line 7
    .line 8
    if-nez p3, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 15
    .line 16
    .line 17
    :goto_0
    iput-object p1, p0, Lzd/l;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Lod/c;",
            ")",
            "Lod/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Lzd/U;->k(Lod/w;Lod/c;Ljava/lang/Class;)Lhd/i$d;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    goto/16 :goto_3

    .line 10
    .line 11
    :cond_0
    iget-object v1, p2, Lhd/i$d;->b:Lhd/i$c;

    .line 12
    .line 13
    invoke-virtual {v1}, Lhd/i$c;->a()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p0, p1, v3}, Lzd/l;->q(Ljava/lang/Boolean;Ljava/text/DateFormat;)Lzd/l;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    iget-object v2, p2, Lhd/i$d;->d:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v4, p2, Lhd/i$d;->c:Ljava/util/Locale;

    .line 30
    .line 31
    iget-object v5, p1, Lod/w;->a:Lod/u;

    .line 32
    .line 33
    iget-object v6, p2, Lhd/i$d;->a:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v6, :cond_6

    .line 36
    .line 37
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-lez v7, :cond_6

    .line 42
    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iget-object p1, v5, Lqd/f;->b:Lqd/a;

    .line 47
    .line 48
    iget-object v4, p1, Lqd/a;->e:Ljava/util/Locale;

    .line 49
    .line 50
    :goto_0
    new-instance p1, Ljava/text/SimpleDateFormat;

    .line 51
    .line 52
    invoke-direct {p1, v6, v4}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2}, Lhd/i$d;->c()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_5

    .line 60
    .line 61
    iget-object v0, p2, Lhd/i$d;->g:Ljava/util/TimeZone;

    .line 62
    .line 63
    if-nez v0, :cond_4

    .line 64
    .line 65
    if-nez v2, :cond_3

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {v2}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iput-object v3, p2, Lhd/i$d;->g:Ljava/util/TimeZone;

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    move-object v3, v0

    .line 76
    goto :goto_1

    .line 77
    :cond_5
    iget-object p2, v5, Lqd/f;->b:Lqd/a;

    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    sget-object v3, Lqd/a;->g:Ljava/util/TimeZone;

    .line 83
    .line 84
    :goto_1
    invoke-virtual {p1, v3}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 85
    .line 86
    .line 87
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-virtual {p0, p2, p1}, Lzd/l;->q(Ljava/lang/Boolean;Ljava/text/DateFormat;)Lzd/l;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_6
    const/4 v6, 0x0

    .line 95
    const/4 v7, 0x1

    .line 96
    if-eqz v4, :cond_7

    .line 97
    .line 98
    move v8, v7

    .line 99
    goto :goto_2

    .line 100
    :cond_7
    move v8, v6

    .line 101
    :goto_2
    invoke-virtual {p2}, Lhd/i$d;->c()Z

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    sget-object v10, Lhd/i$c;->STRING:Lhd/i$c;

    .line 106
    .line 107
    if-ne v1, v10, :cond_8

    .line 108
    .line 109
    move v6, v7

    .line 110
    :cond_8
    if-nez v8, :cond_9

    .line 111
    .line 112
    if-nez v9, :cond_9

    .line 113
    .line 114
    if-nez v6, :cond_9

    .line 115
    .line 116
    :goto_3
    return-object p0

    .line 117
    :cond_9
    iget-object v1, v5, Lqd/f;->b:Lqd/a;

    .line 118
    .line 119
    iget-object v1, v1, Lqd/a;->d:Ljava/text/DateFormat;

    .line 120
    .line 121
    instance-of v5, v1, LBd/r;

    .line 122
    .line 123
    if-eqz v5, :cond_11

    .line 124
    .line 125
    check-cast v1, LBd/r;

    .line 126
    .line 127
    if-eqz v4, :cond_b

    .line 128
    .line 129
    iget-object p1, v1, LBd/r;->b:Ljava/util/Locale;

    .line 130
    .line 131
    invoke-virtual {v4, p1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-eqz p1, :cond_a

    .line 136
    .line 137
    goto :goto_4

    .line 138
    :cond_a
    new-instance p1, LBd/r;

    .line 139
    .line 140
    iget-object v0, v1, LBd/r;->a:Ljava/util/TimeZone;

    .line 141
    .line 142
    iget-object v1, v1, LBd/r;->c:Ljava/lang/Boolean;

    .line 143
    .line 144
    invoke-direct {p1, v0, v4, v1}, LBd/r;-><init>(Ljava/util/TimeZone;Ljava/util/Locale;Ljava/lang/Boolean;)V

    .line 145
    .line 146
    .line 147
    move-object v1, p1

    .line 148
    :cond_b
    :goto_4
    invoke-virtual {p2}, Lhd/i$d;->c()Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_10

    .line 153
    .line 154
    iget-object p1, p2, Lhd/i$d;->g:Ljava/util/TimeZone;

    .line 155
    .line 156
    if-nez p1, :cond_d

    .line 157
    .line 158
    if-nez v2, :cond_c

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_c
    invoke-static {v2}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    iput-object v3, p2, Lhd/i$d;->g:Ljava/util/TimeZone;

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_d
    move-object v3, p1

    .line 169
    :goto_5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    if-nez v3, :cond_e

    .line 173
    .line 174
    sget-object v3, LBd/r;->j:Ljava/util/TimeZone;

    .line 175
    .line 176
    :cond_e
    iget-object p1, v1, LBd/r;->a:Ljava/util/TimeZone;

    .line 177
    .line 178
    if-eq v3, p1, :cond_10

    .line 179
    .line 180
    invoke-virtual {v3, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    if-eqz p1, :cond_f

    .line 185
    .line 186
    goto :goto_6

    .line 187
    :cond_f
    new-instance p1, LBd/r;

    .line 188
    .line 189
    iget-object p2, v1, LBd/r;->c:Ljava/lang/Boolean;

    .line 190
    .line 191
    iget-object v0, v1, LBd/r;->b:Ljava/util/Locale;

    .line 192
    .line 193
    invoke-direct {p1, v3, v0, p2}, LBd/r;-><init>(Ljava/util/TimeZone;Ljava/util/Locale;Ljava/lang/Boolean;)V

    .line 194
    .line 195
    .line 196
    move-object v1, p1

    .line 197
    :cond_10
    :goto_6
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 198
    .line 199
    invoke-virtual {p0, p1, v1}, Lzd/l;->q(Ljava/lang/Boolean;Ljava/text/DateFormat;)Lzd/l;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    return-object p0

    .line 204
    :cond_11
    instance-of v5, v1, Ljava/text/SimpleDateFormat;

    .line 205
    .line 206
    if-nez v5, :cond_13

    .line 207
    .line 208
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    const-string p2, "Configured `DateFormat` ("

    .line 217
    .line 218
    const-string v1, ") not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`"

    .line 219
    .line 220
    invoke-static {p2, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    if-nez v0, :cond_12

    .line 225
    .line 226
    goto :goto_7

    .line 227
    :cond_12
    invoke-virtual {p1}, Lod/w;->o()LAd/n;

    .line 228
    .line 229
    .line 230
    move-result-object p2

    .line 231
    sget-object v1, LAd/n;->d:LAd/m;

    .line 232
    .line 233
    invoke-virtual {p2, v3, v0, v1}, LAd/n;->b(LAd/c;Ljava/lang/reflect/Type;LAd/m;)Lod/g;

    .line 234
    .line 235
    .line 236
    :goto_7
    invoke-virtual {p1, p0}, Lod/w;->u(Ljava/lang/String;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    throw v3

    .line 240
    :cond_13
    check-cast v1, Ljava/text/SimpleDateFormat;

    .line 241
    .line 242
    if-eqz v8, :cond_14

    .line 243
    .line 244
    new-instance p1, Ljava/text/SimpleDateFormat;

    .line 245
    .line 246
    invoke-virtual {v1}, Ljava/text/SimpleDateFormat;->toPattern()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-direct {p1, v0, v4}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 251
    .line 252
    .line 253
    goto :goto_8

    .line 254
    :cond_14
    invoke-virtual {v1}, Ljava/text/SimpleDateFormat;->clone()Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    check-cast p1, Ljava/text/SimpleDateFormat;

    .line 259
    .line 260
    :goto_8
    iget-object v0, p2, Lhd/i$d;->g:Ljava/util/TimeZone;

    .line 261
    .line 262
    if-nez v0, :cond_16

    .line 263
    .line 264
    if-nez v2, :cond_15

    .line 265
    .line 266
    goto :goto_9

    .line 267
    :cond_15
    invoke-static {v2}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 268
    .line 269
    .line 270
    move-result-object v3

    .line 271
    iput-object v3, p2, Lhd/i$d;->g:Ljava/util/TimeZone;

    .line 272
    .line 273
    goto :goto_9

    .line 274
    :cond_16
    move-object v3, v0

    .line 275
    :goto_9
    if-eqz v3, :cond_17

    .line 276
    .line 277
    invoke-virtual {p1}, Ljava/text/DateFormat;->getTimeZone()Ljava/util/TimeZone;

    .line 278
    .line 279
    .line 280
    move-result-object p2

    .line 281
    invoke-virtual {v3, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result p2

    .line 285
    if-nez p2, :cond_17

    .line 286
    .line 287
    invoke-virtual {p1, v3}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 288
    .line 289
    .line 290
    :cond_17
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 291
    .line 292
    invoke-virtual {p0, p2, p1}, Lzd/l;->q(Ljava/lang/Boolean;Ljava/text/DateFormat;)Lzd/l;

    .line 293
    .line 294
    .line 295
    move-result-object p0

    .line 296
    return-object p0
.end method

.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final o(Lod/w;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lzd/l;->c:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    iget-object v0, p0, Lzd/l;->d:Ljava/text/DateFormat;

    .line 11
    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    sget-object p0, Lod/v;->WRITE_DATES_AS_TIMESTAMPS:Lod/v;

    .line 17
    .line 18
    iget-object p1, p1, Lod/w;->a:Lod/u;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lod/u;->j(Lod/v;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    iget-object p0, p0, Lzd/U;->a:Ljava/lang/Class;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string v0, "Null SerializerProvider passed for "

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1

    .line 43
    :cond_2
    const/4 p0, 0x0

    .line 44
    return p0
.end method

.method public final p(Ljava/util/Date;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lzd/l;->d:Ljava/text/DateFormat;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lod/v;->WRITE_DATES_AS_TIMESTAMPS:Lod/v;

    .line 9
    .line 10
    iget-object v0, p3, Lod/w;->a:Lod/u;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lod/u;->j(Lod/v;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    .line 19
    .line 20
    .line 21
    move-result-wide p0

    .line 22
    invoke-virtual {p2, p0, p1}, Lcom/fasterxml/jackson/core/f;->v(J)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-virtual {p3}, Lod/w;->g()Ljava/text/DateFormat;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {p0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->o0(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    iget-object p0, p0, Lzd/l;->e:Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    .line 40
    const/4 p3, 0x0

    .line 41
    invoke-virtual {p0, p3}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/text/DateFormat;

    .line 46
    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/text/DateFormat;->clone()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    move-object v1, v0

    .line 54
    check-cast v1, Ljava/text/DateFormat;

    .line 55
    .line 56
    :cond_2
    invoke-virtual {v1, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/f;->o0(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    invoke-virtual {p0, p3, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_4

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    :goto_0
    return-void
.end method

.method public abstract q(Ljava/lang/Boolean;Ljava/text/DateFormat;)Lzd/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            "Ljava/text/DateFormat;",
            ")",
            "Lzd/l<",
            "TT;>;"
        }
    .end annotation
.end method
