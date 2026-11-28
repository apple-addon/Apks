.class public Lorg/bytedeco/javacpp/tools/Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field buildCommand:[Ljava/lang/String;

.field classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

.field clean:Z

.field commandExecutor:Lorg/bytedeco/javacpp/tools/CommandExecutor;

.field compile:Z

.field compilerOptions:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field configDirectory:Ljava/io/File;

.field copyLibs:Z

.field copyResources:Z

.field deleteJniFiles:Z

.field encoding:Ljava/lang/String;

.field environmentVariables:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field generate:Z

.field header:Z

.field jarPrefix:Ljava/lang/String;

.field final logger:Lorg/bytedeco/javacpp/tools/Logger;

.field outputDirectory:Ljava/io/File;

.field outputName:Ljava/lang/String;

.field properties:Ljava/util/Properties;

.field workingDirectory:Ljava/io/File;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/tools/Builder;

    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/tools/Builder;-><init>(Lorg/bytedeco/javacpp/tools/Logger;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/tools/Logger;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->encoding:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory:Ljava/io/File;

    .line 5
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->outputName:Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 7
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->jarPrefix:Ljava/lang/String;

    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Builder;->clean:Z

    const/4 v2, 0x1

    .line 9
    iput-boolean v2, p0, Lorg/bytedeco/javacpp/tools/Builder;->generate:Z

    .line 10
    iput-boolean v2, p0, Lorg/bytedeco/javacpp/tools/Builder;->compile:Z

    .line 11
    iput-boolean v2, p0, Lorg/bytedeco/javacpp/tools/Builder;->deleteJniFiles:Z

    .line 12
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Builder;->header:Z

    .line 13
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Builder;->copyLibs:Z

    .line 14
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Builder;->copyResources:Z

    .line 15
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 16
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 17
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->buildCommand:[Ljava/lang/String;

    .line 18
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->workingDirectory:Ljava/io/File;

    .line 19
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 20
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->compilerOptions:Ljava/util/Collection;

    .line 21
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->commandExecutor:Lorg/bytedeco/javacpp/tools/CommandExecutor;

    .line 22
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 23
    const-string v0, "org.bytedeco.javacpp.loadlibraries"

    const-string v1, "false"

    invoke-static {v0, v1}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->loadProperties()Ljava/util/Properties;

    move-result-object v0

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 25
    new-instance v0, Lorg/bytedeco/javacpp/tools/ClassScanner;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 26
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Thread;->getContextClassLoader()Ljava/lang/ClassLoader;

    move-result-object v3

    invoke-direct {v2, v3}, Lorg/bytedeco/javacpp/tools/UserClassLoader;-><init>(Ljava/lang/ClassLoader;)V

    invoke-direct {v0, p1, v1, v2}, Lorg/bytedeco/javacpp/tools/ClassScanner;-><init>(Lorg/bytedeco/javacpp/tools/Logger;Ljava/util/Collection;Lorg/bytedeco/javacpp/tools/UserClassLoader;)V

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 27
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->compilerOptions:Ljava/util/Collection;

    .line 28
    new-instance v0, Lorg/bytedeco/javacpp/tools/CommandExecutor;

    invoke-direct {v0, p1}, Lorg/bytedeco/javacpp/tools/CommandExecutor;-><init>(Lorg/bytedeco/javacpp/tools/Logger;)V

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->commandExecutor:Lorg/bytedeco/javacpp/tools/CommandExecutor;

    return-void
.end method

.method public static main([Ljava/lang/String;)V
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    new-instance v3, Lorg/bytedeco/javacpp/tools/Builder;

    .line 6
    .line 7
    invoke-direct {v3}, Lorg/bytedeco/javacpp/tools/Builder;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    move v8, v4

    .line 13
    move v9, v8

    .line 14
    move v10, v9

    .line 15
    move-object v6, v5

    .line 16
    move-object v7, v6

    .line 17
    :goto_0
    array-length v11, v0

    .line 18
    const-string v12, "java.class.path"

    .line 19
    .line 20
    const/16 v13, 0x2e

    .line 21
    .line 22
    const-string v14, "-cp"

    .line 23
    .line 24
    if-ge v8, v11, :cond_1f

    .line 25
    .line 26
    const-string v11, "-help"

    .line 27
    .line 28
    aget-object v15, v0, v8

    .line 29
    .line 30
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v11

    .line 34
    if-nez v11, :cond_0

    .line 35
    .line 36
    const-string v11, "--help"

    .line 37
    .line 38
    aget-object v15, v0, v8

    .line 39
    .line 40
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v11

    .line 44
    if-eqz v11, :cond_1

    .line 45
    .line 46
    :cond_0
    move/from16 v16, v1

    .line 47
    .line 48
    move/from16 v17, v2

    .line 49
    .line 50
    goto/16 :goto_8

    .line 51
    .line 52
    :cond_1
    const-string v11, "-classpath"

    .line 53
    .line 54
    aget-object v15, v0, v8

    .line 55
    .line 56
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v11

    .line 60
    if-nez v11, :cond_2

    .line 61
    .line 62
    aget-object v11, v0, v8

    .line 63
    .line 64
    invoke-virtual {v14, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v11

    .line 68
    if-nez v11, :cond_2

    .line 69
    .line 70
    const-string v11, "-lib"

    .line 71
    .line 72
    aget-object v15, v0, v8

    .line 73
    .line 74
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    if-eqz v11, :cond_3

    .line 79
    .line 80
    :cond_2
    move/from16 v16, v1

    .line 81
    .line 82
    move/from16 v17, v2

    .line 83
    .line 84
    goto/16 :goto_7

    .line 85
    .line 86
    :cond_3
    const-string v11, "-encoding"

    .line 87
    .line 88
    aget-object v15, v0, v8

    .line 89
    .line 90
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v11

    .line 94
    if-eqz v11, :cond_4

    .line 95
    .line 96
    add-int/2addr v8, v2

    .line 97
    aget-object v11, v0, v8

    .line 98
    .line 99
    invoke-virtual {v3, v11}, Lorg/bytedeco/javacpp/tools/Builder;->encoding(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 100
    .line 101
    .line 102
    :goto_1
    move/from16 v16, v1

    .line 103
    .line 104
    move/from16 v17, v2

    .line 105
    .line 106
    goto/16 :goto_9

    .line 107
    .line 108
    :cond_4
    const-string v11, "-d"

    .line 109
    .line 110
    aget-object v15, v0, v8

    .line 111
    .line 112
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    if-eqz v11, :cond_5

    .line 117
    .line 118
    add-int/2addr v8, v2

    .line 119
    aget-object v11, v0, v8

    .line 120
    .line 121
    invoke-virtual {v3, v11}, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_5
    const-string v11, "-o"

    .line 126
    .line 127
    aget-object v15, v0, v8

    .line 128
    .line 129
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v11

    .line 133
    if-eqz v11, :cond_6

    .line 134
    .line 135
    add-int/2addr v8, v2

    .line 136
    aget-object v11, v0, v8

    .line 137
    .line 138
    invoke-virtual {v3, v11}, Lorg/bytedeco/javacpp/tools/Builder;->outputName(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 139
    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_6
    const-string v11, "-clean"

    .line 143
    .line 144
    aget-object v15, v0, v8

    .line 145
    .line 146
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v11

    .line 150
    if-eqz v11, :cond_7

    .line 151
    .line 152
    invoke-virtual {v3, v2}, Lorg/bytedeco/javacpp/tools/Builder;->clean(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_7
    const-string v11, "-nocpp"

    .line 157
    .line 158
    aget-object v15, v0, v8

    .line 159
    .line 160
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v11

    .line 164
    if-nez v11, :cond_8

    .line 165
    .line 166
    const-string v11, "-nogenerate"

    .line 167
    .line 168
    aget-object v15, v0, v8

    .line 169
    .line 170
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v11

    .line 174
    if-eqz v11, :cond_9

    .line 175
    .line 176
    :cond_8
    move/from16 v16, v1

    .line 177
    .line 178
    move/from16 v17, v2

    .line 179
    .line 180
    goto/16 :goto_6

    .line 181
    .line 182
    :cond_9
    const-string v11, "-cpp"

    .line 183
    .line 184
    aget-object v15, v0, v8

    .line 185
    .line 186
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v11

    .line 190
    if-nez v11, :cond_a

    .line 191
    .line 192
    const-string v11, "-nocompile"

    .line 193
    .line 194
    aget-object v15, v0, v8

    .line 195
    .line 196
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v11

    .line 200
    if-eqz v11, :cond_b

    .line 201
    .line 202
    :cond_a
    move/from16 v16, v1

    .line 203
    .line 204
    move/from16 v17, v2

    .line 205
    .line 206
    goto/16 :goto_5

    .line 207
    .line 208
    :cond_b
    const-string v11, "-nodelete"

    .line 209
    .line 210
    aget-object v15, v0, v8

    .line 211
    .line 212
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result v11

    .line 216
    if-eqz v11, :cond_c

    .line 217
    .line 218
    invoke-virtual {v3, v4}, Lorg/bytedeco/javacpp/tools/Builder;->deleteJniFiles(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 219
    .line 220
    .line 221
    goto :goto_1

    .line 222
    :cond_c
    const-string v11, "-header"

    .line 223
    .line 224
    aget-object v15, v0, v8

    .line 225
    .line 226
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v11

    .line 230
    if-eqz v11, :cond_d

    .line 231
    .line 232
    invoke-virtual {v3, v2}, Lorg/bytedeco/javacpp/tools/Builder;->header(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 233
    .line 234
    .line 235
    goto/16 :goto_1

    .line 236
    .line 237
    :cond_d
    const-string v11, "-copylibs"

    .line 238
    .line 239
    aget-object v15, v0, v8

    .line 240
    .line 241
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v11

    .line 245
    if-eqz v11, :cond_e

    .line 246
    .line 247
    invoke-virtual {v3, v2}, Lorg/bytedeco/javacpp/tools/Builder;->copyLibs(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 248
    .line 249
    .line 250
    goto/16 :goto_1

    .line 251
    .line 252
    :cond_e
    const-string v11, "-copyresources"

    .line 253
    .line 254
    aget-object v15, v0, v8

    .line 255
    .line 256
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v11

    .line 260
    if-eqz v11, :cond_f

    .line 261
    .line 262
    invoke-virtual {v3, v2}, Lorg/bytedeco/javacpp/tools/Builder;->copyResources(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 263
    .line 264
    .line 265
    goto/16 :goto_1

    .line 266
    .line 267
    :cond_f
    const-string v11, "-configdir"

    .line 268
    .line 269
    aget-object v15, v0, v8

    .line 270
    .line 271
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v11

    .line 275
    if-eqz v11, :cond_10

    .line 276
    .line 277
    add-int/2addr v8, v2

    .line 278
    aget-object v11, v0, v8

    .line 279
    .line 280
    invoke-virtual {v3, v11}, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 281
    .line 282
    .line 283
    goto/16 :goto_1

    .line 284
    .line 285
    :cond_10
    const-string v11, "-jarprefix"

    .line 286
    .line 287
    aget-object v15, v0, v8

    .line 288
    .line 289
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v11

    .line 293
    if-eqz v11, :cond_11

    .line 294
    .line 295
    add-int/2addr v8, v2

    .line 296
    aget-object v11, v0, v8

    .line 297
    .line 298
    invoke-virtual {v3, v11}, Lorg/bytedeco/javacpp/tools/Builder;->jarPrefix(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 299
    .line 300
    .line 301
    goto/16 :goto_1

    .line 302
    .line 303
    :cond_11
    const-string v11, "-properties"

    .line 304
    .line 305
    aget-object v15, v0, v8

    .line 306
    .line 307
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result v11

    .line 311
    if-eqz v11, :cond_12

    .line 312
    .line 313
    add-int/2addr v8, v2

    .line 314
    aget-object v11, v0, v8

    .line 315
    .line 316
    invoke-virtual {v3, v11}, Lorg/bytedeco/javacpp/tools/Builder;->properties(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 317
    .line 318
    .line 319
    goto/16 :goto_1

    .line 320
    .line 321
    :cond_12
    const-string v11, "-propertyfile"

    .line 322
    .line 323
    aget-object v15, v0, v8

    .line 324
    .line 325
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v11

    .line 329
    if-eqz v11, :cond_13

    .line 330
    .line 331
    add-int/2addr v8, v2

    .line 332
    aget-object v11, v0, v8

    .line 333
    .line 334
    invoke-virtual {v3, v11}, Lorg/bytedeco/javacpp/tools/Builder;->propertyFile(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 335
    .line 336
    .line 337
    goto/16 :goto_1

    .line 338
    .line 339
    :cond_13
    aget-object v11, v0, v8

    .line 340
    .line 341
    const-string v15, "-D"

    .line 342
    .line 343
    invoke-virtual {v11, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 344
    .line 345
    .line 346
    move-result v11

    .line 347
    if-eqz v11, :cond_15

    .line 348
    .line 349
    aget-object v11, v0, v8

    .line 350
    .line 351
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 352
    .line 353
    .line 354
    move-result v11

    .line 355
    if-le v11, v1, :cond_14

    .line 356
    .line 357
    aget-object v11, v0, v8

    .line 358
    .line 359
    invoke-virtual {v11, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v11

    .line 363
    goto :goto_2

    .line 364
    :cond_14
    add-int/2addr v8, v2

    .line 365
    aget-object v11, v0, v8

    .line 366
    .line 367
    :goto_2
    invoke-virtual {v3, v11}, Lorg/bytedeco/javacpp/tools/Builder;->property(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 368
    .line 369
    .line 370
    goto/16 :goto_1

    .line 371
    .line 372
    :cond_15
    const-string v11, "-Xcompiler"

    .line 373
    .line 374
    aget-object v15, v0, v8

    .line 375
    .line 376
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v11

    .line 380
    if-eqz v11, :cond_16

    .line 381
    .line 382
    add-int/2addr v8, v2

    .line 383
    aget-object v11, v0, v8

    .line 384
    .line 385
    filled-new-array {v11}, [Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v11

    .line 389
    invoke-virtual {v3, v11}, Lorg/bytedeco/javacpp/tools/Builder;->compilerOptions([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 390
    .line 391
    .line 392
    goto/16 :goto_1

    .line 393
    .line 394
    :cond_16
    const-string v11, "-clear"

    .line 395
    .line 396
    aget-object v15, v0, v8

    .line 397
    .line 398
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    move-result v11

    .line 402
    if-eqz v11, :cond_17

    .line 403
    .line 404
    move/from16 v16, v1

    .line 405
    .line 406
    move v9, v2

    .line 407
    move/from16 v17, v9

    .line 408
    .line 409
    goto/16 :goto_9

    .line 410
    .line 411
    :cond_17
    const-string v11, "-mod"

    .line 412
    .line 413
    aget-object v15, v0, v8

    .line 414
    .line 415
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v11

    .line 419
    if-eqz v11, :cond_18

    .line 420
    .line 421
    add-int/2addr v8, v2

    .line 422
    aget-object v6, v0, v8

    .line 423
    .line 424
    goto/16 :goto_1

    .line 425
    .line 426
    :cond_18
    const-string v11, "-exec"

    .line 427
    .line 428
    aget-object v15, v0, v8

    .line 429
    .line 430
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    move-result v11

    .line 434
    if-eqz v11, :cond_19

    .line 435
    .line 436
    add-int/2addr v8, v2

    .line 437
    array-length v7, v0

    .line 438
    invoke-static {v0, v8, v7}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v7

    .line 442
    check-cast v7, [Ljava/lang/String;

    .line 443
    .line 444
    array-length v8, v0

    .line 445
    goto/16 :goto_1

    .line 446
    .line 447
    :cond_19
    const-string v11, "-print"

    .line 448
    .line 449
    aget-object v15, v0, v8

    .line 450
    .line 451
    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result v11

    .line 455
    if-eqz v11, :cond_1a

    .line 456
    .line 457
    add-int/2addr v8, v2

    .line 458
    aget-object v5, v0, v8

    .line 459
    .line 460
    goto/16 :goto_1

    .line 461
    .line 462
    :cond_1a
    aget-object v11, v0, v8

    .line 463
    .line 464
    const-string v15, "-"

    .line 465
    .line 466
    invoke-virtual {v11, v15}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 467
    .line 468
    .line 469
    move-result v11

    .line 470
    if-eqz v11, :cond_1b

    .line 471
    .line 472
    iget-object v11, v3, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 473
    .line 474
    new-instance v12, Ljava/lang/StringBuilder;

    .line 475
    .line 476
    const-string v13, "Invalid option \""

    .line 477
    .line 478
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    aget-object v13, v0, v8

    .line 482
    .line 483
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    const-string v13, "\""

    .line 487
    .line 488
    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 489
    .line 490
    .line 491
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v12

    .line 495
    invoke-virtual {v11, v12}, Lorg/bytedeco/javacpp/tools/Logger;->error(Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    invoke-static {}, Lorg/bytedeco/javacpp/tools/Builder;->printHelp()V

    .line 499
    .line 500
    .line 501
    invoke-static {v2}, Ljava/lang/System;->exit(I)V

    .line 502
    .line 503
    .line 504
    goto/16 :goto_1

    .line 505
    .line 506
    :cond_1b
    aget-object v10, v0, v8

    .line 507
    .line 508
    const-string v11, ".java"

    .line 509
    .line 510
    invoke-virtual {v10, v11}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 511
    .line 512
    .line 513
    move-result v11

    .line 514
    if-eqz v11, :cond_1e

    .line 515
    .line 516
    new-instance v11, Ljava/util/ArrayList;

    .line 517
    .line 518
    const-string v15, "javac"

    .line 519
    .line 520
    filled-new-array {v15, v14}, [Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v14

    .line 524
    invoke-static {v14}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 525
    .line 526
    .line 527
    move-result-object v14

    .line 528
    invoke-direct {v11, v14}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 529
    .line 530
    .line 531
    invoke-static {v12}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v12

    .line 535
    iget-object v14, v3, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 536
    .line 537
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClassLoader()Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 538
    .line 539
    .line 540
    move-result-object v14

    .line 541
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->getPaths()[Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v14

    .line 545
    array-length v15, v14

    .line 546
    move/from16 v16, v1

    .line 547
    .line 548
    move v1, v4

    .line 549
    :goto_3
    if-ge v1, v15, :cond_1c

    .line 550
    .line 551
    move/from16 v17, v2

    .line 552
    .line 553
    aget-object v2, v14, v1

    .line 554
    .line 555
    invoke-static {v12}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    move-result-object v12

    .line 559
    sget-object v4, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 560
    .line 561
    invoke-static {v12, v4, v2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object v12

    .line 565
    add-int/lit8 v1, v1, 0x1

    .line 566
    .line 567
    move/from16 v2, v17

    .line 568
    .line 569
    const/4 v4, 0x0

    .line 570
    goto :goto_3

    .line 571
    :cond_1c
    move/from16 v17, v2

    .line 572
    .line 573
    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 574
    .line 575
    .line 576
    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    iget-object v1, v3, Lorg/bytedeco/javacpp/tools/Builder;->commandExecutor:Lorg/bytedeco/javacpp/tools/CommandExecutor;

    .line 580
    .line 581
    iget-object v2, v3, Lorg/bytedeco/javacpp/tools/Builder;->workingDirectory:Ljava/io/File;

    .line 582
    .line 583
    iget-object v4, v3, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 584
    .line 585
    invoke-virtual {v1, v11, v2, v4}, Lorg/bytedeco/javacpp/tools/CommandExecutor;->executeCommand(Ljava/util/List;Ljava/io/File;Ljava/util/Map;)I

    .line 586
    .line 587
    .line 588
    move-result v1

    .line 589
    if-nez v1, :cond_1d

    .line 590
    .line 591
    sget-char v1, Ljava/io/File;->separatorChar:C

    .line 592
    .line 593
    invoke-virtual {v10, v1, v13}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v1

    .line 597
    const/16 v2, 0x2f

    .line 598
    .line 599
    invoke-virtual {v1, v2, v13}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v1

    .line 603
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 604
    .line 605
    .line 606
    move-result v2

    .line 607
    add-int/lit8 v2, v2, -0x5

    .line 608
    .line 609
    const/4 v4, 0x0

    .line 610
    invoke-virtual {v1, v4, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 611
    .line 612
    .line 613
    move-result-object v10

    .line 614
    goto :goto_4

    .line 615
    :cond_1d
    new-instance v0, Ljava/lang/RuntimeException;

    .line 616
    .line 617
    new-instance v2, Ljava/lang/StringBuilder;

    .line 618
    .line 619
    const-string v3, "Could not compile "

    .line 620
    .line 621
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 622
    .line 623
    .line 624
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 625
    .line 626
    .line 627
    const-string v3, ": "

    .line 628
    .line 629
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 630
    .line 631
    .line 632
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 633
    .line 634
    .line 635
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v1

    .line 639
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    throw v0

    .line 643
    :cond_1e
    move/from16 v16, v1

    .line 644
    .line 645
    move/from16 v17, v2

    .line 646
    .line 647
    :goto_4
    filled-new-array {v10}, [Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    invoke-virtual {v3, v1}, Lorg/bytedeco/javacpp/tools/Builder;->classesOrPackages([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 652
    .line 653
    .line 654
    move/from16 v10, v17

    .line 655
    .line 656
    goto :goto_9

    .line 657
    :goto_5
    invoke-virtual {v3, v4}, Lorg/bytedeco/javacpp/tools/Builder;->compile(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 658
    .line 659
    .line 660
    goto :goto_9

    .line 661
    :goto_6
    invoke-virtual {v3, v4}, Lorg/bytedeco/javacpp/tools/Builder;->generate(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 662
    .line 663
    .line 664
    goto :goto_9

    .line 665
    :goto_7
    add-int/lit8 v8, v8, 0x1

    .line 666
    .line 667
    aget-object v1, v0, v8

    .line 668
    .line 669
    invoke-virtual {v3, v1}, Lorg/bytedeco/javacpp/tools/Builder;->classPaths(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 670
    .line 671
    .line 672
    goto :goto_9

    .line 673
    :goto_8
    invoke-static {}, Lorg/bytedeco/javacpp/tools/Builder;->printHelp()V

    .line 674
    .line 675
    .line 676
    invoke-static {v4}, Ljava/lang/System;->exit(I)V

    .line 677
    .line 678
    .line 679
    :goto_9
    add-int/lit8 v8, v8, 0x1

    .line 680
    .line 681
    move/from16 v1, v16

    .line 682
    .line 683
    move/from16 v2, v17

    .line 684
    .line 685
    const/4 v4, 0x0

    .line 686
    goto/16 :goto_0

    .line 687
    .line 688
    :cond_1f
    move/from16 v16, v1

    .line 689
    .line 690
    move/from16 v17, v2

    .line 691
    .line 692
    if-eqz v9, :cond_20

    .line 693
    .line 694
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->clearCacheDir()V

    .line 695
    .line 696
    .line 697
    :cond_20
    if-eqz v5, :cond_22

    .line 698
    .line 699
    iget-object v0, v3, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 700
    .line 701
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClasses()Ljava/util/Collection;

    .line 702
    .line 703
    .line 704
    move-result-object v0

    .line 705
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 706
    .line 707
    .line 708
    move-result v1

    .line 709
    new-array v1, v1, [Ljava/lang/Class;

    .line 710
    .line 711
    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    check-cast v0, [Ljava/lang/Class;

    .line 716
    .line 717
    iget-object v1, v3, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 718
    .line 719
    move/from16 v2, v17

    .line 720
    .line 721
    invoke-static {v0, v1, v2}, Lorg/bytedeco/javacpp/Loader;->loadProperties([Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 722
    .line 723
    .line 724
    move-result-object v0

    .line 725
    iget-boolean v1, v3, Lorg/bytedeco/javacpp/tools/Builder;->header:Z

    .line 726
    .line 727
    invoke-virtual {v3, v0, v1}, Lorg/bytedeco/javacpp/tools/Builder;->includeJavaPaths(Lorg/bytedeco/javacpp/ClassProperties;Z)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v0, v5}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 731
    .line 732
    .line 733
    move-result-object v0

    .line 734
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 739
    .line 740
    .line 741
    move-result v1

    .line 742
    if-eqz v1, :cond_21

    .line 743
    .line 744
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v1

    .line 748
    check-cast v1, Ljava/lang/String;

    .line 749
    .line 750
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 751
    .line 752
    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 753
    .line 754
    .line 755
    goto :goto_a

    .line 756
    :cond_21
    const/16 v18, 0x0

    .line 757
    .line 758
    invoke-static/range {v18 .. v18}, Ljava/lang/System;->exit(I)V

    .line 759
    .line 760
    .line 761
    goto :goto_b

    .line 762
    :cond_22
    if-nez v9, :cond_23

    .line 763
    .line 764
    if-nez v10, :cond_23

    .line 765
    .line 766
    invoke-static {}, Lorg/bytedeco/javacpp/tools/Builder;->printHelp()V

    .line 767
    .line 768
    .line 769
    invoke-static/range {v16 .. v16}, Ljava/lang/System;->exit(I)V

    .line 770
    .line 771
    .line 772
    :cond_23
    :goto_b
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/Builder;->build()[Ljava/io/File;

    .line 773
    .line 774
    .line 775
    move-result-object v0

    .line 776
    iget-object v1, v3, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 777
    .line 778
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClasses()Ljava/util/Collection;

    .line 779
    .line 780
    .line 781
    move-result-object v1

    .line 782
    if-eqz v6, :cond_25

    .line 783
    .line 784
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 785
    .line 786
    .line 787
    move-result-object v2

    .line 788
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    move-result-object v2

    .line 792
    check-cast v2, Ljava/lang/Class;

    .line 793
    .line 794
    invoke-virtual {v2}, Ljava/lang/Class;->getPackage()Ljava/lang/Package;

    .line 795
    .line 796
    .line 797
    move-result-object v2

    .line 798
    invoke-virtual {v2}, Ljava/lang/Package;->getName()Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v2

    .line 802
    const-string v4, "open module "

    .line 803
    .line 804
    const-string v5, "."

    .line 805
    .line 806
    invoke-static {v4, v2, v5}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 807
    .line 808
    .line 809
    move-result-object v4

    .line 810
    iget-object v5, v3, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 811
    .line 812
    const-string v8, "platform"

    .line 813
    .line 814
    invoke-virtual {v5, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 815
    .line 816
    .line 817
    move-result-object v5

    .line 818
    const/16 v8, 0x2d

    .line 819
    .line 820
    invoke-virtual {v5, v8, v13}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 821
    .line 822
    .line 823
    move-result-object v5

    .line 824
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 825
    .line 826
    .line 827
    const-string v5, " {\n  requires transitive "

    .line 828
    .line 829
    const-string v8, ";\n}\n"

    .line 830
    .line 831
    invoke-static {v4, v5, v2, v8}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 832
    .line 833
    .line 834
    move-result-object v2

    .line 835
    const/4 v4, 0x0

    .line 836
    new-array v5, v4, [Ljava/lang/String;

    .line 837
    .line 838
    invoke-static {v6, v5}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 839
    .line 840
    .line 841
    move-result-object v5

    .line 842
    invoke-interface {v5}, Ljava/nio/file/Path;->getParent()Ljava/nio/file/Path;

    .line 843
    .line 844
    .line 845
    move-result-object v6

    .line 846
    if-eqz v6, :cond_24

    .line 847
    .line 848
    new-array v8, v4, [Ljava/nio/file/attribute/FileAttribute;

    .line 849
    .line 850
    invoke-static {v6, v8}, Ljava/nio/file/Files;->createDirectories(Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;

    .line 851
    .line 852
    .line 853
    :cond_24
    invoke-virtual {v2}, Ljava/lang/String;->getBytes()[B

    .line 854
    .line 855
    .line 856
    move-result-object v2

    .line 857
    move/from16 v6, v16

    .line 858
    .line 859
    new-array v6, v6, [Ljava/nio/file/OpenOption;

    .line 860
    .line 861
    sget-object v8, Ljava/nio/file/StandardOpenOption;->CREATE:Ljava/nio/file/StandardOpenOption;

    .line 862
    .line 863
    aput-object v8, v6, v4

    .line 864
    .line 865
    sget-object v8, Ljava/nio/file/StandardOpenOption;->TRUNCATE_EXISTING:Ljava/nio/file/StandardOpenOption;

    .line 866
    .line 867
    const/16 v17, 0x1

    .line 868
    .line 869
    aput-object v8, v6, v17

    .line 870
    .line 871
    invoke-static {v5, v2, v6}, Ljava/nio/file/Files;->write(Ljava/nio/file/Path;[B[Ljava/nio/file/OpenOption;)Ljava/nio/file/Path;

    .line 872
    .line 873
    .line 874
    goto :goto_c

    .line 875
    :cond_25
    const/4 v4, 0x0

    .line 876
    :goto_c
    if-eqz v0, :cond_27

    .line 877
    .line 878
    array-length v0, v0

    .line 879
    if-lez v0, :cond_27

    .line 880
    .line 881
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 882
    .line 883
    .line 884
    move-result v0

    .line 885
    if-nez v0, :cond_27

    .line 886
    .line 887
    if-eqz v7, :cond_27

    .line 888
    .line 889
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 890
    .line 891
    .line 892
    move-result-object v0

    .line 893
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 894
    .line 895
    .line 896
    move-result-object v0

    .line 897
    check-cast v0, Ljava/lang/Class;

    .line 898
    .line 899
    new-instance v1, Ljava/util/ArrayList;

    .line 900
    .line 901
    const-string v2, "java"

    .line 902
    .line 903
    filled-new-array {v2, v14}, [Ljava/lang/String;

    .line 904
    .line 905
    .line 906
    move-result-object v2

    .line 907
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 908
    .line 909
    .line 910
    move-result-object v2

    .line 911
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 912
    .line 913
    .line 914
    invoke-static {v12}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 915
    .line 916
    .line 917
    move-result-object v2

    .line 918
    iget-object v5, v3, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 919
    .line 920
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClassLoader()Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 921
    .line 922
    .line 923
    move-result-object v5

    .line 924
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->getPaths()[Ljava/lang/String;

    .line 925
    .line 926
    .line 927
    move-result-object v5

    .line 928
    array-length v6, v5

    .line 929
    :goto_d
    if-ge v4, v6, :cond_26

    .line 930
    .line 931
    aget-object v8, v5, v4

    .line 932
    .line 933
    invoke-static {v2}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 934
    .line 935
    .line 936
    move-result-object v2

    .line 937
    sget-object v9, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 938
    .line 939
    invoke-static {v2, v9, v8}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 940
    .line 941
    .line 942
    move-result-object v2

    .line 943
    const/16 v17, 0x1

    .line 944
    .line 945
    add-int/lit8 v4, v4, 0x1

    .line 946
    .line 947
    goto :goto_d

    .line 948
    :cond_26
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 949
    .line 950
    .line 951
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 952
    .line 953
    .line 954
    move-result-object v0

    .line 955
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 956
    .line 957
    .line 958
    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 959
    .line 960
    .line 961
    move-result-object v0

    .line 962
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 963
    .line 964
    .line 965
    iget-object v0, v3, Lorg/bytedeco/javacpp/tools/Builder;->commandExecutor:Lorg/bytedeco/javacpp/tools/CommandExecutor;

    .line 966
    .line 967
    iget-object v2, v3, Lorg/bytedeco/javacpp/tools/Builder;->workingDirectory:Ljava/io/File;

    .line 968
    .line 969
    iget-object v3, v3, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 970
    .line 971
    invoke-virtual {v0, v1, v2, v3}, Lorg/bytedeco/javacpp/tools/CommandExecutor;->executeCommand(Ljava/util/List;Ljava/io/File;Ljava/util/Map;)I

    .line 972
    .line 973
    .line 974
    move-result v0

    .line 975
    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    .line 976
    .line 977
    .line 978
    :cond_27
    return-void
.end method

.method public static printHelp()V
    .locals 4

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/tools/Builder;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getPackage()Ljava/lang/Package;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Package;->getImplementationVersion()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const-string v0, "unknown"

    .line 14
    .line 15
    :cond_0
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 16
    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v3, "JavaCPP version "

    .line 20
    .line 21
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, "\nCopyright (C) 2011-2022 Samuel Audet <samuel.audet@gmail.com>\nProject site: https://github.com/bytedeco/javacpp"

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/io/PrintStream;->println()V

    .line 42
    .line 43
    .line 44
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 45
    .line 46
    const-string v1, "Usage: java -jar javacpp.jar [options] [class or package (suffixed with .* or .**)] [commands]"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/io/PrintStream;->println()V

    .line 54
    .line 55
    .line 56
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 57
    .line 58
    const-string v1, "where options include:"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/io/PrintStream;->println()V

    .line 66
    .line 67
    .line 68
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 69
    .line 70
    const-string v1, "    -classpath <path>      Load user classes from path"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 76
    .line 77
    const-string v1, "    -encoding <name>       Character encoding used for input and output files"

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 83
    .line 84
    const-string v1, "    -d <directory>         Output all generated files to directory"

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 90
    .line 91
    const-string v1, "    -o <name>              Output everything in a file named after given name"

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 97
    .line 98
    const-string v1, "    -clean                 Delete the output directory before generating anything in it"

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 104
    .line 105
    const-string v1, "    -nogenerate            Do not try to generate C++ source files, only try to parse header files"

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 111
    .line 112
    const-string v1, "    -nocompile             Do not compile or delete the generated C++ source files"

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 118
    .line 119
    const-string v1, "    -nodelete              Do not delete generated C++ JNI files after compilation"

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 125
    .line 126
    const-string v1, "    -header                Generate header file with declarations of callbacks functions"

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 132
    .line 133
    const-string v1, "    -copylibs              Copy to output directory dependent libraries (link and preload)"

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 139
    .line 140
    const-string v1, "    -copyresources         Copy to output directory resources listed in properties"

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 146
    .line 147
    const-string v1, "    -configdir <directory> Also create config files for GraalVM native-image in directory"

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 153
    .line 154
    const-string v1, "    -jarprefix <prefix>    Also create a JAR file named \"<prefix>-<platform>.jar\""

    .line 155
    .line 156
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 160
    .line 161
    const-string v1, "    -properties <resource> Load all platform properties from resource"

    .line 162
    .line 163
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 167
    .line 168
    const-string v1, "    -propertyfile <file>   Load all platform properties from file"

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 174
    .line 175
    const-string v1, "    -D<property>=<value>   Set platform property to value"

    .line 176
    .line 177
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 181
    .line 182
    const-string v1, "    -Xcompiler <option>    Pass option directly to compiler"

    .line 183
    .line 184
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 188
    .line 189
    invoke-virtual {v0}, Ljava/io/PrintStream;->println()V

    .line 190
    .line 191
    .line 192
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 193
    .line 194
    const-string v1, "and where optional commands include:"

    .line 195
    .line 196
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 200
    .line 201
    invoke-virtual {v0}, Ljava/io/PrintStream;->println()V

    .line 202
    .line 203
    .line 204
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 205
    .line 206
    const-string v1, "    -clear                 Before doing anything else, delete all files from the cache"

    .line 207
    .line 208
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 212
    .line 213
    const-string v1, "    -mod <file>            Output a module-info.java file for native JAR where module name is the package of the first class"

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 219
    .line 220
    const-string v1, "    -exec [args...]        After build, call java command on the first class"

    .line 221
    .line 222
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 226
    .line 227
    const-string v1, "    -print <property>      Print the given platform property, for example, \"platform.includepath\", and exit"

    .line 228
    .line 229
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 233
    .line 234
    const-string v1, "                           \"platform.includepath\" has jni.h, jni_md.h, etc, and \"platform.linkpath\", the jvm library"

    .line 235
    .line 236
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 240
    .line 241
    invoke-virtual {v0}, Ljava/io/PrintStream;->println()V

    .line 242
    .line 243
    .line 244
    return-void
.end method


# virtual methods
.method public varargs addProperty(Ljava/lang/String;[Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 7

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    array-length v0, p2

    .line 4
    if-lez v0, :cond_3

    .line 5
    .line 6
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 7
    .line 8
    const-string v1, "platform.path.separator"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 15
    .line 16
    const-string v2, ""

    .line 17
    .line 18
    invoke-virtual {v1, p1, v2}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    array-length v2, p2

    .line 23
    const/4 v3, 0x0

    .line 24
    :goto_0
    if-ge v3, v2, :cond_2

    .line 25
    .line 26
    aget-object v4, p2, v3

    .line 27
    .line 28
    invoke-static {v1}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-static {v0, v4}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    :cond_1
    :goto_1
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    add-int/lit8 v3, v3, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget-object p2, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 60
    .line 61
    invoke-virtual {p2, p1, v1}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    :cond_3
    return-object p0
.end method

.method public build()[Ljava/io/File;
    .locals 26
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;,
            Lorg/bytedeco/javacpp/tools/ParserException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->buildCommand:[Ljava/lang/String;

    .line 4
    .line 5
    const-string v2, "platform.link"

    .line 6
    .line 7
    const-string v3, "platform.preload"

    .line 8
    .line 9
    const-string v4, "Could not load platform properties for "

    .line 10
    .line 11
    const-string v5, ""

    .line 12
    .line 13
    const/4 v7, 0x1

    .line 14
    if-eqz v0, :cond_13

    .line 15
    .line 16
    array-length v9, v0

    .line 17
    if-lez v9, :cond_13

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v9, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 24
    .line 25
    const-string v10, "platform.buildpath"

    .line 26
    .line 27
    invoke-virtual {v9, v10, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v9

    .line 31
    iget-object v10, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 32
    .line 33
    const-string v11, "platform.linkresource"

    .line 34
    .line 35
    invoke-virtual {v10, v11, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    iget-object v11, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 40
    .line 41
    const-string v12, "platform.buildresource"

    .line 42
    .line 43
    invoke-virtual {v11, v12, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    iget-object v12, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 48
    .line 49
    const-string v13, "platform.path.separator"

    .line 50
    .line 51
    invoke-virtual {v12, v13}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    new-instance v13, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object v14, v1, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 61
    .line 62
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClasses()Ljava/util/Collection;

    .line 63
    .line 64
    .line 65
    move-result-object v14

    .line 66
    invoke-interface {v14}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object v14

    .line 70
    const/4 v15, 0x0

    .line 71
    :goto_0
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v16

    .line 75
    if-eqz v16, :cond_2

    .line 76
    .line 77
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v16

    .line 81
    move-object/from16 v8, v16

    .line 82
    .line 83
    check-cast v8, Ljava/lang/Class;

    .line 84
    .line 85
    invoke-static {v8}, Lorg/bytedeco/javacpp/Loader;->getEnclosingClass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    if-eq v6, v8, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    iget-object v6, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 93
    .line 94
    invoke-static {v8, v6, v7}, Lorg/bytedeco/javacpp/Loader;->loadProperties(Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 95
    .line 96
    .line 97
    move-result-object v15

    .line 98
    invoke-virtual {v15}, Lorg/bytedeco/javacpp/ClassProperties;->isLoaded()Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-nez v6, :cond_1

    .line 103
    .line 104
    iget-object v6, v1, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 105
    .line 106
    move/from16 v18, v7

    .line 107
    .line 108
    new-instance v7, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-virtual {v6, v7}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_1
    move/from16 v18, v7

    .line 125
    .line 126
    invoke-virtual {v15, v3}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 131
    .line 132
    .line 133
    invoke-virtual {v15, v2}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 138
    .line 139
    .line 140
    :goto_1
    move/from16 v7, v18

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_2
    move/from16 v18, v7

    .line 144
    .line 145
    if-nez v15, :cond_3

    .line 146
    .line 147
    new-instance v15, Lorg/bytedeco/javacpp/ClassProperties;

    .line 148
    .line 149
    iget-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 150
    .line 151
    invoke-direct {v15, v2}, Lorg/bytedeco/javacpp/ClassProperties;-><init>(Ljava/util/Properties;)V

    .line 152
    .line 153
    .line 154
    :cond_3
    iget-boolean v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->header:Z

    .line 155
    .line 156
    invoke-virtual {v1, v15, v2}, Lorg/bytedeco/javacpp/tools/Builder;->includeJavaPaths(Lorg/bytedeco/javacpp/ClassProperties;Z)V

    .line 157
    .line 158
    .line 159
    iget-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 160
    .line 161
    if-nez v2, :cond_4

    .line 162
    .line 163
    new-instance v2, Ljava/util/HashMap;

    .line 164
    .line 165
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 166
    .line 167
    .line 168
    iput-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 169
    .line 170
    :cond_4
    invoke-virtual {v15}, Ljava/util/AbstractMap;->entrySet()Ljava/util/Set;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 179
    .line 180
    .line 181
    move-result v3

    .line 182
    if-eqz v3, :cond_7

    .line 183
    .line 184
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    check-cast v3, Ljava/util/Map$Entry;

    .line 189
    .line 190
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    check-cast v4, Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    const/16 v6, 0x2e

    .line 201
    .line 202
    const/16 v7, 0x5f

    .line 203
    .line 204
    invoke-virtual {v4, v6, v7}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    check-cast v3, Ljava/util/List;

    .line 213
    .line 214
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    move-object v6, v5

    .line 219
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 220
    .line 221
    .line 222
    move-result v7

    .line 223
    if-eqz v7, :cond_6

    .line 224
    .line 225
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    check-cast v7, Ljava/lang/String;

    .line 230
    .line 231
    invoke-static {v6}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    move-result-object v8

    .line 235
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 236
    .line 237
    .line 238
    move-result v13

    .line 239
    if-lez v13, :cond_5

    .line 240
    .line 241
    invoke-virtual {v6, v12}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 242
    .line 243
    .line 244
    move-result v6

    .line 245
    if-nez v6, :cond_5

    .line 246
    .line 247
    invoke-static {v12, v7}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    :cond_5
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 252
    .line 253
    .line 254
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v6

    .line 258
    goto :goto_3

    .line 259
    :cond_6
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 260
    .line 261
    invoke-interface {v3, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    goto :goto_2

    .line 265
    :cond_7
    sget-object v2, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 266
    .line 267
    invoke-virtual {v9, v12, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    if-gtz v3, :cond_8

    .line 276
    .line 277
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 278
    .line 279
    .line 280
    move-result v3

    .line 281
    if-lez v3, :cond_11

    .line 282
    .line 283
    :cond_8
    invoke-virtual {v11, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    array-length v4, v3

    .line 288
    const/4 v5, 0x0

    .line 289
    :goto_4
    if-ge v5, v4, :cond_f

    .line 290
    .line 291
    aget-object v6, v3, v5

    .line 292
    .line 293
    invoke-static {v6}, Lorg/bytedeco/javacpp/Loader;->cacheResources(Ljava/lang/String;)[Ljava/io/File;

    .line 294
    .line 295
    .line 296
    move-result-object v6

    .line 297
    array-length v7, v6

    .line 298
    const/4 v8, 0x0

    .line 299
    :goto_5
    if-ge v8, v7, :cond_e

    .line 300
    .line 301
    aget-object v9, v6, v8

    .line 302
    .line 303
    invoke-static {v9}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v11

    .line 307
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 308
    .line 309
    .line 310
    move-result v13

    .line 311
    if-lez v13, :cond_9

    .line 312
    .line 313
    sget-object v13, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 314
    .line 315
    invoke-virtual {v2, v13}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 316
    .line 317
    .line 318
    move-result v14

    .line 319
    if-nez v14, :cond_9

    .line 320
    .line 321
    invoke-static {v2, v13}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    :cond_9
    invoke-static {v2, v11}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    new-instance v13, Ljava/util/ArrayList;

    .line 330
    .line 331
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v10, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v14

    .line 338
    move-object/from16 v19, v2

    .line 339
    .line 340
    array-length v2, v14

    .line 341
    move-object/from16 v20, v3

    .line 342
    .line 343
    const/4 v3, 0x0

    .line 344
    :goto_6
    if-ge v3, v2, :cond_c

    .line 345
    .line 346
    aget-object v21, v14, v3

    .line 347
    .line 348
    move/from16 v22, v2

    .line 349
    .line 350
    invoke-static/range {v21 .. v21}, Lorg/bytedeco/javacpp/Loader;->cacheResources(Ljava/lang/String;)[Ljava/io/File;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    move/from16 v21, v3

    .line 355
    .line 356
    array-length v3, v2

    .line 357
    move-object/from16 v23, v2

    .line 358
    .line 359
    const/4 v2, 0x0

    .line 360
    :goto_7
    if-ge v2, v3, :cond_b

    .line 361
    .line 362
    aget-object v24, v23, v2

    .line 363
    .line 364
    move/from16 v25, v2

    .line 365
    .line 366
    invoke-static/range {v24 .. v24}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    invoke-virtual {v2, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 371
    .line 372
    .line 373
    move-result v24

    .line 374
    if-eqz v24, :cond_a

    .line 375
    .line 376
    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v24

    .line 380
    if-nez v24, :cond_a

    .line 381
    .line 382
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    :cond_a
    add-int/lit8 v2, v25, 0x1

    .line 386
    .line 387
    goto :goto_7

    .line 388
    :cond_b
    add-int/lit8 v3, v21, 0x1

    .line 389
    .line 390
    move/from16 v2, v22

    .line 391
    .line 392
    goto :goto_6

    .line 393
    :cond_c
    invoke-virtual {v9}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    if-eqz v2, :cond_d

    .line 398
    .line 399
    array-length v3, v2

    .line 400
    const/4 v9, 0x0

    .line 401
    :goto_8
    if-ge v9, v3, :cond_d

    .line 402
    .line 403
    aget-object v11, v2, v9

    .line 404
    .line 405
    invoke-virtual {v11}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v11

    .line 409
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 410
    .line 411
    .line 412
    move-result v14

    .line 413
    new-array v14, v14, [Ljava/lang/String;

    .line 414
    .line 415
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v14

    .line 419
    check-cast v14, [Ljava/lang/String;

    .line 420
    .line 421
    move-object/from16 v21, v2

    .line 422
    .line 423
    const/4 v2, 0x0

    .line 424
    invoke-static {v11, v15, v2, v14}, Lorg/bytedeco/javacpp/Loader;->createLibraryLink(Ljava/lang/String;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    add-int/lit8 v9, v9, 0x1

    .line 428
    .line 429
    move-object/from16 v2, v21

    .line 430
    .line 431
    goto :goto_8

    .line 432
    :cond_d
    add-int/lit8 v8, v8, 0x1

    .line 433
    .line 434
    move-object/from16 v2, v19

    .line 435
    .line 436
    move-object/from16 v3, v20

    .line 437
    .line 438
    goto/16 :goto_5

    .line 439
    .line 440
    :cond_e
    move-object/from16 v20, v3

    .line 441
    .line 442
    add-int/lit8 v5, v5, 0x1

    .line 443
    .line 444
    goto/16 :goto_4

    .line 445
    .line 446
    :cond_f
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 447
    .line 448
    .line 449
    move-result v3

    .line 450
    if-lez v3, :cond_11

    .line 451
    .line 452
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 453
    .line 454
    if-nez v3, :cond_10

    .line 455
    .line 456
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 457
    .line 458
    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    .line 459
    .line 460
    .line 461
    iput-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 462
    .line 463
    :cond_10
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 464
    .line 465
    const-string v4, "BUILD_PATH"

    .line 466
    .line 467
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    iget-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 471
    .line 472
    const-string v3, "BUILD_PATH_SEPARATOR"

    .line 473
    .line 474
    sget-object v4, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 475
    .line 476
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    :cond_11
    iget-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->commandExecutor:Lorg/bytedeco/javacpp/tools/CommandExecutor;

    .line 480
    .line 481
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->workingDirectory:Ljava/io/File;

    .line 482
    .line 483
    iget-object v1, v1, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 484
    .line 485
    invoke-virtual {v2, v0, v3, v1}, Lorg/bytedeco/javacpp/tools/CommandExecutor;->executeCommand(Ljava/util/List;Ljava/io/File;Ljava/util/Map;)I

    .line 486
    .line 487
    .line 488
    move-result v0

    .line 489
    if-nez v0, :cond_12

    .line 490
    .line 491
    const/16 v16, 0x0

    .line 492
    .line 493
    return-object v16

    .line 494
    :cond_12
    new-instance v1, Ljava/lang/RuntimeException;

    .line 495
    .line 496
    const-string v2, "Process exited with an error: "

    .line 497
    .line 498
    invoke-static {v0, v2}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v0

    .line 502
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 503
    .line 504
    .line 505
    throw v1

    .line 506
    :cond_13
    move/from16 v18, v7

    .line 507
    .line 508
    new-instance v6, Ljava/util/ArrayList;

    .line 509
    .line 510
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 511
    .line 512
    .line 513
    new-instance v7, Ljava/util/ArrayList;

    .line 514
    .line 515
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 516
    .line 517
    .line 518
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 519
    .line 520
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClasses()Ljava/util/Collection;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 525
    .line 526
    .line 527
    move-result v0

    .line 528
    if-eqz v0, :cond_15

    .line 529
    .line 530
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->outputName:Ljava/lang/String;

    .line 531
    .line 532
    if-eqz v0, :cond_14

    .line 533
    .line 534
    const-string v8, "jnijavacpp"

    .line 535
    .line 536
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    move-result v0

    .line 540
    if-eqz v0, :cond_14

    .line 541
    .line 542
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->outputName:Ljava/lang/String;

    .line 543
    .line 544
    move/from16 v9, v18

    .line 545
    .line 546
    const/4 v8, 0x0

    .line 547
    invoke-virtual {v1, v8, v0, v9, v9}, Lorg/bytedeco/javacpp/tools/Builder;->generateAndCompile([Ljava/lang/Class;Ljava/lang/String;ZZ)[Ljava/io/File;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    if-eqz v0, :cond_15

    .line 552
    .line 553
    array-length v8, v0

    .line 554
    if-lez v8, :cond_15

    .line 555
    .line 556
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 557
    .line 558
    .line 559
    move-result-object v0

    .line 560
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 561
    .line 562
    .line 563
    goto :goto_9

    .line 564
    :cond_14
    const/16 v16, 0x0

    .line 565
    .line 566
    return-object v16

    .line 567
    :cond_15
    :goto_9
    new-instance v8, Ljava/util/HashMap;

    .line 568
    .line 569
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 570
    .line 571
    .line 572
    new-instance v9, Ljava/util/HashMap;

    .line 573
    .line 574
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 575
    .line 576
    .line 577
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 578
    .line 579
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClasses()Ljava/util/Collection;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 584
    .line 585
    .line 586
    move-result-object v10

    .line 587
    :goto_a
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 588
    .line 589
    .line 590
    move-result v0

    .line 591
    const-string v11, "#"

    .line 592
    .line 593
    if-eqz v0, :cond_25

    .line 594
    .line 595
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    move-object v12, v0

    .line 600
    check-cast v12, Ljava/lang/Class;

    .line 601
    .line 602
    invoke-static {v12}, Lorg/bytedeco/javacpp/Loader;->getEnclosingClass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 603
    .line 604
    .line 605
    move-result-object v0

    .line 606
    if-eq v0, v12, :cond_16

    .line 607
    .line 608
    goto :goto_a

    .line 609
    :cond_16
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 610
    .line 611
    const/4 v13, 0x0

    .line 612
    invoke-static {v12, v0, v13}, Lorg/bytedeco/javacpp/Loader;->loadProperties(Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 613
    .line 614
    .line 615
    move-result-object v14

    .line 616
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/ClassProperties;->isLoaded()Z

    .line 617
    .line 618
    .line 619
    move-result v0

    .line 620
    if-eqz v0, :cond_1b

    .line 621
    .line 622
    invoke-virtual {v12}, Ljava/lang/Class;->getInterfaces()[Ljava/lang/Class;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    const-class v13, Lorg/bytedeco/javacpp/tools/BuildEnabled;

    .line 631
    .line 632
    invoke-interface {v0, v13}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 633
    .line 634
    .line 635
    move-result v0

    .line 636
    if-eqz v0, :cond_17

    .line 637
    .line 638
    :try_start_0
    invoke-virtual {v12}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 639
    .line 640
    .line 641
    move-result-object v0

    .line 642
    check-cast v0, Lorg/bytedeco/javacpp/tools/BuildEnabled;

    .line 643
    .line 644
    iget-object v13, v1, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 645
    .line 646
    iget-object v15, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_1

    .line 647
    .line 648
    move-object/from16 v19, v10

    .line 649
    .line 650
    :try_start_1
    iget-object v10, v1, Lorg/bytedeco/javacpp/tools/Builder;->encoding:Ljava/lang/String;

    .line 651
    .line 652
    invoke-interface {v0, v13, v15, v10}, Lorg/bytedeco/javacpp/tools/BuildEnabled;->init(Lorg/bytedeco/javacpp/tools/Logger;Ljava/util/Properties;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/ClassCastException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/InstantiationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0

    .line 653
    .line 654
    .line 655
    goto :goto_c

    .line 656
    :catch_0
    move-exception v0

    .line 657
    goto :goto_b

    .line 658
    :catch_1
    move-exception v0

    .line 659
    move-object/from16 v19, v10

    .line 660
    .line 661
    :goto_b
    iget-object v10, v1, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 662
    .line 663
    new-instance v13, Ljava/lang/StringBuilder;

    .line 664
    .line 665
    const-string v15, "Could not create an instance of "

    .line 666
    .line 667
    invoke-direct {v13, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 671
    .line 672
    .line 673
    const-string v15, ": "

    .line 674
    .line 675
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 676
    .line 677
    .line 678
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 679
    .line 680
    .line 681
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 682
    .line 683
    .line 684
    move-result-object v0

    .line 685
    invoke-virtual {v10, v0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 686
    .line 687
    .line 688
    goto :goto_c

    .line 689
    :cond_17
    move-object/from16 v19, v10

    .line 690
    .line 691
    :goto_c
    const-string v0, "global"

    .line 692
    .line 693
    invoke-virtual {v14, v0}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    move-result-object v0

    .line 697
    if-eqz v0, :cond_1c

    .line 698
    .line 699
    invoke-virtual {v12}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 700
    .line 701
    .line 702
    move-result-object v10

    .line 703
    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 704
    .line 705
    .line 706
    move-result v10

    .line 707
    if-nez v10, :cond_1c

    .line 708
    .line 709
    iget-object v10, v1, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 710
    .line 711
    invoke-virtual {v10}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClasses()Ljava/util/Collection;

    .line 712
    .line 713
    .line 714
    move-result-object v10

    .line 715
    invoke-interface {v10}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 716
    .line 717
    .line 718
    move-result-object v10

    .line 719
    const/4 v11, 0x0

    .line 720
    :goto_d
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 721
    .line 722
    .line 723
    move-result v13

    .line 724
    if-eqz v13, :cond_18

    .line 725
    .line 726
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 727
    .line 728
    .line 729
    move-result-object v13

    .line 730
    check-cast v13, Ljava/lang/Class;

    .line 731
    .line 732
    invoke-virtual {v13}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 733
    .line 734
    .line 735
    move-result-object v13

    .line 736
    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 737
    .line 738
    .line 739
    move-result v13

    .line 740
    or-int/2addr v11, v13

    .line 741
    goto :goto_d

    .line 742
    :cond_18
    iget-boolean v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->generate:Z

    .line 743
    .line 744
    if-eqz v0, :cond_1a

    .line 745
    .line 746
    if-nez v11, :cond_19

    .line 747
    .line 748
    goto :goto_f

    .line 749
    :cond_19
    :goto_e
    move-object/from16 v10, v19

    .line 750
    .line 751
    goto/16 :goto_a

    .line 752
    .line 753
    :cond_1a
    :goto_f
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 754
    .line 755
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClassLoader()Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 756
    .line 757
    .line 758
    move-result-object v0

    .line 759
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->getPaths()[Ljava/lang/String;

    .line 760
    .line 761
    .line 762
    move-result-object v0

    .line 763
    invoke-virtual {v1, v0, v12}, Lorg/bytedeco/javacpp/tools/Builder;->parse([Ljava/lang/String;Ljava/lang/Class;)[Ljava/io/File;

    .line 764
    .line 765
    .line 766
    move-result-object v0

    .line 767
    if-eqz v0, :cond_19

    .line 768
    .line 769
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 774
    .line 775
    .line 776
    goto :goto_e

    .line 777
    :cond_1b
    move-object/from16 v19, v10

    .line 778
    .line 779
    :cond_1c
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/ClassProperties;->isLoaded()Z

    .line 780
    .line 781
    .line 782
    move-result v0

    .line 783
    if-nez v0, :cond_1d

    .line 784
    .line 785
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 786
    .line 787
    const/4 v10, 0x1

    .line 788
    invoke-static {v12, v0, v10}, Lorg/bytedeco/javacpp/Loader;->loadProperties(Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 789
    .line 790
    .line 791
    move-result-object v14

    .line 792
    :cond_1d
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/ClassProperties;->isLoaded()Z

    .line 793
    .line 794
    .line 795
    move-result v0

    .line 796
    if-nez v0, :cond_1e

    .line 797
    .line 798
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 799
    .line 800
    new-instance v10, Ljava/lang/StringBuilder;

    .line 801
    .line 802
    invoke-direct {v10, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 803
    .line 804
    .line 805
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 806
    .line 807
    .line 808
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v10

    .line 812
    invoke-virtual {v0, v10}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 813
    .line 814
    .line 815
    goto :goto_e

    .line 816
    :cond_1e
    const-string v0, "platform.executable"

    .line 817
    .line 818
    invoke-virtual {v14, v0}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 819
    .line 820
    .line 821
    move-result-object v0

    .line 822
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 823
    .line 824
    .line 825
    move-result-object v10

    .line 826
    :goto_10
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 827
    .line 828
    .line 829
    move-result v12

    .line 830
    if-eqz v12, :cond_20

    .line 831
    .line 832
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 833
    .line 834
    .line 835
    move-result-object v12

    .line 836
    check-cast v12, Ljava/lang/String;

    .line 837
    .line 838
    invoke-virtual {v12, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 839
    .line 840
    .line 841
    move-result-object v12

    .line 842
    const/16 v17, 0x0

    .line 843
    .line 844
    aget-object v12, v12, v17

    .line 845
    .line 846
    invoke-virtual {v8, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 847
    .line 848
    .line 849
    move-result-object v13

    .line 850
    check-cast v13, Ljava/util/LinkedHashSet;

    .line 851
    .line 852
    if-nez v13, :cond_1f

    .line 853
    .line 854
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 855
    .line 856
    .line 857
    new-instance v13, Ljava/util/LinkedHashSet;

    .line 858
    .line 859
    invoke-direct {v13}, Ljava/util/LinkedHashSet;-><init>()V

    .line 860
    .line 861
    .line 862
    invoke-virtual {v8, v12, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 863
    .line 864
    .line 865
    :cond_1f
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/ClassProperties;->getEffectiveClasses()Ljava/util/List;

    .line 866
    .line 867
    .line 868
    move-result-object v12

    .line 869
    invoke-virtual {v13, v12}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 870
    .line 871
    .line 872
    goto :goto_10

    .line 873
    :cond_20
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 874
    .line 875
    .line 876
    move-result v0

    .line 877
    if-lez v0, :cond_21

    .line 878
    .line 879
    goto/16 :goto_e

    .line 880
    .line 881
    :cond_21
    iget-object v0, v1, Lorg/bytedeco/javacpp/tools/Builder;->outputName:Ljava/lang/String;

    .line 882
    .line 883
    if-eqz v0, :cond_22

    .line 884
    .line 885
    goto :goto_11

    .line 886
    :cond_22
    const-string v0, "platform.library"

    .line 887
    .line 888
    invoke-virtual {v14, v0, v5}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v0

    .line 892
    :goto_11
    iget-boolean v10, v1, Lorg/bytedeco/javacpp/tools/Builder;->generate:Z

    .line 893
    .line 894
    if-eqz v10, :cond_19

    .line 895
    .line 896
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 897
    .line 898
    .line 899
    move-result v10

    .line 900
    if-nez v10, :cond_23

    .line 901
    .line 902
    goto/16 :goto_e

    .line 903
    .line 904
    :cond_23
    invoke-virtual {v9, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 905
    .line 906
    .line 907
    move-result-object v10

    .line 908
    check-cast v10, Ljava/util/LinkedHashSet;

    .line 909
    .line 910
    if-nez v10, :cond_24

    .line 911
    .line 912
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 913
    .line 914
    .line 915
    new-instance v10, Ljava/util/LinkedHashSet;

    .line 916
    .line 917
    invoke-direct {v10}, Ljava/util/LinkedHashSet;-><init>()V

    .line 918
    .line 919
    .line 920
    invoke-virtual {v9, v0, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 921
    .line 922
    .line 923
    :cond_24
    invoke-virtual {v14}, Lorg/bytedeco/javacpp/ClassProperties;->getEffectiveClasses()Ljava/util/List;

    .line 924
    .line 925
    .line 926
    move-result-object v0

    .line 927
    invoke-virtual {v10, v0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 928
    .line 929
    .line 930
    goto/16 :goto_e

    .line 931
    .line 932
    :cond_25
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 933
    .line 934
    .line 935
    move-result-object v0

    .line 936
    const/4 v13, 0x0

    .line 937
    :goto_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 938
    .line 939
    .line 940
    move-result v4

    .line 941
    if-eqz v4, :cond_3f

    .line 942
    .line 943
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 944
    .line 945
    .line 946
    move-result-object v4

    .line 947
    check-cast v4, Ljava/lang/String;

    .line 948
    .line 949
    invoke-virtual {v8, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 950
    .line 951
    .line 952
    move-result-object v7

    .line 953
    check-cast v7, Ljava/util/LinkedHashSet;

    .line 954
    .line 955
    invoke-virtual {v9, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 956
    .line 957
    .line 958
    move-result-object v10

    .line 959
    check-cast v10, Ljava/util/LinkedHashSet;

    .line 960
    .line 961
    const-string v12, "Copying "

    .line 962
    .line 963
    if-eqz v7, :cond_29

    .line 964
    .line 965
    invoke-virtual {v7}, Ljava/util/AbstractCollection;->size()I

    .line 966
    .line 967
    .line 968
    move-result v10

    .line 969
    new-array v10, v10, [Ljava/lang/Class;

    .line 970
    .line 971
    invoke-virtual {v7, v10}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 972
    .line 973
    .line 974
    move-result-object v7

    .line 975
    check-cast v7, [Ljava/lang/Class;

    .line 976
    .line 977
    iget-object v10, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 978
    .line 979
    const/4 v14, 0x1

    .line 980
    invoke-static {v7, v10, v14}, Lorg/bytedeco/javacpp/Loader;->loadProperties([Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 981
    .line 982
    .line 983
    move-result-object v10

    .line 984
    const-string v14, "platform.executable.prefix"

    .line 985
    .line 986
    invoke-virtual {v10, v14, v5}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 987
    .line 988
    .line 989
    move-result-object v14

    .line 990
    const-string v15, "platform.executable.suffix"

    .line 991
    .line 992
    invoke-virtual {v10, v15, v5}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 993
    .line 994
    .line 995
    move-result-object v15

    .line 996
    invoke-static {v14, v4, v15}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 997
    .line 998
    .line 999
    move-result-object v14

    .line 1000
    const-string v15, "platform.executablepath"

    .line 1001
    .line 1002
    invoke-virtual {v10, v15}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v10

    .line 1006
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v10

    .line 1010
    :goto_13
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 1011
    .line 1012
    .line 1013
    move-result v15

    .line 1014
    if-eqz v15, :cond_28

    .line 1015
    .line 1016
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1017
    .line 1018
    .line 1019
    move-result-object v15

    .line 1020
    check-cast v15, Ljava/lang/String;

    .line 1021
    .line 1022
    move-object/from16 v19, v0

    .line 1023
    .line 1024
    filled-new-array {v14}, [Ljava/lang/String;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v0

    .line 1028
    invoke-static {v15, v0}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v0

    .line 1032
    move-object/from16 v20, v8

    .line 1033
    .line 1034
    move-object/from16 v21, v9

    .line 1035
    .line 1036
    const/4 v8, 0x0

    .line 1037
    new-array v9, v8, [Ljava/nio/file/LinkOption;

    .line 1038
    .line 1039
    invoke-static {v0, v9}, Ljava/nio/file/Files;->exists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 1040
    .line 1041
    .line 1042
    move-result v9

    .line 1043
    if-nez v9, :cond_26

    .line 1044
    .line 1045
    filled-new-array {v4}, [Ljava/lang/String;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v0

    .line 1049
    invoke-static {v15, v0}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v0

    .line 1053
    :cond_26
    new-array v9, v8, [Ljava/nio/file/LinkOption;

    .line 1054
    .line 1055
    invoke-static {v0, v9}, Ljava/nio/file/Files;->exists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 1056
    .line 1057
    .line 1058
    move-result v8

    .line 1059
    if-eqz v8, :cond_27

    .line 1060
    .line 1061
    iget-object v8, v1, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 1062
    .line 1063
    new-instance v9, Ljava/lang/StringBuilder;

    .line 1064
    .line 1065
    invoke-direct {v9, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1066
    .line 1067
    .line 1068
    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1069
    .line 1070
    .line 1071
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1072
    .line 1073
    .line 1074
    move-result-object v9

    .line 1075
    invoke-virtual {v8, v9}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 1076
    .line 1077
    .line 1078
    const/4 v8, 0x0

    .line 1079
    invoke-virtual {v1, v7, v8}, Lorg/bytedeco/javacpp/tools/Builder;->getOutputPath([Ljava/lang/Class;[Ljava/lang/String;)Ljava/io/File;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v9

    .line 1083
    new-instance v8, Ljava/io/File;

    .line 1084
    .line 1085
    invoke-direct {v8, v9, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    invoke-virtual {v8}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v8

    .line 1092
    const/4 v9, 0x1

    .line 1093
    new-array v10, v9, [Ljava/nio/file/CopyOption;

    .line 1094
    .line 1095
    sget-object v14, Ljava/nio/file/StandardCopyOption;->REPLACE_EXISTING:Ljava/nio/file/StandardCopyOption;

    .line 1096
    .line 1097
    const/16 v17, 0x0

    .line 1098
    .line 1099
    aput-object v14, v10, v17

    .line 1100
    .line 1101
    invoke-static {v0, v8, v10}, Ljava/nio/file/Files;->copy(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;

    .line 1102
    .line 1103
    .line 1104
    new-array v0, v9, [Ljava/io/File;

    .line 1105
    .line 1106
    invoke-interface {v8}, Ljava/nio/file/Path;->toFile()Ljava/io/File;

    .line 1107
    .line 1108
    .line 1109
    move-result-object v8

    .line 1110
    aput-object v8, v0, v17

    .line 1111
    .line 1112
    goto :goto_16

    .line 1113
    :cond_27
    move-object/from16 v0, v19

    .line 1114
    .line 1115
    move-object/from16 v8, v20

    .line 1116
    .line 1117
    move-object/from16 v9, v21

    .line 1118
    .line 1119
    goto :goto_13

    .line 1120
    :cond_28
    move-object/from16 v19, v0

    .line 1121
    .line 1122
    move-object/from16 v20, v8

    .line 1123
    .line 1124
    move-object/from16 v21, v9

    .line 1125
    .line 1126
    const/4 v0, 0x0

    .line 1127
    goto :goto_16

    .line 1128
    :cond_29
    move-object/from16 v19, v0

    .line 1129
    .line 1130
    move-object/from16 v20, v8

    .line 1131
    .line 1132
    move-object/from16 v21, v9

    .line 1133
    .line 1134
    if-eqz v10, :cond_3e

    .line 1135
    .line 1136
    invoke-virtual {v10}, Ljava/util/AbstractCollection;->size()I

    .line 1137
    .line 1138
    .line 1139
    move-result v0

    .line 1140
    new-array v0, v0, [Ljava/lang/Class;

    .line 1141
    .line 1142
    invoke-virtual {v10, v0}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1143
    .line 1144
    .line 1145
    move-result-object v0

    .line 1146
    move-object v7, v0

    .line 1147
    check-cast v7, [Ljava/lang/Class;

    .line 1148
    .line 1149
    if-nez v13, :cond_2a

    .line 1150
    .line 1151
    const/4 v0, 0x1

    .line 1152
    goto :goto_14

    .line 1153
    :cond_2a
    const/4 v0, 0x0

    .line 1154
    :goto_14
    invoke-virtual/range {v21 .. v21}, Ljava/util/HashMap;->size()I

    .line 1155
    .line 1156
    .line 1157
    move-result v8

    .line 1158
    const/16 v18, 0x1

    .line 1159
    .line 1160
    add-int/lit8 v8, v8, -0x1

    .line 1161
    .line 1162
    if-ne v13, v8, :cond_2b

    .line 1163
    .line 1164
    move/from16 v8, v18

    .line 1165
    .line 1166
    goto :goto_15

    .line 1167
    :cond_2b
    const/4 v8, 0x0

    .line 1168
    :goto_15
    invoke-virtual {v1, v7, v4, v0, v8}, Lorg/bytedeco/javacpp/tools/Builder;->generateAndCompile([Ljava/lang/Class;Ljava/lang/String;ZZ)[Ljava/io/File;

    .line 1169
    .line 1170
    .line 1171
    move-result-object v0

    .line 1172
    add-int/lit8 v13, v13, 0x1

    .line 1173
    .line 1174
    :goto_16
    if-eqz v0, :cond_35

    .line 1175
    .line 1176
    array-length v8, v0

    .line 1177
    if-lez v8, :cond_35

    .line 1178
    .line 1179
    array-length v8, v0

    .line 1180
    const/4 v9, 0x0

    .line 1181
    :goto_17
    if-ge v9, v8, :cond_2d

    .line 1182
    .line 1183
    aget-object v10, v0, v9

    .line 1184
    .line 1185
    if-eqz v10, :cond_2c

    .line 1186
    .line 1187
    invoke-virtual {v10}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v8

    .line 1191
    goto :goto_18

    .line 1192
    :cond_2c
    const/16 v18, 0x1

    .line 1193
    .line 1194
    add-int/lit8 v9, v9, 0x1

    .line 1195
    .line 1196
    goto :goto_17

    .line 1197
    :cond_2d
    const/4 v8, 0x0

    .line 1198
    :goto_18
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v9

    .line 1202
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1203
    .line 1204
    .line 1205
    iget-boolean v9, v1, Lorg/bytedeco/javacpp/tools/Builder;->copyLibs:Z

    .line 1206
    .line 1207
    if-eqz v9, :cond_31

    .line 1208
    .line 1209
    iget-object v9, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 1210
    .line 1211
    const/4 v10, 0x0

    .line 1212
    invoke-static {v7, v9, v10}, Lorg/bytedeco/javacpp/Loader;->loadProperties([Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v9

    .line 1216
    new-instance v10, Ljava/util/ArrayList;

    .line 1217
    .line 1218
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 1219
    .line 1220
    .line 1221
    invoke-virtual {v9, v3}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v14

    .line 1225
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1226
    .line 1227
    .line 1228
    invoke-virtual {v9, v2}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 1229
    .line 1230
    .line 1231
    move-result-object v14

    .line 1232
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1233
    .line 1234
    .line 1235
    iget-object v14, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 1236
    .line 1237
    const/4 v15, 0x1

    .line 1238
    invoke-static {v7, v14, v15}, Lorg/bytedeco/javacpp/Loader;->loadProperties([Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v14

    .line 1242
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v10

    .line 1246
    :goto_19
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 1247
    .line 1248
    .line 1249
    move-result v15

    .line 1250
    if-eqz v15, :cond_31

    .line 1251
    .line 1252
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v15

    .line 1256
    check-cast v15, Ljava/lang/String;

    .line 1257
    .line 1258
    move-object/from16 v22, v2

    .line 1259
    .line 1260
    invoke-virtual {v15}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v2

    .line 1264
    invoke-virtual {v2, v11}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1265
    .line 1266
    .line 1267
    move-result v2

    .line 1268
    if-nez v2, :cond_2e

    .line 1269
    .line 1270
    invoke-virtual {v15}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v2

    .line 1274
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1275
    .line 1276
    .line 1277
    move-result v2

    .line 1278
    if-nez v2, :cond_2f

    .line 1279
    .line 1280
    :cond_2e
    move-object/from16 v24, v3

    .line 1281
    .line 1282
    move-object/from16 v23, v8

    .line 1283
    .line 1284
    move-object/from16 v25, v9

    .line 1285
    .line 1286
    goto/16 :goto_1e

    .line 1287
    .line 1288
    :cond_2f
    const/4 v2, 0x0

    .line 1289
    invoke-static {v2, v9, v15}, Lorg/bytedeco/javacpp/Loader;->findLibrary(Ljava/lang/Class;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;)[Ljava/net/URL;

    .line 1290
    .line 1291
    .line 1292
    move-result-object v23

    .line 1293
    :try_start_2
    new-instance v2, Ljava/io/File;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    .line 1294
    .line 1295
    move-object/from16 v24, v3

    .line 1296
    .line 1297
    :try_start_3
    new-instance v3, Ljava/net/URI;

    .line 1298
    .line 1299
    const/16 v17, 0x0

    .line 1300
    .line 1301
    aget-object v23, v23, v17

    .line 1302
    .line 1303
    invoke-virtual/range {v23 .. v23}, Ljava/net/URL;->toURI()Ljava/net/URI;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v23
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 1307
    move-object/from16 v25, v9

    .line 1308
    .line 1309
    :try_start_4
    invoke-virtual/range {v23 .. v23}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 1310
    .line 1311
    .line 1312
    move-result-object v9

    .line 1313
    invoke-virtual {v9, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v9

    .line 1317
    aget-object v9, v9, v17

    .line 1318
    .line 1319
    invoke-direct {v3, v9}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 1320
    .line 1321
    .line 1322
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/net/URI;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 1323
    .line 1324
    .line 1325
    goto :goto_1d

    .line 1326
    :catch_2
    :goto_1a
    const/4 v2, 0x0

    .line 1327
    goto :goto_1c

    .line 1328
    :catch_3
    :goto_1b
    move-object/from16 v25, v9

    .line 1329
    .line 1330
    goto :goto_1a

    .line 1331
    :catch_4
    move-object/from16 v24, v3

    .line 1332
    .line 1333
    goto :goto_1b

    .line 1334
    :goto_1c
    invoke-static {v2, v14, v15}, Lorg/bytedeco/javacpp/Loader;->findLibrary(Ljava/lang/Class;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;)[Ljava/net/URL;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v3

    .line 1338
    :try_start_5
    new-instance v9, Ljava/io/File;

    .line 1339
    .line 1340
    new-instance v2, Ljava/net/URI;

    .line 1341
    .line 1342
    const/16 v17, 0x0

    .line 1343
    .line 1344
    aget-object v3, v3, v17

    .line 1345
    .line 1346
    invoke-virtual {v3}, Ljava/net/URL;->toURI()Ljava/net/URI;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v3

    .line 1350
    invoke-virtual {v3}, Ljava/net/URI;->toString()Ljava/lang/String;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v3

    .line 1354
    invoke-virtual {v3, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1355
    .line 1356
    .line 1357
    move-result-object v3

    .line 1358
    aget-object v3, v3, v17

    .line 1359
    .line 1360
    invoke-direct {v2, v3}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    .line 1361
    .line 1362
    .line 1363
    invoke-direct {v9, v2}, Ljava/io/File;-><init>(Ljava/net/URI;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 1364
    .line 1365
    .line 1366
    move-object v2, v9

    .line 1367
    :goto_1d
    new-instance v3, Ljava/io/File;

    .line 1368
    .line 1369
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1370
    .line 1371
    .line 1372
    move-result-object v9

    .line 1373
    invoke-direct {v3, v8, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1374
    .line 1375
    .line 1376
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 1377
    .line 1378
    .line 1379
    move-result v9

    .line 1380
    if-eqz v9, :cond_30

    .line 1381
    .line 1382
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 1383
    .line 1384
    .line 1385
    move-result v9

    .line 1386
    if-nez v9, :cond_30

    .line 1387
    .line 1388
    iget-object v9, v1, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 1389
    .line 1390
    new-instance v15, Ljava/lang/StringBuilder;

    .line 1391
    .line 1392
    invoke-direct {v15, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1393
    .line 1394
    .line 1395
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1396
    .line 1397
    .line 1398
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1399
    .line 1400
    .line 1401
    move-result-object v15

    .line 1402
    invoke-virtual {v9, v15}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 1403
    .line 1404
    .line 1405
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v2

    .line 1409
    invoke-virtual {v3}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v9

    .line 1413
    move-object/from16 v23, v8

    .line 1414
    .line 1415
    const/4 v15, 0x1

    .line 1416
    new-array v8, v15, [Ljava/nio/file/CopyOption;

    .line 1417
    .line 1418
    sget-object v18, Ljava/nio/file/StandardCopyOption;->REPLACE_EXISTING:Ljava/nio/file/StandardCopyOption;

    .line 1419
    .line 1420
    const/16 v17, 0x0

    .line 1421
    .line 1422
    aput-object v18, v8, v17

    .line 1423
    .line 1424
    invoke-static {v2, v9, v8}, Ljava/nio/file/Files;->copy(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;

    .line 1425
    .line 1426
    .line 1427
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1428
    .line 1429
    .line 1430
    array-length v2, v0

    .line 1431
    add-int/2addr v2, v15

    .line 1432
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 1433
    .line 1434
    .line 1435
    move-result-object v0

    .line 1436
    check-cast v0, [Ljava/io/File;

    .line 1437
    .line 1438
    array-length v2, v0

    .line 1439
    sub-int/2addr v2, v15

    .line 1440
    aput-object v3, v0, v2

    .line 1441
    .line 1442
    goto :goto_1e

    .line 1443
    :cond_30
    move-object/from16 v23, v8

    .line 1444
    .line 1445
    :goto_1e
    move-object/from16 v2, v22

    .line 1446
    .line 1447
    move-object/from16 v8, v23

    .line 1448
    .line 1449
    move-object/from16 v3, v24

    .line 1450
    .line 1451
    move-object/from16 v9, v25

    .line 1452
    .line 1453
    goto/16 :goto_19

    .line 1454
    .line 1455
    :catch_5
    move-object/from16 v23, v8

    .line 1456
    .line 1457
    iget-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 1458
    .line 1459
    const-string v3, "Could not find library "

    .line 1460
    .line 1461
    invoke-virtual {v3, v15}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v3

    .line 1465
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 1466
    .line 1467
    .line 1468
    goto :goto_1e

    .line 1469
    :cond_31
    move-object/from16 v22, v2

    .line 1470
    .line 1471
    move-object/from16 v24, v3

    .line 1472
    .line 1473
    move-object/from16 v23, v8

    .line 1474
    .line 1475
    iget-boolean v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->copyResources:Z

    .line 1476
    .line 1477
    if-eqz v2, :cond_36

    .line 1478
    .line 1479
    iget-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 1480
    .line 1481
    const/4 v8, 0x0

    .line 1482
    invoke-static {v7, v2, v8}, Lorg/bytedeco/javacpp/Loader;->loadProperties([Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 1483
    .line 1484
    .line 1485
    move-result-object v2

    .line 1486
    const-string v3, "platform.resource"

    .line 1487
    .line 1488
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 1489
    .line 1490
    .line 1491
    move-result-object v2

    .line 1492
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 1493
    .line 1494
    const/4 v15, 0x1

    .line 1495
    invoke-static {v7, v3, v15}, Lorg/bytedeco/javacpp/Loader;->loadProperties([Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 1496
    .line 1497
    .line 1498
    move-result-object v3

    .line 1499
    const-string v7, "platform.resourcepath"

    .line 1500
    .line 1501
    invoke-virtual {v3, v7}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 1502
    .line 1503
    .line 1504
    move-result-object v3

    .line 1505
    invoke-virtual/range {v23 .. v23}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 1506
    .line 1507
    .line 1508
    move-result-object v7

    .line 1509
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1510
    .line 1511
    .line 1512
    move-result-object v2

    .line 1513
    :goto_1f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1514
    .line 1515
    .line 1516
    move-result v8

    .line 1517
    if-eqz v8, :cond_36

    .line 1518
    .line 1519
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v8

    .line 1523
    check-cast v8, Ljava/lang/String;

    .line 1524
    .line 1525
    invoke-interface {v7, v8}, Ljava/nio/file/Path;->resolve(Ljava/lang/String;)Ljava/nio/file/Path;

    .line 1526
    .line 1527
    .line 1528
    move-result-object v9

    .line 1529
    const/4 v10, 0x0

    .line 1530
    new-array v14, v10, [Ljava/nio/file/LinkOption;

    .line 1531
    .line 1532
    invoke-static {v9, v14}, Ljava/nio/file/Files;->exists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 1533
    .line 1534
    .line 1535
    move-result v14

    .line 1536
    if-nez v14, :cond_32

    .line 1537
    .line 1538
    new-array v14, v10, [Ljava/nio/file/attribute/FileAttribute;

    .line 1539
    .line 1540
    invoke-static {v9, v14}, Ljava/nio/file/Files;->createDirectories(Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;

    .line 1541
    .line 1542
    .line 1543
    :cond_32
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 1544
    .line 1545
    .line 1546
    move-result-object v10

    .line 1547
    :goto_20
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 1548
    .line 1549
    .line 1550
    move-result v14

    .line 1551
    if-eqz v14, :cond_34

    .line 1552
    .line 1553
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1554
    .line 1555
    .line 1556
    move-result-object v14

    .line 1557
    check-cast v14, Ljava/lang/String;

    .line 1558
    .line 1559
    filled-new-array {v8}, [Ljava/lang/String;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v15

    .line 1563
    invoke-static {v14, v15}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 1564
    .line 1565
    .line 1566
    move-result-object v14

    .line 1567
    move-object/from16 v23, v2

    .line 1568
    .line 1569
    const/4 v15, 0x0

    .line 1570
    new-array v2, v15, [Ljava/nio/file/LinkOption;

    .line 1571
    .line 1572
    invoke-static {v14, v2}, Ljava/nio/file/Files;->exists(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z

    .line 1573
    .line 1574
    .line 1575
    move-result v2

    .line 1576
    if-eqz v2, :cond_33

    .line 1577
    .line 1578
    iget-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 1579
    .line 1580
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1581
    .line 1582
    invoke-direct {v8, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1583
    .line 1584
    .line 1585
    invoke-virtual {v8, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1586
    .line 1587
    .line 1588
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1589
    .line 1590
    .line 1591
    move-result-object v8

    .line 1592
    invoke-virtual {v2, v8}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 1593
    .line 1594
    .line 1595
    sget-object v2, Ljava/nio/file/FileVisitOption;->FOLLOW_LINKS:Ljava/nio/file/FileVisitOption;

    .line 1596
    .line 1597
    invoke-static {v2}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 1598
    .line 1599
    .line 1600
    move-result-object v2

    .line 1601
    new-instance v8, Lorg/bytedeco/javacpp/tools/Builder$2;

    .line 1602
    .line 1603
    invoke-direct {v8, v1, v9, v14}, Lorg/bytedeco/javacpp/tools/Builder$2;-><init>(Lorg/bytedeco/javacpp/tools/Builder;Ljava/nio/file/Path;Ljava/nio/file/Path;)V

    .line 1604
    .line 1605
    .line 1606
    const v9, 0x7fffffff

    .line 1607
    .line 1608
    .line 1609
    invoke-static {v14, v2, v9, v8}, Ljava/nio/file/Files;->walkFileTree(Ljava/nio/file/Path;Ljava/util/Set;ILjava/nio/file/FileVisitor;)Ljava/nio/file/Path;

    .line 1610
    .line 1611
    .line 1612
    array-length v2, v0

    .line 1613
    const/16 v18, 0x1

    .line 1614
    .line 1615
    add-int/lit8 v2, v2, 0x1

    .line 1616
    .line 1617
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 1618
    .line 1619
    .line 1620
    move-result-object v0

    .line 1621
    check-cast v0, [Ljava/io/File;

    .line 1622
    .line 1623
    array-length v2, v0

    .line 1624
    add-int/lit8 v2, v2, -0x1

    .line 1625
    .line 1626
    invoke-interface {v14}, Ljava/nio/file/Path;->toFile()Ljava/io/File;

    .line 1627
    .line 1628
    .line 1629
    move-result-object v8

    .line 1630
    aput-object v8, v0, v2

    .line 1631
    .line 1632
    goto :goto_21

    .line 1633
    :cond_33
    move-object/from16 v2, v23

    .line 1634
    .line 1635
    goto :goto_20

    .line 1636
    :cond_34
    move-object/from16 v23, v2

    .line 1637
    .line 1638
    :goto_21
    move-object/from16 v2, v23

    .line 1639
    .line 1640
    goto :goto_1f

    .line 1641
    :cond_35
    move-object/from16 v22, v2

    .line 1642
    .line 1643
    move-object/from16 v24, v3

    .line 1644
    .line 1645
    :cond_36
    iget-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 1646
    .line 1647
    if-eqz v2, :cond_3d

    .line 1648
    .line 1649
    new-instance v2, Ljava/io/File;

    .line 1650
    .line 1651
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 1652
    .line 1653
    const-string v7, "/resource-config.json"

    .line 1654
    .line 1655
    invoke-static {v4, v7}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1656
    .line 1657
    .line 1658
    move-result-object v4

    .line 1659
    invoke-direct {v2, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1660
    .line 1661
    .line 1662
    invoke-virtual {v2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 1663
    .line 1664
    .line 1665
    move-result-object v3

    .line 1666
    if-eqz v3, :cond_37

    .line 1667
    .line 1668
    invoke-virtual {v3}, Ljava/io/File;->mkdirs()Z

    .line 1669
    .line 1670
    .line 1671
    :cond_37
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 1672
    .line 1673
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1674
    .line 1675
    const-string v7, "Generating "

    .line 1676
    .line 1677
    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1678
    .line 1679
    .line 1680
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1681
    .line 1682
    .line 1683
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1684
    .line 1685
    .line 1686
    move-result-object v4

    .line 1687
    invoke-virtual {v3, v4}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 1688
    .line 1689
    .line 1690
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->encoding:Ljava/lang/String;

    .line 1691
    .line 1692
    if-eqz v3, :cond_38

    .line 1693
    .line 1694
    new-instance v3, Ljava/io/PrintWriter;

    .line 1695
    .line 1696
    iget-object v4, v1, Lorg/bytedeco/javacpp/tools/Builder;->encoding:Ljava/lang/String;

    .line 1697
    .line 1698
    invoke-direct {v3, v2, v4}, Ljava/io/PrintWriter;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 1699
    .line 1700
    .line 1701
    goto :goto_22

    .line 1702
    :cond_38
    new-instance v3, Ljava/io/PrintWriter;

    .line 1703
    .line 1704
    invoke-direct {v3, v2}, Ljava/io/PrintWriter;-><init>(Ljava/io/File;)V

    .line 1705
    .line 1706
    .line 1707
    :goto_22
    :try_start_6
    const-string v4, "{"

    .line 1708
    .line 1709
    invoke-virtual {v3, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 1710
    .line 1711
    .line 1712
    const-string v4, "  \"resources\": ["

    .line 1713
    .line 1714
    invoke-virtual {v3, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 1715
    .line 1716
    .line 1717
    const-string v4, "    {\"pattern\": \"META-INF/.*\"},"

    .line 1718
    .line 1719
    invoke-virtual {v3, v4}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 1720
    .line 1721
    .line 1722
    const-string v4, "    {\"pattern\": \"org/bytedeco/javacpp/properties/.*\"}"

    .line 1723
    .line 1724
    invoke-virtual {v3, v4}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 1725
    .line 1726
    .line 1727
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1728
    .line 1729
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 1730
    .line 1731
    .line 1732
    const-string v7, ","

    .line 1733
    .line 1734
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1735
    .line 1736
    .line 1737
    invoke-static {}, Ljava/lang/System;->lineSeparator()Ljava/lang/String;

    .line 1738
    .line 1739
    .line 1740
    move-result-object v7

    .line 1741
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1742
    .line 1743
    .line 1744
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1745
    .line 1746
    .line 1747
    move-result-object v4

    .line 1748
    if-eqz v0, :cond_39

    .line 1749
    .line 1750
    const/4 v8, 0x0

    .line 1751
    goto :goto_23

    .line 1752
    :cond_39
    const/4 v8, 0x0

    .line 1753
    new-array v0, v8, [Ljava/io/File;

    .line 1754
    .line 1755
    :goto_23
    array-length v7, v0

    .line 1756
    move v9, v8

    .line 1757
    :goto_24
    if-ge v9, v7, :cond_3c

    .line 1758
    .line 1759
    aget-object v10, v0, v9

    .line 1760
    .line 1761
    if-eqz v10, :cond_3b

    .line 1762
    .line 1763
    invoke-virtual {v10}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 1764
    .line 1765
    .line 1766
    move-result-object v12

    .line 1767
    iget-object v14, v1, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 1768
    .line 1769
    invoke-virtual {v14}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v14

    .line 1773
    invoke-interface {v12, v14}, Ljava/nio/file/Path;->startsWith(Ljava/nio/file/Path;)Z

    .line 1774
    .line 1775
    .line 1776
    move-result v12

    .line 1777
    if-nez v12, :cond_3b

    .line 1778
    .line 1779
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1780
    .line 1781
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1782
    .line 1783
    .line 1784
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1785
    .line 1786
    .line 1787
    const-string v14, "    {\"pattern\": \".*/"

    .line 1788
    .line 1789
    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1790
    .line 1791
    .line 1792
    invoke-virtual {v10}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 1793
    .line 1794
    .line 1795
    move-result-object v14

    .line 1796
    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1797
    .line 1798
    .line 1799
    invoke-virtual {v10}, Ljava/io/File;->isDirectory()Z

    .line 1800
    .line 1801
    .line 1802
    move-result v10

    .line 1803
    if-eqz v10, :cond_3a

    .line 1804
    .line 1805
    const-string v10, "/.*"

    .line 1806
    .line 1807
    goto :goto_25

    .line 1808
    :catchall_0
    move-exception v0

    .line 1809
    move-object v1, v0

    .line 1810
    goto :goto_26

    .line 1811
    :cond_3a
    move-object v10, v5

    .line 1812
    :goto_25
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1813
    .line 1814
    .line 1815
    const-string v10, "\"}"

    .line 1816
    .line 1817
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1818
    .line 1819
    .line 1820
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1821
    .line 1822
    .line 1823
    move-result-object v10

    .line 1824
    invoke-virtual {v3, v10}, Ljava/io/PrintWriter;->print(Ljava/lang/String;)V

    .line 1825
    .line 1826
    .line 1827
    :cond_3b
    const/16 v18, 0x1

    .line 1828
    .line 1829
    add-int/lit8 v9, v9, 0x1

    .line 1830
    .line 1831
    goto :goto_24

    .line 1832
    :cond_3c
    const/16 v18, 0x1

    .line 1833
    .line 1834
    invoke-virtual {v3}, Ljava/io/PrintWriter;->println()V

    .line 1835
    .line 1836
    .line 1837
    const-string v0, "  ]"

    .line 1838
    .line 1839
    invoke-virtual {v3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V

    .line 1840
    .line 1841
    .line 1842
    const-string v0, "}"

    .line 1843
    .line 1844
    invoke-virtual {v3, v0}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 1845
    .line 1846
    .line 1847
    invoke-virtual {v3}, Ljava/io/PrintWriter;->close()V

    .line 1848
    .line 1849
    .line 1850
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1851
    .line 1852
    .line 1853
    goto :goto_28

    .line 1854
    :goto_26
    :try_start_7
    invoke-virtual {v3}, Ljava/io/PrintWriter;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 1855
    .line 1856
    .line 1857
    goto :goto_27

    .line 1858
    :catchall_1
    move-exception v0

    .line 1859
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 1860
    .line 1861
    .line 1862
    :goto_27
    throw v1

    .line 1863
    :cond_3d
    const/4 v8, 0x0

    .line 1864
    const/16 v18, 0x1

    .line 1865
    .line 1866
    :goto_28
    move-object/from16 v0, v19

    .line 1867
    .line 1868
    move-object/from16 v8, v20

    .line 1869
    .line 1870
    move-object/from16 v9, v21

    .line 1871
    .line 1872
    move-object/from16 v2, v22

    .line 1873
    .line 1874
    move-object/from16 v3, v24

    .line 1875
    .line 1876
    goto/16 :goto_12

    .line 1877
    .line 1878
    :cond_3e
    const/16 v18, 0x1

    .line 1879
    .line 1880
    move-object/from16 v0, v19

    .line 1881
    .line 1882
    move-object/from16 v8, v20

    .line 1883
    .line 1884
    move-object/from16 v9, v21

    .line 1885
    .line 1886
    goto/16 :goto_12

    .line 1887
    .line 1888
    :cond_3f
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 1889
    .line 1890
    .line 1891
    move-result v0

    .line 1892
    new-array v0, v0, [Ljava/io/File;

    .line 1893
    .line 1894
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1895
    .line 1896
    .line 1897
    move-result-object v0

    .line 1898
    check-cast v0, [Ljava/io/File;

    .line 1899
    .line 1900
    iget-object v2, v1, Lorg/bytedeco/javacpp/tools/Builder;->jarPrefix:Ljava/lang/String;

    .line 1901
    .line 1902
    if-eqz v2, :cond_42

    .line 1903
    .line 1904
    array-length v2, v0

    .line 1905
    if-lez v2, :cond_42

    .line 1906
    .line 1907
    new-instance v2, Ljava/io/File;

    .line 1908
    .line 1909
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1910
    .line 1911
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1912
    .line 1913
    .line 1914
    iget-object v4, v1, Lorg/bytedeco/javacpp/tools/Builder;->jarPrefix:Ljava/lang/String;

    .line 1915
    .line 1916
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1917
    .line 1918
    .line 1919
    const-string v4, "-"

    .line 1920
    .line 1921
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1922
    .line 1923
    .line 1924
    iget-object v4, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 1925
    .line 1926
    const-string v6, "platform"

    .line 1927
    .line 1928
    invoke-virtual {v4, v6}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 1929
    .line 1930
    .line 1931
    move-result-object v4

    .line 1932
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1933
    .line 1934
    .line 1935
    iget-object v4, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 1936
    .line 1937
    const-string v6, "platform.extension"

    .line 1938
    .line 1939
    invoke-virtual {v4, v6, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1940
    .line 1941
    .line 1942
    move-result-object v4

    .line 1943
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1944
    .line 1945
    .line 1946
    const-string v4, ".jar"

    .line 1947
    .line 1948
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1949
    .line 1950
    .line 1951
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1952
    .line 1953
    .line 1954
    move-result-object v3

    .line 1955
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 1956
    .line 1957
    .line 1958
    invoke-virtual {v2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 1959
    .line 1960
    .line 1961
    move-result-object v3

    .line 1962
    if-eqz v3, :cond_40

    .line 1963
    .line 1964
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 1965
    .line 1966
    .line 1967
    move-result v4

    .line 1968
    if-nez v4, :cond_40

    .line 1969
    .line 1970
    invoke-virtual {v3}, Ljava/io/File;->mkdir()Z

    .line 1971
    .line 1972
    .line 1973
    :cond_40
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory:Ljava/io/File;

    .line 1974
    .line 1975
    if-nez v3, :cond_41

    .line 1976
    .line 1977
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 1978
    .line 1979
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClassLoader()Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 1980
    .line 1981
    .line 1982
    move-result-object v3

    .line 1983
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->getPaths()[Ljava/lang/String;

    .line 1984
    .line 1985
    .line 1986
    move-result-object v6

    .line 1987
    goto :goto_29

    .line 1988
    :cond_41
    const/4 v6, 0x0

    .line 1989
    :goto_29
    invoke-virtual {v1, v2, v6, v0}, Lorg/bytedeco/javacpp/tools/Builder;->createJar(Ljava/io/File;[Ljava/lang/String;[Ljava/io/File;)V

    .line 1990
    .line 1991
    .line 1992
    :cond_42
    const-string v1, "org.bytedeco.javacpp.loadlibraries"

    .line 1993
    .line 1994
    const-string v2, "true"

    .line 1995
    .line 1996
    invoke-static {v1, v2}, Ljava/lang/System;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1997
    .line 1998
    .line 1999
    return-object v0
.end method

.method public buildCommand([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->buildCommand:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public classPaths(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_0
    sget-object v0, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    :goto_0
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Builder;->classPaths([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    return-object p0
.end method

.method public varargs classPaths([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 1

    .line 2
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClassLoader()Lorg/bytedeco/javacpp/tools/UserClassLoader;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->addPaths([Ljava/lang/String;)V

    return-object p0
.end method

.method public varargs classesOrPackages([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;,
            Ljava/lang/NoClassDefFoundError;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {p1, v0, v1}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addPackage(Ljava/lang/String;Z)V

    .line 8
    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    array-length v0, p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_1

    .line 14
    .line 15
    aget-object v2, p1, v1

    .line 16
    .line 17
    iget-object v3, p0, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 18
    .line 19
    invoke-virtual {v3, v2}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addClassOrPackage(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-object p0
.end method

.method public clean(Z)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->clean:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public cleanOutputDirectory()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory:Ljava/io/File;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->clean:Z

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory:Ljava/io/File;

    .line 16
    .line 17
    invoke-static {p0}, Lorg/bytedeco/javacpp/Loader;->deleteDirectory(Ljava/io/File;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public commandExecutor(Lorg/bytedeco/javacpp/tools/CommandExecutor;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->commandExecutor:Lorg/bytedeco/javacpp/tools/CommandExecutor;

    .line 2
    .line 3
    return-object p0
.end method

.method public compile([Ljava/lang/String;Ljava/lang/String;Lorg/bytedeco/javacpp/ClassProperties;Ljava/io/File;)I
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    .line 1
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 2
    iget-boolean v5, v0, Lorg/bytedeco/javacpp/tools/Builder;->header:Z

    invoke-virtual {v0, v3, v5}, Lorg/bytedeco/javacpp/tools/Builder;->includeJavaPaths(Lorg/bytedeco/javacpp/ClassProperties;Z)V

    .line 3
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getPlatform()Ljava/lang/String;

    move-result-object v5

    .line 4
    const-string v6, "platform.compiler"

    invoke-virtual {v3, v6}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 5
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    const-string v6, "platform.sysroot.prefix"

    const-string v7, ""

    invoke-virtual {v3, v6, v7}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 7
    const-string v8, "platform.sysroot"

    invoke-virtual {v3, v8}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_0
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    const-string v10, " "

    if-eqz v9, :cond_2

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 8
    new-instance v11, Ljava/io/File;

    invoke-direct {v11, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 9
    invoke-virtual {v11}, Ljava/io/File;->isDirectory()Z

    move-result v9

    if-eqz v9, :cond_0

    .line 10
    invoke-static {v11}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v9

    .line 11
    invoke-virtual {v6, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_1

    .line 12
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 13
    :cond_1
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 14
    :cond_2
    const-string v6, "platform.toolchain.prefix"

    invoke-virtual {v3, v6, v7}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 15
    const-string v8, "platform.toolchain"

    invoke-virtual {v3, v8}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_3
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_5

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 16
    new-instance v11, Ljava/io/File;

    invoke-direct {v11, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v11}, Ljava/io/File;->isDirectory()Z

    move-result v9

    if-eqz v9, :cond_3

    .line 18
    invoke-static {v11}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v9

    .line 19
    invoke-virtual {v6, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_4

    .line 20
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 21
    :cond_4
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 22
    :cond_5
    const-string v6, "platform.includepath.prefix"

    invoke-virtual {v3, v6, v7}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 23
    const-string v8, "platform.includepath"

    invoke-virtual {v3, v8}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_6
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_8

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 24
    new-instance v11, Ljava/io/File;

    invoke-direct {v11, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-virtual {v11}, Ljava/io/File;->isDirectory()Z

    move-result v9

    if-eqz v9, :cond_6

    .line 26
    invoke-static {v11}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v9

    .line 27
    invoke-virtual {v6, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_7

    .line 28
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 29
    :cond_7
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    .line 30
    :cond_8
    const-string v8, "platform.includeresource"

    invoke-virtual {v3, v8}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_9
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    const/4 v11, 0x0

    if-eqz v9, :cond_c

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 31
    invoke-static {v9}, Lorg/bytedeco/javacpp/Loader;->cacheResources(Ljava/lang/String;)[Ljava/io/File;

    move-result-object v9

    array-length v12, v9

    :goto_3
    if-ge v11, v12, :cond_9

    aget-object v13, v9, v11

    .line 32
    invoke-virtual {v13}, Ljava/io/File;->isDirectory()Z

    move-result v14

    if-eqz v14, :cond_b

    .line 33
    invoke-virtual {v6, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_a

    .line 34
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v13}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 35
    :cond_a
    invoke-static {v6}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v14

    .line 36
    invoke-static {v13}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_b
    :goto_4
    add-int/lit8 v11, v11, 0x1

    goto :goto_3

    .line 37
    :cond_c
    array-length v6, v1

    const/4 v8, 0x1

    sub-int/2addr v6, v8

    :goto_5
    if-ltz v6, :cond_d

    .line 38
    aget-object v9, v1, v6

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, -0x1

    goto :goto_5

    .line 39
    :cond_d
    const-string v1, "platform.compiler.*"

    invoke-virtual {v3, v1}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v1

    .line 40
    const-string v6, "!default"

    invoke-interface {v1, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v9

    const-string v12, "default"

    if-nez v9, :cond_e

    invoke-interface {v1, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_e

    .line 41
    invoke-interface {v1, v11, v12}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 42
    :cond_e
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_f
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_12

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_f

    .line 43
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v13

    if-nez v13, :cond_10

    goto :goto_6

    .line 44
    :cond_10
    const-string v13, "platform.compiler."

    invoke-virtual {v13, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 45
    invoke-virtual {v3, v13}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    if-eqz v14, :cond_11

    .line 46
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v15

    if-lez v15, :cond_11

    .line 47
    invoke-virtual {v14, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_6

    .line 48
    :cond_11
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_f

    invoke-virtual {v12, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_f

    .line 49
    iget-object v9, v0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v14, Ljava/lang/StringBuilder;

    const-string v15, "Could not get the property named \""

    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, "\""

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v13}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    goto :goto_6

    .line 50
    :cond_12
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/Builder;->compilerOptions:Ljava/util/Collection;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 51
    const-string v1, "platform.compiler.output"

    invoke-virtual {v3, v1}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    move v9, v8

    :goto_7
    const/4 v12, 0x2

    if-lt v9, v12, :cond_13

    if-eqz v6, :cond_14

    :cond_13
    move-object/from16 v8, p4

    goto/16 :goto_15

    .line 52
    :cond_14
    const-string v1, "platform.linkpath.prefix"

    invoke-virtual {v3, v1, v7}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 53
    const-string v2, "platform.linkpath.prefix2"

    invoke-virtual {v3, v2}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 54
    const-string v6, "platform.linkpath"

    invoke-virtual {v3, v6}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_15
    :goto_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_18

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 55
    new-instance v13, Ljava/io/File;

    invoke-direct {v13, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 56
    invoke-virtual {v13}, Ljava/io/File;->isDirectory()Z

    move-result v9

    if-eqz v9, :cond_15

    .line 57
    invoke-static {v13}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v9

    .line 58
    invoke-virtual {v1, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_16

    .line 59
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    .line 60
    :cond_16
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_9
    if-eqz v2, :cond_15

    .line 61
    invoke-virtual {v2, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_17

    .line 62
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v4, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    .line 63
    :cond_17
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    .line 64
    :cond_18
    const-string v6, "platform.linkresource"

    invoke-virtual {v3, v6}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_19
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_1e

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 65
    invoke-static {v9}, Lorg/bytedeco/javacpp/Loader;->cacheResources(Ljava/lang/String;)[Ljava/io/File;

    move-result-object v9

    array-length v13, v9

    move v14, v11

    :goto_a
    if-ge v14, v13, :cond_19

    aget-object v15, v9, v14

    .line 66
    invoke-virtual {v15}, Ljava/io/File;->isDirectory()Z

    move-result v16

    if-eqz v16, :cond_1c

    .line 67
    invoke-virtual {v1, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v16

    if-eqz v16, :cond_1a

    move/from16 p1, v12

    .line 68
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v15}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v16, v8

    goto :goto_b

    :cond_1a
    move/from16 p1, v12

    .line 69
    invoke-static {v1}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    move/from16 v16, v8

    .line 70
    invoke-static {v15}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_b
    if-eqz v2, :cond_1d

    .line 71
    invoke-virtual {v2, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_1b

    .line 72
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v15}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    .line 73
    :cond_1b
    invoke-static {v2}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    .line 74
    invoke-static {v15}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_1c
    move/from16 v16, v8

    move/from16 p1, v12

    :cond_1d
    :goto_c
    add-int/lit8 v14, v14, 0x1

    move/from16 v12, p1

    move/from16 v8, v16

    goto :goto_a

    :cond_1e
    move/from16 v16, v8

    move/from16 p1, v12

    .line 75
    const-string v1, "platform.link.prefix"

    invoke-virtual {v3, v1, v7}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 76
    const-string v2, "platform.link.suffix"

    invoke-virtual {v3, v2, v7}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 77
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 78
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 79
    invoke-virtual {v1, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v9

    const/4 v12, -0x1

    if-eqz v9, :cond_1f

    .line 80
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    move-object v1, v7

    goto :goto_d

    .line 81
    :cond_1f
    invoke-virtual {v1, v10}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v9

    if-eq v9, v12, :cond_20

    .line 82
    invoke-virtual {v1, v11, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v13

    invoke-static {v13}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v13

    invoke-virtual {v6, v13}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    add-int/lit8 v9, v9, 0x1

    .line 83
    invoke-virtual {v1, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    .line 84
    :cond_20
    :goto_d
    invoke-virtual {v2, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_21

    .line 85
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    move-object v2, v7

    goto :goto_e

    .line 86
    :cond_21
    invoke-virtual {v2, v10}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v9

    if-eq v9, v12, :cond_22

    .line 87
    invoke-virtual {v2, v11, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v12

    add-int/lit8 v9, v9, 0x1

    .line 88
    invoke-virtual {v2, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    move-object v2, v12

    .line 89
    :cond_22
    :goto_e
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v9

    .line 90
    const-string v12, "platform.link"

    invoke-virtual {v3, v12}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v12

    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_f
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_25

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    .line 91
    const-string v14, "#"

    invoke-virtual {v13, v14}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v13

    aget-object v13, v13, v11

    const-string v14, "@"

    invoke-virtual {v13, v14}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v13

    .line 92
    array-length v14, v13

    const/4 v15, 0x3

    if-ne v14, v15, :cond_23

    aget-object v14, v13, v16

    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v14

    if-nez v14, :cond_23

    .line 93
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    aget-object v15, v13, v11

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object v13, v13, p1

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    goto :goto_10

    .line 94
    :cond_23
    aget-object v13, v13, v11

    .line 95
    :goto_10
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 96
    invoke-virtual {v14, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 97
    invoke-static {v1}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    .line 98
    const-string v11, "!"

    invoke-virtual {v13, v11}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v11

    move-object/from16 p2, v1

    if-eqz v11, :cond_24

    move/from16 v1, v16

    const/4 v11, 0x0

    .line 99
    invoke-static {v1, v11, v13}, LJ3/F;->c(IILjava/lang/String;)Ljava/lang/String;

    move-result-object v13

    goto :goto_11

    :cond_24
    const/4 v11, 0x0

    .line 100
    :goto_11
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 101
    invoke-virtual {v14, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 102
    invoke-virtual {v4, v9, v14}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    move-object/from16 v1, p2

    const/16 v16, 0x1

    goto :goto_f

    .line 103
    :cond_25
    const-string v1, "platform.frameworkpath.prefix"

    invoke-virtual {v3, v1, v7}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 104
    const-string v2, "platform.frameworkpath"

    invoke-virtual {v3, v2}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_26
    :goto_12
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_28

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 105
    new-instance v8, Ljava/io/File;

    invoke-direct {v8, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 106
    invoke-virtual {v8}, Ljava/io/File;->isDirectory()Z

    move-result v6

    if-eqz v6, :cond_26

    .line 107
    invoke-static {v8}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    move-result-object v6

    .line 108
    invoke-virtual {v1, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_27

    .line 109
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    .line 110
    :cond_27
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    .line 111
    :cond_28
    const-string v1, "platform.framework.prefix"

    invoke-virtual {v3, v1, v7}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 112
    const-string v2, "platform.framework.suffix"

    invoke-virtual {v3, v2, v7}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 113
    const-string v6, "platform.framework"

    invoke-virtual {v3, v6}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_13
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 114
    invoke-virtual {v1, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_29

    invoke-virtual {v2, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_29

    .line 115
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    .line 116
    :cond_29
    invoke-virtual {v1, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_2a

    .line 117
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    .line 118
    :cond_2a
    invoke-virtual {v2, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_2b

    .line 119
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    .line 120
    :cond_2b
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    .line 121
    :cond_2c
    const-string v1, "windows"

    invoke-virtual {v5, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    .line 122
    :goto_14
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v11, v2, :cond_2f

    .line 123
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_2d

    move-object v2, v7

    .line 124
    :cond_2d
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_2e

    if-eqz v1, :cond_2e

    .line 125
    const-string v2, "\"\""

    .line 126
    :cond_2e
    invoke-virtual {v4, v11, v2}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v11, v11, 0x1

    goto :goto_14

    .line 127
    :cond_2f
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/Builder;->commandExecutor:Lorg/bytedeco/javacpp/tools/CommandExecutor;

    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    move-object/from16 v8, p4

    invoke-virtual {v1, v4, v8, v0}, Lorg/bytedeco/javacpp/tools/CommandExecutor;->executeCommand(Ljava/util/List;Ljava/io/File;Ljava/util/Map;)I

    move-result v0

    return v0

    :goto_15
    if-eqz v6, :cond_30

    .line 128
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v12

    if-lez v12, :cond_30

    .line 129
    invoke-virtual {v6, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v12

    invoke-static {v12}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_30
    if-eqz v6, :cond_31

    .line 130
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v12

    if-eqz v12, :cond_31

    invoke-virtual {v6, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_32

    :cond_31
    const/16 v16, 0x1

    goto :goto_16

    .line 131
    :cond_32
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v12

    const/16 v16, 0x1

    add-int/lit8 v12, v12, -0x1

    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_17

    .line 132
    :goto_16
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_17
    add-int/lit8 v9, v9, 0x1

    .line 133
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    move/from16 v8, v16

    goto/16 :goto_7
.end method

.method public compile(Z)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 148
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->compile:Z

    return-object p0
.end method

.method public varargs compilerOptions([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->compilerOptions:Ljava/util/Collection;

    .line 4
    .line 5
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    return-object p0
.end method

.method public configDirectory(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 2
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    return-object p0
.end method

.method public configDirectory(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_0
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;

    return-object p0
.end method

.method public copyLibs(Z)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->copyLibs:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public copyResources(Z)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->copyResources:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public varargs createJar(Ljava/io/File;[Ljava/lang/String;[Ljava/io/File;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v1, "Creating "

    .line 6
    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance p0, Ljava/util/jar/JarOutputStream;

    .line 21
    .line 22
    new-instance v0, Ljava/io/FileOutputStream;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, v0}, Ljava/util/jar/JarOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 28
    .line 29
    .line 30
    array-length p1, p3

    .line 31
    const/4 v0, 0x0

    .line 32
    move v1, v0

    .line 33
    :goto_0
    if-ge v1, p1, :cond_5

    .line 34
    .line 35
    aget-object v2, p3, v1

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    array-length v4, p2

    .line 44
    new-array v5, v4, [Ljava/lang/String;

    .line 45
    .line 46
    move v6, v0

    .line 47
    :goto_1
    array-length v7, p2

    .line 48
    if-ge v6, v7, :cond_1

    .line 49
    .line 50
    new-instance v7, Ljava/io/File;

    .line 51
    .line 52
    aget-object v8, p2, v6

    .line 53
    .line 54
    invoke-direct {v7, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v7}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-virtual {v3, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-eqz v8, :cond_0

    .line 66
    .line 67
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    add-int/lit8 v7, v7, 0x1

    .line 72
    .line 73
    invoke-virtual {v3, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    aput-object v7, v5, v6

    .line 78
    .line 79
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    move v6, v0

    .line 83
    :goto_2
    if-ge v6, v4, :cond_3

    .line 84
    .line 85
    aget-object v7, v5, v6

    .line 86
    .line 87
    if-eqz v7, :cond_2

    .line 88
    .line 89
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    if-ge v7, v8, :cond_2

    .line 98
    .line 99
    aget-object v3, v5, v6

    .line 100
    .line 101
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_3
    new-instance v4, Ljava/util/zip/ZipEntry;

    .line 105
    .line 106
    sget-char v5, Ljava/io/File;->separatorChar:C

    .line 107
    .line 108
    const/16 v6, 0x2f

    .line 109
    .line 110
    invoke-virtual {v3, v5, v6}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-direct {v4, v3}, Ljava/util/zip/ZipEntry;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/io/File;->lastModified()J

    .line 118
    .line 119
    .line 120
    move-result-wide v5

    .line 121
    invoke-virtual {v4, v5, v6}, Ljava/util/zip/ZipEntry;->setTime(J)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0, v4}, Ljava/util/jar/JarOutputStream;->putNextEntry(Ljava/util/zip/ZipEntry;)V

    .line 125
    .line 126
    .line 127
    new-instance v3, Ljava/io/FileInputStream;

    .line 128
    .line 129
    invoke-direct {v3, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 130
    .line 131
    .line 132
    const/high16 v2, 0x10000

    .line 133
    .line 134
    new-array v2, v2, [B

    .line 135
    .line 136
    :goto_3
    invoke-virtual {v3, v2}, Ljava/io/FileInputStream;->read([B)I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    const/4 v5, -0x1

    .line 141
    if-eq v4, v5, :cond_4

    .line 142
    .line 143
    invoke-virtual {p0, v2, v0, v4}, Ljava/io/OutputStream;->write([BII)V

    .line 144
    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_4
    invoke-virtual {v3}, Ljava/io/FileInputStream;->close()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/util/zip/ZipOutputStream;->closeEntry()V

    .line 151
    .line 152
    .line 153
    add-int/lit8 v1, v1, 0x1

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_5
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method public deleteJniFiles(Z)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->deleteJniFiles:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public encoding(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->encoding:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public environmentVariables(Ljava/util/Map;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lorg/bytedeco/javacpp/tools/Builder;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public generate(Z)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->generate:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public generateAndCompile([Ljava/lang/Class;Ljava/lang/String;ZZ)[Ljava/io/File;
    .locals 28
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    new-array v4, v3, [Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v4}, Lorg/bytedeco/javacpp/tools/Builder;->getOutputPath([Ljava/lang/Class;[Ljava/lang/String;)Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 15
    .line 16
    const/4 v7, 0x1

    .line 17
    invoke-static {v1, v6, v7}, Lorg/bytedeco/javacpp/Loader;->loadProperties([Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    const-string v8, "platform.source.suffix"

    .line 22
    .line 23
    const-string v9, ".cpp"

    .line 24
    .line 25
    invoke-virtual {v6, v8, v9}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    const-string v9, "platform.library.prefix"

    .line 30
    .line 31
    const-string v10, ""

    .line 32
    .line 33
    invoke-virtual {v6, v9, v10}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    const-string v11, "platform.library.suffix"

    .line 38
    .line 39
    invoke-virtual {v6, v11, v10}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v11

    .line 43
    new-instance v12, Lorg/bytedeco/javacpp/tools/Generator;

    .line 44
    .line 45
    iget-object v13, v0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 46
    .line 47
    iget-object v14, v0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 48
    .line 49
    iget-object v15, v0, Lorg/bytedeco/javacpp/tools/Builder;->encoding:Ljava/lang/String;

    .line 50
    .line 51
    invoke-direct {v12, v13, v14, v15}, Lorg/bytedeco/javacpp/tools/Generator;-><init>(Lorg/bytedeco/javacpp/tools/Logger;Ljava/util/Properties;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-array v13, v3, [Ljava/lang/String;

    .line 55
    .line 56
    new-instance v14, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 59
    .line 60
    .line 61
    const/16 v21, 0x0

    .line 62
    .line 63
    aget-object v15, v4, v21

    .line 64
    .line 65
    move/from16 v22, v7

    .line 66
    .line 67
    const-string v7, "jnijavacpp"

    .line 68
    .line 69
    invoke-static {v14, v15, v7, v8}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v14

    .line 73
    aput-object v14, v13, v21

    .line 74
    .line 75
    new-instance v14, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    aget-object v15, v4, v22

    .line 81
    .line 82
    invoke-static {v14, v15, v2, v8}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v14

    .line 86
    aput-object v14, v13, v22

    .line 87
    .line 88
    iget-object v14, v0, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 89
    .line 90
    if-eqz v14, :cond_0

    .line 91
    .line 92
    new-instance v14, Ljava/io/File;

    .line 93
    .line 94
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 95
    .line 96
    invoke-direct {v14, v3, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v14}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    goto :goto_0

    .line 104
    :cond_0
    const/4 v3, 0x0

    .line 105
    :goto_0
    iget-object v14, v0, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 106
    .line 107
    if-eqz v14, :cond_1

    .line 108
    .line 109
    new-instance v14, Ljava/io/File;

    .line 110
    .line 111
    iget-object v15, v0, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 112
    .line 113
    invoke-direct {v14, v15, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v14}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v14

    .line 120
    goto :goto_1

    .line 121
    :cond_1
    const/4 v14, 0x0

    .line 122
    :goto_1
    filled-new-array {v3, v14}, [Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    iget-boolean v14, v0, Lorg/bytedeco/javacpp/tools/Builder;->header:Z

    .line 127
    .line 128
    const-string v15, ".h"

    .line 129
    .line 130
    if-eqz v14, :cond_2

    .line 131
    .line 132
    new-instance v14, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    aget-object v1, v4, v22

    .line 138
    .line 139
    invoke-static {v14, v1, v2, v15}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    :goto_2
    const/4 v14, 0x0

    .line 144
    goto :goto_3

    .line 145
    :cond_2
    const/4 v1, 0x0

    .line 146
    goto :goto_2

    .line 147
    :goto_3
    filled-new-array {v14, v1}, [Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    move-object/from16 v18, v1

    .line 152
    .line 153
    move-object/from16 v17, v14

    .line 154
    .line 155
    const/4 v14, 0x2

    .line 156
    new-array v1, v14, [Ljava/lang/String;

    .line 157
    .line 158
    const-string v19, "_jnijavacpp"

    .line 159
    .line 160
    aput-object v19, v1, v21

    .line 161
    .line 162
    aput-object v17, v1, v22

    .line 163
    .line 164
    move-object/from16 v20, v1

    .line 165
    .line 166
    new-array v1, v14, [Ljava/lang/String;

    .line 167
    .line 168
    aput-object v17, v1, v21

    .line 169
    .line 170
    aput-object v19, v1, v22

    .line 171
    .line 172
    const-string v14, "java.class.path"

    .line 173
    .line 174
    invoke-static {v14}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v14

    .line 178
    move-object/from16 v19, v1

    .line 179
    .line 180
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 181
    .line 182
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClassLoader()Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->getPaths()[Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    move-object/from16 v23, v3

    .line 191
    .line 192
    array-length v3, v1

    .line 193
    move-object/from16 v24, v1

    .line 194
    .line 195
    move/from16 v1, v21

    .line 196
    .line 197
    :goto_4
    if-ge v1, v3, :cond_3

    .line 198
    .line 199
    move/from16 v25, v1

    .line 200
    .line 201
    aget-object v1, v24, v25

    .line 202
    .line 203
    invoke-static {v14}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    move-result-object v14

    .line 207
    move/from16 v26, v3

    .line 208
    .line 209
    sget-object v3, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 210
    .line 211
    invoke-static {v14, v3, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v14

    .line 215
    add-int/lit8 v1, v25, 0x1

    .line 216
    .line 217
    move/from16 v3, v26

    .line 218
    .line 219
    goto :goto_4

    .line 220
    :cond_3
    const/4 v1, 0x2

    .line 221
    new-array v3, v1, [Ljava/lang/String;

    .line 222
    .line 223
    const/16 v17, 0x0

    .line 224
    .line 225
    aput-object v17, v3, v21

    .line 226
    .line 227
    aput-object v14, v3, v22

    .line 228
    .line 229
    move-object/from16 v16, v3

    .line 230
    .line 231
    new-array v3, v1, [[Ljava/lang/Class;

    .line 232
    .line 233
    aput-object v17, v3, v21

    .line 234
    .line 235
    aput-object p1, v3, v22

    .line 236
    .line 237
    new-array v1, v1, [Ljava/lang/String;

    .line 238
    .line 239
    invoke-static {v9, v7, v11}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v24

    .line 243
    aput-object v24, v1, v21

    .line 244
    .line 245
    invoke-static {v9, v2, v11}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v24

    .line 249
    aput-object v24, v1, v22

    .line 250
    .line 251
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v7

    .line 255
    if-eqz v7, :cond_6

    .line 256
    .line 257
    move/from16 v7, v22

    .line 258
    .line 259
    new-array v13, v7, [Ljava/lang/String;

    .line 260
    .line 261
    new-instance v1, Ljava/lang/StringBuilder;

    .line 262
    .line 263
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 264
    .line 265
    .line 266
    aget-object v3, v4, v21

    .line 267
    .line 268
    invoke-static {v1, v3, v2, v8}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    aput-object v1, v13, v21

    .line 273
    .line 274
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 275
    .line 276
    if-eqz v1, :cond_4

    .line 277
    .line 278
    new-instance v1, Ljava/io/File;

    .line 279
    .line 280
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 281
    .line 282
    invoke-direct {v1, v3, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    goto :goto_5

    .line 290
    :cond_4
    const/4 v1, 0x0

    .line 291
    :goto_5
    filled-new-array {v1}, [Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    iget-boolean v1, v0, Lorg/bytedeco/javacpp/tools/Builder;->header:Z

    .line 296
    .line 297
    if-eqz v1, :cond_5

    .line 298
    .line 299
    new-instance v1, Ljava/lang/StringBuilder;

    .line 300
    .line 301
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 302
    .line 303
    .line 304
    aget-object v4, v4, v21

    .line 305
    .line 306
    invoke-static {v1, v4, v2, v15}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    goto :goto_6

    .line 311
    :cond_5
    const/4 v1, 0x0

    .line 312
    :goto_6
    filled-new-array {v1}, [Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    const/4 v7, 0x1

    .line 317
    new-array v4, v7, [Ljava/lang/String;

    .line 318
    .line 319
    const/16 v17, 0x0

    .line 320
    .line 321
    aput-object v17, v4, v21

    .line 322
    .line 323
    new-array v8, v7, [Ljava/lang/String;

    .line 324
    .line 325
    aput-object v17, v8, v21

    .line 326
    .line 327
    new-array v15, v7, [Ljava/lang/String;

    .line 328
    .line 329
    aput-object v14, v15, v21

    .line 330
    .line 331
    new-array v14, v7, [[Ljava/lang/Class;

    .line 332
    .line 333
    aput-object p1, v14, v21

    .line 334
    .line 335
    move-object/from16 v16, v1

    .line 336
    .line 337
    new-array v1, v7, [Ljava/lang/String;

    .line 338
    .line 339
    invoke-static {v9, v2, v11}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    aput-object v2, v1, v21

    .line 344
    .line 345
    move-object v2, v1

    .line 346
    move-object v9, v14

    .line 347
    move-object v7, v15

    .line 348
    move-object/from16 v1, v16

    .line 349
    .line 350
    :goto_7
    move-object v11, v13

    .line 351
    goto :goto_8

    .line 352
    :cond_6
    const/16 v17, 0x0

    .line 353
    .line 354
    move-object v2, v1

    .line 355
    move-object v9, v3

    .line 356
    move-object/from16 v7, v16

    .line 357
    .line 358
    move-object/from16 v1, v18

    .line 359
    .line 360
    move-object/from16 v8, v19

    .line 361
    .line 362
    move-object/from16 v4, v20

    .line 363
    .line 364
    move-object/from16 v3, v23

    .line 365
    .line 366
    goto :goto_7

    .line 367
    :goto_8
    array-length v13, v11

    .line 368
    new-array v14, v13, [Ljava/lang/String;

    .line 369
    .line 370
    array-length v15, v11

    .line 371
    move-object/from16 p1, v3

    .line 372
    .line 373
    new-array v3, v15, [Ljava/lang/String;

    .line 374
    .line 375
    move-object/from16 v23, v3

    .line 376
    .line 377
    move-object/from16 p2, v4

    .line 378
    .line 379
    move/from16 v3, v21

    .line 380
    .line 381
    :goto_9
    array-length v4, v11

    .line 382
    if-ge v3, v4, :cond_b

    .line 383
    .line 384
    if-nez v3, :cond_7

    .line 385
    .line 386
    if-nez p3, :cond_7

    .line 387
    .line 388
    move/from16 v24, v3

    .line 389
    .line 390
    move-object/from16 v25, v7

    .line 391
    .line 392
    move v4, v13

    .line 393
    move-object v7, v14

    .line 394
    move v3, v15

    .line 395
    move-object/from16 v26, v17

    .line 396
    .line 397
    goto/16 :goto_c

    .line 398
    .line 399
    :cond_7
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 400
    .line 401
    move/from16 v24, v3

    .line 402
    .line 403
    new-instance v3, Ljava/lang/StringBuilder;

    .line 404
    .line 405
    move-object/from16 v25, v7

    .line 406
    .line 407
    const-string v7, "Generating "

    .line 408
    .line 409
    invoke-direct {v3, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    aget-object v7, v11, v24

    .line 413
    .line 414
    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v3

    .line 421
    invoke-virtual {v4, v3}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    aget-object v3, p1, v24

    .line 425
    .line 426
    if-eqz v3, :cond_8

    .line 427
    .line 428
    new-instance v3, Ljava/lang/StringBuilder;

    .line 429
    .line 430
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 431
    .line 432
    .line 433
    aget-object v4, p1, v24

    .line 434
    .line 435
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    sget-object v4, Ljava/io/File;->separator:Ljava/lang/String;

    .line 439
    .line 440
    const-string v7, "jni-config.json"

    .line 441
    .line 442
    invoke-static {v3, v4, v7}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    goto :goto_a

    .line 447
    :cond_8
    move-object/from16 v3, v17

    .line 448
    .line 449
    :goto_a
    aput-object v3, v14, v24

    .line 450
    .line 451
    aget-object v3, p1, v24

    .line 452
    .line 453
    if-eqz v3, :cond_9

    .line 454
    .line 455
    new-instance v3, Ljava/lang/StringBuilder;

    .line 456
    .line 457
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 458
    .line 459
    .line 460
    aget-object v4, p1, v24

    .line 461
    .line 462
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    sget-object v4, Ljava/io/File;->separator:Ljava/lang/String;

    .line 466
    .line 467
    const-string v7, "reflect-config.json"

    .line 468
    .line 469
    invoke-static {v3, v4, v7}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v3

    .line 473
    move/from16 v27, v15

    .line 474
    .line 475
    move-object v15, v3

    .line 476
    move/from16 v3, v27

    .line 477
    .line 478
    goto :goto_b

    .line 479
    :cond_9
    move v3, v15

    .line 480
    move-object/from16 v15, v17

    .line 481
    .line 482
    :goto_b
    aput-object v15, v23, v24

    .line 483
    .line 484
    move v4, v13

    .line 485
    aget-object v13, v11, v24

    .line 486
    .line 487
    move-object v7, v14

    .line 488
    aget-object v14, v7, v24

    .line 489
    .line 490
    aget-object v16, v1, v24

    .line 491
    .line 492
    move-object/from16 v18, v17

    .line 493
    .line 494
    aget-object v17, p2, v24

    .line 495
    .line 496
    move-object/from16 v19, v18

    .line 497
    .line 498
    aget-object v18, v8, v24

    .line 499
    .line 500
    move-object/from16 v20, v19

    .line 501
    .line 502
    aget-object v19, v25, v24

    .line 503
    .line 504
    move-object/from16 v26, v20

    .line 505
    .line 506
    aget-object v20, v9, v24

    .line 507
    .line 508
    invoke-virtual/range {v12 .. v20}, Lorg/bytedeco/javacpp/tools/Generator;->generate(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Z

    .line 509
    .line 510
    .line 511
    move-result v13

    .line 512
    if-nez v13, :cond_a

    .line 513
    .line 514
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 515
    .line 516
    new-instance v1, Ljava/lang/StringBuilder;

    .line 517
    .line 518
    const-string v2, "Nothing generated for "

    .line 519
    .line 520
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    aget-object v2, v11, v24

    .line 524
    .line 525
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v1

    .line 532
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 533
    .line 534
    .line 535
    return-object v26

    .line 536
    :cond_a
    :goto_c
    add-int/lit8 v13, v24, 0x1

    .line 537
    .line 538
    move v15, v3

    .line 539
    move-object v14, v7

    .line 540
    move v3, v13

    .line 541
    move-object/from16 v7, v25

    .line 542
    .line 543
    move-object/from16 v17, v26

    .line 544
    .line 545
    move v13, v4

    .line 546
    goto/16 :goto_9

    .line 547
    .line 548
    :cond_b
    move v4, v13

    .line 549
    move-object v7, v14

    .line 550
    move v3, v15

    .line 551
    iget-boolean v8, v0, Lorg/bytedeco/javacpp/tools/Builder;->compile:Z

    .line 552
    .line 553
    if-eqz v8, :cond_13

    .line 554
    .line 555
    iget-object v8, v0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 556
    .line 557
    const-string v9, "platform.library.static"

    .line 558
    .line 559
    const-string v12, "false"

    .line 560
    .line 561
    invoke-virtual {v8, v9, v12}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 562
    .line 563
    .line 564
    move-result-object v8

    .line 565
    invoke-virtual {v8}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v8

    .line 569
    const-string v9, "true"

    .line 570
    .line 571
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 572
    .line 573
    .line 574
    move-result v9

    .line 575
    const-string v12, "Compiling "

    .line 576
    .line 577
    if-nez v9, :cond_d

    .line 578
    .line 579
    const-string v9, "t"

    .line 580
    .line 581
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    move-result v9

    .line 585
    if-nez v9, :cond_d

    .line 586
    .line 587
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 588
    .line 589
    .line 590
    move-result v8

    .line 591
    if-eqz v8, :cond_c

    .line 592
    .line 593
    goto :goto_d

    .line 594
    :cond_c
    array-length v8, v2

    .line 595
    const/16 v22, 0x1

    .line 596
    .line 597
    add-int/lit8 v8, v8, -0x1

    .line 598
    .line 599
    aget-object v2, v2, v8

    .line 600
    .line 601
    iget-object v8, v0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 602
    .line 603
    new-instance v9, Ljava/lang/StringBuilder;

    .line 604
    .line 605
    invoke-direct {v9, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v10

    .line 612
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    sget-object v10, Ljava/io/File;->separator:Ljava/lang/String;

    .line 616
    .line 617
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 618
    .line 619
    .line 620
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 621
    .line 622
    .line 623
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 624
    .line 625
    .line 626
    move-result-object v9

    .line 627
    invoke-virtual {v8, v9}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 628
    .line 629
    .line 630
    invoke-virtual {v0, v11, v2, v6, v5}, Lorg/bytedeco/javacpp/tools/Builder;->compile([Ljava/lang/String;Ljava/lang/String;Lorg/bytedeco/javacpp/ClassProperties;Ljava/io/File;)I

    .line 631
    .line 632
    .line 633
    move-result v6

    .line 634
    const/4 v8, 0x1

    .line 635
    new-array v9, v8, [Ljava/io/File;

    .line 636
    .line 637
    new-instance v8, Ljava/io/File;

    .line 638
    .line 639
    invoke-direct {v8, v5, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    aput-object v8, v9, v21

    .line 643
    .line 644
    goto :goto_10

    .line 645
    :cond_d
    :goto_d
    array-length v8, v11

    .line 646
    new-array v9, v8, [Ljava/io/File;

    .line 647
    .line 648
    move/from16 v8, v21

    .line 649
    .line 650
    move v10, v8

    .line 651
    :goto_e
    if-nez v8, :cond_f

    .line 652
    .line 653
    array-length v13, v11

    .line 654
    if-ge v10, v13, :cond_f

    .line 655
    .line 656
    if-nez v10, :cond_e

    .line 657
    .line 658
    if-nez p3, :cond_e

    .line 659
    .line 660
    goto :goto_f

    .line 661
    :cond_e
    iget-object v8, v0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 662
    .line 663
    new-instance v13, Ljava/lang/StringBuilder;

    .line 664
    .line 665
    invoke-direct {v13, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 666
    .line 667
    .line 668
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    move-result-object v14

    .line 672
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 673
    .line 674
    .line 675
    sget-object v14, Ljava/io/File;->separator:Ljava/lang/String;

    .line 676
    .line 677
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 678
    .line 679
    .line 680
    aget-object v14, v2, v10

    .line 681
    .line 682
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 683
    .line 684
    .line 685
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v13

    .line 689
    invoke-virtual {v8, v13}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 690
    .line 691
    .line 692
    aget-object v8, v11, v10

    .line 693
    .line 694
    filled-new-array {v8}, [Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v8

    .line 698
    aget-object v13, v2, v10

    .line 699
    .line 700
    invoke-virtual {v0, v8, v13, v6, v5}, Lorg/bytedeco/javacpp/tools/Builder;->compile([Ljava/lang/String;Ljava/lang/String;Lorg/bytedeco/javacpp/ClassProperties;Ljava/io/File;)I

    .line 701
    .line 702
    .line 703
    move-result v8

    .line 704
    new-instance v13, Ljava/io/File;

    .line 705
    .line 706
    aget-object v14, v2, v10

    .line 707
    .line 708
    invoke-direct {v13, v5, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 709
    .line 710
    .line 711
    aput-object v13, v9, v10

    .line 712
    .line 713
    :goto_f
    add-int/lit8 v10, v10, 0x1

    .line 714
    .line 715
    goto :goto_e

    .line 716
    :cond_f
    move v6, v8

    .line 717
    :goto_10
    if-nez v6, :cond_12

    .line 718
    .line 719
    array-length v2, v11

    .line 720
    const/16 v22, 0x1

    .line 721
    .line 722
    add-int/lit8 v2, v2, -0x1

    .line 723
    .line 724
    :goto_11
    if-ltz v2, :cond_14

    .line 725
    .line 726
    if-nez v2, :cond_10

    .line 727
    .line 728
    if-nez p4, :cond_10

    .line 729
    .line 730
    goto :goto_12

    .line 731
    :cond_10
    iget-boolean v5, v0, Lorg/bytedeco/javacpp/tools/Builder;->deleteJniFiles:Z

    .line 732
    .line 733
    if-eqz v5, :cond_11

    .line 734
    .line 735
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 736
    .line 737
    new-instance v6, Ljava/lang/StringBuilder;

    .line 738
    .line 739
    const-string v8, "Deleting "

    .line 740
    .line 741
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 742
    .line 743
    .line 744
    aget-object v8, v11, v2

    .line 745
    .line 746
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 747
    .line 748
    .line 749
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v6

    .line 753
    invoke-virtual {v5, v6}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 754
    .line 755
    .line 756
    new-instance v5, Ljava/io/File;

    .line 757
    .line 758
    aget-object v6, v11, v2

    .line 759
    .line 760
    invoke-direct {v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {v5}, Ljava/io/File;->delete()Z

    .line 764
    .line 765
    .line 766
    goto :goto_12

    .line 767
    :cond_11
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 768
    .line 769
    new-instance v6, Ljava/lang/StringBuilder;

    .line 770
    .line 771
    const-string v8, "Keeping "

    .line 772
    .line 773
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    aget-object v8, v11, v2

    .line 777
    .line 778
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 779
    .line 780
    .line 781
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v6

    .line 785
    invoke-virtual {v5, v6}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 786
    .line 787
    .line 788
    :goto_12
    add-int/lit8 v2, v2, -0x1

    .line 789
    .line 790
    goto :goto_11

    .line 791
    :cond_12
    new-instance v0, Ljava/lang/RuntimeException;

    .line 792
    .line 793
    const-string v1, "Process exited with an error: "

    .line 794
    .line 795
    invoke-static {v6, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v1

    .line 799
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 800
    .line 801
    .line 802
    throw v0

    .line 803
    :cond_13
    array-length v2, v11

    .line 804
    new-array v9, v2, [Ljava/io/File;

    .line 805
    .line 806
    move/from16 v2, v21

    .line 807
    .line 808
    :goto_13
    array-length v5, v11

    .line 809
    if-ge v2, v5, :cond_14

    .line 810
    .line 811
    new-instance v5, Ljava/io/File;

    .line 812
    .line 813
    aget-object v6, v11, v2

    .line 814
    .line 815
    invoke-direct {v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 816
    .line 817
    .line 818
    aput-object v5, v9, v2

    .line 819
    .line 820
    add-int/lit8 v2, v2, 0x1

    .line 821
    .line 822
    goto :goto_13

    .line 823
    :cond_14
    iget-boolean v2, v0, Lorg/bytedeco/javacpp/tools/Builder;->header:Z

    .line 824
    .line 825
    if-eqz v2, :cond_16

    .line 826
    .line 827
    array-length v2, v1

    .line 828
    move/from16 v5, v21

    .line 829
    .line 830
    :goto_14
    if-ge v5, v2, :cond_16

    .line 831
    .line 832
    aget-object v6, v1, v5

    .line 833
    .line 834
    if-eqz v6, :cond_15

    .line 835
    .line 836
    array-length v8, v9

    .line 837
    const/16 v22, 0x1

    .line 838
    .line 839
    add-int/lit8 v8, v8, 0x1

    .line 840
    .line 841
    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    move-result-object v8

    .line 845
    check-cast v8, [Ljava/io/File;

    .line 846
    .line 847
    array-length v9, v8

    .line 848
    add-int/lit8 v9, v9, -0x1

    .line 849
    .line 850
    new-instance v10, Ljava/io/File;

    .line 851
    .line 852
    invoke-direct {v10, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 853
    .line 854
    .line 855
    aput-object v10, v8, v9

    .line 856
    .line 857
    move-object v9, v8

    .line 858
    :cond_15
    add-int/lit8 v5, v5, 0x1

    .line 859
    .line 860
    goto :goto_14

    .line 861
    :cond_16
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory:Ljava/io/File;

    .line 862
    .line 863
    if-eqz v0, :cond_1a

    .line 864
    .line 865
    move/from16 v0, v21

    .line 866
    .line 867
    :goto_15
    if-ge v0, v4, :cond_18

    .line 868
    .line 869
    aget-object v1, v7, v0

    .line 870
    .line 871
    if-eqz v1, :cond_17

    .line 872
    .line 873
    array-length v2, v9

    .line 874
    const/16 v22, 0x1

    .line 875
    .line 876
    add-int/lit8 v2, v2, 0x1

    .line 877
    .line 878
    invoke-static {v9, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 879
    .line 880
    .line 881
    move-result-object v2

    .line 882
    check-cast v2, [Ljava/io/File;

    .line 883
    .line 884
    array-length v5, v2

    .line 885
    add-int/lit8 v5, v5, -0x1

    .line 886
    .line 887
    new-instance v6, Ljava/io/File;

    .line 888
    .line 889
    invoke-direct {v6, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 890
    .line 891
    .line 892
    aput-object v6, v2, v5

    .line 893
    .line 894
    move-object v9, v2

    .line 895
    :cond_17
    add-int/lit8 v0, v0, 0x1

    .line 896
    .line 897
    goto :goto_15

    .line 898
    :cond_18
    move/from16 v0, v21

    .line 899
    .line 900
    :goto_16
    if-ge v0, v3, :cond_1a

    .line 901
    .line 902
    aget-object v1, v23, v0

    .line 903
    .line 904
    if-eqz v1, :cond_19

    .line 905
    .line 906
    array-length v2, v9

    .line 907
    const/16 v22, 0x1

    .line 908
    .line 909
    add-int/lit8 v2, v2, 0x1

    .line 910
    .line 911
    invoke-static {v9, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 912
    .line 913
    .line 914
    move-result-object v2

    .line 915
    check-cast v2, [Ljava/io/File;

    .line 916
    .line 917
    array-length v4, v2

    .line 918
    add-int/lit8 v4, v4, -0x1

    .line 919
    .line 920
    new-instance v5, Ljava/io/File;

    .line 921
    .line 922
    invoke-direct {v5, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 923
    .line 924
    .line 925
    aput-object v5, v2, v4

    .line 926
    .line 927
    move-object v9, v2

    .line 928
    goto :goto_17

    .line 929
    :cond_19
    const/16 v22, 0x1

    .line 930
    .line 931
    :goto_17
    add-int/lit8 v0, v0, 0x1

    .line 932
    .line 933
    goto :goto_16

    .line 934
    :cond_1a
    return-object v9
.end method

.method public getOutputPath([Ljava/lang/Class;[Ljava/lang/String;)Ljava/io/File;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, ".class"

    .line 6
    .line 7
    const-string v3, "/"

    .line 8
    .line 9
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Builder;->cleanOutputDirectory()V

    .line 10
    .line 11
    .line 12
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory:Ljava/io/File;

    .line 13
    .line 14
    if-eqz v4, :cond_0

    .line 15
    .line 16
    invoke-static {v4}, Lorg/bytedeco/javacpp/Loader;->getCanonicalFile(Ljava/io/File;)Ljava/io/File;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v4, 0x0

    .line 22
    :goto_0
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 23
    .line 24
    const/4 v7, 0x1

    .line 25
    invoke-static {v1, v6, v7}, Lorg/bytedeco/javacpp/Loader;->loadProperties([Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    iget-object v8, v0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 30
    .line 31
    const-string v9, "platform"

    .line 32
    .line 33
    invoke-virtual {v8, v9}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    iget-object v9, v0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 38
    .line 39
    const-string v10, "platform.extension"

    .line 40
    .line 41
    invoke-virtual {v9, v10}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    const-string v10, ""

    .line 46
    .line 47
    if-eqz v4, :cond_1

    .line 48
    .line 49
    new-instance v11, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v12

    .line 58
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    sget-object v12, Ljava/io/File;->separator:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    goto :goto_1

    .line 71
    :cond_1
    move-object v11, v10

    .line 72
    :goto_1
    const-string v12, "platform.library.path"

    .line 73
    .line 74
    invoke-virtual {v6, v12, v10}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    const/4 v12, 0x0

    .line 79
    if-eqz p2, :cond_2

    .line 80
    .line 81
    aput-object v11, p2, v7

    .line 82
    .line 83
    aput-object v11, p2, v12

    .line 84
    .line 85
    :cond_2
    if-nez v4, :cond_b

    .line 86
    .line 87
    :try_start_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    aget-object v3, v1, v12

    .line 93
    .line 94
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    const/16 v11, 0x2e

    .line 99
    .line 100
    const/16 v13, 0x2f

    .line 101
    .line 102
    invoke-virtual {v3, v11, v13}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    aget-object v4, v1, v12

    .line 117
    .line 118
    invoke-static {v4, v3}, Lorg/bytedeco/javacpp/Loader;->findResource(Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URL;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    invoke-virtual {v4}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {v4, v13}, Ljava/lang/String;->lastIndexOf(I)I

    .line 127
    .line 128
    .line 129
    move-result v14

    .line 130
    add-int/2addr v14, v7

    .line 131
    invoke-virtual {v4, v12, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v14

    .line 135
    move v15, v7

    .line 136
    :goto_2
    array-length v5, v1

    .line 137
    if-ge v15, v5, :cond_6

    .line 138
    .line 139
    new-instance v5, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    aget-object v16, v1, v15

    .line 148
    .line 149
    move/from16 v17, v7

    .line 150
    .line 151
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    invoke-virtual {v7, v11, v13}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v7

    .line 159
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    aget-object v7, v1, v15

    .line 170
    .line 171
    invoke-static {v7, v5}, Lorg/bytedeco/javacpp/Loader;->findResource(Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URL;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    invoke-virtual {v5}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    invoke-virtual {v5, v13}, Ljava/lang/String;->lastIndexOf(I)I

    .line 180
    .line 181
    .line 182
    move-result v7

    .line 183
    add-int/lit8 v7, v7, 0x1

    .line 184
    .line 185
    invoke-virtual {v5, v12, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 194
    .line 195
    .line 196
    move-result v11

    .line 197
    if-lt v7, v11, :cond_3

    .line 198
    .line 199
    move-object v7, v5

    .line 200
    goto :goto_3

    .line 201
    :cond_3
    move-object v7, v14

    .line 202
    :goto_3
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 203
    .line 204
    .line 205
    move-result v11

    .line 206
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 207
    .line 208
    .line 209
    move-result v12

    .line 210
    if-ge v11, v12, :cond_4

    .line 211
    .line 212
    move-object v14, v5

    .line 213
    :cond_4
    :goto_4
    invoke-virtual {v7, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    if-nez v5, :cond_5

    .line 218
    .line 219
    invoke-virtual {v14, v13}, Ljava/lang/String;->lastIndexOf(I)I

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    if-lez v5, :cond_5

    .line 224
    .line 225
    invoke-virtual {v14, v13}, Ljava/lang/String;->lastIndexOf(I)I

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    const/4 v11, 0x0

    .line 230
    invoke-virtual {v14, v11, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v14

    .line 234
    goto :goto_4

    .line 235
    :catch_0
    move-exception v0

    .line 236
    const/4 v5, 0x0

    .line 237
    goto/16 :goto_8

    .line 238
    .line 239
    :cond_5
    add-int/lit8 v15, v15, 0x1

    .line 240
    .line 241
    move/from16 v7, v17

    .line 242
    .line 243
    const/16 v11, 0x2e

    .line 244
    .line 245
    const/4 v12, 0x0

    .line 246
    goto :goto_2

    .line 247
    :cond_6
    move/from16 v17, v7

    .line 248
    .line 249
    new-instance v1, Ljava/net/URI;

    .line 250
    .line 251
    invoke-direct {v1, v14}, Ljava/net/URI;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 252
    .line 253
    .line 254
    :try_start_1
    const-string v2, "file"

    .line 255
    .line 256
    invoke-virtual {v1}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    new-instance v5, Ljava/io/File;

    .line 265
    .line 266
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Builder;->classScanner:Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 267
    .line 268
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/ClassScanner;->getClassLoader()Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->getPaths()[Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    const/16 v18, 0x0

    .line 277
    .line 278
    aget-object v0, v0, v18

    .line 279
    .line 280
    invoke-direct {v5, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    invoke-static {v5}, Lorg/bytedeco/javacpp/Loader;->getCanonicalFile(Ljava/io/File;)Ljava/io/File;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    if-eqz v2, :cond_7

    .line 288
    .line 289
    new-instance v5, Ljava/io/File;

    .line 290
    .line 291
    invoke-direct {v5, v1}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 292
    .line 293
    .line 294
    goto :goto_5

    .line 295
    :catch_1
    move-exception v0

    .line 296
    move-object v5, v1

    .line 297
    goto/16 :goto_8

    .line 298
    .line 299
    :cond_7
    new-instance v5, Ljava/io/File;

    .line 300
    .line 301
    invoke-virtual {v3, v13}, Ljava/lang/String;->lastIndexOf(I)I

    .line 302
    .line 303
    .line 304
    move-result v7

    .line 305
    add-int/lit8 v7, v7, 0x1

    .line 306
    .line 307
    const/4 v11, 0x0

    .line 308
    invoke-virtual {v3, v11, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v7

    .line 312
    invoke-direct {v5, v0, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 313
    .line 314
    .line 315
    :goto_5
    new-instance v7, Ljava/net/URI;

    .line 316
    .line 317
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 318
    .line 319
    .line 320
    move-result v11

    .line 321
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 322
    .line 323
    .line 324
    move-result v3

    .line 325
    sub-int/2addr v11, v3

    .line 326
    add-int/lit8 v11, v11, 0x1

    .line 327
    .line 328
    const/4 v3, 0x0

    .line 329
    invoke-virtual {v4, v3, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    invoke-direct {v7, v4}, Ljava/net/URI;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/net/URISyntaxException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 334
    .line 335
    .line 336
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 337
    .line 338
    .line 339
    move-result v1

    .line 340
    if-lez v1, :cond_9

    .line 341
    .line 342
    if-eqz v2, :cond_8

    .line 343
    .line 344
    new-instance v1, Ljava/io/File;

    .line 345
    .line 346
    invoke-direct {v1, v7}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    .line 347
    .line 348
    .line 349
    goto :goto_7

    .line 350
    :catch_2
    move-exception v0

    .line 351
    move-object v5, v7

    .line 352
    goto :goto_8

    .line 353
    :cond_8
    move-object v1, v0

    .line 354
    goto :goto_7

    .line 355
    :cond_9
    new-instance v1, Ljava/io/File;

    .line 356
    .line 357
    new-instance v2, Ljava/lang/StringBuilder;

    .line 358
    .line 359
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    if-eqz v9, :cond_a

    .line 366
    .line 367
    goto :goto_6

    .line 368
    :cond_a
    move-object v9, v10

    .line 369
    :goto_6
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-direct {v1, v5, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    :goto_7
    new-instance v4, Ljava/io/File;

    .line 380
    .line 381
    invoke-direct {v4, v1, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    new-instance v1, Ljava/lang/StringBuilder;

    .line 385
    .line 386
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 394
    .line 395
    .line 396
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 397
    .line 398
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v1

    .line 405
    if-eqz p2, :cond_b

    .line 406
    .line 407
    new-instance v3, Ljava/lang/StringBuilder;

    .line 408
    .line 409
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 420
    .line 421
    .line 422
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    const/16 v18, 0x0

    .line 427
    .line 428
    aput-object v0, p2, v18

    .line 429
    .line 430
    aput-object v1, p2, v17
    :try_end_2
    .catch Ljava/net/URISyntaxException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    .line 431
    .line 432
    goto :goto_9

    .line 433
    :goto_8
    new-instance v1, Ljava/lang/RuntimeException;

    .line 434
    .line 435
    new-instance v2, Ljava/lang/StringBuilder;

    .line 436
    .line 437
    const-string v3, "URI: "

    .line 438
    .line 439
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 443
    .line 444
    .line 445
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 450
    .line 451
    .line 452
    throw v1

    .line 453
    :catch_3
    move-exception v0

    .line 454
    new-instance v1, Ljava/lang/RuntimeException;

    .line 455
    .line 456
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 457
    .line 458
    .line 459
    throw v1

    .line 460
    :cond_b
    :goto_9
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 461
    .line 462
    .line 463
    move-result v0

    .line 464
    if-nez v0, :cond_c

    .line 465
    .line 466
    invoke-virtual {v4}, Ljava/io/File;->mkdirs()Z

    .line 467
    .line 468
    .line 469
    :cond_c
    return-object v4
.end method

.method public getProperties()Ljava/util/Properties;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 2
    .line 3
    return-object p0
.end method

.method public getProperty(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public header(Z)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->header:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public includeJavaPaths(Lorg/bytedeco/javacpp/ClassProperties;Z)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "platform"

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-string v4, "android"

    .line 12
    .line 13
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    goto/16 :goto_6

    .line 20
    .line 21
    :cond_0
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getPlatform()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    new-instance v4, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v5, "platform.link.prefix"

    .line 31
    .line 32
    invoke-virtual {v0, v5, v2}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v5, "jvm"

    .line 40
    .line 41
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v6, "platform.link.suffix"

    .line 45
    .line 46
    invoke-virtual {v0, v6, v2}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v10

    .line 57
    new-instance v4, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v6, "platform.library.prefix"

    .line 63
    .line 64
    invoke-virtual {v0, v6, v2}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v6, "platform.library.suffix"

    .line 75
    .line 76
    invoke-virtual {v0, v6, v2}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v12

    .line 87
    new-instance v9, Ljava/util/HashSet;

    .line 88
    .line 89
    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    .line 90
    .line 91
    .line 92
    new-instance v11, Ljava/util/HashSet;

    .line 93
    .line 94
    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    .line 95
    .line 96
    .line 97
    new-instance v7, Lorg/bytedeco/javacpp/tools/Builder$1;

    .line 98
    .line 99
    move-object/from16 v8, p0

    .line 100
    .line 101
    invoke-direct/range {v7 .. v12}, Lorg/bytedeco/javacpp/tools/Builder$1;-><init>(Lorg/bytedeco/javacpp/tools/Builder;Ljava/util/HashSet;Ljava/lang/String;Ljava/util/HashSet;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    const/4 v2, 0x2

    .line 105
    new-array v4, v2, [Ljava/io/File;

    .line 106
    .line 107
    :try_start_0
    new-instance v6, Ljava/io/File;

    .line 108
    .line 109
    const-string v8, "java.home"

    .line 110
    .line 111
    invoke-static {v8}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v8

    .line 115
    invoke-direct {v6, v8}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v6}, Lorg/bytedeco/javacpp/Loader;->getCanonicalFile(Ljava/io/File;)Ljava/io/File;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    const/4 v8, 0x0

    .line 123
    aput-object v6, v4, v8

    .line 124
    .line 125
    invoke-virtual {v6}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-static {v6}, Lorg/bytedeco/javacpp/Loader;->getCanonicalFile(Ljava/io/File;)Ljava/io/File;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    const/4 v10, 0x1

    .line 134
    aput-object v6, v4, v10
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_1

    .line 135
    .line 136
    move v6, v8

    .line 137
    :goto_0
    if-ge v6, v2, :cond_7

    .line 138
    .line 139
    aget-object v12, v4, v6

    .line 140
    .line 141
    invoke-virtual {v9}, Ljava/util/HashSet;->clear()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v11}, Ljava/util/HashSet;->clear()V

    .line 145
    .line 146
    .line 147
    new-instance v13, Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-virtual {v12, v7}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 150
    .line 151
    .line 152
    move-result-object v12

    .line 153
    invoke-static {v12}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v12

    .line 157
    invoke-direct {v13, v12}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 158
    .line 159
    .line 160
    :cond_1
    :goto_1
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 161
    .line 162
    .line 163
    move-result v12

    .line 164
    if-nez v12, :cond_5

    .line 165
    .line 166
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 167
    .line 168
    .line 169
    move-result v12

    .line 170
    sub-int/2addr v12, v10

    .line 171
    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v12

    .line 175
    check-cast v12, Ljava/io/File;

    .line 176
    .line 177
    invoke-virtual {v12}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v14

    .line 181
    invoke-virtual {v12, v7}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 182
    .line 183
    .line 184
    move-result-object v12

    .line 185
    if-eqz v14, :cond_1

    .line 186
    .line 187
    if-nez v12, :cond_2

    .line 188
    .line 189
    goto :goto_1

    .line 190
    :cond_2
    array-length v15, v12

    .line 191
    move v2, v8

    .line 192
    :goto_2
    if-ge v2, v15, :cond_4

    .line 193
    .line 194
    aget-object v16, v12, v2

    .line 195
    .line 196
    :try_start_1
    invoke-static/range {v16 .. v16}, Lorg/bytedeco/javacpp/Loader;->getCanonicalFile(Ljava/io/File;)Ljava/io/File;

    .line 197
    .line 198
    .line 199
    move-result-object v16
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 200
    :goto_3
    move-object/from16 p0, v16

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :catch_0
    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->getAbsoluteFile()Ljava/io/File;

    .line 204
    .line 205
    .line 206
    move-result-object v16

    .line 207
    goto :goto_3

    .line 208
    :goto_4
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    invoke-virtual {v14, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    if-nez v10, :cond_3

    .line 217
    .line 218
    move-object/from16 v10, p0

    .line 219
    .line 220
    invoke-virtual {v13, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 224
    .line 225
    const/4 v10, 0x1

    .line 226
    goto :goto_2

    .line 227
    :cond_4
    const/4 v2, 0x2

    .line 228
    goto :goto_1

    .line 229
    :cond_5
    invoke-virtual {v9}, Ljava/util/HashSet;->isEmpty()Z

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    if-nez v2, :cond_6

    .line 234
    .line 235
    invoke-virtual {v11}, Ljava/util/HashSet;->isEmpty()Z

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    if-nez v2, :cond_6

    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 243
    .line 244
    const/4 v2, 0x2

    .line 245
    const/4 v10, 0x1

    .line 246
    goto :goto_0

    .line 247
    :cond_7
    :goto_5
    invoke-virtual {v9}, Ljava/util/HashSet;->isEmpty()Z

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    if-eqz v2, :cond_8

    .line 252
    .line 253
    new-instance v2, Ljava/io/File;

    .line 254
    .line 255
    const-string v4, "/System/Library/Frameworks/JavaVM.framework/Headers/"

    .line 256
    .line 257
    invoke-direct {v2, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    if-eqz v2, :cond_8

    .line 265
    .line 266
    invoke-virtual {v9, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    :cond_8
    const-string v2, "platform.includepath"

    .line 270
    .line 271
    invoke-virtual {v0, v2, v9}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;Ljava/util/Collection;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, v1, v3}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v1

    .line 278
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-eqz v1, :cond_9

    .line 283
    .line 284
    if-eqz p2, :cond_9

    .line 285
    .line 286
    const-string v1, "platform.link"

    .line 287
    .line 288
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    invoke-interface {v1, v8, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    const-string v1, "platform.linkpath"

    .line 296
    .line 297
    invoke-virtual {v0, v1, v11}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;Ljava/util/Collection;)V

    .line 298
    .line 299
    .line 300
    const-string v1, "macosx"

    .line 301
    .line 302
    invoke-virtual {v3, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    if-eqz v1, :cond_9

    .line 307
    .line 308
    invoke-virtual {v11}, Ljava/util/HashSet;->isEmpty()Z

    .line 309
    .line 310
    .line 311
    move-result v1

    .line 312
    if-eqz v1, :cond_9

    .line 313
    .line 314
    const-string v1, "JavaVM"

    .line 315
    .line 316
    filled-new-array {v1}, [Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    const-string v2, "platform.framework"

    .line 321
    .line 322
    invoke-virtual {v0, v2, v1}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    :cond_9
    :goto_6
    return-void

    .line 326
    :catch_1
    move-exception v0

    .line 327
    move-object/from16 v8, p0

    .line 328
    .line 329
    iget-object v1, v8, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 330
    .line 331
    new-instance v2, Ljava/lang/StringBuilder;

    .line 332
    .line 333
    const-string v3, "Could not include header files from java.home:"

    .line 334
    .line 335
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    invoke-virtual {v1, v0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    return-void
.end method

.method public jarPrefix(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->jarPrefix:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public outputDirectory(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 2
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory:Ljava/io/File;

    return-object p0
.end method

.method public outputDirectory(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_0
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;

    return-object p0
.end method

.method public outputName(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->outputName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public parse([Ljava/lang/String;Ljava/lang/Class;)[Ljava/io/File;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/bytedeco/javacpp/tools/ParserException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Builder;->cleanOutputDirectory()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/bytedeco/javacpp/tools/Parser;

    .line 5
    .line 6
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/Builder;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 7
    .line 8
    iget-object v2, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 9
    .line 10
    iget-object v3, p0, Lorg/bytedeco/javacpp/tools/Builder;->encoding:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct {v0, v1, v2, v3, v4}, Lorg/bytedeco/javacpp/tools/Parser;-><init>(Lorg/bytedeco/javacpp/tools/Logger;Ljava/util/Properties;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory:Ljava/io/File;

    .line 17
    .line 18
    invoke-virtual {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/tools/Parser;->parse(Ljava/io/File;[Ljava/lang/String;Ljava/lang/Class;)[Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public properties(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 1

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    .line 1
    invoke-static {p1, v0}, Lorg/bytedeco/javacpp/Loader;->loadProperties(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Properties;

    move-result-object p1

    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    :cond_0
    return-object p0
.end method

.method public properties(Ljava/util/Properties;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 2

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/util/Properties;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    .line 3
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0, v1, v0}, Lorg/bytedeco/javacpp/tools/Builder;->property(Ljava/lang/String;Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public property(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 2

    const/16 v0, 0x3d

    .line 1
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    if-gez v0, :cond_0

    const/16 v0, 0x3a

    .line 2
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    :cond_0
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v0, v0, 0x1

    .line 4
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-virtual {p0, v1, p1}, Lorg/bytedeco/javacpp/tools/Builder;->property(Ljava/lang/String;Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    return-object p0
.end method

.method public property(Ljava/lang/String;Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 1

    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    .line 7
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    invoke-virtual {v0, p1, p2}, Ljava/util/Properties;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-object p0
.end method

.method public propertyFile(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-nez p1, :cond_0

    return-object p0

    .line 2
    :cond_0
    new-instance v0, Ljava/io/FileInputStream;

    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 3
    new-instance p1, Ljava/util/Properties;

    invoke-direct {p1}, Ljava/util/Properties;-><init>()V

    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 4
    :try_start_0
    new-instance v1, Ljava/io/InputStreamReader;

    invoke-direct {v1, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-virtual {p1, v1}, Ljava/util/Properties;->load(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 5
    :catch_0
    iget-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    invoke-virtual {p1, v0}, Ljava/util/Properties;->load(Ljava/io/InputStream;)V

    .line 6
    :goto_0
    invoke-virtual {v0}, Ljava/io/FileInputStream;->close()V

    return-object p0
.end method

.method public propertyFile(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_0
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Builder;->propertyFile(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;

    return-object p0
.end method

.method public workingDirectory(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 0

    .line 2
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder;->workingDirectory:Ljava/io/File;

    return-object p0
.end method

.method public workingDirectory(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_0
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    move-object p1, v0

    :goto_0
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Builder;->workingDirectory(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;

    return-object p0
.end method
