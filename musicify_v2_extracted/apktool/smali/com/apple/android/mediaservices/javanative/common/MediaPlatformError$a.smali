.class public final enum Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum BadHTTPStatus:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseAPIMisuse:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseBusy:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseConstraintViolation:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseCorruption:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseCreateFunctionFailed:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseCreateModuleFailed:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseDataTooBig:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseDatatypeMismatch:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseDiskFull:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseFilePermissionsDenied:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseFilesystemError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseIOError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseInternalError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseLocked:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseNotADatabase:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseOperationAborted:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseOperationInterrupted:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseOutOfMemory:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseParameterOutOfRange:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabasePermissionDenied:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseReadonly:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseRowDoesNotExist:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseSQLError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseSchemaChanged:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseStatementNotAuthorized:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseUnableToLock:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseUnableToOpenFile:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseUnknownError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseUnmigratable:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum DatabaseVersionTooNew:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum FileNotFound:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum FileUnrecognizedFormat:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum HTTPRequestFailure:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum NoError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum Timeout:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

.field public static final enum Unknown:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;


# direct methods
.method static constructor <clinit>()V
    .locals 39

    .line 1
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 2
    .line 3
    const-string v0, "NoError"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->NoError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 12
    .line 13
    const-string v0, "Unknown"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v0, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v2, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->Unknown:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 20
    .line 21
    new-instance v3, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 22
    .line 23
    const-string v0, "FileNotFound"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v3, v0, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->FileNotFound:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 30
    .line 31
    new-instance v4, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 32
    .line 33
    const-string v0, "FileUnrecognizedFormat"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v4, v0, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v4, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->FileUnrecognizedFormat:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 40
    .line 41
    new-instance v5, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 42
    .line 43
    const-string v0, "Timeout"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v5, v0, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v5, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->Timeout:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 50
    .line 51
    new-instance v6, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 52
    .line 53
    const-string v0, "BadHTTPStatus"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v6, v0, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v6, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->BadHTTPStatus:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 60
    .line 61
    new-instance v7, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 62
    .line 63
    const-string v0, "HTTPRequestFailure"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v7, v0, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v7, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->HTTPRequestFailure:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 70
    .line 71
    new-instance v8, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 72
    .line 73
    const-string v0, "DatabaseFilePermissionsDenied"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v8, v0, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v8, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseFilePermissionsDenied:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 80
    .line 81
    new-instance v9, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 82
    .line 83
    const-string v0, "DatabaseSQLError"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    invoke-direct {v9, v0, v10}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v9, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseSQLError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 91
    .line 92
    new-instance v10, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 93
    .line 94
    const-string v0, "DatabaseInternalError"

    .line 95
    .line 96
    const/16 v11, 0x9

    .line 97
    .line 98
    invoke-direct {v10, v0, v11}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v10, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseInternalError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 102
    .line 103
    new-instance v11, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 104
    .line 105
    const-string v0, "DatabasePermissionDenied"

    .line 106
    .line 107
    const/16 v12, 0xa

    .line 108
    .line 109
    invoke-direct {v11, v0, v12}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    sput-object v11, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabasePermissionDenied:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 113
    .line 114
    new-instance v12, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 115
    .line 116
    const-string v0, "DatabaseOperationAborted"

    .line 117
    .line 118
    const/16 v13, 0xb

    .line 119
    .line 120
    invoke-direct {v12, v0, v13}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    sput-object v12, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseOperationAborted:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 124
    .line 125
    new-instance v13, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 126
    .line 127
    const-string v0, "DatabaseBusy"

    .line 128
    .line 129
    const/16 v14, 0xc

    .line 130
    .line 131
    invoke-direct {v13, v0, v14}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    sput-object v13, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseBusy:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 135
    .line 136
    new-instance v14, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 137
    .line 138
    const-string v0, "DatabaseLocked"

    .line 139
    .line 140
    const/16 v15, 0xd

    .line 141
    .line 142
    invoke-direct {v14, v0, v15}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 143
    .line 144
    .line 145
    sput-object v14, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseLocked:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 146
    .line 147
    new-instance v15, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 148
    .line 149
    const-string v0, "DatabaseOutOfMemory"

    .line 150
    .line 151
    move-object/from16 v16, v1

    .line 152
    .line 153
    const/16 v1, 0xe

    .line 154
    .line 155
    invoke-direct {v15, v0, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 156
    .line 157
    .line 158
    sput-object v15, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseOutOfMemory:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 159
    .line 160
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 161
    .line 162
    const-string v1, "DatabaseReadonly"

    .line 163
    .line 164
    move-object/from16 v17, v2

    .line 165
    .line 166
    const/16 v2, 0xf

    .line 167
    .line 168
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 169
    .line 170
    .line 171
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseReadonly:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 172
    .line 173
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 174
    .line 175
    const-string v2, "DatabaseOperationInterrupted"

    .line 176
    .line 177
    move-object/from16 v18, v0

    .line 178
    .line 179
    const/16 v0, 0x10

    .line 180
    .line 181
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 182
    .line 183
    .line 184
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseOperationInterrupted:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 185
    .line 186
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 187
    .line 188
    const-string v2, "DatabaseIOError"

    .line 189
    .line 190
    move-object/from16 v19, v1

    .line 191
    .line 192
    const/16 v1, 0x11

    .line 193
    .line 194
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 195
    .line 196
    .line 197
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseIOError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 198
    .line 199
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 200
    .line 201
    const-string v2, "DatabaseCorruption"

    .line 202
    .line 203
    move-object/from16 v20, v0

    .line 204
    .line 205
    const/16 v0, 0x12

    .line 206
    .line 207
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 208
    .line 209
    .line 210
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseCorruption:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 211
    .line 212
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 213
    .line 214
    const-string v2, "DatabaseFilesystemError"

    .line 215
    .line 216
    move-object/from16 v21, v1

    .line 217
    .line 218
    const/16 v1, 0x13

    .line 219
    .line 220
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 221
    .line 222
    .line 223
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseFilesystemError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 224
    .line 225
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 226
    .line 227
    const-string v2, "DatabaseDiskFull"

    .line 228
    .line 229
    move-object/from16 v22, v0

    .line 230
    .line 231
    const/16 v0, 0x14

    .line 232
    .line 233
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 234
    .line 235
    .line 236
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseDiskFull:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 237
    .line 238
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 239
    .line 240
    const-string v2, "DatabaseUnableToOpenFile"

    .line 241
    .line 242
    move-object/from16 v23, v1

    .line 243
    .line 244
    const/16 v1, 0x15

    .line 245
    .line 246
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 247
    .line 248
    .line 249
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseUnableToOpenFile:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 250
    .line 251
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 252
    .line 253
    const-string v2, "DatabaseUnableToLock"

    .line 254
    .line 255
    move-object/from16 v24, v0

    .line 256
    .line 257
    const/16 v0, 0x16

    .line 258
    .line 259
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 260
    .line 261
    .line 262
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseUnableToLock:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 263
    .line 264
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 265
    .line 266
    const-string v2, "DatabaseSchemaChanged"

    .line 267
    .line 268
    move-object/from16 v25, v1

    .line 269
    .line 270
    const/16 v1, 0x17

    .line 271
    .line 272
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 273
    .line 274
    .line 275
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseSchemaChanged:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 276
    .line 277
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 278
    .line 279
    const-string v2, "DatabaseDataTooBig"

    .line 280
    .line 281
    move-object/from16 v26, v0

    .line 282
    .line 283
    const/16 v0, 0x18

    .line 284
    .line 285
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 286
    .line 287
    .line 288
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseDataTooBig:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 289
    .line 290
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 291
    .line 292
    const-string v2, "DatabaseConstraintViolation"

    .line 293
    .line 294
    move-object/from16 v27, v1

    .line 295
    .line 296
    const/16 v1, 0x19

    .line 297
    .line 298
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 299
    .line 300
    .line 301
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseConstraintViolation:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 302
    .line 303
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 304
    .line 305
    const-string v2, "DatabaseDatatypeMismatch"

    .line 306
    .line 307
    move-object/from16 v28, v0

    .line 308
    .line 309
    const/16 v0, 0x1a

    .line 310
    .line 311
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 312
    .line 313
    .line 314
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseDatatypeMismatch:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 315
    .line 316
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 317
    .line 318
    const-string v2, "DatabaseAPIMisuse"

    .line 319
    .line 320
    move-object/from16 v29, v1

    .line 321
    .line 322
    const/16 v1, 0x1b

    .line 323
    .line 324
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 325
    .line 326
    .line 327
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseAPIMisuse:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 328
    .line 329
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 330
    .line 331
    const-string v2, "DatabaseStatementNotAuthorized"

    .line 332
    .line 333
    move-object/from16 v30, v0

    .line 334
    .line 335
    const/16 v0, 0x1c

    .line 336
    .line 337
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 338
    .line 339
    .line 340
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseStatementNotAuthorized:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 341
    .line 342
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 343
    .line 344
    const-string v2, "DatabaseParameterOutOfRange"

    .line 345
    .line 346
    move-object/from16 v31, v1

    .line 347
    .line 348
    const/16 v1, 0x1d

    .line 349
    .line 350
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 351
    .line 352
    .line 353
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseParameterOutOfRange:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 354
    .line 355
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 356
    .line 357
    const-string v2, "DatabaseNotADatabase"

    .line 358
    .line 359
    move-object/from16 v32, v0

    .line 360
    .line 361
    const/16 v0, 0x1e

    .line 362
    .line 363
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 364
    .line 365
    .line 366
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseNotADatabase:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 367
    .line 368
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 369
    .line 370
    const-string v2, "DatabaseCreateFunctionFailed"

    .line 371
    .line 372
    move-object/from16 v33, v1

    .line 373
    .line 374
    const/16 v1, 0x1f

    .line 375
    .line 376
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 377
    .line 378
    .line 379
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseCreateFunctionFailed:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 380
    .line 381
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 382
    .line 383
    const-string v2, "DatabaseCreateModuleFailed"

    .line 384
    .line 385
    move-object/from16 v34, v0

    .line 386
    .line 387
    const/16 v0, 0x20

    .line 388
    .line 389
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 390
    .line 391
    .line 392
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseCreateModuleFailed:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 393
    .line 394
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 395
    .line 396
    const-string v2, "DatabaseRowDoesNotExist"

    .line 397
    .line 398
    move-object/from16 v35, v1

    .line 399
    .line 400
    const/16 v1, 0x21

    .line 401
    .line 402
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 403
    .line 404
    .line 405
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseRowDoesNotExist:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 406
    .line 407
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 408
    .line 409
    const-string v2, "DatabaseVersionTooNew"

    .line 410
    .line 411
    move-object/from16 v36, v0

    .line 412
    .line 413
    const/16 v0, 0x22

    .line 414
    .line 415
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 416
    .line 417
    .line 418
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseVersionTooNew:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 419
    .line 420
    new-instance v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 421
    .line 422
    const-string v2, "DatabaseUnmigratable"

    .line 423
    .line 424
    move-object/from16 v37, v1

    .line 425
    .line 426
    const/16 v1, 0x23

    .line 427
    .line 428
    invoke-direct {v0, v2, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 429
    .line 430
    .line 431
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseUnmigratable:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 432
    .line 433
    new-instance v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 434
    .line 435
    const-string v2, "DatabaseUnknownError"

    .line 436
    .line 437
    move-object/from16 v38, v0

    .line 438
    .line 439
    const/16 v0, 0x24

    .line 440
    .line 441
    invoke-direct {v1, v2, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 442
    .line 443
    .line 444
    sput-object v1, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseUnknownError:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 445
    .line 446
    move-object/from16 v2, v17

    .line 447
    .line 448
    move-object/from16 v17, v19

    .line 449
    .line 450
    move-object/from16 v19, v21

    .line 451
    .line 452
    move-object/from16 v21, v23

    .line 453
    .line 454
    move-object/from16 v23, v25

    .line 455
    .line 456
    move-object/from16 v25, v27

    .line 457
    .line 458
    move-object/from16 v27, v29

    .line 459
    .line 460
    move-object/from16 v29, v31

    .line 461
    .line 462
    move-object/from16 v31, v33

    .line 463
    .line 464
    move-object/from16 v33, v35

    .line 465
    .line 466
    move-object/from16 v35, v37

    .line 467
    .line 468
    move-object/from16 v37, v1

    .line 469
    .line 470
    move-object/from16 v1, v16

    .line 471
    .line 472
    move-object/from16 v16, v18

    .line 473
    .line 474
    move-object/from16 v18, v20

    .line 475
    .line 476
    move-object/from16 v20, v22

    .line 477
    .line 478
    move-object/from16 v22, v24

    .line 479
    .line 480
    move-object/from16 v24, v26

    .line 481
    .line 482
    move-object/from16 v26, v28

    .line 483
    .line 484
    move-object/from16 v28, v30

    .line 485
    .line 486
    move-object/from16 v30, v32

    .line 487
    .line 488
    move-object/from16 v32, v34

    .line 489
    .line 490
    move-object/from16 v34, v36

    .line 491
    .line 492
    move-object/from16 v36, v38

    .line 493
    .line 494
    filled-new-array/range {v1 .. v37}, [Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 495
    .line 496
    .line 497
    move-result-object v0

    .line 498
    sput-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->$VALUES:[Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 499
    .line 500
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->$VALUES:[Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 8
    .line 9
    return-object v0
.end method
