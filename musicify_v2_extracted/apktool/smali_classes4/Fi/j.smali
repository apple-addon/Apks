.class public final LFi/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LFi/j;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LFi/j;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, LFi/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LFi/j;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/V;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/V;->g()LEi/Q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v1, v0, LEi/X;

    .line 15
    .line 16
    iget-object v2, p0, Lyi/V;->a:Lyi/p;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v2}, Lyi/p;->r()LEi/b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v1}, Lyi/p0;->g(LEi/b;)LEi/X;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v2}, Lyi/p;->r()LEi/b;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v1}, LEi/b;->getKind()LEi/b$a;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object v3, LEi/b$a;->FAKE_OVERRIDE:LEi/b$a;

    .line 43
    .line 44
    if-ne v1, v3, :cond_1

    .line 45
    .line 46
    invoke-virtual {v2}, Lyi/p;->r()LEi/b;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-interface {p0}, LEi/k;->d()LEi/k;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 55
    .line 56
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    check-cast p0, LEi/e;

    .line 60
    .line 61
    invoke-static {p0}, Lyi/p0;->k(LEi/e;)Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-eqz p0, :cond_0

    .line 66
    .line 67
    goto/16 :goto_2

    .line 68
    .line 69
    :cond_0
    new-instance p0, Lyi/h0;

    .line 70
    .line 71
    new-instance v1, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    const-string v2, "Cannot determine receiver Java type of inherited declaration: "

    .line 74
    .line 75
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-direct {p0, v0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p0

    .line 89
    :cond_1
    invoke-virtual {v2}, Lyi/p;->n()Lzi/h;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    instance-of v1, v0, Lzi/l;

    .line 94
    .line 95
    const-string v3, "Expected at least 1 type for compound type"

    .line 96
    .line 97
    const/4 v4, 0x1

    .line 98
    const/4 v5, 0x0

    .line 99
    iget p0, p0, Lyi/V;->b:I

    .line 100
    .line 101
    if-eqz v1, :cond_5

    .line 102
    .line 103
    invoke-virtual {v2}, Lyi/p;->u()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_2

    .line 108
    .line 109
    check-cast v0, Lzi/l;

    .line 110
    .line 111
    add-int/2addr p0, v4

    .line 112
    invoke-virtual {v0, p0}, Lzi/l;->d(I)Lui/f;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {v0, v5}, Lzi/l;->d(I)Lui/f;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    iget v1, v1, Lui/d;->b:I

    .line 121
    .line 122
    add-int/2addr v1, v4

    .line 123
    iget-object v0, v0, Lzi/l;->b:Lzi/h;

    .line 124
    .line 125
    invoke-interface {v0}, Lzi/h;->b()Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    new-instance v2, Lui/f;

    .line 130
    .line 131
    iget v6, p0, Lui/d;->a:I

    .line 132
    .line 133
    sub-int/2addr v6, v1

    .line 134
    iget p0, p0, Lui/d;->b:I

    .line 135
    .line 136
    sub-int/2addr p0, v1

    .line 137
    invoke-direct {v2, v6, p0, v4}, Lui/d;-><init>(III)V

    .line 138
    .line 139
    .line 140
    invoke-static {v0, v2}, Lbi/v;->C0(Ljava/util/List;Lui/f;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    goto :goto_0

    .line 145
    :cond_2
    check-cast v0, Lzi/l;

    .line 146
    .line 147
    invoke-virtual {v0, p0}, Lzi/l;->d(I)Lui/f;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    iget-object v0, v0, Lzi/l;->b:Lzi/h;

    .line 152
    .line 153
    invoke-interface {v0}, Lzi/h;->b()Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v0, p0}, Lbi/v;->C0(Ljava/util/List;Lui/f;)Ljava/util/List;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    :goto_0
    check-cast p0, Ljava/util/Collection;

    .line 162
    .line 163
    new-array v0, v5, [Ljava/lang/reflect/Type;

    .line 164
    .line 165
    invoke-interface {p0, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    check-cast p0, [Ljava/lang/reflect/Type;

    .line 170
    .line 171
    array-length v0, p0

    .line 172
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    check-cast p0, [Ljava/lang/reflect/Type;

    .line 177
    .line 178
    array-length v0, p0

    .line 179
    if-eqz v0, :cond_4

    .line 180
    .line 181
    if-eq v0, v4, :cond_3

    .line 182
    .line 183
    new-instance v0, Lyi/V$a;

    .line 184
    .line 185
    invoke-direct {v0, p0}, Lyi/V$a;-><init>([Ljava/lang/reflect/Type;)V

    .line 186
    .line 187
    .line 188
    :goto_1
    move-object p0, v0

    .line 189
    goto :goto_2

    .line 190
    :cond_3
    invoke-static {p0}, Lbi/n;->f0([Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p0

    .line 194
    check-cast p0, Ljava/lang/reflect/Type;

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_4
    new-instance p0, Lni/c;

    .line 198
    .line 199
    invoke-direct {p0, v3}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw p0

    .line 203
    :cond_5
    instance-of v1, v0, Lzi/l$b;

    .line 204
    .line 205
    if-eqz v1, :cond_8

    .line 206
    .line 207
    check-cast v0, Lzi/l$b;

    .line 208
    .line 209
    iget-object v0, v0, Lzi/l$b;->d:Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    check-cast p0, Ljava/util/Collection;

    .line 216
    .line 217
    new-array v0, v5, [Ljava/lang/Class;

    .line 218
    .line 219
    invoke-interface {p0, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    check-cast p0, [Ljava/lang/Class;

    .line 224
    .line 225
    array-length v0, p0

    .line 226
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    check-cast p0, [Ljava/lang/reflect/Type;

    .line 231
    .line 232
    array-length v0, p0

    .line 233
    if-eqz v0, :cond_7

    .line 234
    .line 235
    if-eq v0, v4, :cond_6

    .line 236
    .line 237
    new-instance v0, Lyi/V$a;

    .line 238
    .line 239
    invoke-direct {v0, p0}, Lyi/V$a;-><init>([Ljava/lang/reflect/Type;)V

    .line 240
    .line 241
    .line 242
    goto :goto_1

    .line 243
    :cond_6
    invoke-static {p0}, Lbi/n;->f0([Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    check-cast p0, Ljava/lang/reflect/Type;

    .line 248
    .line 249
    goto :goto_2

    .line 250
    :cond_7
    new-instance p0, Lni/c;

    .line 251
    .line 252
    invoke-direct {p0, v3}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw p0

    .line 256
    :cond_8
    invoke-interface {v0}, Lzi/h;->b()Ljava/util/List;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-interface {v0, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    check-cast p0, Ljava/lang/reflect/Type;

    .line 265
    .line 266
    :goto_2
    return-object p0

    .line 267
    :pswitch_0
    iget-object p0, p0, LFi/j;->b:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast p0, Lij/q;

    .line 270
    .line 271
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 272
    .line 273
    .line 274
    const/4 p0, 0x0

    .line 275
    throw p0

    .line 276
    :pswitch_1
    iget-object p0, p0, LFi/j;->b:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast p0, LFi/k;

    .line 279
    .line 280
    iget-object v0, p0, LFi/k;->a:LBi/m;

    .line 281
    .line 282
    iget-object p0, p0, LFi/k;->b:Ldj/c;

    .line 283
    .line 284
    invoke-virtual {v0, p0}, LBi/m;->j(Ldj/c;)LEi/e;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    invoke-interface {p0}, LEi/e;->m()Luj/H;

    .line 289
    .line 290
    .line 291
    move-result-object p0

    .line 292
    return-object p0

    .line 293
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
