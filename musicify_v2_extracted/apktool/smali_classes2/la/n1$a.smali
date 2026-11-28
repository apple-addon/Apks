.class public final Lla/n1$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/n1;->d(Lla/U0;Lla/a;ZLoi/a;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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

.field public final synthetic b:Z

.field public final synthetic c:Lla/U0;

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZZLla/U0;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lla/U0;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lla/n1$a;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lla/n1$a;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lla/n1$a;->c:Lla/U0;

    .line 9
    .line 10
    iput-object p4, p0, Lla/n1$a;->d:Loi/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v10, p1

    .line 2
    check-cast v10, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v10}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v10}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_6

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 28
    .line 29
    invoke-interface {v10, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Lbc/a;

    .line 34
    .line 35
    iget-wide v0, p1, Lbc/a;->p:J

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    invoke-static {v0, v1, v10, p1}, LRb/a;->a(JLz0/n;I)J

    .line 39
    .line 40
    .line 41
    move-result-wide v1

    .line 42
    const v0, -0x2eb97e1d

    .line 43
    .line 44
    .line 45
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    iget-boolean v0, p0, Lla/n1$a;->a:Z

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    sget v3, Lla/n1;->b:F

    .line 53
    .line 54
    new-instance v4, LO1/f;

    .line 55
    .line 56
    invoke-direct {v4, v3}, LO1/f;-><init>(F)V

    .line 57
    .line 58
    .line 59
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 60
    .line 61
    invoke-interface {v10, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Landroid/content/res/Configuration;

    .line 66
    .line 67
    iget v3, v3, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 68
    .line 69
    int-to-float v3, v3

    .line 70
    sget v5, Lla/n1;->c:F

    .line 71
    .line 72
    int-to-float p2, p2

    .line 73
    mul-float/2addr v5, p2

    .line 74
    sub-float/2addr v3, v5

    .line 75
    new-instance p2, LO1/f;

    .line 76
    .line 77
    invoke-direct {p2, v3}, LO1/f;-><init>(F)V

    .line 78
    .line 79
    .line 80
    invoke-static {v4, p2}, Lcom/apple/android/music/library3/librarypin/o;->k(LO1/f;Ljava/lang/Comparable;)Ljava/lang/Comparable;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    check-cast p2, LO1/f;

    .line 85
    .line 86
    iget p2, p2, LO1/f;->a:F

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    const/high16 p2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 90
    .line 91
    :goto_1
    invoke-interface {v10}, Lz0/n;->J()V

    .line 92
    .line 93
    .line 94
    new-instance v3, Lla/m1;

    .line 95
    .line 96
    invoke-direct {v3, p2}, Lla/m1;-><init>(F)V

    .line 97
    .line 98
    .line 99
    const v4, 0x13a782c0

    .line 100
    .line 101
    .line 102
    const/4 v5, 0x1

    .line 103
    invoke-static {v4, v5, v3, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    move v3, v0

    .line 108
    iget-object v0, p0, Lla/n1$a;->c:Lla/U0;

    .line 109
    .line 110
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 111
    .line 112
    const/4 v7, 0x0

    .line 113
    iget-boolean v8, p0, Lla/n1$a;->b:Z

    .line 114
    .line 115
    if-eqz v3, :cond_4

    .line 116
    .line 117
    const v3, 0x579aa833

    .line 118
    .line 119
    .line 120
    invoke-interface {v10, v3}, Lz0/n;->P(I)V

    .line 121
    .line 122
    .line 123
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 124
    .line 125
    invoke-interface {v10, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    check-cast v3, Lbc/f;

    .line 130
    .line 131
    iget-object v3, v3, Lbc/f;->a:La0/g;

    .line 132
    .line 133
    sget v5, Lla/n1;->a:F

    .line 134
    .line 135
    invoke-static {v4, v5}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    invoke-static {v4, p2}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    if-eqz v8, :cond_3

    .line 144
    .line 145
    int-to-float p1, p1

    .line 146
    new-instance v4, LS/T0;

    .line 147
    .line 148
    invoke-direct {v4, p1, p1, p1, p1}, LS/T0;-><init>(FFFF)V

    .line 149
    .line 150
    .line 151
    :goto_2
    move-object v9, v4

    .line 152
    goto :goto_3

    .line 153
    :cond_3
    sget p1, Lw0/k6;->a:F

    .line 154
    .line 155
    sget v4, Lla/n1;->e:F

    .line 156
    .line 157
    add-float/2addr p1, v4

    .line 158
    const/16 v4, 0xd

    .line 159
    .line 160
    invoke-static {v7, p1, v7, v7, v4}, LS/O0;->b(FFFFI)LS/T0;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    goto :goto_2

    .line 165
    :goto_3
    const p1, 0x7f08081c

    .line 166
    .line 167
    .line 168
    const/16 v4, 0x36

    .line 169
    .line 170
    invoke-static {p1, v10, v4}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 171
    .line 172
    .line 173
    move-result-object v7

    .line 174
    iget-object v8, p0, Lla/n1$a;->d:Loi/a;

    .line 175
    .line 176
    const v11, 0x36000

    .line 177
    .line 178
    .line 179
    move-object v4, v3

    .line 180
    move-object v3, p2

    .line 181
    invoke-static/range {v0 .. v11}, Lla/n1;->c(Lla/U0;JLO0/i;La0/g;FLH0/h;Lb1/d;Loi/a;LS/T0;Lz0/n;I)V

    .line 182
    .line 183
    .line 184
    invoke-interface {v10}, Lz0/n;->J()V

    .line 185
    .line 186
    .line 187
    goto :goto_6

    .line 188
    :cond_4
    const p2, 0x57ad18eb

    .line 189
    .line 190
    .line 191
    invoke-interface {v10, p2}, Lz0/n;->P(I)V

    .line 192
    .line 193
    .line 194
    const/high16 p2, 0x3f800000    # 1.0f

    .line 195
    .line 196
    invoke-static {v4, p2}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    sget-object p2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 201
    .line 202
    invoke-interface {v10, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object p2

    .line 206
    check-cast p2, Landroid/content/res/Configuration;

    .line 207
    .line 208
    iget p2, p2, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 209
    .line 210
    int-to-float p2, p2

    .line 211
    const/16 v4, 0x30

    .line 212
    .line 213
    if-eqz v8, :cond_5

    .line 214
    .line 215
    const p1, 0x57b9f87c

    .line 216
    .line 217
    .line 218
    invoke-interface {v10, p1}, Lz0/n;->P(I)V

    .line 219
    .line 220
    .line 221
    sget-object p1, LSb/v;->a:LSb/v;

    .line 222
    .line 223
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    invoke-static {v7, v10, v4, v5}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    invoke-interface {v10}, Lz0/n;->J()V

    .line 231
    .line 232
    .line 233
    :goto_4
    move-object v9, p1

    .line 234
    goto :goto_5

    .line 235
    :cond_5
    const v8, 0x57bb5292

    .line 236
    .line 237
    .line 238
    invoke-interface {v10, v8}, Lz0/n;->P(I)V

    .line 239
    .line 240
    .line 241
    sget-object v8, LSb/v;->a:LSb/v;

    .line 242
    .line 243
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    invoke-static {p1, v10, v4, v5}, LSb/v;->g(ZLz0/n;II)LS/T0;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    sget v8, Lla/n1;->e:F

    .line 251
    .line 252
    iget p1, p1, LS/T0;->c:F

    .line 253
    .line 254
    add-float/2addr p1, v8

    .line 255
    invoke-static {v7, v10, v4, v5}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    iget v4, v4, LS/T0;->e:F

    .line 260
    .line 261
    const/4 v5, 0x5

    .line 262
    invoke-static {v7, p1, v7, v4, v5}, LS/O0;->b(FFFFI)LS/T0;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    invoke-interface {v10}, Lz0/n;->J()V

    .line 267
    .line 268
    .line 269
    goto :goto_4

    .line 270
    :goto_5
    const/4 v7, 0x0

    .line 271
    iget-object v8, p0, Lla/n1$a;->d:Loi/a;

    .line 272
    .line 273
    const/4 v4, 0x0

    .line 274
    const v11, 0x1b0d80

    .line 275
    .line 276
    .line 277
    move v5, p2

    .line 278
    invoke-static/range {v0 .. v11}, Lla/n1;->c(Lla/U0;JLO0/i;La0/g;FLH0/h;Lb1/d;Loi/a;LS/T0;Lz0/n;I)V

    .line 279
    .line 280
    .line 281
    invoke-interface {v10}, Lz0/n;->J()V

    .line 282
    .line 283
    .line 284
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 285
    .line 286
    return-object p0
.end method
