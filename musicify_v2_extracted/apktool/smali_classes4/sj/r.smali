.class public final Lsj/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lsj/r;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lsj/r;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, Lsj/r;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iget-object p0, p0, Lsj/r;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return-object p0

    .line 21
    :pswitch_0
    check-cast p1, Ldj/f;

    .line 22
    .line 23
    const-string v0, "it"

    .line 24
    .line 25
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lsj/r;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, Lsj/q$b;

    .line 31
    .line 32
    iget-object v0, p0, Lsj/q$b;->c:Ljava/lang/Object;

    .line 33
    .line 34
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, [B

    .line 39
    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 44
    .line 45
    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, Lsj/q$b;->i:Lsj/q;

    .line 49
    .line 50
    iget-object p1, p0, Lsj/q;->b:Lqj/n;

    .line 51
    .line 52
    iget-object p1, p1, Lqj/n;->a:Lqj/l;

    .line 53
    .line 54
    iget-object p1, p1, Lqj/l;->p:Lej/f;

    .line 55
    .line 56
    sget-object v1, LYi/q;->M:LYi/q$a;

    .line 57
    .line 58
    invoke-virtual {v1, v0, p1}, Lej/b;->c(Ljava/io/ByteArrayInputStream;Lej/f;)Lej/p;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    move-object v6, p1

    .line 63
    check-cast v6, LYi/q;

    .line 64
    .line 65
    if-nez v6, :cond_1

    .line 66
    .line 67
    :goto_0
    const/4 p0, 0x0

    .line 68
    goto/16 :goto_6

    .line 69
    .line 70
    :cond_1
    iget-object p0, p0, Lsj/q;->b:Lqj/n;

    .line 71
    .line 72
    iget-object p0, p0, Lqj/n;->i:Lqj/E;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    const-string p1, "proto"

    .line 78
    .line 79
    invoke-static {v6, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, v6, LYi/q;->l:Ljava/util/List;

    .line 83
    .line 84
    const-string v0, "getAnnotationList(...)"

    .line 85
    .line 86
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    check-cast p1, Ljava/lang/Iterable;

    .line 90
    .line 91
    new-instance v0, Ljava/util/ArrayList;

    .line 92
    .line 93
    const/16 v1, 0xa

    .line 94
    .line 95
    invoke-static {p1, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    iget-object v11, p0, Lqj/E;->a:Lqj/n;

    .line 111
    .line 112
    if-eqz v1, :cond_2

    .line 113
    .line 114
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    check-cast v1, LYi/a;

    .line 119
    .line 120
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    iget-object v2, v11, Lqj/n;->b:Laj/c;

    .line 124
    .line 125
    iget-object v3, p0, Lqj/E;->b:Lqj/f;

    .line 126
    .line 127
    invoke-virtual {v3, v1, v2}, Lqj/f;->a(LYi/a;Laj/c;)LFi/c;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 136
    .line 137
    .line 138
    move-result p0

    .line 139
    if-eqz p0, :cond_3

    .line 140
    .line 141
    sget-object p0, LFi/g$a;->a:LFi/g$a$a;

    .line 142
    .line 143
    :goto_2
    move-object v3, p0

    .line 144
    goto :goto_3

    .line 145
    :cond_3
    new-instance p0, LFi/h;

    .line 146
    .line 147
    invoke-direct {p0, v0}, LFi/h;-><init>(Ljava/util/List;)V

    .line 148
    .line 149
    .line 150
    goto :goto_2

    .line 151
    :goto_3
    sget-object p0, Laj/b;->d:Laj/b$b;

    .line 152
    .line 153
    iget p1, v6, LYi/q;->d:I

    .line 154
    .line 155
    invoke-virtual {p0, p1}, Laj/b$b;->c(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    check-cast p0, LYi/w;

    .line 160
    .line 161
    invoke-static {p0}, Lqj/J;->a(LYi/w;)LEi/p;

    .line 162
    .line 163
    .line 164
    move-result-object v5

    .line 165
    new-instance v0, Lsj/w;

    .line 166
    .line 167
    iget-object p0, v11, Lqj/n;->a:Lqj/l;

    .line 168
    .line 169
    iget-object v1, p0, Lqj/l;->a:Ltj/c;

    .line 170
    .line 171
    iget p0, v6, LYi/q;->e:I

    .line 172
    .line 173
    iget-object p1, v11, Lqj/n;->b:Laj/c;

    .line 174
    .line 175
    invoke-static {p1, p0}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    iget-object v8, v11, Lqj/n;->d:Laj/g;

    .line 180
    .line 181
    iget-object v2, v11, Lqj/n;->c:LEi/k;

    .line 182
    .line 183
    iget-object v7, v11, Lqj/n;->b:Laj/c;

    .line 184
    .line 185
    iget-object v9, v11, Lqj/n;->e:Laj/h;

    .line 186
    .line 187
    iget-object v10, v11, Lqj/n;->g:LWi/p;

    .line 188
    .line 189
    invoke-direct/range {v0 .. v10}, Lsj/w;-><init>(Ltj/c;LEi/k;LFi/g;Ldj/f;LEi/p;LYi/q;Laj/c;Laj/g;Laj/h;LWi/p;)V

    .line 190
    .line 191
    .line 192
    iget-object p0, v6, LYi/q;->f:Ljava/util/List;

    .line 193
    .line 194
    const-string p1, "getTypeParameterList(...)"

    .line 195
    .line 196
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v11, v0, p0}, Lqj/n;->b(Lqj/n;LHi/t;Ljava/util/List;)Lqj/n;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    iget-object p0, p0, Lqj/n;->h:Lqj/N;

    .line 204
    .line 205
    invoke-virtual {p0}, Lqj/N;->b()Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iget v1, v6, LYi/q;->c:I

    .line 210
    .line 211
    and-int/lit8 v2, v1, 0x4

    .line 212
    .line 213
    const/4 v3, 0x4

    .line 214
    if-ne v2, v3, :cond_4

    .line 215
    .line 216
    iget-object v1, v6, LYi/q;->g:LYi/p;

    .line 217
    .line 218
    const-string v2, "getUnderlyingType(...)"

    .line 219
    .line 220
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_4
    const/16 v2, 0x8

    .line 225
    .line 226
    and-int/2addr v1, v2

    .line 227
    if-ne v1, v2, :cond_7

    .line 228
    .line 229
    iget v1, v6, LYi/q;->h:I

    .line 230
    .line 231
    invoke-virtual {v8, v1}, Laj/g;->a(I)LYi/p;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    :goto_4
    const/4 v2, 0x0

    .line 236
    invoke-virtual {p0, v1, v2}, Lqj/N;->d(LYi/p;Z)Luj/H;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    iget v3, v6, LYi/q;->c:I

    .line 241
    .line 242
    and-int/lit8 v4, v3, 0x10

    .line 243
    .line 244
    const/16 v5, 0x10

    .line 245
    .line 246
    if-ne v4, v5, :cond_5

    .line 247
    .line 248
    iget-object v3, v6, LYi/q;->j:LYi/p;

    .line 249
    .line 250
    const-string v4, "getExpandedType(...)"

    .line 251
    .line 252
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    goto :goto_5

    .line 256
    :cond_5
    const/16 v4, 0x20

    .line 257
    .line 258
    and-int/2addr v3, v4

    .line 259
    if-ne v3, v4, :cond_6

    .line 260
    .line 261
    iget v3, v6, LYi/q;->k:I

    .line 262
    .line 263
    invoke-virtual {v8, v3}, Laj/g;->a(I)LYi/p;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    :goto_5
    invoke-virtual {p0, v3, v2}, Lqj/N;->d(LYi/p;Z)Luj/H;

    .line 268
    .line 269
    .line 270
    move-result-object p0

    .line 271
    invoke-virtual {v0, p1, v1, p0}, Lsj/w;->N0(Ljava/util/List;Luj/H;Luj/H;)V

    .line 272
    .line 273
    .line 274
    move-object p0, v0

    .line 275
    :goto_6
    return-object p0

    .line 276
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 277
    .line 278
    const-string p1, "No expandedType in ProtoBuf.TypeAlias"

    .line 279
    .line 280
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    throw p0

    .line 284
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 285
    .line 286
    const-string p1, "No underlyingType in ProtoBuf.TypeAlias"

    .line 287
    .line 288
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    throw p0

    .line 292
    nop

    .line 293
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
