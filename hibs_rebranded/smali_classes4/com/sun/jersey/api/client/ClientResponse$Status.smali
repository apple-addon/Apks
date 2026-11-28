.class public final enum Lcom/sun/jersey/api/client/ClientResponse$Status;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/core/Response$StatusType;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/ClientResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Status"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/sun/jersey/api/client/ClientResponse$Status;",
        ">;",
        "Ljavax/ws/rs/core/Response$StatusType;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum ACCEPTED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum BAD_GATEWAY:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum BAD_REQUEST:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum CONFLICT:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum CREATED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum EXPECTATION_FAILED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum FORBIDDEN:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum FOUND:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum GATEWAY_TIMEOUT:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum GONE:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum HTTP_VERSION_NOT_SUPPORTED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum INTERNAL_SERVER_ERROR:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum LENGTH_REQUIRED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum METHOD_NOT_ALLOWED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum MOVED_PERMANENTLY:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum NON_AUTHORITIVE_INFORMATION:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum NOT_ACCEPTABLE:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum NOT_FOUND:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum NOT_IMPLEMENTED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum NOT_MODIFIED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum NO_CONTENT:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum OK:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum PARTIAL_CONTENT:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum PAYMENT_REQUIRED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum PRECONDITION_FAILED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum PROXY_AUTHENTICATION_REQUIRED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum REQUESTED_RANGE_NOT_SATIFIABLE:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum REQUEST_ENTITY_TOO_LARGE:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum REQUEST_TIMEOUT:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum REQUEST_URI_TOO_LONG:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum RESET_CONTENT:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum SEE_OTHER:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum SERVICE_UNAVAILABLE:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum TEMPORARY_REDIRECT:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum UNAUTHORIZED:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum UNSUPPORTED_MEDIA_TYPE:Lcom/sun/jersey/api/client/ClientResponse$Status;

.field public static final enum USE_PROXY:Lcom/sun/jersey/api/client/ClientResponse$Status;


# instance fields
.field private final code:I

.field private family:Ljavax/ws/rs/core/Response$Status$Family;

.field private final reason:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 41

    .line 1
    new-instance v0, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0xc8

    .line 5
    .line 6
    const-string v3, "OK"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2, v3}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/sun/jersey/api/client/ClientResponse$Status;->OK:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 12
    .line 13
    new-instance v2, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 14
    .line 15
    const/16 v3, 0xc9

    .line 16
    .line 17
    const-string v4, "Created"

    .line 18
    .line 19
    const-string v5, "CREATED"

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    invoke-direct {v2, v5, v6, v3, v4}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sput-object v2, Lcom/sun/jersey/api/client/ClientResponse$Status;->CREATED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 26
    .line 27
    new-instance v3, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 28
    .line 29
    const/16 v4, 0xca

    .line 30
    .line 31
    const-string v5, "Accepted"

    .line 32
    .line 33
    const-string v7, "ACCEPTED"

    .line 34
    .line 35
    const/4 v8, 0x2

    .line 36
    invoke-direct {v3, v7, v8, v4, v5}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lcom/sun/jersey/api/client/ClientResponse$Status;->ACCEPTED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 40
    .line 41
    new-instance v4, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 42
    .line 43
    const/16 v5, 0xcb

    .line 44
    .line 45
    const-string v7, "Non-Authoritative Information"

    .line 46
    .line 47
    const-string v9, "NON_AUTHORITIVE_INFORMATION"

    .line 48
    .line 49
    const/4 v10, 0x3

    .line 50
    invoke-direct {v4, v9, v10, v5, v7}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v4, Lcom/sun/jersey/api/client/ClientResponse$Status;->NON_AUTHORITIVE_INFORMATION:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 54
    .line 55
    new-instance v5, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 56
    .line 57
    const/16 v7, 0xcc

    .line 58
    .line 59
    const-string v9, "No Content"

    .line 60
    .line 61
    const-string v11, "NO_CONTENT"

    .line 62
    .line 63
    const/4 v12, 0x4

    .line 64
    invoke-direct {v5, v11, v12, v7, v9}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    sput-object v5, Lcom/sun/jersey/api/client/ClientResponse$Status;->NO_CONTENT:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 68
    .line 69
    new-instance v7, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 70
    .line 71
    const/16 v9, 0xcd

    .line 72
    .line 73
    const-string v11, "Reset Content"

    .line 74
    .line 75
    const-string v13, "RESET_CONTENT"

    .line 76
    .line 77
    const/4 v14, 0x5

    .line 78
    invoke-direct {v7, v13, v14, v9, v11}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 79
    .line 80
    .line 81
    sput-object v7, Lcom/sun/jersey/api/client/ClientResponse$Status;->RESET_CONTENT:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 82
    .line 83
    new-instance v9, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 84
    .line 85
    const/16 v11, 0xce

    .line 86
    .line 87
    const-string v13, "Partial Content"

    .line 88
    .line 89
    const-string v15, "PARTIAL_CONTENT"

    .line 90
    .line 91
    const/4 v14, 0x6

    .line 92
    invoke-direct {v9, v15, v14, v11, v13}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v9, Lcom/sun/jersey/api/client/ClientResponse$Status;->PARTIAL_CONTENT:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 96
    .line 97
    new-instance v11, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 98
    .line 99
    const/16 v13, 0x12d

    .line 100
    .line 101
    const-string v15, "Moved Permanently"

    .line 102
    .line 103
    const-string v14, "MOVED_PERMANENTLY"

    .line 104
    .line 105
    const/4 v12, 0x7

    .line 106
    invoke-direct {v11, v14, v12, v13, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sput-object v11, Lcom/sun/jersey/api/client/ClientResponse$Status;->MOVED_PERMANENTLY:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 110
    .line 111
    new-instance v13, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 112
    .line 113
    const/16 v14, 0x12e

    .line 114
    .line 115
    const-string v15, "Found"

    .line 116
    .line 117
    const-string v12, "FOUND"

    .line 118
    .line 119
    const/16 v10, 0x8

    .line 120
    .line 121
    invoke-direct {v13, v12, v10, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 122
    .line 123
    .line 124
    sput-object v13, Lcom/sun/jersey/api/client/ClientResponse$Status;->FOUND:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 125
    .line 126
    new-instance v12, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 127
    .line 128
    const/16 v14, 0x12f

    .line 129
    .line 130
    const-string v15, "See Other"

    .line 131
    .line 132
    const-string v10, "SEE_OTHER"

    .line 133
    .line 134
    const/16 v8, 0x9

    .line 135
    .line 136
    invoke-direct {v12, v10, v8, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sput-object v12, Lcom/sun/jersey/api/client/ClientResponse$Status;->SEE_OTHER:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 140
    .line 141
    new-instance v10, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 142
    .line 143
    const/16 v14, 0x130

    .line 144
    .line 145
    const-string v15, "Not Modified"

    .line 146
    .line 147
    const-string v8, "NOT_MODIFIED"

    .line 148
    .line 149
    const/16 v6, 0xa

    .line 150
    .line 151
    invoke-direct {v10, v8, v6, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 152
    .line 153
    .line 154
    sput-object v10, Lcom/sun/jersey/api/client/ClientResponse$Status;->NOT_MODIFIED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 155
    .line 156
    new-instance v8, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 157
    .line 158
    const/16 v14, 0x131

    .line 159
    .line 160
    const-string v15, "Use Proxy"

    .line 161
    .line 162
    const-string v6, "USE_PROXY"

    .line 163
    .line 164
    const/16 v1, 0xb

    .line 165
    .line 166
    invoke-direct {v8, v6, v1, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 167
    .line 168
    .line 169
    sput-object v8, Lcom/sun/jersey/api/client/ClientResponse$Status;->USE_PROXY:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 170
    .line 171
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 172
    .line 173
    const/16 v14, 0x133

    .line 174
    .line 175
    const-string v15, "Temporary Redirect"

    .line 176
    .line 177
    const-string v1, "TEMPORARY_REDIRECT"

    .line 178
    .line 179
    move-object/from16 v16, v8

    .line 180
    .line 181
    const/16 v8, 0xc

    .line 182
    .line 183
    invoke-direct {v6, v1, v8, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 184
    .line 185
    .line 186
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->TEMPORARY_REDIRECT:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 187
    .line 188
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 189
    .line 190
    const/16 v14, 0x190

    .line 191
    .line 192
    const-string v15, "Bad Request"

    .line 193
    .line 194
    const-string v8, "BAD_REQUEST"

    .line 195
    .line 196
    move-object/from16 v17, v6

    .line 197
    .line 198
    const/16 v6, 0xd

    .line 199
    .line 200
    invoke-direct {v1, v8, v6, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 201
    .line 202
    .line 203
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->BAD_REQUEST:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 204
    .line 205
    new-instance v8, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 206
    .line 207
    const/16 v14, 0x191

    .line 208
    .line 209
    const-string v15, "Unauthorized"

    .line 210
    .line 211
    const-string v6, "UNAUTHORIZED"

    .line 212
    .line 213
    move-object/from16 v18, v1

    .line 214
    .line 215
    const/16 v1, 0xe

    .line 216
    .line 217
    invoke-direct {v8, v6, v1, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 218
    .line 219
    .line 220
    sput-object v8, Lcom/sun/jersey/api/client/ClientResponse$Status;->UNAUTHORIZED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 221
    .line 222
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 223
    .line 224
    const/16 v14, 0x192

    .line 225
    .line 226
    const-string v15, "Payment Required"

    .line 227
    .line 228
    const-string v1, "PAYMENT_REQUIRED"

    .line 229
    .line 230
    move-object/from16 v19, v8

    .line 231
    .line 232
    const/16 v8, 0xf

    .line 233
    .line 234
    invoke-direct {v6, v1, v8, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 235
    .line 236
    .line 237
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->PAYMENT_REQUIRED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 238
    .line 239
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 240
    .line 241
    const/16 v14, 0x193

    .line 242
    .line 243
    const-string v15, "Forbidden"

    .line 244
    .line 245
    const-string v8, "FORBIDDEN"

    .line 246
    .line 247
    move-object/from16 v20, v6

    .line 248
    .line 249
    const/16 v6, 0x10

    .line 250
    .line 251
    invoke-direct {v1, v8, v6, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 252
    .line 253
    .line 254
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->FORBIDDEN:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 255
    .line 256
    new-instance v8, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 257
    .line 258
    const/16 v14, 0x194

    .line 259
    .line 260
    const-string v15, "Not Found"

    .line 261
    .line 262
    const-string v6, "NOT_FOUND"

    .line 263
    .line 264
    move-object/from16 v21, v1

    .line 265
    .line 266
    const/16 v1, 0x11

    .line 267
    .line 268
    invoke-direct {v8, v6, v1, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 269
    .line 270
    .line 271
    sput-object v8, Lcom/sun/jersey/api/client/ClientResponse$Status;->NOT_FOUND:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 272
    .line 273
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 274
    .line 275
    const/16 v14, 0x195

    .line 276
    .line 277
    const-string v15, "Method Not Allowed"

    .line 278
    .line 279
    const-string v1, "METHOD_NOT_ALLOWED"

    .line 280
    .line 281
    move-object/from16 v22, v8

    .line 282
    .line 283
    const/16 v8, 0x12

    .line 284
    .line 285
    invoke-direct {v6, v1, v8, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 286
    .line 287
    .line 288
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->METHOD_NOT_ALLOWED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 289
    .line 290
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 291
    .line 292
    const/16 v14, 0x196

    .line 293
    .line 294
    const-string v15, "Not Acceptable"

    .line 295
    .line 296
    const-string v8, "NOT_ACCEPTABLE"

    .line 297
    .line 298
    move-object/from16 v23, v6

    .line 299
    .line 300
    const/16 v6, 0x13

    .line 301
    .line 302
    invoke-direct {v1, v8, v6, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 303
    .line 304
    .line 305
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->NOT_ACCEPTABLE:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 306
    .line 307
    new-instance v8, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 308
    .line 309
    const/16 v14, 0x197

    .line 310
    .line 311
    const-string v15, "Proxy Authentication Required"

    .line 312
    .line 313
    const-string v6, "PROXY_AUTHENTICATION_REQUIRED"

    .line 314
    .line 315
    move-object/from16 v24, v1

    .line 316
    .line 317
    const/16 v1, 0x14

    .line 318
    .line 319
    invoke-direct {v8, v6, v1, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 320
    .line 321
    .line 322
    sput-object v8, Lcom/sun/jersey/api/client/ClientResponse$Status;->PROXY_AUTHENTICATION_REQUIRED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 323
    .line 324
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 325
    .line 326
    const/16 v14, 0x198

    .line 327
    .line 328
    const-string v15, "Request Timeout"

    .line 329
    .line 330
    const-string v1, "REQUEST_TIMEOUT"

    .line 331
    .line 332
    move-object/from16 v25, v8

    .line 333
    .line 334
    const/16 v8, 0x15

    .line 335
    .line 336
    invoke-direct {v6, v1, v8, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 337
    .line 338
    .line 339
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->REQUEST_TIMEOUT:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 340
    .line 341
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 342
    .line 343
    const/16 v14, 0x199

    .line 344
    .line 345
    const-string v15, "Conflict"

    .line 346
    .line 347
    const-string v8, "CONFLICT"

    .line 348
    .line 349
    move-object/from16 v26, v6

    .line 350
    .line 351
    const/16 v6, 0x16

    .line 352
    .line 353
    invoke-direct {v1, v8, v6, v14, v15}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 354
    .line 355
    .line 356
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->CONFLICT:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 357
    .line 358
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 359
    .line 360
    const/16 v8, 0x19a

    .line 361
    .line 362
    const-string v14, "Gone"

    .line 363
    .line 364
    const-string v15, "GONE"

    .line 365
    .line 366
    move-object/from16 v27, v1

    .line 367
    .line 368
    const/16 v1, 0x17

    .line 369
    .line 370
    invoke-direct {v6, v15, v1, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 371
    .line 372
    .line 373
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->GONE:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 374
    .line 375
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 376
    .line 377
    const/16 v8, 0x19b

    .line 378
    .line 379
    const-string v14, "Length Required"

    .line 380
    .line 381
    const-string v15, "LENGTH_REQUIRED"

    .line 382
    .line 383
    move-object/from16 v28, v6

    .line 384
    .line 385
    const/16 v6, 0x18

    .line 386
    .line 387
    invoke-direct {v1, v15, v6, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 388
    .line 389
    .line 390
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->LENGTH_REQUIRED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 391
    .line 392
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 393
    .line 394
    const/16 v8, 0x19c

    .line 395
    .line 396
    const-string v14, "Precondition Failed"

    .line 397
    .line 398
    const-string v15, "PRECONDITION_FAILED"

    .line 399
    .line 400
    move-object/from16 v29, v1

    .line 401
    .line 402
    const/16 v1, 0x19

    .line 403
    .line 404
    invoke-direct {v6, v15, v1, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 405
    .line 406
    .line 407
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->PRECONDITION_FAILED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 408
    .line 409
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 410
    .line 411
    const/16 v8, 0x19d

    .line 412
    .line 413
    const-string v14, "Request Entity Too Large"

    .line 414
    .line 415
    const-string v15, "REQUEST_ENTITY_TOO_LARGE"

    .line 416
    .line 417
    move-object/from16 v30, v6

    .line 418
    .line 419
    const/16 v6, 0x1a

    .line 420
    .line 421
    invoke-direct {v1, v15, v6, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 422
    .line 423
    .line 424
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->REQUEST_ENTITY_TOO_LARGE:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 425
    .line 426
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 427
    .line 428
    const/16 v8, 0x19e

    .line 429
    .line 430
    const-string v14, "Request-URI Too Long"

    .line 431
    .line 432
    const-string v15, "REQUEST_URI_TOO_LONG"

    .line 433
    .line 434
    move-object/from16 v31, v1

    .line 435
    .line 436
    const/16 v1, 0x1b

    .line 437
    .line 438
    invoke-direct {v6, v15, v1, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 439
    .line 440
    .line 441
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->REQUEST_URI_TOO_LONG:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 442
    .line 443
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 444
    .line 445
    const/16 v8, 0x19f

    .line 446
    .line 447
    const-string v14, "Unsupported Media Type"

    .line 448
    .line 449
    const-string v15, "UNSUPPORTED_MEDIA_TYPE"

    .line 450
    .line 451
    move-object/from16 v32, v6

    .line 452
    .line 453
    const/16 v6, 0x1c

    .line 454
    .line 455
    invoke-direct {v1, v15, v6, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 456
    .line 457
    .line 458
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->UNSUPPORTED_MEDIA_TYPE:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 459
    .line 460
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 461
    .line 462
    const/16 v8, 0x1a0

    .line 463
    .line 464
    const-string v14, "Requested Range Not Satisfiable"

    .line 465
    .line 466
    const-string v15, "REQUESTED_RANGE_NOT_SATIFIABLE"

    .line 467
    .line 468
    move-object/from16 v33, v1

    .line 469
    .line 470
    const/16 v1, 0x1d

    .line 471
    .line 472
    invoke-direct {v6, v15, v1, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 473
    .line 474
    .line 475
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->REQUESTED_RANGE_NOT_SATIFIABLE:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 476
    .line 477
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 478
    .line 479
    const/16 v8, 0x1a1

    .line 480
    .line 481
    const-string v14, "Expectation Failed"

    .line 482
    .line 483
    const-string v15, "EXPECTATION_FAILED"

    .line 484
    .line 485
    move-object/from16 v34, v6

    .line 486
    .line 487
    const/16 v6, 0x1e

    .line 488
    .line 489
    invoke-direct {v1, v15, v6, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 490
    .line 491
    .line 492
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->EXPECTATION_FAILED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 493
    .line 494
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 495
    .line 496
    const/16 v8, 0x1f4

    .line 497
    .line 498
    const-string v14, "Internal Server Error"

    .line 499
    .line 500
    const-string v15, "INTERNAL_SERVER_ERROR"

    .line 501
    .line 502
    move-object/from16 v35, v1

    .line 503
    .line 504
    const/16 v1, 0x1f

    .line 505
    .line 506
    invoke-direct {v6, v15, v1, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 507
    .line 508
    .line 509
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->INTERNAL_SERVER_ERROR:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 510
    .line 511
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 512
    .line 513
    const/16 v8, 0x1f5

    .line 514
    .line 515
    const-string v14, "Not Implemented"

    .line 516
    .line 517
    const-string v15, "NOT_IMPLEMENTED"

    .line 518
    .line 519
    move-object/from16 v36, v6

    .line 520
    .line 521
    const/16 v6, 0x20

    .line 522
    .line 523
    invoke-direct {v1, v15, v6, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 524
    .line 525
    .line 526
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->NOT_IMPLEMENTED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 527
    .line 528
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 529
    .line 530
    const/16 v8, 0x1f6

    .line 531
    .line 532
    const-string v14, "Bad Gateway"

    .line 533
    .line 534
    const-string v15, "BAD_GATEWAY"

    .line 535
    .line 536
    move-object/from16 v37, v1

    .line 537
    .line 538
    const/16 v1, 0x21

    .line 539
    .line 540
    invoke-direct {v6, v15, v1, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 541
    .line 542
    .line 543
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->BAD_GATEWAY:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 544
    .line 545
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 546
    .line 547
    const/16 v8, 0x1f7

    .line 548
    .line 549
    const-string v14, "Service Unavailable"

    .line 550
    .line 551
    const-string v15, "SERVICE_UNAVAILABLE"

    .line 552
    .line 553
    move-object/from16 v38, v6

    .line 554
    .line 555
    const/16 v6, 0x22

    .line 556
    .line 557
    invoke-direct {v1, v15, v6, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 558
    .line 559
    .line 560
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->SERVICE_UNAVAILABLE:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 561
    .line 562
    new-instance v6, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 563
    .line 564
    const/16 v8, 0x1f8

    .line 565
    .line 566
    const-string v14, "Gateway Timeout"

    .line 567
    .line 568
    const-string v15, "GATEWAY_TIMEOUT"

    .line 569
    .line 570
    move-object/from16 v39, v1

    .line 571
    .line 572
    const/16 v1, 0x23

    .line 573
    .line 574
    invoke-direct {v6, v15, v1, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 575
    .line 576
    .line 577
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->GATEWAY_TIMEOUT:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 578
    .line 579
    new-instance v1, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 580
    .line 581
    const/16 v8, 0x1f9

    .line 582
    .line 583
    const-string v14, "HTTP Version Not Supported"

    .line 584
    .line 585
    const-string v15, "HTTP_VERSION_NOT_SUPPORTED"

    .line 586
    .line 587
    move-object/from16 v40, v6

    .line 588
    .line 589
    const/16 v6, 0x24

    .line 590
    .line 591
    invoke-direct {v1, v15, v6, v8, v14}, Lcom/sun/jersey/api/client/ClientResponse$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 592
    .line 593
    .line 594
    sput-object v1, Lcom/sun/jersey/api/client/ClientResponse$Status;->HTTP_VERSION_NOT_SUPPORTED:Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 595
    .line 596
    const/16 v6, 0x25

    .line 597
    .line 598
    new-array v6, v6, [Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 599
    .line 600
    const/4 v8, 0x0

    .line 601
    aput-object v0, v6, v8

    .line 602
    .line 603
    const/4 v0, 0x1

    .line 604
    aput-object v2, v6, v0

    .line 605
    .line 606
    const/4 v0, 0x2

    .line 607
    aput-object v3, v6, v0

    .line 608
    .line 609
    const/4 v0, 0x3

    .line 610
    aput-object v4, v6, v0

    .line 611
    .line 612
    const/4 v0, 0x4

    .line 613
    aput-object v5, v6, v0

    .line 614
    .line 615
    const/4 v0, 0x5

    .line 616
    aput-object v7, v6, v0

    .line 617
    .line 618
    const/4 v0, 0x6

    .line 619
    aput-object v9, v6, v0

    .line 620
    .line 621
    const/4 v0, 0x7

    .line 622
    aput-object v11, v6, v0

    .line 623
    .line 624
    const/16 v0, 0x8

    .line 625
    .line 626
    aput-object v13, v6, v0

    .line 627
    .line 628
    const/16 v0, 0x9

    .line 629
    .line 630
    aput-object v12, v6, v0

    .line 631
    .line 632
    const/16 v0, 0xa

    .line 633
    .line 634
    aput-object v10, v6, v0

    .line 635
    .line 636
    const/16 v0, 0xb

    .line 637
    .line 638
    aput-object v16, v6, v0

    .line 639
    .line 640
    const/16 v0, 0xc

    .line 641
    .line 642
    aput-object v17, v6, v0

    .line 643
    .line 644
    const/16 v0, 0xd

    .line 645
    .line 646
    aput-object v18, v6, v0

    .line 647
    .line 648
    const/16 v0, 0xe

    .line 649
    .line 650
    aput-object v19, v6, v0

    .line 651
    .line 652
    const/16 v0, 0xf

    .line 653
    .line 654
    aput-object v20, v6, v0

    .line 655
    .line 656
    const/16 v0, 0x10

    .line 657
    .line 658
    aput-object v21, v6, v0

    .line 659
    .line 660
    const/16 v0, 0x11

    .line 661
    .line 662
    aput-object v22, v6, v0

    .line 663
    .line 664
    const/16 v0, 0x12

    .line 665
    .line 666
    aput-object v23, v6, v0

    .line 667
    .line 668
    const/16 v0, 0x13

    .line 669
    .line 670
    aput-object v24, v6, v0

    .line 671
    .line 672
    const/16 v0, 0x14

    .line 673
    .line 674
    aput-object v25, v6, v0

    .line 675
    .line 676
    const/16 v0, 0x15

    .line 677
    .line 678
    aput-object v26, v6, v0

    .line 679
    .line 680
    const/16 v0, 0x16

    .line 681
    .line 682
    aput-object v27, v6, v0

    .line 683
    .line 684
    const/16 v0, 0x17

    .line 685
    .line 686
    aput-object v28, v6, v0

    .line 687
    .line 688
    const/16 v0, 0x18

    .line 689
    .line 690
    aput-object v29, v6, v0

    .line 691
    .line 692
    const/16 v0, 0x19

    .line 693
    .line 694
    aput-object v30, v6, v0

    .line 695
    .line 696
    const/16 v0, 0x1a

    .line 697
    .line 698
    aput-object v31, v6, v0

    .line 699
    .line 700
    const/16 v0, 0x1b

    .line 701
    .line 702
    aput-object v32, v6, v0

    .line 703
    .line 704
    const/16 v0, 0x1c

    .line 705
    .line 706
    aput-object v33, v6, v0

    .line 707
    .line 708
    const/16 v0, 0x1d

    .line 709
    .line 710
    aput-object v34, v6, v0

    .line 711
    .line 712
    const/16 v0, 0x1e

    .line 713
    .line 714
    aput-object v35, v6, v0

    .line 715
    .line 716
    const/16 v0, 0x1f

    .line 717
    .line 718
    aput-object v36, v6, v0

    .line 719
    .line 720
    const/16 v0, 0x20

    .line 721
    .line 722
    aput-object v37, v6, v0

    .line 723
    .line 724
    const/16 v0, 0x21

    .line 725
    .line 726
    aput-object v38, v6, v0

    .line 727
    .line 728
    const/16 v0, 0x22

    .line 729
    .line 730
    aput-object v39, v6, v0

    .line 731
    .line 732
    const/16 v0, 0x23

    .line 733
    .line 734
    aput-object v40, v6, v0

    .line 735
    .line 736
    const/16 v0, 0x24

    .line 737
    .line 738
    aput-object v1, v6, v0

    .line 739
    .line 740
    sput-object v6, Lcom/sun/jersey/api/client/ClientResponse$Status;->$VALUES:[Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 741
    .line 742
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->code:I

    .line 5
    .line 6
    iput-object p4, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->reason:Ljava/lang/String;

    .line 7
    .line 8
    div-int/lit8 p3, p3, 0x64

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    if-eq p3, p1, :cond_4

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    if-eq p3, p1, :cond_3

    .line 15
    .line 16
    const/4 p1, 0x3

    .line 17
    if-eq p3, p1, :cond_2

    .line 18
    .line 19
    const/4 p1, 0x4

    .line 20
    if-eq p3, p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x5

    .line 23
    if-eq p3, p1, :cond_0

    .line 24
    .line 25
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->OTHER:Ljavax/ws/rs/core/Response$Status$Family;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->SERVER_ERROR:Ljavax/ws/rs/core/Response$Status$Family;

    .line 31
    .line 32
    iput-object p1, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->CLIENT_ERROR:Ljavax/ws/rs/core/Response$Status$Family;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->REDIRECTION:Ljavax/ws/rs/core/Response$Status$Family;

    .line 41
    .line 42
    iput-object p1, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->SUCCESSFUL:Ljavax/ws/rs/core/Response$Status$Family;

    .line 46
    .line 47
    iput-object p1, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_4
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->INFORMATIONAL:Ljavax/ws/rs/core/Response$Status$Family;

    .line 51
    .line 52
    iput-object p1, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method public static fromStatusCode(I)Lcom/sun/jersey/api/client/ClientResponse$Status;
    .locals 5

    .line 1
    invoke-static {}, Lcom/sun/jersey/api/client/ClientResponse$Status;->values()[Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget v4, v3, Lcom/sun/jersey/api/client/ClientResponse$Status;->code:I

    .line 12
    .line 13
    if-ne v4, p0, :cond_0

    .line 14
    .line 15
    return-object v3

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/sun/jersey/api/client/ClientResponse$Status;
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/sun/jersey/api/client/ClientResponse$Status;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/api/client/ClientResponse$Status;->$VALUES:[Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/sun/jersey/api/client/ClientResponse$Status;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/sun/jersey/api/client/ClientResponse$Status;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getFamily()Ljavax/ws/rs/core/Response$Status$Family;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReasonPhrase()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/ClientResponse$Status;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getStatusCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->code:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/ClientResponse$Status;->reason:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
