.class public final LCi/b$a;
.super Luj/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LCi/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic c:LCi/b;


# direct methods
.method public constructor <init>(LCi/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LCi/b$a;->c:LCi/b;

    .line 2
    .line 3
    iget-object p1, p1, LCi/b;->e:Ltj/c;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Luj/b;-><init>(Ltj/c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d()LEi/h;
    .locals 0

    .line 1
    iget-object p0, p0, LCi/b$a;->c:LCi/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final g()Ljava/util/Collection;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Luj/z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LCi/b$a;->c:LCi/b;

    .line 2
    .line 3
    iget-object v0, p0, LCi/b;->g:LCi/f;

    .line 4
    .line 5
    sget-object v1, LCi/f$a;->c:LCi/f$a;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    sget-object v0, LCi/b;->x:Ldj/b;

    .line 14
    .line 15
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v2, LCi/f$b;->c:LCi/f$b;

    .line 21
    .line 22
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    iget v3, p0, LCi/b;->h:I

    .line 27
    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    sget-object v0, LCi/b;->y:Ldj/b;

    .line 31
    .line 32
    new-instance v2, Ldj/b;

    .line 33
    .line 34
    sget-object v4, LBi/s;->l:Ldj/c;

    .line 35
    .line 36
    invoke-virtual {v1, v3}, LCi/f;->a(I)Ldj/f;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v2, v4, v1}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 41
    .line 42
    .line 43
    filled-new-array {v0, v2}, [Ldj/b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    sget-object v1, LCi/f$d;->c:LCi/f$d;

    .line 53
    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    sget-object v0, LCi/b;->x:Ldj/b;

    .line 61
    .line 62
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    goto :goto_0

    .line 67
    :cond_2
    sget-object v2, LCi/f$c;->c:LCi/f$c;

    .line 68
    .line 69
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    sget-object v0, LCi/b;->y:Ldj/b;

    .line 76
    .line 77
    new-instance v2, Ldj/b;

    .line 78
    .line 79
    sget-object v4, LBi/s;->f:Ldj/c;

    .line 80
    .line 81
    invoke-virtual {v1, v3}, LCi/f;->a(I)Ldj/f;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-direct {v2, v4, v1}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 86
    .line 87
    .line 88
    filled-new-array {v0, v2}, [Ldj/b;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    :goto_0
    iget-object v1, p0, LCi/b;->f:LBi/c;

    .line 97
    .line 98
    invoke-interface {v1}, LEi/I;->d()LEi/D;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    check-cast v0, Ljava/lang/Iterable;

    .line 103
    .line 104
    new-instance v2, Ljava/util/ArrayList;

    .line 105
    .line 106
    const/16 v3, 0xa

    .line 107
    .line 108
    invoke-static {v0, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-eqz v4, :cond_5

    .line 124
    .line 125
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    check-cast v4, Ldj/b;

    .line 130
    .line 131
    invoke-static {v1, v4}, LEi/u;->a(LEi/D;Ldj/b;)LEi/e;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    if-eqz v5, :cond_4

    .line 136
    .line 137
    invoke-interface {v5}, LEi/h;->i()Luj/Y;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    invoke-interface {v4}, Luj/Y;->getParameters()Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    iget-object v6, p0, LCi/b;->l:Ljava/util/List;

    .line 150
    .line 151
    invoke-static {v4, v6}, Lbi/v;->H0(ILjava/util/List;)Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    check-cast v4, Ljava/lang/Iterable;

    .line 156
    .line 157
    new-instance v6, Ljava/util/ArrayList;

    .line 158
    .line 159
    invoke-static {v4, v3}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 160
    .line 161
    .line 162
    move-result v7

    .line 163
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    if-eqz v7, :cond_3

    .line 175
    .line 176
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    check-cast v7, LEi/g0;

    .line 181
    .line 182
    new-instance v8, Luj/f0;

    .line 183
    .line 184
    invoke-interface {v7}, LEi/h;->m()Luj/H;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    invoke-direct {v8, v7}, Luj/f0;-><init>(Luj/z;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_3
    sget-object v4, Luj/W;->b:Luj/W$a;

    .line 196
    .line 197
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    sget-object v4, Luj/W;->c:Luj/W;

    .line 201
    .line 202
    invoke-static {v4, v5, v6}, Luj/C;->b(Luj/W;LEi/e;Ljava/util/List;)Luj/H;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 211
    .line 212
    new-instance v0, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    const-string v1, "Built-in class "

    .line 215
    .line 216
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v1, " not found"

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    throw p0

    .line 239
    :cond_5
    invoke-static {v2}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 240
    .line 241
    .line 242
    move-result-object p0

    .line 243
    check-cast p0, Ljava/util/Collection;

    .line 244
    .line 245
    return-object p0

    .line 246
    :cond_6
    sget p0, LEj/a;->a:I

    .line 247
    .line 248
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 249
    .line 250
    const-string v0, "should not be called"

    .line 251
    .line 252
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    throw p0
.end method

.method public final getParameters()Ljava/util/List;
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
    iget-object p0, p0, LCi/b$a;->c:LCi/b;

    .line 2
    .line 3
    iget-object p0, p0, LCi/b;->l:Ljava/util/List;

    .line 4
    .line 5
    return-object p0
.end method

.method public final k()LEi/e0;
    .locals 0

    .line 1
    sget-object p0, LEi/e0$a;->a:LEi/e0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()LEi/e;
    .locals 0

    .line 1
    iget-object p0, p0, LCi/b$a;->c:LCi/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LCi/b$a;->c:LCi/b;

    .line 2
    .line 3
    invoke-virtual {p0}, LCi/b;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
