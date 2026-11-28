.class public final enum Ljavax/ws/rs/core/Response$Status;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/core/Response$StatusType;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljavax/ws/rs/core/Response;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Status"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljavax/ws/rs/core/Response$Status$Family;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ljavax/ws/rs/core/Response$Status;",
        ">;",
        "Ljavax/ws/rs/core/Response$StatusType;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ljavax/ws/rs/core/Response$Status;

.field public static final enum ACCEPTED:Ljavax/ws/rs/core/Response$Status;

.field public static final enum BAD_REQUEST:Ljavax/ws/rs/core/Response$Status;

.field public static final enum CONFLICT:Ljavax/ws/rs/core/Response$Status;

.field public static final enum CREATED:Ljavax/ws/rs/core/Response$Status;

.field public static final enum FORBIDDEN:Ljavax/ws/rs/core/Response$Status;

.field public static final enum GONE:Ljavax/ws/rs/core/Response$Status;

.field public static final enum INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

.field public static final enum MOVED_PERMANENTLY:Ljavax/ws/rs/core/Response$Status;

.field public static final enum NOT_ACCEPTABLE:Ljavax/ws/rs/core/Response$Status;

.field public static final enum NOT_FOUND:Ljavax/ws/rs/core/Response$Status;

.field public static final enum NOT_MODIFIED:Ljavax/ws/rs/core/Response$Status;

.field public static final enum NO_CONTENT:Ljavax/ws/rs/core/Response$Status;

.field public static final enum OK:Ljavax/ws/rs/core/Response$Status;

.field public static final enum PRECONDITION_FAILED:Ljavax/ws/rs/core/Response$Status;

.field public static final enum SEE_OTHER:Ljavax/ws/rs/core/Response$Status;

.field public static final enum SERVICE_UNAVAILABLE:Ljavax/ws/rs/core/Response$Status;

.field public static final enum TEMPORARY_REDIRECT:Ljavax/ws/rs/core/Response$Status;

.field public static final enum UNAUTHORIZED:Ljavax/ws/rs/core/Response$Status;

.field public static final enum UNSUPPORTED_MEDIA_TYPE:Ljavax/ws/rs/core/Response$Status;


# instance fields
.field private final code:I

.field private family:Ljavax/ws/rs/core/Response$Status$Family;

.field private final reason:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 23

    .line 1
    new-instance v0, Ljavax/ws/rs/core/Response$Status;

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
    invoke-direct {v0, v3, v1, v2, v3}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Ljavax/ws/rs/core/Response$Status;->OK:Ljavax/ws/rs/core/Response$Status;

    .line 12
    .line 13
    new-instance v2, Ljavax/ws/rs/core/Response$Status;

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
    invoke-direct {v2, v5, v6, v3, v4}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sput-object v2, Ljavax/ws/rs/core/Response$Status;->CREATED:Ljavax/ws/rs/core/Response$Status;

    .line 26
    .line 27
    new-instance v3, Ljavax/ws/rs/core/Response$Status;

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
    invoke-direct {v3, v7, v8, v4, v5}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Ljavax/ws/rs/core/Response$Status;->ACCEPTED:Ljavax/ws/rs/core/Response$Status;

    .line 40
    .line 41
    new-instance v4, Ljavax/ws/rs/core/Response$Status;

    .line 42
    .line 43
    const/16 v5, 0xcc

    .line 44
    .line 45
    const-string v7, "No Content"

    .line 46
    .line 47
    const-string v9, "NO_CONTENT"

    .line 48
    .line 49
    const/4 v10, 0x3

    .line 50
    invoke-direct {v4, v9, v10, v5, v7}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sput-object v4, Ljavax/ws/rs/core/Response$Status;->NO_CONTENT:Ljavax/ws/rs/core/Response$Status;

    .line 54
    .line 55
    new-instance v5, Ljavax/ws/rs/core/Response$Status;

    .line 56
    .line 57
    const/16 v7, 0x12d

    .line 58
    .line 59
    const-string v9, "Moved Permanently"

    .line 60
    .line 61
    const-string v11, "MOVED_PERMANENTLY"

    .line 62
    .line 63
    const/4 v12, 0x4

    .line 64
    invoke-direct {v5, v11, v12, v7, v9}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 65
    .line 66
    .line 67
    sput-object v5, Ljavax/ws/rs/core/Response$Status;->MOVED_PERMANENTLY:Ljavax/ws/rs/core/Response$Status;

    .line 68
    .line 69
    new-instance v7, Ljavax/ws/rs/core/Response$Status;

    .line 70
    .line 71
    const/16 v9, 0x12f

    .line 72
    .line 73
    const-string v11, "See Other"

    .line 74
    .line 75
    const-string v13, "SEE_OTHER"

    .line 76
    .line 77
    const/4 v14, 0x5

    .line 78
    invoke-direct {v7, v13, v14, v9, v11}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 79
    .line 80
    .line 81
    sput-object v7, Ljavax/ws/rs/core/Response$Status;->SEE_OTHER:Ljavax/ws/rs/core/Response$Status;

    .line 82
    .line 83
    new-instance v9, Ljavax/ws/rs/core/Response$Status;

    .line 84
    .line 85
    const/16 v11, 0x130

    .line 86
    .line 87
    const-string v13, "Not Modified"

    .line 88
    .line 89
    const-string v15, "NOT_MODIFIED"

    .line 90
    .line 91
    const/4 v14, 0x6

    .line 92
    invoke-direct {v9, v15, v14, v11, v13}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v9, Ljavax/ws/rs/core/Response$Status;->NOT_MODIFIED:Ljavax/ws/rs/core/Response$Status;

    .line 96
    .line 97
    new-instance v11, Ljavax/ws/rs/core/Response$Status;

    .line 98
    .line 99
    const/16 v13, 0x133

    .line 100
    .line 101
    const-string v15, "Temporary Redirect"

    .line 102
    .line 103
    const-string v14, "TEMPORARY_REDIRECT"

    .line 104
    .line 105
    const/4 v12, 0x7

    .line 106
    invoke-direct {v11, v14, v12, v13, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sput-object v11, Ljavax/ws/rs/core/Response$Status;->TEMPORARY_REDIRECT:Ljavax/ws/rs/core/Response$Status;

    .line 110
    .line 111
    new-instance v13, Ljavax/ws/rs/core/Response$Status;

    .line 112
    .line 113
    const/16 v14, 0x190

    .line 114
    .line 115
    const-string v15, "Bad Request"

    .line 116
    .line 117
    const-string v12, "BAD_REQUEST"

    .line 118
    .line 119
    const/16 v10, 0x8

    .line 120
    .line 121
    invoke-direct {v13, v12, v10, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 122
    .line 123
    .line 124
    sput-object v13, Ljavax/ws/rs/core/Response$Status;->BAD_REQUEST:Ljavax/ws/rs/core/Response$Status;

    .line 125
    .line 126
    new-instance v12, Ljavax/ws/rs/core/Response$Status;

    .line 127
    .line 128
    const/16 v14, 0x191

    .line 129
    .line 130
    const-string v15, "Unauthorized"

    .line 131
    .line 132
    const-string v10, "UNAUTHORIZED"

    .line 133
    .line 134
    const/16 v8, 0x9

    .line 135
    .line 136
    invoke-direct {v12, v10, v8, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sput-object v12, Ljavax/ws/rs/core/Response$Status;->UNAUTHORIZED:Ljavax/ws/rs/core/Response$Status;

    .line 140
    .line 141
    new-instance v10, Ljavax/ws/rs/core/Response$Status;

    .line 142
    .line 143
    const/16 v14, 0x193

    .line 144
    .line 145
    const-string v15, "Forbidden"

    .line 146
    .line 147
    const-string v8, "FORBIDDEN"

    .line 148
    .line 149
    const/16 v6, 0xa

    .line 150
    .line 151
    invoke-direct {v10, v8, v6, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 152
    .line 153
    .line 154
    sput-object v10, Ljavax/ws/rs/core/Response$Status;->FORBIDDEN:Ljavax/ws/rs/core/Response$Status;

    .line 155
    .line 156
    new-instance v8, Ljavax/ws/rs/core/Response$Status;

    .line 157
    .line 158
    const/16 v14, 0x194

    .line 159
    .line 160
    const-string v15, "Not Found"

    .line 161
    .line 162
    const-string v6, "NOT_FOUND"

    .line 163
    .line 164
    const/16 v1, 0xb

    .line 165
    .line 166
    invoke-direct {v8, v6, v1, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 167
    .line 168
    .line 169
    sput-object v8, Ljavax/ws/rs/core/Response$Status;->NOT_FOUND:Ljavax/ws/rs/core/Response$Status;

    .line 170
    .line 171
    new-instance v6, Ljavax/ws/rs/core/Response$Status;

    .line 172
    .line 173
    const/16 v14, 0x196

    .line 174
    .line 175
    const-string v15, "Not Acceptable"

    .line 176
    .line 177
    const-string v1, "NOT_ACCEPTABLE"

    .line 178
    .line 179
    move-object/from16 v16, v8

    .line 180
    .line 181
    const/16 v8, 0xc

    .line 182
    .line 183
    invoke-direct {v6, v1, v8, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 184
    .line 185
    .line 186
    sput-object v6, Ljavax/ws/rs/core/Response$Status;->NOT_ACCEPTABLE:Ljavax/ws/rs/core/Response$Status;

    .line 187
    .line 188
    new-instance v1, Ljavax/ws/rs/core/Response$Status;

    .line 189
    .line 190
    const/16 v14, 0x199

    .line 191
    .line 192
    const-string v15, "Conflict"

    .line 193
    .line 194
    const-string v8, "CONFLICT"

    .line 195
    .line 196
    move-object/from16 v17, v6

    .line 197
    .line 198
    const/16 v6, 0xd

    .line 199
    .line 200
    invoke-direct {v1, v8, v6, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 201
    .line 202
    .line 203
    sput-object v1, Ljavax/ws/rs/core/Response$Status;->CONFLICT:Ljavax/ws/rs/core/Response$Status;

    .line 204
    .line 205
    new-instance v8, Ljavax/ws/rs/core/Response$Status;

    .line 206
    .line 207
    const/16 v14, 0x19a

    .line 208
    .line 209
    const-string v15, "Gone"

    .line 210
    .line 211
    const-string v6, "GONE"

    .line 212
    .line 213
    move-object/from16 v18, v1

    .line 214
    .line 215
    const/16 v1, 0xe

    .line 216
    .line 217
    invoke-direct {v8, v6, v1, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 218
    .line 219
    .line 220
    sput-object v8, Ljavax/ws/rs/core/Response$Status;->GONE:Ljavax/ws/rs/core/Response$Status;

    .line 221
    .line 222
    new-instance v6, Ljavax/ws/rs/core/Response$Status;

    .line 223
    .line 224
    const/16 v14, 0x19c

    .line 225
    .line 226
    const-string v15, "Precondition Failed"

    .line 227
    .line 228
    const-string v1, "PRECONDITION_FAILED"

    .line 229
    .line 230
    move-object/from16 v19, v8

    .line 231
    .line 232
    const/16 v8, 0xf

    .line 233
    .line 234
    invoke-direct {v6, v1, v8, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 235
    .line 236
    .line 237
    sput-object v6, Ljavax/ws/rs/core/Response$Status;->PRECONDITION_FAILED:Ljavax/ws/rs/core/Response$Status;

    .line 238
    .line 239
    new-instance v1, Ljavax/ws/rs/core/Response$Status;

    .line 240
    .line 241
    const/16 v14, 0x19f

    .line 242
    .line 243
    const-string v15, "Unsupported Media Type"

    .line 244
    .line 245
    const-string v8, "UNSUPPORTED_MEDIA_TYPE"

    .line 246
    .line 247
    move-object/from16 v20, v6

    .line 248
    .line 249
    const/16 v6, 0x10

    .line 250
    .line 251
    invoke-direct {v1, v8, v6, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 252
    .line 253
    .line 254
    sput-object v1, Ljavax/ws/rs/core/Response$Status;->UNSUPPORTED_MEDIA_TYPE:Ljavax/ws/rs/core/Response$Status;

    .line 255
    .line 256
    new-instance v8, Ljavax/ws/rs/core/Response$Status;

    .line 257
    .line 258
    const/16 v14, 0x1f4

    .line 259
    .line 260
    const-string v15, "Internal Server Error"

    .line 261
    .line 262
    const-string v6, "INTERNAL_SERVER_ERROR"

    .line 263
    .line 264
    move-object/from16 v21, v1

    .line 265
    .line 266
    const/16 v1, 0x11

    .line 267
    .line 268
    invoke-direct {v8, v6, v1, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 269
    .line 270
    .line 271
    sput-object v8, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    .line 272
    .line 273
    new-instance v6, Ljavax/ws/rs/core/Response$Status;

    .line 274
    .line 275
    const/16 v14, 0x1f7

    .line 276
    .line 277
    const-string v15, "Service Unavailable"

    .line 278
    .line 279
    const-string v1, "SERVICE_UNAVAILABLE"

    .line 280
    .line 281
    move-object/from16 v22, v8

    .line 282
    .line 283
    const/16 v8, 0x12

    .line 284
    .line 285
    invoke-direct {v6, v1, v8, v14, v15}, Ljavax/ws/rs/core/Response$Status;-><init>(Ljava/lang/String;IILjava/lang/String;)V

    .line 286
    .line 287
    .line 288
    sput-object v6, Ljavax/ws/rs/core/Response$Status;->SERVICE_UNAVAILABLE:Ljavax/ws/rs/core/Response$Status;

    .line 289
    .line 290
    const/16 v1, 0x13

    .line 291
    .line 292
    new-array v1, v1, [Ljavax/ws/rs/core/Response$Status;

    .line 293
    .line 294
    const/4 v14, 0x0

    .line 295
    aput-object v0, v1, v14

    .line 296
    .line 297
    const/4 v0, 0x1

    .line 298
    aput-object v2, v1, v0

    .line 299
    .line 300
    const/4 v0, 0x2

    .line 301
    aput-object v3, v1, v0

    .line 302
    .line 303
    const/4 v0, 0x3

    .line 304
    aput-object v4, v1, v0

    .line 305
    .line 306
    const/4 v0, 0x4

    .line 307
    aput-object v5, v1, v0

    .line 308
    .line 309
    const/4 v0, 0x5

    .line 310
    aput-object v7, v1, v0

    .line 311
    .line 312
    const/4 v0, 0x6

    .line 313
    aput-object v9, v1, v0

    .line 314
    .line 315
    const/4 v0, 0x7

    .line 316
    aput-object v11, v1, v0

    .line 317
    .line 318
    const/16 v0, 0x8

    .line 319
    .line 320
    aput-object v13, v1, v0

    .line 321
    .line 322
    const/16 v0, 0x9

    .line 323
    .line 324
    aput-object v12, v1, v0

    .line 325
    .line 326
    const/16 v0, 0xa

    .line 327
    .line 328
    aput-object v10, v1, v0

    .line 329
    .line 330
    const/16 v0, 0xb

    .line 331
    .line 332
    aput-object v16, v1, v0

    .line 333
    .line 334
    const/16 v0, 0xc

    .line 335
    .line 336
    aput-object v17, v1, v0

    .line 337
    .line 338
    const/16 v0, 0xd

    .line 339
    .line 340
    aput-object v18, v1, v0

    .line 341
    .line 342
    const/16 v0, 0xe

    .line 343
    .line 344
    aput-object v19, v1, v0

    .line 345
    .line 346
    const/16 v0, 0xf

    .line 347
    .line 348
    aput-object v20, v1, v0

    .line 349
    .line 350
    const/16 v0, 0x10

    .line 351
    .line 352
    aput-object v21, v1, v0

    .line 353
    .line 354
    const/16 v0, 0x11

    .line 355
    .line 356
    aput-object v22, v1, v0

    .line 357
    .line 358
    aput-object v6, v1, v8

    .line 359
    .line 360
    sput-object v1, Ljavax/ws/rs/core/Response$Status;->$VALUES:[Ljavax/ws/rs/core/Response$Status;

    .line 361
    .line 362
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
    iput p3, p0, Ljavax/ws/rs/core/Response$Status;->code:I

    .line 5
    .line 6
    iput-object p4, p0, Ljavax/ws/rs/core/Response$Status;->reason:Ljava/lang/String;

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
    iput-object p1, p0, Ljavax/ws/rs/core/Response$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->SERVER_ERROR:Ljavax/ws/rs/core/Response$Status$Family;

    .line 31
    .line 32
    iput-object p1, p0, Ljavax/ws/rs/core/Response$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->CLIENT_ERROR:Ljavax/ws/rs/core/Response$Status$Family;

    .line 36
    .line 37
    iput-object p1, p0, Ljavax/ws/rs/core/Response$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->REDIRECTION:Ljavax/ws/rs/core/Response$Status$Family;

    .line 41
    .line 42
    iput-object p1, p0, Ljavax/ws/rs/core/Response$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->SUCCESSFUL:Ljavax/ws/rs/core/Response$Status$Family;

    .line 46
    .line 47
    iput-object p1, p0, Ljavax/ws/rs/core/Response$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_4
    sget-object p1, Ljavax/ws/rs/core/Response$Status$Family;->INFORMATIONAL:Ljavax/ws/rs/core/Response$Status$Family;

    .line 51
    .line 52
    iput-object p1, p0, Ljavax/ws/rs/core/Response$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method public static fromStatusCode(I)Ljavax/ws/rs/core/Response$Status;
    .locals 5

    .line 1
    invoke-static {}, Ljavax/ws/rs/core/Response$Status;->values()[Ljavax/ws/rs/core/Response$Status;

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
    iget v4, v3, Ljavax/ws/rs/core/Response$Status;->code:I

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

.method public static valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/Response$Status;
    .locals 1

    .line 1
    const-class v0, Ljavax/ws/rs/core/Response$Status;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljavax/ws/rs/core/Response$Status;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Ljavax/ws/rs/core/Response$Status;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/Response$Status;->$VALUES:[Ljavax/ws/rs/core/Response$Status;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljavax/ws/rs/core/Response$Status;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ljavax/ws/rs/core/Response$Status;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getFamily()Ljavax/ws/rs/core/Response$Status$Family;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/Response$Status;->family:Ljavax/ws/rs/core/Response$Status$Family;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReasonPhrase()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljavax/ws/rs/core/Response$Status;->toString()Ljava/lang/String;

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
    iget v0, p0, Ljavax/ws/rs/core/Response$Status;->code:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/Response$Status;->reason:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
