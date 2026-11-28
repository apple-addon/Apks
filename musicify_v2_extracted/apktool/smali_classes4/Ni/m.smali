.class public final LNi/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lgj/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LNi/m$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()Lgj/i$a;
    .locals 0

    .line 1
    sget-object p0, Lgj/i$a;->SUCCESS_ONLY:Lgj/i$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(LEi/a;LEi/a;LEi/e;)Lgj/i$b;
    .locals 4

    .line 1
    const/4 p0, 0x0

    .line 2
    const/4 p3, 0x1

    .line 3
    const-string v0, "superDescriptor"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "subDescriptor"

    .line 9
    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    instance-of v0, p2, LPi/e;

    .line 14
    .line 15
    if-eqz v0, :cond_9

    .line 16
    .line 17
    move-object v0, p2

    .line 18
    check-cast v0, LPi/e;

    .line 19
    .line 20
    invoke-virtual {v0}, LHi/D;->getTypeParameters()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/util/Collection;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    invoke-static {p1, p2}, Lgj/l;->i(LEi/a;LEi/a;)Lgj/l$c;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v2, 0x0

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1}, Lgj/l$c;->b()Lgj/l$c$a;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object v1, v2

    .line 47
    :goto_0
    if-eqz v1, :cond_2

    .line 48
    .line 49
    sget-object p0, Lgj/i$b;->UNKNOWN:Lgj/i$b;

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_2
    invoke-virtual {v0}, LHi/D;->g()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v3, "getValueParameters(...)"

    .line 57
    .line 58
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    check-cast v1, Ljava/lang/Iterable;

    .line 62
    .line 63
    invoke-static {v1}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    sget-object v3, LNi/l;->a:LNi/l;

    .line 68
    .line 69
    invoke-static {v1, v3}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-object v3, v0, LHi/D;->g:Luj/z;

    .line 74
    .line 75
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v1, v3}, LFj/t;->K(LFj/i;Ljava/lang/Object;)LFj/f;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iget-object v0, v0, LHi/D;->j:LHi/W;

    .line 83
    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    invoke-virtual {v0}, LHi/f;->getType()Luj/z;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    :cond_3
    invoke-static {v2}, Lbi/o;->u(Ljava/lang/Object;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Ljava/lang/Iterable;

    .line 95
    .line 96
    invoke-static {v0}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const/4 v2, 0x2

    .line 101
    new-array v2, v2, [LFj/i;

    .line 102
    .line 103
    aput-object v1, v2, p0

    .line 104
    .line 105
    aput-object v0, v2, p3

    .line 106
    .line 107
    invoke-static {v2}, Lbi/n;->L([Ljava/lang/Object;)LFj/i;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    new-instance v1, LEc/a;

    .line 112
    .line 113
    invoke-direct {v1, p3}, LEc/a;-><init>(I)V

    .line 114
    .line 115
    .line 116
    invoke-static {v0, v1}, LFj/p;->v(LFj/i;Loi/l;)LFj/f;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    new-instance v1, LFj/f$a;

    .line 121
    .line 122
    invoke-direct {v1, v0}, LFj/f$a;-><init>(LFj/f;)V

    .line 123
    .line 124
    .line 125
    :cond_4
    invoke-virtual {v1}, LFj/f$a;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_5

    .line 130
    .line 131
    invoke-virtual {v1}, LFj/f$a;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Luj/z;

    .line 136
    .line 137
    invoke-virtual {v0}, Luj/z;->y()Ljava/util/List;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    check-cast v2, Ljava/util/Collection;

    .line 142
    .line 143
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-nez v2, :cond_4

    .line 148
    .line 149
    invoke-virtual {v0}, Luj/z;->K0()Luj/o0;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    instance-of v0, v0, LSi/i;

    .line 154
    .line 155
    if-nez v0, :cond_4

    .line 156
    .line 157
    sget-object p0, Lgj/i$b;->UNKNOWN:Lgj/i$b;

    .line 158
    .line 159
    return-object p0

    .line 160
    :cond_5
    new-instance v0, LSi/g;

    .line 161
    .line 162
    invoke-direct {v0}, LSi/g;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-static {v0}, Luj/k0;->e(Luj/g0;)Luj/k0;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-interface {p1, v0}, LEi/d0;->b(Luj/k0;)LEi/l;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    check-cast p1, LEi/a;

    .line 174
    .line 175
    if-nez p1, :cond_6

    .line 176
    .line 177
    sget-object p0, Lgj/i$b;->UNKNOWN:Lgj/i$b;

    .line 178
    .line 179
    return-object p0

    .line 180
    :cond_6
    instance-of v0, p1, LEi/a0;

    .line 181
    .line 182
    if-eqz v0, :cond_7

    .line 183
    .line 184
    move-object v0, p1

    .line 185
    check-cast v0, LEi/a0;

    .line 186
    .line 187
    invoke-interface {v0}, LEi/a;->getTypeParameters()Ljava/util/List;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    const-string v2, "getTypeParameters(...)"

    .line 192
    .line 193
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    check-cast v1, Ljava/util/Collection;

    .line 197
    .line 198
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-nez v1, :cond_7

    .line 203
    .line 204
    invoke-interface {v0}, LEi/v;->F0()LEi/v$a;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-interface {p1}, LEi/v$a;->d()LEi/v$a;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    invoke-interface {p1}, LEi/v$a;->build()LEi/v;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_7
    sget-object v0, Lgj/l;->e:Lgj/l;

    .line 220
    .line 221
    invoke-virtual {v0, p1, p2, p0}, Lgj/l;->n(LEi/a;LEi/a;Z)Lgj/l$c;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-virtual {p0}, Lgj/l$c;->b()Lgj/l$c$a;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    const-string p1, "getResult(...)"

    .line 230
    .line 231
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    sget-object p1, LNi/m$a;->a:[I

    .line 235
    .line 236
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 237
    .line 238
    .line 239
    move-result p0

    .line 240
    aget p0, p1, p0

    .line 241
    .line 242
    if-ne p0, p3, :cond_8

    .line 243
    .line 244
    sget-object p0, Lgj/i$b;->OVERRIDABLE:Lgj/i$b;

    .line 245
    .line 246
    return-object p0

    .line 247
    :cond_8
    sget-object p0, Lgj/i$b;->UNKNOWN:Lgj/i$b;

    .line 248
    .line 249
    return-object p0

    .line 250
    :cond_9
    :goto_1
    sget-object p0, Lgj/i$b;->UNKNOWN:Lgj/i$b;

    .line 251
    .line 252
    return-object p0
.end method
