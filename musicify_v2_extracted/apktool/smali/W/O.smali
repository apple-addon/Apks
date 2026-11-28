.class public final synthetic LW/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:LW/f0;

.field public final synthetic b:LO0/i;

.field public final synthetic c:LW/V;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(LW/f0;LO0/i;LW/V;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/O;->a:LW/f0;

    .line 5
    .line 6
    iput-object p2, p0, LW/O;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, LW/O;->c:LW/V;

    .line 9
    .line 10
    iput-object p4, p0, LW/O;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LL0/f;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 15
    .line 16
    if-ne p3, v0, :cond_0

    .line 17
    .line 18
    new-instance p3, LW/H;

    .line 19
    .line 20
    new-instance v1, LF7/f;

    .line 21
    .line 22
    iget-object v2, p0, LW/O;->d:Lz0/t0;

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    invoke-direct {v1, v2, v3}, LF7/f;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p3, p1, v1}, LW/H;-><init>(LL0/f;LF7/f;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p2, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    check-cast p3, LW/H;

    .line 35
    .line 36
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_1

    .line 41
    .line 42
    new-instance p1, Lm1/M0;

    .line 43
    .line 44
    new-instance v1, LW/M;

    .line 45
    .line 46
    invoke-direct {v1, p3}, LW/M;-><init>(LW/H;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {p1, v1}, Lm1/M0;-><init>(Lm1/O0;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p2, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    check-cast p1, Lm1/M0;

    .line 56
    .line 57
    iget-object v1, p0, LW/O;->a:LW/f0;

    .line 58
    .line 59
    if-eqz v1, :cond_a

    .line 60
    .line 61
    const v2, 0x67eb8deb

    .line 62
    .line 63
    .line 64
    invoke-interface {p2, v2}, Lz0/n;->P(I)V

    .line 65
    .line 66
    .line 67
    iget-object v2, v1, LW/f0;->a:LW/G0;

    .line 68
    .line 69
    if-nez v2, :cond_7

    .line 70
    .line 71
    const v2, 0x34e696b7

    .line 72
    .line 73
    .line 74
    invoke-interface {p2, v2}, Lz0/n;->P(I)V

    .line 75
    .line 76
    .line 77
    sget-object v2, LW/H0;->a:LW/H0$a;

    .line 78
    .line 79
    if-eqz v2, :cond_2

    .line 80
    .line 81
    const v3, 0x503387d0

    .line 82
    .line 83
    .line 84
    invoke-interface {p2, v3}, Lz0/n;->P(I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p2}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    const v2, 0x50344781

    .line 92
    .line 93
    .line 94
    invoke-interface {p2, v2}, Lz0/n;->P(I)V

    .line 95
    .line 96
    .line 97
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 98
    .line 99
    invoke-interface {p2, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Landroid/view/View;

    .line 104
    .line 105
    invoke-interface {p2, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    if-nez v3, :cond_3

    .line 114
    .line 115
    if-ne v4, v0, :cond_6

    .line 116
    .line 117
    :cond_3
    const v3, 0x7f0a0290

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    instance-of v5, v4, LW/G0;

    .line 125
    .line 126
    if-eqz v5, :cond_4

    .line 127
    .line 128
    check-cast v4, LW/G0;

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_4
    const/4 v4, 0x0

    .line 132
    :goto_0
    if-nez v4, :cond_5

    .line 133
    .line 134
    new-instance v4, LW/a;

    .line 135
    .line 136
    invoke-direct {v4, v2}, LW/a;-><init>(Landroid/view/View;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v2, v3, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_5
    invoke-interface {p2, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_6
    check-cast v4, LW/G0;

    .line 146
    .line 147
    invoke-interface {p2}, Lz0/n;->J()V

    .line 148
    .line 149
    .line 150
    move-object v2, v4

    .line 151
    :goto_1
    invoke-interface {p2}, Lz0/n;->J()V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_7
    const v3, 0x34e6927a

    .line 156
    .line 157
    .line 158
    invoke-interface {p2, v3}, Lz0/n;->P(I)V

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :goto_2
    filled-new-array {v1, p3, p1, v2}, [Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-interface {p2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    invoke-interface {p2, p3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v5

    .line 174
    or-int/2addr v4, v5

    .line 175
    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v5

    .line 179
    or-int/2addr v4, v5

    .line 180
    invoke-interface {p2, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    or-int/2addr v4, v5

    .line 185
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    if-nez v4, :cond_8

    .line 190
    .line 191
    if-ne v5, v0, :cond_9

    .line 192
    .line 193
    :cond_8
    new-instance v5, LW/Q;

    .line 194
    .line 195
    invoke-direct {v5, v1, p3, p1, v2}, LW/Q;-><init>(LW/f0;LW/H;Lm1/M0;LW/G0;)V

    .line 196
    .line 197
    .line 198
    invoke-interface {p2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    :cond_9
    check-cast v5, Loi/l;

    .line 202
    .line 203
    invoke-static {v3, v5, p2}, Lz0/V;->d([Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 204
    .line 205
    .line 206
    :goto_3
    invoke-interface {p2}, Lz0/n;->J()V

    .line 207
    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_a
    const v2, 0x678cf6cd

    .line 211
    .line 212
    .line 213
    invoke-interface {p2, v2}, Lz0/n;->P(I)V

    .line 214
    .line 215
    .line 216
    goto :goto_3

    .line 217
    :goto_4
    sget v2, LW/g0;->a:I

    .line 218
    .line 219
    iget-object v2, p0, LW/O;->b:LO0/i;

    .line 220
    .line 221
    if-eqz v1, :cond_c

    .line 222
    .line 223
    new-instance v3, LW/L0;

    .line 224
    .line 225
    invoke-direct {v3, v1}, LW/L0;-><init>(LW/f0;)V

    .line 226
    .line 227
    .line 228
    invoke-interface {v2, v3}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    if-nez v1, :cond_b

    .line 233
    .line 234
    goto :goto_5

    .line 235
    :cond_b
    move-object v2, v1

    .line 236
    :cond_c
    :goto_5
    invoke-interface {p2, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v1

    .line 240
    iget-object p0, p0, LW/O;->c:LW/V;

    .line 241
    .line 242
    invoke-interface {p2, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    or-int/2addr v1, v3

    .line 247
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    if-nez v1, :cond_d

    .line 252
    .line 253
    if-ne v3, v0, :cond_e

    .line 254
    .line 255
    :cond_d
    new-instance v3, LW/S;

    .line 256
    .line 257
    invoke-direct {v3, p3, p0}, LW/S;-><init>(LW/H;LW/V;)V

    .line 258
    .line 259
    .line 260
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_e
    check-cast v3, Loi/p;

    .line 264
    .line 265
    const/16 p0, 0x8

    .line 266
    .line 267
    invoke-static {p1, v2, v3, p2, p0}, Lm1/K0;->b(Lm1/M0;LO0/i;Loi/p;Lz0/n;I)V

    .line 268
    .line 269
    .line 270
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 271
    .line 272
    return-object p0
.end method
