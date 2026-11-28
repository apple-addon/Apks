.class public final synthetic LW/w0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LH0/h;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LH0/h;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, LW/w0;->a:I

    iput-object p1, p0, LW/w0;->b:LH0/h;

    iput-object p2, p0, LW/w0;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LS/R0;LH0/h;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LW/w0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW/w0;->c:Ljava/lang/Object;

    iput-object p2, p0, LW/w0;->b:LH0/h;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LW/w0;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    and-int/lit8 v0, p2, 0x3

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    const/4 v2, 0x1

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    move v0, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v3

    .line 24
    :goto_0
    and-int/2addr p2, v2

    .line 25
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-eqz p2, :cond_2

    .line 30
    .line 31
    iget-object p2, p0, LW/w0;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p2, LH0/h;

    .line 34
    .line 35
    iget-object p0, p0, LW/w0;->b:LH0/h;

    .line 36
    .line 37
    if-nez p0, :cond_1

    .line 38
    .line 39
    const p0, 0x6e04f806

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 43
    .line 44
    .line 45
    invoke-static {p2, p1, v3}, Lq0/W0;->d(LH0/h;Lz0/n;I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const v0, 0x6e05088c

    .line 53
    .line 54
    .line 55
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 56
    .line 57
    .line 58
    invoke-static {p2, p0, p1, v3}, Lq0/W0;->a(LH0/h;LH0/h;Lz0/n;I)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1}, Lz0/n;->J()V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    invoke-interface {p1}, Lz0/n;->I()V

    .line 66
    .line 67
    .line 68
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_0
    and-int/lit8 v0, p2, 0x3

    .line 72
    .line 73
    const/4 v1, 0x2

    .line 74
    const/4 v2, 0x1

    .line 75
    if-eq v0, v1, :cond_3

    .line 76
    .line 77
    move v0, v2

    .line 78
    goto :goto_2

    .line 79
    :cond_3
    const/4 v0, 0x0

    .line 80
    :goto_2
    and-int/2addr p2, v2

    .line 81
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    if-eqz p2, :cond_8

    .line 86
    .line 87
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 88
    .line 89
    sget v0, Lq0/k;->a:F

    .line 90
    .line 91
    sget v1, Lq0/k;->b:F

    .line 92
    .line 93
    invoke-static {p2, v0, v1}, LS/f1;->a(LO0/i;FF)LO0/i;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    iget-object v0, p0, LW/w0;->c:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v0, LS/R0;

    .line 100
    .line 101
    invoke-static {p2, v0}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    sget-object v0, LS/e;->e:LS/e$c;

    .line 106
    .line 107
    sget-object v1, LO0/c$a;->k:LO0/e$b;

    .line 108
    .line 109
    const/16 v2, 0x36

    .line 110
    .line 111
    invoke-static {v0, v1, p1, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-interface {p1}, Lz0/n;->K()I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 128
    .line 129
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 133
    .line 134
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    if-eqz v4, :cond_7

    .line 139
    .line 140
    invoke-interface {p1}, Lz0/n;->G()V

    .line 141
    .line 142
    .line 143
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 144
    .line 145
    .line 146
    move-result v4

    .line 147
    if-eqz v4, :cond_4

    .line 148
    .line 149
    invoke-interface {p1, v3}, Lz0/n;->H(Loi/a;)V

    .line 150
    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_4
    invoke-interface {p1}, Lz0/n;->r()V

    .line 154
    .line 155
    .line 156
    :goto_3
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 157
    .line 158
    invoke-static {v0, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 159
    .line 160
    .line 161
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 162
    .line 163
    invoke-static {v2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 164
    .line 165
    .line 166
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 167
    .line 168
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    if-nez v2, :cond_5

    .line 173
    .line 174
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    if-nez v2, :cond_6

    .line 187
    .line 188
    :cond_5
    invoke-static {v1, p1, v1, v0}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 189
    .line 190
    .line 191
    :cond_6
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 192
    .line 193
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 194
    .line 195
    .line 196
    sget-object p2, LS/c1;->a:LS/c1;

    .line 197
    .line 198
    const/4 v0, 0x6

    .line 199
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    iget-object p0, p0, LW/w0;->b:LH0/h;

    .line 204
    .line 205
    invoke-virtual {p0, p2, p1, v0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    invoke-interface {p1}, Lz0/n;->u()V

    .line 209
    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 213
    .line 214
    .line 215
    const/4 p0, 0x0

    .line 216
    throw p0

    .line 217
    :cond_8
    invoke-interface {p1}, Lz0/n;->I()V

    .line 218
    .line 219
    .line 220
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
    .line 222
    return-object p0

    .line 223
    :pswitch_1
    and-int/lit8 v0, p2, 0x3

    .line 224
    .line 225
    const/4 v1, 0x2

    .line 226
    const/4 v2, 0x0

    .line 227
    const/4 v3, 0x1

    .line 228
    if-eq v0, v1, :cond_9

    .line 229
    .line 230
    move v0, v3

    .line 231
    goto :goto_5

    .line 232
    :cond_9
    move v0, v2

    .line 233
    :goto_5
    and-int/2addr p2, v3

    .line 234
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 235
    .line 236
    .line 237
    move-result p2

    .line 238
    if-eqz p2, :cond_a

    .line 239
    .line 240
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    iget-object v0, p0, LW/w0;->b:LH0/h;

    .line 245
    .line 246
    iget-object p0, p0, LW/w0;->c:Ljava/lang/Object;

    .line 247
    .line 248
    check-cast p0, LW/v0;

    .line 249
    .line 250
    invoke-virtual {v0, p0, p1, p2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    goto :goto_6

    .line 254
    :cond_a
    invoke-interface {p1}, Lz0/n;->I()V

    .line 255
    .line 256
    .line 257
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    .line 259
    return-object p0

    .line 260
    nop

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
