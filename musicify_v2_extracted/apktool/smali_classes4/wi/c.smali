.class public final Lwi/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwi/c$a;
    }
.end annotation


# direct methods
.method public static final a(Lyi/y;Z)Lyi/e0;
    .locals 11

    .line 1
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    invoke-interface {p0}, Lyi/A;->getDescriptor()LEi/h;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_9

    .line 8
    .line 9
    invoke-interface {v1}, LEi/h;->i()Luj/Y;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v1, "getTypeConstructor(...)"

    .line 14
    .line 15
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0}, Luj/Y;->getParameters()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "getParameters(...)"

    .line 23
    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-nez v3, :cond_8

    .line 32
    .line 33
    sget-object v1, Luj/W;->b:Luj/W$a;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    sget-object v1, Luj/W;->c:Luj/W;

    .line 39
    .line 40
    new-instance v3, Lyi/e0;

    .line 41
    .line 42
    invoke-interface {p0}, Luj/Y;->getParameters()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v2, Ljava/util/ArrayList;

    .line 50
    .line 51
    const/16 v5, 0xa

    .line 52
    .line 53
    invoke-static {v0, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const/4 v5, 0x0

    .line 65
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    const/4 v7, 0x0

    .line 70
    if-eqz v6, :cond_7

    .line 71
    .line 72
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    add-int/lit8 v8, v5, 0x1

    .line 77
    .line 78
    if-ltz v5, :cond_6

    .line 79
    .line 80
    check-cast v6, Lvi/r;

    .line 81
    .line 82
    iget-object v9, v6, Lvi/r;->b:Lyi/e0;

    .line 83
    .line 84
    if-eqz v9, :cond_0

    .line 85
    .line 86
    iget-object v7, v9, Lyi/e0;->a:Luj/z;

    .line 87
    .line 88
    :cond_0
    const/4 v9, -0x1

    .line 89
    iget-object v6, v6, Lvi/r;->a:Lvi/s;

    .line 90
    .line 91
    if-nez v6, :cond_1

    .line 92
    .line 93
    move v6, v9

    .line 94
    goto :goto_1

    .line 95
    :cond_1
    sget-object v10, Lwi/c$a;->a:[I

    .line 96
    .line 97
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    aget v6, v10, v6

    .line 102
    .line 103
    :goto_1
    if-eq v6, v9, :cond_5

    .line 104
    .line 105
    const/4 v5, 0x1

    .line 106
    if-eq v6, v5, :cond_4

    .line 107
    .line 108
    const/4 v5, 0x2

    .line 109
    if-eq v6, v5, :cond_3

    .line 110
    .line 111
    const/4 v5, 0x3

    .line 112
    if-ne v6, v5, :cond_2

    .line 113
    .line 114
    new-instance v5, Luj/f0;

    .line 115
    .line 116
    sget-object v6, Luj/p0;->OUT_VARIANCE:Luj/p0;

    .line 117
    .line 118
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-direct {v5, v7, v6}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_2
    new-instance p0, Lai/n;

    .line 126
    .line 127
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 128
    .line 129
    .line 130
    throw p0

    .line 131
    :cond_3
    new-instance v5, Luj/f0;

    .line 132
    .line 133
    sget-object v6, Luj/p0;->IN_VARIANCE:Luj/p0;

    .line 134
    .line 135
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-direct {v5, v7, v6}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_4
    new-instance v5, Luj/f0;

    .line 143
    .line 144
    sget-object v6, Luj/p0;->INVARIANT:Luj/p0;

    .line 145
    .line 146
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-direct {v5, v7, v6}, Luj/f0;-><init>(Luj/z;Luj/p0;)V

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_5
    new-instance v6, Luj/O;

    .line 154
    .line 155
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    const-string v7, "get(...)"

    .line 160
    .line 161
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    check-cast v5, LEi/g0;

    .line 165
    .line 166
    invoke-direct {v6, v5}, Luj/O;-><init>(LEi/g0;)V

    .line 167
    .line 168
    .line 169
    move-object v5, v6

    .line 170
    :goto_2
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move v5, v8

    .line 174
    goto :goto_0

    .line 175
    :cond_6
    invoke-static {}, Lbi/o;->z()V

    .line 176
    .line 177
    .line 178
    throw v7

    .line 179
    :cond_7
    invoke-static {v1, p0, v2, p1, v7}, Luj/C;->c(Luj/W;Luj/Y;Ljava/util/List;ZLvj/g;)Luj/H;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    invoke-direct {v3, p0, v7}, Lyi/e0;-><init>(Luj/z;Loi/a;)V

    .line 184
    .line 185
    .line 186
    return-object v3

    .line 187
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 188
    .line 189
    new-instance p1, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    const-string v0, "Class declares "

    .line 192
    .line 193
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 197
    .line 198
    .line 199
    move-result v0

    .line 200
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    const-string v0, " type parameters, but 0 were provided."

    .line 204
    .line 205
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    throw p0

    .line 216
    :cond_9
    new-instance p1, Lyi/h0;

    .line 217
    .line 218
    new-instance v0, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    const-string v1, "Cannot create type for an unsupported classifier: "

    .line 221
    .line 222
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    const-string p0, " ("

    .line 229
    .line 230
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const-class p0, Lyi/y;

    .line 234
    .line 235
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    const/16 p0, 0x29

    .line 239
    .line 240
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    invoke-direct {p1, p0}, Lyi/h0;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    throw p1
.end method
