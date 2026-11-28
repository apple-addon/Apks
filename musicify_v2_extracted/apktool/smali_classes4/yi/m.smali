.class public final Lyi/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lyi/p;


# direct methods
.method public constructor <init>(Lyi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyi/m;->a:Lyi/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object p0, p0, Lyi/m;->a:Lyi/p;

    .line 3
    .line 4
    invoke-virtual {p0}, Lyi/p;->getParameters()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-interface {p0}, Lvi/c;->isSuspend()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    add-int/2addr v3, v2

    .line 17
    iget-object v2, p0, Lyi/p;->f:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-interface {v2}, Lai/k;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v4, 0x0

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    move-object v2, v1

    .line 33
    check-cast v2, Ljava/lang/Iterable;

    .line 34
    .line 35
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    move v5, v4

    .line 40
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    if-eqz v6, :cond_5

    .line 45
    .line 46
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    check-cast v6, Lvi/k;

    .line 51
    .line 52
    invoke-interface {v6}, Lvi/k;->getKind()Lvi/k$a;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    sget-object v8, Lvi/k$a;->VALUE:Lvi/k$a;

    .line 57
    .line 58
    if-ne v7, v8, :cond_0

    .line 59
    .line 60
    invoke-virtual {p0, v6}, Lyi/p;->s(Lvi/k;)I

    .line 61
    .line 62
    .line 63
    move-result v6

    .line 64
    goto :goto_1

    .line 65
    :cond_0
    move v6, v4

    .line 66
    :goto_1
    add-int/2addr v5, v6

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    move-object p0, v1

    .line 69
    check-cast p0, Ljava/lang/Iterable;

    .line 70
    .line 71
    instance-of v2, p0, Ljava/util/Collection;

    .line 72
    .line 73
    if-eqz v2, :cond_2

    .line 74
    .line 75
    move-object v2, p0

    .line 76
    check-cast v2, Ljava/util/Collection;

    .line 77
    .line 78
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_2

    .line 83
    .line 84
    move v5, v4

    .line 85
    goto :goto_3

    .line 86
    :cond_2
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    move v5, v4

    .line 91
    :cond_3
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_5

    .line 96
    .line 97
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Lvi/k;

    .line 102
    .line 103
    invoke-interface {v2}, Lvi/k;->getKind()Lvi/k$a;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    sget-object v6, Lvi/k$a;->VALUE:Lvi/k$a;

    .line 108
    .line 109
    if-ne v2, v6, :cond_3

    .line 110
    .line 111
    add-int/2addr v5, v0

    .line 112
    if-ltz v5, :cond_4

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    invoke-static {}, Lbi/o;->y()V

    .line 116
    .line 117
    .line 118
    const/4 p0, 0x0

    .line 119
    throw p0

    .line 120
    :cond_5
    :goto_3
    add-int/lit8 v5, v5, 0x1f

    .line 121
    .line 122
    div-int/lit8 v5, v5, 0x20

    .line 123
    .line 124
    add-int p0, v3, v5

    .line 125
    .line 126
    add-int/2addr p0, v0

    .line 127
    new-array p0, p0, [Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v1, Ljava/lang/Iterable;

    .line 130
    .line 131
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    :cond_6
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    if-eqz v2, :cond_b

    .line 140
    .line 141
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    check-cast v2, Lvi/k;

    .line 146
    .line 147
    invoke-interface {v2}, Lvi/k;->l()Z

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    if-eqz v6, :cond_a

    .line 152
    .line 153
    invoke-interface {v2}, Lvi/k;->getType()Lyi/e0;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    sget-object v7, Lyi/p0;->a:Ldj/c;

    .line 158
    .line 159
    iget-object v6, v6, Lyi/e0;->a:Luj/z;

    .line 160
    .line 161
    if-eqz v6, :cond_7

    .line 162
    .line 163
    invoke-static {v6}, Lgj/j;->c(Luj/z;)Z

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    if-ne v6, v0, :cond_7

    .line 168
    .line 169
    goto :goto_6

    .line 170
    :cond_7
    invoke-interface {v2}, Lvi/k;->getIndex()I

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    invoke-interface {v2}, Lvi/k;->getType()Lyi/e0;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-virtual {v2}, Lyi/e0;->b()Ljava/lang/reflect/Type;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    if-nez v7, :cond_9

    .line 183
    .line 184
    invoke-interface {v2}, Lkotlin/jvm/internal/m;->b()Ljava/lang/reflect/Type;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    if-eqz v7, :cond_8

    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_8
    invoke-static {v2, v4}, Lvi/w;->b(Lvi/p;Z)Ljava/lang/reflect/Type;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    :cond_9
    :goto_5
    invoke-static {v7}, Lyi/p0;->e(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    aput-object v2, p0, v6

    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_a
    :goto_6
    invoke-interface {v2}, Lvi/k;->d()Z

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    if-eqz v6, :cond_6

    .line 207
    .line 208
    invoke-interface {v2}, Lvi/k;->getIndex()I

    .line 209
    .line 210
    .line 211
    move-result v6

    .line 212
    invoke-interface {v2}, Lvi/k;->getType()Lyi/e0;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-static {v2}, Lyi/p;->m(Lvi/p;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    aput-object v2, p0, v6

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_b
    move v1, v4

    .line 224
    :goto_7
    if-ge v1, v5, :cond_c

    .line 225
    .line 226
    add-int v2, v3, v1

    .line 227
    .line 228
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 229
    .line 230
    .line 231
    move-result-object v6

    .line 232
    aput-object v6, p0, v2

    .line 233
    .line 234
    add-int/2addr v1, v0

    .line 235
    goto :goto_7

    .line 236
    :cond_c
    return-object p0
.end method
