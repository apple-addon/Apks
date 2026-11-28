.class public final Lcom/google/protobuf/I$f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/I$f$f;,
        Lcom/google/protobuf/I$f$i;,
        Lcom/google/protobuf/I$f$j;,
        Lcom/google/protobuf/I$f$d;,
        Lcom/google/protobuf/I$f$g;,
        Lcom/google/protobuf/I$f$b;,
        Lcom/google/protobuf/I$f$e;,
        Lcom/google/protobuf/I$f$h;,
        Lcom/google/protobuf/I$f$c;,
        Lcom/google/protobuf/I$f$a;
    }
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/q$b;

.field public final b:[Lcom/google/protobuf/I$f$a;

.field public c:[Ljava/lang/String;

.field public final d:[Lcom/google/protobuf/I$f$c;

.field public volatile e:Z


# direct methods
.method public constructor <init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/I$f;->a:Lcom/google/protobuf/q$b;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    new-array p2, p2, [Lcom/google/protobuf/I$f$a;

    .line 17
    .line 18
    iput-object p2, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/google/protobuf/q$b;->u()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    new-array p1, p1, [Lcom/google/protobuf/I$f$c;

    .line 29
    .line 30
    iput-object p1, p0, Lcom/google/protobuf/I$f;->d:[Lcom/google/protobuf/I$f$c;

    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    iput-boolean p1, p0, Lcom/google/protobuf/I$f;->e:Z

    .line 34
    .line 35
    return-void
.end method

.method public static a(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$f$c;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/google/protobuf/q$k;->e:Lcom/google/protobuf/q$b;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/protobuf/I$f;->a:Lcom/google/protobuf/q$b;

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/protobuf/I$f;->d:[Lcom/google/protobuf/I$f$c;

    .line 11
    .line 12
    iget p1, p1, Lcom/google/protobuf/q$k;->a:I

    .line 13
    .line 14
    aget-object p0, p0, p1

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 18
    .line 19
    const-string p1, "OneofDescriptor does not match message type."

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method

.method public static b(Lcom/google/protobuf/I$f;Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$f$a;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/google/protobuf/I$f;->a:Lcom/google/protobuf/q$b;

    .line 7
    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 19
    .line 20
    iget p1, p1, Lcom/google/protobuf/q$g;->a:I

    .line 21
    .line 22
    aget-object p0, p0, p1

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    const-string p1, "This type does not have extensions."

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0

    .line 33
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    const-string p1, "FieldDescriptor does not match message type."

    .line 36
    .line 37
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0
.end method


# virtual methods
.method public final c(Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/google/protobuf/I$f;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lcom/google/protobuf/I$f;->e:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto/16 :goto_3

    .line 15
    .line 16
    :cond_1
    iget-object v0, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 17
    .line 18
    array-length v0, v0

    .line 19
    const/4 v7, 0x0

    .line 20
    move v8, v7

    .line 21
    :goto_0
    const/4 v9, 0x0

    .line 22
    if-ge v8, v0, :cond_a

    .line 23
    .line 24
    iget-object v1, p0, Lcom/google/protobuf/I$f;->a:Lcom/google/protobuf/q$b;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/google/protobuf/q$b;->s()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    move-object v2, v1

    .line 35
    check-cast v2, Lcom/google/protobuf/q$g;

    .line 36
    .line 37
    iget-object v1, v2, Lcom/google/protobuf/q$g;->k:Lcom/google/protobuf/q$k;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-object v3, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 42
    .line 43
    iget v1, v1, Lcom/google/protobuf/q$k;->a:I

    .line 44
    .line 45
    add-int/2addr v1, v0

    .line 46
    aget-object v9, v3, v1

    .line 47
    .line 48
    :cond_2
    move-object v6, v9

    .line 49
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->i()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_6

    .line 54
    .line 55
    iget-object v1, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    sget-object v3, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 62
    .line 63
    if-ne v1, v3, :cond_4

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/google/protobuf/q$g;->s()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    iget-object v1, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 72
    .line 73
    new-instance v3, Lcom/google/protobuf/I$f$b;

    .line 74
    .line 75
    iget-object v6, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 76
    .line 77
    aget-object v6, v6, v8

    .line 78
    .line 79
    invoke-direct {v3, v2, p1}, Lcom/google/protobuf/I$f$b;-><init>(Lcom/google/protobuf/q$g;Ljava/lang/Class;)V

    .line 80
    .line 81
    .line 82
    aput-object v3, v1, v8

    .line 83
    .line 84
    goto/16 :goto_1

    .line 85
    .line 86
    :cond_3
    iget-object v1, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 87
    .line 88
    new-instance v2, Lcom/google/protobuf/I$f$f;

    .line 89
    .line 90
    iget-object v3, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 91
    .line 92
    aget-object v3, v3, v8

    .line 93
    .line 94
    invoke-direct {v2, v3, p1, p2}, Lcom/google/protobuf/I$f$f;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 95
    .line 96
    .line 97
    aput-object v2, v1, v8

    .line 98
    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :cond_4
    iget-object v1, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 102
    .line 103
    invoke-virtual {v1}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    sget-object v3, Lcom/google/protobuf/q$g$b;->ENUM:Lcom/google/protobuf/q$g$b;

    .line 108
    .line 109
    if-ne v1, v3, :cond_5

    .line 110
    .line 111
    iget-object v1, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 112
    .line 113
    new-instance v3, Lcom/google/protobuf/I$f$d;

    .line 114
    .line 115
    iget-object v6, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 116
    .line 117
    aget-object v6, v6, v8

    .line 118
    .line 119
    invoke-direct {v3, v2, v6, p1, p2}, Lcom/google/protobuf/I$f$d;-><init>(Lcom/google/protobuf/q$g;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 120
    .line 121
    .line 122
    aput-object v3, v1, v8

    .line 123
    .line 124
    goto/16 :goto_1

    .line 125
    .line 126
    :cond_5
    iget-object v1, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 127
    .line 128
    new-instance v2, Lcom/google/protobuf/I$f$e;

    .line 129
    .line 130
    iget-object v3, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 131
    .line 132
    aget-object v3, v3, v8

    .line 133
    .line 134
    invoke-direct {v2, v3, p1, p2}, Lcom/google/protobuf/I$f$e;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 135
    .line 136
    .line 137
    aput-object v2, v1, v8

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_6
    iget-object v1, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 141
    .line 142
    invoke-virtual {v1}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    sget-object v3, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 147
    .line 148
    if-ne v1, v3, :cond_7

    .line 149
    .line 150
    iget-object v9, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 151
    .line 152
    new-instance v1, Lcom/google/protobuf/I$f$i;

    .line 153
    .line 154
    iget-object v3, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 155
    .line 156
    aget-object v3, v3, v8

    .line 157
    .line 158
    move-object v4, p1

    .line 159
    move-object v5, p2

    .line 160
    invoke-direct/range {v1 .. v6}, Lcom/google/protobuf/I$f$i;-><init>(Lcom/google/protobuf/q$g;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    aput-object v1, v9, v8

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :cond_7
    iget-object v1, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 167
    .line 168
    invoke-virtual {v1}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    sget-object v3, Lcom/google/protobuf/q$g$b;->ENUM:Lcom/google/protobuf/q$g$b;

    .line 173
    .line 174
    if-ne v1, v3, :cond_8

    .line 175
    .line 176
    iget-object v9, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 177
    .line 178
    new-instance v1, Lcom/google/protobuf/I$f$g;

    .line 179
    .line 180
    iget-object v3, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 181
    .line 182
    aget-object v3, v3, v8

    .line 183
    .line 184
    move-object v4, p1

    .line 185
    move-object v5, p2

    .line 186
    invoke-direct/range {v1 .. v6}, Lcom/google/protobuf/I$f$g;-><init>(Lcom/google/protobuf/q$g;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    aput-object v1, v9, v8

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_8
    iget-object v1, v2, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 193
    .line 194
    invoke-virtual {v1}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    sget-object v3, Lcom/google/protobuf/q$g$b;->STRING:Lcom/google/protobuf/q$g$b;

    .line 199
    .line 200
    if-ne v1, v3, :cond_9

    .line 201
    .line 202
    iget-object v9, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 203
    .line 204
    new-instance v1, Lcom/google/protobuf/I$f$j;

    .line 205
    .line 206
    iget-object v3, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 207
    .line 208
    aget-object v3, v3, v8

    .line 209
    .line 210
    move-object v4, p1

    .line 211
    move-object v5, p2

    .line 212
    invoke-direct/range {v1 .. v6}, Lcom/google/protobuf/I$f$j;-><init>(Lcom/google/protobuf/q$g;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    aput-object v1, v9, v8

    .line 216
    .line 217
    goto :goto_1

    .line 218
    :cond_9
    iget-object v9, p0, Lcom/google/protobuf/I$f;->b:[Lcom/google/protobuf/I$f$a;

    .line 219
    .line 220
    new-instance v1, Lcom/google/protobuf/I$f$h;

    .line 221
    .line 222
    iget-object v3, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 223
    .line 224
    aget-object v3, v3, v8

    .line 225
    .line 226
    move-object v4, p1

    .line 227
    move-object v5, p2

    .line 228
    invoke-direct/range {v1 .. v6}, Lcom/google/protobuf/I$f$h;-><init>(Lcom/google/protobuf/q$g;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    aput-object v1, v9, v8

    .line 232
    .line 233
    :goto_1
    add-int/lit8 v8, v8, 0x1

    .line 234
    .line 235
    goto/16 :goto_0

    .line 236
    .line 237
    :cond_a
    iget-object v1, p0, Lcom/google/protobuf/I$f;->d:[Lcom/google/protobuf/I$f$c;

    .line 238
    .line 239
    array-length v8, v1

    .line 240
    move v3, v7

    .line 241
    :goto_2
    if-ge v3, v8, :cond_b

    .line 242
    .line 243
    iget-object v7, p0, Lcom/google/protobuf/I$f;->d:[Lcom/google/protobuf/I$f$c;

    .line 244
    .line 245
    new-instance v1, Lcom/google/protobuf/I$f$c;

    .line 246
    .line 247
    iget-object v2, p0, Lcom/google/protobuf/I$f;->a:Lcom/google/protobuf/q$b;

    .line 248
    .line 249
    iget-object v4, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 250
    .line 251
    add-int v5, v3, v0

    .line 252
    .line 253
    aget-object v4, v4, v5

    .line 254
    .line 255
    move-object v5, p1

    .line 256
    move-object v6, p2

    .line 257
    invoke-direct/range {v1 .. v6}, Lcom/google/protobuf/I$f$c;-><init>(Lcom/google/protobuf/q$b;ILjava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)V

    .line 258
    .line 259
    .line 260
    aput-object v1, v7, v3

    .line 261
    .line 262
    add-int/lit8 v3, v3, 0x1

    .line 263
    .line 264
    goto :goto_2

    .line 265
    :cond_b
    const/4 v0, 0x1

    .line 266
    iput-boolean v0, p0, Lcom/google/protobuf/I$f;->e:Z

    .line 267
    .line 268
    iput-object v9, p0, Lcom/google/protobuf/I$f;->c:[Ljava/lang/String;

    .line 269
    .line 270
    monitor-exit p0

    .line 271
    return-void

    .line 272
    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 273
    throw v0
.end method
