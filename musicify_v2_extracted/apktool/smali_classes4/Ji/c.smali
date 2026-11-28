.class public final LJi/c;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Ljava/lang/Class;)Lij/f;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Class;->isArray()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    sget-object v1, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    new-instance p0, Lij/f;

    .line 30
    .line 31
    sget-object v1, LBi/s$a;->d:Ldj/d;

    .line 32
    .line 33
    invoke-virtual {v1}, Ldj/d;->g()Ldj/c;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v2, Ldj/b;

    .line 38
    .line 39
    invoke-virtual {v1}, Ldj/c;->b()Ldj/c;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    iget-object v1, v1, Ldj/c;->a:Ldj/d;

    .line 44
    .line 45
    invoke-virtual {v1}, Ldj/d;->f()Ldj/f;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-direct {v2, v3, v1}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 50
    .line 51
    .line 52
    invoke-direct {p0, v2, v0}, Lij/f;-><init>(Ldj/b;I)V

    .line 53
    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Llj/c;->g(Ljava/lang/String;)Llj/c;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0}, Llj/c;->p()LBi/p;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    const-string v1, "getPrimitiveType(...)"

    .line 69
    .line 70
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v1, "topLevelFqName"

    .line 74
    .line 75
    if-lez v0, :cond_2

    .line 76
    .line 77
    new-instance v2, Lij/f;

    .line 78
    .line 79
    invoke-virtual {p0}, LBi/p;->g()Ldj/c;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance v1, Ldj/b;

    .line 87
    .line 88
    invoke-virtual {p0}, Ldj/c;->b()Ldj/c;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 93
    .line 94
    invoke-virtual {p0}, Ldj/d;->f()Ldj/f;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-direct {v1, v3, p0}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 99
    .line 100
    .line 101
    add-int/lit8 v0, v0, -0x1

    .line 102
    .line 103
    invoke-direct {v2, v1, v0}, Lij/f;-><init>(Ldj/b;I)V

    .line 104
    .line 105
    .line 106
    return-object v2

    .line 107
    :cond_2
    new-instance v2, Lij/f;

    .line 108
    .line 109
    invoke-virtual {p0}, LBi/p;->o()Ldj/c;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    new-instance v1, Ldj/b;

    .line 117
    .line 118
    invoke-virtual {p0}, Ldj/c;->b()Ldj/c;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 123
    .line 124
    invoke-virtual {p0}, Ldj/d;->f()Ldj/f;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-direct {v1, v3, p0}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 129
    .line 130
    .line 131
    invoke-direct {v2, v1, v0}, Lij/f;-><init>(Ldj/b;I)V

    .line 132
    .line 133
    .line 134
    return-object v2

    .line 135
    :cond_3
    invoke-static {p0}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    sget-object v1, LDi/c;->a:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {p0}, Ldj/b;->a()Ldj/c;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    const-string v2, "fqName"

    .line 146
    .line 147
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    sget-object v2, LDi/c;->h:Ljava/util/HashMap;

    .line 151
    .line 152
    iget-object v1, v1, Ldj/c;->a:Ldj/d;

    .line 153
    .line 154
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    check-cast v1, Ldj/b;

    .line 159
    .line 160
    if-nez v1, :cond_4

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_4
    move-object p0, v1

    .line 164
    :goto_1
    new-instance v1, Lij/f;

    .line 165
    .line 166
    invoke-direct {v1, p0, v0}, Lij/f;-><init>(Ldj/b;I)V

    .line 167
    .line 168
    .line 169
    return-object v1
.end method

.method public static b(LWi/u$c;Ljava/lang/annotation/Annotation;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lni/a;->f(Ljava/lang/annotation/Annotation;)Lvi/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lni/a;->h(Lvi/d;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, LJi/b;

    .line 14
    .line 15
    invoke-direct {v2, p1}, LJi/b;-><init>(Ljava/lang/annotation/Annotation;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, v1, v2}, LWi/u$c;->b(Ldj/b;LJi/b;)LWi/u$a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-static {p0, p1, v0}, LJi/c;->c(LWi/u$a;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public static c(LWi/u$a;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V
    .locals 8

    .line 1
    invoke-virtual {p2}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, LD1/c;->s([Ljava/lang/Object;)Lkotlin/jvm/internal/b;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :catch_0
    :goto_0
    invoke-virtual {p2}, Lkotlin/jvm/internal/b;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_d

    .line 14
    .line 15
    invoke-virtual {p2}, Lkotlin/jvm/internal/b;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/reflect/Method;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    :try_start_0
    new-array v2, v1, [Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {v0, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const-class v4, Ljava/lang/Class;

    .line 44
    .line 45
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_0

    .line 50
    .line 51
    check-cast v2, Ljava/lang/Class;

    .line 52
    .line 53
    invoke-static {v2}, LJi/c;->a(Ljava/lang/Class;)Lij/f;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-interface {p0, v0, v1}, LWi/u$a;->b(Ldj/f;Lij/f;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    sget-object v5, LJi/h;->a:Ljava/util/Set;

    .line 62
    .line 63
    invoke-interface {v5, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-eqz v5, :cond_1

    .line 68
    .line 69
    invoke-interface {p0, v0, v2}, LWi/u$a;->c(Ldj/f;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    sget-object v5, LKi/f;->a:Ljava/util/List;

    .line 74
    .line 75
    const-class v5, Ljava/lang/Enum;

    .line 76
    .line 77
    invoke-virtual {v5, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-eqz v5, :cond_3

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/Class;->isEnum()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_2

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    invoke-virtual {v3}, Ljava/lang/Class;->getEnclosingClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    :goto_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v3}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v2, Ljava/lang/Enum;

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-static {v2}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-interface {p0, v0, v1, v2}, LWi/u$a;->d(Ldj/f;Ldj/b;Ldj/f;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    const-class v5, Ljava/lang/annotation/Annotation;

    .line 116
    .line 117
    invoke-virtual {v5, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-eqz v6, :cond_5

    .line 122
    .line 123
    invoke-virtual {v3}, Ljava/lang/Class;->getInterfaces()[Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const-string v3, "getInterfaces(...)"

    .line 128
    .line 129
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v1}, Lbi/n;->f0([Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    check-cast v1, Ljava/lang/Class;

    .line 137
    .line 138
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v1}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    invoke-interface {p0, v3, v0}, LWi/u$a;->e(Ldj/b;Ldj/f;)LWi/u$a;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    if-nez v0, :cond_4

    .line 150
    .line 151
    goto/16 :goto_0

    .line 152
    .line 153
    :cond_4
    check-cast v2, Ljava/lang/annotation/Annotation;

    .line 154
    .line 155
    invoke-static {v0, v2, v1}, LJi/c;->c(LWi/u$a;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    .line 156
    .line 157
    .line 158
    goto/16 :goto_0

    .line 159
    .line 160
    :cond_5
    invoke-virtual {v3}, Ljava/lang/Class;->isArray()Z

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    if-eqz v6, :cond_c

    .line 165
    .line 166
    invoke-interface {p0, v0}, LWi/u$a;->f(Ldj/f;)LWi/u$b;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    if-nez v0, :cond_6

    .line 171
    .line 172
    goto/16 :goto_0

    .line 173
    .line 174
    :cond_6
    invoke-virtual {v3}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-virtual {v3}, Ljava/lang/Class;->isEnum()Z

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    if-eqz v6, :cond_7

    .line 183
    .line 184
    invoke-static {v3}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    check-cast v2, [Ljava/lang/Object;

    .line 189
    .line 190
    array-length v4, v2

    .line 191
    :goto_2
    if-ge v1, v4, :cond_b

    .line 192
    .line 193
    aget-object v5, v2, v1

    .line 194
    .line 195
    const-string v6, "null cannot be cast to non-null type kotlin.Enum<*>"

    .line 196
    .line 197
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    check-cast v5, Ljava/lang/Enum;

    .line 201
    .line 202
    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    invoke-static {v5}, Ldj/f;->o(Ljava/lang/String;)Ldj/f;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    invoke-interface {v0, v3, v5}, LWi/u$b;->e(Ldj/b;Ldj/f;)V

    .line 211
    .line 212
    .line 213
    add-int/lit8 v1, v1, 0x1

    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_7
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v4

    .line 220
    if-eqz v4, :cond_8

    .line 221
    .line 222
    check-cast v2, [Ljava/lang/Object;

    .line 223
    .line 224
    array-length v3, v2

    .line 225
    :goto_3
    if-ge v1, v3, :cond_b

    .line 226
    .line 227
    aget-object v4, v2, v1

    .line 228
    .line 229
    const-string v5, "null cannot be cast to non-null type java.lang.Class<*>"

    .line 230
    .line 231
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    check-cast v4, Ljava/lang/Class;

    .line 235
    .line 236
    invoke-static {v4}, LJi/c;->a(Ljava/lang/Class;)Lij/f;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-interface {v0, v4}, LWi/u$b;->b(Lij/f;)V

    .line 241
    .line 242
    .line 243
    add-int/lit8 v1, v1, 0x1

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_8
    invoke-virtual {v5, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 247
    .line 248
    .line 249
    move-result v4

    .line 250
    if-eqz v4, :cond_a

    .line 251
    .line 252
    check-cast v2, [Ljava/lang/Object;

    .line 253
    .line 254
    array-length v4, v2

    .line 255
    :goto_4
    if-ge v1, v4, :cond_b

    .line 256
    .line 257
    aget-object v5, v2, v1

    .line 258
    .line 259
    invoke-static {v3}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 260
    .line 261
    .line 262
    move-result-object v6

    .line 263
    invoke-interface {v0, v6}, LWi/u$b;->c(Ldj/b;)LWi/u$a;

    .line 264
    .line 265
    .line 266
    move-result-object v6

    .line 267
    if-nez v6, :cond_9

    .line 268
    .line 269
    goto :goto_5

    .line 270
    :cond_9
    const-string v7, "null cannot be cast to non-null type kotlin.Annotation"

    .line 271
    .line 272
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 273
    .line 274
    .line 275
    check-cast v5, Ljava/lang/annotation/Annotation;

    .line 276
    .line 277
    invoke-static {v6, v5, v3}, LJi/c;->c(LWi/u$a;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V

    .line 278
    .line 279
    .line 280
    :goto_5
    add-int/lit8 v1, v1, 0x1

    .line 281
    .line 282
    goto :goto_4

    .line 283
    :cond_a
    check-cast v2, [Ljava/lang/Object;

    .line 284
    .line 285
    array-length v3, v2

    .line 286
    :goto_6
    if-ge v1, v3, :cond_b

    .line 287
    .line 288
    aget-object v4, v2, v1

    .line 289
    .line 290
    invoke-interface {v0, v4}, LWi/u$b;->d(Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    add-int/lit8 v1, v1, 0x1

    .line 294
    .line 295
    goto :goto_6

    .line 296
    :cond_b
    invoke-interface {v0}, LWi/u$b;->a()V

    .line 297
    .line 298
    .line 299
    goto/16 :goto_0

    .line 300
    .line 301
    :cond_c
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 302
    .line 303
    new-instance p1, Ljava/lang/StringBuilder;

    .line 304
    .line 305
    const-string p2, "Unsupported annotation argument value ("

    .line 306
    .line 307
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    const-string p2, "): "

    .line 314
    .line 315
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 326
    .line 327
    .line 328
    throw p0

    .line 329
    :cond_d
    invoke-interface {p0}, LWi/u$a;->a()V

    .line 330
    .line 331
    .line 332
    return-void
.end method
