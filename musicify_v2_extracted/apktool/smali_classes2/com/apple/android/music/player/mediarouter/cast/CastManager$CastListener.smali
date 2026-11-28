.class public final Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;
.super Lbe/e$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "CastListener"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0086\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\t2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u000bJ\u000f\u0010\u0017\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0013\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;",
        "Lbe/e$c;",
        "<init>",
        "(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V",
        "",
        "activeInputState",
        "",
        "activeInputStateString",
        "(I)Ljava/lang/String;",
        "",
        "onActiveInputStateChanged",
        "(I)V",
        "statusCode",
        "onApplicationDisconnected",
        "Lbe/d;",
        "applicationMetadata",
        "onApplicationMetadataChanged",
        "(Lbe/d;)V",
        "onApplicationStatusChanged",
        "()V",
        "onDeviceNameChanged",
        "standbyState",
        "onStandbyStateChanged",
        "onVolumeChanged",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 2
    .line 3
    invoke-direct {p0}, Lbe/e$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final activeInputStateString(I)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    if-eq p1, p0, :cond_0

    .line 5
    .line 6
    const-string p0, "UNKNOWN"

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    const-string p0, "YES"

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_1
    const-string p0, "NO"

    .line 13
    .line 14
    return-object p0
.end method


# virtual methods
.method public onActiveInputStateChanged(I)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;->activeInputStateString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onApplicationDisconnected(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/16 p0, -0x3e7

    .line 5
    .line 6
    if-lt p1, p0, :cond_0

    .line 7
    .line 8
    const/16 p0, 0x3e7

    .line 9
    .line 10
    if-gt p1, p0, :cond_0

    .line 11
    .line 12
    if-eqz p1, :cond_1b

    .line 13
    .line 14
    const/4 p0, 0x7

    .line 15
    if-eq p1, p0, :cond_1b

    .line 16
    .line 17
    const/16 p0, 0xe

    .line 18
    .line 19
    if-eq p1, p0, :cond_1b

    .line 20
    .line 21
    const/16 p0, 0xf

    .line 22
    .line 23
    if-eq p1, p0, :cond_1b

    .line 24
    .line 25
    invoke-static {p1}, Lke/d;->a(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    goto/16 :goto_c

    .line 29
    .line 30
    :cond_0
    const/16 p0, 0x7d0

    .line 31
    .line 32
    if-lt p1, p0, :cond_1

    .line 33
    .line 34
    const/16 p0, 0x801

    .line 35
    .line 36
    if-gt p1, p0, :cond_1

    .line 37
    .line 38
    const/16 p0, 0x7df

    .line 39
    .line 40
    if-eq p1, p0, :cond_1b

    .line 41
    .line 42
    packed-switch p1, :pswitch_data_0

    .line 43
    .line 44
    .line 45
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 46
    .line 47
    new-instance p0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    const-string v0, "Common cast status code "

    .line 50
    .line 51
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    goto/16 :goto_c

    .line 58
    .line 59
    :cond_1
    const/16 p0, 0x802

    .line 60
    .line 61
    if-lt p1, p0, :cond_3

    .line 62
    .line 63
    const/16 p0, 0x80b

    .line 64
    .line 65
    if-le p1, p0, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 69
    .line 70
    new-instance p0, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    const-string v0, "Cast controller status code "

    .line 73
    .line 74
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    goto/16 :goto_c

    .line 81
    .line 82
    :cond_3
    :goto_0
    const/16 p0, 0x834

    .line 83
    .line 84
    if-lt p1, p0, :cond_5

    .line 85
    .line 86
    const/16 p0, 0x83d

    .line 87
    .line 88
    if-le p1, p0, :cond_4

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 92
    .line 93
    new-instance p0, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    const-string v0, "Media control channel status code "

    .line 96
    .line 97
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    goto/16 :goto_c

    .line 104
    .line 105
    :cond_5
    :goto_1
    const/16 p0, 0x866

    .line 106
    .line 107
    if-lt p1, p0, :cond_7

    .line 108
    .line 109
    const/16 p0, 0x879

    .line 110
    .line 111
    if-le p1, p0, :cond_6

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_6
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 115
    .line 116
    new-instance p0, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    const-string v0, "Cast session status code "

    .line 119
    .line 120
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    goto/16 :goto_c

    .line 127
    .line 128
    :cond_7
    :goto_2
    const/16 p0, 0x898

    .line 129
    .line 130
    if-lt p1, p0, :cond_9

    .line 131
    .line 132
    const/16 p0, 0x8ab

    .line 133
    .line 134
    if-le p1, p0, :cond_8

    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_8
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 138
    .line 139
    new-instance p0, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    const-string v0, "Cast remote display status code "

    .line 142
    .line 143
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    goto/16 :goto_c

    .line 150
    .line 151
    :cond_9
    :goto_3
    const/16 p0, 0x8ca

    .line 152
    .line 153
    if-lt p1, p0, :cond_b

    .line 154
    .line 155
    const/16 p0, 0x8fb

    .line 156
    .line 157
    if-le p1, p0, :cond_a

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_a
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 161
    .line 162
    new-instance p0, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    const-string v0, "Cast socket status code "

    .line 165
    .line 166
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    goto/16 :goto_c

    .line 173
    .line 174
    :cond_b
    :goto_4
    const/16 p0, 0x8fc

    .line 175
    .line 176
    if-lt p1, p0, :cond_d

    .line 177
    .line 178
    const/16 p0, 0x905

    .line 179
    .line 180
    if-le p1, p0, :cond_c

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_c
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 184
    .line 185
    new-instance p0, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    const-string v0, "Cast service status code "

    .line 188
    .line 189
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    goto/16 :goto_c

    .line 196
    .line 197
    :cond_d
    :goto_5
    const/16 p0, 0x906

    .line 198
    .line 199
    if-lt p1, p0, :cond_f

    .line 200
    .line 201
    const/16 p0, 0x90f

    .line 202
    .line 203
    if-le p1, p0, :cond_e

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_e
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 207
    .line 208
    new-instance p0, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    const-string v0, "Endpoint switch status code "

    .line 211
    .line 212
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    goto/16 :goto_c

    .line 219
    .line 220
    :cond_f
    :goto_6
    const/16 p0, 0x92e

    .line 221
    .line 222
    if-lt p1, p0, :cond_11

    .line 223
    .line 224
    const/16 p0, 0x937

    .line 225
    .line 226
    if-le p1, p0, :cond_10

    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_10
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 230
    .line 231
    new-instance p0, Ljava/lang/StringBuilder;

    .line 232
    .line 233
    const-string v0, "Cast multizone device status code "

    .line 234
    .line 235
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    goto/16 :goto_c

    .line 242
    .line 243
    :cond_11
    :goto_7
    const/16 p0, 0x960

    .line 244
    .line 245
    if-lt p1, p0, :cond_13

    .line 246
    .line 247
    const/16 p0, 0x973

    .line 248
    .line 249
    if-le p1, p0, :cond_12

    .line 250
    .line 251
    goto :goto_8

    .line 252
    :cond_12
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 253
    .line 254
    new-instance p0, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    const-string v0, "Cast relay casting status code "

    .line 257
    .line 258
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    goto :goto_c

    .line 265
    :cond_13
    :goto_8
    const/16 p0, 0x992

    .line 266
    .line 267
    if-lt p1, p0, :cond_15

    .line 268
    .line 269
    const/16 p0, 0x9a5

    .line 270
    .line 271
    if-le p1, p0, :cond_14

    .line 272
    .line 273
    goto :goto_9

    .line 274
    :cond_14
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 275
    .line 276
    new-instance p0, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    const-string v0, "Cast nearby casting status code "

    .line 279
    .line 280
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    goto :goto_c

    .line 287
    :cond_15
    :goto_9
    const/16 p0, 0x974

    .line 288
    .line 289
    if-lt p1, p0, :cond_17

    .line 290
    .line 291
    const/16 p0, 0x987

    .line 292
    .line 293
    if-le p1, p0, :cond_16

    .line 294
    .line 295
    goto :goto_a

    .line 296
    :cond_16
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 297
    .line 298
    new-instance p0, Ljava/lang/StringBuilder;

    .line 299
    .line 300
    const-string v0, "Remote connection status code "

    .line 301
    .line 302
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    goto :goto_c

    .line 309
    :cond_17
    :goto_a
    const/16 p0, 0x9a6

    .line 310
    .line 311
    if-lt p1, p0, :cond_19

    .line 312
    .line 313
    const/16 p0, 0x9af

    .line 314
    .line 315
    if-le p1, p0, :cond_18

    .line 316
    .line 317
    goto :goto_b

    .line 318
    :cond_18
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 319
    .line 320
    new-instance p0, Ljava/lang/StringBuilder;

    .line 321
    .line 322
    const-string v0, "Cast application status code "

    .line 323
    .line 324
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    goto :goto_c

    .line 331
    :cond_19
    :goto_b
    const/16 p0, 0x9ba

    .line 332
    .line 333
    if-lt p1, p0, :cond_1a

    .line 334
    .line 335
    const/16 p0, 0x9c3

    .line 336
    .line 337
    if-gt p1, p0, :cond_1a

    .line 338
    .line 339
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 340
    .line 341
    new-instance p0, Ljava/lang/StringBuilder;

    .line 342
    .line 343
    const-string v0, "Cast media loading status code "

    .line 344
    .line 345
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    goto :goto_c

    .line 352
    :cond_1a
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 353
    .line 354
    new-instance p0, Ljava/lang/StringBuilder;

    .line 355
    .line 356
    const-string v0, "Unknown cast status code "

    .line 357
    .line 358
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    :cond_1b
    :goto_c
    :pswitch_0
    return-void

    .line 365
    :pswitch_data_0
    .packed-switch 0x7d0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public onApplicationMetadataChanged(Lbe/d;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onApplicationStatusChanged()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->getCurrentCastSession()Lce/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const-string v0, "Must be called from the main thread."

    .line 13
    .line 14
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lce/e;->i:Lbe/Q;

    .line 18
    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lbe/Q;->j()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lbe/Q;->i()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public onDeviceNameChanged()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->getCurrentCastSession()Lce/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lce/e;->j()Lcom/google/android/gms/cast/CastDevice;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onStandbyStateChanged(I)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->getCurrentCastSession()Lce/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lce/e;->j()Lcom/google/android/gms/cast/CastDevice;

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public onVolumeChanged()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->getCurrentCastSession()Lce/e;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lce/e;->l()D

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
