.class public final synthetic Lb0/l0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Loi/l;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZLjava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lb0/l0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/l0;->e:Ljava/lang/Object;

    iput-boolean p2, p0, Lb0/l0;->b:Z

    iput-object p3, p0, Lb0/l0;->f:Ljava/lang/Object;

    iput-object p4, p0, Lb0/l0;->c:Loi/l;

    iput-object p5, p0, Lb0/l0;->g:Ljava/lang/Object;

    iput-object p6, p0, Lb0/l0;->h:Ljava/lang/Object;

    iput-object p7, p0, Lb0/l0;->j:Ljava/lang/Object;

    iput p8, p0, Lb0/l0;->d:I

    return-void
.end method

.method public synthetic constructor <init>(Lp0/p0;Lb0/U0;ZLoi/l;LE1/L;LE1/B;LO1/c;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lb0/l0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/l0;->e:Ljava/lang/Object;

    iput-object p2, p0, Lb0/l0;->f:Ljava/lang/Object;

    iput-boolean p3, p0, Lb0/l0;->b:Z

    iput-object p4, p0, Lb0/l0;->c:Loi/l;

    iput-object p5, p0, Lb0/l0;->g:Ljava/lang/Object;

    iput-object p6, p0, Lb0/l0;->h:Ljava/lang/Object;

    iput-object p7, p0, Lb0/l0;->j:Ljava/lang/Object;

    iput p8, p0, Lb0/l0;->d:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lb0/l0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v8, p1

    .line 7
    check-cast v8, Lz0/n;

    .line 8
    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    iget p1, p0, Lb0/l0;->d:I

    .line 15
    .line 16
    or-int/lit8 p1, p1, 0x1

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result v9

    .line 22
    iget-object p1, p0, Lb0/l0;->e:Ljava/lang/Object;

    .line 23
    .line 24
    move-object v1, p1

    .line 25
    check-cast v1, Ljava/lang/String;

    .line 26
    .line 27
    iget-boolean v2, p0, Lb0/l0;->b:Z

    .line 28
    .line 29
    iget-object p1, p0, Lb0/l0;->f:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v3, p1

    .line 32
    check-cast v3, Ljava/util/Set;

    .line 33
    .line 34
    iget-object v4, p0, Lb0/l0;->c:Loi/l;

    .line 35
    .line 36
    iget-object p1, p0, Lb0/l0;->g:Ljava/lang/Object;

    .line 37
    .line 38
    move-object v5, p1

    .line 39
    check-cast v5, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    iget-object p1, p0, Lb0/l0;->h:Ljava/lang/Object;

    .line 42
    .line 43
    move-object v6, p1

    .line 44
    check-cast v6, Loi/a;

    .line 45
    .line 46
    iget-object p0, p0, Lb0/l0;->j:Ljava/lang/Object;

    .line 47
    .line 48
    move-object v7, p0

    .line 49
    check-cast v7, Loi/a;

    .line 50
    .line 51
    invoke-static/range {v1 .. v9}, Lk8/M0;->a(Ljava/lang/String;ZLjava/util/Set;Loi/l;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Lz0/n;I)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 58
    .line 59
    check-cast p2, Ljava/lang/Integer;

    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    and-int/lit8 v0, p2, 0x3

    .line 66
    .line 67
    const/4 v1, 0x2

    .line 68
    const/4 v2, 0x1

    .line 69
    const/4 v3, 0x0

    .line 70
    if-eq v0, v1, :cond_0

    .line 71
    .line 72
    move v0, v2

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    move v0, v3

    .line 75
    :goto_0
    and-int/2addr p2, v2

    .line 76
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    if-eqz p2, :cond_5

    .line 81
    .line 82
    new-instance v4, Lb0/w0;

    .line 83
    .line 84
    iget-object p2, p0, Lb0/l0;->f:Ljava/lang/Object;

    .line 85
    .line 86
    move-object v5, p2

    .line 87
    check-cast v5, Lb0/U0;

    .line 88
    .line 89
    iget-object p2, p0, Lb0/l0;->j:Ljava/lang/Object;

    .line 90
    .line 91
    move-object v9, p2

    .line 92
    check-cast v9, LO1/c;

    .line 93
    .line 94
    iget v10, p0, Lb0/l0;->d:I

    .line 95
    .line 96
    iget-object v6, p0, Lb0/l0;->c:Loi/l;

    .line 97
    .line 98
    iget-object p2, p0, Lb0/l0;->g:Ljava/lang/Object;

    .line 99
    .line 100
    move-object v7, p2

    .line 101
    check-cast v7, LE1/L;

    .line 102
    .line 103
    iget-object p2, p0, Lb0/l0;->h:Ljava/lang/Object;

    .line 104
    .line 105
    move-object v8, p2

    .line 106
    check-cast v8, LE1/B;

    .line 107
    .line 108
    invoke-direct/range {v4 .. v10}, Lb0/w0;-><init>(Lb0/U0;Loi/l;LE1/L;LE1/B;LO1/c;I)V

    .line 109
    .line 110
    .line 111
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 112
    .line 113
    invoke-interface {p1}, Lz0/n;->m()J

    .line 114
    .line 115
    .line 116
    move-result-wide v0

    .line 117
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 130
    .line 131
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 135
    .line 136
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 137
    .line 138
    .line 139
    move-result-object v7

    .line 140
    if-eqz v7, :cond_4

    .line 141
    .line 142
    invoke-interface {p1}, Lz0/n;->G()V

    .line 143
    .line 144
    .line 145
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    if-eqz v7, :cond_1

    .line 150
    .line 151
    invoke-interface {p1, v6}, Lz0/n;->H(Loi/a;)V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 156
    .line 157
    .line 158
    :goto_1
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 159
    .line 160
    invoke-static {v4, v6, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 161
    .line 162
    .line 163
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 164
    .line 165
    invoke-static {v1, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 166
    .line 167
    .line 168
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 173
    .line 174
    invoke-static {p1, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 175
    .line 176
    .line 177
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 178
    .line 179
    invoke-static {p1, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 180
    .line 181
    .line 182
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 183
    .line 184
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 185
    .line 186
    .line 187
    invoke-interface {p1}, Lz0/n;->u()V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v5}, Lb0/U0;->a()Lb0/G0;

    .line 191
    .line 192
    .line 193
    move-result-object p2

    .line 194
    sget-object v0, Lb0/G0;->None:Lb0/G0;

    .line 195
    .line 196
    iget-boolean v1, p0, Lb0/l0;->b:Z

    .line 197
    .line 198
    if-eq p2, v0, :cond_2

    .line 199
    .line 200
    invoke-virtual {v5}, Lb0/U0;->c()Lm1/A;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    if-eqz p2, :cond_2

    .line 205
    .line 206
    invoke-virtual {v5}, Lb0/U0;->c()Lm1/A;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    invoke-interface {p2}, Lm1/A;->b()Z

    .line 214
    .line 215
    .line 216
    move-result p2

    .line 217
    if-eqz p2, :cond_2

    .line 218
    .line 219
    if-eqz v1, :cond_2

    .line 220
    .line 221
    goto :goto_2

    .line 222
    :cond_2
    move v2, v3

    .line 223
    :goto_2
    iget-object p0, p0, Lb0/l0;->e:Ljava/lang/Object;

    .line 224
    .line 225
    check-cast p0, Lp0/p0;

    .line 226
    .line 227
    invoke-static {p0, v2, p1, v3}, Lb0/B0;->c(Lp0/p0;ZLz0/n;I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v5}, Lb0/U0;->a()Lb0/G0;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    sget-object v0, Lb0/G0;->Cursor:Lb0/G0;

    .line 235
    .line 236
    if-ne p2, v0, :cond_3

    .line 237
    .line 238
    if-eqz v1, :cond_3

    .line 239
    .line 240
    const p2, -0x2a98f0d6

    .line 241
    .line 242
    .line 243
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 244
    .line 245
    .line 246
    invoke-static {p0, p1, v3}, Lb0/B0;->d(Lp0/p0;Lz0/n;I)V

    .line 247
    .line 248
    .line 249
    :goto_3
    invoke-interface {p1}, Lz0/n;->J()V

    .line 250
    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_3
    const p0, -0x2c8c14e6

    .line 254
    .line 255
    .line 256
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 257
    .line 258
    .line 259
    goto :goto_3

    .line 260
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 261
    .line 262
    .line 263
    const/4 p0, 0x0

    .line 264
    throw p0

    .line 265
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 266
    .line 267
    .line 268
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 269
    .line 270
    return-object p0

    .line 271
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
