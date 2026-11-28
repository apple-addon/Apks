.class public final Lcom/apple/mediaservices/amskit/bindings/ErrorCodesKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u00a8\u0006\u0003"
    }
    d2 = {
        "errorCodes",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "AMSKit_fullRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final errorCodes(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "AMSCore::AccountsErrorCode"

    .line 7
    .line 8
    filled-new-array {v0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    const-string v0, "AMSCore::AppleErrorCode"

    .line 20
    .line 21
    filled-new-array {v0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 30
    .line 31
    .line 32
    const-string v0, "AMSCore::BagErrorCode"

    .line 33
    .line 34
    filled-new-array {v0}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 43
    .line 44
    .line 45
    const-string v0, "AMSCore::CompressionErrorCode"

    .line 46
    .line 47
    filled-new-array {v0}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 56
    .line 57
    .line 58
    const-string v0, "AMSCore::DataErrorCode"

    .line 59
    .line 60
    filled-new-array {v0}, [Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 69
    .line 70
    .line 71
    const-string v0, "AMSCore::DialogErrorCode"

    .line 72
    .line 73
    filled-new-array {v0}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 82
    .line 83
    .line 84
    const-string v0, "AMSCore::ErrorCode"

    .line 85
    .line 86
    filled-new-array {v0}, [Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 95
    .line 96
    .line 97
    const-string v0, "AMSCore::FairPlayErrorCode"

    .line 98
    .line 99
    filled-new-array {v0}, [Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 108
    .line 109
    .line 110
    const-string v0, "AMSCore::IdMSErrorCode"

    .line 111
    .line 112
    filled-new-array {v0}, [Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 121
    .line 122
    .line 123
    const-string v0, "AMSCore::JNIErrorCode"

    .line 124
    .line 125
    filled-new-array {v0}, [Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 134
    .line 135
    .line 136
    const-string v0, "AMSCore::MediaAPIErrorCode"

    .line 137
    .line 138
    filled-new-array {v0}, [Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 147
    .line 148
    .line 149
    const-string v0, "AMSCore::MetricsErrorCode"

    .line 150
    .line 151
    filled-new-array {v0}, [Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 160
    .line 161
    .line 162
    const-string v0, "AMSCore::NetworkErrorCode"

    .line 163
    .line 164
    filled-new-array {v0}, [Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 173
    .line 174
    .line 175
    const-string v0, "AMSCore::PurchaseErrorCode"

    .line 176
    .line 177
    filled-new-array {v0}, [Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 186
    .line 187
    .line 188
    const-string v0, "AMSCore::ChannelLinkErrorCode"

    .line 189
    .line 190
    filled-new-array {v0}, [Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 199
    .line 200
    .line 201
    const-string v0, "AMSCore::WebContainerErrorCode"

    .line 202
    .line 203
    filled-new-array {v0}, [Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 212
    .line 213
    .line 214
    const-string v0, "AMSCore::ICloudErrorCode"

    .line 215
    .line 216
    filled-new-array {v0}, [Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 225
    .line 226
    .line 227
    const-string v0, "AMSCore::AgeAssuranceErrorCode"

    .line 228
    .line 229
    filled-new-array {v0}, [Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 238
    .line 239
    .line 240
    const-string v0, "AMSCore::AppleNSErrorCode"

    .line 241
    .line 242
    filled-new-array {v0}, [Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 251
    .line 252
    .line 253
    const-string v0, "AMSCore::AppleNSErrorDomain"

    .line 254
    .line 255
    filled-new-array {v0}, [Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 264
    .line 265
    .line 266
    const-string v0, "AMSCore::AppleNSErrorUserInfo"

    .line 267
    .line 268
    filled-new-array {v0}, [Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 277
    .line 278
    .line 279
    const-string v0, "AMSCore::FairPlayErrorCCode"

    .line 280
    .line 281
    filled-new-array {v0}, [Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 290
    .line 291
    .line 292
    const-string v0, "AMSCore::HTTPResponseCode"

    .line 293
    .line 294
    filled-new-array {v0}, [Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 303
    .line 304
    .line 305
    const-string v0, "AMSCore::MediaAPIErrorDescriptionMap"

    .line 306
    .line 307
    filled-new-array {v0}, [Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 316
    .line 317
    .line 318
    const-string v0, "AMSCore::Error"

    .line 319
    .line 320
    filled-new-array {v0}, [Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    const-string v1, "com.apple.mediaservices.amskit.bindings.Error"

    .line 329
    .line 330
    filled-new-array {v1}, [Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    const/4 v1, 0x0

    .line 339
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->define(Z)Lorg/bytedeco/javacpp/tools/Info;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 344
    .line 345
    .line 346
    const-string v0, "AMSCore::Error::Category"

    .line 347
    .line 348
    filled-new-array {v0}, [Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 357
    .line 358
    .line 359
    const-string v0, "AMSCore::make_error_code"

    .line 360
    .line 361
    filled-new-array {v0}, [Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 370
    .line 371
    .line 372
    const-string v0, "std::is_error_code_enum"

    .line 373
    .line 374
    filled-new-array {v0}, [Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 379
    .line 380
    .line 381
    move-result-object p0

    .line 382
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 383
    .line 384
    .line 385
    return-void
.end method
