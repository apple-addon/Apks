.class public final Lcom/google/protobuf/z;
.super Lcom/google/protobuf/y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/y<",
        "Lcom/google/protobuf/q$g;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:J

.field public static final synthetic b:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    :try_start_0
    const-class v0, Lcom/google/protobuf/I$e;

    .line 2
    .line 3
    const-string v1, "a"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/google/protobuf/R0$e;->m(Ljava/lang/reflect/Field;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    sput-wide v0, Lcom/google/protobuf/z;->a:J

    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v1, "Unable to lookup extension field offset"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/y;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map$Entry;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "**>;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/q$g;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 8
    .line 9
    iget p0, p0, Lcom/google/protobuf/p$g;->c:I

    .line 10
    .line 11
    return p0
.end method

.method public final b(Lcom/google/protobuf/x;Lcom/google/protobuf/g0;I)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/v;

    .line 2
    .line 3
    check-cast p2, Lcom/google/protobuf/d0;

    .line 4
    .line 5
    invoke-interface {p2}, Lcom/google/protobuf/j0;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1, p0, p3}, Lcom/google/protobuf/v;->b(Lcom/google/protobuf/q$b;I)Lcom/google/protobuf/v$b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final c(Ljava/lang/Object;)Lcom/google/protobuf/D;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/q$g;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/google/protobuf/R0;->c:Lcom/google/protobuf/R0$e;

    .line 2
    .line 3
    sget-wide v0, Lcom/google/protobuf/z;->a:J

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1, p1}, Lcom/google/protobuf/R0$e;->k(JLjava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/google/protobuf/D;

    .line 10
    .line 11
    return-object p0
.end method

.method public final d(Ljava/lang/Object;)Lcom/google/protobuf/D;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/q$g;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-boolean v0, p0, Lcom/google/protobuf/D;->b:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/D;->a()Lcom/google/protobuf/D;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-wide v0, Lcom/google/protobuf/z;->a:J

    .line 14
    .line 15
    invoke-static {v0, v1, p1, p0}, Lcom/google/protobuf/R0;->p(JLjava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object p0
.end method

.method public final e(Lcom/google/protobuf/g0;)Z
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/google/protobuf/I$e;

    .line 2
    .line 3
    return p0
.end method

.method public final f(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z;->c(Ljava/lang/Object;)Lcom/google/protobuf/D;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/D;->q()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/protobuf/v$b;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final h(Lcom/google/protobuf/y0;Ljava/lang/Object;Lcom/google/protobuf/x;Lcom/google/protobuf/D;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/y0;",
            "Ljava/lang/Object;",
            "Lcom/google/protobuf/x;",
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/q$g;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Lcom/google/protobuf/v$b;

    .line 2
    .line 3
    sget-object p0, Lcom/google/protobuf/x;->b:Lcom/google/protobuf/x;

    .line 4
    .line 5
    new-instance p0, Lcom/google/protobuf/N;

    .line 6
    .line 7
    invoke-interface {p1}, Lcom/google/protobuf/y0;->o()Lcom/google/protobuf/h;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1, p3}, Lcom/google/protobuf/N;-><init>(Lcom/google/protobuf/h;Lcom/google/protobuf/x;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-virtual {p4, p1, p0}, Lcom/google/protobuf/D;->s(Lcom/google/protobuf/D$c;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/google/protobuf/v$b;

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    throw p0
.end method

.method public final j(Lcom/google/protobuf/U0;Ljava/util/Map$Entry;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/U0;",
            "Ljava/util/Map$Entry<",
            "**>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/q$g;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->i()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 12
    .line 13
    const/4 v2, 0x4

    .line 14
    const/4 v3, 0x3

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    sget-object v0, Lcom/google/protobuf/z$a;->a:[I

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    aget v0, v0, v4

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    packed-switch v0, :pswitch_data_0

    .line 31
    .line 32
    .line 33
    goto/16 :goto_3

    .line 34
    .line 35
    :pswitch_0
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 36
    .line 37
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Ljava/util/List;

    .line 42
    .line 43
    sget-object v0, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 44
    .line 45
    if-eqz p2, :cond_2

    .line 46
    .line 47
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_2

    .line 52
    .line 53
    check-cast p1, Lcom/google/protobuf/l;

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-ge v4, v0, :cond_2

    .line 63
    .line 64
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iget-object v1, p1, Lcom/google/protobuf/l;->a:Lcom/google/protobuf/k;

    .line 69
    .line 70
    check-cast v0, Lcom/google/protobuf/g0;

    .line 71
    .line 72
    invoke-virtual {v1, p0, v0}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 73
    .line 74
    .line 75
    add-int/lit8 v4, v4, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :pswitch_1
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 79
    .line 80
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    check-cast p2, Ljava/util/List;

    .line 85
    .line 86
    sget-object v0, Lcom/google/protobuf/B0;->a:Ljava/lang/Class;

    .line 87
    .line 88
    if-eqz p2, :cond_2

    .line 89
    .line 90
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_2

    .line 95
    .line 96
    check-cast p1, Lcom/google/protobuf/l;

    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    :goto_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-ge v4, v0, :cond_2

    .line 106
    .line 107
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Lcom/google/protobuf/g0;

    .line 112
    .line 113
    iget-object v1, p1, Lcom/google/protobuf/l;->a:Lcom/google/protobuf/k;

    .line 114
    .line 115
    invoke-virtual {v1, p0, v3}, Lcom/google/protobuf/k;->Q(II)V

    .line 116
    .line 117
    .line 118
    invoke-interface {v0, v1}, Lcom/google/protobuf/g0;->writeTo(Lcom/google/protobuf/k;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, p0, v2}, Lcom/google/protobuf/k;->Q(II)V

    .line 122
    .line 123
    .line 124
    add-int/lit8 v4, v4, 0x1

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :pswitch_2
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 128
    .line 129
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    check-cast p2, Ljava/util/List;

    .line 134
    .line 135
    invoke-static {p0, p2, p1}, Lcom/google/protobuf/B0;->R(ILjava/util/List;Lcom/google/protobuf/U0;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :pswitch_3
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 140
    .line 141
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    check-cast p2, Ljava/util/List;

    .line 146
    .line 147
    invoke-static {p0, p2, p1}, Lcom/google/protobuf/B0;->D(ILjava/util/List;Lcom/google/protobuf/U0;)V

    .line 148
    .line 149
    .line 150
    return-void

    .line 151
    :pswitch_4
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    check-cast p2, Ljava/util/List;

    .line 156
    .line 157
    new-instance v0, Ljava/util/ArrayList;

    .line 158
    .line 159
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_0

    .line 171
    .line 172
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    check-cast v2, Lcom/google/protobuf/q$f;

    .line 177
    .line 178
    iget-object v2, v2, Lcom/google/protobuf/q$f;->b:Lcom/google/protobuf/p$d;

    .line 179
    .line 180
    iget v2, v2, Lcom/google/protobuf/p$d;->c:I

    .line 181
    .line 182
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_0
    iget p2, v1, Lcom/google/protobuf/p$g;->c:I

    .line 191
    .line 192
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 193
    .line 194
    .line 195
    move-result p0

    .line 196
    invoke-static {p2, v0, p1, p0}, Lcom/google/protobuf/B0;->K(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :pswitch_5
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 201
    .line 202
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    check-cast p2, Ljava/util/List;

    .line 207
    .line 208
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 209
    .line 210
    .line 211
    move-result p0

    .line 212
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->Q(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :pswitch_6
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 217
    .line 218
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    check-cast p2, Ljava/util/List;

    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 225
    .line 226
    .line 227
    move-result p0

    .line 228
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->P(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :pswitch_7
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 233
    .line 234
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    check-cast p2, Ljava/util/List;

    .line 239
    .line 240
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->O(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 245
    .line 246
    .line 247
    return-void

    .line 248
    :pswitch_8
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 249
    .line 250
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object p2

    .line 254
    check-cast p2, Ljava/util/List;

    .line 255
    .line 256
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 257
    .line 258
    .line 259
    move-result p0

    .line 260
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->N(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 261
    .line 262
    .line 263
    return-void

    .line 264
    :pswitch_9
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 265
    .line 266
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    check-cast p2, Ljava/util/List;

    .line 271
    .line 272
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 273
    .line 274
    .line 275
    move-result p0

    .line 276
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->S(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 277
    .line 278
    .line 279
    return-void

    .line 280
    :pswitch_a
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 281
    .line 282
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    check-cast p2, Ljava/util/List;

    .line 287
    .line 288
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 289
    .line 290
    .line 291
    move-result p0

    .line 292
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->C(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 293
    .line 294
    .line 295
    return-void

    .line 296
    :pswitch_b
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 297
    .line 298
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object p2

    .line 302
    check-cast p2, Ljava/util/List;

    .line 303
    .line 304
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 305
    .line 306
    .line 307
    move-result p0

    .line 308
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->G(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 309
    .line 310
    .line 311
    return-void

    .line 312
    :pswitch_c
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 313
    .line 314
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object p2

    .line 318
    check-cast p2, Ljava/util/List;

    .line 319
    .line 320
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 321
    .line 322
    .line 323
    move-result p0

    .line 324
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->H(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 325
    .line 326
    .line 327
    return-void

    .line 328
    :pswitch_d
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 329
    .line 330
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object p2

    .line 334
    check-cast p2, Ljava/util/List;

    .line 335
    .line 336
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 337
    .line 338
    .line 339
    move-result p0

    .line 340
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->K(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 341
    .line 342
    .line 343
    return-void

    .line 344
    :pswitch_e
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 345
    .line 346
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object p2

    .line 350
    check-cast p2, Ljava/util/List;

    .line 351
    .line 352
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 353
    .line 354
    .line 355
    move-result p0

    .line 356
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->T(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 357
    .line 358
    .line 359
    return-void

    .line 360
    :pswitch_f
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 361
    .line 362
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object p2

    .line 366
    check-cast p2, Ljava/util/List;

    .line 367
    .line 368
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 369
    .line 370
    .line 371
    move-result p0

    .line 372
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->L(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 373
    .line 374
    .line 375
    return-void

    .line 376
    :pswitch_10
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 377
    .line 378
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object p2

    .line 382
    check-cast p2, Ljava/util/List;

    .line 383
    .line 384
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 385
    .line 386
    .line 387
    move-result p0

    .line 388
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->I(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 389
    .line 390
    .line 391
    return-void

    .line 392
    :pswitch_11
    iget v0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 393
    .line 394
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object p2

    .line 398
    check-cast p2, Ljava/util/List;

    .line 399
    .line 400
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->k()Z

    .line 401
    .line 402
    .line 403
    move-result p0

    .line 404
    invoke-static {v0, p2, p1, p0}, Lcom/google/protobuf/B0;->E(ILjava/util/List;Lcom/google/protobuf/U0;Z)V

    .line 405
    .line 406
    .line 407
    return-void

    .line 408
    :cond_1
    sget-object v0, Lcom/google/protobuf/z$a;->a:[I

    .line 409
    .line 410
    invoke-virtual {p0}, Lcom/google/protobuf/q$g;->j()Lcom/google/protobuf/T0$b;

    .line 411
    .line 412
    .line 413
    move-result-object p0

    .line 414
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 415
    .line 416
    .line 417
    move-result p0

    .line 418
    aget p0, v0, p0

    .line 419
    .line 420
    packed-switch p0, :pswitch_data_1

    .line 421
    .line 422
    .line 423
    :cond_2
    :goto_3
    return-void

    .line 424
    :pswitch_12
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 425
    .line 426
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object p2

    .line 430
    check-cast p1, Lcom/google/protobuf/l;

    .line 431
    .line 432
    iget-object p1, p1, Lcom/google/protobuf/l;->a:Lcom/google/protobuf/k;

    .line 433
    .line 434
    check-cast p2, Lcom/google/protobuf/g0;

    .line 435
    .line 436
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/k;->J(ILcom/google/protobuf/g0;)V

    .line 437
    .line 438
    .line 439
    return-void

    .line 440
    :pswitch_13
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 441
    .line 442
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object p2

    .line 446
    check-cast p1, Lcom/google/protobuf/l;

    .line 447
    .line 448
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 449
    .line 450
    .line 451
    check-cast p2, Lcom/google/protobuf/g0;

    .line 452
    .line 453
    iget-object p1, p1, Lcom/google/protobuf/l;->a:Lcom/google/protobuf/k;

    .line 454
    .line 455
    invoke-virtual {p1, p0, v3}, Lcom/google/protobuf/k;->Q(II)V

    .line 456
    .line 457
    .line 458
    invoke-interface {p2, p1}, Lcom/google/protobuf/g0;->writeTo(Lcom/google/protobuf/k;)V

    .line 459
    .line 460
    .line 461
    invoke-virtual {p1, p0, v2}, Lcom/google/protobuf/k;->Q(II)V

    .line 462
    .line 463
    .line 464
    return-void

    .line 465
    :pswitch_14
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 466
    .line 467
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object p2

    .line 471
    check-cast p2, Ljava/lang/String;

    .line 472
    .line 473
    check-cast p1, Lcom/google/protobuf/l;

    .line 474
    .line 475
    iget-object p1, p1, Lcom/google/protobuf/l;->a:Lcom/google/protobuf/k;

    .line 476
    .line 477
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/k;->O(ILjava/lang/String;)V

    .line 478
    .line 479
    .line 480
    return-void

    .line 481
    :pswitch_15
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 482
    .line 483
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object p2

    .line 487
    check-cast p2, Lcom/google/protobuf/h;

    .line 488
    .line 489
    check-cast p1, Lcom/google/protobuf/l;

    .line 490
    .line 491
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/l;->b(ILcom/google/protobuf/h;)V

    .line 492
    .line 493
    .line 494
    return-void

    .line 495
    :pswitch_16
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 496
    .line 497
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object p2

    .line 501
    check-cast p2, Lcom/google/protobuf/q$f;

    .line 502
    .line 503
    iget-object p2, p2, Lcom/google/protobuf/q$f;->b:Lcom/google/protobuf/p$d;

    .line 504
    .line 505
    iget p2, p2, Lcom/google/protobuf/p$d;->c:I

    .line 506
    .line 507
    check-cast p1, Lcom/google/protobuf/l;

    .line 508
    .line 509
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/l;->k(II)V

    .line 510
    .line 511
    .line 512
    return-void

    .line 513
    :pswitch_17
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 514
    .line 515
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object p2

    .line 519
    check-cast p2, Ljava/lang/Long;

    .line 520
    .line 521
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 522
    .line 523
    .line 524
    move-result-wide v0

    .line 525
    check-cast p1, Lcom/google/protobuf/l;

    .line 526
    .line 527
    invoke-virtual {p1, p0, v0, v1}, Lcom/google/protobuf/l;->s(IJ)V

    .line 528
    .line 529
    .line 530
    return-void

    .line 531
    :pswitch_18
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 532
    .line 533
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object p2

    .line 537
    check-cast p2, Ljava/lang/Integer;

    .line 538
    .line 539
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 540
    .line 541
    .line 542
    move-result p2

    .line 543
    check-cast p1, Lcom/google/protobuf/l;

    .line 544
    .line 545
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/l;->r(II)V

    .line 546
    .line 547
    .line 548
    return-void

    .line 549
    :pswitch_19
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 550
    .line 551
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object p2

    .line 555
    check-cast p2, Ljava/lang/Long;

    .line 556
    .line 557
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 558
    .line 559
    .line 560
    move-result-wide v0

    .line 561
    check-cast p1, Lcom/google/protobuf/l;

    .line 562
    .line 563
    invoke-virtual {p1, p0, v0, v1}, Lcom/google/protobuf/l;->q(IJ)V

    .line 564
    .line 565
    .line 566
    return-void

    .line 567
    :pswitch_1a
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 568
    .line 569
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object p2

    .line 573
    check-cast p2, Ljava/lang/Integer;

    .line 574
    .line 575
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 576
    .line 577
    .line 578
    move-result p2

    .line 579
    check-cast p1, Lcom/google/protobuf/l;

    .line 580
    .line 581
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/l;->p(II)V

    .line 582
    .line 583
    .line 584
    return-void

    .line 585
    :pswitch_1b
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 586
    .line 587
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 588
    .line 589
    .line 590
    move-result-object p2

    .line 591
    check-cast p2, Ljava/lang/Integer;

    .line 592
    .line 593
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 594
    .line 595
    .line 596
    move-result p2

    .line 597
    check-cast p1, Lcom/google/protobuf/l;

    .line 598
    .line 599
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/l;->t(II)V

    .line 600
    .line 601
    .line 602
    return-void

    .line 603
    :pswitch_1c
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 604
    .line 605
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 606
    .line 607
    .line 608
    move-result-object p2

    .line 609
    check-cast p2, Ljava/lang/Boolean;

    .line 610
    .line 611
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 612
    .line 613
    .line 614
    move-result p2

    .line 615
    check-cast p1, Lcom/google/protobuf/l;

    .line 616
    .line 617
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/l;->a(IZ)V

    .line 618
    .line 619
    .line 620
    return-void

    .line 621
    :pswitch_1d
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 622
    .line 623
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object p2

    .line 627
    check-cast p2, Ljava/lang/Integer;

    .line 628
    .line 629
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 630
    .line 631
    .line 632
    move-result p2

    .line 633
    check-cast p1, Lcom/google/protobuf/l;

    .line 634
    .line 635
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/l;->e(II)V

    .line 636
    .line 637
    .line 638
    return-void

    .line 639
    :pswitch_1e
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 640
    .line 641
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    move-result-object p2

    .line 645
    check-cast p2, Ljava/lang/Long;

    .line 646
    .line 647
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 648
    .line 649
    .line 650
    move-result-wide v0

    .line 651
    check-cast p1, Lcom/google/protobuf/l;

    .line 652
    .line 653
    invoke-virtual {p1, p0, v0, v1}, Lcom/google/protobuf/l;->g(IJ)V

    .line 654
    .line 655
    .line 656
    return-void

    .line 657
    :pswitch_1f
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 658
    .line 659
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object p2

    .line 663
    check-cast p2, Ljava/lang/Integer;

    .line 664
    .line 665
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 666
    .line 667
    .line 668
    move-result p2

    .line 669
    check-cast p1, Lcom/google/protobuf/l;

    .line 670
    .line 671
    invoke-virtual {p1, p0, p2}, Lcom/google/protobuf/l;->k(II)V

    .line 672
    .line 673
    .line 674
    return-void

    .line 675
    :pswitch_20
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 676
    .line 677
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object p2

    .line 681
    check-cast p2, Ljava/lang/Long;

    .line 682
    .line 683
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 684
    .line 685
    .line 686
    move-result-wide v0

    .line 687
    check-cast p1, Lcom/google/protobuf/l;

    .line 688
    .line 689
    invoke-virtual {p1, p0, v0, v1}, Lcom/google/protobuf/l;->u(IJ)V

    .line 690
    .line 691
    .line 692
    return-void

    .line 693
    :pswitch_21
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 694
    .line 695
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    move-result-object p2

    .line 699
    check-cast p2, Ljava/lang/Long;

    .line 700
    .line 701
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 702
    .line 703
    .line 704
    move-result-wide v0

    .line 705
    check-cast p1, Lcom/google/protobuf/l;

    .line 706
    .line 707
    invoke-virtual {p1, p0, v0, v1}, Lcom/google/protobuf/l;->l(IJ)V

    .line 708
    .line 709
    .line 710
    return-void

    .line 711
    :pswitch_22
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 712
    .line 713
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 714
    .line 715
    .line 716
    move-result-object p2

    .line 717
    check-cast p2, Ljava/lang/Float;

    .line 718
    .line 719
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 720
    .line 721
    .line 722
    move-result p2

    .line 723
    check-cast p1, Lcom/google/protobuf/l;

    .line 724
    .line 725
    invoke-virtual {p1, p2, p0}, Lcom/google/protobuf/l;->i(FI)V

    .line 726
    .line 727
    .line 728
    return-void

    .line 729
    :pswitch_23
    iget p0, v1, Lcom/google/protobuf/p$g;->c:I

    .line 730
    .line 731
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 732
    .line 733
    .line 734
    move-result-object p2

    .line 735
    check-cast p2, Ljava/lang/Double;

    .line 736
    .line 737
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 738
    .line 739
    .line 740
    move-result-wide v0

    .line 741
    check-cast p1, Lcom/google/protobuf/l;

    .line 742
    .line 743
    invoke-virtual {p1, p0, v0, v1}, Lcom/google/protobuf/l;->c(ID)V

    .line 744
    .line 745
    .line 746
    return-void

    .line 747
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
    .end packed-switch
.end method
