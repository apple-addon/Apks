.class public final Lk8/A;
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
.field public final synthetic a:Ljava/time/LocalDateTime;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/time/LocalDateTime;Loi/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/time/LocalDateTime;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/A;->a:Ljava/time/LocalDateTime;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/A;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/A;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/A;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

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
    invoke-interface {v6}, Lz0/n;->j()Z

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
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_8

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object p1, p0, Lk8/A;->a:Ljava/time/LocalDateTime;

    .line 28
    .line 29
    invoke-virtual {p1}, Ljava/time/LocalDateTime;->getDayOfWeek()Ljava/time/DayOfWeek;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, Ljava/time/format/TextStyle;->FULL_STANDALONE:Ljava/time/format/TextStyle;

    .line 34
    .line 35
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0, v1, v2}, Ljava/time/DayOfWeek;->getDisplayName(Ljava/time/format/TextStyle;Ljava/util/Locale;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sget-object v1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 44
    .line 45
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v2, "MMMM d, yyyy"

    .line 50
    .line 51
    invoke-static {v1, v2}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v1}, Ljava/time/format/DateTimeFormatter;->ofPattern(Ljava/lang/String;)Ljava/time/format/DateTimeFormatter;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2}, Ljava/time/format/DecimalStyle;->of(Ljava/util/Locale;)Ljava/time/format/DecimalStyle;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v1, v2}, Ljava/time/format/DateTimeFormatter;->withDecimalStyle(Ljava/time/format/DecimalStyle;)Ljava/time/format/DateTimeFormatter;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {p1, v1}, Ljava/time/LocalDateTime;->format(Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "format(...)"

    .line 76
    .line 77
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v2, " \u2022 "

    .line 81
    .line 82
    invoke-static {v1, v2, v0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 87
    .line 88
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Landroid/content/Context;

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    invoke-static {v1, p1, v2}, Lcom/apple/android/music/utils/i;->o(Landroid/content/Context;Ljava/time/LocalDateTime;Z)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    const p1, 0x7f14036b

    .line 100
    .line 101
    .line 102
    invoke-static {v6, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    iget-object v3, p0, Lk8/A;->b:Loi/a;

    .line 107
    .line 108
    const-string v5, "concert_add_to_calendar_button"

    .line 109
    .line 110
    const v2, 0x7f0803b0

    .line 111
    .line 112
    .line 113
    const v7, 0x30180

    .line 114
    .line 115
    .line 116
    invoke-static/range {v0 .. v7}, Lk8/B;->b(Ljava/lang/String;Ljava/lang/String;ILoi/a;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 117
    .line 118
    .line 119
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 120
    .line 121
    sget v0, Lk8/C;->a:F

    .line 122
    .line 123
    const/4 v1, 0x0

    .line 124
    invoke-static {p1, v0, v1, p2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    const-string p2, "concert_details_divider"

    .line 129
    .line 130
    invoke-static {p1, p2, v6}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    const p1, 0x7f0701f0

    .line 135
    .line 136
    .line 137
    invoke-static {v6, p1}, LE1/M;->f(Lz0/n;I)F

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    sget-object p1, LRb/n;->d:Lz0/E1;

    .line 142
    .line 143
    invoke-interface {v6, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Lbc/a;

    .line 148
    .line 149
    iget-wide v2, p1, Lbc/a;->I:J

    .line 150
    .line 151
    const/4 v5, 0x0

    .line 152
    move-object v4, v6

    .line 153
    const/4 v6, 0x0

    .line 154
    invoke-static/range {v0 .. v6}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 155
    .line 156
    .line 157
    move-object v6, v4

    .line 158
    iget-object p1, p0, Lk8/A;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 159
    .line 160
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    const/4 v0, 0x0

    .line 165
    if-eqz p2, :cond_2

    .line 166
    .line 167
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStructuredAddress()Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    goto :goto_1

    .line 172
    :cond_2
    move-object p2, v0

    .line 173
    :goto_1
    if-eqz p2, :cond_3

    .line 174
    .line 175
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;->getAddress()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    goto :goto_2

    .line 180
    :cond_3
    move-object v1, v0

    .line 181
    :goto_2
    if-eqz p2, :cond_4

    .line 182
    .line 183
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;->getCity()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    goto :goto_3

    .line 188
    :cond_4
    move-object v2, v0

    .line 189
    :goto_3
    if-eqz p2, :cond_5

    .line 190
    .line 191
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;->getRegion()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    :cond_5
    if-eqz v1, :cond_a

    .line 196
    .line 197
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 198
    .line 199
    .line 200
    move-result p2

    .line 201
    if-nez p2, :cond_6

    .line 202
    .line 203
    goto :goto_5

    .line 204
    :cond_6
    if-eqz v2, :cond_a

    .line 205
    .line 206
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 207
    .line 208
    .line 209
    move-result p2

    .line 210
    if-nez p2, :cond_7

    .line 211
    .line 212
    goto :goto_5

    .line 213
    :cond_7
    if-eqz v0, :cond_a

    .line 214
    .line 215
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 216
    .line 217
    .line 218
    move-result p2

    .line 219
    if-nez p2, :cond_8

    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_8
    const p2, -0x38f8727f

    .line 223
    .line 224
    .line 225
    invoke-interface {v6, p2}, Lz0/n;->P(I)V

    .line 226
    .line 227
    .line 228
    const p2, 0x7f140576

    .line 229
    .line 230
    .line 231
    filled-new-array {v1, v2, v0}, [Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-static {p2, v0, v6}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    invoke-static {p2}, Lcom/apple/android/music/utils/ExtensionsKt;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-interface {v6}, Lz0/n;->J()V

    .line 244
    .line 245
    .line 246
    :cond_9
    :goto_4
    move-object v1, v2

    .line 247
    goto :goto_7

    .line 248
    :cond_a
    :goto_5
    if-eqz v2, :cond_d

    .line 249
    .line 250
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 251
    .line 252
    .line 253
    move-result p2

    .line 254
    if-nez p2, :cond_b

    .line 255
    .line 256
    goto :goto_6

    .line 257
    :cond_b
    if-eqz v0, :cond_d

    .line 258
    .line 259
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 260
    .line 261
    .line 262
    move-result p2

    .line 263
    if-nez p2, :cond_c

    .line 264
    .line 265
    goto :goto_6

    .line 266
    :cond_c
    const p2, -0x38f5792e

    .line 267
    .line 268
    .line 269
    invoke-interface {v6, p2}, Lz0/n;->P(I)V

    .line 270
    .line 271
    .line 272
    const p2, 0x7f140577

    .line 273
    .line 274
    .line 275
    filled-new-array {v2, v0}, [Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    invoke-static {p2, v0, v6}, LO1/q;->r(I[Ljava/lang/Object;Lz0/n;)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    invoke-static {p2}, Lcom/apple/android/music/utils/ExtensionsKt;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-interface {v6}, Lz0/n;->J()V

    .line 288
    .line 289
    .line 290
    goto :goto_4

    .line 291
    :cond_d
    :goto_6
    const p2, -0x38f397f4

    .line 292
    .line 293
    .line 294
    invoke-interface {v6, p2}, Lz0/n;->P(I)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v6}, Lz0/n;->J()V

    .line 298
    .line 299
    .line 300
    if-nez v2, :cond_9

    .line 301
    .line 302
    move-object v1, v0

    .line 303
    :goto_7
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    const p2, -0x22de6c9b

    .line 308
    .line 309
    .line 310
    invoke-interface {v6, p2}, Lz0/n;->P(I)V

    .line 311
    .line 312
    .line 313
    iget-object p0, p0, Lk8/A;->d:Loi/l;

    .line 314
    .line 315
    invoke-interface {v6, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result p2

    .line 319
    invoke-interface {v6, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    or-int/2addr p2, v2

    .line 324
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v2

    .line 328
    if-nez p2, :cond_e

    .line 329
    .line 330
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 331
    .line 332
    if-ne v2, p2, :cond_f

    .line 333
    .line 334
    :cond_e
    new-instance v2, Lc9/b;

    .line 335
    .line 336
    const/4 p2, 0x1

    .line 337
    invoke-direct {v2, p0, p2, p1}, Lc9/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    :cond_f
    move-object v3, v2

    .line 344
    check-cast v3, Loi/a;

    .line 345
    .line 346
    invoke-interface {v6}, Lz0/n;->J()V

    .line 347
    .line 348
    .line 349
    const p0, 0x7f14036d

    .line 350
    .line 351
    .line 352
    invoke-static {v6, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    const v2, 0x7f0803b1

    .line 357
    .line 358
    .line 359
    const-string v5, "concert_venue_location_button"

    .line 360
    .line 361
    const v7, 0x30180

    .line 362
    .line 363
    .line 364
    invoke-static/range {v0 .. v7}, Lk8/B;->b(Ljava/lang/String;Ljava/lang/String;ILoi/a;Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 365
    .line 366
    .line 367
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 368
    .line 369
    return-object p0
.end method
