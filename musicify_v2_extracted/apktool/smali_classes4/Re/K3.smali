.class public final LRe/K3;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final o:LUf/l0;


# instance fields
.field public final a:LUf/m0;

.field public final b:LUf/m0;

.field public final c:LUf/w0;

.field public final d:[C

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:Ljava/lang/String;

.field public final k:Ljava/lang/String;

.field public final l:Ljava/lang/String;

.field public final m:Z

.field public final n:Z


# direct methods
.method static constructor <clinit>()V
    .locals 25

    .line 1
    const-string v8, "AuthorizePurpose3"

    .line 2
    .line 3
    const-string v9, "AuthorizePurpose4"

    .line 4
    .line 5
    const-string v0, "Purpose7"

    .line 6
    .line 7
    const-string v1, "CmpSdkID"

    .line 8
    .line 9
    const-string v2, "PublisherCC"

    .line 10
    .line 11
    const-string v3, "PublisherRestrictions1"

    .line 12
    .line 13
    const-string v4, "PublisherRestrictions3"

    .line 14
    .line 15
    const-string v5, "PublisherRestrictions4"

    .line 16
    .line 17
    const-string v6, "PublisherRestrictions7"

    .line 18
    .line 19
    const-string v7, "AuthorizePurpose1"

    .line 20
    .line 21
    const-string v10, "AuthorizePurpose7"

    .line 22
    .line 23
    const-string v11, "PurposeDiagnostics"

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v24

    .line 29
    const-string v22, "Purpose3"

    .line 30
    .line 31
    const-string v23, "Purpose4"

    .line 32
    .line 33
    const-string v12, "Version"

    .line 34
    .line 35
    const-string v13, "GoogleConsent"

    .line 36
    .line 37
    const-string v14, "VendorConsent"

    .line 38
    .line 39
    const-string v15, "VendorLegitimateInterest"

    .line 40
    .line 41
    const-string v16, "gdprApplies"

    .line 42
    .line 43
    const-string v17, "EnableAdvertiserConsentMode"

    .line 44
    .line 45
    const-string v18, "PolicyVersion"

    .line 46
    .line 47
    const-string v19, "PurposeConsents"

    .line 48
    .line 49
    const-string v20, "PurposeOneTreatment"

    .line 50
    .line 51
    const-string v21, "Purpose1"

    .line 52
    .line 53
    invoke-static/range {v12 .. v24}, LUf/E;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)LUf/l0;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    sput-object v0, LRe/K3;->o:LUf/l0;

    .line 58
    .line 59
    return-void
.end method

.method public constructor <init>(Landroid/content/SharedPreferences;)V
    .locals 11

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/P2;->zza:Lcom/google/android/gms/internal/measurement/P2;

    .line 2
    .line 3
    sget-object v1, LRe/M3;->zza:LRe/M3;

    .line 4
    .line 5
    invoke-static {v0, v1}, LEi/k0;->m(Lcom/google/android/gms/internal/measurement/P2;LRe/M3;)Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v2, Lcom/google/android/gms/internal/measurement/P2;->zzb:Lcom/google/android/gms/internal/measurement/P2;

    .line 10
    .line 11
    sget-object v3, LRe/M3;->zzb:LRe/M3;

    .line 12
    .line 13
    invoke-static {v2, v3}, LEi/k0;->m(Lcom/google/android/gms/internal/measurement/P2;LRe/M3;)Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    sget-object v4, Lcom/google/android/gms/internal/measurement/P2;->zzc:Lcom/google/android/gms/internal/measurement/P2;

    .line 18
    .line 19
    invoke-static {v4, v1}, LEi/k0;->m(Lcom/google/android/gms/internal/measurement/P2;LRe/M3;)Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    sget-object v5, Lcom/google/android/gms/internal/measurement/P2;->zzd:Lcom/google/android/gms/internal/measurement/P2;

    .line 24
    .line 25
    invoke-static {v5, v1}, LEi/k0;->m(Lcom/google/android/gms/internal/measurement/P2;LRe/M3;)Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sget-object v5, Lcom/google/android/gms/internal/measurement/P2;->zze:Lcom/google/android/gms/internal/measurement/P2;

    .line 30
    .line 31
    invoke-static {v5, v3}, LEi/k0;->m(Lcom/google/android/gms/internal/measurement/P2;LRe/M3;)Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    sget-object v6, Lcom/google/android/gms/internal/measurement/P2;->zzf:Lcom/google/android/gms/internal/measurement/P2;

    .line 36
    .line 37
    invoke-static {v6, v3}, LEi/k0;->m(Lcom/google/android/gms/internal/measurement/P2;LRe/M3;)Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    sget-object v7, Lcom/google/android/gms/internal/measurement/P2;->zzg:Lcom/google/android/gms/internal/measurement/P2;

    .line 42
    .line 43
    invoke-static {v7, v3}, LEi/k0;->m(Lcom/google/android/gms/internal/measurement/P2;LRe/M3;)Ljava/util/AbstractMap$SimpleImmutableEntry;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const/4 v7, 0x7

    .line 48
    new-array v7, v7, [Ljava/util/Map$Entry;

    .line 49
    .line 50
    const/4 v8, 0x0

    .line 51
    aput-object v0, v7, v8

    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    aput-object v2, v7, v0

    .line 55
    .line 56
    const/4 v2, 0x2

    .line 57
    aput-object v4, v7, v2

    .line 58
    .line 59
    const/4 v4, 0x3

    .line 60
    aput-object v1, v7, v4

    .line 61
    .line 62
    const/4 v1, 0x4

    .line 63
    aput-object v5, v7, v1

    .line 64
    .line 65
    const/4 v4, 0x5

    .line 66
    aput-object v6, v7, v4

    .line 67
    .line 68
    const/4 v5, 0x6

    .line 69
    aput-object v3, v7, v5

    .line 70
    .line 71
    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    check-cast v3, Ljava/util/Collection;

    .line 76
    .line 77
    instance-of v5, v3, Ljava/util/Collection;

    .line 78
    .line 79
    if-eqz v5, :cond_0

    .line 80
    .line 81
    move-object v1, v3

    .line 82
    check-cast v1, Ljava/util/Collection;

    .line 83
    .line 84
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    :cond_0
    new-instance v5, LUf/G$a;

    .line 89
    .line 90
    invoke-direct {v5, v1}, LUf/G$a;-><init>(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v5, v3}, LUf/G$a;->e(Ljava/lang/Iterable;)LUf/G$a;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5, v0}, LUf/G$a;->a(Z)LUf/m0;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    sget v3, LUf/L;->c:I

    .line 101
    .line 102
    new-instance v3, LUf/w0;

    .line 103
    .line 104
    const-string v5, "CH"

    .line 105
    .line 106
    invoke-direct {v3, v5}, LUf/w0;-><init>(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 110
    .line 111
    .line 112
    new-array v4, v4, [C

    .line 113
    .line 114
    iput-object v4, p0, LRe/K3;->d:[C

    .line 115
    .line 116
    iput-object v1, p0, LRe/K3;->a:LUf/m0;

    .line 117
    .line 118
    iput-object v3, p0, LRe/K3;->c:LUf/w0;

    .line 119
    .line 120
    const-string v3, "IABTCF_CmpSdkID"

    .line 121
    .line 122
    invoke-static {p1, v3}, LRe/K3;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)I

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    iput v3, p0, LRe/K3;->e:I

    .line 127
    .line 128
    const-string v3, "IABTCF_PolicyVersion"

    .line 129
    .line 130
    invoke-static {p1, v3}, LRe/K3;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    iput v3, p0, LRe/K3;->h:I

    .line 135
    .line 136
    const-string v3, "IABTCF_gdprApplies"

    .line 137
    .line 138
    invoke-static {p1, v3}, LRe/K3;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    iput v3, p0, LRe/K3;->g:I

    .line 143
    .line 144
    const-string v3, "IABTCF_PurposeOneTreatment"

    .line 145
    .line 146
    invoke-static {p1, v3}, LRe/K3;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)I

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    iput v3, p0, LRe/K3;->i:I

    .line 151
    .line 152
    const-string v3, "IABTCF_EnableAdvertiserConsentMode"

    .line 153
    .line 154
    invoke-static {p1, v3}, LRe/K3;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    iput v3, p0, LRe/K3;->f:I

    .line 159
    .line 160
    const-string v3, "IABTCF_PublisherCC"

    .line 161
    .line 162
    invoke-static {p1, v3}, LRe/K3;->d(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    iput-object v3, p0, LRe/K3;->j:Ljava/lang/String;

    .line 167
    .line 168
    invoke-static {}, LUf/G;->a()LUf/G$a;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    invoke-virtual {v1}, LUf/G;->h()LUf/L;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v1}, LUf/C;->r()LUf/z0;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 181
    .line 182
    .line 183
    move-result v4

    .line 184
    const/16 v5, 0x2f2

    .line 185
    .line 186
    const/16 v6, 0x2f3

    .line 187
    .line 188
    if-eqz v4, :cond_8

    .line 189
    .line 190
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    check-cast v4, Lcom/google/android/gms/internal/measurement/P2;

    .line 195
    .line 196
    invoke-virtual {v4}, Lcom/google/android/gms/internal/measurement/P2;->a()I

    .line 197
    .line 198
    .line 199
    move-result v7

    .line 200
    new-instance v9, Ljava/lang/StringBuilder;

    .line 201
    .line 202
    const-string v10, "IABTCF_PublisherRestrictions"

    .line 203
    .line 204
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v7

    .line 214
    invoke-static {p1, v7}, LRe/K3;->d(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 219
    .line 220
    .line 221
    move-result v9

    .line 222
    if-nez v9, :cond_7

    .line 223
    .line 224
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 225
    .line 226
    .line 227
    move-result v9

    .line 228
    if-ge v9, v6, :cond_1

    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_1
    invoke-virtual {v7, v5}, Ljava/lang/String;->charAt(I)C

    .line 232
    .line 233
    .line 234
    move-result v5

    .line 235
    const/16 v6, 0xa

    .line 236
    .line 237
    invoke-static {v5, v6}, Ljava/lang/Character;->digit(CI)I

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    if-ltz v5, :cond_6

    .line 242
    .line 243
    invoke-static {}, Lcom/google/android/gms/internal/measurement/O2;->values()[Lcom/google/android/gms/internal/measurement/O2;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    array-length v6, v6

    .line 248
    if-le v5, v6, :cond_2

    .line 249
    .line 250
    goto :goto_1

    .line 251
    :cond_2
    if-eqz v5, :cond_5

    .line 252
    .line 253
    if-eq v5, v0, :cond_4

    .line 254
    .line 255
    if-eq v5, v2, :cond_3

    .line 256
    .line 257
    sget-object v5, Lcom/google/android/gms/internal/measurement/O2;->zzd:Lcom/google/android/gms/internal/measurement/O2;

    .line 258
    .line 259
    goto :goto_3

    .line 260
    :cond_3
    sget-object v5, Lcom/google/android/gms/internal/measurement/O2;->zzc:Lcom/google/android/gms/internal/measurement/O2;

    .line 261
    .line 262
    goto :goto_3

    .line 263
    :cond_4
    sget-object v5, Lcom/google/android/gms/internal/measurement/O2;->zzb:Lcom/google/android/gms/internal/measurement/O2;

    .line 264
    .line 265
    goto :goto_3

    .line 266
    :cond_5
    sget-object v5, Lcom/google/android/gms/internal/measurement/O2;->zza:Lcom/google/android/gms/internal/measurement/O2;

    .line 267
    .line 268
    goto :goto_3

    .line 269
    :cond_6
    :goto_1
    sget-object v5, Lcom/google/android/gms/internal/measurement/O2;->zza:Lcom/google/android/gms/internal/measurement/O2;

    .line 270
    .line 271
    goto :goto_3

    .line 272
    :cond_7
    :goto_2
    sget-object v5, Lcom/google/android/gms/internal/measurement/O2;->zzd:Lcom/google/android/gms/internal/measurement/O2;

    .line 273
    .line 274
    :goto_3
    invoke-virtual {v3, v4, v5}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 275
    .line 276
    .line 277
    goto :goto_0

    .line 278
    :cond_8
    invoke-virtual {v3, v0}, LUf/G$a;->a(Z)LUf/m0;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    iput-object v1, p0, LRe/K3;->b:LUf/m0;

    .line 283
    .line 284
    const-string v1, "IABTCF_PurposeConsents"

    .line 285
    .line 286
    invoke-static {p1, v1}, LRe/K3;->d(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    iput-object v1, p0, LRe/K3;->k:Ljava/lang/String;

    .line 291
    .line 292
    const-string v1, "IABTCF_VendorConsents"

    .line 293
    .line 294
    invoke-static {p1, v1}, LRe/K3;->d(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    const/16 v3, 0x31

    .line 303
    .line 304
    if-nez v2, :cond_a

    .line 305
    .line 306
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    if-lt v2, v6, :cond_a

    .line 311
    .line 312
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    if-ne v1, v3, :cond_9

    .line 317
    .line 318
    move v1, v0

    .line 319
    goto :goto_4

    .line 320
    :cond_9
    move v1, v8

    .line 321
    :goto_4
    iput-boolean v1, p0, LRe/K3;->m:Z

    .line 322
    .line 323
    goto :goto_5

    .line 324
    :cond_a
    iput-boolean v8, p0, LRe/K3;->m:Z

    .line 325
    .line 326
    :goto_5
    const-string v1, "IABTCF_PurposeLegitimateInterests"

    .line 327
    .line 328
    invoke-static {p1, v1}, LRe/K3;->d(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    iput-object v1, p0, LRe/K3;->l:Ljava/lang/String;

    .line 333
    .line 334
    const-string v1, "IABTCF_VendorLegitimateInterests"

    .line 335
    .line 336
    invoke-static {p1, v1}, LRe/K3;->d(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object p1

    .line 340
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    if-nez v1, :cond_c

    .line 345
    .line 346
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 347
    .line 348
    .line 349
    move-result v1

    .line 350
    if-lt v1, v6, :cond_c

    .line 351
    .line 352
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 353
    .line 354
    .line 355
    move-result p1

    .line 356
    if-ne p1, v3, :cond_b

    .line 357
    .line 358
    move p1, v0

    .line 359
    goto :goto_6

    .line 360
    :cond_b
    move p1, v8

    .line 361
    :goto_6
    iput-boolean p1, p0, LRe/K3;->n:Z

    .line 362
    .line 363
    goto :goto_7

    .line 364
    :cond_c
    iput-boolean v8, p0, LRe/K3;->n:Z

    .line 365
    .line 366
    :goto_7
    iget-object p1, p0, LRe/K3;->d:[C

    .line 367
    .line 368
    const/16 v1, 0x32

    .line 369
    .line 370
    aput-char v1, p1, v8

    .line 371
    .line 372
    move p1, v0

    .line 373
    :goto_8
    iget-object v1, p0, LRe/K3;->d:[C

    .line 374
    .line 375
    array-length v2, v1

    .line 376
    if-le p1, v2, :cond_d

    .line 377
    .line 378
    const/16 v2, 0x30

    .line 379
    .line 380
    aput-char v2, v1, p1

    .line 381
    .line 382
    add-int/2addr p1, v0

    .line 383
    goto :goto_8

    .line 384
    :cond_d
    return-void
.end method

.method public static a(Landroid/content/SharedPreferences;Ljava/lang/String;)I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    :try_start_0
    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 3
    .line 4
    .line 5
    move-result p0
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return p0

    .line 7
    :catch_0
    return v0
.end method

.method public static b(Lcom/google/android/gms/internal/measurement/P2;)I
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/P2;->zza:Lcom/google/android/gms/internal/measurement/P2;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    sget-object v0, Lcom/google/android/gms/internal/measurement/P2;->zzc:Lcom/google/android/gms/internal/measurement/P2;

    .line 8
    .line 9
    if-ne p0, v0, :cond_1

    .line 10
    .line 11
    const/4 p0, 0x2

    .line 12
    return p0

    .line 13
    :cond_1
    sget-object v0, Lcom/google/android/gms/internal/measurement/P2;->zzd:Lcom/google/android/gms/internal/measurement/P2;

    .line 14
    .line 15
    if-ne p0, v0, :cond_2

    .line 16
    .line 17
    const/4 p0, 0x3

    .line 18
    return p0

    .line 19
    :cond_2
    sget-object v0, Lcom/google/android/gms/internal/measurement/P2;->zze:Lcom/google/android/gms/internal/measurement/P2;

    .line 20
    .line 21
    if-ne p0, v0, :cond_3

    .line 22
    .line 23
    const/4 p0, 0x4

    .line 24
    return p0

    .line 25
    :cond_3
    const/4 p0, -0x1

    .line 26
    return p0
.end method

.method public static d(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    :try_start_0
    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p0

    .line 8
    :catch_0
    return-object v0
.end method


# virtual methods
.method public final c(Lcom/google/android/gms/internal/measurement/P2;)Lcom/google/android/gms/internal/measurement/O2;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/O2;->zzd:Lcom/google/android/gms/internal/measurement/O2;

    .line 2
    .line 3
    iget-object p0, p0, LRe/K3;->b:LUf/m0;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    :cond_0
    check-cast v0, Lcom/google/android/gms/internal/measurement/O2;

    .line 13
    .line 14
    return-object v0
.end method

.method public final e(Lcom/google/android/gms/internal/measurement/P2;)Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, LRe/K3;->k:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const-string v2, "0"

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/P2;->a()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-lt v1, v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/P2;->a()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    add-int/lit8 v1, v1, -0x1

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v0, v2

    .line 37
    :goto_0
    iget-object p0, p0, LRe/K3;->l:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/P2;->a()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-lt v1, v3, :cond_1

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/P2;->a()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    add-int/lit8 p1, p1, -0x1

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    invoke-static {p0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    :cond_1
    invoke-static {v0, v2}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method public final f(Lcom/google/android/gms/internal/measurement/P2;)Z
    .locals 6

    .line 1
    invoke-static {p1}, LRe/K3;->b(Lcom/google/android/gms/internal/measurement/P2;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, LRe/K3;->m:Z

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/16 v3, 0x32

    .line 9
    .line 10
    iget-object v4, p0, LRe/K3;->d:[C

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    aget-char p0, v4, v0

    .line 17
    .line 18
    if-eq p0, v3, :cond_0

    .line 19
    .line 20
    const/16 p0, 0x34

    .line 21
    .line 22
    aput-char p0, v4, v0

    .line 23
    .line 24
    :cond_0
    return v2

    .line 25
    :cond_1
    iget-object p0, p0, LRe/K3;->k:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/P2;->a()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-ge v1, v5, :cond_3

    .line 36
    .line 37
    if-lez v0, :cond_2

    .line 38
    .line 39
    aget-char p0, v4, v0

    .line 40
    .line 41
    if-eq p0, v3, :cond_2

    .line 42
    .line 43
    const/16 p0, 0x30

    .line 44
    .line 45
    aput-char p0, v4, v0

    .line 46
    .line 47
    :cond_2
    return v2

    .line 48
    :cond_3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/P2;->a()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    const/4 v1, 0x1

    .line 53
    sub-int/2addr p1, v1

    .line 54
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    const/16 p1, 0x31

    .line 59
    .line 60
    if-ne p0, p1, :cond_4

    .line 61
    .line 62
    move v2, v1

    .line 63
    :cond_4
    if-lez v0, :cond_6

    .line 64
    .line 65
    aget-char p0, v4, v0

    .line 66
    .line 67
    if-eq p0, v3, :cond_6

    .line 68
    .line 69
    if-eqz v2, :cond_5

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_5
    const/16 p1, 0x36

    .line 73
    .line 74
    :goto_0
    aput-char p1, v4, v0

    .line 75
    .line 76
    :cond_6
    return v2
.end method

.method public final g(Lcom/google/android/gms/internal/measurement/P2;)Z
    .locals 6

    .line 1
    invoke-static {p1}, LRe/K3;->b(Lcom/google/android/gms/internal/measurement/P2;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, LRe/K3;->n:Z

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/16 v3, 0x32

    .line 9
    .line 10
    iget-object v4, p0, LRe/K3;->d:[C

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    aget-char p0, v4, v0

    .line 17
    .line 18
    if-eq p0, v3, :cond_0

    .line 19
    .line 20
    const/16 p0, 0x35

    .line 21
    .line 22
    aput-char p0, v4, v0

    .line 23
    .line 24
    :cond_0
    return v2

    .line 25
    :cond_1
    iget-object p0, p0, LRe/K3;->l:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/P2;->a()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-ge v1, v5, :cond_3

    .line 36
    .line 37
    if-lez v0, :cond_2

    .line 38
    .line 39
    aget-char p0, v4, v0

    .line 40
    .line 41
    if-eq p0, v3, :cond_2

    .line 42
    .line 43
    const/16 p0, 0x30

    .line 44
    .line 45
    aput-char p0, v4, v0

    .line 46
    .line 47
    :cond_2
    return v2

    .line 48
    :cond_3
    invoke-virtual {p1}, Lcom/google/android/gms/internal/measurement/P2;->a()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    const/4 v1, 0x1

    .line 53
    sub-int/2addr p1, v1

    .line 54
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    const/16 p1, 0x31

    .line 59
    .line 60
    if-ne p0, p1, :cond_4

    .line 61
    .line 62
    move v2, v1

    .line 63
    :cond_4
    if-lez v0, :cond_6

    .line 64
    .line 65
    aget-char p0, v4, v0

    .line 66
    .line 67
    if-eq p0, v3, :cond_6

    .line 68
    .line 69
    if-eqz v2, :cond_5

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_5
    const/16 p1, 0x37

    .line 73
    .line 74
    :goto_0
    aput-char p1, v4, v0

    .line 75
    .line 76
    :cond_6
    return v2
.end method

.method public final h(Lcom/google/android/gms/internal/measurement/P2;)Z
    .locals 8

    .line 1
    invoke-static {p1}, LRe/K3;->b(Lcom/google/android/gms/internal/measurement/P2;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const/16 v2, 0x32

    .line 7
    .line 8
    iget-object v3, p0, LRe/K3;->d:[C

    .line 9
    .line 10
    if-lez v0, :cond_1

    .line 11
    .line 12
    iget v4, p0, LRe/K3;->g:I

    .line 13
    .line 14
    if-ne v4, v1, :cond_0

    .line 15
    .line 16
    iget v4, p0, LRe/K3;->f:I

    .line 17
    .line 18
    if-eq v4, v1, :cond_1

    .line 19
    .line 20
    :cond_0
    aput-char v2, v3, v0

    .line 21
    .line 22
    :cond_1
    invoke-virtual {p0, p1}, LRe/K3;->c(Lcom/google/android/gms/internal/measurement/P2;)Lcom/google/android/gms/internal/measurement/O2;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    sget-object v5, Lcom/google/android/gms/internal/measurement/O2;->zza:Lcom/google/android/gms/internal/measurement/O2;

    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    if-ne v4, v5, :cond_2

    .line 30
    .line 31
    if-lez v0, :cond_e

    .line 32
    .line 33
    aget-char p0, v3, v0

    .line 34
    .line 35
    if-eq p0, v2, :cond_e

    .line 36
    .line 37
    const/16 p0, 0x33

    .line 38
    .line 39
    aput-char p0, v3, v0

    .line 40
    .line 41
    return v6

    .line 42
    :cond_2
    sget-object v4, Lcom/google/android/gms/internal/measurement/P2;->zza:Lcom/google/android/gms/internal/measurement/P2;

    .line 43
    .line 44
    if-ne p1, v4, :cond_4

    .line 45
    .line 46
    iget v4, p0, LRe/K3;->i:I

    .line 47
    .line 48
    if-ne v4, v1, :cond_4

    .line 49
    .line 50
    iget-object v4, p0, LRe/K3;->c:LUf/w0;

    .line 51
    .line 52
    iget-object v4, v4, LUf/w0;->d:Ljava/lang/Object;

    .line 53
    .line 54
    iget-object v5, p0, LRe/K3;->j:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_4

    .line 61
    .line 62
    if-lez v0, :cond_3

    .line 63
    .line 64
    aget-char p0, v3, v0

    .line 65
    .line 66
    if-eq p0, v2, :cond_3

    .line 67
    .line 68
    const/16 p0, 0x31

    .line 69
    .line 70
    aput-char p0, v3, v0

    .line 71
    .line 72
    :cond_3
    return v1

    .line 73
    :cond_4
    iget-object v4, p0, LRe/K3;->a:LUf/m0;

    .line 74
    .line 75
    invoke-virtual {v4, p1}, LUf/G;->containsKey(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    const/16 v7, 0x30

    .line 80
    .line 81
    if-nez v5, :cond_5

    .line 82
    .line 83
    if-lez v0, :cond_e

    .line 84
    .line 85
    aget-char p0, v3, v0

    .line 86
    .line 87
    if-eq p0, v2, :cond_e

    .line 88
    .line 89
    aput-char v7, v3, v0

    .line 90
    .line 91
    return v6

    .line 92
    :cond_5
    invoke-virtual {v4, p1}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    check-cast v4, LRe/M3;

    .line 97
    .line 98
    if-nez v4, :cond_6

    .line 99
    .line 100
    if-lez v0, :cond_e

    .line 101
    .line 102
    aget-char p0, v3, v0

    .line 103
    .line 104
    if-eq p0, v2, :cond_e

    .line 105
    .line 106
    aput-char v7, v3, v0

    .line 107
    .line 108
    return v6

    .line 109
    :cond_6
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    const/16 v5, 0x38

    .line 114
    .line 115
    if-eqz v4, :cond_d

    .line 116
    .line 117
    if-eq v4, v1, :cond_b

    .line 118
    .line 119
    const/4 v1, 0x2

    .line 120
    if-eq v4, v1, :cond_9

    .line 121
    .line 122
    const/4 v1, 0x3

    .line 123
    if-eq v4, v1, :cond_7

    .line 124
    .line 125
    if-lez v0, :cond_e

    .line 126
    .line 127
    aget-char p0, v3, v0

    .line 128
    .line 129
    if-eq p0, v2, :cond_e

    .line 130
    .line 131
    aput-char v7, v3, v0

    .line 132
    .line 133
    return v6

    .line 134
    :cond_7
    invoke-virtual {p0, p1}, LRe/K3;->c(Lcom/google/android/gms/internal/measurement/P2;)Lcom/google/android/gms/internal/measurement/O2;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    sget-object v1, Lcom/google/android/gms/internal/measurement/O2;->zzb:Lcom/google/android/gms/internal/measurement/O2;

    .line 139
    .line 140
    if-ne v0, v1, :cond_8

    .line 141
    .line 142
    invoke-virtual {p0, p1}, LRe/K3;->f(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    return p0

    .line 147
    :cond_8
    invoke-virtual {p0, p1}, LRe/K3;->g(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    return p0

    .line 152
    :cond_9
    invoke-virtual {p0, p1}, LRe/K3;->c(Lcom/google/android/gms/internal/measurement/P2;)Lcom/google/android/gms/internal/measurement/O2;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    sget-object v1, Lcom/google/android/gms/internal/measurement/O2;->zzc:Lcom/google/android/gms/internal/measurement/O2;

    .line 157
    .line 158
    if-ne v0, v1, :cond_a

    .line 159
    .line 160
    invoke-virtual {p0, p1}, LRe/K3;->g(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    return p0

    .line 165
    :cond_a
    invoke-virtual {p0, p1}, LRe/K3;->f(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 166
    .line 167
    .line 168
    move-result p0

    .line 169
    return p0

    .line 170
    :cond_b
    invoke-virtual {p0, p1}, LRe/K3;->c(Lcom/google/android/gms/internal/measurement/P2;)Lcom/google/android/gms/internal/measurement/O2;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    sget-object v4, Lcom/google/android/gms/internal/measurement/O2;->zzb:Lcom/google/android/gms/internal/measurement/O2;

    .line 175
    .line 176
    if-ne v1, v4, :cond_c

    .line 177
    .line 178
    if-lez v0, :cond_e

    .line 179
    .line 180
    aget-char p0, v3, v0

    .line 181
    .line 182
    if-eq p0, v2, :cond_e

    .line 183
    .line 184
    aput-char v5, v3, v0

    .line 185
    .line 186
    return v6

    .line 187
    :cond_c
    invoke-virtual {p0, p1}, LRe/K3;->g(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 188
    .line 189
    .line 190
    move-result p0

    .line 191
    return p0

    .line 192
    :cond_d
    invoke-virtual {p0, p1}, LRe/K3;->c(Lcom/google/android/gms/internal/measurement/P2;)Lcom/google/android/gms/internal/measurement/O2;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    sget-object v4, Lcom/google/android/gms/internal/measurement/O2;->zzc:Lcom/google/android/gms/internal/measurement/O2;

    .line 197
    .line 198
    if-ne v1, v4, :cond_f

    .line 199
    .line 200
    if-lez v0, :cond_e

    .line 201
    .line 202
    aget-char p0, v3, v0

    .line 203
    .line 204
    if-eq p0, v2, :cond_e

    .line 205
    .line 206
    aput-char v5, v3, v0

    .line 207
    .line 208
    :cond_e
    return v6

    .line 209
    :cond_f
    invoke-virtual {p0, p1}, LRe/K3;->f(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 210
    .line 211
    .line 212
    move-result p0

    .line 213
    return p0
.end method
