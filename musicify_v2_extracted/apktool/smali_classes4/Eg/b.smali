.class public LEg/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEg/c;
.implements LRe/Q;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LEg/b;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static c(LX/d;LX/O;Lz0/n;II)LO/v1;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    and-int/lit8 p4, p4, 0x2

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    new-instance p1, LX/O;

    .line 8
    .line 9
    invoke-direct {p1, v1}, LX/O;-><init>(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {p2}, LH/e1;->a(Lz0/n;)LI/y;

    .line 13
    .line 14
    .line 15
    move-result-object p4

    .line 16
    sget-object v2, LI/x1;->a:Ljava/lang/Object;

    .line 17
    .line 18
    int-to-float v2, v1

    .line 19
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const/high16 v3, 0x43c80000    # 400.0f

    .line 24
    .line 25
    const/4 v4, 0x0

    .line 26
    invoke-static {v4, v3, v2, v1}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    sget-object v3, Lp1/o0;->h:Lz0/E1;

    .line 31
    .line 32
    invoke-interface {p2, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, LO1/c;

    .line 37
    .line 38
    sget-object v4, Lp1/o0;->n:Lz0/E1;

    .line 39
    .line 40
    invoke-interface {p2, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, LO1/n;

    .line 45
    .line 46
    and-int/lit8 v5, p3, 0xe

    .line 47
    .line 48
    xor-int/lit8 v5, v5, 0x6

    .line 49
    .line 50
    const/4 v6, 0x4

    .line 51
    if-le v5, v6, :cond_1

    .line 52
    .line 53
    invoke-interface {p2, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-nez v5, :cond_2

    .line 58
    .line 59
    :cond_1
    and-int/lit8 v5, p3, 0x6

    .line 60
    .line 61
    if-ne v5, v6, :cond_3

    .line 62
    .line 63
    :cond_2
    move v5, v1

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    move v5, v0

    .line 66
    :goto_0
    invoke-interface {p2, p4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    or-int/2addr v5, v6

    .line 71
    invoke-interface {p2, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    or-int/2addr v5, v6

    .line 76
    and-int/lit8 v6, p3, 0x70

    .line 77
    .line 78
    xor-int/lit8 v6, v6, 0x30

    .line 79
    .line 80
    const/16 v7, 0x20

    .line 81
    .line 82
    if-le v6, v7, :cond_4

    .line 83
    .line 84
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    if-nez v6, :cond_6

    .line 89
    .line 90
    :cond_4
    and-int/lit8 p3, p3, 0x30

    .line 91
    .line 92
    if-ne p3, v7, :cond_5

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_5
    move v1, v0

    .line 96
    :cond_6
    :goto_1
    or-int p3, v5, v1

    .line 97
    .line 98
    invoke-interface {p2, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    or-int/2addr p3, v1

    .line 103
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    invoke-interface {p2, v1}, Lz0/n;->e(I)Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    or-int/2addr p3, v1

    .line 112
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    if-nez p3, :cond_7

    .line 117
    .line 118
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 119
    .line 120
    if-ne v1, p3, :cond_8

    .line 121
    .line 122
    :cond_7
    new-instance p3, LX/r;

    .line 123
    .line 124
    invoke-direct {p3, p0, v4, v0}, LX/r;-><init>(Ljava/lang/Object;Ljava/io/Serializable;I)V

    .line 125
    .line 126
    .line 127
    new-instance v0, LP/c;

    .line 128
    .line 129
    invoke-direct {v0, p0, p3, p1}, LP/c;-><init>(LX/d;LX/r;LX/O;)V

    .line 130
    .line 131
    .line 132
    sget p0, LP/n;->a:F

    .line 133
    .line 134
    new-instance v1, LP/i;

    .line 135
    .line 136
    invoke-direct {v1, v0, p4, v2}, LP/i;-><init>(LP/c;LI/y;LI/l0;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_8
    check-cast v1, LO/v1;

    .line 143
    .line 144
    return-object v1
.end method

.method public static final d(Lik/c;Lvi/d;)Lbk/c;
    .locals 1

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "kClass"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Lik/c;->Q0(Lvi/d;Ljava/util/List;)Lbk/c;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    invoke-static {p1}, Lfk/a0;->c(Lvi/d;)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    throw p0
.end method

.method public static e(Ljava/lang/String;LL2/b;Loi/l;I)LN2/c;
    .locals 1

    .line 1
    and-int/lit8 v0, p3, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x4

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    sget-object p2, LN2/a;->a:LN2/a;

    .line 11
    .line 12
    :cond_1
    sget-object p3, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object p3, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p3, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-static {p3}, LNj/H;->a(Lei/e;)LUj/d;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    const-string v0, "name"

    .line 29
    .line 30
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v0, "produceMigrations"

    .line 34
    .line 35
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, LN2/c;

    .line 39
    .line 40
    invoke-direct {v0, p0, p1, p2, p3}, LN2/c;-><init>(Ljava/lang/String;LL2/b;Loi/l;LNj/G;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public static final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    instance-of v0, p0, LNj/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, LNj/u;

    .line 6
    .line 7
    iget-object p0, p0, LNj/u;->a:Ljava/lang/Throwable;

    .line 8
    .line 9
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0
.end method

.method public static final g(Lvi/d;)Lbk/c;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "<this>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    new-array v1, v1, [Lbk/c;

    .line 10
    .line 11
    const-string v2, "<this>"

    .line 12
    .line 13
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v2, "args"

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lni/a;->h(Lvi/d;)Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    array-length v4, v1

    .line 26
    invoke-static {v1, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, [Lbk/c;

    .line 31
    .line 32
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Class;->isEnum()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const-class v4, Lbk/e;

    .line 40
    .line 41
    const-class v5, Lbk/h;

    .line 42
    .line 43
    if-eqz v2, :cond_0

    .line 44
    .line 45
    invoke-virtual {v3, v5}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    if-nez v2, :cond_0

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    if-nez v2, :cond_0

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    new-instance v2, Lfk/y;

    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    const-string v4, "getCanonicalName(...)"

    .line 68
    .line 69
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v4, "null cannot be cast to non-null type kotlin.Array<out kotlin.Enum<*>>"

    .line 73
    .line 74
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    check-cast v1, [Ljava/lang/Enum;

    .line 78
    .line 79
    invoke-direct {v2, v3, v1}, Lfk/y;-><init>(Ljava/lang/String;[Ljava/lang/Enum;)V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_15

    .line 83
    .line 84
    :cond_0
    array-length v2, v1

    .line 85
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, [Lbk/c;

    .line 90
    .line 91
    const-string v6, "Companion"

    .line 92
    .line 93
    const/4 v7, 0x0

    .line 94
    const/4 v8, 0x1

    .line 95
    :try_start_0
    invoke-virtual {v3, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-virtual {v6, v8}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v6, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    goto :goto_0

    .line 107
    :catchall_0
    move-object v6, v7

    .line 108
    :goto_0
    if-nez v6, :cond_1

    .line 109
    .line 110
    move-object v2, v7

    .line 111
    goto :goto_1

    .line 112
    :cond_1
    array-length v9, v2

    .line 113
    invoke-static {v2, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    check-cast v2, [Lbk/c;

    .line 118
    .line 119
    invoke-static {v6, v2}, LC3/b;->h(Ljava/lang/Object;[Lbk/c;)Lbk/c;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    :goto_1
    if-eqz v2, :cond_2

    .line 124
    .line 125
    goto/16 :goto_15

    .line 126
    .line 127
    :cond_2
    invoke-virtual {v3}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    const/4 v6, 0x0

    .line 132
    const-string v9, "INSTANCE"

    .line 133
    .line 134
    if-eqz v2, :cond_d

    .line 135
    .line 136
    const-string v10, "java."

    .line 137
    .line 138
    invoke-static {v2, v10, v6}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 139
    .line 140
    .line 141
    move-result v10

    .line 142
    if-nez v10, :cond_d

    .line 143
    .line 144
    const-string v10, "kotlin."

    .line 145
    .line 146
    invoke-static {v2, v10, v6}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-eqz v2, :cond_3

    .line 151
    .line 152
    goto/16 :goto_8

    .line 153
    .line 154
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    const-string v10, "getDeclaredFields(...)"

    .line 159
    .line 160
    invoke-static {v2, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    array-length v10, v2

    .line 164
    move v11, v6

    .line 165
    move v12, v11

    .line 166
    move-object v13, v7

    .line 167
    :goto_2
    if-ge v11, v10, :cond_6

    .line 168
    .line 169
    aget-object v14, v2, v11

    .line 170
    .line 171
    invoke-virtual {v14}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v15

    .line 175
    invoke-static {v15, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v15

    .line 179
    if-eqz v15, :cond_5

    .line 180
    .line 181
    invoke-virtual {v14}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    move-result-object v15

    .line 185
    invoke-static {v15, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v15

    .line 189
    if-eqz v15, :cond_5

    .line 190
    .line 191
    invoke-virtual {v14}, Ljava/lang/reflect/Field;->getModifiers()I

    .line 192
    .line 193
    .line 194
    move-result v15

    .line 195
    invoke-static {v15}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 196
    .line 197
    .line 198
    move-result v15

    .line 199
    if-eqz v15, :cond_5

    .line 200
    .line 201
    if-eqz v12, :cond_4

    .line 202
    .line 203
    :goto_3
    move-object v13, v7

    .line 204
    goto :goto_4

    .line 205
    :cond_4
    move v12, v8

    .line 206
    move-object v13, v14

    .line 207
    :cond_5
    add-int/lit8 v11, v11, 0x1

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_6
    if-nez v12, :cond_7

    .line 211
    .line 212
    goto :goto_3

    .line 213
    :cond_7
    :goto_4
    if-nez v13, :cond_8

    .line 214
    .line 215
    move-object v2, v7

    .line 216
    goto :goto_9

    .line 217
    :cond_8
    invoke-virtual {v13, v7}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v3}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    .line 222
    .line 223
    .line 224
    move-result-object v10

    .line 225
    const-string v11, "getMethods(...)"

    .line 226
    .line 227
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    array-length v11, v10

    .line 231
    move v12, v6

    .line 232
    move v13, v12

    .line 233
    move-object v14, v7

    .line 234
    :goto_5
    if-ge v12, v11, :cond_b

    .line 235
    .line 236
    aget-object v15, v10, v12

    .line 237
    .line 238
    invoke-virtual {v15}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    const-string v8, "serializer"

    .line 243
    .line 244
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    if-eqz v7, :cond_a

    .line 249
    .line 250
    invoke-virtual {v15}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    move-result-object v7

    .line 254
    const-string v8, "getParameterTypes(...)"

    .line 255
    .line 256
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    array-length v7, v7

    .line 260
    if-nez v7, :cond_a

    .line 261
    .line 262
    invoke-virtual {v15}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    move-result-object v7

    .line 266
    const-class v8, Lbk/c;

    .line 267
    .line 268
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v7

    .line 272
    if-eqz v7, :cond_a

    .line 273
    .line 274
    if-eqz v13, :cond_9

    .line 275
    .line 276
    :goto_6
    const/4 v14, 0x0

    .line 277
    goto :goto_7

    .line 278
    :cond_9
    move-object v14, v15

    .line 279
    const/4 v13, 0x1

    .line 280
    :cond_a
    add-int/lit8 v12, v12, 0x1

    .line 281
    .line 282
    const/4 v7, 0x0

    .line 283
    const/4 v8, 0x1

    .line 284
    goto :goto_5

    .line 285
    :cond_b
    if-nez v13, :cond_c

    .line 286
    .line 287
    goto :goto_6

    .line 288
    :cond_c
    :goto_7
    if-nez v14, :cond_e

    .line 289
    .line 290
    :cond_d
    :goto_8
    const/4 v2, 0x0

    .line 291
    goto :goto_9

    .line 292
    :cond_e
    new-array v7, v6, [Ljava/lang/Object;

    .line 293
    .line 294
    invoke-virtual {v14, v2, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    instance-of v7, v2, Lbk/c;

    .line 299
    .line 300
    if-eqz v7, :cond_d

    .line 301
    .line 302
    check-cast v2, Lbk/c;

    .line 303
    .line 304
    :goto_9
    if-eqz v2, :cond_f

    .line 305
    .line 306
    goto/16 :goto_15

    .line 307
    .line 308
    :cond_f
    array-length v2, v1

    .line 309
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    check-cast v1, [Lbk/c;

    .line 314
    .line 315
    invoke-virtual {v3}, Ljava/lang/Class;->getDeclaredClasses()[Ljava/lang/Class;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    const-string v7, "getDeclaredClasses(...)"

    .line 320
    .line 321
    invoke-static {v2, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    array-length v8, v2

    .line 325
    move v10, v6

    .line 326
    :goto_a
    if-ge v10, v8, :cond_11

    .line 327
    .line 328
    aget-object v11, v2, v10

    .line 329
    .line 330
    const-class v12, Lfk/V;

    .line 331
    .line 332
    invoke-virtual {v11, v12}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 333
    .line 334
    .line 335
    move-result-object v12

    .line 336
    if-eqz v12, :cond_10

    .line 337
    .line 338
    goto :goto_b

    .line 339
    :cond_10
    add-int/lit8 v10, v10, 0x1

    .line 340
    .line 341
    goto :goto_a

    .line 342
    :cond_11
    const/4 v11, 0x0

    .line 343
    :goto_b
    if-nez v11, :cond_12

    .line 344
    .line 345
    :catchall_1
    const/4 v8, 0x1

    .line 346
    :catchall_2
    const/4 v10, 0x0

    .line 347
    goto :goto_c

    .line 348
    :cond_12
    invoke-virtual {v11}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    :try_start_1
    invoke-virtual {v3, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 353
    .line 354
    .line 355
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 356
    const/4 v8, 0x1

    .line 357
    :try_start_2
    invoke-virtual {v2, v8}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 358
    .line 359
    .line 360
    const/4 v10, 0x0

    .line 361
    invoke-virtual {v2, v10}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 362
    .line 363
    .line 364
    move-result-object v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 365
    move-object v10, v2

    .line 366
    :goto_c
    if-eqz v10, :cond_13

    .line 367
    .line 368
    array-length v2, v1

    .line 369
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    check-cast v1, [Lbk/c;

    .line 374
    .line 375
    invoke-static {v10, v1}, LC3/b;->h(Ljava/lang/Object;[Lbk/c;)Lbk/c;

    .line 376
    .line 377
    .line 378
    move-result-object v10

    .line 379
    if-eqz v10, :cond_13

    .line 380
    .line 381
    move-object v1, v10

    .line 382
    const/4 v10, 0x0

    .line 383
    goto :goto_12

    .line 384
    :cond_13
    :try_start_3
    invoke-virtual {v3}, Ljava/lang/Class;->getDeclaredClasses()[Ljava/lang/Class;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    array-length v2, v1

    .line 392
    move v7, v6

    .line 393
    const/4 v10, 0x0

    .line 394
    :goto_d
    if-ge v6, v2, :cond_16

    .line 395
    .line 396
    aget-object v11, v1, v6

    .line 397
    .line 398
    invoke-virtual {v11}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v12

    .line 402
    const-string v13, "$serializer"

    .line 403
    .line 404
    invoke-virtual {v12, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v12

    .line 408
    if-eqz v12, :cond_15

    .line 409
    .line 410
    if-eqz v7, :cond_14

    .line 411
    .line 412
    :goto_e
    const/4 v10, 0x0

    .line 413
    goto :goto_f

    .line 414
    :cond_14
    move v7, v8

    .line 415
    move-object v10, v11

    .line 416
    :cond_15
    add-int/lit8 v6, v6, 0x1

    .line 417
    .line 418
    goto :goto_d

    .line 419
    :catch_0
    const/4 v10, 0x0

    .line 420
    goto :goto_11

    .line 421
    :cond_16
    if-nez v7, :cond_17

    .line 422
    .line 423
    goto :goto_e

    .line 424
    :cond_17
    :goto_f
    if-eqz v10, :cond_18

    .line 425
    .line 426
    invoke-virtual {v10, v9}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 427
    .line 428
    .line 429
    move-result-object v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldException; {:try_start_3 .. :try_end_3} :catch_0

    .line 430
    if-eqz v1, :cond_18

    .line 431
    .line 432
    const/4 v10, 0x0

    .line 433
    :try_start_4
    invoke-virtual {v1, v10}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    goto :goto_10

    .line 438
    :cond_18
    const/4 v10, 0x0

    .line 439
    move-object v1, v10

    .line 440
    :goto_10
    instance-of v2, v1, Lbk/c;

    .line 441
    .line 442
    if-eqz v2, :cond_19

    .line 443
    .line 444
    check-cast v1, Lbk/c;
    :try_end_4
    .catch Ljava/lang/NoSuchFieldException; {:try_start_4 .. :try_end_4} :catch_1

    .line 445
    .line 446
    goto :goto_12

    .line 447
    :catch_1
    :cond_19
    :goto_11
    move-object v1, v10

    .line 448
    :goto_12
    if-eqz v1, :cond_1a

    .line 449
    .line 450
    move-object v2, v1

    .line 451
    goto :goto_15

    .line 452
    :cond_1a
    invoke-virtual {v3, v4}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    if-eqz v1, :cond_1b

    .line 457
    .line 458
    goto :goto_13

    .line 459
    :cond_1b
    invoke-virtual {v3, v5}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    check-cast v1, Lbk/h;

    .line 464
    .line 465
    if-eqz v1, :cond_1c

    .line 466
    .line 467
    invoke-interface {v1}, Lbk/h;->with()Ljava/lang/Class;

    .line 468
    .line 469
    .line 470
    move-result-object v1

    .line 471
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 472
    .line 473
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 474
    .line 475
    .line 476
    move-result-object v1

    .line 477
    const-class v4, Lbk/f;

    .line 478
    .line 479
    invoke-virtual {v2, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 484
    .line 485
    .line 486
    move-result v1

    .line 487
    if-eqz v1, :cond_1c

    .line 488
    .line 489
    :goto_13
    new-instance v7, Lbk/f;

    .line 490
    .line 491
    invoke-static {v3}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    invoke-direct {v7, v1}, Lbk/f;-><init>(Lvi/d;)V

    .line 496
    .line 497
    .line 498
    goto :goto_14

    .line 499
    :cond_1c
    move-object v7, v10

    .line 500
    :goto_14
    move-object v2, v7

    .line 501
    :goto_15
    if-nez v2, :cond_1d

    .line 502
    .line 503
    sget-object v1, Lfk/h0;->a:Lci/c;

    .line 504
    .line 505
    invoke-virtual {v1, v0}, Lci/c;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    check-cast v0, Lbk/c;

    .line 510
    .line 511
    return-object v0

    .line 512
    :cond_1d
    return-object v2
.end method

.method public static h(II)I
    .locals 1

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    if-gt p1, p0, :cond_0

    .line 4
    .line 5
    return p0

    .line 6
    :cond_0
    shr-int/lit8 v0, p0, 0x1

    .line 7
    .line 8
    add-int/2addr p0, v0

    .line 9
    add-int/lit8 p0, p0, 0x1

    .line 10
    .line 11
    if-ge p0, p1, :cond_1

    .line 12
    .line 13
    add-int/lit8 p1, p1, -0x1

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    add-int/2addr p0, p0

    .line 20
    :cond_1
    if-gez p0, :cond_2

    .line 21
    .line 22
    const p0, 0x7fffffff

    .line 23
    .line 24
    .line 25
    :cond_2
    return p0

    .line 26
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 27
    .line 28
    const-string p1, "cannot store more than Integer.MAX_VALUE elements"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LEg/b;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->V()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 30
    .line 31
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->s()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public b([Ljava/lang/StackTraceElement;)[Ljava/lang/StackTraceElement;
    .locals 13

    .line 1
    new-instance p0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v0, p1

    .line 7
    new-array v0, v0, [Ljava/lang/StackTraceElement;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v5, v1

    .line 12
    move v3, v2

    .line 13
    move v4, v3

    .line 14
    :goto_0
    array-length v6, p1

    .line 15
    if-ge v3, v6, :cond_5

    .line 16
    .line 17
    aget-object v6, p1, v3

    .line 18
    .line 19
    invoke-virtual {p0, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    check-cast v7, Ljava/lang/Integer;

    .line 24
    .line 25
    if-eqz v7, :cond_4

    .line 26
    .line 27
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    sub-int v9, v3, v8

    .line 32
    .line 33
    add-int v10, v3, v9

    .line 34
    .line 35
    array-length v11, p1

    .line 36
    if-le v10, v11, :cond_0

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_0
    move v10, v2

    .line 40
    :goto_1
    if-ge v10, v9, :cond_2

    .line 41
    .line 42
    add-int v11, v8, v10

    .line 43
    .line 44
    aget-object v11, p1, v11

    .line 45
    .line 46
    add-int v12, v3, v10

    .line 47
    .line 48
    aget-object v12, p1, v12

    .line 49
    .line 50
    invoke-virtual {v11, v12}, Ljava/lang/StackTraceElement;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v11

    .line 54
    if-nez v11, :cond_1

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_1
    add-int/lit8 v10, v10, 0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    sub-int v7, v3, v7

    .line 65
    .line 66
    const/16 v8, 0xa

    .line 67
    .line 68
    if-ge v5, v8, :cond_3

    .line 69
    .line 70
    invoke-static {p1, v3, v0, v4, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 71
    .line 72
    .line 73
    add-int/2addr v4, v7

    .line 74
    add-int/lit8 v5, v5, 0x1

    .line 75
    .line 76
    :cond_3
    add-int/lit8 v7, v7, -0x1

    .line 77
    .line 78
    add-int/2addr v7, v3

    .line 79
    goto :goto_3

    .line 80
    :cond_4
    :goto_2
    aget-object v5, p1, v3

    .line 81
    .line 82
    aput-object v5, v0, v4

    .line 83
    .line 84
    add-int/lit8 v4, v4, 0x1

    .line 85
    .line 86
    move v5, v1

    .line 87
    move v7, v3

    .line 88
    :goto_3
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-virtual {p0, v6, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    add-int/lit8 v3, v7, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_5
    new-array p0, v4, [Ljava/lang/StackTraceElement;

    .line 99
    .line 100
    invoke-static {v0, v2, p0, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 101
    .line 102
    .line 103
    array-length v0, p1

    .line 104
    if-ge v4, v0, :cond_6

    .line 105
    .line 106
    return-object p0

    .line 107
    :cond_6
    return-object p1
.end method
