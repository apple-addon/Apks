.class public final Landroidx/compose/ui/platform/a$a;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lt1/a;
.implements Lo1/G0;
.implements Lk1/a;
.implements Lg1/f;
.implements Lo1/B;
.implements Lo1/L0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/platform/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final L:Landroidx/compose/ui/platform/a$a$c;

.field public final synthetic M:Landroidx/compose/ui/platform/a;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/a$a;->M:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroidx/compose/ui/platform/a$a$c;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/a$a$c;-><init>(Landroidx/compose/ui/platform/a$a;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Landroidx/compose/ui/platform/a$a;->L:Landroidx/compose/ui/platform/a$a$c;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final O0(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final Y1(Lo1/d0;Lt1/b;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, Lo1/d0;->I(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p2}, Lt1/b;->invoke()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, LU0/d;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1, v0, v1}, LU0/d;->k(J)LU0/d;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    if-eqz p1, :cond_1

    .line 22
    .line 23
    new-instance p2, Landroid/graphics/Rect;

    .line 24
    .line 25
    iget p3, p1, LU0/d;->a:F

    .line 26
    .line 27
    float-to-int p3, p3

    .line 28
    iget v0, p1, LU0/d;->b:F

    .line 29
    .line 30
    float-to-int v0, v0

    .line 31
    iget v1, p1, LU0/d;->c:F

    .line 32
    .line 33
    float-to-int v1, v1

    .line 34
    iget p1, p1, LU0/d;->d:F

    .line 35
    .line 36
    float-to-int p1, p1

    .line 37
    invoke-direct {p2, p3, v0, v1, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    iget-object p0, p0, Landroidx/compose/ui/platform/a$a;->M:Landroidx/compose/ui/platform/a;

    .line 42
    .line 43
    invoke-virtual {p0, p2, p1}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;Z)Z

    .line 44
    .line 45
    .line 46
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    return-object p0
.end method

.method public final g1(Landroid/view/KeyEvent;)Z
    .locals 7

    .line 1
    sget-object v0, LT0/k;->a:[I

    .line 2
    .line 3
    invoke-static {p1}, Lg1/c;->i(Landroid/view/KeyEvent;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-wide v2, Lg1/a;->b:J

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lg1/a;->a(JJ)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x1

    .line 14
    const/4 v4, 0x2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    new-instance v0, LT0/g;

    .line 18
    .line 19
    invoke-direct {v0, v4}, LT0/g;-><init>(I)V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_0
    sget-wide v5, Lg1/a;->c:J

    .line 25
    .line 26
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    new-instance v0, LT0/g;

    .line 33
    .line 34
    invoke-direct {v0, v3}, LT0/g;-><init>(I)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_5

    .line 38
    .line 39
    :cond_1
    sget-wide v5, Lg1/a;->p:J

    .line 40
    .line 41
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_3

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    move v0, v4

    .line 54
    goto :goto_0

    .line 55
    :cond_2
    move v0, v3

    .line 56
    :goto_0
    new-instance v1, LT0/g;

    .line 57
    .line 58
    invoke-direct {v1, v0}, LT0/g;-><init>(I)V

    .line 59
    .line 60
    .line 61
    move-object v0, v1

    .line 62
    goto/16 :goto_5

    .line 63
    .line 64
    :cond_3
    sget-wide v5, Lg1/a;->g:J

    .line 65
    .line 66
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_4

    .line 71
    .line 72
    new-instance v0, LT0/g;

    .line 73
    .line 74
    const/4 v1, 0x4

    .line 75
    invoke-direct {v0, v1}, LT0/g;-><init>(I)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_5

    .line 79
    .line 80
    :cond_4
    sget-wide v5, Lg1/a;->f:J

    .line 81
    .line 82
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    new-instance v0, LT0/g;

    .line 89
    .line 90
    const/4 v1, 0x3

    .line 91
    invoke-direct {v0, v1}, LT0/g;-><init>(I)V

    .line 92
    .line 93
    .line 94
    goto/16 :goto_5

    .line 95
    .line 96
    :cond_5
    sget-wide v5, Lg1/a;->d:J

    .line 97
    .line 98
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-nez v2, :cond_d

    .line 103
    .line 104
    sget-wide v5, Lg1/a;->C:J

    .line 105
    .line 106
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_6

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_6
    sget-wide v5, Lg1/a;->e:J

    .line 114
    .line 115
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-nez v2, :cond_c

    .line 120
    .line 121
    sget-wide v5, Lg1/a;->D:J

    .line 122
    .line 123
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_7

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_7
    sget-wide v5, Lg1/a;->h:J

    .line 131
    .line 132
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    if-nez v2, :cond_b

    .line 137
    .line 138
    sget-wide v5, Lg1/a;->r:J

    .line 139
    .line 140
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    if-nez v2, :cond_b

    .line 145
    .line 146
    sget-wide v5, Lg1/a;->E:J

    .line 147
    .line 148
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_8

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_8
    sget-wide v5, Lg1/a;->a:J

    .line 156
    .line 157
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-nez v2, :cond_a

    .line 162
    .line 163
    sget-wide v5, Lg1/a;->u:J

    .line 164
    .line 165
    invoke-static {v0, v1, v5, v6}, Lg1/a;->a(JJ)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_9

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_9
    const/4 v0, 0x0

    .line 173
    goto :goto_5

    .line 174
    :cond_a
    :goto_1
    new-instance v0, LT0/g;

    .line 175
    .line 176
    const/16 v1, 0x8

    .line 177
    .line 178
    invoke-direct {v0, v1}, LT0/g;-><init>(I)V

    .line 179
    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_b
    :goto_2
    new-instance v0, LT0/g;

    .line 183
    .line 184
    const/4 v1, 0x7

    .line 185
    invoke-direct {v0, v1}, LT0/g;-><init>(I)V

    .line 186
    .line 187
    .line 188
    goto :goto_5

    .line 189
    :cond_c
    :goto_3
    new-instance v0, LT0/g;

    .line 190
    .line 191
    const/4 v1, 0x6

    .line 192
    invoke-direct {v0, v1}, LT0/g;-><init>(I)V

    .line 193
    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_d
    :goto_4
    new-instance v0, LT0/g;

    .line 197
    .line 198
    const/4 v1, 0x5

    .line 199
    invoke-direct {v0, v1}, LT0/g;-><init>(I)V

    .line 200
    .line 201
    .line 202
    :goto_5
    const/4 v1, 0x0

    .line 203
    if-eqz v0, :cond_15

    .line 204
    .line 205
    invoke-static {p1}, Lg1/c;->j(Landroid/view/KeyEvent;)I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    if-ne p1, v4, :cond_15

    .line 210
    .line 211
    iget-object p0, p0, Landroidx/compose/ui/platform/a$a;->M:Landroidx/compose/ui/platform/a;

    .line 212
    .line 213
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getFocusOwner()LT0/r;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    invoke-interface {p1}, LT0/r;->f()LT0/J;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    iget v2, v0, LT0/g;->a:I

    .line 222
    .line 223
    if-eqz p1, :cond_e

    .line 224
    .line 225
    iget-boolean p1, p1, LT0/J;->L:Z

    .line 226
    .line 227
    if-ne p1, v3, :cond_e

    .line 228
    .line 229
    invoke-virtual {p0, v2}, Landroidx/compose/ui/platform/a;->z(I)Z

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    if-eqz p1, :cond_e

    .line 234
    .line 235
    goto :goto_7

    .line 236
    :cond_e
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getEmbeddedViewFocusRect()LU0/d;

    .line 237
    .line 238
    .line 239
    move-result-object p1

    .line 240
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getFocusOwner()LT0/r;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    new-instance v6, Landroidx/compose/ui/platform/a$a$b;

    .line 245
    .line 246
    invoke-direct {v6, v0}, Landroidx/compose/ui/platform/a$a$b;-><init>(LT0/g;)V

    .line 247
    .line 248
    .line 249
    invoke-interface {v5, v2, p1, v6}, LT0/r;->b(ILU0/d;Loi/l;)Ljava/lang/Boolean;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    if-eqz p1, :cond_f

    .line 254
    .line 255
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 256
    .line 257
    .line 258
    move-result p1

    .line 259
    goto :goto_6

    .line 260
    :cond_f
    move p1, v3

    .line 261
    :goto_6
    if-eqz p1, :cond_10

    .line 262
    .line 263
    :goto_7
    return v3

    .line 264
    :cond_10
    if-ne v2, v3, :cond_11

    .line 265
    .line 266
    goto :goto_8

    .line 267
    :cond_11
    if-ne v2, v4, :cond_12

    .line 268
    .line 269
    goto :goto_8

    .line 270
    :cond_12
    move v3, v1

    .line 271
    :goto_8
    if-eqz v3, :cond_15

    .line 272
    .line 273
    invoke-static {v2}, LT0/k;->c(I)Ljava/lang/Integer;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    if-eqz p1, :cond_13

    .line 278
    .line 279
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 280
    .line 281
    .line 282
    move-result v4

    .line 283
    :cond_13
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    const-string v3, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 292
    .line 293
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    check-cast v0, Landroid/view/ViewGroup;

    .line 297
    .line 298
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getView()Landroid/view/View;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    invoke-virtual {p1, v0, v3, v4}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    if-eqz p1, :cond_14

    .line 307
    .line 308
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result p1

    .line 312
    if-eqz p1, :cond_15

    .line 313
    .line 314
    :cond_14
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->getFocusOwner()LT0/r;

    .line 315
    .line 316
    .line 317
    move-result-object p0

    .line 318
    invoke-interface {p0, v2}, LT0/r;->p(I)Z

    .line 319
    .line 320
    .line 321
    move-result p0

    .line 322
    return p0

    .line 323
    :cond_15
    return v1
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 6

    .line 1
    invoke-interface {p2, p3, p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    iget v1, p2, Lm1/y0;->a:I

    .line 6
    .line 7
    iget v2, p2, Lm1/y0;->b:I

    .line 8
    .line 9
    new-instance v5, Landroidx/compose/ui/platform/a$a$a;

    .line 10
    .line 11
    invoke-direct {v5, p2}, Landroidx/compose/ui/platform/a$a$a;-><init>(Lm1/y0;)V

    .line 12
    .line 13
    .line 14
    sget-object v3, Lbi/y;->a:Lbi/y;

    .line 15
    .line 16
    iget-object v4, p0, Landroidx/compose/ui/platform/a$a;->L:Landroidx/compose/ui/platform/a$a$c;

    .line 17
    .line 18
    move-object v0, p1

    .line 19
    invoke-interface/range {v0 .. v5}, Lm1/d0;->e2(IILjava/util/Map;Landroidx/compose/ui/platform/a$a$c;Loi/l;)Lm1/b0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public final x()Ljava/lang/Object;
    .locals 0

    .line 1
    const-string p0, "androidx.compose.ui.layout.WindowInsetsRulers"

    .line 2
    .line 3
    return-object p0
.end method
