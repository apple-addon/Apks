.class public Lcom/auraudio/music/smartplayer/online/sony/SonyErrorCode;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final RENEWAL_NOT_PURCHASE_MEMBERSHIP:I = 0xfa4

.field public static final SONY_CHECK_TOKEN_FAIL:I = 0xfa2

.field public static final SONY_COUPON_NOT_EXIST:I = 0x3ef

.field public static final SONY_COUPON_OUT_VALIDITY:I = 0x3f1

.field public static final SONY_COUPON_USED:I = 0x3f0

.field public static final SONY_EXCEEDED_MAXIMUM_MEMBERSHIP:I = 0xfa5

.field public static final SONY_ILLEGAL_PARAMETER:I = 0x3f4

.field public static final SONY_ILLEGAL_REQUEST:I = 0x3eb

.field public static final SONY_MISSING_REQUIRED_PARAMETERS:I = 0x3ec

.field public static final SONY_NOT_PERMISSIONS:I = 0xfa3

.field public static final SONY_ORDER_NUMBER_NOT_EXIST:I = 0x3f2

.field public static final SONY_REPEAT_REQUEST:I = 0x3ed

.field public static final SONY_RESOURCE_NOT_FOUND:I = 0x3e9

.field public static final SONY_SERVER_ERROR:I = 0x7d1

.field public static final SONY_SERVER_INTERFACE_ERROR:I = 0xbba

.field public static final SONY_SIGN_ERROR:I = 0x3ea

.field public static final SONY_TRACK_RESOURCE_NOT_EXIST:I = 0x3ee


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getErrorCode(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto/16 :goto_0

    .line 13
    .line 14
    :sswitch_0
    const-string v0, "4005"

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_0

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    const/16 v1, 0x10

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :sswitch_1
    const-string v0, "4004"

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_1
    const/16 v1, 0xf

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :sswitch_2
    const-string v0, "4003"

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_2

    .line 49
    .line 50
    goto/16 :goto_0

    .line 51
    .line 52
    :cond_2
    const/16 v1, 0xe

    .line 53
    .line 54
    goto/16 :goto_0

    .line 55
    .line 56
    :sswitch_3
    const-string v0, "4002"

    .line 57
    .line 58
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-nez p0, :cond_3

    .line 63
    .line 64
    goto/16 :goto_0

    .line 65
    .line 66
    :cond_3
    const/16 v1, 0xd

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :sswitch_4
    const-string v0, "3002"

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    if-nez p0, :cond_4

    .line 77
    .line 78
    goto/16 :goto_0

    .line 79
    .line 80
    :cond_4
    const/16 v1, 0xc

    .line 81
    .line 82
    goto/16 :goto_0

    .line 83
    .line 84
    :sswitch_5
    const-string v0, "2001"

    .line 85
    .line 86
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    if-nez p0, :cond_5

    .line 91
    .line 92
    goto/16 :goto_0

    .line 93
    .line 94
    :cond_5
    const/16 v1, 0xb

    .line 95
    .line 96
    goto/16 :goto_0

    .line 97
    .line 98
    :sswitch_6
    const-string v0, "1012"

    .line 99
    .line 100
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    if-nez p0, :cond_6

    .line 105
    .line 106
    goto/16 :goto_0

    .line 107
    .line 108
    :cond_6
    const/16 v1, 0xa

    .line 109
    .line 110
    goto/16 :goto_0

    .line 111
    .line 112
    :sswitch_7
    const-string v0, "1010"

    .line 113
    .line 114
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-nez p0, :cond_7

    .line 119
    .line 120
    goto/16 :goto_0

    .line 121
    .line 122
    :cond_7
    const/16 v1, 0x9

    .line 123
    .line 124
    goto/16 :goto_0

    .line 125
    .line 126
    :sswitch_8
    const-string v0, "1009"

    .line 127
    .line 128
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    if-nez p0, :cond_8

    .line 133
    .line 134
    goto/16 :goto_0

    .line 135
    .line 136
    :cond_8
    const/16 v1, 0x8

    .line 137
    .line 138
    goto/16 :goto_0

    .line 139
    .line 140
    :sswitch_9
    const-string v0, "1008"

    .line 141
    .line 142
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    if-nez p0, :cond_9

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_9
    const/4 v1, 0x7

    .line 150
    goto :goto_0

    .line 151
    :sswitch_a
    const-string v0, "1007"

    .line 152
    .line 153
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-nez p0, :cond_a

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_a
    const/4 v1, 0x6

    .line 161
    goto :goto_0

    .line 162
    :sswitch_b
    const-string v0, "1006"

    .line 163
    .line 164
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    if-nez p0, :cond_b

    .line 169
    .line 170
    goto :goto_0

    .line 171
    :cond_b
    const/4 v1, 0x5

    .line 172
    goto :goto_0

    .line 173
    :sswitch_c
    const-string v0, "1005"

    .line 174
    .line 175
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result p0

    .line 179
    if-nez p0, :cond_c

    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_c
    const/4 v1, 0x4

    .line 183
    goto :goto_0

    .line 184
    :sswitch_d
    const-string v0, "1004"

    .line 185
    .line 186
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    if-nez p0, :cond_d

    .line 191
    .line 192
    goto :goto_0

    .line 193
    :cond_d
    const/4 v1, 0x3

    .line 194
    goto :goto_0

    .line 195
    :sswitch_e
    const-string v0, "1003"

    .line 196
    .line 197
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    move-result p0

    .line 201
    if-nez p0, :cond_e

    .line 202
    .line 203
    goto :goto_0

    .line 204
    :cond_e
    const/4 v1, 0x2

    .line 205
    goto :goto_0

    .line 206
    :sswitch_f
    const-string v0, "1002"

    .line 207
    .line 208
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result p0

    .line 212
    if-nez p0, :cond_f

    .line 213
    .line 214
    goto :goto_0

    .line 215
    :cond_f
    const/4 v1, 0x1

    .line 216
    goto :goto_0

    .line 217
    :sswitch_10
    const-string v0, "1001"

    .line 218
    .line 219
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result p0

    .line 223
    if-nez p0, :cond_10

    .line 224
    .line 225
    goto :goto_0

    .line 226
    :cond_10
    const/4 v1, 0x0

    .line 227
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 228
    .line 229
    .line 230
    const-string p0, "The sony other error."

    .line 231
    .line 232
    goto :goto_1

    .line 233
    :pswitch_0
    const-string p0, "The sony exceeded the maximum membership period allowed."

    .line 234
    .line 235
    goto :goto_1

    .line 236
    :pswitch_1
    const-string p0, "The plat renewal users cannot purchase membership."

    .line 237
    .line 238
    goto :goto_1

    .line 239
    :pswitch_2
    const-string p0, "The sony insufficient permissions."

    .line 240
    .line 241
    goto :goto_1

    .line 242
    :pswitch_3
    const-string p0, "The sony check token fail."

    .line 243
    .line 244
    goto :goto_1

    .line 245
    :pswitch_4
    const-string p0, "The sony server interface error."

    .line 246
    .line 247
    goto :goto_1

    .line 248
    :pswitch_5
    const-string p0, "The sony server error."

    .line 249
    .line 250
    goto :goto_1

    .line 251
    :pswitch_6
    const-string p0, "The sony Illegal parameter."

    .line 252
    .line 253
    goto :goto_1

    .line 254
    :pswitch_7
    const-string p0, "The sony order number does not exist"

    .line 255
    .line 256
    goto :goto_1

    .line 257
    :pswitch_8
    const-string p0, "The sony coupon is out of validity."

    .line 258
    .line 259
    goto :goto_1

    .line 260
    :pswitch_9
    const-string p0, "The sony coupon has been used."

    .line 261
    .line 262
    goto :goto_1

    .line 263
    :pswitch_a
    const-string p0, "The sony coupon does not exist."

    .line 264
    .line 265
    goto :goto_1

    .line 266
    :pswitch_b
    const-string p0, "The sony track resource does not exist."

    .line 267
    .line 268
    goto :goto_1

    .line 269
    :pswitch_c
    const-string p0, "The sony repeat request,"

    .line 270
    .line 271
    goto :goto_1

    .line 272
    :pswitch_d
    const-string p0, "The sony missing required parameters."

    .line 273
    .line 274
    goto :goto_1

    .line 275
    :pswitch_e
    const-string p0, "The sony Illegal request."

    .line 276
    .line 277
    goto :goto_1

    .line 278
    :pswitch_f
    const-string p0, "The sony sign error."

    .line 279
    .line 280
    goto :goto_1

    .line 281
    :pswitch_10
    const-string p0, "The sony resource not found."

    .line 282
    .line 283
    :goto_1
    return-object p0

    .line 284
    nop

    .line 285
    :sswitch_data_0
    .sparse-switch
        0x170060 -> :sswitch_10
        0x170061 -> :sswitch_f
        0x170062 -> :sswitch_e
        0x170063 -> :sswitch_d
        0x170064 -> :sswitch_c
        0x170065 -> :sswitch_b
        0x170066 -> :sswitch_a
        0x170067 -> :sswitch_9
        0x170068 -> :sswitch_8
        0x17007e -> :sswitch_7
        0x170080 -> :sswitch_6
        0x1774bf -> :sswitch_5
        0x17e91f -> :sswitch_4
        0x185d7e -> :sswitch_3
        0x185d7f -> :sswitch_2
        0x185d80 -> :sswitch_1
        0x185d81 -> :sswitch_0
    .end sparse-switch

    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
