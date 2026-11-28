.class public final Lׅ/x10;
.super Lׅ/m30;
.source "_"


# instance fields
.field public final C:Lׅ/zh0;

.field public final D:Lׅ/ci0;

.field public final E:Lׅ/zh0;

.field public final F:Lׅ/zh0;

.field public final G:Lׅ/ci0;

.field public final H:Lׅ/ci0;

.field public final O:Lׅ/zh0;

.field public final P:Lׅ/ci0;

.field public final a:Lׅ/ci0;

.field public final b:Lׅ/ci0;

.field public final c:Lׅ/zh0;

.field public final d:Lׅ/ci0;

.field public final e:Lׅ/ci0;

.field public final f:Lׅ/ci0;

.field public final g:Lׅ/ci0;

.field public final h:Lׅ/ci0;

.field public final i:Lׅ/zh0;

.field public final j:Lׅ/ci0;

.field public final k:Lׅ/zh0;

.field public final l:Lׅ/zh0;

.field public final m:Lׅ/zh0;

.field public final n:Lׅ/zh0;

.field public final o:Lׅ/zh0;

.field public final p:Lׅ/ci0;

.field public final q:Lׅ/zh0;

.field public final r:Lׅ/ci0;

.field public final s:Lׅ/zh0;

.field public final t:Lׅ/zh0;

.field public final u:Lׅ/zh0;

.field public final v:Lׅ/zh0;

.field public final w:Lׅ/zh0;

.field public final z:Lׅ/zh0;

.field public final Н:Ljava/lang/String;

.field public final О:Lׅ/zh0;

.field public final Р:Lׅ/ci0;

.field public final С:Lׅ/zh0;

.field public final о:Lׅ/zh0;

.field public final р:Lׅ/ci0;

.field public final с:Lׅ/ci0;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "foutp-"

    .line 2
    .line 3
    invoke-static {v0, p1}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lׅ/m30;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/x10;->Н:Ljava/lang/String;

    .line 11
    .line 12
    const-string p1, "buf_preset"

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lׅ/x10;->H:Lׅ/ci0;

    .line 20
    .line 21
    const-string p1, "buf_ms"

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lׅ/x10;->Р:Lׅ/ci0;

    .line 28
    .line 29
    const-string p1, "dsp_bufs"

    .line 30
    .line 31
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lׅ/x10;->P:Lׅ/ci0;

    .line 36
    .line 37
    const-string p1, "post_fade_blocks"

    .line 38
    .line 39
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lׅ/x10;->р:Lׅ/ci0;

    .line 44
    .line 45
    const-string p1, "vis_latency_ms"

    .line 46
    .line 47
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lׅ/x10;->p:Lׅ/ci0;

    .line 52
    .line 53
    const-string p1, "no_dvc"

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lׅ/x10;->О:Lׅ/zh0;

    .line 60
    .line 61
    const-string p1, "no_headroom"

    .line 62
    .line 63
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Lׅ/x10;->O:Lׅ/zh0;

    .line 68
    .line 69
    const-string p1, "no_equ"

    .line 70
    .line 71
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p0, Lׅ/x10;->о:Lׅ/zh0;

    .line 76
    .line 77
    const-string p1, "no_duck"

    .line 78
    .line 79
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iput-object p1, p0, Lׅ/x10;->o:Lׅ/zh0;

    .line 84
    .line 85
    const-string p1, "use_float"

    .line 86
    .line 87
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iput-object p1, p0, Lׅ/x10;->C:Lׅ/zh0;

    .line 92
    .line 93
    const-string p1, "oem_variant"

    .line 94
    .line 95
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iput-object p1, p0, Lׅ/x10;->С:Lׅ/zh0;

    .line 100
    .line 101
    const-string p1, "no_af"

    .line 102
    .line 103
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iput-object p1, p0, Lׅ/x10;->c:Lׅ/zh0;

    .line 108
    .line 109
    const-string p1, "sample_rate"

    .line 110
    .line 111
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iput-object p1, p0, Lׅ/x10;->с:Lׅ/ci0;

    .line 116
    .line 117
    const/4 p1, -0x1

    .line 118
    const-string v1, "sample_fmt"

    .line 119
    .line 120
    invoke-virtual {p0, p1, v1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iput-object v1, p0, Lׅ/x10;->a:Lׅ/ci0;

    .line 125
    .line 126
    const-string v1, "last_abs_vol_state"

    .line 127
    .line 128
    invoke-virtual {p0, p1, v1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iput-object p1, p0, Lׅ/x10;->b:Lׅ/ci0;

    .line 133
    .line 134
    const-string p1, "_unused1"

    .line 135
    .line 136
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 137
    .line 138
    .line 139
    iget-object p1, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    const/4 v1, 0x1

    .line 146
    sub-int/2addr p1, v1

    .line 147
    const-string v2, " in FastStaticPrefs="

    .line 148
    .line 149
    const/16 v3, 0xf

    .line 150
    .line 151
    if-ne v3, p1, :cond_2

    .line 152
    .line 153
    const-string p1, "reconfig_delay_ms"

    .line 154
    .line 155
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iput-object p1, p0, Lׅ/x10;->d:Lׅ/ci0;

    .line 160
    .line 161
    const-string p1, "allowed_srs"

    .line 162
    .line 163
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    iput-object p1, p0, Lׅ/x10;->e:Lׅ/ci0;

    .line 168
    .line 169
    const-string p1, "pipeline64"

    .line 170
    .line 171
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    iput-object p1, p0, Lׅ/x10;->f:Lׅ/ci0;

    .line 176
    .line 177
    const-string p1, "dsd_remaster"

    .line 178
    .line 179
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    iput-object p1, p0, Lׅ/x10;->g:Lׅ/ci0;

    .line 184
    .line 185
    const-string p1, "perfect_bit_perfect"

    .line 186
    .line 187
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    iput-object p1, p0, Lׅ/x10;->h:Lׅ/ci0;

    .line 192
    .line 193
    const-string p1, "prefer_base_rate"

    .line 194
    .line 195
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    iput-object p1, p0, Lׅ/x10;->i:Lׅ/zh0;

    .line 200
    .line 201
    const-string p1, "dsd_remaster_sample_rate"

    .line 202
    .line 203
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    iput-object p1, p0, Lׅ/x10;->j:Lׅ/ci0;

    .line 208
    .line 209
    const-string p1, "allow_dsd_dop"

    .line 210
    .line 211
    invoke-virtual {p0, p1, v1}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 212
    .line 213
    .line 214
    move-result-object p1

    .line 215
    iput-object p1, p0, Lׅ/x10;->k:Lׅ/zh0;

    .line 216
    .line 217
    const-string p1, "pause_usb_release"

    .line 218
    .line 219
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    iput-object p1, p0, Lׅ/x10;->l:Lׅ/zh0;

    .line 224
    .line 225
    const-string p1, "play_silence_in_background"

    .line 226
    .line 227
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    iput-object p1, p0, Lׅ/x10;->m:Lׅ/zh0;

    .line 232
    .line 233
    const-string p1, "prefer_dsd_raw"

    .line 234
    .line 235
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    iput-object p1, p0, Lׅ/x10;->n:Lׅ/zh0;

    .line 240
    .line 241
    const-string p1, "force_usb_full_speed"

    .line 242
    .line 243
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    iput-object p1, p0, Lׅ/x10;->q:Lׅ/zh0;

    .line 248
    .line 249
    const-string p1, "volume_type"

    .line 250
    .line 251
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    iput-object p1, p0, Lׅ/x10;->r:Lׅ/ci0;

    .line 256
    .line 257
    const-string p1, "dsd_remaster_allow_48k"

    .line 258
    .line 259
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    iput-object p1, p0, Lׅ/x10;->s:Lׅ/zh0;

    .line 264
    .line 265
    const-string p1, "warmup"

    .line 266
    .line 267
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    iput-object p1, p0, Lׅ/x10;->t:Lׅ/zh0;

    .line 272
    .line 273
    const-string p1, "sync_hw_volume"

    .line 274
    .line 275
    invoke-virtual {p0, p1, v1}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    iput-object p1, p0, Lׅ/x10;->u:Lׅ/zh0;

    .line 280
    .line 281
    const-string p1, "pcm_dsd_extra_warmup"

    .line 282
    .line 283
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    iput-object p1, p0, Lׅ/x10;->v:Lׅ/zh0;

    .line 288
    .line 289
    const-string p1, "target_alt_sr_quirk"

    .line 290
    .line 291
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    iput-object p1, p0, Lׅ/x10;->w:Lׅ/zh0;

    .line 296
    .line 297
    const-string p1, "set_codec_sr"

    .line 298
    .line 299
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    iput-object p1, p0, Lׅ/x10;->z:Lׅ/zh0;

    .line 304
    .line 305
    const-string p1, "cdm_assoc_id"

    .line 306
    .line 307
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    iput-object p1, p0, Lׅ/x10;->D:Lׅ/ci0;

    .line 312
    .line 313
    const-string p1, "restore_hw_volume"

    .line 314
    .line 315
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    iput-object p1, p0, Lׅ/x10;->E:Lׅ/zh0;

    .line 320
    .line 321
    const-string p1, "shizuku_absvol"

    .line 322
    .line 323
    invoke-virtual {p0, p1, v0}, Lׅ/m30;->X(Ljava/lang/String;Z)Lׅ/zh0;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    iget-object v0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 328
    .line 329
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    sub-int/2addr v0, v1

    .line 334
    const/16 v3, 0x25

    .line 335
    .line 336
    if-ne v3, v0, :cond_1

    .line 337
    .line 338
    iput-object p1, p0, Lׅ/x10;->F:Lׅ/zh0;

    .line 339
    .line 340
    const-string p1, "dsd_remaster_gain_mb"

    .line 341
    .line 342
    const/16 v0, -0xc8

    .line 343
    .line 344
    invoke-virtual {p0, v0, p1}, Lׅ/m30;->О(ILjava/lang/String;)Lׅ/ci0;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    iget-object v0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 349
    .line 350
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    sub-int/2addr v0, v1

    .line 355
    const/16 v3, 0x26

    .line 356
    .line 357
    if-ne v3, v0, :cond_0

    .line 358
    .line 359
    iput-object p1, p0, Lׅ/x10;->G:Lׅ/ci0;

    .line 360
    .line 361
    invoke-virtual {p0}, Lׅ/m30;->о()V

    .line 362
    .line 363
    .line 364
    return-void

    .line 365
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 366
    .line 367
    iget-object v0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 368
    .line 369
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    sub-int/2addr v0, v1

    .line 374
    new-instance v1, Ljava/lang/StringBuilder;

    .line 375
    .line 376
    const-string v3, "bad slot=38 expecting="

    .line 377
    .line 378
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 388
    .line 389
    .line 390
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    throw p1

    .line 398
    :cond_1
    new-instance p1, Ljava/lang/AssertionError;

    .line 399
    .line 400
    iget-object v0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 401
    .line 402
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 403
    .line 404
    .line 405
    move-result v0

    .line 406
    sub-int/2addr v0, v1

    .line 407
    new-instance v1, Ljava/lang/StringBuilder;

    .line 408
    .line 409
    const-string v3, "bad slot=37 expecting="

    .line 410
    .line 411
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 428
    .line 429
    .line 430
    throw p1

    .line 431
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 432
    .line 433
    iget-object v0, p0, Lׅ/m30;->X:Ljava/util/ArrayList;

    .line 434
    .line 435
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 436
    .line 437
    .line 438
    move-result v0

    .line 439
    sub-int/2addr v0, v1

    .line 440
    new-instance v1, Ljava/lang/StringBuilder;

    .line 441
    .line 442
    const-string v3, "bad slot=15 expecting="

    .line 443
    .line 444
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 451
    .line 452
    .line 453
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 454
    .line 455
    .line 456
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    throw p1
.end method


# virtual methods
.method public final e(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/x10;->O:Lׅ/zh0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/hh;->у(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/x10;->с:Lׅ/ci0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
