.class public final LRi/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPi/g;


# static fields
.field public static final synthetic i:[Lvi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lvi/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LQi/i;

.field public final b:LUi/a;

.field public final c:Ltj/j;

.field public final d:Ltj/i;

.field public final e:LTi/a;

.field public final f:Ltj/i;

.field public final g:Z

.field public final h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lkotlin/jvm/internal/x;

    .line 2
    .line 3
    const-class v1, LRi/i;

    .line 4
    .line 5
    const-string v2, "fqName"

    .line 6
    .line 7
    const-string v3, "getFqName()Lorg/jetbrains/kotlin/name/FqName;"

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->g(Lkotlin/jvm/internal/w;)Lvi/n;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "type"

    .line 20
    .line 21
    const-string v5, "getType()Lorg/jetbrains/kotlin/types/SimpleType;"

    .line 22
    .line 23
    invoke-static {v1, v3, v5, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const-string v5, "allValueArguments"

    .line 28
    .line 29
    const-string v6, "getAllValueArguments()Ljava/util/Map;"

    .line 30
    .line 31
    invoke-static {v1, v5, v6, v4, v2}, LH4/a;->c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/n;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const/4 v2, 0x3

    .line 36
    new-array v2, v2, [Lvi/l;

    .line 37
    .line 38
    aput-object v0, v2, v4

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    aput-object v3, v2, v0

    .line 42
    .line 43
    const/4 v0, 0x2

    .line 44
    aput-object v1, v2, v0

    .line 45
    .line 46
    sput-object v2, LRi/i;->i:[Lvi/l;

    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(LQi/i;LUi/a;Z)V
    .locals 3

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "javaAnnotation"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LRi/i;->a:LQi/i;

    .line 15
    .line 16
    iput-object p2, p0, LRi/i;->b:LUi/a;

    .line 17
    .line 18
    iget-object p1, p1, LQi/i;->a:LQi/c;

    .line 19
    .line 20
    iget-object v0, p1, LQi/c;->a:Ltj/c;

    .line 21
    .line 22
    new-instance v1, LRi/f;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v1, p0, v2}, LRi/f;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    new-instance v2, Ltj/c$f;

    .line 32
    .line 33
    invoke-direct {v2, v0, v1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 34
    .line 35
    .line 36
    iput-object v2, p0, LRi/i;->c:Ltj/j;

    .line 37
    .line 38
    new-instance v1, LRi/g;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-direct {v1, p0, v2}, LRi/g;-><init>(Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    new-instance v2, Ltj/c$h;

    .line 48
    .line 49
    invoke-direct {v2, v0, v1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 50
    .line 51
    .line 52
    iput-object v2, p0, LRi/i;->d:Ltj/i;

    .line 53
    .line 54
    iget-object p1, p1, LQi/c;->j:LJi/k;

    .line 55
    .line 56
    invoke-virtual {p1, p2}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iput-object p1, p0, LRi/i;->e:LTi/a;

    .line 61
    .line 62
    new-instance p1, LRi/h;

    .line 63
    .line 64
    const/4 p2, 0x0

    .line 65
    invoke-direct {p1, p0, p2}, LRi/h;-><init>(Ljava/lang/Object;I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    new-instance p2, Ltj/c$h;

    .line 72
    .line 73
    invoke-direct {p2, v0, p1}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 74
    .line 75
    .line 76
    iput-object p2, p0, LRi/i;->f:Ltj/i;

    .line 77
    .line 78
    const/4 p1, 0x0

    .line 79
    iput-boolean p1, p0, LRi/i;->g:Z

    .line 80
    .line 81
    iput-boolean p3, p0, LRi/i;->h:Z

    .line 82
    .line 83
    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ldj/f;",
            "Lij/g<",
            "*>;>;"
        }
    .end annotation

    .line 1
    sget-object v0, LRi/i;->i:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LRi/i;->f:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/util/Map;

    .line 13
    .line 14
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LRi/i;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public final c()Ldj/c;
    .locals 2

    .line 1
    sget-object v0, LRi/i;->i:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    const-string v1, "<this>"

    .line 7
    .line 8
    iget-object p0, p0, LRi/i;->c:Ltj/j;

    .line 9
    .line 10
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "p"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ldj/c;

    .line 23
    .line 24
    return-object p0
.end method

.method public final d(LUi/b;)Lij/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LUi/b;",
            ")",
            "Lij/g<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LUi/o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object p0, Lij/h;->a:Lij/h;

    .line 7
    .line 8
    check-cast p1, LUi/o;

    .line 9
    .line 10
    invoke-interface {p1}, LUi/o;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, v1, p1}, Lij/h;->b(LHi/N;Ljava/lang/Object;)Lij/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    instance-of v0, p1, LUi/m;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    check-cast p1, LUi/m;

    .line 24
    .line 25
    invoke-interface {p1}, LUi/m;->c()Ldj/b;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-interface {p1}, LUi/m;->d()Ldj/f;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    new-instance v0, Lij/j;

    .line 34
    .line 35
    invoke-direct {v0, p0, p1}, Lij/j;-><init>(Ldj/b;Ldj/f;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    instance-of v0, p1, LUi/e;

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    iget-object v3, p0, LRi/i;->a:LQi/i;

    .line 43
    .line 44
    if-eqz v0, :cond_8

    .line 45
    .line 46
    check-cast p1, LUi/e;

    .line 47
    .line 48
    invoke-interface {p1}, LUi/b;->getName()Ldj/f;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    sget-object v0, LNi/B;->b:Ldj/f;

    .line 55
    .line 56
    :cond_2
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1}, LUi/e;->b()Ljava/util/ArrayList;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    sget-object v4, LRi/i;->i:[Lvi/l;

    .line 64
    .line 65
    const/4 v5, 0x1

    .line 66
    aget-object v4, v4, v5

    .line 67
    .line 68
    iget-object v5, p0, LRi/i;->d:Ltj/i;

    .line 69
    .line 70
    invoke-static {v5, v4}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    check-cast v4, Luj/H;

    .line 75
    .line 76
    invoke-static {v4}, Lg1/c;->l(Luj/z;)Z

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    if-eqz v4, :cond_3

    .line 81
    .line 82
    goto/16 :goto_2

    .line 83
    .line 84
    :cond_3
    invoke-static {p0}, Lkj/d;->d(LFi/b;)LEi/e;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-static {v0, v4}, LL0/a;->l(Ldj/f;LEi/e;)LEi/n0;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    invoke-interface {v0}, LEi/m0;->getType()Luj/z;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    if-nez v0, :cond_5

    .line 102
    .line 103
    :cond_4
    iget-object v0, v3, LQi/i;->a:LQi/c;

    .line 104
    .line 105
    iget-object v0, v0, LQi/c;->o:LHi/N;

    .line 106
    .line 107
    iget-object v0, v0, LHi/N;->d:LBi/m;

    .line 108
    .line 109
    sget-object v3, Luj/p0;->INVARIANT:Luj/p0;

    .line 110
    .line 111
    sget-object v4, Lwj/k;->UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT:Lwj/k;

    .line 112
    .line 113
    new-array v2, v2, [Ljava/lang/String;

    .line 114
    .line 115
    invoke-static {v4, v2}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v0, v3, v2}, LBi/m;->i(Luj/p0;Luj/o0;)Luj/H;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    :cond_5
    new-instance v2, Ljava/util/ArrayList;

    .line 124
    .line 125
    const/16 v3, 0xa

    .line 126
    .line 127
    invoke-static {p1, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 132
    .line 133
    .line 134
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_7

    .line 143
    .line 144
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    check-cast v3, LUi/b;

    .line 149
    .line 150
    invoke-virtual {p0, v3}, LRi/i;->d(LUi/b;)Lij/g;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    if-nez v3, :cond_6

    .line 155
    .line 156
    new-instance v3, Lij/v;

    .line 157
    .line 158
    invoke-direct {v3, v1}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    :cond_6
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_7
    new-instance p0, Lij/y;

    .line 166
    .line 167
    invoke-direct {p0, v2, v0}, Lij/y;-><init>(Ljava/util/List;Luj/z;)V

    .line 168
    .line 169
    .line 170
    return-object p0

    .line 171
    :cond_8
    instance-of p0, p1, LUi/c;

    .line 172
    .line 173
    if-eqz p0, :cond_9

    .line 174
    .line 175
    check-cast p1, LUi/c;

    .line 176
    .line 177
    invoke-interface {p1}, LUi/c;->getAnnotation()LKi/g;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    new-instance p1, Lij/a;

    .line 182
    .line 183
    new-instance v0, LRi/i;

    .line 184
    .line 185
    invoke-direct {v0, v3, p0, v2}, LRi/i;-><init>(LQi/i;LUi/a;Z)V

    .line 186
    .line 187
    .line 188
    invoke-direct {p1, v0}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    return-object p1

    .line 192
    :cond_9
    instance-of p0, p1, LUi/h;

    .line 193
    .line 194
    if-eqz p0, :cond_e

    .line 195
    .line 196
    check-cast p1, LUi/h;

    .line 197
    .line 198
    invoke-interface {p1}, LUi/h;->a()LKi/G;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    iget-object p1, v3, LQi/i;->d:LSi/d;

    .line 203
    .line 204
    sget-object v0, Luj/l0;->COMMON:Luj/l0;

    .line 205
    .line 206
    const/4 v3, 0x7

    .line 207
    invoke-static {v0, v2, v1, v3}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {p1, p0, v0}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    invoke-static {p0}, Lg1/c;->l(Luj/z;)Z

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    if-eqz p1, :cond_a

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_a
    move-object p1, p0

    .line 223
    move v0, v2

    .line 224
    :goto_1
    invoke-static {p1}, LBi/m;->z(Luj/z;)Z

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    if-eqz v3, :cond_b

    .line 229
    .line 230
    invoke-virtual {p1}, Luj/z;->y()Ljava/util/List;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    invoke-static {p1}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    check-cast p1, Luj/d0;

    .line 239
    .line 240
    invoke-interface {p1}, Luj/d0;->getType()Luj/z;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    add-int/lit8 v0, v0, 0x1

    .line 245
    .line 246
    goto :goto_1

    .line 247
    :cond_b
    invoke-virtual {p1}, Luj/z;->n0()Luj/Y;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    invoke-interface {p1}, Luj/Y;->d()LEi/h;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    instance-of v3, p1, LEi/e;

    .line 256
    .line 257
    if-eqz v3, :cond_d

    .line 258
    .line 259
    invoke-static {p1}, Lkj/d;->f(LEi/h;)Ldj/b;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    if-nez p1, :cond_c

    .line 264
    .line 265
    new-instance p1, Lij/t;

    .line 266
    .line 267
    new-instance v0, Lij/t$a$a;

    .line 268
    .line 269
    invoke-direct {v0, p0}, Lij/t$a$a;-><init>(Luj/z;)V

    .line 270
    .line 271
    .line 272
    invoke-direct {p1, v0}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    return-object p1

    .line 276
    :cond_c
    new-instance p0, Lij/t;

    .line 277
    .line 278
    invoke-direct {p0, p1, v0}, Lij/t;-><init>(Ldj/b;I)V

    .line 279
    .line 280
    .line 281
    return-object p0

    .line 282
    :cond_d
    instance-of p0, p1, LEi/g0;

    .line 283
    .line 284
    if-eqz p0, :cond_e

    .line 285
    .line 286
    new-instance p0, Lij/t;

    .line 287
    .line 288
    sget-object p1, LBi/s$a;->a:Ldj/d;

    .line 289
    .line 290
    invoke-virtual {p1}, Ldj/d;->g()Ldj/c;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    new-instance v0, Ldj/b;

    .line 295
    .line 296
    invoke-virtual {p1}, Ldj/c;->b()Ldj/c;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    iget-object p1, p1, Ldj/c;->a:Ldj/d;

    .line 301
    .line 302
    invoke-virtual {p1}, Ldj/d;->f()Ldj/f;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    invoke-direct {v0, v1, p1}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 307
    .line 308
    .line 309
    invoke-direct {p0, v0, v2}, Lij/t;-><init>(Ldj/b;I)V

    .line 310
    .line 311
    .line 312
    return-object p0

    .line 313
    :cond_e
    :goto_2
    return-object v1
.end method

.method public final getType()Luj/z;
    .locals 2

    .line 1
    sget-object v0, LRi/i;->i:[Lvi/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    iget-object p0, p0, LRi/i;->d:Ltj/i;

    .line 7
    .line 8
    invoke-static {p0, v0}, LD1/v;->f(Ltj/i;Lvi/l;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Luj/H;

    .line 13
    .line 14
    return-object p0
.end method

.method public final h()LEi/b0;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/i;->e:LTi/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lfj/n;->a:Lfj/q;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p0, v1}, Lfj/q;->x(LFi/b;LFi/d;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method
