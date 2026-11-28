.class public final Lqc/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/z;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:F

.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Lmc/O$c;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmc/O$c;ZZZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lqc/k;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, Lqc/k;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p1, p0, Lqc/k;->c:F

    .line 9
    .line 10
    iput-boolean p6, p0, Lqc/k;->d:Z

    .line 11
    .line 12
    iput-object p4, p0, Lqc/k;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-boolean p7, p0, Lqc/k;->f:Z

    .line 15
    .line 16
    iput-boolean p8, p0, Lqc/k;->g:Z

    .line 17
    .line 18
    iput-object p5, p0, Lqc/k;->h:Lmc/O$c;

    .line 19
    .line 20
    iput-boolean p9, p0, Lqc/k;->j:Z

    .line 21
    .line 22
    iput-boolean p10, p0, Lqc/k;->k:Z

    .line 23
    .line 24
    iput-boolean p11, p0, Lqc/k;->l:Z

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lg3/z;

    .line 6
    .line 7
    move-object/from16 v8, p2

    .line 8
    .line 9
    check-cast v8, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const-string v2, "$this$Row"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v2, LX2/j;->b:Lz0/E1;

    .line 24
    .line 25
    invoke-interface {v8, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroid/content/Context;

    .line 30
    .line 31
    const v3, 0x15f35bd9

    .line 32
    .line 33
    .line 34
    invoke-interface {v8, v3}, Lz0/n;->P(I)V

    .line 35
    .line 36
    .line 37
    iget-object v11, v0, Lqc/k;->a:Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {v8, v11}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 50
    .line 51
    if-ne v4, v3, :cond_2

    .line 52
    .line 53
    :cond_0
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-lez v3, :cond_1

    .line 58
    .line 59
    sget-object v3, Lmc/O;->a:Lmc/O;

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {v2}, Lmc/O;->g(Landroid/content/Context;)Landroid/content/Intent;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    :goto_0
    move-object v4, v3

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    sget-object v3, Lmc/O;->a:Lmc/O;

    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    const-string v3, "context"

    .line 76
    .line 77
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    new-instance v3, Landroid/content/Intent;

    .line 81
    .line 82
    const-class v4, Lcom/apple/android/music/common/MainActivity;

    .line 83
    .line 84
    invoke-direct {v3, v2, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :goto_1
    invoke-interface {v8, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    move-object v13, v4

    .line 92
    check-cast v13, Landroid/content/Intent;

    .line 93
    .line 94
    invoke-interface {v8}, Lz0/n;->J()V

    .line 95
    .line 96
    .line 97
    iget-object v3, v0, Lqc/k;->b:Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 100
    .line 101
    .line 102
    move-result v4

    .line 103
    if-nez v4, :cond_3

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    :cond_3
    move-object v4, v3

    .line 107
    sget v3, Lqc/s;->c:F

    .line 108
    .line 109
    sget-object v12, LX2/s$a;->a:LX2/s$a;

    .line 110
    .line 111
    invoke-static {v13}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-static {v12, v5}, LG4/L;->b(LX2/s;LY2/a;)LX2/s;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    const v6, 0x7f140228

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    new-instance v6, LO1/f;

    .line 127
    .line 128
    invoke-direct {v6, v3}, LO1/f;-><init>(F)V

    .line 129
    .line 130
    .line 131
    const/16 v9, 0x6c00

    .line 132
    .line 133
    const/4 v10, 0x0

    .line 134
    iget v3, v0, Lqc/k;->c:F

    .line 135
    .line 136
    move-object v2, v5

    .line 137
    const v5, 0x7f08078a

    .line 138
    .line 139
    .line 140
    invoke-static/range {v2 .. v10}, Lpc/I;->b(LX2/s;FLjava/lang/String;ILO1/f;Ljava/lang/String;Lz0/n;II)V

    .line 141
    .line 142
    .line 143
    iget-boolean v2, v0, Lqc/k;->d:Z

    .line 144
    .line 145
    if-eqz v2, :cond_4

    .line 146
    .line 147
    const v2, -0x577cd283

    .line 148
    .line 149
    .line 150
    invoke-interface {v8, v2}, Lz0/n;->P(I)V

    .line 151
    .line 152
    .line 153
    invoke-static {v12}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-interface {v1, v2}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    invoke-static {v13}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    iget-object v3, v0, Lqc/k;->e:Ljava/lang/String;

    .line 166
    .line 167
    const/4 v4, 0x1

    .line 168
    iget-boolean v5, v0, Lqc/k;->f:Z

    .line 169
    .line 170
    const/16 v9, 0x180

    .line 171
    .line 172
    move-object v2, v11

    .line 173
    invoke-static/range {v2 .. v9}, Lqc/r;->a(Ljava/lang/String;Ljava/lang/String;ZZLX2/s;La3/m;Lz0/n;I)V

    .line 174
    .line 175
    .line 176
    invoke-static {v12}, Lg3/B;->a(LX2/s;)LX2/s;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-interface {v1, v2}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 181
    .line 182
    .line 183
    move-result-object v7

    .line 184
    iget-boolean v5, v0, Lqc/k;->k:Z

    .line 185
    .line 186
    iget-boolean v6, v0, Lqc/k;->l:Z

    .line 187
    .line 188
    iget-boolean v2, v0, Lqc/k;->g:Z

    .line 189
    .line 190
    iget-object v3, v0, Lqc/k;->h:Lmc/O$c;

    .line 191
    .line 192
    iget-boolean v4, v0, Lqc/k;->j:Z

    .line 193
    .line 194
    const/4 v9, 0x0

    .line 195
    invoke-static/range {v2 .. v9}, Lqc/r;->c(ZLmc/O$c;ZZZLX2/s;Lz0/n;I)V

    .line 196
    .line 197
    .line 198
    invoke-interface {v8}, Lz0/n;->J()V

    .line 199
    .line 200
    .line 201
    goto :goto_2

    .line 202
    :cond_4
    move-object v2, v11

    .line 203
    const v1, -0x576fe1c0    # -1.600033E-14f

    .line 204
    .line 205
    .line 206
    invoke-interface {v8, v1}, Lz0/n;->P(I)V

    .line 207
    .line 208
    .line 209
    invoke-static {v12}, Lg3/B;->a(LX2/s;)LX2/s;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    new-instance v9, Lqc/j;

    .line 214
    .line 215
    iget-boolean v3, v0, Lqc/k;->k:Z

    .line 216
    .line 217
    iget-boolean v4, v0, Lqc/k;->l:Z

    .line 218
    .line 219
    iget-object v11, v0, Lqc/k;->e:Ljava/lang/String;

    .line 220
    .line 221
    iget-boolean v12, v0, Lqc/k;->f:Z

    .line 222
    .line 223
    iget-boolean v14, v0, Lqc/k;->g:Z

    .line 224
    .line 225
    iget-object v15, v0, Lqc/k;->h:Lmc/O$c;

    .line 226
    .line 227
    iget-boolean v0, v0, Lqc/k;->j:Z

    .line 228
    .line 229
    move/from16 v16, v0

    .line 230
    .line 231
    move-object v10, v2

    .line 232
    move/from16 v17, v3

    .line 233
    .line 234
    move/from16 v18, v4

    .line 235
    .line 236
    invoke-direct/range {v9 .. v18}, Lqc/j;-><init>(Ljava/lang/String;Ljava/lang/String;ZLandroid/content/Intent;ZLmc/O$c;ZZZ)V

    .line 237
    .line 238
    .line 239
    const v0, 0x3ae6652a

    .line 240
    .line 241
    .line 242
    const/4 v2, 0x1

    .line 243
    invoke-static {v0, v2, v9, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 244
    .line 245
    .line 246
    move-result-object v5

    .line 247
    const/16 v7, 0xc00

    .line 248
    .line 249
    move-object v6, v8

    .line 250
    const/4 v8, 0x6

    .line 251
    const/4 v3, 0x0

    .line 252
    const/4 v4, 0x0

    .line 253
    move-object v2, v1

    .line 254
    invoke-static/range {v2 .. v8}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 255
    .line 256
    .line 257
    move-object v8, v6

    .line 258
    invoke-interface {v8}, Lz0/n;->J()V

    .line 259
    .line 260
    .line 261
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 262
    .line 263
    return-object v0
.end method
