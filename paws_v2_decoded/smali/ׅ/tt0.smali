.class public abstract Lׅ/tt0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final A:Ljava/lang/Object;

.field public static B:I

.field public static final H:[Ljava/lang/String;

.field public static final K:[Ljava/lang/String;

.field public static final P:Lׅ/cb0;

.field public static X:Ljava/util/concurrent/ExecutorService;

.field public static p:Z

.field public static final x:[Ljava/lang/String;

.field public static final y:[Ljava/lang/String;

.field public static final Р:Lׅ/uy;

.field public static final р:[Ljava/lang/Integer;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 11

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/tt0;->A:Ljava/lang/Object;

    .line 7
    .line 8
    const-string v0, ":/Android/obb"

    .line 9
    .line 10
    filled-new-array {v0}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lׅ/tt0;->x:[Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "_size"

    .line 17
    .line 18
    const-string v1, "last_modified"

    .line 19
    .line 20
    const-string v2, "document_id"

    .line 21
    .line 22
    const-string v3, "_display_name"

    .line 23
    .line 24
    const-string v4, "mime_type"

    .line 25
    .line 26
    filled-new-array {v2, v3, v4, v0, v1}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lׅ/tt0;->y:[Ljava/lang/String;

    .line 31
    .line 32
    const-string v8, "flags"

    .line 33
    .line 34
    const-string v9, "track_alt"

    .line 35
    .line 36
    const-string v1, "document_id"

    .line 37
    .line 38
    const-string v2, "_display_name"

    .line 39
    .line 40
    const-string v3, "mime_type"

    .line 41
    .line 42
    const-string v4, "_size"

    .line 43
    .line 44
    const-string v5, "last_modified"

    .line 45
    .line 46
    const-string v6, "url"

    .line 47
    .line 48
    const-string v7, "duration"

    .line 49
    .line 50
    filled-new-array/range {v1 .. v9}, [Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lׅ/tt0;->K:[Ljava/lang/String;

    .line 55
    .line 56
    const-string v9, "track_alt"

    .line 57
    .line 58
    const-string v10, "__flags"

    .line 59
    .line 60
    const-string v1, "document_id"

    .line 61
    .line 62
    const-string v2, "_display_name"

    .line 63
    .line 64
    const-string v3, "mime_type"

    .line 65
    .line 66
    const-string v4, "_size"

    .line 67
    .line 68
    const-string v5, "last_modified"

    .line 69
    .line 70
    const-string v6, "url"

    .line 71
    .line 72
    const-string v7, "duration"

    .line 73
    .line 74
    const-string v8, "flags"

    .line 75
    .line 76
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sput-object v0, Lׅ/tt0;->H:[Ljava/lang/String;

    .line 81
    .line 82
    new-instance v0, Lׅ/uy;

    .line 83
    .line 84
    const-string v1, "CONDITION_FALSE"

    .line 85
    .line 86
    const/4 v2, 0x2

    .line 87
    invoke-direct {v0, v1, v2}, Lׅ/uy;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v0, Lׅ/tt0;->Р:Lׅ/uy;

    .line 91
    .line 92
    new-instance v0, Lׅ/cb0;

    .line 93
    .line 94
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 95
    .line 96
    .line 97
    sput-object v0, Lׅ/tt0;->P:Lׅ/cb0;

    .line 98
    .line 99
    const/4 v0, 0x0

    .line 100
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    new-array v2, v2, [Ljava/lang/Integer;

    .line 109
    .line 110
    aput-object v1, v2, v0

    .line 111
    .line 112
    const/4 v0, 0x1

    .line 113
    aput-object v3, v2, v0

    .line 114
    .line 115
    sput-object v2, Lׅ/tt0;->р:[Ljava/lang/Integer;

    .line 116
    .line 117
    return-void
.end method

.method public static A(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    new-instance v0, Lׅ/ka1;

    .line 4
    .line 5
    const/16 v1, 0x1b

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, p0, v1, v2}, Lׅ/ka1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lׅ/ka1;->С(Lׅ/ka1;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string v0, "applicationId cannot be null"

    .line 19
    .line 20
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public static final B(Ljava/lang/String;Lׅ/ka1;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_10

    .line 5
    .line 6
    :cond_0
    iget-object p1, p1, Lׅ/ka1;->A:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, [Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, "com.poweramp.v3."

    .line 11
    .line 12
    invoke-static {p0, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz v1, :cond_6

    .line 18
    .line 19
    const-string v1, "com.poweramp.v3.ud."

    .line 20
    .line 21
    invoke-static {p0, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const-string v3, "com.poweramp.v3.sampleskin"

    .line 26
    .line 27
    invoke-virtual {p0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-nez v3, :cond_2

    .line 32
    .line 33
    const-string v3, "com.poweramp.v3.livwhite"

    .line 34
    .line 35
    invoke-virtual {p0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_2

    .line 40
    .line 41
    const-string v3, "com.poweramp.v3.dais"

    .line 42
    .line 43
    invoke-virtual {p0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 p0, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 53
    :goto_1
    array-length v3, p1

    .line 54
    const/4 v4, 0x0

    .line 55
    :goto_2
    if-ge v4, v3, :cond_1e

    .line 56
    .line 57
    aget-object v5, p1, v4

    .line 58
    .line 59
    const-string v6, "8090b70ee9850880bc449e812ae1946c028b48fe0bd7c755b44dab95118bfc07"

    .line 60
    .line 61
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    if-nez v6, :cond_1d

    .line 66
    .line 67
    const-string v6, "b94a9af4e962c922f99a7f9637078d580df7ccd3d69e915431b05111b5b29d05"

    .line 68
    .line 69
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-nez v6, :cond_1d

    .line 74
    .line 75
    const-string v6, "1864d2b14b6bfb0501708aab244857afa83eda7c99251f78e724fc51c23b602f"

    .line 76
    .line 77
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-nez v6, :cond_1d

    .line 82
    .line 83
    const-string v6, "c5a5aef76ec0aaf044c5f3d015c372db6738473ce7a68112e20d310e65011ce8"

    .line 84
    .line 85
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-nez v6, :cond_1d

    .line 90
    .line 91
    const-string v6, "0e56805d09054ac5d56e81111e92a9af2a55f1b30f40168358b367392b3f1fb4"

    .line 92
    .line 93
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-nez v6, :cond_1d

    .line 98
    .line 99
    const-string v6, "bc7d7f9220b65df1686c6885fa13ee717362c189e64913748ed330ff6540b9f3"

    .line 100
    .line 101
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-nez v6, :cond_1d

    .line 106
    .line 107
    const-string v6, "fe9bb2f2290c160cd50e6190c9e5c4f017265ef5893ca5105fa16e46e24c1767"

    .line 108
    .line 109
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    if-nez v6, :cond_1d

    .line 114
    .line 115
    const-string v6, "f09e6b55521ab06aa0f4eb0abeb7c8ec78795a6619522c6a4f6a6abab2a3ce94"

    .line 116
    .line 117
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-nez v6, :cond_1d

    .line 122
    .line 123
    const-string v6, "db3139b8b7aa5e088b36dd0b85cd5ee69a0bb4e997b52ef50f7dfb5102ed55e8"

    .line 124
    .line 125
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v6

    .line 129
    if-nez v6, :cond_1d

    .line 130
    .line 131
    const-string v6, "05a5d07c9b222188b4f0d07e21deff75d2b3ba23325a367bdb030cfcea7a7141"

    .line 132
    .line 133
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v6

    .line 137
    if-nez v6, :cond_1d

    .line 138
    .line 139
    const-string v6, "962b5cdfd6ed8e33d6747f17504c11d55b407923d57af2405cf310c4bb1ff5aa"

    .line 140
    .line 141
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    if-nez v6, :cond_1d

    .line 146
    .line 147
    const-string v6, "0422cd8db7cf51690d9c2b25b4099c8454990819249374a878f19b8a500f9a07"

    .line 148
    .line 149
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v6

    .line 153
    if-nez v6, :cond_1d

    .line 154
    .line 155
    const-string v6, "9838f5f33738845dc660965fd7ac51a0c3bb962e317d1cb731b2828f6b365f2c"

    .line 156
    .line 157
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v6

    .line 161
    if-nez v6, :cond_1d

    .line 162
    .line 163
    const-string v6, "49d1a0328d32abfdbb5b5b9e9f9b7fdb9b6ec0360b465d912a27b15c902cc72d"

    .line 164
    .line 165
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-eqz v6, :cond_3

    .line 170
    .line 171
    goto/16 :goto_f

    .line 172
    .line 173
    :cond_3
    if-eqz v1, :cond_4

    .line 174
    .line 175
    const-string v6, "38e1cfc8c52cfddf05571dffa3171e9542f70de50281c5d9b3b877276a5fb984"

    .line 176
    .line 177
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    if-nez v6, :cond_1d

    .line 182
    .line 183
    const-string v6, "286fba868597688b19164031ec1175a6046b40392c705fc4e883b2b334963a4b"

    .line 184
    .line 185
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v6

    .line 189
    if-nez v6, :cond_1d

    .line 190
    .line 191
    const-string v6, "aeb2426d447281076f91b5d73bf5baa683b7c49f8a24deb6fc7e03eb73042999"

    .line 192
    .line 193
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    if-nez v6, :cond_1d

    .line 198
    .line 199
    const-string v6, "1d078222cc1ab9806fea9b2584c5ebed2c2a28785157b94b16977958243f3d5c"

    .line 200
    .line 201
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v6

    .line 205
    if-nez v6, :cond_1d

    .line 206
    .line 207
    const-string v6, "544a7264e287da60dfb8af1e1b88a85fcf88bf51d0a3c065439c2c94913d5872"

    .line 208
    .line 209
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v6

    .line 213
    if-nez v6, :cond_1d

    .line 214
    .line 215
    const-string v6, "36231b18556669aae3a7d4945f572cd73d51c1268571f5468bc55b9375147533"

    .line 216
    .line 217
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    if-eqz v6, :cond_4

    .line 222
    .line 223
    goto/16 :goto_f

    .line 224
    .line 225
    :cond_4
    if-eqz p0, :cond_5

    .line 226
    .line 227
    const-string v6, "3597dcbdad2261c25fa9f4177c3eb8a8d0a21c865dfc03bc621daabc953dfab6"

    .line 228
    .line 229
    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v5

    .line 233
    if-eqz v5, :cond_5

    .line 234
    .line 235
    goto/16 :goto_f

    .line 236
    .line 237
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 238
    .line 239
    goto/16 :goto_2

    .line 240
    .line 241
    :cond_6
    const-string v1, "skins.v3.poweramp."

    .line 242
    .line 243
    invoke-static {p0, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    if-eqz v1, :cond_8

    .line 248
    .line 249
    array-length p0, p1

    .line 250
    const/4 v1, 0x0

    .line 251
    :goto_3
    if-ge v1, p0, :cond_1e

    .line 252
    .line 253
    aget-object v3, p1, v1

    .line 254
    .line 255
    const-string v4, "5e94c4014f70a604440929ba6b4650ee8a07e8da547d8f5efc0165c1a4d5bc92"

    .line 256
    .line 257
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    if-nez v4, :cond_1d

    .line 262
    .line 263
    const-string v4, "0c22f2bb35b5f7afb39535813622ff778d4d5381c0e9b919102f3756e2d921ba"

    .line 264
    .line 265
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v4

    .line 269
    if-nez v4, :cond_1d

    .line 270
    .line 271
    const-string v4, "b835297211e0ce6550e0dce3ebb290a037942d0dd7e6b03d091560d5133275ac"

    .line 272
    .line 273
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    if-eqz v3, :cond_7

    .line 278
    .line 279
    goto/16 :goto_f

    .line 280
    .line 281
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 282
    .line 283
    goto :goto_3

    .line 284
    :cond_8
    const-string v1, "com.folginar."

    .line 285
    .line 286
    invoke-static {p0, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-eqz v1, :cond_a

    .line 291
    .line 292
    array-length p0, p1

    .line 293
    const/4 v1, 0x0

    .line 294
    :goto_4
    if-ge v1, p0, :cond_1e

    .line 295
    .line 296
    aget-object v3, p1, v1

    .line 297
    .line 298
    const-string v4, "3e02dfd71610f3393e0c838a035c1d9ebca338ad03787b049657b9ed405184a9"

    .line 299
    .line 300
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    if-eqz v3, :cond_9

    .line 305
    .line 306
    goto/16 :goto_f

    .line 307
    .line 308
    :cond_9
    add-int/lit8 v1, v1, 0x1

    .line 309
    .line 310
    goto :goto_4

    .line 311
    :cond_a
    const-string v1, "com.ducktamine.poweramp.v3.skins."

    .line 312
    .line 313
    invoke-static {p0, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 314
    .line 315
    .line 316
    move-result v1

    .line 317
    if-nez v1, :cond_1b

    .line 318
    .line 319
    const-string v1, "com.ducktamine.poweramp.skins."

    .line 320
    .line 321
    invoke-static {p0, v1}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 322
    .line 323
    .line 324
    move-result v1

    .line 325
    if-eqz v1, :cond_b

    .line 326
    .line 327
    goto/16 :goto_d

    .line 328
    .line 329
    :cond_b
    const-string v1, "it.folgore95.pa"

    .line 330
    .line 331
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    if-eqz v1, :cond_d

    .line 336
    .line 337
    array-length p0, p1

    .line 338
    const/4 v1, 0x0

    .line 339
    :goto_5
    if-ge v1, p0, :cond_1e

    .line 340
    .line 341
    aget-object v3, p1, v1

    .line 342
    .line 343
    const-string v4, "43eb0e196e0d0b99f72657e5e822ee2565460646159fbd38d0a2240c28e5129b"

    .line 344
    .line 345
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    move-result v3

    .line 349
    if-eqz v3, :cond_c

    .line 350
    .line 351
    goto/16 :goto_f

    .line 352
    .line 353
    :cond_c
    add-int/lit8 v1, v1, 0x1

    .line 354
    .line 355
    goto :goto_5

    .line 356
    :cond_d
    const-string v1, "com.oliver.poweramp.modernskin"

    .line 357
    .line 358
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    if-eqz v1, :cond_f

    .line 363
    .line 364
    array-length p0, p1

    .line 365
    const/4 v1, 0x0

    .line 366
    :goto_6
    if-ge v1, p0, :cond_1e

    .line 367
    .line 368
    aget-object v3, p1, v1

    .line 369
    .line 370
    const-string v4, "cb5979fb14695e15222a04b0aac18dfdac7f4c6dc6cf4a6db15abbead5cac32b"

    .line 371
    .line 372
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    move-result v3

    .line 376
    if-eqz v3, :cond_e

    .line 377
    .line 378
    goto/16 :goto_f

    .line 379
    .line 380
    :cond_e
    add-int/lit8 v1, v1, 0x1

    .line 381
    .line 382
    goto :goto_6

    .line 383
    :cond_f
    const-string v1, "com.strata.poweramp.v3.skins"

    .line 384
    .line 385
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    if-eqz v1, :cond_11

    .line 390
    .line 391
    array-length p0, p1

    .line 392
    const/4 v1, 0x0

    .line 393
    :goto_7
    if-ge v1, p0, :cond_1e

    .line 394
    .line 395
    aget-object v3, p1, v1

    .line 396
    .line 397
    const-string v4, "55306d0e141e4e3202edde00731d1d63a67f2c1f0ce7d99352935856b39156d0"

    .line 398
    .line 399
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v3

    .line 403
    if-eqz v3, :cond_10

    .line 404
    .line 405
    goto/16 :goto_f

    .line 406
    .line 407
    :cond_10
    add-int/lit8 v1, v1, 0x1

    .line 408
    .line 409
    goto :goto_7

    .line 410
    :cond_11
    const-string v1, "eu.logicanvil.poweramp.v3.skins.collection"

    .line 411
    .line 412
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    if-eqz v1, :cond_13

    .line 417
    .line 418
    array-length p0, p1

    .line 419
    const/4 v1, 0x0

    .line 420
    :goto_8
    if-ge v1, p0, :cond_1e

    .line 421
    .line 422
    aget-object v3, p1, v1

    .line 423
    .line 424
    const-string v4, "f8b3a9400190a318462d0dd849098401065ae6538fe5936086325e4cfe93ae13"

    .line 425
    .line 426
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result v3

    .line 430
    if-eqz v3, :cond_12

    .line 431
    .line 432
    goto/16 :goto_f

    .line 433
    .line 434
    :cond_12
    add-int/lit8 v1, v1, 0x1

    .line 435
    .line 436
    goto :goto_8

    .line 437
    :cond_13
    const-string v1, "io.github.strider_ape.sparrow"

    .line 438
    .line 439
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    if-eqz v1, :cond_15

    .line 444
    .line 445
    array-length p0, p1

    .line 446
    const/4 v1, 0x0

    .line 447
    :goto_9
    if-ge v1, p0, :cond_1e

    .line 448
    .line 449
    aget-object v3, p1, v1

    .line 450
    .line 451
    const-string v4, "1f4929856f114cd009e21cb80aaaae3e0908fbb5842286a38fafc80b7c5875a7"

    .line 452
    .line 453
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 454
    .line 455
    .line 456
    move-result v3

    .line 457
    if-eqz v3, :cond_14

    .line 458
    .line 459
    goto/16 :goto_f

    .line 460
    .line 461
    :cond_14
    add-int/lit8 v1, v1, 0x1

    .line 462
    .line 463
    goto :goto_9

    .line 464
    :cond_15
    const-string v1, "com.junayd.Poweramp.skin.dark"

    .line 465
    .line 466
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 467
    .line 468
    .line 469
    move-result v1

    .line 470
    if-eqz v1, :cond_17

    .line 471
    .line 472
    array-length p0, p1

    .line 473
    const/4 v1, 0x0

    .line 474
    :goto_a
    if-ge v1, p0, :cond_1e

    .line 475
    .line 476
    aget-object v3, p1, v1

    .line 477
    .line 478
    const-string v4, "1bf0e2fb41c20b59196a1263f3ddb2d60b90e1ccab98486541d0138b82709668"

    .line 479
    .line 480
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 481
    .line 482
    .line 483
    move-result v3

    .line 484
    if-eqz v3, :cond_16

    .line 485
    .line 486
    goto/16 :goto_f

    .line 487
    .line 488
    :cond_16
    add-int/lit8 v1, v1, 0x1

    .line 489
    .line 490
    goto :goto_a

    .line 491
    :cond_17
    const-string v1, "jp.tt01.poweramp.skin.miyabi"

    .line 492
    .line 493
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 494
    .line 495
    .line 496
    move-result v1

    .line 497
    if-eqz v1, :cond_19

    .line 498
    .line 499
    array-length p0, p1

    .line 500
    const/4 v1, 0x0

    .line 501
    :goto_b
    if-ge v1, p0, :cond_1e

    .line 502
    .line 503
    aget-object v3, p1, v1

    .line 504
    .line 505
    const-string v4, "14ff6025e9aae1d5f036d9d70f31c5f34ad385e80bea550b5ec5f7e977927d24"

    .line 506
    .line 507
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    move-result v3

    .line 511
    if-eqz v3, :cond_18

    .line 512
    .line 513
    goto :goto_f

    .line 514
    :cond_18
    add-int/lit8 v1, v1, 0x1

    .line 515
    .line 516
    goto :goto_b

    .line 517
    :cond_19
    const-string v1, "org.catppuccin.poweramp.macchiato"

    .line 518
    .line 519
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    move-result p0

    .line 523
    if-eqz p0, :cond_1e

    .line 524
    .line 525
    array-length p0, p1

    .line 526
    const/4 v1, 0x0

    .line 527
    :goto_c
    if-ge v1, p0, :cond_1e

    .line 528
    .line 529
    aget-object v3, p1, v1

    .line 530
    .line 531
    const-string v4, "caacd55de950b8a56a7978c39204bf24d828758d8c05f10eca1e6771305fa878"

    .line 532
    .line 533
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v3

    .line 537
    if-eqz v3, :cond_1a

    .line 538
    .line 539
    goto :goto_f

    .line 540
    :cond_1a
    add-int/lit8 v1, v1, 0x1

    .line 541
    .line 542
    goto :goto_c

    .line 543
    :cond_1b
    :goto_d
    array-length p0, p1

    .line 544
    const/4 v1, 0x0

    .line 545
    :goto_e
    if-ge v1, p0, :cond_1e

    .line 546
    .line 547
    aget-object v3, p1, v1

    .line 548
    .line 549
    const-string v4, "9127963b327e17aac41150009ea09cb238952e38e3af170d65cfe96dcfa6820a"

    .line 550
    .line 551
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 552
    .line 553
    .line 554
    move-result v4

    .line 555
    if-nez v4, :cond_1d

    .line 556
    .line 557
    const-string v4, "241f93109cc5a383f4de09209720a7531abd2b8fd658e33349489e8f2618e3ce"

    .line 558
    .line 559
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 560
    .line 561
    .line 562
    move-result v4

    .line 563
    if-nez v4, :cond_1d

    .line 564
    .line 565
    const-string v4, "121282b84b4d26507b5b281c2bfaa91395bf1250972219cd3c067e453699a165"

    .line 566
    .line 567
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 568
    .line 569
    .line 570
    move-result v4

    .line 571
    if-nez v4, :cond_1d

    .line 572
    .line 573
    const-string v4, "760e6c9f569acf74a777461e92a9b6bffeb4f66cc99a81733ff4ab7751e581af"

    .line 574
    .line 575
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 576
    .line 577
    .line 578
    move-result v4

    .line 579
    if-nez v4, :cond_1d

    .line 580
    .line 581
    const-string v4, "88eacdd9365281887f6ff88aa06cf8d4adb01ad89b5976f4b8de05fbadb22fc4"

    .line 582
    .line 583
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result v3

    .line 587
    if-eqz v3, :cond_1c

    .line 588
    .line 589
    goto :goto_f

    .line 590
    :cond_1c
    add-int/lit8 v1, v1, 0x1

    .line 591
    .line 592
    goto :goto_e

    .line 593
    :cond_1d
    :goto_f
    return v2

    .line 594
    :cond_1e
    :goto_10
    return v0
.end method

.method public static C(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;)Lׅ/yt0;
    .locals 3

    .line 1
    iget-object v0, p1, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 2
    .line 3
    iget-object v1, p1, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const-string v2, "com.maxmpz.PowerampVisPresets"

    .line 8
    .line 9
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-object p1, p1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 22
    .line 23
    new-instance v0, Ljava/io/File;

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    if-eqz p0, :cond_0

    .line 43
    .line 44
    new-instance v0, Lׅ/yt0;

    .line 45
    .line 46
    invoke-interface {p0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {v0, p0, p1, v1}, Lׅ/yt0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    const-string v0, "pak="

    .line 57
    .line 58
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string p1, " can\'t read APK="

    .line 65
    .line 66
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    const-string p1, "MilkPresetDiscovery"

    .line 77
    .line 78
    invoke-static {p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    :cond_1
    const/4 p0, 0x0

    .line 82
    return-object p0
.end method

.method public static H(Landroid/content/Context;)[Ljava/io/File;
    .locals 6

    .line 1
    instance-of v0, p0, Landroid/app/Application;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, p0

    .line 11
    :goto_0
    const-string v1, "RestLibrary"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lׅ/bf1;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {p0}, Lׅ/tt0;->С(Landroid/content/Context;)Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v1, Ljava/io/File;

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/bf1;->getAlbums()Lׅ/hd1;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const-string v2, "selected_aa"

    .line 35
    .line 36
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v2, Ljava/io/File;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/bf1;->getArtists()Lׅ/od1;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const-string v3, "selected_artist"

    .line 49
    .line 50
    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v3, Ljava/io/File;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/bf1;->getComposers()Lׅ/wd1;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    const-string v4, "selected_composer"

    .line 63
    .line 64
    invoke-direct {v3, p0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v4, Ljava/io/File;

    .line 68
    .line 69
    invoke-virtual {v0}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    const-string v5, "selected_playlist"

    .line 77
    .line 78
    invoke-direct {v4, p0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance v5, Ljava/io/File;

    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/bf1;->getGenres()Lׅ/ue1;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    const-string v0, "selected_genre"

    .line 91
    .line 92
    invoke-direct {v5, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const/4 p0, 0x5

    .line 96
    new-array p0, p0, [Ljava/io/File;

    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    aput-object v1, p0, v0

    .line 100
    .line 101
    const/4 v0, 0x1

    .line 102
    aput-object v2, p0, v0

    .line 103
    .line 104
    const/4 v0, 0x2

    .line 105
    aput-object v3, p0, v0

    .line 106
    .line 107
    const/4 v0, 0x3

    .line 108
    aput-object v4, p0, v0

    .line 109
    .line 110
    const/4 v0, 0x4

    .line 111
    aput-object v5, p0, v0

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 115
    .line 116
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 117
    .line 118
    .line 119
    throw p0
.end method

.method public static K(Landroid/content/pm/PackageManager;Landroid/content/pm/ApplicationInfo;IZLjava/util/ArrayList;)Z
    .locals 35

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    const-string v3, "PluginDiscovery"

    .line 8
    .line 9
    move-object/from16 v4, p0

    .line 10
    .line 11
    invoke-virtual {v0, v4}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-interface {v5}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v12

    .line 19
    iget-object v5, v0, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    .line 20
    .line 21
    new-instance v6, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const/16 v23, 0x0

    .line 27
    .line 28
    :try_start_0
    invoke-virtual/range {p0 .. p1}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Landroid/content/pm/ApplicationInfo;)Landroid/content/res/Resources;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    move/from16 v8, p2

    .line 33
    .line 34
    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 35
    .line 36
    .line 37
    move-result-object v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 38
    :goto_0
    :try_start_1
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 39
    .line 40
    .line 41
    move-result v9

    .line 42
    const/4 v10, 0x1

    .line 43
    if-eq v9, v10, :cond_0

    .line 44
    .line 45
    const/4 v11, 0x2

    .line 46
    if-eq v9, v11, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    const-string v11, "plugins"

    .line 54
    .line 55
    invoke-virtual {v11, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v11
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 59
    const-string v13, " app="

    .line 60
    .line 61
    const-string v14, " at "

    .line 62
    .line 63
    if-eqz v11, :cond_2c

    .line 64
    .line 65
    :try_start_2
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 66
    .line 67
    .line 68
    move-result v9

    .line 69
    :goto_1
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 70
    .line 71
    .line 72
    move-result v11
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 73
    if-eq v11, v10, :cond_1

    .line 74
    .line 75
    const/4 v15, 0x3

    .line 76
    if-ne v11, v15, :cond_2

    .line 77
    .line 78
    :try_start_3
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 79
    .line 80
    .line 81
    move-result v10
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 82
    if-le v10, v9, :cond_1

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_1
    move-object/from16 v24, v8

    .line 86
    .line 87
    goto/16 :goto_1c

    .line 88
    .line 89
    :catchall_0
    move-exception v0

    .line 90
    move-object/from16 v23, v8

    .line 91
    .line 92
    goto/16 :goto_1e

    .line 93
    .line 94
    :catch_0
    move-exception v0

    .line 95
    move-object/from16 v23, v8

    .line 96
    .line 97
    :goto_2
    const/16 v31, 0x0

    .line 98
    .line 99
    goto/16 :goto_1d

    .line 100
    .line 101
    :cond_2
    :goto_3
    if-eq v11, v15, :cond_2b

    .line 102
    .line 103
    const/4 v10, 0x4

    .line 104
    if-ne v11, v10, :cond_3

    .line 105
    .line 106
    :goto_4
    const/4 v10, 0x1

    .line 107
    goto :goto_1

    .line 108
    :cond_3
    :try_start_4
    invoke-interface {v8}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v10

    .line 112
    const-string v11, "plugin"

    .line 113
    .line 114
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v11

    .line 118
    if-eqz v11, :cond_28

    .line 119
    .line 120
    invoke-interface {v8}, Landroid/util/AttributeSet;->getAttributeCount()I

    .line 121
    .line 122
    .line 123
    move-result v10
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 124
    move-object/from16 v17, v2

    .line 125
    .line 126
    move-object/from16 v18, v17

    .line 127
    .line 128
    move-object/from16 v21, v23

    .line 129
    .line 130
    move-object/from16 v24, v21

    .line 131
    .line 132
    move-object/from16 v26, v24

    .line 133
    .line 134
    move-object/from16 v28, v26

    .line 135
    .line 136
    move-object/from16 v29, v28

    .line 137
    .line 138
    const/4 v15, 0x0

    .line 139
    const/16 v16, -0x1

    .line 140
    .line 141
    const/16 v19, 0x0

    .line 142
    .line 143
    const/16 v20, 0x0

    .line 144
    .line 145
    const/16 v22, 0x0

    .line 146
    .line 147
    const/16 v25, 0x0

    .line 148
    .line 149
    const/16 v27, 0x0

    .line 150
    .line 151
    const/16 v30, 0x0

    .line 152
    .line 153
    :goto_5
    const-string v11, "lib"

    .line 154
    .line 155
    if-ge v15, v10, :cond_1d

    .line 156
    .line 157
    :try_start_5
    invoke-interface {v8, v15}, Landroid/util/AttributeSet;->getAttributeName(I)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v7

    .line 161
    move/from16 v32, v9

    .line 162
    .line 163
    const-string v9, "name"

    .line 164
    .line 165
    invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v9
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 169
    move/from16 v33, v9

    .line 170
    .line 171
    const-string v9, "bad attribute="

    .line 172
    .line 173
    if-eqz v33, :cond_8

    .line 174
    .line 175
    :try_start_6
    invoke-static {v4, v8, v15}, Lׅ/tt0;->P(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v18

    .line 179
    if-eqz v18, :cond_4

    .line 180
    .line 181
    goto :goto_6

    .line 182
    :cond_4
    move-object/from16 v18, v2

    .line 183
    .line 184
    :goto_6
    invoke-static/range {v18 .. v18}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 185
    .line 186
    .line 187
    move-result v33

    .line 188
    if-eqz v33, :cond_5

    .line 189
    .line 190
    new-instance v10, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-interface {v8}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v7

    .line 208
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    invoke-static {v3, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 222
    .line 223
    .line 224
    :goto_7
    move-object/from16 v34, v12

    .line 225
    .line 226
    :goto_8
    move/from16 v12, v16

    .line 227
    .line 228
    :goto_9
    move-object/from16 v7, v17

    .line 229
    .line 230
    move-object/from16 v9, v18

    .line 231
    .line 232
    move-object/from16 v1, v28

    .line 233
    .line 234
    :goto_a
    move-object/from16 v10, v29

    .line 235
    .line 236
    goto/16 :goto_f

    .line 237
    .line 238
    :cond_5
    if-eqz v1, :cond_6

    .line 239
    .line 240
    const/4 v7, 0x0

    .line 241
    invoke-interface {v8, v15, v7}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 242
    .line 243
    .line 244
    move-result v19

    .line 245
    :cond_6
    move/from16 v33, v10

    .line 246
    .line 247
    :cond_7
    :goto_b
    move-object/from16 v34, v12

    .line 248
    .line 249
    goto/16 :goto_e

    .line 250
    .line 251
    :cond_8
    move/from16 v33, v10

    .line 252
    .line 253
    const-string v10, "shortName"

    .line 254
    .line 255
    invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v10

    .line 259
    if-eqz v10, :cond_9

    .line 260
    .line 261
    if-eqz v1, :cond_7

    .line 262
    .line 263
    const/4 v7, 0x0

    .line 264
    invoke-interface {v8, v15, v7}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 265
    .line 266
    .line 267
    move-result v20

    .line 268
    goto :goto_b

    .line 269
    :cond_9
    invoke-virtual {v11, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v10
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 273
    move/from16 v34, v10

    .line 274
    .line 275
    const-string v10, ".."

    .line 276
    .line 277
    if-eqz v34, :cond_e

    .line 278
    .line 279
    :try_start_7
    invoke-interface {v8, v15}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v28

    .line 283
    if-eqz v28, :cond_a

    .line 284
    .line 285
    invoke-virtual/range {v28 .. v28}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v28

    .line 289
    :cond_a
    move-object/from16 v34, v28

    .line 290
    .line 291
    if-nez v1, :cond_c

    .line 292
    .line 293
    invoke-static/range {v34 .. v34}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 294
    .line 295
    .line 296
    move-result v28

    .line 297
    if-eqz v28, :cond_b

    .line 298
    .line 299
    new-instance v10, Ljava/lang/StringBuilder;

    .line 300
    .line 301
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-interface {v8}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v7

    .line 330
    invoke-static {v3, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 331
    .line 332
    .line 333
    move-object/from16 v9, v34

    .line 334
    .line 335
    goto :goto_c

    .line 336
    :cond_b
    move-object/from16 v9, v34

    .line 337
    .line 338
    invoke-virtual {v9, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 339
    .line 340
    .line 341
    move-result v10

    .line 342
    if-eqz v10, :cond_d

    .line 343
    .line 344
    new-instance v10, Ljava/lang/StringBuilder;

    .line 345
    .line 346
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 347
    .line 348
    .line 349
    const-string v15, "bad lib name in attribute="

    .line 350
    .line 351
    invoke-virtual {v10, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 352
    .line 353
    .line 354
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-interface {v8}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v7

    .line 364
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v7

    .line 377
    invoke-static {v3, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 378
    .line 379
    .line 380
    :goto_c
    move-object v1, v9

    .line 381
    move-object/from16 v34, v12

    .line 382
    .line 383
    move/from16 v12, v16

    .line 384
    .line 385
    move-object/from16 v7, v17

    .line 386
    .line 387
    move-object/from16 v9, v18

    .line 388
    .line 389
    goto/16 :goto_a

    .line 390
    .line 391
    :cond_c
    move-object/from16 v9, v34

    .line 392
    .line 393
    :cond_d
    move-object/from16 v28, v9

    .line 394
    .line 395
    goto/16 :goto_b

    .line 396
    .line 397
    :cond_e
    move-object/from16 v34, v12

    .line 398
    .line 399
    const-string v12, "libBasePath"

    .line 400
    .line 401
    invoke-virtual {v12, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 402
    .line 403
    .line 404
    move-result v12

    .line 405
    if-eqz v12, :cond_12

    .line 406
    .line 407
    invoke-interface {v8, v15}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v12

    .line 411
    if-eqz v12, :cond_f

    .line 412
    .line 413
    invoke-virtual {v12}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v12

    .line 417
    :cond_f
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 418
    .line 419
    .line 420
    move-result v29

    .line 421
    if-eqz v29, :cond_10

    .line 422
    .line 423
    new-instance v10, Ljava/lang/StringBuilder;

    .line 424
    .line 425
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 432
    .line 433
    .line 434
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    invoke-interface {v8}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v7

    .line 441
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v7

    .line 454
    invoke-static {v3, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 455
    .line 456
    .line 457
    goto :goto_d

    .line 458
    :cond_10
    invoke-virtual {v12, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 459
    .line 460
    .line 461
    move-result v9

    .line 462
    if-eqz v9, :cond_11

    .line 463
    .line 464
    new-instance v9, Ljava/lang/StringBuilder;

    .line 465
    .line 466
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 467
    .line 468
    .line 469
    const-string v10, "bad path in attribute="

    .line 470
    .line 471
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-virtual {v9, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    invoke-interface {v8}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v7

    .line 484
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 485
    .line 486
    .line 487
    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 488
    .line 489
    .line 490
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 491
    .line 492
    .line 493
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v7

    .line 497
    invoke-static {v3, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 498
    .line 499
    .line 500
    :goto_d
    move-object v10, v12

    .line 501
    move/from16 v12, v16

    .line 502
    .line 503
    move-object/from16 v7, v17

    .line 504
    .line 505
    move-object/from16 v9, v18

    .line 506
    .line 507
    move-object/from16 v1, v28

    .line 508
    .line 509
    goto/16 :goto_f

    .line 510
    .line 511
    :cond_11
    move-object/from16 v29, v12

    .line 512
    .line 513
    goto/16 :goto_e

    .line 514
    .line 515
    :cond_12
    const-string v10, "uniqName"

    .line 516
    .line 517
    invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    move-result v10

    .line 521
    if-eqz v10, :cond_14

    .line 522
    .line 523
    invoke-interface {v8, v15}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v10

    .line 527
    if-eqz v10, :cond_13

    .line 528
    .line 529
    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object v10

    .line 533
    :cond_13
    move-object/from16 v17, v10

    .line 534
    .line 535
    invoke-static/range {v17 .. v17}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 536
    .line 537
    .line 538
    move-result v10

    .line 539
    if-eqz v10, :cond_1b

    .line 540
    .line 541
    new-instance v10, Ljava/lang/StringBuilder;

    .line 542
    .line 543
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 547
    .line 548
    .line 549
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    invoke-interface {v8}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v7

    .line 559
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 563
    .line 564
    .line 565
    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 566
    .line 567
    .line 568
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v7

    .line 572
    invoke-static {v3, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 573
    .line 574
    .line 575
    goto/16 :goto_8

    .line 576
    .line 577
    :cond_14
    const-string v10, "type"

    .line 578
    .line 579
    invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 580
    .line 581
    .line 582
    move-result v10

    .line 583
    if-eqz v10, :cond_17

    .line 584
    .line 585
    invoke-interface {v8, v15}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    move-result-object v10

    .line 589
    if-eqz v10, :cond_15

    .line 590
    .line 591
    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 592
    .line 593
    .line 594
    move-result-object v10

    .line 595
    invoke-static {v10, v1}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->X(Ljava/lang/String;Z)I

    .line 596
    .line 597
    .line 598
    move-result v16

    .line 599
    :cond_15
    move/from16 v12, v16

    .line 600
    .line 601
    const/4 v1, -0x1

    .line 602
    if-ne v12, v1, :cond_16

    .line 603
    .line 604
    new-instance v1, Ljava/lang/StringBuilder;

    .line 605
    .line 606
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 610
    .line 611
    .line 612
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 613
    .line 614
    .line 615
    const-string v7, " val="

    .line 616
    .line 617
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 618
    .line 619
    .line 620
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 621
    .line 622
    .line 623
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 624
    .line 625
    .line 626
    invoke-interface {v8}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v7

    .line 630
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 631
    .line 632
    .line 633
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 634
    .line 635
    .line 636
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 637
    .line 638
    .line 639
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    move-result-object v1

    .line 643
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 644
    .line 645
    .line 646
    goto/16 :goto_9

    .line 647
    .line 648
    :cond_16
    move/from16 v16, v12

    .line 649
    .line 650
    goto :goto_e

    .line 651
    :cond_17
    const-string v1, "author"

    .line 652
    .line 653
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 654
    .line 655
    .line 656
    move-result v1

    .line 657
    if-eqz v1, :cond_18

    .line 658
    .line 659
    invoke-static {v4, v8, v15}, Lׅ/tt0;->P(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    move-result-object v21

    .line 663
    if-eqz v21, :cond_1b

    .line 664
    .line 665
    invoke-virtual/range {v21 .. v21}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 666
    .line 667
    .line 668
    move-result-object v21

    .line 669
    if-eqz p3, :cond_1b

    .line 670
    .line 671
    const/4 v7, 0x0

    .line 672
    invoke-interface {v8, v15, v7}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 673
    .line 674
    .line 675
    move-result v22

    .line 676
    goto :goto_e

    .line 677
    :cond_18
    const-string v1, "description"

    .line 678
    .line 679
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 680
    .line 681
    .line 682
    move-result v1

    .line 683
    if-eqz v1, :cond_19

    .line 684
    .line 685
    invoke-static {v4, v8, v15}, Lׅ/tt0;->P(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v24

    .line 689
    if-eqz v24, :cond_1b

    .line 690
    .line 691
    invoke-virtual/range {v24 .. v24}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 692
    .line 693
    .line 694
    move-result-object v24

    .line 695
    if-eqz p3, :cond_1b

    .line 696
    .line 697
    const/4 v7, 0x0

    .line 698
    invoke-interface {v8, v15, v7}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 699
    .line 700
    .line 701
    move-result v25

    .line 702
    goto :goto_e

    .line 703
    :cond_19
    const-string v1, "info"

    .line 704
    .line 705
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 706
    .line 707
    .line 708
    move-result v1

    .line 709
    if-eqz v1, :cond_1a

    .line 710
    .line 711
    invoke-static {v4, v8, v15}, Lׅ/tt0;->P(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;

    .line 712
    .line 713
    .line 714
    move-result-object v26

    .line 715
    if-eqz v26, :cond_1b

    .line 716
    .line 717
    invoke-virtual/range {v26 .. v26}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object v26

    .line 721
    if-eqz p3, :cond_1b

    .line 722
    .line 723
    const/4 v7, 0x0

    .line 724
    invoke-interface {v8, v15, v7}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 725
    .line 726
    .line 727
    move-result v27

    .line 728
    goto :goto_e

    .line 729
    :cond_1a
    const-string v1, "hidden"

    .line 730
    .line 731
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 732
    .line 733
    .line 734
    move-result v1

    .line 735
    if-eqz v1, :cond_1c

    .line 736
    .line 737
    const/4 v1, 0x0

    .line 738
    invoke-interface {v8, v15, v1}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    .line 739
    .line 740
    .line 741
    move-result v30

    .line 742
    :cond_1b
    :goto_e
    add-int/lit8 v15, v15, 0x1

    .line 743
    .line 744
    move/from16 v1, p3

    .line 745
    .line 746
    move/from16 v9, v32

    .line 747
    .line 748
    move/from16 v10, v33

    .line 749
    .line 750
    move-object/from16 v12, v34

    .line 751
    .line 752
    goto/16 :goto_5

    .line 753
    .line 754
    :cond_1c
    new-instance v1, Ljava/lang/StringBuilder;

    .line 755
    .line 756
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 757
    .line 758
    .line 759
    const-string v9, "unknown attribute="

    .line 760
    .line 761
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 762
    .line 763
    .line 764
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 765
    .line 766
    .line 767
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 768
    .line 769
    .line 770
    invoke-interface {v8}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 771
    .line 772
    .line 773
    move-result-object v7

    .line 774
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 775
    .line 776
    .line 777
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v1

    .line 781
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 782
    .line 783
    .line 784
    goto/16 :goto_8

    .line 785
    .line 786
    :cond_1d
    move/from16 v32, v9

    .line 787
    .line 788
    goto/16 :goto_7

    .line 789
    .line 790
    :goto_f
    :try_start_8
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 791
    .line 792
    .line 793
    move-result v15
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 794
    if-nez v15, :cond_1e

    .line 795
    .line 796
    const/4 v15, -0x1

    .line 797
    if-ne v12, v15, :cond_1f

    .line 798
    .line 799
    :cond_1e
    move-object/from16 v7, p4

    .line 800
    .line 801
    move-object/from16 v25, v6

    .line 802
    .line 803
    move-object/from16 v24, v8

    .line 804
    .line 805
    move-object v0, v13

    .line 806
    move-object v1, v14

    .line 807
    move-object/from16 v12, v34

    .line 808
    .line 809
    const/16 v31, 0x0

    .line 810
    .line 811
    goto/16 :goto_19

    .line 812
    .line 813
    :cond_1f
    if-eqz p3, :cond_20

    .line 814
    .line 815
    :try_start_9
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 816
    .line 817
    .line 818
    move-result v15
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 819
    if-eqz v15, :cond_20

    .line 820
    .line 821
    const/high16 v15, -0x80000000

    .line 822
    .line 823
    and-int/2addr v15, v12

    .line 824
    if-eqz v15, :cond_20

    .line 825
    .line 826
    move-object/from16 v11, v23

    .line 827
    .line 828
    move-object v15, v11

    .line 829
    goto :goto_14

    .line 830
    :cond_20
    :try_start_a
    invoke-virtual {v1, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 831
    .line 832
    .line 833
    move-result v11
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 834
    if-eqz v11, :cond_22

    .line 835
    .line 836
    :try_start_b
    const-string v11, ".so"

    .line 837
    .line 838
    invoke-virtual {v1, v11}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 839
    .line 840
    .line 841
    move-result v11
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 842
    if-nez v11, :cond_21

    .line 843
    .line 844
    goto :goto_11

    .line 845
    :cond_21
    :goto_10
    const/4 v11, 0x0

    .line 846
    goto :goto_12

    .line 847
    :cond_22
    :goto_11
    :try_start_c
    invoke-static {v1}, Ljava/lang/System;->mapLibraryName(Ljava/lang/String;)Ljava/lang/String;

    .line 848
    .line 849
    .line 850
    move-result-object v1

    .line 851
    goto :goto_10

    .line 852
    :goto_12
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 853
    .line 854
    .line 855
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 856
    .line 857
    .line 858
    move-result v15
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    .line 859
    if-nez v15, :cond_23

    .line 860
    .line 861
    :try_start_d
    iget-object v15, v0, Landroid/content/pm/ApplicationInfo;->dataDir:Ljava/lang/String;

    .line 862
    .line 863
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 864
    .line 865
    .line 866
    sget-char v15, Ljava/io/File;->separatorChar:C

    .line 867
    .line 868
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 869
    .line 870
    .line 871
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 872
    .line 873
    .line 874
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 875
    .line 876
    .line 877
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 878
    .line 879
    .line 880
    goto :goto_13

    .line 881
    :cond_23
    :try_start_e
    iget-object v15, v0, Landroid/content/pm/ApplicationInfo;->nativeLibraryDir:Ljava/lang/String;

    .line 882
    .line 883
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 884
    .line 885
    .line 886
    sget-char v15, Ljava/io/File;->separatorChar:C

    .line 887
    .line 888
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 889
    .line 890
    .line 891
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 892
    .line 893
    .line 894
    :goto_13
    new-instance v15, Ljava/io/File;

    .line 895
    .line 896
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 897
    .line 898
    .line 899
    move-result-object v11

    .line 900
    invoke-direct {v15, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 904
    .line 905
    .line 906
    move-result-object v11
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_2
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 907
    :goto_14
    if-nez p3, :cond_24

    .line 908
    .line 909
    if-eqz v15, :cond_25

    .line 910
    .line 911
    :try_start_f
    invoke-virtual {v15}, Ljava/io/File;->exists()Z

    .line 912
    .line 913
    .line 914
    move-result v16

    .line 915
    if-eqz v16, :cond_25

    .line 916
    .line 917
    invoke-virtual {v15}, Ljava/io/File;->canRead()Z

    .line 918
    .line 919
    .line 920
    move-result v16

    .line 921
    if-eqz v16, :cond_25

    .line 922
    .line 923
    :cond_24
    move-object v15, v6

    .line 924
    goto :goto_16

    .line 925
    :cond_25
    new-instance v7, Ljava/lang/StringBuilder;

    .line 926
    .line 927
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 928
    .line 929
    .line 930
    const-string v9, "Can\'t find/read library="

    .line 931
    .line 932
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 933
    .line 934
    .line 935
    if-eqz v15, :cond_26

    .line 936
    .line 937
    invoke-virtual {v15}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 938
    .line 939
    .line 940
    move-result-object v9

    .line 941
    goto :goto_15

    .line 942
    :cond_26
    move-object v9, v2

    .line 943
    :goto_15
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 944
    .line 945
    .line 946
    const-string v9, " lib="

    .line 947
    .line 948
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 949
    .line 950
    .line 951
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 952
    .line 953
    .line 954
    const-string v1, " libBasePath="

    .line 955
    .line 956
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 957
    .line 958
    .line 959
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 960
    .line 961
    .line 962
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v1

    .line 966
    invoke-static {v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_0
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 967
    .line 968
    .line 969
    move-object/from16 v7, p4

    .line 970
    .line 971
    move-object/from16 v25, v6

    .line 972
    .line 973
    move-object/from16 v24, v8

    .line 974
    .line 975
    move-object v0, v13

    .line 976
    move-object v1, v14

    .line 977
    move-object/from16 v12, v34

    .line 978
    .line 979
    const/16 v31, 0x0

    .line 980
    .line 981
    goto/16 :goto_1a

    .line 982
    .line 983
    :goto_16
    :try_start_10
    new-instance v6, Lׅ/b51;
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_2
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    .line 984
    .line 985
    move-object v0, v13

    .line 986
    move-object/from16 v13, v21

    .line 987
    .line 988
    move/from16 v16, v25

    .line 989
    .line 990
    move-object/from16 v17, v26

    .line 991
    .line 992
    move/from16 v18, v27

    .line 993
    .line 994
    const/16 v31, 0x0

    .line 995
    .line 996
    move-object/from16 v21, v10

    .line 997
    .line 998
    move-object/from16 v25, v15

    .line 999
    .line 1000
    move/from16 v10, v19

    .line 1001
    .line 1002
    move-object/from16 v15, v24

    .line 1003
    .line 1004
    move-object/from16 v24, v8

    .line 1005
    .line 1006
    move-object/from16 v19, v11

    .line 1007
    .line 1008
    move v8, v12

    .line 1009
    move/from16 v11, v20

    .line 1010
    .line 1011
    move-object/from16 v12, v34

    .line 1012
    .line 1013
    move-object/from16 v20, v1

    .line 1014
    .line 1015
    move-object v1, v14

    .line 1016
    move/from16 v14, v22

    .line 1017
    .line 1018
    move/from16 v22, v30

    .line 1019
    .line 1020
    :try_start_11
    invoke-direct/range {v6 .. v22}, Lׅ/b51;-><init>(Ljava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 1021
    .line 1022
    .line 1023
    invoke-virtual {v6}, Lׅ/b51;->B()Z

    .line 1024
    .line 1025
    .line 1026
    move-result v7

    .line 1027
    if-eqz v7, :cond_27

    .line 1028
    .line 1029
    move-object/from16 v7, p4

    .line 1030
    .line 1031
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1032
    .line 1033
    .line 1034
    goto/16 :goto_1a

    .line 1035
    .line 1036
    :catchall_1
    move-exception v0

    .line 1037
    :goto_17
    move-object/from16 v23, v24

    .line 1038
    .line 1039
    goto/16 :goto_1e

    .line 1040
    .line 1041
    :catch_1
    move-exception v0

    .line 1042
    :goto_18
    move-object/from16 v23, v24

    .line 1043
    .line 1044
    goto/16 :goto_1d

    .line 1045
    .line 1046
    :cond_27
    move-object/from16 v7, p4

    .line 1047
    .line 1048
    new-instance v8, Ljava/lang/StringBuilder;

    .line 1049
    .line 1050
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 1051
    .line 1052
    .line 1053
    const-string v9, "bad plugin definition="

    .line 1054
    .line 1055
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1056
    .line 1057
    .line 1058
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1059
    .line 1060
    .line 1061
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v6

    .line 1065
    invoke-static {v3, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1066
    .line 1067
    .line 1068
    goto :goto_1a

    .line 1069
    :catchall_2
    move-exception v0

    .line 1070
    move-object/from16 v24, v8

    .line 1071
    .line 1072
    goto :goto_17

    .line 1073
    :catch_2
    move-exception v0

    .line 1074
    move-object/from16 v24, v8

    .line 1075
    .line 1076
    const/16 v31, 0x0

    .line 1077
    .line 1078
    goto :goto_18

    .line 1079
    :goto_19
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1080
    .line 1081
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 1082
    .line 1083
    .line 1084
    const-string v8, "bad plugin definition at "

    .line 1085
    .line 1086
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1087
    .line 1088
    .line 1089
    invoke-interface/range {v24 .. v24}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v8

    .line 1093
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1094
    .line 1095
    .line 1096
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1097
    .line 1098
    .line 1099
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1100
    .line 1101
    .line 1102
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v6

    .line 1106
    invoke-static {v3, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1107
    .line 1108
    .line 1109
    goto :goto_1a

    .line 1110
    :cond_28
    move-object/from16 v7, p4

    .line 1111
    .line 1112
    move-object/from16 v25, v6

    .line 1113
    .line 1114
    move-object/from16 v24, v8

    .line 1115
    .line 1116
    move/from16 v32, v9

    .line 1117
    .line 1118
    move-object v0, v13

    .line 1119
    move-object v1, v14

    .line 1120
    const/16 v31, 0x0

    .line 1121
    .line 1122
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1123
    .line 1124
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 1125
    .line 1126
    .line 1127
    const-string v8, "bad tag="

    .line 1128
    .line 1129
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1130
    .line 1131
    .line 1132
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1133
    .line 1134
    .line 1135
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1136
    .line 1137
    .line 1138
    invoke-interface/range {v24 .. v24}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v8

    .line 1142
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1143
    .line 1144
    .line 1145
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1146
    .line 1147
    .line 1148
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1149
    .line 1150
    .line 1151
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v6

    .line 1155
    invoke-static {v3, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1156
    .line 1157
    .line 1158
    :goto_1a
    invoke-interface/range {v24 .. v24}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 1159
    .line 1160
    .line 1161
    move-result v6

    .line 1162
    :cond_29
    :goto_1b
    invoke-interface/range {v24 .. v24}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 1163
    .line 1164
    .line 1165
    move-result v8

    .line 1166
    const/4 v9, 0x1

    .line 1167
    if-eq v8, v9, :cond_2a

    .line 1168
    .line 1169
    const/4 v9, 0x3

    .line 1170
    if-ne v8, v9, :cond_29

    .line 1171
    .line 1172
    invoke-interface/range {v24 .. v24}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    .line 1173
    .line 1174
    .line 1175
    move-result v8
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_1
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    .line 1176
    if-le v8, v6, :cond_2a

    .line 1177
    .line 1178
    goto :goto_1b

    .line 1179
    :cond_2a
    move-object v13, v0

    .line 1180
    move-object v14, v1

    .line 1181
    move-object/from16 v8, v24

    .line 1182
    .line 1183
    move-object/from16 v6, v25

    .line 1184
    .line 1185
    move/from16 v9, v32

    .line 1186
    .line 1187
    const/4 v10, 0x1

    .line 1188
    move-object/from16 v0, p1

    .line 1189
    .line 1190
    move/from16 v1, p3

    .line 1191
    .line 1192
    goto/16 :goto_1

    .line 1193
    .line 1194
    :cond_2b
    move-object/from16 v7, p4

    .line 1195
    .line 1196
    const/16 v31, 0x0

    .line 1197
    .line 1198
    move-object/from16 v0, p1

    .line 1199
    .line 1200
    move/from16 v1, p3

    .line 1201
    .line 1202
    goto/16 :goto_4

    .line 1203
    .line 1204
    :goto_1c
    invoke-interface/range {v24 .. v24}, Landroid/content/res/XmlResourceParser;->close()V

    .line 1205
    .line 1206
    .line 1207
    const/4 v9, 0x1

    .line 1208
    return v9

    .line 1209
    :cond_2c
    move-object/from16 v24, v8

    .line 1210
    .line 1211
    move-object v0, v13

    .line 1212
    move-object v1, v14

    .line 1213
    const/16 v31, 0x0

    .line 1214
    .line 1215
    :try_start_12
    new-instance v4, Ljava/lang/RuntimeException;

    .line 1216
    .line 1217
    new-instance v6, Ljava/lang/StringBuilder;

    .line 1218
    .line 1219
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 1220
    .line 1221
    .line 1222
    const-string v7, "XML document must start with <plugins> tag, found="

    .line 1223
    .line 1224
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1225
    .line 1226
    .line 1227
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1228
    .line 1229
    .line 1230
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1231
    .line 1232
    .line 1233
    invoke-interface/range {v24 .. v24}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v1

    .line 1237
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1238
    .line 1239
    .line 1240
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1241
    .line 1242
    .line 1243
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1244
    .line 1245
    .line 1246
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1247
    .line 1248
    .line 1249
    move-result-object v0

    .line 1250
    invoke-direct {v4, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1251
    .line 1252
    .line 1253
    throw v4
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_1
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 1254
    :catchall_3
    move-exception v0

    .line 1255
    goto :goto_1e

    .line 1256
    :catch_3
    move-exception v0

    .line 1257
    goto/16 :goto_2

    .line 1258
    .line 1259
    :goto_1d
    :try_start_13
    invoke-static {v3, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_3

    .line 1260
    .line 1261
    .line 1262
    if-eqz v23, :cond_2d

    .line 1263
    .line 1264
    invoke-interface/range {v23 .. v23}, Landroid/content/res/XmlResourceParser;->close()V

    .line 1265
    .line 1266
    .line 1267
    :cond_2d
    return v31

    .line 1268
    :goto_1e
    if-eqz v23, :cond_2e

    .line 1269
    .line 1270
    invoke-interface/range {v23 .. v23}, Landroid/content/res/XmlResourceParser;->close()V

    .line 1271
    .line 1272
    .line 1273
    :cond_2e
    throw v0
.end method

.method public static declared-synchronized O()I
    .locals 2

    .line 1
    const-class v0, Lׅ/tt0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget v1, Lׅ/tt0;->B:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    throw v1
.end method

.method public static P(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;I)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, p2, v0}, Landroid/util/AttributeSet;->getAttributeResourceValue(II)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-interface {p1, p2}, Landroid/util/AttributeSet;->getAttributeValue(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :goto_0
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :cond_1
    return-object p0
.end method

.method public static X(II)I
    .locals 1

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int v0, v0, p1

    .line 6
    .line 7
    div-int/lit16 v0, v0, 0xff

    .line 8
    .line 9
    invoke-static {p0, v0}, Lׅ/pm;->x(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final a()Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    const/16 v1, 0x20

    .line 8
    .line 9
    if-gt v0, v1, :cond_1

    .line 10
    .line 11
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 12
    .line 13
    const-string v1, "motorola"

    .line 14
    .line 15
    invoke-static {v1, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    const-string v1, "lenovo"

    .line 22
    .line 23
    invoke-static {v1, v0}, Lkotlin/text/StringsKt;->K(Ljava/lang/String;Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    :cond_0
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    return v0
.end method

.method public static b(IIF)I
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    mul-float v0, v0, p2

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    invoke-static {p1, p2}, Lׅ/pm;->x(II)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-static {p1, p0}, Lׅ/pm;->Х(II)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static c(I)Ljava/lang/String;
    .locals 4

    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 2
    .line 3
    and-int/2addr v0, p0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const-string v0, " DESC"

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string v0, ""

    .line 10
    .line 11
    :goto_0
    const v1, -0x40000001    # -1.9999999f

    .line 12
    .line 13
    .line 14
    and-int/2addr p0, v1

    .line 15
    const-string v1, " COLLATE NOCASE "

    .line 16
    .line 17
    if-eqz p0, :cond_3

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    const-string v3, ", "

    .line 21
    .line 22
    if-eq p0, v2, :cond_2

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    if-eq p0, v2, :cond_1

    .line 26
    .line 27
    invoke-static {}, Lׅ/tt0;->Р()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0, v1, v0}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_1
    invoke-static {}, Lׅ/tt0;->Р()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string v2, "artists.num_files"

    .line 41
    .line 42
    invoke-static {v2, v0, v3, p0, v1}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    :cond_2
    invoke-static {}, Lׅ/tt0;->Р()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const-string v2, "artists.created_at"

    .line 59
    .line 60
    invoke-static {v2, v0, v3, p0, v1}, Lׅ/cz0;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_3
    invoke-static {}, Lׅ/tt0;->Р()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-static {p0, v1, v0}, Lׅ/hw1;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method

.method public static final d(Lcom/maxmpz/audioplayer/rest/RestProvider;J)Lׅ/m22;
    .locals 3

    .line 1
    const-wide/16 v0, -0x2

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->B()Lׅ/bf1;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lׅ/bf1;->getRawFiles()Lׅ/mh1;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p0, p1, p2, v0}, Lׅ/tt0;->e(Lcom/maxmpz/audioplayer/rest/RestProvider;JLׅ/ie1;)Lׅ/m22;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const-wide/16 v0, 0x0

    .line 21
    .line 22
    cmp-long v2, p1, v0

    .line 23
    .line 24
    if-gtz v2, :cond_1

    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    return-object p0

    .line 28
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->B()Lׅ/bf1;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lׅ/bf1;->getFiles()Lׅ/he1;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {p0, p1, p2, v0}, Lׅ/tt0;->e(Lcom/maxmpz/audioplayer/rest/RestProvider;JLׅ/ie1;)Lׅ/m22;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static final e(Lcom/maxmpz/audioplayer/rest/RestProvider;JLׅ/ie1;)Lׅ/m22;
    .locals 62

    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/maxmpz/audioplayer/rest/RestProvider;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    :goto_0
    return-object v1

    .line 16
    :cond_1
    invoke-static/range {p1 .. p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    filled-new-array {v3}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    move-object/from16 v4, p3

    .line 25
    .line 26
    invoke-virtual {v4, v0, v3}, Lׅ/je1;->d1(Landroid/database/sqlite/SQLiteDatabase;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-eqz v3, :cond_f

    .line 31
    .line 32
    :try_start_0
    invoke-interface {v3}, Landroid/database/Cursor;->getCount()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_f

    .line 37
    .line 38
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    goto/16 :goto_b

    .line 45
    .line 46
    :cond_2
    const/4 v0, 0x0

    .line 47
    invoke-interface {v3, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    const-string v5, ""

    .line 52
    .line 53
    if-nez v1, :cond_3

    .line 54
    .line 55
    move-object v1, v5

    .line 56
    :cond_3
    const/4 v6, 0x6

    .line 57
    :try_start_1
    invoke-interface {v3, v6}, Landroid/database/Cursor;->isNull(I)Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-nez v7, :cond_4

    .line 62
    .line 63
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getInt(I)I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    :goto_1
    move/from16 v43, v7

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :catchall_0
    move-exception v0

    .line 71
    move-object v1, v0

    .line 72
    goto/16 :goto_a

    .line 73
    .line 74
    :cond_4
    invoke-static {v2, v1}, Lׅ/ww0;->L(Landroid/content/Context;Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    goto :goto_1

    .line 79
    :goto_2
    const/4 v7, 0x1

    .line 80
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    const/4 v9, 0x2

    .line 85
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v29

    .line 89
    const/4 v9, 0x3

    .line 90
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v30

    .line 94
    const/16 v9, 0x13

    .line 95
    .line 96
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v31

    .line 100
    const/16 v9, 0xb

    .line 101
    .line 102
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 103
    .line 104
    .line 105
    move-result v36

    .line 106
    const/4 v9, 0x4

    .line 107
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 108
    .line 109
    .line 110
    move-result v33

    .line 111
    const/16 v9, 0x9

    .line 112
    .line 113
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    if-eqz v9, :cond_5

    .line 118
    .line 119
    const/16 v44, 0x1

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_5
    const/16 v44, 0x0

    .line 123
    .line 124
    :goto_3
    const/16 v9, 0xa

    .line 125
    .line 126
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 127
    .line 128
    .line 129
    move-result v45

    .line 130
    const/16 v9, 0xe

    .line 131
    .line 132
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 133
    .line 134
    .line 135
    move-result-wide v46

    .line 136
    const/16 v9, 0xf

    .line 137
    .line 138
    invoke-interface {v3, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 139
    .line 140
    .line 141
    move-result v9

    .line 142
    int-to-long v9, v9

    .line 143
    const/16 v11, 0x12

    .line 144
    .line 145
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 146
    .line 147
    .line 148
    move-result v37

    .line 149
    const/4 v11, 0x7

    .line 150
    invoke-interface {v3, v11}, Landroid/database/Cursor;->getLong(I)J

    .line 151
    .line 152
    .line 153
    move-result-wide v11

    .line 154
    const/16 v13, 0xd

    .line 155
    .line 156
    invoke-interface {v3, v13}, Landroid/database/Cursor;->getLong(I)J

    .line 157
    .line 158
    .line 159
    move-result-wide v13

    .line 160
    const/16 v15, 0x14

    .line 161
    .line 162
    invoke-interface {v3, v15}, Landroid/database/Cursor;->getLong(I)J

    .line 163
    .line 164
    .line 165
    move-result-wide v15

    .line 166
    const/16 p0, 0x1

    .line 167
    .line 168
    const/16 v7, 0xc

    .line 169
    .line 170
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 171
    .line 172
    .line 173
    move-result-wide v17

    .line 174
    const/16 v7, 0x16

    .line 175
    .line 176
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 177
    .line 178
    .line 179
    move-result v35

    .line 180
    const/16 v7, 0x18

    .line 181
    .line 182
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 183
    .line 184
    .line 185
    move-result v34

    .line 186
    const/16 v7, 0x19

    .line 187
    .line 188
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v50

    .line 192
    const/16 v7, 0x1a

    .line 193
    .line 194
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 195
    .line 196
    .line 197
    move-result v7

    .line 198
    if-eqz v7, :cond_6

    .line 199
    .line 200
    const/16 v51, 0x1

    .line 201
    .line 202
    goto :goto_4

    .line 203
    :cond_6
    const/16 v51, 0x0

    .line 204
    .line 205
    :goto_4
    const/16 v7, 0x1b

    .line 206
    .line 207
    invoke-interface {v3, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 208
    .line 209
    .line 210
    move-result v19

    .line 211
    if-eqz v19, :cond_8

    .line 212
    .line 213
    :cond_7
    const/16 v53, 0x0

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_8
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getInt(I)I

    .line 217
    .line 218
    .line 219
    move-result v7

    .line 220
    if-eqz v7, :cond_7

    .line 221
    .line 222
    const/16 v53, 0x1

    .line 223
    .line 224
    :goto_5
    const/16 v7, 0x1c

    .line 225
    .line 226
    invoke-interface {v3, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v32

    .line 230
    invoke-virtual {v4}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 231
    .line 232
    .line 233
    move-result-object v48

    .line 234
    invoke-virtual {v4}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 235
    .line 236
    .line 237
    move-result-object v49

    .line 238
    if-eqz v8, :cond_a

    .line 239
    .line 240
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 241
    .line 242
    .line 243
    move-result v7

    .line 244
    if-nez v7, :cond_9

    .line 245
    .line 246
    goto :goto_6

    .line 247
    :cond_9
    move-object/from16 v28, v8

    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_a
    :goto_6
    const v7, 0x7f080a51

    .line 251
    .line 252
    .line 253
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v7

    .line 257
    sget-object v8, Lׅ/a20;->a:Lׅ/mt1;

    .line 258
    .line 259
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 260
    .line 261
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 262
    .line 263
    .line 264
    move-result v8

    .line 265
    if-lez v8, :cond_d

    .line 266
    .line 267
    const/16 v5, 0x2f

    .line 268
    .line 269
    invoke-static {v1, v5, v0, v6}, Lkotlin/text/StringsKt;->О(Ljava/lang/CharSequence;CII)I

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    const/4 v5, -0x1

    .line 274
    if-eq v0, v5, :cond_c

    .line 275
    .line 276
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 277
    .line 278
    .line 279
    move-result v5

    .line 280
    add-int/lit8 v5, v5, -0x1

    .line 281
    .line 282
    if-ne v0, v5, :cond_b

    .line 283
    .line 284
    goto :goto_7

    .line 285
    :cond_b
    add-int/lit8 v0, v0, 0x1

    .line 286
    .line 287
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v5

    .line 291
    goto :goto_8

    .line 292
    :cond_c
    :goto_7
    move-object v5, v1

    .line 293
    goto :goto_8

    .line 294
    :cond_d
    if-nez v7, :cond_e

    .line 295
    .line 296
    goto :goto_8

    .line 297
    :cond_e
    move-object v5, v7

    .line 298
    :goto_8
    move-object/from16 v28, v5

    .line 299
    .line 300
    :goto_9
    new-instance v4, Lׅ/m22;

    .line 301
    .line 302
    invoke-interface/range {p3 .. p3}, Lׅ/rg1;->k()I

    .line 303
    .line 304
    .line 305
    move-result v24

    .line 306
    invoke-interface/range {p3 .. p3}, Lׅ/ae1;->E0()I

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v25

    .line 314
    invoke-interface/range {p3 .. p3}, Lׅ/rg1;->Z()I

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    invoke-static {v2, v0}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 319
    .line 320
    .line 321
    move-result v26

    .line 322
    sget-object v0, Lׅ/eh1;->mNextTrackSerial:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 323
    .line 324
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 325
    .line 326
    .line 327
    move-result v52

    .line 328
    const/16 v60, 0x0

    .line 329
    .line 330
    const/16 v61, 0x0

    .line 331
    .line 332
    const/16 v42, 0x0

    .line 333
    .line 334
    move-wide/from16 v21, v9

    .line 335
    .line 336
    move-wide v9, v11

    .line 337
    move-wide v11, v13

    .line 338
    move-wide v13, v15

    .line 339
    move-wide/from16 v15, v17

    .line 340
    .line 341
    const/high16 v17, -0x80000000

    .line 342
    .line 343
    const/16 v18, 0x1

    .line 344
    .line 345
    const/16 v19, 0x0

    .line 346
    .line 347
    const-wide/16 v7, 0x0

    .line 348
    .line 349
    const/16 v23, 0x0

    .line 350
    .line 351
    const/16 v27, 0x0

    .line 352
    .line 353
    const/16 v38, 0x0

    .line 354
    .line 355
    const/16 v39, 0x0

    .line 356
    .line 357
    const/16 v40, 0x0

    .line 358
    .line 359
    const/16 v41, 0x0

    .line 360
    .line 361
    const-wide/16 v56, 0x0

    .line 362
    .line 363
    move-object/from16 v55, p3

    .line 364
    .line 365
    move-object/from16 v58, v48

    .line 366
    .line 367
    move-object/from16 v59, p3

    .line 368
    .line 369
    move-wide/from16 v5, p1

    .line 370
    .line 371
    move-object/from16 v54, p3

    .line 372
    .line 373
    move-object/from16 v20, v1

    .line 374
    .line 375
    invoke-direct/range {v4 .. v61}, Lׅ/m22;-><init>(JJJJJJIIILjava/lang/String;JLjava/lang/String;ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z[FIZIJLandroid/net/Uri;Landroid/net/Uri;Ljava/lang/String;ZIZLׅ/rg1;Lׅ/ie1;JLandroid/net/Uri;Lׅ/rg1;Lׅ/cy0;[B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 376
    .line 377
    .line 378
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    .line 379
    .line 380
    .line 381
    return-object v4

    .line 382
    :goto_a
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 383
    :catchall_1
    move-exception v0

    .line 384
    invoke-static {v3, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 385
    .line 386
    .line 387
    throw v0

    .line 388
    :cond_f
    :goto_b
    invoke-static {v3, v1}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 389
    .line 390
    .line 391
    return-object v1
.end method

.method public static f(Landroid/content/pm/PackageInfo;Ljava/io/File;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "profileinstaller_profileWrittenFor_lastUpdateTime.dat"

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    new-instance p1, Ljava/io/DataOutputStream;

    .line 9
    .line 10
    new-instance v1, Ljava/io/FileOutputStream;

    .line 11
    .line 12
    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p1, v1}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    :try_start_1
    iget-wide v0, p0, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 19
    .line 20
    invoke-virtual {p1, v0, v1}, Ljava/io/DataOutputStream;->writeLong(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    .line 23
    :try_start_2
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception p0

    .line 28
    :try_start_3
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_1
    move-exception p1

    .line 33
    :try_start_4
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    throw p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 37
    :catch_0
    return-void
.end method

.method public static final h(Landroid/view/View;Ljava/lang/String;)V
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/maxmpz/widget/base/FastTextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/maxmpz/widget/base/FastTextView;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const-string v0, "null cannot be cast to non-null type com.maxmpz.widget.base.TextView"

    .line 12
    .line 13
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast p0, Lcom/maxmpz/widget/base/TextView;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static final i(Ljava/lang/String;)[B
    .locals 2

    .line 1
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/zip/GZIPOutputStream;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p0}, Ljava/io/OutputStream;->write([B)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static j(Landroid/content/Context;Ljava/util/concurrent/Executor;Lׅ/z71;Z)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v5, p2

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    new-instance v0, Ljava/io/File;

    .line 22
    .line 23
    iget-object v3, v3, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v8, 0x7

    .line 37
    const/4 v9, 0x0

    .line 38
    :try_start_0
    invoke-virtual {v0, v2, v9}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 39
    .line 40
    .line 41
    move-result-object v10
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_12

    .line 42
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 43
    .line 44
    .line 45
    move-result-object v11

    .line 46
    const-string v3, "ProfileInstaller"

    .line 47
    .line 48
    const/4 v12, 0x0

    .line 49
    if-nez p3, :cond_4

    .line 50
    .line 51
    new-instance v0, Ljava/io/File;

    .line 52
    .line 53
    const-string v7, "profileinstaller_profileWrittenFor_lastUpdateTime.dat"

    .line 54
    .line 55
    invoke-direct {v0, v11, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-nez v7, :cond_0

    .line 63
    .line 64
    :goto_0
    const/4 v0, 0x0

    .line 65
    goto :goto_3

    .line 66
    :cond_0
    :try_start_1
    new-instance v7, Ljava/io/DataInputStream;

    .line 67
    .line 68
    new-instance v14, Ljava/io/FileInputStream;

    .line 69
    .line 70
    invoke-direct {v14, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 71
    .line 72
    .line 73
    invoke-direct {v7, v14}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 74
    .line 75
    .line 76
    :try_start_2
    invoke-virtual {v7}, Ljava/io/DataInputStream;->readLong()J

    .line 77
    .line 78
    .line 79
    move-result-wide v14
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 80
    :try_start_3
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    .line 81
    .line 82
    .line 83
    move-wide/from16 v16, v14

    .line 84
    .line 85
    iget-wide v13, v10, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    .line 86
    .line 87
    cmp-long v0, v16, v13

    .line 88
    .line 89
    if-nez v0, :cond_1

    .line 90
    .line 91
    const/4 v0, 0x1

    .line 92
    goto :goto_1

    .line 93
    :cond_1
    const/4 v0, 0x0

    .line 94
    :goto_1
    if-eqz v0, :cond_2

    .line 95
    .line 96
    const/4 v7, 0x2

    .line 97
    invoke-interface {v5, v7, v12}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :catch_0
    nop

    .line 102
    goto :goto_0

    .line 103
    :catchall_0
    move-exception v0

    .line 104
    move-object v13, v0

    .line 105
    :try_start_4
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :catchall_1
    move-exception v0

    .line 110
    :try_start_5
    invoke-virtual {v13, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 111
    .line 112
    .line 113
    :goto_2
    throw v13
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0

    .line 114
    :cond_2
    :goto_3
    if-nez v0, :cond_3

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 118
    .line 119
    const-string v2, "Skipping profile installation for "

    .line 120
    .line 121
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    invoke-static {v1, v9}, Lׅ/c81;->А(Landroid/content/Context;Z)V

    .line 139
    .line 140
    .line 141
    goto/16 :goto_3a

    .line 142
    .line 143
    :cond_4
    :goto_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    const-string v7, "Installing profile for "

    .line 146
    .line 147
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-static {v3, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    sget-object v13, Lׅ/ww0;->х:[B

    .line 165
    .line 166
    new-instance v7, Ljava/io/File;

    .line 167
    .line 168
    new-instance v0, Ljava/io/File;

    .line 169
    .line 170
    const-string v3, "/data/misc/profiles/cur/0"

    .line 171
    .line 172
    invoke-direct {v0, v3, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    const-string v2, "primary.prof"

    .line 176
    .line 177
    invoke-direct {v7, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    new-instance v2, Lׅ/zz;

    .line 181
    .line 182
    const-string v0, "dexopt/baseline.prof"

    .line 183
    .line 184
    move-object v3, v4

    .line 185
    move-object/from16 v4, p1

    .line 186
    .line 187
    invoke-direct/range {v2 .. v7}, Lׅ/zz;-><init>(Landroid/content/res/AssetManager;Ljava/util/concurrent/Executor;Lׅ/z71;Ljava/lang/String;Ljava/io/File;)V

    .line 188
    .line 189
    .line 190
    iget-object v4, v2, Lׅ/zz;->х:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast v4, [B

    .line 193
    .line 194
    if-nez v4, :cond_5

    .line 195
    .line 196
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 197
    .line 198
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    const/4 v3, 0x3

    .line 203
    invoke-virtual {v2, v3, v0}, Lׅ/zz;->А(ILjava/io/Serializable;)V

    .line 204
    .line 205
    .line 206
    :goto_5
    const/4 v7, 0x1

    .line 207
    goto/16 :goto_37

    .line 208
    .line 209
    :cond_5
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    .line 210
    .line 211
    .line 212
    move-result v6

    .line 213
    const/4 v14, 0x4

    .line 214
    if-eqz v6, :cond_7

    .line 215
    .line 216
    invoke-virtual {v7}, Ljava/io/File;->canWrite()Z

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    if-nez v6, :cond_6

    .line 221
    .line 222
    invoke-virtual {v2, v14, v12}, Lׅ/zz;->А(ILjava/io/Serializable;)V

    .line 223
    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_6
    const/4 v6, 0x1

    .line 227
    goto :goto_6

    .line 228
    :cond_7
    :try_start_6
    invoke-virtual {v7}, Ljava/io/File;->createNewFile()Z

    .line 229
    .line 230
    .line 231
    move-result v6

    .line 232
    if-nez v6, :cond_6

    .line 233
    .line 234
    invoke-virtual {v2, v14, v12}, Lׅ/zz;->А(ILjava/io/Serializable;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1

    .line 235
    .line 236
    .line 237
    goto :goto_5

    .line 238
    :catch_1
    const/4 v7, 0x1

    .line 239
    goto/16 :goto_36

    .line 240
    .line 241
    :goto_6
    iput-boolean v6, v2, Lׅ/zz;->B:Z

    .line 242
    .line 243
    const/4 v6, 0x6

    .line 244
    :try_start_7
    invoke-virtual {v2, v3, v0}, Lׅ/zz;->В(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/FileInputStream;

    .line 245
    .line 246
    .line 247
    move-result-object v0
    :try_end_7
    .catch Ljava/io/FileNotFoundException; {:try_start_7 .. :try_end_7} :catch_3
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    .line 248
    move-object v7, v0

    .line 249
    goto :goto_8

    .line 250
    :catch_2
    move-exception v0

    .line 251
    invoke-interface {v5, v8, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    goto :goto_7

    .line 255
    :catch_3
    move-exception v0

    .line 256
    invoke-interface {v5, v6, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    :goto_7
    move-object v7, v12

    .line 260
    :goto_8
    const-string v15, "Invalid magic"

    .line 261
    .line 262
    const/16 v6, 0x8

    .line 263
    .line 264
    if-eqz v7, :cond_9

    .line 265
    .line 266
    :try_start_8
    invoke-static {v7, v14}, Lׅ/pl2;->r(Ljava/io/InputStream;I)[B

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-static {v13, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-eqz v0, :cond_8

    .line 275
    .line 276
    invoke-static {v7, v14}, Lׅ/pl2;->r(Ljava/io/InputStream;I)[B

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    iget-object v9, v2, Lׅ/zz;->В:Ljava/lang/String;

    .line 281
    .line 282
    invoke-static {v7, v0, v9}, Lׅ/ww0;->I(Ljava/io/FileInputStream;[BLjava/lang/String;)[Lׅ/ft;

    .line 283
    .line 284
    .line 285
    move-result-object v9
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/lang/IllegalStateException; {:try_start_8 .. :try_end_8} :catch_5
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 286
    :try_start_9
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_4

    .line 287
    .line 288
    .line 289
    goto :goto_d

    .line 290
    :catch_4
    move-exception v0

    .line 291
    invoke-interface {v5, v8, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    goto :goto_d

    .line 295
    :catchall_2
    move-exception v0

    .line 296
    move-object v1, v0

    .line 297
    goto :goto_e

    .line 298
    :catch_5
    move-exception v0

    .line 299
    goto :goto_9

    .line 300
    :catch_6
    move-exception v0

    .line 301
    goto :goto_b

    .line 302
    :cond_8
    :try_start_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 303
    .line 304
    invoke-direct {v0, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    throw v0
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_6
    .catch Ljava/lang/IllegalStateException; {:try_start_a .. :try_end_a} :catch_5
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 308
    :goto_9
    :try_start_b
    invoke-interface {v5, v6, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    .line 309
    .line 310
    .line 311
    :goto_a
    :try_start_c
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_7

    .line 312
    .line 313
    .line 314
    goto :goto_c

    .line 315
    :catch_7
    move-exception v0

    .line 316
    invoke-interface {v5, v8, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    goto :goto_c

    .line 320
    :goto_b
    :try_start_d
    invoke-interface {v5, v8, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 321
    .line 322
    .line 323
    goto :goto_a

    .line 324
    :goto_c
    move-object v9, v12

    .line 325
    :goto_d
    iput-object v9, v2, Lׅ/zz;->X:[Ljava/lang/Object;

    .line 326
    .line 327
    goto :goto_10

    .line 328
    :goto_e
    :try_start_e
    invoke-virtual {v7}, Ljava/io/InputStream;->close()V
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_8

    .line 329
    .line 330
    .line 331
    goto :goto_f

    .line 332
    :catch_8
    move-exception v0

    .line 333
    invoke-interface {v5, v8, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    :goto_f
    throw v1

    .line 337
    :cond_9
    :goto_10
    iget-object v0, v2, Lׅ/zz;->X:[Ljava/lang/Object;

    .line 338
    .line 339
    check-cast v0, [Lׅ/ft;

    .line 340
    .line 341
    if-eqz v0, :cond_10

    .line 342
    .line 343
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 344
    .line 345
    const/16 v9, 0x18

    .line 346
    .line 347
    if-ge v7, v9, :cond_a

    .line 348
    .line 349
    goto/16 :goto_19

    .line 350
    .line 351
    :cond_a
    const/16 v8, 0x1f

    .line 352
    .line 353
    if-lt v7, v8, :cond_b

    .line 354
    .line 355
    goto :goto_11

    .line 356
    :cond_b
    if-eq v7, v9, :cond_c

    .line 357
    .line 358
    const/16 v8, 0x19

    .line 359
    .line 360
    if-eq v7, v8, :cond_c

    .line 361
    .line 362
    goto :goto_19

    .line 363
    :cond_c
    :goto_11
    :try_start_f
    const-string v7, "dexopt/baseline.profm"

    .line 364
    .line 365
    invoke-virtual {v2, v3, v7}, Lׅ/zz;->В(Landroid/content/res/AssetManager;Ljava/lang/String;)Ljava/io/FileInputStream;

    .line 366
    .line 367
    .line 368
    move-result-object v3
    :try_end_f
    .catch Ljava/io/FileNotFoundException; {:try_start_f .. :try_end_f} :catch_b
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_a
    .catch Ljava/lang/IllegalStateException; {:try_start_f .. :try_end_f} :catch_9

    .line 369
    if-eqz v3, :cond_e

    .line 370
    .line 371
    :try_start_10
    sget-object v7, Lׅ/ww0;->Х:[B

    .line 372
    .line 373
    invoke-static {v3, v14}, Lׅ/pl2;->r(Ljava/io/InputStream;I)[B

    .line 374
    .line 375
    .line 376
    move-result-object v8

    .line 377
    invoke-static {v7, v8}, Ljava/util/Arrays;->equals([B[B)Z

    .line 378
    .line 379
    .line 380
    move-result v7

    .line 381
    if-eqz v7, :cond_d

    .line 382
    .line 383
    invoke-static {v3, v14}, Lׅ/pl2;->r(Ljava/io/InputStream;I)[B

    .line 384
    .line 385
    .line 386
    move-result-object v7

    .line 387
    invoke-static {v3, v7, v4, v0}, Lׅ/ww0;->E(Ljava/io/FileInputStream;[B[B[Lׅ/ft;)[Lׅ/ft;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    iput-object v0, v2, Lׅ/zz;->X:[Ljava/lang/Object;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    .line 392
    .line 393
    :try_start_11
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_11
    .catch Ljava/io/FileNotFoundException; {:try_start_11 .. :try_end_11} :catch_b
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_a
    .catch Ljava/lang/IllegalStateException; {:try_start_11 .. :try_end_11} :catch_9

    .line 394
    .line 395
    .line 396
    move-object v0, v2

    .line 397
    goto :goto_18

    .line 398
    :catch_9
    move-exception v0

    .line 399
    goto :goto_14

    .line 400
    :catch_a
    move-exception v0

    .line 401
    const/4 v3, 0x7

    .line 402
    goto :goto_15

    .line 403
    :catch_b
    move-exception v0

    .line 404
    goto :goto_16

    .line 405
    :catchall_3
    move-exception v0

    .line 406
    move-object v4, v0

    .line 407
    goto :goto_12

    .line 408
    :cond_d
    :try_start_12
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 409
    .line 410
    invoke-direct {v0, v15}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 411
    .line 412
    .line 413
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    .line 414
    :goto_12
    :try_start_13
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_4

    .line 415
    .line 416
    .line 417
    goto :goto_13

    .line 418
    :catchall_4
    move-exception v0

    .line 419
    :try_start_14
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 420
    .line 421
    .line 422
    :goto_13
    throw v4

    .line 423
    :cond_e
    if-eqz v3, :cond_f

    .line 424
    .line 425
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_14
    .catch Ljava/io/FileNotFoundException; {:try_start_14 .. :try_end_14} :catch_b
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_a
    .catch Ljava/lang/IllegalStateException; {:try_start_14 .. :try_end_14} :catch_9

    .line 426
    .line 427
    .line 428
    goto :goto_17

    .line 429
    :goto_14
    iput-object v12, v2, Lׅ/zz;->X:[Ljava/lang/Object;

    .line 430
    .line 431
    invoke-interface {v5, v6, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 432
    .line 433
    .line 434
    goto :goto_17

    .line 435
    :goto_15
    invoke-interface {v5, v3, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 436
    .line 437
    .line 438
    goto :goto_17

    .line 439
    :goto_16
    const/16 v3, 0x9

    .line 440
    .line 441
    invoke-interface {v5, v3, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 442
    .line 443
    .line 444
    :cond_f
    :goto_17
    move-object v0, v12

    .line 445
    :goto_18
    if-eqz v0, :cond_10

    .line 446
    .line 447
    move-object v2, v0

    .line 448
    :cond_10
    :goto_19
    iget-object v0, v2, Lׅ/zz;->A:Ljava/lang/Object;

    .line 449
    .line 450
    move-object v3, v0

    .line 451
    check-cast v3, Lׅ/z71;

    .line 452
    .line 453
    iget-object v0, v2, Lׅ/zz;->X:[Ljava/lang/Object;

    .line 454
    .line 455
    check-cast v0, [Lׅ/ft;

    .line 456
    .line 457
    iget-object v4, v2, Lׅ/zz;->х:Ljava/lang/Object;

    .line 458
    .line 459
    check-cast v4, [B

    .line 460
    .line 461
    const-string v5, "This device doesn\'t support aot. Did you call deviceSupportsAotProfile()?"

    .line 462
    .line 463
    if-eqz v0, :cond_14

    .line 464
    .line 465
    if-nez v4, :cond_11

    .line 466
    .line 467
    goto :goto_1f

    .line 468
    :cond_11
    iget-boolean v7, v2, Lׅ/zz;->B:Z

    .line 469
    .line 470
    if-eqz v7, :cond_13

    .line 471
    .line 472
    :try_start_15
    new-instance v7, Ljava/io/ByteArrayOutputStream;

    .line 473
    .line 474
    invoke-direct {v7}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_15
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_d
    .catch Ljava/lang/IllegalStateException; {:try_start_15 .. :try_end_15} :catch_c

    .line 475
    .line 476
    .line 477
    :try_start_16
    invoke-virtual {v7, v13}, Ljava/io/OutputStream;->write([B)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v7, v4}, Ljava/io/OutputStream;->write([B)V

    .line 481
    .line 482
    .line 483
    invoke-static {v7, v4, v0}, Lׅ/ww0;->R(Ljava/io/ByteArrayOutputStream;[B[Lׅ/ft;)Z

    .line 484
    .line 485
    .line 486
    move-result v0

    .line 487
    if-nez v0, :cond_12

    .line 488
    .line 489
    const/4 v0, 0x5

    .line 490
    invoke-interface {v3, v0, v12}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    iput-object v12, v2, Lׅ/zz;->X:[Ljava/lang/Object;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_5

    .line 494
    .line 495
    :try_start_17
    invoke-virtual {v7}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_17
    .catch Ljava/io/IOException; {:try_start_17 .. :try_end_17} :catch_d
    .catch Ljava/lang/IllegalStateException; {:try_start_17 .. :try_end_17} :catch_c

    .line 496
    .line 497
    .line 498
    goto :goto_1f

    .line 499
    :catch_c
    move-exception v0

    .line 500
    goto :goto_1c

    .line 501
    :catch_d
    move-exception v0

    .line 502
    const/4 v4, 0x7

    .line 503
    goto :goto_1d

    .line 504
    :catchall_5
    move-exception v0

    .line 505
    move-object v4, v0

    .line 506
    goto :goto_1a

    .line 507
    :cond_12
    :try_start_18
    invoke-virtual {v7}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    iput-object v0, v2, Lׅ/zz;->x:Ljava/lang/Object;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_5

    .line 512
    .line 513
    :try_start_19
    invoke-virtual {v7}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_19
    .catch Ljava/io/IOException; {:try_start_19 .. :try_end_19} :catch_d
    .catch Ljava/lang/IllegalStateException; {:try_start_19 .. :try_end_19} :catch_c

    .line 514
    .line 515
    .line 516
    goto :goto_1e

    .line 517
    :goto_1a
    :try_start_1a
    invoke-virtual {v7}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_6

    .line 518
    .line 519
    .line 520
    goto :goto_1b

    .line 521
    :catchall_6
    move-exception v0

    .line 522
    :try_start_1b
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 523
    .line 524
    .line 525
    :goto_1b
    throw v4
    :try_end_1b
    .catch Ljava/io/IOException; {:try_start_1b .. :try_end_1b} :catch_d
    .catch Ljava/lang/IllegalStateException; {:try_start_1b .. :try_end_1b} :catch_c

    .line 526
    :goto_1c
    invoke-interface {v3, v6, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 527
    .line 528
    .line 529
    goto :goto_1e

    .line 530
    :goto_1d
    invoke-interface {v3, v4, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 531
    .line 532
    .line 533
    :goto_1e
    iput-object v12, v2, Lׅ/zz;->X:[Ljava/lang/Object;

    .line 534
    .line 535
    goto :goto_1f

    .line 536
    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 537
    .line 538
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 539
    .line 540
    .line 541
    throw v0

    .line 542
    :cond_14
    :goto_1f
    iget-object v0, v2, Lׅ/zz;->x:Ljava/lang/Object;

    .line 543
    .line 544
    check-cast v0, [B

    .line 545
    .line 546
    if-nez v0, :cond_15

    .line 547
    .line 548
    const/4 v6, 0x0

    .line 549
    const/4 v7, 0x1

    .line 550
    goto/16 :goto_34

    .line 551
    .line 552
    :cond_15
    iget-boolean v3, v2, Lׅ/zz;->B:Z

    .line 553
    .line 554
    if-eqz v3, :cond_1b

    .line 555
    .line 556
    :try_start_1c
    new-instance v3, Ljava/io/ByteArrayInputStream;

    .line 557
    .line 558
    invoke-direct {v3, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V
    :try_end_1c
    .catch Ljava/io/FileNotFoundException; {:try_start_1c .. :try_end_1c} :catch_11
    .catch Ljava/io/IOException; {:try_start_1c .. :try_end_1c} :catch_10
    .catchall {:try_start_1c .. :try_end_1c} :catchall_7

    .line 559
    .line 560
    .line 561
    :try_start_1d
    new-instance v4, Ljava/io/FileOutputStream;

    .line 562
    .line 563
    iget-object v0, v2, Lׅ/zz;->Х:Ljava/lang/Object;

    .line 564
    .line 565
    check-cast v0, Ljava/io/File;

    .line 566
    .line 567
    invoke-direct {v4, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_12

    .line 568
    .line 569
    .line 570
    :try_start_1e
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 571
    .line 572
    .line 573
    move-result-object v5
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_10

    .line 574
    :try_start_1f
    invoke-virtual {v5}, Ljava/nio/channels/FileChannel;->tryLock()Ljava/nio/channels/FileLock;

    .line 575
    .line 576
    .line 577
    move-result-object v6
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_e

    .line 578
    if-eqz v6, :cond_17

    .line 579
    .line 580
    :try_start_20
    invoke-virtual {v6}, Ljava/nio/channels/FileLock;->isValid()Z

    .line 581
    .line 582
    .line 583
    move-result v0

    .line 584
    if-eqz v0, :cond_17

    .line 585
    .line 586
    const/16 v0, 0x200

    .line 587
    .line 588
    new-array v0, v0, [B

    .line 589
    .line 590
    :goto_20
    invoke-virtual {v3, v0}, Ljava/io/InputStream;->read([B)I

    .line 591
    .line 592
    .line 593
    move-result v7

    .line 594
    if-lez v7, :cond_16

    .line 595
    .line 596
    const/4 v8, 0x0

    .line 597
    invoke-virtual {v4, v0, v8, v7}, Ljava/io/OutputStream;->write([BII)V
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_c

    .line 598
    .line 599
    .line 600
    goto :goto_20

    .line 601
    :cond_16
    const/4 v7, 0x1

    .line 602
    :try_start_21
    invoke-virtual {v2, v7, v12}, Lׅ/zz;->А(ILjava/io/Serializable;)V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_b

    .line 603
    .line 604
    .line 605
    :try_start_22
    invoke-virtual {v6}, Ljava/nio/channels/FileLock;->close()V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_a

    .line 606
    .line 607
    .line 608
    :try_start_23
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_9

    .line 609
    .line 610
    .line 611
    :try_start_24
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_8

    .line 612
    .line 613
    .line 614
    :try_start_25
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_25
    .catch Ljava/io/FileNotFoundException; {:try_start_25 .. :try_end_25} :catch_f
    .catch Ljava/io/IOException; {:try_start_25 .. :try_end_25} :catch_e
    .catchall {:try_start_25 .. :try_end_25} :catchall_7

    .line 615
    .line 616
    .line 617
    iput-object v12, v2, Lׅ/zz;->x:Ljava/lang/Object;

    .line 618
    .line 619
    iput-object v12, v2, Lׅ/zz;->X:[Ljava/lang/Object;

    .line 620
    .line 621
    const/4 v6, 0x1

    .line 622
    goto/16 :goto_34

    .line 623
    .line 624
    :catchall_7
    move-exception v0

    .line 625
    goto/16 :goto_35

    .line 626
    .line 627
    :catch_e
    move-exception v0

    .line 628
    :goto_21
    const/4 v3, 0x7

    .line 629
    goto/16 :goto_30

    .line 630
    .line 631
    :catch_f
    move-exception v0

    .line 632
    :goto_22
    const/4 v3, 0x6

    .line 633
    goto/16 :goto_32

    .line 634
    .line 635
    :catchall_8
    move-exception v0

    .line 636
    :goto_23
    move-object v4, v0

    .line 637
    goto :goto_2e

    .line 638
    :catchall_9
    move-exception v0

    .line 639
    :goto_24
    move-object v5, v0

    .line 640
    goto :goto_2c

    .line 641
    :catchall_a
    move-exception v0

    .line 642
    :goto_25
    move-object v6, v0

    .line 643
    goto :goto_2a

    .line 644
    :catchall_b
    move-exception v0

    .line 645
    :goto_26
    move-object v8, v0

    .line 646
    goto :goto_28

    .line 647
    :cond_17
    const/4 v7, 0x1

    .line 648
    goto :goto_27

    .line 649
    :catchall_c
    move-exception v0

    .line 650
    const/4 v7, 0x1

    .line 651
    goto :goto_26

    .line 652
    :goto_27
    :try_start_26
    new-instance v0, Ljava/io/IOException;

    .line 653
    .line 654
    const-string v8, "Unable to acquire a lock on the underlying file channel."

    .line 655
    .line 656
    invoke-direct {v0, v8}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 657
    .line 658
    .line 659
    throw v0
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_b

    .line 660
    :goto_28
    if-eqz v6, :cond_18

    .line 661
    .line 662
    :try_start_27
    invoke-virtual {v6}, Ljava/nio/channels/FileLock;->close()V
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_d

    .line 663
    .line 664
    .line 665
    goto :goto_29

    .line 666
    :catchall_d
    move-exception v0

    .line 667
    :try_start_28
    invoke-virtual {v8, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 668
    .line 669
    .line 670
    :cond_18
    :goto_29
    throw v8
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_a

    .line 671
    :catchall_e
    move-exception v0

    .line 672
    const/4 v7, 0x1

    .line 673
    goto :goto_25

    .line 674
    :goto_2a
    if-eqz v5, :cond_19

    .line 675
    .line 676
    :try_start_29
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_f

    .line 677
    .line 678
    .line 679
    goto :goto_2b

    .line 680
    :catchall_f
    move-exception v0

    .line 681
    :try_start_2a
    invoke-virtual {v6, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 682
    .line 683
    .line 684
    :cond_19
    :goto_2b
    throw v6
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_9

    .line 685
    :catchall_10
    move-exception v0

    .line 686
    const/4 v7, 0x1

    .line 687
    goto :goto_24

    .line 688
    :goto_2c
    :try_start_2b
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_11

    .line 689
    .line 690
    .line 691
    goto :goto_2d

    .line 692
    :catchall_11
    move-exception v0

    .line 693
    :try_start_2c
    invoke-virtual {v5, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 694
    .line 695
    .line 696
    :goto_2d
    throw v5
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_8

    .line 697
    :catchall_12
    move-exception v0

    .line 698
    const/4 v7, 0x1

    .line 699
    goto :goto_23

    .line 700
    :goto_2e
    :try_start_2d
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_13

    .line 701
    .line 702
    .line 703
    goto :goto_2f

    .line 704
    :catchall_13
    move-exception v0

    .line 705
    :try_start_2e
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 706
    .line 707
    .line 708
    :goto_2f
    throw v4
    :try_end_2e
    .catch Ljava/io/FileNotFoundException; {:try_start_2e .. :try_end_2e} :catch_f
    .catch Ljava/io/IOException; {:try_start_2e .. :try_end_2e} :catch_e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_7

    .line 709
    :catch_10
    move-exception v0

    .line 710
    const/4 v7, 0x1

    .line 711
    goto :goto_21

    .line 712
    :catch_11
    move-exception v0

    .line 713
    const/4 v7, 0x1

    .line 714
    goto :goto_22

    .line 715
    :goto_30
    :try_start_2f
    invoke-virtual {v2, v3, v0}, Lׅ/zz;->А(ILjava/io/Serializable;)V
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_7

    .line 716
    .line 717
    .line 718
    :goto_31
    iput-object v12, v2, Lׅ/zz;->x:Ljava/lang/Object;

    .line 719
    .line 720
    iput-object v12, v2, Lׅ/zz;->X:[Ljava/lang/Object;

    .line 721
    .line 722
    goto :goto_33

    .line 723
    :goto_32
    :try_start_30
    invoke-virtual {v2, v3, v0}, Lׅ/zz;->А(ILjava/io/Serializable;)V
    :try_end_30
    .catchall {:try_start_30 .. :try_end_30} :catchall_7

    .line 724
    .line 725
    .line 726
    goto :goto_31

    .line 727
    :goto_33
    const/4 v6, 0x0

    .line 728
    :goto_34
    if-eqz v6, :cond_1a

    .line 729
    .line 730
    invoke-static {v10, v11}, Lׅ/tt0;->f(Landroid/content/pm/PackageInfo;Ljava/io/File;)V

    .line 731
    .line 732
    .line 733
    :cond_1a
    move v8, v6

    .line 734
    goto :goto_38

    .line 735
    :goto_35
    iput-object v12, v2, Lׅ/zz;->x:Ljava/lang/Object;

    .line 736
    .line 737
    iput-object v12, v2, Lׅ/zz;->X:[Ljava/lang/Object;

    .line 738
    .line 739
    throw v0

    .line 740
    :cond_1b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 741
    .line 742
    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 743
    .line 744
    .line 745
    throw v0

    .line 746
    :goto_36
    invoke-virtual {v2, v14, v12}, Lׅ/zz;->А(ILjava/io/Serializable;)V

    .line 747
    .line 748
    .line 749
    :goto_37
    const/4 v8, 0x0

    .line 750
    :goto_38
    if-eqz v8, :cond_1c

    .line 751
    .line 752
    if-eqz p3, :cond_1c

    .line 753
    .line 754
    const/4 v9, 0x1

    .line 755
    goto :goto_39

    .line 756
    :cond_1c
    const/4 v9, 0x0

    .line 757
    :goto_39
    invoke-static {v1, v9}, Lׅ/c81;->А(Landroid/content/Context;Z)V

    .line 758
    .line 759
    .line 760
    :goto_3a
    return-void

    .line 761
    :catch_12
    move-exception v0

    .line 762
    const/4 v3, 0x7

    .line 763
    invoke-interface {v5, v3, v0}, Lׅ/z71;->у(ILjava/lang/Object;)V

    .line 764
    .line 765
    .line 766
    const/4 v8, 0x0

    .line 767
    invoke-static {v1, v8}, Lׅ/c81;->А(Landroid/content/Context;Z)V

    .line 768
    .line 769
    .line 770
    return-void
.end method

.method public static k(IZ)I
    .locals 2

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne p1, v1, :cond_2

    .line 4
    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    if-eq p0, v1, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    const p0, 0x7f0d013b

    .line 12
    .line 13
    .line 14
    return p0

    .line 15
    :cond_1
    const p0, 0x7f0d0293

    .line 16
    .line 17
    .line 18
    return p0

    .line 19
    :cond_2
    if-nez p1, :cond_5

    .line 20
    .line 21
    if-eq p0, v0, :cond_4

    .line 22
    .line 23
    if-eq p0, v1, :cond_3

    .line 24
    .line 25
    const p0, 0x7f0d062d

    .line 26
    .line 27
    .line 28
    return p0

    .line 29
    :cond_3
    const p0, 0x7f0d062f

    .line 30
    .line 31
    .line 32
    return p0

    .line 33
    :cond_4
    const p0, 0x7f0d062e

    .line 34
    .line 35
    .line 36
    return p0

    .line 37
    :cond_5
    new-instance p0, Lׅ/zm;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw p0
.end method

.method public static o(Landroid/content/Context;)Ljava/io/File;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "/Android/data/_"

    .line 6
    .line 7
    const-string v1, "/"

    .line 8
    .line 9
    invoke-static {v0, p0, v1}, Lׅ/hw1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 14
    .line 15
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    return-object v0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    const-string v1, "AppCacheDirs"

    .line 44
    .line 45
    const-string v2, ""

    .line 46
    .line 47
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    new-instance v0, Ljava/io/File;

    .line 51
    .line 52
    const-string v1, "/sdcard/"

    .line 53
    .line 54
    invoke-static {v1, p0}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-object v0
.end method

.method public static p(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;
    .locals 5

    .line 1
    invoke-static {p0, p1, p2}, Lׅ/tt0;->р(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    new-instance v0, Ljava/lang/AssertionError;

    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "bad behavior id="

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v2, "0x"

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    const/4 v3, -0x1

    .line 23
    if-eq p2, v3, :cond_0

    .line 24
    .line 25
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2, p2}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-static {p2, v3}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    new-instance v4, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {p2, v2}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    const-string v2, "<failed> 0x"

    .line 64
    .line 65
    invoke-static {v2, p2}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    goto :goto_0

    .line 70
    :cond_1
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-static {p2, v2}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    const-string v2, "<null view> 0x"

    .line 79
    .line 80
    invoke-static {v2, p2}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    :goto_0
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string p2, " clazz="

    .line 88
    .line 89
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string p0, " view="

    .line 96
    .line 97
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-direct {v0, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :cond_2
    return-object v0
.end method

.method public static x(Landroid/content/Context;)Lׅ/h50;
    .locals 13

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lׅ/nr;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Lׅ/eb0;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "Package manager required to locate emoji font provider"

    .line 23
    .line 24
    invoke-static {v1, v2}, Lׅ/tt0;->Х(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Landroid/content/Intent;

    .line 28
    .line 29
    const-string v3, "androidx.content.action.LOAD_EMOJI_FONT"

    .line 30
    .line 31
    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->queryIntentContentProviders(Landroid/content/Intent;I)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    const/4 v5, 0x0

    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    check-cast v4, Landroid/content/pm/ResolveInfo;

    .line 55
    .line 56
    iget-object v4, v4, Landroid/content/pm/ResolveInfo;->providerInfo:Landroid/content/pm/ProviderInfo;

    .line 57
    .line 58
    if-eqz v4, :cond_1

    .line 59
    .line 60
    iget-object v6, v4, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 61
    .line 62
    if-eqz v6, :cond_1

    .line 63
    .line 64
    iget v6, v6, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 65
    .line 66
    const/4 v7, 0x1

    .line 67
    and-int/2addr v6, v7

    .line 68
    if-ne v6, v7, :cond_1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    move-object v4, v5

    .line 72
    :goto_1
    if-nez v4, :cond_3

    .line 73
    .line 74
    :goto_2
    move-object v6, v5

    .line 75
    goto :goto_4

    .line 76
    :cond_3
    :try_start_0
    iget-object v7, v4, Landroid/content/pm/ProviderInfo;->authority:Ljava/lang/String;

    .line 77
    .line 78
    iget-object v8, v4, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v0, v1, v8}, Lׅ/eb0;->X(Landroid/content/pm/PackageManager;Ljava/lang/String;)[Landroid/content/pm/Signature;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 87
    .line 88
    .line 89
    array-length v2, v0

    .line 90
    :goto_3
    if-ge v3, v2, :cond_4

    .line 91
    .line 92
    aget-object v4, v0, v3

    .line 93
    .line 94
    invoke-virtual {v4}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    add-int/lit8 v3, v3, 0x1

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_4
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    new-instance v6, Lׅ/e50;

    .line 109
    .line 110
    const-string v9, "emojicompat-emoji-font"

    .line 111
    .line 112
    const/4 v11, 0x0

    .line 113
    const/4 v12, 0x0

    .line 114
    invoke-direct/range {v6 .. v12}, Lׅ/e50;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    .line 116
    .line 117
    goto :goto_4

    .line 118
    :catch_0
    move-exception v0

    .line 119
    const-string v1, "emoji2.text.DefaultEmojiConfig"

    .line 120
    .line 121
    invoke-static {v1, v0}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :goto_4
    if-nez v6, :cond_5

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_5
    new-instance v5, Lׅ/h50;

    .line 129
    .line 130
    new-instance v0, Lׅ/g50;

    .line 131
    .line 132
    invoke-direct {v0, p0, v6}, Lׅ/g50;-><init>(Landroid/content/Context;Lׅ/e50;)V

    .line 133
    .line 134
    .line 135
    invoke-direct {v5, v0}, Lׅ/fy;-><init>(Lׅ/jy;)V

    .line 136
    .line 137
    .line 138
    :goto_5
    return-object v5
.end method

.method public static y(Ljava/io/File;)V
    .locals 4

    .line 1
    const-string v0, "failed to create="

    .line 2
    .line 3
    const-string v1, "AppCacheDirs"

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    new-instance v2, Ljava/io/File;

    .line 18
    .line 19
    const-string v3, ".nomedia"

    .line 20
    .line 21
    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 25
    .line 26
    .line 27
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 28
    if-nez v3, :cond_0

    .line 29
    .line 30
    :try_start_1
    invoke-virtual {v2}, Ljava/io/File;->createNewFile()Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    :try_start_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catch_1
    move-exception v2

    .line 51
    new-instance v3, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {v1, p0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 64
    .line 65
    .line 66
    :cond_0
    :goto_0
    return-void
.end method

.method public static final А()Z
    .locals 2

    .line 1
    invoke-static {}, Lׅ/tt0;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 8
    .line 9
    const-string v1, "ellis"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public static final В(C)I
    .locals 3

    .line 1
    const/16 v0, 0x30

    .line 2
    .line 3
    if-gt v0, p0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x3a

    .line 6
    .line 7
    if-ge p0, v1, :cond_0

    .line 8
    .line 9
    sub-int/2addr p0, v0

    .line 10
    return p0

    .line 11
    :cond_0
    const/16 v0, 0x61

    .line 12
    .line 13
    if-gt v0, p0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0x67

    .line 16
    .line 17
    if-ge p0, v0, :cond_1

    .line 18
    .line 19
    add-int/lit8 p0, p0, -0x57

    .line 20
    .line 21
    return p0

    .line 22
    :cond_1
    const/16 v0, 0x41

    .line 23
    .line 24
    if-gt v0, p0, :cond_2

    .line 25
    .line 26
    const/16 v0, 0x47

    .line 27
    .line 28
    if-ge p0, v0, :cond_2

    .line 29
    .line 30
    add-int/lit8 p0, p0, -0x37

    .line 31
    .line 32
    return p0

    .line 33
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v2, "Unexpected hex digit: "

    .line 38
    .line 39
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0
.end method

.method public static К(Landroid/content/Context;Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 9

    .line 1
    new-instance v0, Landroid/content/ContentValues;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const v1, 0x7f0f0088

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v7, "1=0.99273175;2=0.6207867;3=0.8282098;4=0.44543958;5=0.3755351;6=0.7394479;7=0.8401153;8=1.0;"

    .line 18
    .line 19
    const-string v8, "1=0.02965866;2=0.109779954;3=1.0;4=0.03626263;5=0.47;6=0.43655583;7=0.98939615;8=1.0;"

    .line 20
    .line 21
    const-string v1, "1=0.0;2=0.6970213;3=0.81444156;4=0.0;5=0.50;6=0.0;7=0.89834315;8=1.0;"

    .line 22
    .line 23
    const-string v2, "1=0.51898223;2=0.7093144;3=0.0;4=0.94572;5=0.44;6=0.5255431;7=0.2586396;8=1.0;"

    .line 24
    .line 25
    const-string v3, "1=0.0;2=1.0;3=1.0;4=0.0;5=0.32;6=0.62293524;7=0.5294075;8=1.0;"

    .line 26
    .line 27
    const-string v4, "1=0.7267943;2=0.905343;3=0.27195704;4=0.54128265;5=0.37;6=0.5830082;7=0.36289334;8=1.0;"

    .line 28
    .line 29
    const-string v5, "1=0.6020329;2=0.801616;3=0.3168983;4=0.25056827;5=0.3750593;6=0.34842435;7=0.44140986;8=1.0;"

    .line 30
    .line 31
    const-string v6, "1=0.24476308;2=0.7045222;3=0.5030038;4=0.12124112;5=0.45;6=0.42505726;7=0.41231552;8=1.0;"

    .line 32
    .line 33
    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    array-length v2, p0

    .line 38
    const/16 v3, 0x8

    .line 39
    .line 40
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v3, 0x0

    .line 45
    :goto_0
    if-ge v3, v2, :cond_0

    .line 46
    .line 47
    rsub-int v4, v3, 0x3e8

    .line 48
    .line 49
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const-string v5, "_id"

    .line 54
    .line 55
    invoke-virtual {v0, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 56
    .line 57
    .line 58
    aget-object v4, p0, v3

    .line 59
    .line 60
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    const-string v5, "name"

    .line 65
    .line 66
    invoke-virtual {v0, v5, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string v4, "_data"

    .line 70
    .line 71
    aget-object v5, v1, v3

    .line 72
    .line 73
    invoke-virtual {v0, v4, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const/4 v4, 0x0

    .line 77
    const/4 v5, 0x5

    .line 78
    const-string v6, "reverb_presets"

    .line 79
    .line 80
    invoke-virtual {p1, v6, v4, v0, v5}, Landroid/database/sqlite/SQLiteDatabase;->insertWithOnConflict(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;I)J

    .line 81
    .line 82
    .line 83
    add-int/lit8 v3, v3, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    return-void
.end method

.method public static Н(Landroid/content/Context;)[Ljava/io/File;
    .locals 6

    .line 1
    instance-of v0, p0, Landroid/app/Application;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move-object v0, p0

    .line 11
    :goto_0
    const-string v1, "RestLibrary"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lׅ/bf1;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-static {p0}, Lׅ/tt0;->С(Landroid/content/Context;)Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v1, Ljava/io/File;

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/bf1;->getAlbums()Lׅ/hd1;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const-string v2, "album_art"

    .line 35
    .line 36
    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v2, Ljava/io/File;

    .line 40
    .line 41
    invoke-virtual {v0}, Lׅ/bf1;->getArtists()Lׅ/od1;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    const-string v3, "artist_art"

    .line 49
    .line 50
    invoke-direct {v2, p0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v3, Ljava/io/File;

    .line 54
    .line 55
    invoke-virtual {v0}, Lׅ/bf1;->getComposers()Lׅ/wd1;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    const-string v4, "composer_art"

    .line 63
    .line 64
    invoke-direct {v3, p0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance v4, Ljava/io/File;

    .line 68
    .line 69
    invoke-virtual {v0}, Lׅ/bf1;->getPlaylists()Lׅ/gh1;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    const-string v5, "playlist_art"

    .line 77
    .line 78
    invoke-direct {v4, p0, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    new-instance v5, Ljava/io/File;

    .line 82
    .line 83
    invoke-virtual {v0}, Lׅ/bf1;->getGenres()Lׅ/ue1;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    const-string v0, "genre_art"

    .line 91
    .line 92
    invoke-direct {v5, p0, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    const/4 p0, 0x5

    .line 96
    new-array p0, p0, [Ljava/io/File;

    .line 97
    .line 98
    const/4 v0, 0x0

    .line 99
    aput-object v1, p0, v0

    .line 100
    .line 101
    const/4 v0, 0x1

    .line 102
    aput-object v2, p0, v0

    .line 103
    .line 104
    const/4 v0, 0x2

    .line 105
    aput-object v3, p0, v0

    .line 106
    .line 107
    const/4 v0, 0x3

    .line 108
    aput-object v4, p0, v0

    .line 109
    .line 110
    const/4 v0, 0x4

    .line 111
    aput-object v5, p0, v0

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 115
    .line 116
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 117
    .line 118
    .line 119
    throw p0
.end method

.method public static О(Landroid/view/View;I)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {v0, p1}, Lׅ/vp0;->Q(Landroid/content/Context;I)Landroid/util/TypedValue;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget p0, v1, Landroid/util/TypedValue;->data:I

    .line 20
    .line 21
    return p0

    .line 22
    :cond_0
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/4 v0, 0x2

    .line 33
    new-array v0, v0, [Ljava/lang/Object;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    aput-object p0, v0, v2

    .line 37
    .line 38
    const/4 p0, 0x1

    .line 39
    aput-object p1, v0, p0

    .line 40
    .line 41
    const-string p0, "%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant)."

    .line 42
    .line 43
    invoke-static {p0, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v1
.end method

.method public static Р()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lׅ/a20;->O:Lׅ/mt1;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const-string v0, "artist"

    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    if-nez v0, :cond_1

    .line 12
    .line 13
    const-string v0, "artist_sort"

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_1
    new-instance v0, Lׅ/zm;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public static С(Landroid/content/Context;)Ljava/io/File;
    .locals 1

    .line 1
    sget-object v0, Lׅ/vp0;->В:Ljava/io/File;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    invoke-static {p0, v0}, Lׅ/tt0;->о(Landroid/content/Context;Z)Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sput-object p0, Lׅ/vp0;->В:Ljava/io/File;

    .line 12
    .line 13
    return-object p0
.end method

.method public static Х(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 5
    .line 6
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public static о(Landroid/content/Context;Z)Ljava/io/File;
    .locals 2

    .line 1
    sget-boolean v0, Lׅ/fi1;->В:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    :try_start_0
    sget-object p1, Lׅ/p20;->z1:Lׅ/gh;

    .line 8
    .line 9
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lׅ/tt0;->o(Landroid/content/Context;)Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/io/File;->canWrite()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    return-object p1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    invoke-virtual {p0, p1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 28
    .line 29
    .line 30
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    return-object p1

    .line 34
    :goto_0
    const-string v0, "AppCacheDirs"

    .line 35
    .line 36
    const-string v1, ""

    .line 37
    .line 38
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    :cond_1
    new-instance p1, Ljava/io/File;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const-string v0, "/sdcard/Android/data/"

    .line 48
    .line 49
    invoke-static {v0, p0}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-direct {p1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-object p1

    .line 57
    :cond_2
    invoke-static {p0}, Lׅ/tt0;->o(Landroid/content/Context;)Ljava/io/File;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public static р(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/ig;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lׅ/ig;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lׅ/ig;->o0(Ljava/lang/Class;)Lׅ/jg;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const/4 p0, -0x1

    .line 16
    if-ne p2, p0, :cond_1

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_1
    invoke-virtual {p1, p2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lׅ/jg;

    .line 25
    .line 26
    return-object p0
.end method

.method public static final с(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lׅ/qa0;->B:Lׅ/qa0;

    .line 2
    .line 3
    invoke-interface {p0, v0}, Lkotlin/coroutines/CoroutineContext;->get(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lׅ/v4;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lׅ/v4;->х(Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-static {p0, p1}, Lׅ/vp0;->u(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :goto_0
    if-ne p1, v0, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 25
    .line 26
    const-string v2, "Exception while trying to handle coroutine exception"

    .line 27
    .line 28
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    invoke-static {v1, p1}, Lkotlin/LazyKt;->В(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    move-object p1, v1

    .line 35
    :goto_1
    invoke-static {p0, p1}, Lׅ/vp0;->u(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static у(Ljava/lang/Class;)Lׅ/s72;
    .locals 4

    .line 1
    const-string v0, "Cannot create an instance of "

    .line 2
    .line 3
    const-string v1, "modelClass"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :try_start_0
    invoke-virtual {p0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 10
    .line 11
    .line 12
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2

    .line 13
    invoke-virtual {v2}, Ljava/lang/reflect/Constructor;->getModifiers()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-static {v3}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    :try_start_1
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    check-cast v1, Lׅ/s72;
    :try_end_1
    .catch Ljava/lang/InstantiationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0

    .line 31
    .line 32
    return-object v1

    .line 33
    :catch_0
    move-exception v1

    .line 34
    goto :goto_0

    .line 35
    :catch_1
    move-exception v1

    .line 36
    goto :goto_1

    .line 37
    :goto_0
    new-instance v2, Ljava/lang/RuntimeException;

    .line 38
    .line 39
    new-instance v3, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-direct {v2, p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    throw v2

    .line 55
    :goto_1
    new-instance v2, Ljava/lang/RuntimeException;

    .line 56
    .line 57
    new-instance v3, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-direct {v2, p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    throw v2

    .line 73
    :cond_0
    new-instance v1, Ljava/lang/RuntimeException;

    .line 74
    .line 75
    new-instance v2, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw v1

    .line 91
    :catch_2
    move-exception v1

    .line 92
    new-instance v2, Ljava/lang/RuntimeException;

    .line 93
    .line 94
    new-instance v3, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-direct {v2, p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    throw v2
.end method

.method public static declared-synchronized х(IZ)V
    .locals 1

    .line 1
    const-class v0, Lׅ/tt0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    :try_start_0
    sget p1, Lׅ/tt0;->B:I

    .line 7
    .line 8
    and-int/lit16 p0, p0, 0xfff

    .line 9
    .line 10
    or-int/2addr p0, p1

    .line 11
    sput p0, Lׅ/tt0;->B:I

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    sget p1, Lׅ/tt0;->B:I

    .line 17
    .line 18
    and-int/lit16 p0, p0, 0xfff

    .line 19
    .line 20
    not-int p0, p0

    .line 21
    and-int/2addr p0, p1

    .line 22
    sput p0, Lׅ/tt0;->B:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    :goto_0
    monitor-exit v0

    .line 25
    return-void

    .line 26
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p0
.end method


# virtual methods
.method public abstract g()V
.end method
