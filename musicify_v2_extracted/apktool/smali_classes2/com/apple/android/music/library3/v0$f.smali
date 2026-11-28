.class public final Lcom/apple/android/music/library3/v0$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/v0;->j(LQ7/e;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:LQ7/e;


# direct methods
.method public constructor <init>(LQ7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/v0$f;->a:LQ7/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    check-cast p3, LU1/n;

    .line 104
    .line 105
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    if-ne v2, v1, :cond_4

    .line 110
    .line 111
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 112
    .line 113
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-interface {p2, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_4
    check-cast v2, Lz0/t0;

    .line 121
    .line 122
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    if-ne v3, v1, :cond_5

    .line 127
    .line 128
    new-instance v3, LU1/q;

    .line 129
    .line 130
    invoke-direct {v3, p3}, LU1/q;-><init>(LU1/n;)V

    .line 131
    .line 132
    .line 133
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_5
    check-cast v3, LU1/q;

    .line 137
    .line 138
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v4

    .line 142
    if-ne v4, v1, :cond_6

    .line 143
    .line 144
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    sget-object v5, Lz0/v0;->a:Lz0/v0;

    .line 147
    .line 148
    new-instance v6, Lz0/C0;

    .line 149
    .line 150
    invoke-direct {v6, v4, v5}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 151
    .line 152
    .line 153
    invoke-interface {p2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    move-object v4, v6

    .line 157
    :cond_6
    check-cast v4, Lz0/t0;

    .line 158
    .line 159
    invoke-interface {p2, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    const/16 v6, 0x101

    .line 164
    .line 165
    invoke-interface {p2, v6}, Lz0/n;->e(I)Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    or-int/2addr v5, v6

    .line 170
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v6

    .line 174
    if-nez v5, :cond_7

    .line 175
    .line 176
    if-ne v6, v1, :cond_8

    .line 177
    .line 178
    :cond_7
    new-instance v6, Lcom/apple/android/music/library3/I0;

    .line 179
    .line 180
    invoke-direct {v6, v4, v0, v3, v2}, Lcom/apple/android/music/library3/I0;-><init>(Lz0/t0;LU1/F;LU1/q;Lz0/t0;)V

    .line 181
    .line 182
    .line 183
    invoke-interface {p2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    :cond_8
    check-cast v6, Lm1/a0;

    .line 187
    .line 188
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    if-ne v5, v1, :cond_9

    .line 193
    .line 194
    new-instance v5, Lcom/apple/android/music/library3/J0;

    .line 195
    .line 196
    invoke-direct {v5, v2, v3}, Lcom/apple/android/music/library3/J0;-><init>(Lz0/t0;LU1/q;)V

    .line 197
    .line 198
    .line 199
    invoke-interface {p2, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    :cond_9
    check-cast v5, Loi/a;

    .line 203
    .line 204
    invoke-interface {p2, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    if-nez v2, :cond_a

    .line 213
    .line 214
    if-ne v3, v1, :cond_b

    .line 215
    .line 216
    :cond_a
    new-instance v3, LH/e0;

    .line 217
    .line 218
    const/4 v1, 0x1

    .line 219
    invoke-direct {v3, v0, v1}, LH/e0;-><init>(Ljava/lang/Object;I)V

    .line 220
    .line 221
    .line 222
    invoke-interface {p2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    :cond_b
    check-cast v3, Loi/l;

    .line 226
    .line 227
    const/4 v0, 0x0

    .line 228
    invoke-static {p1, v0, v3}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    new-instance v0, Lcom/apple/android/music/library3/K0;

    .line 233
    .line 234
    iget-object p0, p0, Lcom/apple/android/music/library3/v0$f;->a:LQ7/e;

    .line 235
    .line 236
    invoke-direct {v0, v4, p3, v5, p0}, Lcom/apple/android/music/library3/K0;-><init>(Lz0/t0;LU1/n;Loi/a;LQ7/e;)V

    .line 237
    .line 238
    .line 239
    const p0, 0x478ef317

    .line 240
    .line 241
    .line 242
    const/4 p3, 0x1

    .line 243
    invoke-static {p0, p3, v0, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    const/16 p3, 0x30

    .line 248
    .line 249
    invoke-static {p1, p0, v6, p2, p3}, Lm1/L;->a(LO0/i;LH0/h;Lm1/a0;Lz0/n;I)V

    .line 250
    .line 251
    .line 252
    invoke-interface {p2}, Lz0/n;->J()V

    .line 253
    .line 254
    .line 255
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 256
    .line 257
    return-object p0
.end method
