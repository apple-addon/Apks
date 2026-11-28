.class public final Lud/a;
.super Lde/f;
.source "MusicApp"

# interfaces
.implements Lud/D;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lud/a$a;
    }
.end annotation


# static fields
.field public static final L:Lud/a$a;


# instance fields
.field public transient H:Ljava/lang/Boolean;

.field public final b:Lod/g;

.field public final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:LAd/m;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lod/g;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Lod/a;

.field public final g:LAd/n;

.field public final h:Lqd/f;

.field public final j:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final k:LBd/a;

.field public l:Lud/a$a;

.field public x:Lud/j;

.field public y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lud/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lud/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    invoke-direct {v0, v1, v2, v2}, Lud/a$a;-><init>(Lud/c;Ljava/util/List;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lud/a;->L:Lud/a$a;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    const/4 v0, 0x0

    const/16 v1, 0x1b

    .line 1
    invoke-direct {p0, v0, v1}, Lde/f;-><init>(ZI)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lud/a;->b:Lod/g;

    .line 3
    iput-object p1, p0, Lud/a;->c:Ljava/lang/Class;

    .line 4
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lud/a;->e:Ljava/util/List;

    .line 5
    iput-object v0, p0, Lud/a;->j:Ljava/lang/Class;

    .line 6
    sget-object p1, Lud/m;->a:Lud/m$c;

    iput-object p1, p0, Lud/a;->k:LBd/a;

    .line 7
    sget-object p1, LAd/m;->g:LAd/m;

    .line 8
    iput-object p1, p0, Lud/a;->d:LAd/m;

    .line 9
    iput-object v0, p0, Lud/a;->f:Lod/a;

    .line 10
    iput-object v0, p0, Lud/a;->h:Lqd/f;

    .line 11
    iput-object v0, p0, Lud/a;->g:LAd/n;

    return-void
.end method

.method public constructor <init>(Lod/g;Ljava/lang/Class;Ljava/util/List;Ljava/lang/Class;LBd/a;LAd/m;Lod/a;Lqd/f;LAd/n;)V
    .locals 2

    const/4 v0, 0x0

    const/16 v1, 0x1b

    .line 12
    invoke-direct {p0, v0, v1}, Lde/f;-><init>(ZI)V

    .line 13
    iput-object p1, p0, Lud/a;->b:Lod/g;

    .line 14
    iput-object p2, p0, Lud/a;->c:Ljava/lang/Class;

    .line 15
    iput-object p3, p0, Lud/a;->e:Ljava/util/List;

    .line 16
    iput-object p4, p0, Lud/a;->j:Ljava/lang/Class;

    .line 17
    iput-object p5, p0, Lud/a;->k:LBd/a;

    .line 18
    iput-object p6, p0, Lud/a;->d:LAd/m;

    .line 19
    iput-object p7, p0, Lud/a;->f:Lod/a;

    .line 20
    iput-object p8, p0, Lud/a;->h:Lqd/f;

    .line 21
    iput-object p9, p0, Lud/a;->g:LAd/n;

    return-void
.end method


# virtual methods
.method public final J(Ljava/lang/reflect/Type;)Lod/g;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lud/a;->g:LAd/n;

    .line 3
    .line 4
    iget-object p0, p0, Lud/a;->d:LAd/m;

    .line 5
    .line 6
    invoke-virtual {v1, v0, p1, p0}, LAd/n;->b(LAd/c;Ljava/lang/reflect/Type;LAd/m;)Lod/g;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lud/a;->k:LBd/a;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LBd/a;->a(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final T0()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lud/a;->c:Ljava/lang/Class;

    .line 2
    .line 3
    return-object p0
.end method

.method public final V0()Lod/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lud/a;->b:Lod/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const-class v1, Lud/a;

    .line 6
    .line 7
    invoke-static {v1, p1}, LBd/g;->k(Ljava/lang/Class;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    return v2

    .line 15
    :cond_1
    check-cast p1, Lud/a;

    .line 16
    .line 17
    iget-object p1, p1, Lud/a;->c:Ljava/lang/Class;

    .line 18
    .line 19
    iget-object p0, p0, Lud/a;->c:Ljava/lang/Class;

    .line 20
    .line 21
    if-ne p1, p0, :cond_2

    .line 22
    .line 23
    return v0

    .line 24
    :cond_2
    return v2
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lud/a;->c:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final h1()Lud/a$a;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lud/a;->l:Lud/a$a;

    .line 4
    .line 5
    if-nez v1, :cond_25

    .line 6
    .line 7
    iget-object v1, v0, Lud/a;->b:Lod/g;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    sget-object v1, Lud/a;->L:Lud/a$a;

    .line 12
    .line 13
    goto/16 :goto_15

    .line 14
    .line 15
    :cond_0
    new-instance v2, Lud/d;

    .line 16
    .line 17
    iget-object v3, v0, Lud/a;->f:Lod/a;

    .line 18
    .line 19
    invoke-direct {v2, v3, v0}, Lud/d;-><init>(Lod/a;Lud/a;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, v1, Lod/g;->b:Ljava/lang/Class;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Class;->isEnum()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const/4 v5, 0x0

    .line 29
    if-nez v3, :cond_5

    .line 30
    .line 31
    invoke-static {v1}, LBd/g;->i(Ljava/lang/Class;)[LBd/g$a;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    array-length v6, v3

    .line 36
    move-object v8, v5

    .line 37
    move-object v9, v8

    .line 38
    const/4 v7, 0x0

    .line 39
    :goto_0
    if-ge v7, v6, :cond_6

    .line 40
    .line 41
    aget-object v10, v3, v7

    .line 42
    .line 43
    iget-object v11, v10, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 44
    .line 45
    invoke-virtual {v11}, Ljava/lang/reflect/Constructor;->isSynthetic()Z

    .line 46
    .line 47
    .line 48
    move-result v11

    .line 49
    if-eqz v11, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    iget v11, v10, LBd/g$a;->c:I

    .line 53
    .line 54
    if-gez v11, :cond_2

    .line 55
    .line 56
    iget-object v11, v10, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 57
    .line 58
    invoke-virtual {v11}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    move-result-object v11

    .line 62
    array-length v11, v11

    .line 63
    iput v11, v10, LBd/g$a;->c:I

    .line 64
    .line 65
    :cond_2
    if-nez v11, :cond_3

    .line 66
    .line 67
    move-object v8, v10

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    if-nez v9, :cond_4

    .line 70
    .line 71
    new-instance v9, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    :cond_4
    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    :goto_1
    add-int/lit8 v7, v7, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_5
    move-object v8, v5

    .line 83
    move-object v9, v8

    .line 84
    :cond_6
    iget-object v3, v0, Lud/a;->j:Ljava/lang/Class;

    .line 85
    .line 86
    if-nez v9, :cond_8

    .line 87
    .line 88
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 89
    .line 90
    if-nez v8, :cond_7

    .line 91
    .line 92
    move-object/from16 v17, v1

    .line 93
    .line 94
    goto/16 :goto_9

    .line 95
    .line 96
    :cond_7
    const/4 v7, 0x0

    .line 97
    goto :goto_3

    .line 98
    :cond_8
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    new-instance v7, Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-direct {v7, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 105
    .line 106
    .line 107
    const/4 v10, 0x0

    .line 108
    :goto_2
    if-ge v10, v6, :cond_9

    .line 109
    .line 110
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    add-int/lit8 v10, v10, 0x1

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_9
    move-object/from16 v18, v7

    .line 117
    .line 118
    move v7, v6

    .line 119
    move-object/from16 v6, v18

    .line 120
    .line 121
    :goto_3
    if-eqz v3, :cond_10

    .line 122
    .line 123
    invoke-static {v3}, LBd/g;->i(Ljava/lang/Class;)[LBd/g$a;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    array-length v11, v10

    .line 128
    move-object v13, v5

    .line 129
    const/4 v12, 0x0

    .line 130
    :goto_4
    if-ge v12, v11, :cond_10

    .line 131
    .line 132
    aget-object v14, v10, v12

    .line 133
    .line 134
    iget v15, v14, LBd/g$a;->c:I

    .line 135
    .line 136
    iget-object v4, v14, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 137
    .line 138
    if-gez v15, :cond_a

    .line 139
    .line 140
    invoke-virtual {v4}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    move-result-object v15

    .line 144
    array-length v15, v15

    .line 145
    iput v15, v14, LBd/g$a;->c:I

    .line 146
    .line 147
    :cond_a
    if-nez v15, :cond_c

    .line 148
    .line 149
    if-eqz v8, :cond_b

    .line 150
    .line 151
    invoke-virtual {v2, v8, v14}, Lud/d;->g(LBd/g$a;LBd/g$a;)Lud/c;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    iput-object v4, v2, Lud/d;->e:Lud/c;

    .line 156
    .line 157
    move-object/from16 v17, v1

    .line 158
    .line 159
    move-object v8, v5

    .line 160
    goto :goto_7

    .line 161
    :cond_b
    move-object/from16 v17, v1

    .line 162
    .line 163
    goto :goto_7

    .line 164
    :cond_c
    if-eqz v9, :cond_b

    .line 165
    .line 166
    if-nez v13, :cond_d

    .line 167
    .line 168
    new-array v13, v7, [Lud/t;

    .line 169
    .line 170
    const/4 v15, 0x0

    .line 171
    :goto_5
    if-ge v15, v7, :cond_d

    .line 172
    .line 173
    new-instance v5, Lud/t;

    .line 174
    .line 175
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v16

    .line 179
    move-object/from16 v17, v1

    .line 180
    .line 181
    move-object/from16 v1, v16

    .line 182
    .line 183
    check-cast v1, LBd/g$a;

    .line 184
    .line 185
    iget-object v1, v1, LBd/g$a;->a:Ljava/lang/reflect/Constructor;

    .line 186
    .line 187
    invoke-direct {v5, v1}, Lud/t;-><init>(Ljava/lang/reflect/Constructor;)V

    .line 188
    .line 189
    .line 190
    aput-object v5, v13, v15

    .line 191
    .line 192
    add-int/lit8 v15, v15, 0x1

    .line 193
    .line 194
    move-object/from16 v1, v17

    .line 195
    .line 196
    const/4 v5, 0x0

    .line 197
    goto :goto_5

    .line 198
    :cond_d
    move-object/from16 v17, v1

    .line 199
    .line 200
    new-instance v1, Lud/t;

    .line 201
    .line 202
    invoke-direct {v1, v4}, Lud/t;-><init>(Ljava/lang/reflect/Constructor;)V

    .line 203
    .line 204
    .line 205
    const/4 v4, 0x0

    .line 206
    :goto_6
    if-ge v4, v7, :cond_f

    .line 207
    .line 208
    aget-object v5, v13, v4

    .line 209
    .line 210
    invoke-virtual {v1, v5}, Lud/t;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v5

    .line 214
    if-eqz v5, :cond_e

    .line 215
    .line 216
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    check-cast v1, LBd/g$a;

    .line 221
    .line 222
    invoke-virtual {v2, v1, v14}, Lud/d;->i(LBd/g$a;LBd/g$a;)Lud/c;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    invoke-interface {v6, v4, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    goto :goto_7

    .line 230
    :cond_e
    add-int/lit8 v4, v4, 0x1

    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_f
    :goto_7
    add-int/lit8 v12, v12, 0x1

    .line 234
    .line 235
    move-object/from16 v1, v17

    .line 236
    .line 237
    const/4 v5, 0x0

    .line 238
    goto :goto_4

    .line 239
    :cond_10
    move-object/from16 v17, v1

    .line 240
    .line 241
    const/4 v1, 0x0

    .line 242
    if-eqz v8, :cond_11

    .line 243
    .line 244
    invoke-virtual {v2, v8, v1}, Lud/d;->g(LBd/g$a;LBd/g$a;)Lud/c;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    iput-object v4, v2, Lud/d;->e:Lud/c;

    .line 249
    .line 250
    :cond_11
    const/4 v4, 0x0

    .line 251
    :goto_8
    if-ge v4, v7, :cond_13

    .line 252
    .line 253
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    check-cast v5, Lud/c;

    .line 258
    .line 259
    if-nez v5, :cond_12

    .line 260
    .line 261
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v5

    .line 265
    check-cast v5, LBd/g$a;

    .line 266
    .line 267
    invoke-virtual {v2, v5, v1}, Lud/d;->i(LBd/g$a;LBd/g$a;)Lud/c;

    .line 268
    .line 269
    .line 270
    move-result-object v5

    .line 271
    invoke-interface {v6, v4, v5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    :cond_12
    add-int/lit8 v4, v4, 0x1

    .line 275
    .line 276
    const/4 v1, 0x0

    .line 277
    goto :goto_8

    .line 278
    :cond_13
    :goto_9
    invoke-static/range {v17 .. v17}, LBd/g;->h(Ljava/lang/Class;)[Ljava/lang/reflect/Method;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    array-length v4, v1

    .line 283
    const/4 v5, 0x0

    .line 284
    const/4 v7, 0x0

    .line 285
    :goto_a
    if-ge v7, v4, :cond_16

    .line 286
    .line 287
    aget-object v8, v1, v7

    .line 288
    .line 289
    invoke-virtual {v8}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 290
    .line 291
    .line 292
    move-result v9

    .line 293
    invoke-static {v9}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 294
    .line 295
    .line 296
    move-result v9

    .line 297
    if-nez v9, :cond_14

    .line 298
    .line 299
    goto :goto_b

    .line 300
    :cond_14
    if-nez v5, :cond_15

    .line 301
    .line 302
    new-instance v5, Ljava/util/ArrayList;

    .line 303
    .line 304
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 305
    .line 306
    .line 307
    :cond_15
    invoke-interface {v5, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    :goto_b
    add-int/lit8 v7, v7, 0x1

    .line 311
    .line 312
    goto :goto_a

    .line 313
    :cond_16
    if-nez v5, :cond_17

    .line 314
    .line 315
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 316
    .line 317
    goto/16 :goto_12

    .line 318
    .line 319
    :cond_17
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 320
    .line 321
    .line 322
    move-result v1

    .line 323
    new-instance v4, Ljava/util/ArrayList;

    .line 324
    .line 325
    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 326
    .line 327
    .line 328
    const/4 v7, 0x0

    .line 329
    :goto_c
    if-ge v7, v1, :cond_18

    .line 330
    .line 331
    const/4 v8, 0x0

    .line 332
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    add-int/lit8 v7, v7, 0x1

    .line 336
    .line 337
    goto :goto_c

    .line 338
    :cond_18
    if-eqz v3, :cond_1d

    .line 339
    .line 340
    invoke-virtual {v3}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    array-length v7, v3

    .line 345
    const/4 v8, 0x0

    .line 346
    const/4 v9, 0x0

    .line 347
    :goto_d
    if-ge v9, v7, :cond_1d

    .line 348
    .line 349
    aget-object v10, v3, v9

    .line 350
    .line 351
    invoke-virtual {v10}, Ljava/lang/reflect/Method;->getModifiers()I

    .line 352
    .line 353
    .line 354
    move-result v11

    .line 355
    invoke-static {v11}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 356
    .line 357
    .line 358
    move-result v11

    .line 359
    if-nez v11, :cond_19

    .line 360
    .line 361
    goto :goto_10

    .line 362
    :cond_19
    if-nez v8, :cond_1a

    .line 363
    .line 364
    new-array v8, v1, [Lud/t;

    .line 365
    .line 366
    const/4 v11, 0x0

    .line 367
    :goto_e
    if-ge v11, v1, :cond_1a

    .line 368
    .line 369
    new-instance v12, Lud/t;

    .line 370
    .line 371
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v13

    .line 375
    check-cast v13, Ljava/lang/reflect/Method;

    .line 376
    .line 377
    invoke-direct {v12, v13}, Lud/t;-><init>(Ljava/lang/reflect/Method;)V

    .line 378
    .line 379
    .line 380
    aput-object v12, v8, v11

    .line 381
    .line 382
    add-int/lit8 v11, v11, 0x1

    .line 383
    .line 384
    goto :goto_e

    .line 385
    :cond_1a
    new-instance v11, Lud/t;

    .line 386
    .line 387
    invoke-direct {v11, v10}, Lud/t;-><init>(Ljava/lang/reflect/Method;)V

    .line 388
    .line 389
    .line 390
    const/4 v12, 0x0

    .line 391
    :goto_f
    if-ge v12, v1, :cond_1c

    .line 392
    .line 393
    aget-object v13, v8, v12

    .line 394
    .line 395
    invoke-virtual {v11, v13}, Lud/t;->equals(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v13

    .line 399
    if-eqz v13, :cond_1b

    .line 400
    .line 401
    invoke-interface {v5, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v11

    .line 405
    check-cast v11, Ljava/lang/reflect/Method;

    .line 406
    .line 407
    invoke-virtual {v2, v11, v10}, Lud/d;->h(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)Lud/h;

    .line 408
    .line 409
    .line 410
    move-result-object v10

    .line 411
    invoke-virtual {v4, v12, v10}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    goto :goto_10

    .line 415
    :cond_1b
    add-int/lit8 v12, v12, 0x1

    .line 416
    .line 417
    goto :goto_f

    .line 418
    :cond_1c
    :goto_10
    add-int/lit8 v9, v9, 0x1

    .line 419
    .line 420
    goto :goto_d

    .line 421
    :cond_1d
    const/4 v3, 0x0

    .line 422
    :goto_11
    if-ge v3, v1, :cond_1f

    .line 423
    .line 424
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v7

    .line 428
    check-cast v7, Lud/h;

    .line 429
    .line 430
    if-nez v7, :cond_1e

    .line 431
    .line 432
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    check-cast v7, Ljava/lang/reflect/Method;

    .line 437
    .line 438
    const/4 v8, 0x0

    .line 439
    invoke-virtual {v2, v7, v8}, Lud/d;->h(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)Lud/h;

    .line 440
    .line 441
    .line 442
    move-result-object v7

    .line 443
    invoke-virtual {v4, v3, v7}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    :cond_1e
    add-int/lit8 v3, v3, 0x1

    .line 447
    .line 448
    goto :goto_11

    .line 449
    :cond_1f
    move-object v1, v4

    .line 450
    :goto_12
    iget-object v3, v2, Lud/q;->a:Lod/a;

    .line 451
    .line 452
    if-eqz v3, :cond_24

    .line 453
    .line 454
    iget-object v4, v2, Lud/d;->e:Lud/c;

    .line 455
    .line 456
    if-eqz v4, :cond_20

    .line 457
    .line 458
    invoke-virtual {v3, v4}, Lod/a;->V(Lud/g;)Z

    .line 459
    .line 460
    .line 461
    move-result v4

    .line 462
    if-eqz v4, :cond_20

    .line 463
    .line 464
    const/4 v8, 0x0

    .line 465
    iput-object v8, v2, Lud/d;->e:Lud/c;

    .line 466
    .line 467
    :cond_20
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 468
    .line 469
    .line 470
    move-result v4

    .line 471
    :cond_21
    :goto_13
    add-int/lit8 v4, v4, -0x1

    .line 472
    .line 473
    if-ltz v4, :cond_22

    .line 474
    .line 475
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v5

    .line 479
    check-cast v5, Lud/g;

    .line 480
    .line 481
    invoke-virtual {v3, v5}, Lod/a;->V(Lud/g;)Z

    .line 482
    .line 483
    .line 484
    move-result v5

    .line 485
    if-eqz v5, :cond_21

    .line 486
    .line 487
    invoke-interface {v6, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    goto :goto_13

    .line 491
    :cond_22
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 492
    .line 493
    .line 494
    move-result v4

    .line 495
    :cond_23
    :goto_14
    add-int/lit8 v4, v4, -0x1

    .line 496
    .line 497
    if-ltz v4, :cond_24

    .line 498
    .line 499
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v5

    .line 503
    check-cast v5, Lud/g;

    .line 504
    .line 505
    invoke-virtual {v3, v5}, Lod/a;->V(Lud/g;)Z

    .line 506
    .line 507
    .line 508
    move-result v5

    .line 509
    if-eqz v5, :cond_23

    .line 510
    .line 511
    invoke-interface {v1, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    goto :goto_14

    .line 515
    :cond_24
    new-instance v3, Lud/a$a;

    .line 516
    .line 517
    iget-object v2, v2, Lud/d;->e:Lud/c;

    .line 518
    .line 519
    invoke-direct {v3, v2, v6, v1}, Lud/a$a;-><init>(Lud/c;Ljava/util/List;Ljava/util/List;)V

    .line 520
    .line 521
    .line 522
    move-object v1, v3

    .line 523
    :goto_15
    iput-object v1, v0, Lud/a;->l:Lud/a$a;

    .line 524
    .line 525
    :cond_25
    return-object v1
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lud/a;->c:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final i1()Ljava/util/List;
    .locals 6

    .line 1
    iget-object v0, p0, Lud/a;->y:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lud/a;->b:Lod/g;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    new-instance v1, Lud/f;

    .line 13
    .line 14
    iget-object v2, p0, Lud/a;->h:Lqd/f;

    .line 15
    .line 16
    iget-object v3, p0, Lud/a;->f:Lod/a;

    .line 17
    .line 18
    iget-object v4, p0, Lud/a;->g:LAd/n;

    .line 19
    .line 20
    invoke-direct {v1, v3, v4, v2}, Lud/f;-><init>(Lod/a;LAd/n;Lqd/f;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p0, v0}, Lud/f;->e(Lud/D;Lod/g;)Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    check-cast v2, Lud/f$a;

    .line 60
    .line 61
    new-instance v3, Lud/e;

    .line 62
    .line 63
    iget-object v4, v2, Lud/f$a;->c:Lud/m;

    .line 64
    .line 65
    invoke-virtual {v4}, Lud/m;->b()LL4/h;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    iget-object v5, v2, Lud/f$a;->a:Lud/D;

    .line 70
    .line 71
    iget-object v2, v2, Lud/f$a;->b:Ljava/lang/reflect/Field;

    .line 72
    .line 73
    invoke-direct {v3, v5, v2, v4}, Lud/e;-><init>(Lud/D;Ljava/lang/reflect/Field;LL4/h;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    move-object v0, v1

    .line 81
    :goto_1
    iput-object v0, p0, Lud/a;->y:Ljava/util/List;

    .line 82
    .line 83
    check-cast v0, Ljava/util/List;

    .line 84
    .line 85
    return-object v0

    .line 86
    :cond_3
    check-cast v0, Ljava/util/List;

    .line 87
    .line 88
    return-object v0
.end method

.method public final j1()Lud/j;
    .locals 8

    .line 1
    iget-object v0, p0, Lud/a;->x:Lud/j;

    .line 2
    .line 3
    if-nez v0, :cond_8

    .line 4
    .line 5
    iget-object v0, p0, Lud/a;->b:Lod/g;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lud/j;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    goto/16 :goto_4

    .line 15
    .line 16
    :cond_0
    new-instance v1, Lud/i;

    .line 17
    .line 18
    iget-object v2, p0, Lud/a;->f:Lod/a;

    .line 19
    .line 20
    iget-object v3, p0, Lud/a;->h:Lqd/f;

    .line 21
    .line 22
    invoke-direct {v1, v2, v3}, Lud/i;-><init>(Lod/a;Lqd/f;)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iget-object v3, p0, Lud/a;->j:Ljava/lang/Class;

    .line 31
    .line 32
    iget-object v0, v0, Lod/g;->b:Ljava/lang/Class;

    .line 33
    .line 34
    invoke-virtual {v1, p0, v0, v2, v3}, Lud/i;->e(Lud/D;Ljava/lang/Class;Ljava/util/LinkedHashMap;Ljava/lang/Class;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lud/a;->e:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    const/4 v4, 0x0

    .line 48
    iget-object v5, v1, Lud/i;->d:Lqd/f;

    .line 49
    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Lod/g;

    .line 57
    .line 58
    if-nez v5, :cond_1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    iget-object v6, v3, Lod/g;->b:Ljava/lang/Class;

    .line 62
    .line 63
    check-cast v5, Lqd/g;

    .line 64
    .line 65
    iget-object v5, v5, Lqd/g;->d:Lud/C;

    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    :goto_1
    new-instance v5, Lud/D$a;

    .line 71
    .line 72
    invoke-virtual {v3}, Lod/g;->k1()LAd/m;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    iget-object v7, p0, Lud/a;->g:LAd/n;

    .line 77
    .line 78
    invoke-direct {v5, v7, v6}, Lud/D$a;-><init>(LAd/n;LAd/m;)V

    .line 79
    .line 80
    .line 81
    iget-object v3, v3, Lod/g;->b:Ljava/lang/Class;

    .line 82
    .line 83
    invoke-virtual {v1, v5, v3, v2, v4}, Lud/i;->e(Lud/D;Ljava/lang/Class;Ljava/util/LinkedHashMap;Ljava/lang/Class;)V

    .line 84
    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    if-eqz v5, :cond_3

    .line 88
    .line 89
    check-cast v5, Lqd/g;

    .line 90
    .line 91
    iget-object v0, v5, Lqd/g;->d:Lud/C;

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    :cond_3
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_4

    .line 101
    .line 102
    new-instance v0, Lud/j;

    .line 103
    .line 104
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 105
    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 109
    .line 110
    invoke-interface {v2}, Ljava/util/Map;->size()I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    invoke-direct {v0, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    :cond_5
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_7

    .line 130
    .line 131
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    check-cast v2, Ljava/util/Map$Entry;

    .line 136
    .line 137
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Lud/i$a;

    .line 142
    .line 143
    iget-object v5, v3, Lud/i$a;->b:Ljava/lang/reflect/Method;

    .line 144
    .line 145
    if-nez v5, :cond_6

    .line 146
    .line 147
    move-object v6, v4

    .line 148
    goto :goto_3

    .line 149
    :cond_6
    new-instance v6, Lud/h;

    .line 150
    .line 151
    iget-object v7, v3, Lud/i$a;->a:Lud/D;

    .line 152
    .line 153
    iget-object v3, v3, Lud/i$a;->c:Lud/m;

    .line 154
    .line 155
    invoke-virtual {v3}, Lud/m;->b()LL4/h;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    invoke-direct {v6, v7, v5, v3, v4}, Lud/h;-><init>(Lud/D;Ljava/lang/reflect/Method;LL4/h;[LL4/h;)V

    .line 160
    .line 161
    .line 162
    :goto_3
    if-eqz v6, :cond_5

    .line 163
    .line 164
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-interface {v0, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_7
    new-instance v1, Lud/j;

    .line 173
    .line 174
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 175
    .line 176
    .line 177
    iput-object v0, v1, Lud/j;->a:Ljava/util/LinkedHashMap;

    .line 178
    .line 179
    move-object v0, v1

    .line 180
    :goto_4
    iput-object v0, p0, Lud/a;->x:Lud/j;

    .line 181
    .line 182
    :cond_8
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "[AnnotedClass "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lud/a;->c:Ljava/lang/Class;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string p0, "]"

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
