.class public Lcom/sun/jersey/core/impl/provider/entity/Inflector;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;
    }
.end annotation


# static fields
.field private static transient instance:Lcom/sun/jersey/core/impl/provider/entity/Inflector;


# instance fields
.field private plurals:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;",
            ">;"
        }
    .end annotation
.end field

.field private singulars:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;",
            ">;"
        }
    .end annotation
.end field

.field private uncountables:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->plurals:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->singulars:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/LinkedList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->uncountables:Ljava/util/List;

    .line 24
    .line 25
    const-string v0, "s"

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    const-string v2, "$"

    .line 29
    .line 30
    invoke-virtual {p0, v2, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "(.*)$"

    .line 34
    .line 35
    const-string v1, "\\1s"

    .line 36
    .line 37
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v0, "(.*)(ax|test)is$"

    .line 41
    .line 42
    const-string v1, "\\1\\2es"

    .line 43
    .line 44
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    const-string v0, "(.*)(octop|vir)us$"

    .line 48
    .line 49
    const-string v2, "\\1\\2i"

    .line 50
    .line 51
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v0, "(.*)(alias|status)$"

    .line 55
    .line 56
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v0, "(.*)(bu)s$"

    .line 60
    .line 61
    const-string v2, "\\1\\2ses"

    .line 62
    .line 63
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v0, "(.*)(buffal|tomat)o$"

    .line 67
    .line 68
    const-string v2, "\\1\\2oes"

    .line 69
    .line 70
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v0, "(.*)([ti])um$"

    .line 74
    .line 75
    const-string v2, "\\1\\2a"

    .line 76
    .line 77
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const-string v0, "(.*)sis$"

    .line 81
    .line 82
    const-string v2, "\\1ses"

    .line 83
    .line 84
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const-string v0, "(.*)(?:([^f])fe|([lr])f)$"

    .line 88
    .line 89
    const-string v2, "\\1\\3ves"

    .line 90
    .line 91
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string v0, "(.*)(hive)$"

    .line 95
    .line 96
    const-string v2, "\\1\\2s"

    .line 97
    .line 98
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    const-string v0, "(.*)(tive)$"

    .line 102
    .line 103
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-string v0, "(.*)([^aeiouy]|qu)y$"

    .line 107
    .line 108
    const-string v3, "\\1\\2ies"

    .line 109
    .line 110
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string v0, "(.*)(series)$"

    .line 114
    .line 115
    const-string v3, "\\1\\2"

    .line 116
    .line 117
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    const-string v0, "(.*)(movie)$"

    .line 121
    .line 122
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    const-string v0, "(.*)(x|ch|ss|sh)$"

    .line 126
    .line 127
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    const-string v0, "(.*)(matr|vert|ind)ix|ex$"

    .line 131
    .line 132
    const-string v4, "\\1\\2ices"

    .line 133
    .line 134
    invoke-virtual {p0, v0, v4}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const-string v0, "(.*)(o)$"

    .line 138
    .line 139
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const-string v0, "(.*)(shoe)$"

    .line 143
    .line 144
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string v0, "(.*)([m|l])ouse$"

    .line 148
    .line 149
    const-string v1, "\\1\\2ice"

    .line 150
    .line 151
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    const-string v0, "^(ox)$"

    .line 155
    .line 156
    const-string v1, "\\1en"

    .line 157
    .line 158
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    const-string v0, "(.*)(vert|ind)ex$"

    .line 162
    .line 163
    invoke-virtual {p0, v0, v4}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    const-string v0, "(.*)(matr)ix$"

    .line 167
    .line 168
    invoke-virtual {p0, v0, v4}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    const-string v0, "(.*)(quiz)$"

    .line 172
    .line 173
    const-string v1, "\\1\\2zes"

    .line 174
    .line 175
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    const-string v0, "(.*)s$"

    .line 179
    .line 180
    const-string v1, "\\1"

    .line 181
    .line 182
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    const-string v0, "(.*)(n)ews$"

    .line 186
    .line 187
    const-string v2, "\\1\\2ews"

    .line 188
    .line 189
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    const-string v0, "(.*)([ti])a$"

    .line 193
    .line 194
    const-string v2, "\\1\\2um"

    .line 195
    .line 196
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    const-string v0, "(.*)((a)naly|(b)a|(d)iagno|(p)arenthe|(p)rogno|(s)ynop|(t)he)ses$"

    .line 200
    .line 201
    const-string v2, "\\1\\2sis"

    .line 202
    .line 203
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    const-string v0, "(.*)(^analy)ses$"

    .line 207
    .line 208
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    const-string v0, "(.*)([^f])ves$"

    .line 212
    .line 213
    const-string v2, "\\1\\2fe"

    .line 214
    .line 215
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    const-string v0, "(.*)(hive)s$"

    .line 219
    .line 220
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    const-string v0, "(.*)(tive)s$"

    .line 224
    .line 225
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    const-string v0, "(.*)([lr])ves$"

    .line 229
    .line 230
    const-string v2, "\\1\\2f"

    .line 231
    .line 232
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    const-string v0, "(.*)([^aeiouy]|qu)ies$"

    .line 236
    .line 237
    const-string v2, "\\1\\2y"

    .line 238
    .line 239
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    const-string v0, "(.*)(s)eries$"

    .line 243
    .line 244
    const-string v2, "\\1\\2eries"

    .line 245
    .line 246
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    const-string v0, "(.*)(m)ovies$"

    .line 250
    .line 251
    const-string v2, "\\1\\2ovie"

    .line 252
    .line 253
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    const-string v0, "(.*)(x|ch|ss|sh)es$"

    .line 257
    .line 258
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    const-string v0, "(.*)([m|l])ice$"

    .line 262
    .line 263
    const-string v2, "\\1\\2ouse"

    .line 264
    .line 265
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    const-string v0, "(.*)(bus)es$"

    .line 269
    .line 270
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    const-string v0, "(.*)(o)es$"

    .line 274
    .line 275
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    const-string v0, "(.*)(shoe)s$"

    .line 279
    .line 280
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    const-string v0, "(.*)(cris|ax|test)es$"

    .line 284
    .line 285
    const-string v2, "\\1\\2is"

    .line 286
    .line 287
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    const-string v0, "(.*)(octop|vir)i$"

    .line 291
    .line 292
    const-string v2, "\\1\\2us"

    .line 293
    .line 294
    invoke-virtual {p0, v0, v2}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    const-string v0, "(.*)(alias|status)es$"

    .line 298
    .line 299
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    const-string v0, "^(ox)en"

    .line 303
    .line 304
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    const-string v0, "(.*)(vert|ind)ices$"

    .line 308
    .line 309
    const-string v1, "\\1\\2ex"

    .line 310
    .line 311
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    const-string v0, "(.*)(matr)ices$"

    .line 315
    .line 316
    const-string v1, "\\1\\2ix"

    .line 317
    .line 318
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    const-string v0, "(.*)(quiz)zes$"

    .line 322
    .line 323
    invoke-virtual {p0, v0, v3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    const-string v0, "child"

    .line 327
    .line 328
    const-string v1, "children"

    .line 329
    .line 330
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addIrregular(Ljava/lang/String;Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    const-string v0, "man"

    .line 334
    .line 335
    const-string v1, "men"

    .line 336
    .line 337
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addIrregular(Ljava/lang/String;Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    const-string v0, "move"

    .line 341
    .line 342
    const-string v1, "moves"

    .line 343
    .line 344
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addIrregular(Ljava/lang/String;Ljava/lang/String;)V

    .line 345
    .line 346
    .line 347
    const-string v0, "person"

    .line 348
    .line 349
    const-string v1, "people"

    .line 350
    .line 351
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addIrregular(Ljava/lang/String;Ljava/lang/String;)V

    .line 352
    .line 353
    .line 354
    const-string v0, "sex"

    .line 355
    .line 356
    const-string v1, "sexes"

    .line 357
    .line 358
    invoke-virtual {p0, v0, v1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addIrregular(Ljava/lang/String;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    const-string v0, "equipment"

    .line 362
    .line 363
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addUncountable(Ljava/lang/String;)V

    .line 364
    .line 365
    .line 366
    const-string v0, "fish"

    .line 367
    .line 368
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addUncountable(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    const-string v0, "information"

    .line 372
    .line 373
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addUncountable(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    const-string v0, "money"

    .line 377
    .line 378
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addUncountable(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    const-string v0, "rice"

    .line 382
    .line 383
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addUncountable(Ljava/lang/String;)V

    .line 384
    .line 385
    .line 386
    const-string v0, "series"

    .line 387
    .line 388
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addUncountable(Ljava/lang/String;)V

    .line 389
    .line 390
    .line 391
    const-string v0, "sheep"

    .line 392
    .line 393
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addUncountable(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    const-string v0, "species"

    .line 397
    .line 398
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addUncountable(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    return-void
.end method

.method public static getInstance()Lcom/sun/jersey/core/impl/provider/entity/Inflector;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->instance:Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->instance:Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->instance:Lcom/sun/jersey/core/impl/provider/entity/Inflector;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public addIrregular(Ljava/lang/String;Ljava/lang/String;)V
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "(.*)("

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-virtual {p1, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v4, ")"

    .line 21
    .line 22
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v5, "$"

    .line 33
    .line 34
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v6, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v7, "\\1\\2"

    .line 47
    .line 48
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {p0, v0, v6}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance v0, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    new-instance v0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p0, p2, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public addPlural(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addPlural(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public addPlural(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->plurals:Ljava/util/List;

    new-instance v1, Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;-><init>(Lcom/sun/jersey/core/impl/provider/entity/Inflector;Ljava/lang/String;Ljava/lang/String;Z)V

    const/4 p1, 0x0

    invoke-interface {v0, p1, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    return-void
.end method

.method public addSingular(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->addSingular(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public addSingular(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->singulars:Ljava/util/List;

    new-instance v1, Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;-><init>(Lcom/sun/jersey/core/impl/provider/entity/Inflector;Ljava/lang/String;Ljava/lang/String;Z)V

    const/4 p1, 0x0

    invoke-interface {v0, p1, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    return-void
.end method

.method public addUncountable(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->uncountables:Ljava/util/List;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-interface {v0, v1, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public camelize(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->camelize(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public camelize(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 6

    .line 2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    return-object p1

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(I)V

    const/4 v1, 0x0

    if-eqz p2, :cond_1

    .line 4
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result p2

    invoke-static {p2}, Ljava/lang/Character;->toLowerCase(C)C

    move-result p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    move-result p2

    invoke-static {p2}, Ljava/lang/Character;->toUpperCase(C)C

    move-result p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    :goto_0
    const/4 p2, 0x1

    const/4 v2, 0x1

    const/4 v3, 0x0

    .line 6
    :goto_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    if-ge v2, v4, :cond_5

    .line 7
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    if-eqz v3, :cond_2

    .line 8
    invoke-static {v4}, Ljava/lang/Character;->toUpperCase(C)C

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    const/4 v3, 0x0

    goto :goto_3

    :cond_2
    const/16 v5, 0x5f

    if-ne v4, v5, :cond_3

    :goto_2
    const/4 v3, 0x1

    goto :goto_3

    :cond_3
    const/16 v5, 0x2f

    if-ne v4, v5, :cond_4

    const/16 v3, 0x2e

    .line 9
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    goto :goto_2

    .line 10
    :cond_4
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 11
    :cond_5
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public classify(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->singularize(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->camelize(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public dasherize(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x5f

    .line 2
    .line 3
    const/16 v1, 0x2d

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public decapitalize(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Ljava/lang/Character;->isLowerCase(C)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, Ljava/lang/Character;->toLowerCase(C)C

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    :cond_2
    :goto_0
    return-object p1
.end method

.method public demodulize(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const/16 v0, 0x2e

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_0
    return-object p1
.end method

.method public foreignKey(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->foreignKey(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public foreignKey(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 1

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->demodulize(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p2, :cond_0

    const-string p1, "_id"

    goto :goto_0

    :cond_0
    const-string p1, "id"

    :goto_0
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->underscore(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public humanize(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, "_id"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/lit8 v0, v0, -0x3

    .line 15
    .line 16
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-static {v1}, Ljava/lang/Character;->toUpperCase(C)C

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-ge v1, v2, :cond_2

    .line 46
    .line 47
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    const/16 v3, 0x5f

    .line 52
    .line 53
    if-ne v2, v3, :cond_1

    .line 54
    .line 55
    const/16 v2, 0x20

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 62
    .line 63
    .line 64
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    return-object p1
.end method

.method public ordinalize(I)Ljava/lang/String;
    .locals 4

    .line 1
    rem-int/lit8 v0, p1, 0x64

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    const-string v2, "th"

    .line 6
    .line 7
    const-string v3, ""

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    const/16 v1, 0xd

    .line 12
    .line 13
    if-gt v0, v1, :cond_0

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_0
    rem-int/lit8 v0, p1, 0xa

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    if-eq v0, v1, :cond_3

    .line 38
    .line 39
    const/4 v1, 0x2

    .line 40
    if-eq v0, v1, :cond_2

    .line 41
    .line 42
    const/4 v1, 0x3

    .line 43
    if-eq v0, v1, :cond_1

    .line 44
    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    return-object p1

    .line 64
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string p1, "rd"

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1

    .line 85
    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string p1, "nd"

    .line 97
    .line 98
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    return-object p1

    .line 106
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 107
    .line 108
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string p1, "st"

    .line 118
    .line 119
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    return-object p1
.end method

.method public pluralize(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->uncountables:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->uncountables:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    iget-object v1, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->plurals:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-ge v0, v1, :cond_3

    .line 34
    .line 35
    iget-object v1, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->plurals:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;->replacement(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    return-object p1
.end method

.method public singularize(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->uncountables:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->uncountables:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    :goto_1
    iget-object v1, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->singulars:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-ge v0, v1, :cond_3

    .line 34
    .line 35
    iget-object v1, p0, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->singulars:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector$Replacer;->replacement(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    return-object p1
.end method

.method public tableize(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->underscore(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/impl/provider/entity/Inflector;->pluralize(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public titleize(Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x1

    .line 14
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-ge v3, v5, :cond_3

    .line 19
    .line 20
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    invoke-static {v5}, Ljava/lang/Character;->isWhitespace(C)Z

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    const/16 v7, 0x20

    .line 29
    .line 30
    if-eqz v6, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0, v7}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 33
    .line 34
    .line 35
    :goto_1
    const/4 v4, 0x1

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    const/16 v6, 0x2d

    .line 38
    .line 39
    if-ne v5, v6, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0, v7}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    if-eqz v4, :cond_2

    .line 46
    .line 47
    invoke-static {v5}, Ljava/lang/Character;->toUpperCase(C)C

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 52
    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    goto :goto_2

    .line 56
    :cond_2
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 57
    .line 58
    .line 59
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    return-object p1
.end method

.method public underscore(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, 0x5

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-ge v2, v4, :cond_4

    .line 20
    .line 21
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    invoke-static {v4}, Ljava/lang/Character;->toLowerCase(C)C

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 32
    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    const/16 v5, 0x2e

    .line 37
    .line 38
    if-ne v4, v5, :cond_1

    .line 39
    .line 40
    const/16 v3, 0x2f

    .line 41
    .line 42
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-static {v4}, Ljava/lang/Character;->isUpperCase(C)Z

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_3

    .line 52
    .line 53
    if-lez v2, :cond_2

    .line 54
    .line 55
    const/16 v5, 0x5f

    .line 56
    .line 57
    invoke-virtual {v0, v5}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    :cond_2
    invoke-static {v4}, Ljava/lang/Character;->toLowerCase(C)C

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 69
    .line 70
    .line 71
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    return-object p1
.end method
