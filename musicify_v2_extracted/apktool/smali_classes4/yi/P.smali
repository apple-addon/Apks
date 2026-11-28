.class public final Lyi/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lyi/U$a;


# direct methods
.method public constructor <init>(Lyi/U$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyi/P;->a:Lyi/U$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object p0, p0, Lyi/P;->a:Lyi/U$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lyi/U$a;->g:[Lvi/l;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aget-object v0, v0, v1

    .line 10
    .line 11
    iget-object v0, p0, Lyi/U$a;->c:Lyi/j0$a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, LJi/f;

    .line 18
    .line 19
    if-eqz v0, :cond_a

    .line 20
    .line 21
    sget-object v2, Lyi/E$a;->b:[Lvi/l;

    .line 22
    .line 23
    aget-object v1, v2, v1

    .line 24
    .line 25
    iget-object p0, p0, Lyi/E$a;->a:Lyi/j0$a;

    .line 26
    .line 27
    invoke-virtual {p0}, Lyi/j0$a;->invoke()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    const-string v1, "getValue(...)"

    .line 32
    .line 33
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    check-cast p0, LJi/j;

    .line 37
    .line 38
    iget-object p0, p0, LJi/j;->b:LJi/a;

    .line 39
    .line 40
    iget-object v1, p0, LJi/a;->c:Ljava/util/concurrent/ConcurrentHashMap;

    .line 41
    .line 42
    iget-object v2, v0, LJi/f;->a:Ljava/lang/Class;

    .line 43
    .line 44
    invoke-static {v2}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    if-nez v4, :cond_9

    .line 53
    .line 54
    invoke-static {v2}, LKi/f;->a(Ljava/lang/Class;)Ldj/b;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    iget-object v4, v0, LJi/f;->b:LXi/a;

    .line 59
    .line 60
    iget-object v5, v4, LXi/a;->a:LXi/a$a;

    .line 61
    .line 62
    sget-object v6, LXi/a$a;->MULTIFILE_CLASS:LXi/a$a;

    .line 63
    .line 64
    iget-object v7, p0, LJi/a;->a:LWi/m;

    .line 65
    .line 66
    if-ne v5, v6, :cond_4

    .line 67
    .line 68
    const/4 v8, 0x0

    .line 69
    if-ne v5, v6, :cond_0

    .line 70
    .line 71
    iget-object v4, v4, LXi/a;->c:[Ljava/lang/String;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    move-object v4, v8

    .line 75
    :goto_0
    if-eqz v4, :cond_1

    .line 76
    .line 77
    invoke-static {v4}, Lla/f0;->d([Ljava/lang/Object;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    :cond_1
    if-nez v8, :cond_2

    .line 82
    .line 83
    sget-object v8, Lbi/x;->a:Lbi/x;

    .line 84
    .line 85
    :cond_2
    check-cast v8, Ljava/lang/Iterable;

    .line 86
    .line 87
    new-instance v4, Ljava/util/ArrayList;

    .line 88
    .line 89
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 90
    .line 91
    .line 92
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    :cond_3
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    if-eqz v6, :cond_5

    .line 101
    .line 102
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    check-cast v6, Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {v6}, Llj/b;->c(Ljava/lang/String;)Llj/b;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    new-instance v8, Ldj/c;

    .line 113
    .line 114
    const/16 v9, 0x2e

    .line 115
    .line 116
    iget-object v6, v6, Llj/b;->a:Ljava/lang/String;

    .line 117
    .line 118
    const/16 v10, 0x2f

    .line 119
    .line 120
    invoke-virtual {v6, v10, v9}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    invoke-direct {v8, v6}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    new-instance v6, Ldj/b;

    .line 128
    .line 129
    invoke-virtual {v8}, Ldj/c;->b()Ldj/c;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    iget-object v8, v8, Ldj/c;->a:Ldj/d;

    .line 134
    .line 135
    invoke-virtual {v8}, Ldj/d;->f()Ldj/f;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    invoke-direct {v6, v9, v8}, Ldj/b;-><init>(Ldj/c;Ldj/f;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v7}, LWi/m;->c()Lqj/l;

    .line 143
    .line 144
    .line 145
    move-result-object v8

    .line 146
    iget-object v8, v8, Lqj/l;->c:Lqj/m;

    .line 147
    .line 148
    invoke-static {v8}, LBf/d;->d(Lqj/m;)Lcj/e;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    iget-object v9, p0, LJi/a;->b:LJi/g;

    .line 153
    .line 154
    invoke-static {v9, v6, v8}, LWi/t;->a(LWi/s;Ldj/b;Lcj/e;)LWi/u;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    if-eqz v6, :cond_3

    .line 159
    .line 160
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :cond_4
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    :cond_5
    new-instance p0, LHi/u;

    .line 169
    .line 170
    invoke-virtual {v7}, LWi/m;->c()Lqj/l;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    iget-object v5, v5, Lqj/l;->b:LEi/D;

    .line 175
    .line 176
    iget-object v2, v2, Ldj/b;->a:Ldj/c;

    .line 177
    .line 178
    invoke-direct {p0, v5, v2}, LHi/u;-><init>(LEi/D;Ldj/c;)V

    .line 179
    .line 180
    .line 181
    check-cast v4, Ljava/lang/Iterable;

    .line 182
    .line 183
    new-instance v5, Ljava/util/ArrayList;

    .line 184
    .line 185
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 186
    .line 187
    .line 188
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    :cond_6
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 193
    .line 194
    .line 195
    move-result v6

    .line 196
    if-eqz v6, :cond_7

    .line 197
    .line 198
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    check-cast v6, LWi/u;

    .line 203
    .line 204
    invoke-virtual {v7, p0, v6}, LWi/m;->a(LEi/I;LWi/u;)Lsj/t;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    if-eqz v6, :cond_6

    .line 209
    .line 210
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_7
    invoke-static {v5}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object p0

    .line 218
    new-instance v4, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    const-string v5, "package "

    .line 221
    .line 222
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    const-string v2, " ("

    .line 229
    .line 230
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const/16 v0, 0x29

    .line 237
    .line 238
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    check-cast p0, Ljava/lang/Iterable;

    .line 246
    .line 247
    invoke-static {v0, p0}, Lnj/b$a;->a(Ljava/lang/String;Ljava/lang/Iterable;)Lnj/l;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-virtual {v1, v3, p0}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    if-nez v0, :cond_8

    .line 256
    .line 257
    move-object v4, p0

    .line 258
    goto :goto_3

    .line 259
    :cond_8
    move-object v4, v0

    .line 260
    :cond_9
    :goto_3
    const-string p0, "getOrPut(...)"

    .line 261
    .line 262
    invoke-static {v4, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    check-cast v4, Lnj/l;

    .line 266
    .line 267
    return-object v4

    .line 268
    :cond_a
    sget-object p0, Lnj/l$b;->b:Lnj/l$b;

    .line 269
    .line 270
    return-object p0
.end method
