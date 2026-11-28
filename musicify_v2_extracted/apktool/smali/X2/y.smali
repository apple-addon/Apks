.class public final synthetic LX2/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LX2/y;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget p0, p0, LX2/y;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    and-int/lit8 p2, p0, 0x3

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v2, 0x2

    .line 22
    const/4 v3, 0x1

    .line 23
    if-eq p2, v2, :cond_0

    .line 24
    .line 25
    move v0, v3

    .line 26
    :cond_0
    and-int/2addr p0, v3

    .line 27
    invoke-interface {p1, p0, v0}, Lz0/n;->s(IZ)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_5

    .line 32
    .line 33
    sget p0, Lq0/c0;->a:F

    .line 34
    .line 35
    sget v3, Lq0/c0;->c:F

    .line 36
    .line 37
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    const/16 v7, 0xa

    .line 42
    .line 43
    move v5, v3

    .line 44
    invoke-static/range {v2 .. v7}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sget-object p2, LO0/c$a;->k:LO0/e$b;

    .line 49
    .line 50
    sget-object v0, LS/e;->a:LS/e$k;

    .line 51
    .line 52
    const/16 v2, 0x30

    .line 53
    .line 54
    invoke-static {v0, p2, p1, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-interface {p1}, Lz0/n;->K()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {p0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object v3, Lo1/g;->I:Lo1/g$a;

    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 76
    .line 77
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    if-eqz v4, :cond_4

    .line 82
    .line 83
    invoke-interface {p1}, Lz0/n;->G()V

    .line 84
    .line 85
    .line 86
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-eqz v4, :cond_1

    .line 91
    .line 92
    invoke-interface {p1, v3}, Lz0/n;->H(Loi/a;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 97
    .line 98
    .line 99
    :goto_0
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 100
    .line 101
    invoke-static {p2, v3, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 102
    .line 103
    .line 104
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 105
    .line 106
    invoke-static {v2, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 107
    .line 108
    .line 109
    sget-object p2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 110
    .line 111
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_2

    .line 116
    .line 117
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-nez v2, :cond_3

    .line 130
    .line 131
    :cond_2
    invoke-static {v0, p1, v0, p2}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 132
    .line 133
    .line 134
    :cond_3
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 135
    .line 136
    invoke-static {p0, p2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    const p0, 0xa95900b

    .line 140
    .line 141
    .line 142
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 143
    .line 144
    .line 145
    invoke-interface {p1}, Lz0/n;->J()V

    .line 146
    .line 147
    .line 148
    sget-object p0, LL1/c;->a:LH0/h;

    .line 149
    .line 150
    invoke-virtual {p0, p1, v1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    invoke-interface {p1}, Lz0/n;->u()V

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_4
    invoke-static {}, LNj/K;->g()V

    .line 158
    .line 159
    .line 160
    const/4 p0, 0x0

    .line 161
    throw p0

    .line 162
    :cond_5
    invoke-interface {p1}, Lz0/n;->I()V

    .line 163
    .line 164
    .line 165
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0

    .line 168
    :pswitch_0
    check-cast p1, Lei/e;

    .line 169
    .line 170
    check-cast p2, Lei/e$a;

    .line 171
    .line 172
    const-string p0, "acc"

    .line 173
    .line 174
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    const-string p0, "element"

    .line 178
    .line 179
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-interface {p2}, Lei/e$a;->getKey()Lei/e$b;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    invoke-interface {p1, p0}, Lei/e;->minusKey(Lei/e$b;)Lei/e;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    sget-object p1, Lei/f;->a:Lei/f;

    .line 191
    .line 192
    if-ne p0, p1, :cond_6

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_6
    sget-object v0, Lei/d$a;->a:Lei/d$a;

    .line 196
    .line 197
    invoke-interface {p0, v0}, Lei/e;->get(Lei/e$b;)Lei/e$a;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    check-cast v1, Lei/d;

    .line 202
    .line 203
    if-nez v1, :cond_7

    .line 204
    .line 205
    new-instance p1, Lei/c;

    .line 206
    .line 207
    invoke-direct {p1, p2, p0}, Lei/c;-><init>(Lei/e$a;Lei/e;)V

    .line 208
    .line 209
    .line 210
    :goto_2
    move-object p2, p1

    .line 211
    goto :goto_3

    .line 212
    :cond_7
    invoke-interface {p0, v0}, Lei/e;->minusKey(Lei/e$b;)Lei/e;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    if-ne p0, p1, :cond_8

    .line 217
    .line 218
    new-instance p0, Lei/c;

    .line 219
    .line 220
    invoke-direct {p0, v1, p2}, Lei/c;-><init>(Lei/e$a;Lei/e;)V

    .line 221
    .line 222
    .line 223
    move-object p2, p0

    .line 224
    goto :goto_3

    .line 225
    :cond_8
    new-instance p1, Lei/c;

    .line 226
    .line 227
    new-instance v0, Lei/c;

    .line 228
    .line 229
    invoke-direct {v0, p2, p0}, Lei/c;-><init>(Lei/e$a;Lei/e;)V

    .line 230
    .line 231
    .line 232
    invoke-direct {p1, v1, v0}, Lei/c;-><init>(Lei/e$a;Lei/e;)V

    .line 233
    .line 234
    .line 235
    goto :goto_2

    .line 236
    :goto_3
    return-object p2

    .line 237
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 238
    .line 239
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 240
    .line 241
    .line 242
    check-cast p2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 243
    .line 244
    const-string p0, "librarySection"

    .line 245
    .line 246
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p2}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 250
    .line 251
    .line 252
    move-result p0

    .line 253
    const-string p1, "library-section-item-"

    .line 254
    .line 255
    invoke-static {p0, p1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    return-object p0

    .line 260
    :pswitch_2
    check-cast p1, LX2/n;

    .line 261
    .line 262
    check-cast p2, LX2/s;

    .line 263
    .line 264
    iput-object p2, p1, LX2/n;->a:LX2/s;

    .line 265
    .line 266
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 267
    .line 268
    return-object p0

    .line 269
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
