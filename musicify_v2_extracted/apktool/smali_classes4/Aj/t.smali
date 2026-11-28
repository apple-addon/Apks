.class public final LAj/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# static fields
.field public static final a:LAj/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LAj/t;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LAj/t;->a:LAj/t;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LEi/v;

    .line 2
    .line 3
    sget-object p0, LAj/v;->a:LAj/v;

    .line 4
    .line 5
    const-string p0, "$this$Checks"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const-string v0, "getContainingDeclaration(...)"

    .line 15
    .line 16
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    instance-of v1, p0, LEi/e;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    check-cast p0, LEi/e;

    .line 26
    .line 27
    sget-object v1, LBi/m;->e:Ldj/f;

    .line 28
    .line 29
    sget-object v1, LBi/s$a;->a:Ldj/d;

    .line 30
    .line 31
    invoke-static {p0, v1}, LBi/m;->b(LEi/e;Ldj/d;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_0

    .line 36
    .line 37
    move p0, v3

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move p0, v2

    .line 40
    :goto_0
    const/4 v1, 0x0

    .line 41
    if-nez p0, :cond_b

    .line 42
    .line 43
    invoke-interface {p1}, LEi/b;->k()Ljava/util/Collection;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v4, "getOverriddenDescriptors(...)"

    .line 48
    .line 49
    invoke-static {p0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast p0, Ljava/lang/Iterable;

    .line 53
    .line 54
    move-object v4, p0

    .line 55
    check-cast v4, Ljava/util/Collection;

    .line 56
    .line 57
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-eqz v4, :cond_1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_3

    .line 73
    .line 74
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    check-cast v4, LEi/v;

    .line 79
    .line 80
    invoke-interface {v4}, LEi/k;->d()LEi/k;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    instance-of v5, v4, LEi/e;

    .line 88
    .line 89
    if-eqz v5, :cond_2

    .line 90
    .line 91
    check-cast v4, LEi/e;

    .line 92
    .line 93
    sget-object v5, LBi/m;->e:Ldj/f;

    .line 94
    .line 95
    sget-object v5, LBi/s$a;->a:Ldj/d;

    .line 96
    .line 97
    invoke-static {v4, v5}, LBi/m;->b(LEi/e;Ldj/d;)Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-eqz v4, :cond_2

    .line 102
    .line 103
    return-object v1

    .line 104
    :cond_3
    :goto_1
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    instance-of v4, p0, LEi/e;

    .line 109
    .line 110
    if-eqz v4, :cond_4

    .line 111
    .line 112
    check-cast p0, LEi/e;

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    move-object p0, v1

    .line 116
    :goto_2
    if-eqz p0, :cond_9

    .line 117
    .line 118
    invoke-static {p0}, Lgj/j;->f(LEi/k;)Z

    .line 119
    .line 120
    .line 121
    move-result v4

    .line 122
    if-eqz v4, :cond_5

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_5
    move-object p0, v1

    .line 126
    :goto_3
    if-eqz p0, :cond_9

    .line 127
    .line 128
    invoke-interface {p0}, LEi/e;->m()Luj/H;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-eqz p0, :cond_9

    .line 133
    .line 134
    invoke-static {p0}, LD1/c;->v(Luj/z;)Luj/o0;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    if-nez p0, :cond_6

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_6
    invoke-interface {p1}, LEi/a;->getReturnType()Luj/z;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    if-nez v4, :cond_7

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_7
    invoke-interface {p1}, LEi/k;->getName()Ldj/f;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    sget-object v6, LAj/w;->d:Ldj/f;

    .line 153
    .line 154
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    if-eqz v5, :cond_9

    .line 159
    .line 160
    sget-object v5, LBi/m;->e:Ldj/f;

    .line 161
    .line 162
    sget-object v5, LBi/s$a;->h:Ldj/d;

    .line 163
    .line 164
    invoke-static {v4, v5}, LBi/m;->C(Luj/z;Ldj/d;)Z

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    if-nez v5, :cond_8

    .line 169
    .line 170
    invoke-static {v4}, LBi/m;->F(Luj/z;)Z

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-eqz v4, :cond_9

    .line 175
    .line 176
    :cond_8
    invoke-interface {p1}, LEi/a;->g()Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    if-ne v4, v3, :cond_9

    .line 185
    .line 186
    invoke-interface {p1}, LEi/a;->g()Ljava/util/List;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    check-cast v2, LEi/n0;

    .line 195
    .line 196
    invoke-interface {v2}, LEi/m0;->getType()Luj/z;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    const-string v3, "getType(...)"

    .line 201
    .line 202
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    invoke-static {v2}, LD1/c;->v(Luj/z;)Luj/o0;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-static {v2, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result p0

    .line 213
    if-eqz p0, :cond_9

    .line 214
    .line 215
    invoke-interface {p1}, LEi/a;->w0()Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 220
    .line 221
    .line 222
    move-result p0

    .line 223
    if-eqz p0, :cond_9

    .line 224
    .line 225
    invoke-interface {p1}, LEi/a;->O()LEi/X;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    if-nez p0, :cond_9

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_9
    :goto_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    const-string v1, "must override \'\'equals()\'\' in Any"

    .line 235
    .line 236
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-static {v1}, Lgj/j;->f(LEi/k;)Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-eqz v0, :cond_a

    .line 251
    .line 252
    sget-object v0, Lfj/n;->b:Lfj/q;

    .line 253
    .line 254
    invoke-interface {p1}, LEi/k;->d()LEi/k;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    .line 259
    .line 260
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    check-cast p1, LEi/e;

    .line 264
    .line 265
    invoke-interface {p1}, LEi/e;->m()Luj/H;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    const-string v1, "getDefaultType(...)"

    .line 270
    .line 271
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    invoke-static {p1}, LD1/c;->v(Luj/z;)Luj/o0;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-virtual {v0, p1}, Lfj/q;->Y(Luj/z;)Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    new-instance v0, Ljava/lang/StringBuilder;

    .line 283
    .line 284
    const-string v1, " or define \'\'equals(other: "

    .line 285
    .line 286
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    const-string p1, "): Boolean\'\'"

    .line 293
    .line 294
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p1

    .line 301
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    :cond_a
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    return-object p0

    .line 309
    :cond_b
    :goto_5
    return-object v1
.end method
