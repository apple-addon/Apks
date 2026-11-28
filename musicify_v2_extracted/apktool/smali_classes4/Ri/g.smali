.class public final LRi/g;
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
    iput p2, p0, LRi/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRi/g;->b:Ljava/lang/Object;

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
    .locals 5

    .line 1
    iget v0, p0, LRi/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRi/g;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lsj/j$c;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance v0, Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lsj/j$c;->d:Lsj/j;

    .line 19
    .line 20
    iget-object v1, p0, Lsj/j;->H:Lsj/j$b;

    .line 21
    .line 22
    invoke-virtual {v1}, Luj/f;->l()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/util/Collection;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_3

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Luj/z;

    .line 43
    .line 44
    invoke-virtual {v2}, Luj/z;->l()Lnj/l;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const/4 v3, 0x3

    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-static {v2, v4, v3}, Lnj/o$a;->a(Lnj/o;Lnj/d;I)Ljava/util/Collection;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_0

    .line 63
    .line 64
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, LEi/k;

    .line 69
    .line 70
    instance-of v4, v3, LEi/a0;

    .line 71
    .line 72
    if-nez v4, :cond_2

    .line 73
    .line 74
    instance-of v4, v3, LEi/U;

    .line 75
    .line 76
    if-eqz v4, :cond_1

    .line 77
    .line 78
    :cond_2
    check-cast v3, LEi/b;

    .line 79
    .line 80
    invoke-interface {v3}, LEi/k;->getName()Ldj/f;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    iget-object v1, p0, Lsj/j;->e:LYi/b;

    .line 89
    .line 90
    iget-object v2, v1, LYi/b;->Q:Ljava/util/List;

    .line 91
    .line 92
    const-string v3, "getFunctionList(...)"

    .line 93
    .line 94
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    check-cast v2, Ljava/lang/Iterable;

    .line 98
    .line 99
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    iget-object v4, p0, Lsj/j;->x:Lqj/n;

    .line 108
    .line 109
    if-eqz v3, :cond_4

    .line 110
    .line 111
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    check-cast v3, LYi/h;

    .line 116
    .line 117
    iget-object v4, v4, Lqj/n;->b:Laj/c;

    .line 118
    .line 119
    iget v3, v3, LYi/h;->f:I

    .line 120
    .line 121
    invoke-static {v4, v3}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_4
    iget-object p0, v1, LYi/b;->T:Ljava/util/List;

    .line 130
    .line 131
    const-string v1, "getPropertyList(...)"

    .line 132
    .line 133
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    check-cast p0, Ljava/lang/Iterable;

    .line 137
    .line 138
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_5

    .line 147
    .line 148
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    check-cast v1, LYi/m;

    .line 153
    .line 154
    iget-object v2, v4, Lqj/n;->b:Laj/c;

    .line 155
    .line 156
    iget v1, v1, LYi/m;->f:I

    .line 157
    .line 158
    invoke-static {v2, v1}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_5
    invoke-static {v0, v0}, Lbi/L;->u(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    return-object p0

    .line 171
    :pswitch_0
    iget-object p0, p0, LRi/g;->b:Ljava/lang/Object;

    .line 172
    .line 173
    check-cast p0, LRi/i;

    .line 174
    .line 175
    invoke-virtual {p0}, LRi/i;->c()Ldj/c;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    iget-object v1, p0, LRi/i;->b:LUi/a;

    .line 180
    .line 181
    if-nez v0, :cond_6

    .line 182
    .line 183
    sget-object p0, Lwj/k;->NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION:Lwj/k;

    .line 184
    .line 185
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    filled-new-array {v0}, [Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-static {p0, v0}, Lwj/l;->c(Lwj/k;[Ljava/lang/String;)Lwj/i;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    goto :goto_3

    .line 198
    :cond_6
    iget-object p0, p0, LRi/i;->a:LQi/i;

    .line 199
    .line 200
    iget-object v2, p0, LQi/i;->a:LQi/c;

    .line 201
    .line 202
    iget-object v2, v2, LQi/c;->o:LHi/N;

    .line 203
    .line 204
    iget-object v2, v2, LHi/N;->d:LBi/m;

    .line 205
    .line 206
    invoke-static {v0, v2}, LDi/d;->b(Ldj/c;LBi/m;)LEi/e;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    if-nez v2, :cond_7

    .line 211
    .line 212
    invoke-interface {v1}, LUi/a;->p()LKi/t;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    iget-object p0, p0, LQi/i;->a:LQi/c;

    .line 217
    .line 218
    iget-object v2, p0, LQi/c;->k:Lsa/d;

    .line 219
    .line 220
    invoke-virtual {v2, v1}, Lsa/d;->d(LUi/g;)LEi/e;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    if-nez v2, :cond_7

    .line 225
    .line 226
    new-instance v1, Ldj/b;

    .line 227
    .line 228
    invoke-virtual {v0}, Ldj/c;->b()Ldj/c;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    iget-object v0, v0, Ldj/c;->a:Ldj/d;

    .line 233
    .line 234
    invoke-virtual {v0}, Ldj/d;->f()Ldj/f;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-direct {v1, v2, v0}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 239
    .line 240
    .line 241
    iget-object v0, p0, LQi/c;->d:LWi/m;

    .line 242
    .line 243
    invoke-virtual {v0}, LWi/m;->c()Lqj/l;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    iget-object v0, v0, Lqj/l;->l:LEi/H;

    .line 248
    .line 249
    iget-object p0, p0, LQi/c;->o:LHi/N;

    .line 250
    .line 251
    invoke-static {p0, v1, v0}, LEi/u;->c(LEi/D;Ldj/b;LEi/H;)LEi/e;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    :cond_7
    invoke-interface {v2}, LEi/e;->m()Luj/H;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    :goto_3
    return-object p0

    .line 260
    nop

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
