.class public final LAk/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAk/v$b;,
        LAk/v$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LAk/d<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LAk/D;

.field public final b:Ljava/lang/Object;

.field public final c:[Ljava/lang/Object;

.field public final d:Ljk/e$a;

.field public final e:LAk/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAk/h<",
            "Ljk/F;",
            "TT;>;"
        }
    .end annotation
.end field

.field public volatile f:Z

.field public g:Ljk/e;

.field public h:Ljava/lang/Throwable;

.field public j:Z


# direct methods
.method public constructor <init>(LAk/D;Ljava/lang/Object;[Ljava/lang/Object;Ljk/e$a;LAk/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/D;",
            "Ljava/lang/Object;",
            "[",
            "Ljava/lang/Object;",
            "Ljk/e$a;",
            "LAk/h<",
            "Ljk/F;",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/v;->a:LAk/D;

    .line 5
    .line 6
    iput-object p2, p0, LAk/v;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LAk/v;->c:[Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, LAk/v;->d:Ljk/e$a;

    .line 11
    .line 12
    iput-object p5, p0, LAk/v;->e:LAk/h;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final declared-synchronized L()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LAk/v;->j:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
.end method

.method public final a()Ljk/e;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAk/v;->a:LAk/D;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LAk/v;->c:[Ljava/lang/Object;

    .line 7
    .line 8
    array-length v2, v1

    .line 9
    iget-object v3, v0, LAk/D;->j:[LAk/z;

    .line 10
    .line 11
    array-length v4, v3

    .line 12
    if-ne v2, v4, :cond_b

    .line 13
    .line 14
    new-instance v5, LAk/C;

    .line 15
    .line 16
    iget-boolean v12, v0, LAk/D;->h:Z

    .line 17
    .line 18
    iget-boolean v13, v0, LAk/D;->i:Z

    .line 19
    .line 20
    iget-object v6, v0, LAk/D;->c:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v7, v0, LAk/D;->b:Ljk/u;

    .line 23
    .line 24
    iget-object v8, v0, LAk/D;->d:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v9, v0, LAk/D;->e:Ljk/t;

    .line 27
    .line 28
    iget-object v10, v0, LAk/D;->f:Ljk/w;

    .line 29
    .line 30
    iget-boolean v11, v0, LAk/D;->g:Z

    .line 31
    .line 32
    invoke-direct/range {v5 .. v13}, LAk/C;-><init>(Ljava/lang/String;Ljk/u;Ljava/lang/String;Ljk/t;Ljk/w;ZZZ)V

    .line 33
    .line 34
    .line 35
    iget-boolean v4, v0, LAk/D;->k:Z

    .line 36
    .line 37
    if-eqz v4, :cond_0

    .line 38
    .line 39
    add-int/lit8 v2, v2, -0x1

    .line 40
    .line 41
    :cond_0
    new-instance v4, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    .line 45
    .line 46
    const/4 v6, 0x0

    .line 47
    move v7, v6

    .line 48
    :goto_0
    if-ge v7, v2, :cond_1

    .line 49
    .line 50
    aget-object v8, v1, v7

    .line 51
    .line 52
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    aget-object v8, v3, v7

    .line 56
    .line 57
    aget-object v9, v1, v7

    .line 58
    .line 59
    invoke-virtual {v8, v5, v9}, LAk/z;->a(LAk/C;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v7, v7, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object v1, v5, LAk/C;->d:Ljk/u$a;

    .line 66
    .line 67
    const/4 v2, 0x0

    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    invoke-virtual {v1}, Ljk/u$a;->b()Ljk/u;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    iget-object v1, v5, LAk/C;->c:Ljava/lang/String;

    .line 76
    .line 77
    iget-object v3, v5, LAk/C;->b:Ljk/u;

    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    const-string v7, "link"

    .line 83
    .line 84
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3, v1}, Ljk/u;->g(Ljava/lang/String;)Ljk/u$a;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-eqz v1, :cond_3

    .line 92
    .line 93
    invoke-virtual {v1}, Ljk/u$a;->b()Ljk/u;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    goto :goto_1

    .line 98
    :cond_3
    move-object v1, v2

    .line 99
    :goto_1
    if-eqz v1, :cond_a

    .line 100
    .line 101
    :goto_2
    iget-object v3, v5, LAk/C;->k:Ljk/C;

    .line 102
    .line 103
    if-nez v3, :cond_7

    .line 104
    .line 105
    iget-object v7, v5, LAk/C;->j:Ljk/q$a;

    .line 106
    .line 107
    if-eqz v7, :cond_4

    .line 108
    .line 109
    new-instance v3, Ljk/q;

    .line 110
    .line 111
    iget-object v2, v7, Ljk/q$a;->a:Ljava/util/ArrayList;

    .line 112
    .line 113
    iget-object v6, v7, Ljk/q$a;->b:Ljava/util/ArrayList;

    .line 114
    .line 115
    invoke-direct {v3, v2, v6}, Ljk/q;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_4
    iget-object v7, v5, LAk/C;->i:Ljk/x$a;

    .line 120
    .line 121
    if-eqz v7, :cond_6

    .line 122
    .line 123
    iget-object v2, v7, Ljk/x$a;->c:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-nez v3, :cond_5

    .line 130
    .line 131
    new-instance v3, Ljk/x;

    .line 132
    .line 133
    iget-object v6, v7, Ljk/x$a;->a:Lwk/i;

    .line 134
    .line 135
    iget-object v7, v7, Ljk/x$a;->b:Ljk/w;

    .line 136
    .line 137
    invoke-static {v2}, Lkk/b;->x(Ljava/util/List;)Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-direct {v3, v6, v7, v2}, Ljk/x;-><init>(Lwk/i;Ljk/w;Ljava/util/List;)V

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 146
    .line 147
    const-string v0, "Multipart body must have at least one part."

    .line 148
    .line 149
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw p0

    .line 153
    :cond_6
    iget-boolean v7, v5, LAk/C;->h:Z

    .line 154
    .line 155
    if-eqz v7, :cond_7

    .line 156
    .line 157
    new-array v3, v6, [B

    .line 158
    .line 159
    invoke-static {v6, v2, v3}, Ljk/C$a;->a(ILjk/w;[B)Ljk/B;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    :cond_7
    :goto_3
    iget-object v2, v5, LAk/C;->g:Ljk/w;

    .line 164
    .line 165
    iget-object v6, v5, LAk/C;->f:Ljk/t$a;

    .line 166
    .line 167
    if-eqz v2, :cond_9

    .line 168
    .line 169
    if-eqz v3, :cond_8

    .line 170
    .line 171
    new-instance v7, LAk/C$a;

    .line 172
    .line 173
    invoke-direct {v7, v3, v2}, LAk/C$a;-><init>(Ljk/C;Ljk/w;)V

    .line 174
    .line 175
    .line 176
    move-object v3, v7

    .line 177
    goto :goto_4

    .line 178
    :cond_8
    const-string v7, "Content-Type"

    .line 179
    .line 180
    iget-object v2, v2, Ljk/w;->a:Ljava/lang/String;

    .line 181
    .line 182
    invoke-virtual {v6, v7, v2}, Ljk/t$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    :cond_9
    :goto_4
    iget-object v2, v5, LAk/C;->e:Ljk/A$a;

    .line 186
    .line 187
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    iput-object v1, v2, Ljk/A$a;->a:Ljk/u;

    .line 191
    .line 192
    invoke-virtual {v6}, Ljk/t$a;->e()Ljk/t;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-virtual {v2, v1}, Ljk/A$a;->e(Ljk/t;)V

    .line 197
    .line 198
    .line 199
    iget-object v1, v5, LAk/C;->a:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {v2, v1, v3}, Ljk/A$a;->f(Ljava/lang/String;Ljk/C;)V

    .line 202
    .line 203
    .line 204
    new-instance v1, LAk/p;

    .line 205
    .line 206
    iget-object v0, v0, LAk/D;->a:Ljava/lang/reflect/Method;

    .line 207
    .line 208
    iget-object v3, p0, LAk/v;->b:Ljava/lang/Object;

    .line 209
    .line 210
    invoke-direct {v1, v3, v0, v4}, LAk/p;-><init>(Ljava/lang/Object;Ljava/lang/reflect/Method;Ljava/util/ArrayList;)V

    .line 211
    .line 212
    .line 213
    const-class v0, LAk/p;

    .line 214
    .line 215
    invoke-virtual {v2, v0, v1}, Ljk/A$a;->g(Ljava/lang/Class;Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v2}, Ljk/A$a;->b()Ljk/A;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    iget-object p0, p0, LAk/v;->d:Ljk/e$a;

    .line 223
    .line 224
    invoke-interface {p0, v0}, Ljk/e$a;->a(Ljk/A;)Lnk/e;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    return-object p0

    .line 229
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 230
    .line 231
    new-instance v0, Ljava/lang/StringBuilder;

    .line 232
    .line 233
    const-string v1, "Malformed URL. Base: "

    .line 234
    .line 235
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    const-string v1, ", Relative: "

    .line 242
    .line 243
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    iget-object v1, v5, LAk/C;->c:Ljava/lang/String;

    .line 247
    .line 248
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    throw p0

    .line 259
    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 260
    .line 261
    const-string v0, "Argument count ("

    .line 262
    .line 263
    const-string v1, ") doesn\'t match expected count ("

    .line 264
    .line 265
    invoke-static {v2, v0, v1}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    array-length v1, v3

    .line 270
    const-string v2, ")"

    .line 271
    .line 272
    invoke-static {v1, v2, v0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    throw p0
.end method

.method public final b()Ljk/e;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LAk/v;->g:Ljk/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, LAk/v;->h:Ljava/lang/Throwable;

    .line 7
    .line 8
    if-eqz v0, :cond_3

    .line 9
    .line 10
    instance-of p0, v0, Ljava/io/IOException;

    .line 11
    .line 12
    if-nez p0, :cond_2

    .line 13
    .line 14
    instance-of p0, v0, Ljava/lang/RuntimeException;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    check-cast v0, Ljava/lang/RuntimeException;

    .line 19
    .line 20
    throw v0

    .line 21
    :cond_1
    check-cast v0, Ljava/lang/Error;

    .line 22
    .line 23
    throw v0

    .line 24
    :cond_2
    check-cast v0, Ljava/io/IOException;

    .line 25
    .line 26
    throw v0

    .line 27
    :cond_3
    :try_start_0
    invoke-virtual {p0}, LAk/v;->a()Ljk/e;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, LAk/v;->g:Ljk/e;
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    return-object v0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-static {v0}, LAk/K;->n(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LAk/v;->h:Ljava/lang/Throwable;

    .line 39
    .line 40
    throw v0
.end method

.method public final c(Ljk/D;)LAk/E;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljk/D;",
            ")",
            "LAk/E<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Ljk/D;->g:Ljk/F;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljk/D;->h()Ljk/D$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v1, LAk/v$c;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljk/F;->c()Ljk/w;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Ljk/F;->b()J

    .line 14
    .line 15
    .line 16
    move-result-wide v3

    .line 17
    invoke-direct {v1, v2, v3, v4}, LAk/v$c;-><init>(Ljk/w;J)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p1, Ljk/D$a;->g:Ljk/F;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljk/D$a;->a()Ljk/D;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/16 v1, 0xc8

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    iget v3, p1, Ljk/D;->d:I

    .line 30
    .line 31
    if-lt v3, v1, :cond_6

    .line 32
    .line 33
    const/16 v1, 0x12c

    .line 34
    .line 35
    if-lt v3, v1, :cond_0

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    const/16 v1, 0xcc

    .line 39
    .line 40
    const-string v4, "rawResponse must be successful response"

    .line 41
    .line 42
    if-eq v3, v1, :cond_4

    .line 43
    .line 44
    const/16 v1, 0xcd

    .line 45
    .line 46
    if-ne v3, v1, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    new-instance v1, LAk/v$b;

    .line 50
    .line 51
    invoke-direct {v1, v0}, LAk/v$b;-><init>(Ljk/F;)V

    .line 52
    .line 53
    .line 54
    :try_start_0
    iget-object p0, p0, LAk/v;->e:LAk/h;

    .line 55
    .line 56
    invoke-interface {p0, v1}, LAk/h;->convert(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p1}, Ljk/D;->c()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    new-instance v0, LAk/E;

    .line 67
    .line 68
    invoke-direct {v0, p1, p0}, LAk/E;-><init>(Ljk/D;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 73
    .line 74
    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 78
    :catch_0
    move-exception p0

    .line 79
    iget-object p1, v1, LAk/v$b;->c:Ljava/io/IOException;

    .line 80
    .line 81
    if-nez p1, :cond_3

    .line 82
    .line 83
    throw p0

    .line 84
    :cond_3
    throw p1

    .line 85
    :cond_4
    :goto_0
    invoke-virtual {v0}, Ljk/F;->close()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Ljk/D;->c()Z

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_5

    .line 93
    .line 94
    new-instance p0, LAk/E;

    .line 95
    .line 96
    invoke-direct {p0, p1, v2}, LAk/E;-><init>(Ljk/D;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    return-object p0

    .line 100
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 101
    .line 102
    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p0

    .line 106
    :cond_6
    :goto_1
    :try_start_1
    new-instance p0, Lwk/f;

    .line 107
    .line 108
    invoke-direct {p0}, Lwk/f;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, Ljk/F;->h()Lwk/h;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-interface {v1, p0}, Lwk/h;->T(Lwk/g;)J

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0}, Ljk/F;->c()Ljk/w;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {v0}, Ljk/F;->b()J

    .line 123
    .line 124
    .line 125
    move-result-wide v3

    .line 126
    new-instance v5, Ljk/E;

    .line 127
    .line 128
    invoke-direct {v5, v1, v3, v4, p0}, Ljk/E;-><init>(Ljk/w;JLwk/f;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Ljk/D;->c()Z

    .line 132
    .line 133
    .line 134
    move-result p0

    .line 135
    if-nez p0, :cond_7

    .line 136
    .line 137
    new-instance p0, LAk/E;

    .line 138
    .line 139
    invoke-direct {p0, p1, v2}, LAk/E;-><init>(Ljk/D;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Ljk/F;->close()V

    .line 143
    .line 144
    .line 145
    return-object p0

    .line 146
    :cond_7
    :try_start_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 147
    .line 148
    const-string p1, "rawResponse should not be successful response"

    .line 149
    .line 150
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 154
    :catchall_0
    move-exception p0

    .line 155
    invoke-virtual {v0}, Ljk/F;->close()V

    .line 156
    .line 157
    .line 158
    throw p0
.end method

.method public final cancel()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LAk/v;->f:Z

    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, LAk/v;->g:Ljk/e;

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, Ljk/e;->cancel()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    throw v0
.end method

.method public final clone()LAk/d;
    .locals 6

    .line 1
    new-instance v0, LAk/v;

    iget-object v2, p0, LAk/v;->b:Ljava/lang/Object;

    iget-object v3, p0, LAk/v;->c:[Ljava/lang/Object;

    iget-object v1, p0, LAk/v;->a:LAk/D;

    iget-object v4, p0, LAk/v;->d:Ljk/e$a;

    iget-object v5, p0, LAk/v;->e:LAk/h;

    invoke-direct/range {v0 .. v5}, LAk/v;-><init>(LAk/D;Ljava/lang/Object;[Ljava/lang/Object;Ljk/e$a;LAk/h;)V

    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 2
    new-instance v0, LAk/v;

    iget-object v2, p0, LAk/v;->b:Ljava/lang/Object;

    iget-object v3, p0, LAk/v;->c:[Ljava/lang/Object;

    iget-object v1, p0, LAk/v;->a:LAk/D;

    iget-object v4, p0, LAk/v;->d:Ljk/e$a;

    iget-object v5, p0, LAk/v;->e:LAk/h;

    invoke-direct/range {v0 .. v5}, LAk/v;-><init>(LAk/D;Ljava/lang/Object;[Ljava/lang/Object;Ljk/e$a;LAk/h;)V

    return-object v0
.end method

.method public final d()LAk/E;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LAk/E<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LAk/v;->j:Z

    .line 3
    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LAk/v;->j:Z

    .line 8
    .line 9
    invoke-virtual {p0}, LAk/v;->b()Ljk/e;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    iget-boolean v1, p0, LAk/v;->f:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Ljk/e;->cancel()V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-interface {v0}, Ljk/e;->d()Ljk/D;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v0}, LAk/v;->c(Ljk/D;)LAk/E;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 33
    .line 34
    const-string v1, "Already executed."

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    throw v0
.end method

.method public final isCanceled()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LAk/v;->f:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v0, p0, LAk/v;->g:Ljk/e;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, Ljk/e;->isCanceled()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    :goto_0
    monitor-exit p0

    .line 23
    return v1

    .line 24
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v0
.end method

.method public final l0(LAk/f;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/f<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LAk/v;->j:Z

    .line 3
    .line 4
    if-nez v0, :cond_3

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LAk/v;->j:Z

    .line 8
    .line 9
    iget-object v0, p0, LAk/v;->g:Ljk/e;

    .line 10
    .line 11
    iget-object v1, p0, LAk/v;->h:Ljava/lang/Throwable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    :try_start_1
    invoke-virtual {p0}, LAk/v;->a()Ljk/e;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, p0, LAk/v;->g:Ljk/e;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    move-object v0, v2

    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    :try_start_2
    invoke-static {v1}, LAk/K;->n(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, LAk/v;->h:Ljava/lang/Throwable;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_1
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    invoke-interface {p1, p0, v1}, LAk/f;->c(LAk/d;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    iget-boolean v1, p0, LAk/v;->f:Z

    .line 42
    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    invoke-interface {v0}, Ljk/e;->cancel()V

    .line 46
    .line 47
    .line 48
    :cond_2
    new-instance v1, LAk/v$a;

    .line 49
    .line 50
    invoke-direct {v1, p0, p1}, LAk/v$a;-><init>(LAk/v;LAk/f;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v1}, Ljk/e;->z0(Ljk/f;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    :try_start_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string v0, "Already executed."

    .line 60
    .line 61
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :goto_1
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 66
    throw p1
.end method

.method public final declared-synchronized u()Ljk/A;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LAk/v;->b()Ljk/e;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-interface {v0}, Ljk/e;->u()Ljk/A;

    .line 7
    .line 8
    .line 9
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit p0

    .line 11
    return-object v0

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    goto :goto_0

    .line 14
    :catch_0
    move-exception v0

    .line 15
    :try_start_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 16
    .line 17
    const-string v2, "Unable to create request."

    .line 18
    .line 19
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    throw v1

    .line 23
    :goto_0
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v0
.end method
