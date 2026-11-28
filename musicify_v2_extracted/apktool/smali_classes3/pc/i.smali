.class public final Lpc/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:F

.field public final synthetic e:Z

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:LH0/h;

.field public final synthetic h:Lz0/t0;


# direct methods
.method public constructor <init>(ZLandroid/content/Context;Ljava/lang/String;FZLjava/lang/String;LH0/h;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lpc/i;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lpc/i;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lpc/i;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lpc/i;->d:F

    .line 11
    .line 12
    iput-boolean p5, p0, Lpc/i;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lpc/i;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lpc/i;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lpc/i;->h:Lz0/t0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    check-cast v3, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x3

    .line 16
    and-int/2addr v1, v2

    .line 17
    const/4 v8, 0x2

    .line 18
    if-ne v1, v8, :cond_1

    .line 19
    .line 20
    invoke-interface {v3}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v3}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    :goto_0
    const v1, 0x26e7b831

    .line 33
    .line 34
    .line 35
    invoke-interface {v3, v1}, Lz0/n;->P(I)V

    .line 36
    .line 37
    .line 38
    sget-object v9, LX2/s$a;->a:LX2/s$a;

    .line 39
    .line 40
    iget-boolean v1, v0, Lpc/i;->a:Z

    .line 41
    .line 42
    const/4 v10, 0x1

    .line 43
    const/4 v11, 0x0

    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    sget-object v1, Lmc/O;->a:Lmc/O;

    .line 47
    .line 48
    invoke-static {v1, v11, v2}, Lmc/O;->f(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)Landroid/content/Intent;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const v2, 0x7f1401d0

    .line 53
    .line 54
    .line 55
    iget-object v4, v0, Lpc/i;->b:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {v4, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    const v5, 0x7f14022b

    .line 66
    .line 67
    .line 68
    invoke-virtual {v4, v5, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v4, "getString(...)"

    .line 73
    .line 74
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-static {v9}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-static {v4}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 82
    .line 83
    .line 84
    move-result-object v12

    .line 85
    sget v14, Loc/b;->s:F

    .line 86
    .line 87
    const/16 v16, 0x0

    .line 88
    .line 89
    const/16 v17, 0x9

    .line 90
    .line 91
    const/4 v13, 0x0

    .line 92
    move v15, v14

    .line 93
    invoke-static/range {v12 .. v17}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    sget-object v5, Lg3/a;->d:Lg3/a;

    .line 98
    .line 99
    new-instance v6, Lpc/f;

    .line 100
    .line 101
    iget v7, v0, Lpc/i;->d:F

    .line 102
    .line 103
    invoke-direct {v6, v7, v1, v2}, Lpc/f;-><init>(FLandroid/content/Intent;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const v1, 0x59bb12f2

    .line 107
    .line 108
    .line 109
    invoke-static {v1, v10, v6, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    move-object v2, v5

    .line 114
    const/16 v5, 0x180

    .line 115
    .line 116
    const/4 v6, 0x0

    .line 117
    move-object/from16 v18, v3

    .line 118
    .line 119
    move-object v3, v1

    .line 120
    move-object v1, v4

    .line 121
    move-object/from16 v4, v18

    .line 122
    .line 123
    invoke-static/range {v1 .. v6}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 124
    .line 125
    .line 126
    move-object v3, v4

    .line 127
    :cond_2
    invoke-interface {v3}, Lz0/n;->J()V

    .line 128
    .line 129
    .line 130
    new-instance v1, Lpc/g;

    .line 131
    .line 132
    iget-object v2, v0, Lpc/i;->g:LH0/h;

    .line 133
    .line 134
    iget-boolean v4, v0, Lpc/i;->e:Z

    .line 135
    .line 136
    iget-object v5, v0, Lpc/i;->f:Ljava/lang/String;

    .line 137
    .line 138
    invoke-direct {v1, v4, v5, v2}, Lpc/g;-><init>(ZLjava/lang/String;LH0/h;)V

    .line 139
    .line 140
    .line 141
    const v2, 0x8b5dc2f

    .line 142
    .line 143
    .line 144
    invoke-static {v2, v10, v1, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    const/16 v6, 0xc00

    .line 149
    .line 150
    const/4 v7, 0x7

    .line 151
    const/4 v1, 0x0

    .line 152
    const/4 v2, 0x0

    .line 153
    move-object v5, v3

    .line 154
    const/4 v3, 0x0

    .line 155
    invoke-static/range {v1 .. v7}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 156
    .line 157
    .line 158
    move-object v3, v5

    .line 159
    iget-object v1, v0, Lpc/i;->c:Ljava/lang/String;

    .line 160
    .line 161
    if-eqz v1, :cond_4

    .line 162
    .line 163
    iget-object v0, v0, Lpc/i;->h:Lz0/t0;

    .line 164
    .line 165
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Ljava/lang/Boolean;

    .line 170
    .line 171
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    const v2, -0x6e861702

    .line 176
    .line 177
    .line 178
    invoke-interface {v3, v2}, Lz0/n;->P(I)V

    .line 179
    .line 180
    .line 181
    if-eqz v0, :cond_3

    .line 182
    .line 183
    sget-object v0, LX2/j;->e:Lz0/E1;

    .line 184
    .line 185
    invoke-interface {v3, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    check-cast v0, Lf3/a;

    .line 190
    .line 191
    iget-object v0, v0, Lf3/a;->g:Lm3/a;

    .line 192
    .line 193
    new-instance v11, LX2/f;

    .line 194
    .line 195
    new-instance v2, LX2/F;

    .line 196
    .line 197
    invoke-direct {v2, v0}, LX2/F;-><init>(Lm3/a;)V

    .line 198
    .line 199
    .line 200
    invoke-direct {v11, v2}, LX2/f;-><init>(LX2/F;)V

    .line 201
    .line 202
    .line 203
    :cond_3
    invoke-static {v9}, Lg3/B;->b(LX2/s;)LX2/s;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    new-instance v2, LX2/a;

    .line 208
    .line 209
    const v4, 0x7f080352

    .line 210
    .line 211
    .line 212
    invoke-direct {v2, v4}, LX2/a;-><init>(I)V

    .line 213
    .line 214
    .line 215
    invoke-static {v0, v2, v11, v8}, LX2/c;->a(LX2/s;LX2/E;LX2/f;I)LX2/s;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-interface {v3}, Lz0/n;->J()V

    .line 220
    .line 221
    .line 222
    invoke-static {v0}, Lg3/B;->b(LX2/s;)LX2/s;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    sget-object v2, Lg3/a;->g:Lg3/a;

    .line 227
    .line 228
    new-instance v4, Lpc/h;

    .line 229
    .line 230
    invoke-direct {v4, v1}, Lpc/h;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    const v1, -0x15a6fb17

    .line 234
    .line 235
    .line 236
    invoke-static {v1, v10, v4, v3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    const/16 v4, 0x180

    .line 241
    .line 242
    const/4 v5, 0x0

    .line 243
    move-object/from16 v18, v2

    .line 244
    .line 245
    move-object v2, v1

    .line 246
    move-object/from16 v1, v18

    .line 247
    .line 248
    invoke-static/range {v0 .. v5}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 249
    .line 250
    .line 251
    :cond_4
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 252
    .line 253
    return-object v0
.end method
