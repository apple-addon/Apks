.class public final Lcom/apple/android/music/library3/u0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU5/x;

.field public final synthetic b:LQ7/e;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/U0;


# direct methods
.method public constructor <init>(LU5/x;LQ7/e;Lcom/apple/android/music/collection/mediaapi/fragment/U0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/u0;->a:LU5/x;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/u0;->b:LQ7/e;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/u0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "$this$Card"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    const/4 p3, 0x0

    .line 37
    const/4 v0, 0x3

    .line 38
    invoke-static {p1, p3, v0}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/high16 p3, 0x3f800000    # 1.0f

    .line 43
    .line 44
    invoke-static {p1, p3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const p3, -0x3bced2e6

    .line 49
    .line 50
    .line 51
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 52
    .line 53
    .line 54
    const p3, 0xca3d8b5

    .line 55
    .line 56
    .line 57
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p2}, Lz0/n;->J()V

    .line 61
    .line 62
    .line 63
    sget-object p3, Lp1/o0;->h:Lz0/E1;

    .line 64
    .line 65
    invoke-interface {p2, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p3

    .line 69
    check-cast p3, LO1/c;

    .line 70
    .line 71
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 76
    .line 77
    if-ne v0, v1, :cond_2

    .line 78
    .line 79
    new-instance v0, LU1/F;

    .line 80
    .line 81
    invoke-direct {v0, p3}, LU1/F;-><init>(LO1/c;)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p2, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    :cond_2
    check-cast v0, LU1/F;

    .line 88
    .line 89
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    if-ne p3, v1, :cond_3

    .line 94
    .line 95
    new-instance p3, LU1/n;

    .line 96
    .line 97
    invoke-direct {p3}, LU1/n;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-interface {p2, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_3
    move-object v4, p3

    .line 104
    check-cast v4, LU1/n;

    .line 105
    .line 106
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    if-ne p3, v1, :cond_4

    .line 111
    .line 112
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-static {p3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    invoke-interface {p2, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    :cond_4
    check-cast p3, Lz0/t0;

    .line 122
    .line 123
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    if-ne v2, v1, :cond_5

    .line 128
    .line 129
    new-instance v2, LU1/q;

    .line 130
    .line 131
    invoke-direct {v2, v4}, LU1/q;-><init>(LU1/n;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    :cond_5
    check-cast v2, LU1/q;

    .line 138
    .line 139
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    if-ne v3, v1, :cond_6

    .line 144
    .line 145
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    .line 147
    sget-object v5, Lz0/v0;->a:Lz0/v0;

    .line 148
    .line 149
    new-instance v6, Lz0/C0;

    .line 150
    .line 151
    invoke-direct {v6, v3, v5}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 152
    .line 153
    .line 154
    invoke-interface {p2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    move-object v3, v6

    .line 158
    :cond_6
    check-cast v3, Lz0/t0;

    .line 159
    .line 160
    invoke-interface {p2, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    const/16 v6, 0x101

    .line 165
    .line 166
    invoke-interface {p2, v6}, Lz0/n;->e(I)Z

    .line 167
    .line 168
    .line 169
    move-result v6

    .line 170
    or-int/2addr v5, v6

    .line 171
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    if-nez v5, :cond_7

    .line 176
    .line 177
    if-ne v6, v1, :cond_8

    .line 178
    .line 179
    :cond_7
    new-instance v6, Lcom/apple/android/music/library3/q0;

    .line 180
    .line 181
    invoke-direct {v6, v3, v0, v2, p3}, Lcom/apple/android/music/library3/q0;-><init>(Lz0/t0;LU1/F;LU1/q;Lz0/t0;)V

    .line 182
    .line 183
    .line 184
    invoke-interface {p2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_8
    move-object v9, v6

    .line 188
    check-cast v9, Lm1/a0;

    .line 189
    .line 190
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    if-ne v5, v1, :cond_9

    .line 195
    .line 196
    new-instance v5, Lcom/apple/android/music/library3/r0;

    .line 197
    .line 198
    invoke-direct {v5, p3, v2}, Lcom/apple/android/music/library3/r0;-><init>(Lz0/t0;LU1/q;)V

    .line 199
    .line 200
    .line 201
    invoke-interface {p2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    :cond_9
    check-cast v5, Loi/a;

    .line 205
    .line 206
    invoke-interface {p2, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result p3

    .line 210
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v2

    .line 214
    if-nez p3, :cond_a

    .line 215
    .line 216
    if-ne v2, v1, :cond_b

    .line 217
    .line 218
    :cond_a
    new-instance v2, Lcom/apple/android/music/library3/s0;

    .line 219
    .line 220
    invoke-direct {v2, v0}, Lcom/apple/android/music/library3/s0;-><init>(LU1/F;)V

    .line 221
    .line 222
    .line 223
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_b
    check-cast v2, Loi/l;

    .line 227
    .line 228
    const/4 p3, 0x0

    .line 229
    invoke-static {p1, p3, v2}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    new-instance v2, Lcom/apple/android/music/library3/t0;

    .line 234
    .line 235
    iget-object v8, p0, Lcom/apple/android/music/library3/u0;->c:Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 236
    .line 237
    iget-object v6, p0, Lcom/apple/android/music/library3/u0;->a:LU5/x;

    .line 238
    .line 239
    iget-object v7, p0, Lcom/apple/android/music/library3/u0;->b:LQ7/e;

    .line 240
    .line 241
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/library3/t0;-><init>(Lz0/t0;LU1/n;Loi/a;LU5/x;LQ7/e;Lcom/apple/android/music/collection/mediaapi/fragment/U0;)V

    .line 242
    .line 243
    .line 244
    const p0, 0x478ef317

    .line 245
    .line 246
    .line 247
    const/4 p3, 0x1

    .line 248
    invoke-static {p0, p3, v2, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    const/16 p3, 0x30

    .line 253
    .line 254
    invoke-static {p1, p0, v9, p2, p3}, Lm1/L;->a(LO0/i;LH0/h;Lm1/a0;Lz0/n;I)V

    .line 255
    .line 256
    .line 257
    invoke-interface {p2}, Lz0/n;->J()V

    .line 258
    .line 259
    .line 260
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 261
    .line 262
    return-object p0
.end method
