.class public final Le7/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Loi/p<",
        "-",
        "Lz0/n;",
        "-",
        "Ljava/lang/Integer;",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Le7/g$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Le7/g$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Le7/g$a;->a:Le7/g$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Loi/p;

    .line 4
    .line 5
    move-object/from16 v9, p2

    .line 6
    .line 7
    check-cast v9, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v1, p3

    .line 10
    .line 11
    check-cast v1, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const-string v2, "content"

    .line 18
    .line 19
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v2, v1, 0x6

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    invoke-interface {v9, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    const/4 v2, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v2, 0x2

    .line 35
    :goto_0
    or-int/2addr v1, v2

    .line 36
    :cond_1
    and-int/lit8 v1, v1, 0x13

    .line 37
    .line 38
    const/16 v2, 0x12

    .line 39
    .line 40
    if-ne v1, v2, :cond_3

    .line 41
    .line 42
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-interface {v9}, Lz0/n;->I()V

    .line 50
    .line 51
    .line 52
    goto/16 :goto_2

    .line 53
    .line 54
    :cond_3
    :goto_1
    invoke-static {v9}, LB3/h;->m(Lz0/n;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    const v1, -0x19dfe0bf

    .line 66
    .line 67
    .line 68
    invoke-interface {v9, v1}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    new-instance v6, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 72
    .line 73
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iget-object v1, v1, Lbc/g;->a:Lg8/a;

    .line 78
    .line 79
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iget-object v1, v1, Lbc/g;->c:Lg8/a;

    .line 88
    .line 89
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 90
    .line 91
    .line 92
    move-result-object v12

    .line 93
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iget-object v1, v1, Lbc/g;->e:Lg8/a;

    .line 98
    .line 99
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 100
    .line 101
    .line 102
    move-result-object v13

    .line 103
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    iget-object v1, v1, Lbc/g;->h:Lg8/a;

    .line 108
    .line 109
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 110
    .line 111
    .line 112
    move-result-object v14

    .line 113
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    iget-object v1, v1, Lbc/g;->j:Lg8/a;

    .line 118
    .line 119
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 120
    .line 121
    .line 122
    move-result-object v15

    .line 123
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 128
    .line 129
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 130
    .line 131
    .line 132
    move-result-object v16

    .line 133
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    iget-object v1, v1, Lbc/g;->q:Lg8/a;

    .line 138
    .line 139
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 140
    .line 141
    .line 142
    move-result-object v17

    .line 143
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    iget-object v1, v1, Lbc/g;->t:Lg8/a;

    .line 148
    .line 149
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 150
    .line 151
    .line 152
    move-result-object v18

    .line 153
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    iget-object v1, v1, Lbc/g;->w:Lg8/a;

    .line 158
    .line 159
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 160
    .line 161
    .line 162
    move-result-object v19

    .line 163
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    iget-object v1, v1, Lbc/g;->y:Lg8/a;

    .line 168
    .line 169
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 170
    .line 171
    .line 172
    move-result-object v20

    .line 173
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    iget-object v1, v1, Lbc/g;->B:Lg8/a;

    .line 178
    .line 179
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 180
    .line 181
    .line 182
    move-result-object v21

    .line 183
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    iget-object v1, v1, Lbc/g;->b:Lg8/a;

    .line 188
    .line 189
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 190
    .line 191
    .line 192
    move-result-object v22

    .line 193
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    iget-object v1, v1, Lbc/g;->d:Lg8/a;

    .line 198
    .line 199
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 200
    .line 201
    .line 202
    move-result-object v23

    .line 203
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    iget-object v1, v1, Lbc/g;->f:Lg8/a;

    .line 208
    .line 209
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 210
    .line 211
    .line 212
    move-result-object v24

    .line 213
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    iget-object v1, v1, Lbc/g;->i:Lg8/a;

    .line 218
    .line 219
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 220
    .line 221
    .line 222
    move-result-object v25

    .line 223
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    iget-object v1, v1, Lbc/g;->k:Lg8/a;

    .line 228
    .line 229
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 230
    .line 231
    .line 232
    move-result-object v26

    .line 233
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    iget-object v1, v1, Lbc/g;->n:Lg8/a;

    .line 238
    .line 239
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 240
    .line 241
    .line 242
    move-result-object v27

    .line 243
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    iget-object v1, v1, Lbc/g;->s:Lg8/a;

    .line 248
    .line 249
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 250
    .line 251
    .line 252
    move-result-object v28

    .line 253
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    iget-object v1, v1, Lbc/g;->u:Lg8/a;

    .line 258
    .line 259
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 260
    .line 261
    .line 262
    move-result-object v29

    .line 263
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    iget-object v1, v1, Lbc/g;->x:Lg8/a;

    .line 268
    .line 269
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 270
    .line 271
    .line 272
    move-result-object v30

    .line 273
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    iget-object v1, v1, Lbc/g;->z:Lg8/a;

    .line 278
    .line 279
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 280
    .line 281
    .line 282
    move-result-object v31

    .line 283
    invoke-static {v9}, LE0/x;->n(Lz0/n;)Lbc/g;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    iget-object v1, v1, Lbc/g;->C:Lg8/a;

    .line 288
    .line 289
    invoke-virtual {v1, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 290
    .line 291
    .line 292
    move-result-object v32

    .line 293
    move-object v10, v6

    .line 294
    invoke-direct/range {v10 .. v32}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;-><init>(Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;Lz1/X;)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v9}, Lz0/n;->J()V

    .line 298
    .line 299
    .line 300
    new-instance v1, Le7/f;

    .line 301
    .line 302
    invoke-direct {v1, v0}, Le7/f;-><init>(Loi/p;)V

    .line 303
    .line 304
    .line 305
    const v0, 0xdb9389d

    .line 306
    .line 307
    .line 308
    const/4 v3, 0x1

    .line 309
    invoke-static {v0, v3, v1, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 310
    .line 311
    .line 312
    move-result-object v8

    .line 313
    const/high16 v10, 0xc00000

    .line 314
    .line 315
    const/16 v11, 0x5d

    .line 316
    .line 317
    const/4 v1, 0x0

    .line 318
    const/4 v3, 0x0

    .line 319
    const/4 v4, 0x0

    .line 320
    const/4 v5, 0x0

    .line 321
    const/4 v7, 0x0

    .line 322
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 323
    .line 324
    .line 325
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 326
    .line 327
    return-object v0
.end method
