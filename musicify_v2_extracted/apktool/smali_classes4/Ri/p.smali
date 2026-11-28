.class public final LRi/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final a:LRi/v;

.field public final b:LQi/i;


# direct methods
.method public constructor <init>(LQi/i;LRi/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRi/p;->a:LRi/v;

    .line 5
    .line 6
    iput-object p1, p0, LRi/p;->b:LQi/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v2, p1

    .line 2
    check-cast v2, Ldj/f;

    .line 3
    .line 4
    const-string p1, "name"

    .line 5
    .line 6
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, LRi/p;->a:LRi/v;

    .line 10
    .line 11
    iget-object v0, p1, LRi/v;->r:Ltj/i;

    .line 12
    .line 13
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/util/Set;

    .line 18
    .line 19
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x0

    .line 24
    iget-object v3, p1, LRi/v;->n:LEi/e;

    .line 25
    .line 26
    iget-object p0, p0, LRi/p;->b:LQi/i;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object p1, p0, LQi/i;->a:LQi/c;

    .line 31
    .line 32
    invoke-static {v3}, Lkj/d;->f(LEi/h;)Ldj/b;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v2}, Ldj/b;->d(Ldj/f;)Ldj/b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object p1, p1, LQi/c;->b:LJi/d;

    .line 44
    .line 45
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    iget-object v2, v0, Ldj/b;->b:Ldj/c;

    .line 49
    .line 50
    iget-object v2, v2, Ldj/c;->a:Ldj/d;

    .line 51
    .line 52
    iget-object v2, v2, Ldj/d;->a:Ljava/lang/String;

    .line 53
    .line 54
    const/16 v4, 0x2e

    .line 55
    .line 56
    const/16 v5, 0x24

    .line 57
    .line 58
    invoke-static {v2, v4, v5}, LGj/w;->C(Ljava/lang/String;CC)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iget-object v0, v0, Ldj/b;->a:Ldj/c;

    .line 63
    .line 64
    iget-object v5, v0, Ldj/c;->a:Ldj/d;

    .line 65
    .line 66
    invoke-virtual {v5}, Ldj/d;->c()Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-eqz v5, :cond_0

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    iget-object v0, v0, Ldj/c;->a:Ldj/d;

    .line 79
    .line 80
    iget-object v0, v0, Ldj/d;->a:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    :goto_0
    iget-object p1, p1, LJi/d;->a:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast p1, Ljava/lang/ClassLoader;

    .line 98
    .line 99
    invoke-static {p1, v2}, LJi/e;->i(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_1

    .line 104
    .line 105
    new-instance v0, LKi/t;

    .line 106
    .line 107
    invoke-direct {v0, p1}, LKi/t;-><init>(Ljava/lang/Class;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    move-object v0, v1

    .line 112
    :goto_1
    if-eqz v0, :cond_5

    .line 113
    .line 114
    new-instance p1, LRi/n;

    .line 115
    .line 116
    invoke-direct {p1, p0, v3, v0, v1}, LRi/n;-><init>(LQi/i;LEi/k;LUi/g;LEi/e;)V

    .line 117
    .line 118
    .line 119
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 120
    .line 121
    iget-object p0, p0, LQi/c;->s:LNi/p;

    .line 122
    .line 123
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    return-object p1

    .line 127
    :cond_2
    iget-object v0, p1, LRi/v;->s:Ltj/i;

    .line 128
    .line 129
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Ljava/util/Set;

    .line 134
    .line 135
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_4

    .line 140
    .line 141
    invoke-static {}, LBd/c;->i()Lci/b;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iget-object v0, p0, LQi/i;->a:LQi/c;

    .line 146
    .line 147
    iget-object v0, v0, LQi/c;->x:Llj/d;

    .line 148
    .line 149
    invoke-interface {v0, v3, v2, p1, p0}, Llj/d;->d(LEi/e;Ldj/f;Lci/b;LQi/i;)V

    .line 150
    .line 151
    .line 152
    invoke-static {p1}, LBd/c;->d(Lci/b;)Lci/b;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-virtual {p0}, Lbi/g;->d()I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-eqz p1, :cond_5

    .line 161
    .line 162
    const/4 v0, 0x1

    .line 163
    if-ne p1, v0, :cond_3

    .line 164
    .line 165
    invoke-static {p0}, Lbi/v;->z0(Ljava/util/List;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    check-cast p0, LEi/e;

    .line 170
    .line 171
    return-object p0

    .line 172
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 173
    .line 174
    new-instance v0, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    const-string v1, "Multiple classes with same name are generated: "

    .line 177
    .line 178
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    throw p1

    .line 196
    :cond_4
    iget-object v0, p1, LRi/v;->t:Ltj/i;

    .line 197
    .line 198
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    check-cast v0, Ljava/util/Map;

    .line 203
    .line 204
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, LUi/n;

    .line 209
    .line 210
    if-eqz v0, :cond_5

    .line 211
    .line 212
    iget-object v1, p0, LQi/i;->a:LQi/c;

    .line 213
    .line 214
    iget-object v1, v1, LQi/c;->a:Ltj/c;

    .line 215
    .line 216
    new-instance v3, LHi/b;

    .line 217
    .line 218
    const/4 v4, 0x1

    .line 219
    invoke-direct {v3, p1, v4}, LHi/b;-><init>(Ljava/lang/Object;I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    move-object v4, v3

    .line 226
    new-instance v3, Ltj/c$h;

    .line 227
    .line 228
    invoke-direct {v3, v1, v4}, Ltj/c$f;-><init>(Ltj/c;Loi/a;)V

    .line 229
    .line 230
    .line 231
    iget-object v1, p0, LQi/i;->a:LQi/c;

    .line 232
    .line 233
    move-object v4, v0

    .line 234
    iget-object v0, v1, LQi/c;->a:Ltj/c;

    .line 235
    .line 236
    invoke-static {p0, v4}, LD1/v;->i(LQi/i;LUi/d;)LQi/f;

    .line 237
    .line 238
    .line 239
    move-result-object p0

    .line 240
    iget-object v1, v1, LQi/c;->j:LJi/k;

    .line 241
    .line 242
    invoke-virtual {v1, v4}, LJi/k;->a(LUi/l;)LJi/k$a;

    .line 243
    .line 244
    .line 245
    move-result-object v5

    .line 246
    iget-object v1, p1, LRi/v;->n:LEi/e;

    .line 247
    .line 248
    move-object v4, p0

    .line 249
    invoke-static/range {v0 .. v5}, LHi/z;->U(Ltj/c;LEi/e;Ldj/f;Ltj/i;LFi/g;LEi/b0;)LHi/z;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    return-object p0

    .line 254
    :cond_5
    return-object v1
.end method
