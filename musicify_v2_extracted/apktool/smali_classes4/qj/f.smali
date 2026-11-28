.class public final Lqj/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lqj/f$a;
    }
.end annotation


# instance fields
.field public final a:LEi/D;

.field public final b:LEi/H;


# direct methods
.method public constructor <init>(LEi/D;LEi/H;)V
    .locals 1

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "notFoundClasses"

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
    iput-object p1, p0, Lqj/f;->a:LEi/D;

    .line 15
    .line 16
    iput-object p2, p0, Lqj/f;->b:LEi/H;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(LYi/a;Laj/c;)LFi/c;
    .locals 10

    .line 1
    const-string v0, "proto"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget v0, p1, LYi/a;->c:I

    .line 12
    .line 13
    invoke-static {p2, v0}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lqj/f;->a:LEi/D;

    .line 18
    .line 19
    iget-object v2, p0, Lqj/f;->b:LEi/H;

    .line 20
    .line 21
    invoke-static {v1, v0, v2}, LEi/u;->c(LEi/D;Ldj/b;LEi/H;)LEi/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 26
    .line 27
    iget-object v2, p1, LYi/a;->d:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_7

    .line 34
    .line 35
    invoke-static {v0}, Lwj/l;->f(LEi/k;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_7

    .line 40
    .line 41
    sget v2, Lgj/h;->a:I

    .line 42
    .line 43
    sget-object v2, LEi/f;->ANNOTATION_CLASS:LEi/f;

    .line 44
    .line 45
    invoke-static {v0, v2}, Lgj/h;->n(LEi/k;LEi/f;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_7

    .line 50
    .line 51
    invoke-interface {v0}, LEi/e;->f()Ljava/util/Collection;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const-string v3, "getConstructors(...)"

    .line 56
    .line 57
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast v2, Ljava/lang/Iterable;

    .line 61
    .line 62
    invoke-static {v2}, Lbi/v;->A0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, LEi/d;

    .line 67
    .line 68
    if-eqz v2, :cond_7

    .line 69
    .line 70
    invoke-interface {v2}, LEi/a;->g()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const-string v2, "getValueParameters(...)"

    .line 75
    .line 76
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    check-cast v1, Ljava/lang/Iterable;

    .line 80
    .line 81
    const/16 v2, 0xa

    .line 82
    .line 83
    invoke-static {v1, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    invoke-static {v2}, Lbi/G;->n(I)I

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    const/16 v3, 0x10

    .line 92
    .line 93
    if-ge v2, v3, :cond_0

    .line 94
    .line 95
    move v2, v3

    .line 96
    :cond_0
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 97
    .line 98
    invoke-direct {v3, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 99
    .line 100
    .line 101
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_1

    .line 110
    .line 111
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    move-object v4, v2

    .line 116
    check-cast v4, LEi/n0;

    .line 117
    .line 118
    invoke-interface {v4}, LEi/k;->getName()Ldj/f;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_1
    iget-object p1, p1, LYi/a;->d:Ljava/util/List;

    .line 127
    .line 128
    const-string v1, "getArgumentList(...)"

    .line 129
    .line 130
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    check-cast p1, Ljava/lang/Iterable;

    .line 134
    .line 135
    new-instance v1, Ljava/util/ArrayList;

    .line 136
    .line 137
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_6

    .line 149
    .line 150
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    check-cast v2, LYi/a$b;

    .line 155
    .line 156
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iget v4, v2, LYi/a$b;->c:I

    .line 160
    .line 161
    invoke-static {p2, v4}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    invoke-virtual {v3, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v4

    .line 169
    check-cast v4, LEi/n0;

    .line 170
    .line 171
    const/4 v5, 0x0

    .line 172
    if-nez v4, :cond_3

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_3
    new-instance v6, Lkotlin/Pair;

    .line 176
    .line 177
    iget v7, v2, LYi/a$b;->c:I

    .line 178
    .line 179
    invoke-static {p2, v7}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-interface {v4}, LEi/m0;->getType()Luj/z;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    const-string v8, "getType(...)"

    .line 188
    .line 189
    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    iget-object v2, v2, LYi/a$b;->d:LYi/a$b$c;

    .line 193
    .line 194
    const-string v8, "getValue(...)"

    .line 195
    .line 196
    invoke-static {v2, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0, v4, v2, p2}, Lqj/f;->c(Luj/z;LYi/a$b$c;Laj/c;)Lij/g;

    .line 200
    .line 201
    .line 202
    move-result-object v8

    .line 203
    invoke-virtual {p0, v8, v4, v2}, Lqj/f;->b(Lij/g;Luj/z;LYi/a$b$c;)Z

    .line 204
    .line 205
    .line 206
    move-result v9

    .line 207
    if-eqz v9, :cond_4

    .line 208
    .line 209
    move-object v5, v8

    .line 210
    :cond_4
    if-nez v5, :cond_5

    .line 211
    .line 212
    new-instance v5, Ljava/lang/StringBuilder;

    .line 213
    .line 214
    const-string v8, "Unexpected argument value: actual type "

    .line 215
    .line 216
    invoke-direct {v5, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    iget-object v2, v2, LYi/a$b$c;->c:LYi/a$b$c$c;

    .line 220
    .line 221
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v2, " != expected type "

    .line 225
    .line 226
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    const-string v4, "message"

    .line 237
    .line 238
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    new-instance v5, Lij/k$a;

    .line 242
    .line 243
    invoke-direct {v5, v2}, Lij/k$a;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    :cond_5
    invoke-direct {v6, v7, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    move-object v5, v6

    .line 250
    :goto_2
    if-eqz v5, :cond_2

    .line 251
    .line 252
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    goto :goto_1

    .line 256
    :cond_6
    invoke-static {v1}, Lbi/H;->y(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    :cond_7
    new-instance p0, LFi/c;

    .line 261
    .line 262
    invoke-interface {v0}, LEi/e;->m()Luj/H;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    sget-object p2, LEi/b0;->a:LEi/b0$a;

    .line 267
    .line 268
    invoke-direct {p0, p1, v1, p2}, LFi/c;-><init>(Luj/H;Ljava/util/Map;LEi/b0;)V

    .line 269
    .line 270
    .line 271
    return-object p0
.end method

.method public final b(Lij/g;Luj/z;LYi/a$b$c;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lij/g<",
            "*>;",
            "Luj/z;",
            "LYi/a$b$c;",
            ")Z"
        }
    .end annotation

    .line 1
    iget-object v0, p3, LYi/a$b$c;->c:LYi/a$b$c$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object v1, Lqj/f$a;->a:[I

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    aget v0, v1, v0

    .line 14
    .line 15
    :goto_0
    const/16 v1, 0xa

    .line 16
    .line 17
    if-eq v0, v1, :cond_6

    .line 18
    .line 19
    const/16 v1, 0xd

    .line 20
    .line 21
    iget-object v2, p0, Lqj/f;->a:LEi/D;

    .line 22
    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1, v2}, Lij/g;->a(LEi/D;)Luj/z;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0

    .line 34
    :cond_1
    instance-of v0, p1, Lij/b;

    .line 35
    .line 36
    if-eqz v0, :cond_5

    .line 37
    .line 38
    move-object v0, p1

    .line 39
    check-cast v0, Lij/b;

    .line 40
    .line 41
    iget-object v1, v0, Lij/g;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    iget-object v3, p3, LYi/a$b$c;->l:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-ne v1, v3, :cond_5

    .line 56
    .line 57
    invoke-interface {v2}, LEi/D;->j()LBi/m;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1, p2}, LBi/m;->g(Luj/z;)Luj/z;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-nez p1, :cond_2

    .line 66
    .line 67
    goto/16 :goto_2

    .line 68
    .line 69
    :cond_2
    iget-object p2, v0, Lij/g;->a:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p2, Ljava/util/Collection;

    .line 72
    .line 73
    invoke-static {p2}, Lbi/o;->r(Ljava/util/Collection;)Lui/f;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    instance-of v1, p2, Ljava/util/Collection;

    .line 78
    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    move-object v1, p2

    .line 82
    check-cast v1, Ljava/util/Collection;

    .line 83
    .line 84
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_3

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_3
    invoke-virtual {p2}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    :cond_4
    move-object v1, p2

    .line 96
    check-cast v1, Lui/e;

    .line 97
    .line 98
    iget-boolean v1, v1, Lui/e;->c:Z

    .line 99
    .line 100
    if-eqz v1, :cond_9

    .line 101
    .line 102
    move-object v1, p2

    .line 103
    check-cast v1, Lbi/D;

    .line 104
    .line 105
    invoke-virtual {v1}, Lbi/D;->a()I

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    iget-object v2, v0, Lij/g;->a:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v2, Ljava/util/List;

    .line 112
    .line 113
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    check-cast v2, Lij/g;

    .line 118
    .line 119
    iget-object v3, p3, LYi/a$b$c;->l:Ljava/util/List;

    .line 120
    .line 121
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    check-cast v1, LYi/a$b$c;

    .line 126
    .line 127
    const-string v3, "getArrayElement(...)"

    .line 128
    .line 129
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, v2, p1, v1}, Lqj/f;->b(Lij/g;Luj/z;LYi/a$b$c;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-nez v1, :cond_4

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    const-string p2, "Deserialized ArrayValue should have the same number of elements as the original array value: "

    .line 142
    .line 143
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 154
    .line 155
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p1

    .line 163
    :cond_6
    invoke-virtual {p2}, Luj/z;->n0()Luj/Y;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-interface {p0}, Luj/Y;->d()LEi/h;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    instance-of p1, p0, LEi/e;

    .line 172
    .line 173
    if-eqz p1, :cond_7

    .line 174
    .line 175
    check-cast p0, LEi/e;

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_7
    const/4 p0, 0x0

    .line 179
    :goto_1
    if-eqz p0, :cond_9

    .line 180
    .line 181
    sget-object p1, LBi/m;->e:Ldj/f;

    .line 182
    .line 183
    sget-object p1, LBi/s$a;->Q:Ldj/d;

    .line 184
    .line 185
    invoke-static {p0, p1}, LBi/m;->b(LEi/e;Ldj/d;)Z

    .line 186
    .line 187
    .line 188
    move-result p0

    .line 189
    if-eqz p0, :cond_8

    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_8
    :goto_2
    const/4 p0, 0x0

    .line 193
    return p0

    .line 194
    :cond_9
    :goto_3
    const/4 p0, 0x1

    .line 195
    return p0
.end method

.method public final c(Luj/z;LYi/a$b$c;Laj/c;)Lij/g;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Luj/z;",
            "LYi/a$b$c;",
            "Laj/c;",
            ")",
            "Lij/g<",
            "*>;"
        }
    .end annotation

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Laj/b;->N:Laj/b$a;

    .line 12
    .line 13
    iget v1, p2, LYi/a$b$c;->y:I

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Laj/b$a;->c(I)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v1, p2, LYi/a$b$c;->c:LYi/a$b$c$c;

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    const/4 v1, -0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object v2, Lqj/f$a;->a:[I

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    aget v1, v2, v1

    .line 36
    .line 37
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 38
    .line 39
    .line 40
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    new-instance p3, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    const-string v0, "Unsupported annotation argument type: "

    .line 45
    .line 46
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p2, LYi/a$b$c;->c:LYi/a$b$c$c;

    .line 50
    .line 51
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p2, " (expected "

    .line 55
    .line 56
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const/16 p1, 0x29

    .line 63
    .line 64
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :pswitch_0
    iget-object p2, p2, LYi/a$b$c;->l:Ljava/util/List;

    .line 80
    .line 81
    const-string v0, "getArrayElementList(...)"

    .line 82
    .line 83
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    check-cast p2, Ljava/lang/Iterable;

    .line 87
    .line 88
    new-instance v0, Ljava/util/ArrayList;

    .line 89
    .line 90
    const/16 v1, 0xa

    .line 91
    .line 92
    invoke-static {p2, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_1

    .line 108
    .line 109
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    check-cast v1, LYi/a$b$c;

    .line 114
    .line 115
    iget-object v2, p0, Lqj/f;->a:LEi/D;

    .line 116
    .line 117
    invoke-interface {v2}, LEi/D;->j()LBi/m;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v2}, LBi/m;->e()Luj/H;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v2, v1, p3}, Lqj/f;->c(Luj/z;LYi/a$b$c;Laj/c;)Lij/g;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_1
    new-instance p0, Lij/y;

    .line 137
    .line 138
    invoke-direct {p0, v0, p1}, Lij/y;-><init>(Ljava/util/List;Luj/z;)V

    .line 139
    .line 140
    .line 141
    return-object p0

    .line 142
    :pswitch_1
    new-instance p1, Lij/a;

    .line 143
    .line 144
    iget-object p2, p2, LYi/a$b$c;->k:LYi/a;

    .line 145
    .line 146
    const-string v0, "getAnnotation(...)"

    .line 147
    .line 148
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p2, p3}, Lqj/f;->a(LYi/a;Laj/c;)LFi/c;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-direct {p1, p0}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    return-object p1

    .line 159
    :pswitch_2
    new-instance p0, Lij/j;

    .line 160
    .line 161
    iget p1, p2, LYi/a$b$c;->h:I

    .line 162
    .line 163
    invoke-static {p3, p1}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iget p2, p2, LYi/a$b$c;->j:I

    .line 168
    .line 169
    invoke-static {p3, p2}, Lqj/F;->b(Laj/c;I)Ldj/f;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-direct {p0, p1, p2}, Lij/j;-><init>(Ldj/b;Ldj/f;)V

    .line 174
    .line 175
    .line 176
    return-object p0

    .line 177
    :pswitch_3
    new-instance p0, Lij/t;

    .line 178
    .line 179
    iget p1, p2, LYi/a$b$c;->h:I

    .line 180
    .line 181
    invoke-static {p3, p1}, Lqj/F;->a(Laj/c;I)Ldj/b;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    iget p2, p2, LYi/a$b$c;->x:I

    .line 186
    .line 187
    invoke-direct {p0, p1, p2}, Lij/t;-><init>(Ldj/b;I)V

    .line 188
    .line 189
    .line 190
    return-object p0

    .line 191
    :pswitch_4
    new-instance p0, Lij/x;

    .line 192
    .line 193
    iget p1, p2, LYi/a$b$c;->g:I

    .line 194
    .line 195
    invoke-interface {p3, p1}, Laj/c;->c(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    invoke-direct {p0, p1}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    return-object p0

    .line 203
    :pswitch_5
    new-instance p0, Lij/c;

    .line 204
    .line 205
    iget-wide p1, p2, LYi/a$b$c;->d:J

    .line 206
    .line 207
    const-wide/16 v0, 0x0

    .line 208
    .line 209
    cmp-long p1, p1, v0

    .line 210
    .line 211
    if-eqz p1, :cond_2

    .line 212
    .line 213
    const/4 p1, 0x1

    .line 214
    goto :goto_2

    .line 215
    :cond_2
    const/4 p1, 0x0

    .line 216
    :goto_2
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    invoke-direct {p0, p1}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    return-object p0

    .line 224
    :pswitch_6
    new-instance p0, Lij/i;

    .line 225
    .line 226
    iget-wide p1, p2, LYi/a$b$c;->f:D

    .line 227
    .line 228
    invoke-direct {p0, p1, p2}, Lij/i;-><init>(D)V

    .line 229
    .line 230
    .line 231
    return-object p0

    .line 232
    :pswitch_7
    new-instance p0, Lij/l;

    .line 233
    .line 234
    iget p1, p2, LYi/a$b$c;->e:F

    .line 235
    .line 236
    invoke-direct {p0, p1}, Lij/l;-><init>(F)V

    .line 237
    .line 238
    .line 239
    return-object p0

    .line 240
    :pswitch_8
    iget-wide p0, p2, LYi/a$b$c;->d:J

    .line 241
    .line 242
    if-eqz v0, :cond_3

    .line 243
    .line 244
    new-instance p2, Lij/B;

    .line 245
    .line 246
    invoke-direct {p2, p0, p1}, Lij/B;-><init>(J)V

    .line 247
    .line 248
    .line 249
    return-object p2

    .line 250
    :cond_3
    new-instance p2, Lij/u;

    .line 251
    .line 252
    invoke-direct {p2, p0, p1}, Lij/u;-><init>(J)V

    .line 253
    .line 254
    .line 255
    return-object p2

    .line 256
    :pswitch_9
    iget-wide p0, p2, LYi/a$b$c;->d:J

    .line 257
    .line 258
    long-to-int p0, p0

    .line 259
    if-eqz v0, :cond_4

    .line 260
    .line 261
    new-instance p1, Lij/A;

    .line 262
    .line 263
    invoke-direct {p1, p0}, Lij/A;-><init>(I)V

    .line 264
    .line 265
    .line 266
    return-object p1

    .line 267
    :cond_4
    new-instance p1, Lij/m;

    .line 268
    .line 269
    invoke-direct {p1, p0}, Lij/m;-><init>(I)V

    .line 270
    .line 271
    .line 272
    return-object p1

    .line 273
    :pswitch_a
    iget-wide p0, p2, LYi/a$b$c;->d:J

    .line 274
    .line 275
    long-to-int p0, p0

    .line 276
    int-to-short p0, p0

    .line 277
    if-eqz v0, :cond_5

    .line 278
    .line 279
    new-instance p1, Lij/C;

    .line 280
    .line 281
    invoke-direct {p1, p0}, Lij/C;-><init>(S)V

    .line 282
    .line 283
    .line 284
    return-object p1

    .line 285
    :cond_5
    new-instance p1, Lij/w;

    .line 286
    .line 287
    invoke-direct {p1, p0}, Lij/w;-><init>(S)V

    .line 288
    .line 289
    .line 290
    return-object p1

    .line 291
    :pswitch_b
    new-instance p0, Lij/e;

    .line 292
    .line 293
    iget-wide p1, p2, LYi/a$b$c;->d:J

    .line 294
    .line 295
    long-to-int p1, p1

    .line 296
    int-to-char p1, p1

    .line 297
    invoke-static {p1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 298
    .line 299
    .line 300
    move-result-object p1

    .line 301
    invoke-direct {p0, p1}, Lij/g;-><init>(Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    return-object p0

    .line 305
    :pswitch_c
    iget-wide p0, p2, LYi/a$b$c;->d:J

    .line 306
    .line 307
    long-to-int p0, p0

    .line 308
    int-to-byte p0, p0

    .line 309
    if-eqz v0, :cond_6

    .line 310
    .line 311
    new-instance p1, Lij/z;

    .line 312
    .line 313
    invoke-direct {p1, p0}, Lij/z;-><init>(B)V

    .line 314
    .line 315
    .line 316
    return-object p1

    .line 317
    :cond_6
    new-instance p1, Lij/d;

    .line 318
    .line 319
    invoke-direct {p1, p0}, Lij/d;-><init>(B)V

    .line 320
    .line 321
    .line 322
    return-object p1

    .line 323
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
