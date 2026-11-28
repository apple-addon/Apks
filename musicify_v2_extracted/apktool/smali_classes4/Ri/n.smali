.class public final LRi/n;
.super LHi/p;
.source "MusicApp"

# interfaces
.implements LPi/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRi/n$a;
    }
.end annotation


# static fields
.field public static final Y:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final H:LEi/q0;

.field public final L:Z

.field public final M:LRi/n$a;

.field public final Q:LRi/v;

.field public final T:LEi/Z;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LEi/Z<",
            "LRi/v;",
            ">;"
        }
    .end annotation
.end field

.field public final U:Lnj/h;

.field public final V:LRi/T;

.field public final W:LQi/f;

.field public final X:Ltj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ltj/i<",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;>;"
        }
    .end annotation
.end field

.field public final g:LQi/i;

.field public final h:LUi/g;

.field public final j:LEi/e;

.field public final k:LQi/i;

.field public final l:Lai/t;

.field public final x:LEi/f;

.field public final y:LEi/B;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const-string v5, "notifyAll"

    .line 2
    .line 3
    const-string v6, "toString"

    .line 4
    .line 5
    const-string v0, "equals"

    .line 6
    .line 7
    const-string v1, "hashCode"

    .line 8
    .line 9
    const-string v2, "getClass"

    .line 10
    .line 11
    const-string v3, "wait"

    .line 12
    .line 13
    const-string v4, "notify"

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, LRi/n;->Y:Ljava/util/Set;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(LQi/i;LEi/k;LUi/g;LEi/e;)V
    .locals 6

    .line 1
    const-string v0, "outerContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "containingDeclaration"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "jClass"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p1, LQi/i;->a:LQi/c;

    .line 17
    .line 18
    iget-object v1, v0, LQi/c;->a:Ltj/c;

    .line 19
    .line 20
    invoke-interface {p3}, LUi/s;->getName()Ldj/f;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v0, v0, LQi/c;->j:LJi/k;

    .line 25
    .line 26
    invoke-virtual {v0, p3}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-direct {p0, v1, p2, v2, v0}, LHi/p;-><init>(Ltj/c;LEi/k;Ldj/f;LEi/b0;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LRi/n;->g:LQi/i;

    .line 34
    .line 35
    iput-object p3, p0, LRi/n;->h:LUi/g;

    .line 36
    .line 37
    iput-object p4, p0, LRi/n;->j:LEi/e;

    .line 38
    .line 39
    const/4 p2, 0x4

    .line 40
    invoke-static {p1, p0, p3, p2}, LD1/c;->e(LQi/i;LEi/g;LUi/g;I)LQi/i;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, p0, LRi/n;->k:LQi/i;

    .line 45
    .line 46
    iget-object p1, v1, LQi/i;->a:LQi/c;

    .line 47
    .line 48
    iget-object p2, p1, LQi/c;->g:LOi/j$a;

    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    new-instance p2, LRi/j;

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    invoke-direct {p2, p0, v0}, LRi/j;-><init>(Ljava/lang/Object;I)V

    .line 57
    .line 58
    .line 59
    invoke-static {p2}, Lai/l;->b(Loi/a;)Lai/t;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    iput-object p2, p0, LRi/n;->l:Lai/t;

    .line 64
    .line 65
    invoke-interface {p3}, LUi/g;->j()Z

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-eqz p2, :cond_0

    .line 70
    .line 71
    sget-object p2, LEi/f;->ANNOTATION_CLASS:LEi/f;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-interface {p3}, LUi/g;->D()Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    if-eqz p2, :cond_1

    .line 79
    .line 80
    sget-object p2, LEi/f;->INTERFACE:LEi/f;

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    invoke-interface {p3}, LUi/g;->o()Z

    .line 84
    .line 85
    .line 86
    move-result p2

    .line 87
    if-eqz p2, :cond_2

    .line 88
    .line 89
    sget-object p2, LEi/f;->ENUM_CLASS:LEi/f;

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_2
    sget-object p2, LEi/f;->CLASS:LEi/f;

    .line 93
    .line 94
    :goto_0
    iput-object p2, p0, LRi/n;->x:LEi/f;

    .line 95
    .line 96
    invoke-interface {p3}, LUi/g;->j()Z

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    const/4 v0, 0x0

    .line 101
    const/4 v2, 0x1

    .line 102
    if-nez p2, :cond_9

    .line 103
    .line 104
    invoke-interface {p3}, LUi/g;->o()Z

    .line 105
    .line 106
    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_3

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_3
    sget-object p2, LEi/B;->Companion:LEi/B$a;

    .line 112
    .line 113
    invoke-interface {p3}, LUi/g;->r()Z

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    invoke-interface {p3}, LUi/g;->r()Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-nez v4, :cond_5

    .line 122
    .line 123
    invoke-interface {p3}, LUi/r;->isAbstract()Z

    .line 124
    .line 125
    .line 126
    move-result v4

    .line 127
    if-nez v4, :cond_5

    .line 128
    .line 129
    invoke-interface {p3}, LUi/g;->D()Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    if-eqz v4, :cond_4

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_4
    move v4, v0

    .line 137
    goto :goto_2

    .line 138
    :cond_5
    :goto_1
    move v4, v2

    .line 139
    :goto_2
    invoke-interface {p3}, LUi/r;->isFinal()Z

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    if-eqz v3, :cond_6

    .line 147
    .line 148
    sget-object p2, LEi/B;->SEALED:LEi/B;

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_6
    if-eqz v4, :cond_7

    .line 152
    .line 153
    sget-object p2, LEi/B;->ABSTRACT:LEi/B;

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_7
    if-nez v5, :cond_8

    .line 157
    .line 158
    sget-object p2, LEi/B;->OPEN:LEi/B;

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_8
    sget-object p2, LEi/B;->FINAL:LEi/B;

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_9
    :goto_3
    sget-object p2, LEi/B;->FINAL:LEi/B;

    .line 165
    .line 166
    :goto_4
    iput-object p2, p0, LRi/n;->y:LEi/B;

    .line 167
    .line 168
    invoke-interface {p3}, LUi/r;->getVisibility()LEi/q0;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    iput-object p2, p0, LRi/n;->H:LEi/q0;

    .line 173
    .line 174
    invoke-interface {p3}, LUi/g;->k()LKi/t;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    if-eqz p2, :cond_a

    .line 179
    .line 180
    invoke-interface {p3}, LUi/r;->G()Z

    .line 181
    .line 182
    .line 183
    move-result p2

    .line 184
    if-nez p2, :cond_a

    .line 185
    .line 186
    move p2, v2

    .line 187
    goto :goto_5

    .line 188
    :cond_a
    move p2, v0

    .line 189
    :goto_5
    iput-boolean p2, p0, LRi/n;->L:Z

    .line 190
    .line 191
    new-instance p2, LRi/n$a;

    .line 192
    .line 193
    invoke-direct {p2, p0}, LRi/n$a;-><init>(LRi/n;)V

    .line 194
    .line 195
    .line 196
    iput-object p2, p0, LRi/n;->M:LRi/n$a;

    .line 197
    .line 198
    move p2, v0

    .line 199
    new-instance v0, LRi/v;

    .line 200
    .line 201
    if-eqz p4, :cond_b

    .line 202
    .line 203
    move v4, v2

    .line 204
    goto :goto_6

    .line 205
    :cond_b
    move v4, p2

    .line 206
    :goto_6
    const/4 v5, 0x0

    .line 207
    move-object v2, p0

    .line 208
    move-object v3, p3

    .line 209
    invoke-direct/range {v0 .. v5}, LRi/v;-><init>(LQi/i;LEi/e;LUi/g;ZLRi/v;)V

    .line 210
    .line 211
    .line 212
    iput-object v0, v2, LRi/n;->Q:LRi/v;

    .line 213
    .line 214
    sget-object p0, LEi/Z;->e:LEi/Z$a;

    .line 215
    .line 216
    iget-object p2, p1, LQi/c;->a:Ltj/c;

    .line 217
    .line 218
    iget-object p1, p1, LQi/c;->u:Lvj/o;

    .line 219
    .line 220
    iget-object p1, p1, Lvj/o;->c:Lvj/g$a;

    .line 221
    .line 222
    new-instance p3, LRi/k;

    .line 223
    .line 224
    const/4 p4, 0x0

    .line 225
    invoke-direct {p3, v2, p4}, LRi/k;-><init>(Ljava/lang/Object;I)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    const-string p0, "storageManager"

    .line 232
    .line 233
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    const-string p0, "kotlinTypeRefinerForOwnerModule"

    .line 237
    .line 238
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    new-instance p0, LEi/Z;

    .line 242
    .line 243
    invoke-direct {p0, v2, p2, p3, p1}, LEi/Z;-><init>(LHi/d;Ltj/c;Loi/l;Lvj/g;)V

    .line 244
    .line 245
    .line 246
    iput-object p0, v2, LRi/n;->T:LEi/Z;

    .line 247
    .line 248
    new-instance p0, Lnj/h;

    .line 249
    .line 250
    invoke-direct {p0, v0}, Lnj/h;-><init>(Lnj/l;)V

    .line 251
    .line 252
    .line 253
    iput-object p0, v2, LRi/n;->U:Lnj/h;

    .line 254
    .line 255
    new-instance p0, LRi/T;

    .line 256
    .line 257
    invoke-direct {p0, v1, v3, v2}, LRi/T;-><init>(LQi/i;LUi/g;LRi/n;)V

    .line 258
    .line 259
    .line 260
    iput-object p0, v2, LRi/n;->V:LRi/T;

    .line 261
    .line 262
    invoke-static {v1, v3}, LD1/v;->i(LQi/i;LUi/d;)LQi/f;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    iput-object p0, v2, LRi/n;->W:LQi/f;

    .line 267
    .line 268
    new-instance p0, LRi/l;

    .line 269
    .line 270
    const/4 p1, 0x0

    .line 271
    invoke-direct {p0, v2, p1}, LRi/l;-><init>(Ljava/lang/Object;I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    new-instance p1, Ltj/c$h;

    .line 278
    .line 279
    invoke-direct {p1, p2, p0}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 280
    .line 281
    .line 282
    iput-object p1, v2, LRi/n;->X:Ltj/i;

    .line 283
    .line 284
    return-void
.end method


# virtual methods
.method public final A()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LRi/n;->L:Z

    .line 2
    .line 3
    return p0
.end method

.method public final F()LEi/d;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final G0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final S()Lnj/l;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n;->U:Lnj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final T()LEi/l0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LEi/l0<",
            "Luj/H;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final U()LRi/v;
    .locals 0

    .line 1
    invoke-super {p0}, LHi/d;->W()Lnj/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LRi/v;

    .line 6
    .line 7
    return-object p0
.end method

.method public final W()Lnj/l;
    .locals 0

    .line 1
    invoke-super {p0}, LHi/d;->W()Lnj/l;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LRi/v;

    .line 6
    .line 7
    return-object p0
.end method

.method public final X()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final Z()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final c0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final f()Ljava/util/Collection;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n;->Q:LRi/v;

    .line 2
    .line 3
    iget-object p0, p0, LRi/v;->q:Ltj/i;

    .line 4
    .line 5
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/util/List;

    .line 10
    .line 11
    check-cast p0, Ljava/util/Collection;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getAnnotations()LFi/g;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n;->W:LQi/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKind()LEi/f;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n;->x:LEi/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getVisibility()LEi/r;
    .locals 2

    .line 1
    sget-object v0, LEi/q;->a:LEi/q$d;

    .line 2
    .line 3
    iget-object v1, p0, LRi/n;->H:LEi/q0;

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LRi/n;->h:LUi/g;

    .line 12
    .line 13
    invoke-interface {p0}, LUi/g;->k()LKi/t;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    sget-object p0, LNi/s;->a:LNi/s$a;

    .line 20
    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_0
    invoke-static {v1}, LNi/L;->a(LEi/q0;)LEi/r;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public final h0()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final i()Luj/Y;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n;->M:LRi/n$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isInline()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j0()Lnj/l;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n;->V:LRi/T;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k0()LEi/e;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final n()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LEi/g0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LRi/n;->X:Ltj/i;

    .line 2
    .line 3
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final p()LEi/B;
    .locals 0

    .line 1
    iget-object p0, p0, LRi/n;->y:LEi/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final t(Lvj/g;)Lnj/l;
    .locals 1

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRi/n;->T:LEi/Z;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LEi/Z;->a(Lvj/g;)Lnj/l;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LRi/v;

    .line 13
    .line 14
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Lazy Java class "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0}, Lkj/d;->h(LEi/k;)Ldj/d;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final z()Ljava/util/Collection;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LEi/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRi/n;->y:LEi/B;

    .line 2
    .line 3
    sget-object v1, LEi/B;->SEALED:LEi/B;

    .line 4
    .line 5
    if-ne v0, v1, :cond_3

    .line 6
    .line 7
    sget-object v0, Luj/l0;->COMMON:Luj/l0;

    .line 8
    .line 9
    const/4 v1, 0x7

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-static {v0, v2, v3, v1}, Lcom/apple/android/music/library3/X0;->h(Luj/l0;ZLRi/V;I)LSi/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LRi/n;->h:LUi/g;

    .line 17
    .line 18
    invoke-interface {v1}, LUi/g;->w()LFj/i;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    new-instance v2, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-interface {v1}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_2

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, LUi/j;

    .line 42
    .line 43
    iget-object v5, p0, LRi/n;->k:LQi/i;

    .line 44
    .line 45
    iget-object v5, v5, LQi/i;->d:LSi/d;

    .line 46
    .line 47
    invoke-virtual {v5, v4, v0}, LSi/d;->d(LUi/w;LSi/a;)Luj/z;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4}, Luj/z;->n0()Luj/Y;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v4}, Luj/Y;->d()LEi/h;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    instance-of v5, v4, LEi/e;

    .line 60
    .line 61
    if-eqz v5, :cond_1

    .line 62
    .line 63
    check-cast v4, LEi/e;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move-object v4, v3

    .line 67
    :goto_1
    if-eqz v4, :cond_0

    .line 68
    .line 69
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    new-instance p0, LRi/n$b;

    .line 74
    .line 75
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-static {v2, p0}, Lbi/v;->E0(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Ljava/util/Collection;

    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_3
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 86
    .line 87
    return-object p0
.end method
