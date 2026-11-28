.class public final enum Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceClientError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceDSIDInvalid:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceHTTPRedirection:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceItemIDInvalid:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceMultipleDatabasesFoundError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceNoPlaylistsFoundError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServicePinsFull:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceSagaAddComputerError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceServerError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceSessionAlreadyInitialized:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum CloudServiceSessionNotInitialized:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum FairPlayError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum ImportCancelled:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum ImportFileError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum ImportParsingFailure:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum ImportTrackNonexistent:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum InvalidEntity:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum InvalidEntityRevision:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum NoError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum OutOfBounds:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum ParseError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum Platform:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum Unimplemented:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

.field public static final enum Unknown:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;


# instance fields
.field private final errorType:I


# direct methods
.method static constructor <clinit>()V
    .locals 27

    .line 1
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 2
    .line 3
    const-string v0, "NoError"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->NoError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 12
    .line 13
    const-string v0, "Unknown"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v0, v3, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v2, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->Unknown:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 20
    .line 21
    new-instance v3, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 22
    .line 23
    const-string v0, "Unimplemented"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v3, v0, v4, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->Unimplemented:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 30
    .line 31
    new-instance v4, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 32
    .line 33
    const-string v0, "Platform"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v4, v0, v5, v5}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v4, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->Platform:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 40
    .line 41
    new-instance v5, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 42
    .line 43
    const-string v0, "ParseError"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v5, v0, v6, v6}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v5, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->ParseError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 50
    .line 51
    new-instance v6, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 52
    .line 53
    const-string v0, "FairPlayError"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v6, v0, v7, v7}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v6, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->FairPlayError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 60
    .line 61
    new-instance v7, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 62
    .line 63
    const-string v0, "OutOfBounds"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v7, v0, v8, v8}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v7, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->OutOfBounds:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 70
    .line 71
    new-instance v8, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 72
    .line 73
    const/16 v0, 0x64

    .line 74
    .line 75
    const-string v9, "ImportCancelled"

    .line 76
    .line 77
    const/4 v10, 0x7

    .line 78
    invoke-direct {v8, v9, v10, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    sput-object v8, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->ImportCancelled:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 82
    .line 83
    new-instance v9, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 84
    .line 85
    const/16 v0, 0x65

    .line 86
    .line 87
    const-string v10, "ImportParsingFailure"

    .line 88
    .line 89
    const/16 v11, 0x8

    .line 90
    .line 91
    invoke-direct {v9, v10, v11, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 92
    .line 93
    .line 94
    sput-object v9, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->ImportParsingFailure:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 95
    .line 96
    new-instance v10, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 97
    .line 98
    const/16 v0, 0x66

    .line 99
    .line 100
    const-string v11, "ImportFileError"

    .line 101
    .line 102
    const/16 v12, 0x9

    .line 103
    .line 104
    invoke-direct {v10, v11, v12, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 105
    .line 106
    .line 107
    sput-object v10, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->ImportFileError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 108
    .line 109
    new-instance v11, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 110
    .line 111
    const/16 v0, 0x67

    .line 112
    .line 113
    const-string v12, "ImportTrackNonexistent"

    .line 114
    .line 115
    const/16 v13, 0xa

    .line 116
    .line 117
    invoke-direct {v11, v12, v13, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 118
    .line 119
    .line 120
    sput-object v11, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->ImportTrackNonexistent:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 121
    .line 122
    new-instance v12, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 123
    .line 124
    const/16 v0, 0xc8

    .line 125
    .line 126
    const-string v13, "InvalidEntityRevision"

    .line 127
    .line 128
    const/16 v14, 0xb

    .line 129
    .line 130
    invoke-direct {v12, v13, v14, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 131
    .line 132
    .line 133
    sput-object v12, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->InvalidEntityRevision:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 134
    .line 135
    new-instance v13, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 136
    .line 137
    const/16 v0, 0xc9

    .line 138
    .line 139
    const-string v14, "InvalidEntity"

    .line 140
    .line 141
    const/16 v15, 0xc

    .line 142
    .line 143
    invoke-direct {v13, v14, v15, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 144
    .line 145
    .line 146
    sput-object v13, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->InvalidEntity:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 147
    .line 148
    new-instance v14, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 149
    .line 150
    const/16 v0, 0x12c

    .line 151
    .line 152
    const-string v15, "CloudServiceClientError"

    .line 153
    .line 154
    move-object/from16 v16, v1

    .line 155
    .line 156
    const/16 v1, 0xd

    .line 157
    .line 158
    invoke-direct {v14, v15, v1, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 159
    .line 160
    .line 161
    sput-object v14, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceClientError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 162
    .line 163
    new-instance v15, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 164
    .line 165
    const/16 v0, 0x12d

    .line 166
    .line 167
    const-string v1, "CloudServiceServerError"

    .line 168
    .line 169
    move-object/from16 v17, v2

    .line 170
    .line 171
    const/16 v2, 0xe

    .line 172
    .line 173
    invoke-direct {v15, v1, v2, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 174
    .line 175
    .line 176
    sput-object v15, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceServerError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 177
    .line 178
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 179
    .line 180
    const/16 v1, 0x12e

    .line 181
    .line 182
    const-string v2, "CloudServiceHTTPRedirection"

    .line 183
    .line 184
    move-object/from16 v18, v3

    .line 185
    .line 186
    const/16 v3, 0xf

    .line 187
    .line 188
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 189
    .line 190
    .line 191
    sput-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceHTTPRedirection:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 192
    .line 193
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 194
    .line 195
    const/16 v2, 0x12f

    .line 196
    .line 197
    const-string v3, "CloudServiceDSIDInvalid"

    .line 198
    .line 199
    move-object/from16 v19, v0

    .line 200
    .line 201
    const/16 v0, 0x10

    .line 202
    .line 203
    invoke-direct {v1, v3, v0, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 204
    .line 205
    .line 206
    sput-object v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceDSIDInvalid:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 207
    .line 208
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 209
    .line 210
    const/16 v2, 0x130

    .line 211
    .line 212
    const-string v3, "CloudServiceItemIDInvalid"

    .line 213
    .line 214
    move-object/from16 v20, v1

    .line 215
    .line 216
    const/16 v1, 0x11

    .line 217
    .line 218
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 219
    .line 220
    .line 221
    sput-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceItemIDInvalid:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 222
    .line 223
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 224
    .line 225
    const/16 v2, 0x131

    .line 226
    .line 227
    const-string v3, "CloudServiceSessionNotInitialized"

    .line 228
    .line 229
    move-object/from16 v21, v0

    .line 230
    .line 231
    const/16 v0, 0x12

    .line 232
    .line 233
    invoke-direct {v1, v3, v0, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 234
    .line 235
    .line 236
    sput-object v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceSessionNotInitialized:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 237
    .line 238
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 239
    .line 240
    const/16 v2, 0x132

    .line 241
    .line 242
    const-string v3, "CloudServiceSessionAlreadyInitialized"

    .line 243
    .line 244
    move-object/from16 v22, v1

    .line 245
    .line 246
    const/16 v1, 0x13

    .line 247
    .line 248
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 249
    .line 250
    .line 251
    sput-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceSessionAlreadyInitialized:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 252
    .line 253
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 254
    .line 255
    const/16 v2, 0x133

    .line 256
    .line 257
    const-string v3, "CloudServiceMultipleDatabasesFoundError"

    .line 258
    .line 259
    move-object/from16 v23, v0

    .line 260
    .line 261
    const/16 v0, 0x14

    .line 262
    .line 263
    invoke-direct {v1, v3, v0, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 264
    .line 265
    .line 266
    sput-object v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceMultipleDatabasesFoundError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 267
    .line 268
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 269
    .line 270
    const/16 v2, 0x134

    .line 271
    .line 272
    const-string v3, "CloudServiceNoPlaylistsFoundError"

    .line 273
    .line 274
    move-object/from16 v24, v1

    .line 275
    .line 276
    const/16 v1, 0x15

    .line 277
    .line 278
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 279
    .line 280
    .line 281
    sput-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceNoPlaylistsFoundError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 282
    .line 283
    new-instance v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 284
    .line 285
    const/16 v2, 0x135

    .line 286
    .line 287
    const-string v3, "CloudServiceSagaAddComputerError"

    .line 288
    .line 289
    move-object/from16 v25, v0

    .line 290
    .line 291
    const/16 v0, 0x16

    .line 292
    .line 293
    invoke-direct {v1, v3, v0, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 294
    .line 295
    .line 296
    sput-object v1, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServiceSagaAddComputerError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 297
    .line 298
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 299
    .line 300
    const/16 v2, 0x3c1

    .line 301
    .line 302
    const-string v3, "CloudServicePinsFull"

    .line 303
    .line 304
    move-object/from16 v26, v1

    .line 305
    .line 306
    const/16 v1, 0x17

    .line 307
    .line 308
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;-><init>(Ljava/lang/String;II)V

    .line 309
    .line 310
    .line 311
    sput-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->CloudServicePinsFull:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 312
    .line 313
    move-object/from16 v1, v16

    .line 314
    .line 315
    move-object/from16 v2, v17

    .line 316
    .line 317
    move-object/from16 v3, v18

    .line 318
    .line 319
    move-object/from16 v16, v19

    .line 320
    .line 321
    move-object/from16 v17, v20

    .line 322
    .line 323
    move-object/from16 v18, v21

    .line 324
    .line 325
    move-object/from16 v19, v22

    .line 326
    .line 327
    move-object/from16 v20, v23

    .line 328
    .line 329
    move-object/from16 v21, v24

    .line 330
    .line 331
    move-object/from16 v22, v25

    .line 332
    .line 333
    move-object/from16 v23, v26

    .line 334
    .line 335
    move-object/from16 v24, v0

    .line 336
    .line 337
    filled-new-array/range {v1 .. v24}, [Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    sput-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->$VALUES:[Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 342
    .line 343
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->errorType:I

    .line 5
    .line 6
    return-void
.end method

.method public static bridge synthetic a(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->errorType:I

    .line 2
    .line 3
    return p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->$VALUES:[Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;->errorType:I

    .line 2
    .line 3
    return p0
.end method
