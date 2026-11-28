.class public final enum Lc3/i;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Landroidx/glance/appwidget/protobuf/z$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc3/i;",
        ">;",
        "Landroidx/glance/appwidget/protobuf/z$a;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lc3/i;

.field public static final enum ANDROID_REMOTE_VIEWS:Lc3/i;

.field public static final ANDROID_REMOTE_VIEWS_VALUE:I = 0xb

.field public static final enum BOX:Lc3/i;

.field public static final BOX_VALUE:I = 0x3

.field public static final enum BUTTON:Lc3/i;

.field public static final BUTTON_VALUE:I = 0x8

.field public static final enum CHECK_BOX:Lc3/i;

.field public static final CHECK_BOX_VALUE:I = 0x7

.field public static final enum CIRCULAR_PROGRESS_INDICATOR:Lc3/i;

.field public static final CIRCULAR_PROGRESS_INDICATOR_VALUE:I = 0xf

.field public static final enum COLUMN:Lc3/i;

.field public static final COLUMN_VALUE:I = 0x2

.field public static final enum IMAGE:Lc3/i;

.field public static final IMAGE_VALUE:I = 0xd

.field public static final enum LAZY_COLUMN:Lc3/i;

.field public static final LAZY_COLUMN_VALUE:I = 0x5

.field public static final enum LAZY_VERTICAL_GRID:Lc3/i;

.field public static final LAZY_VERTICAL_GRID_VALUE:I = 0x10

.field public static final enum LINEAR_PROGRESS_INDICATOR:Lc3/i;

.field public static final LINEAR_PROGRESS_INDICATOR_VALUE:I = 0xe

.field public static final enum LIST_ITEM:Lc3/i;

.field public static final LIST_ITEM_VALUE:I = 0x6

.field public static final enum RADIO_BUTTON:Lc3/i;

.field public static final RADIO_BUTTON_VALUE:I = 0x13

.field public static final enum RADIO_COLUMN:Lc3/i;

.field public static final RADIO_COLUMN_VALUE:I = 0x15

.field public static final enum RADIO_GROUP:Lc3/i;

.field public static final RADIO_GROUP_VALUE:I = 0x12

.field public static final enum RADIO_ROW:Lc3/i;

.field public static final RADIO_ROW_VALUE:I = 0x14

.field public static final enum REMOTE_VIEWS_ROOT:Lc3/i;

.field public static final REMOTE_VIEWS_ROOT_VALUE:I = 0xc

.field public static final enum ROW:Lc3/i;

.field public static final ROW_VALUE:I = 0x1

.field public static final enum SIZE_BOX:Lc3/i;

.field public static final SIZE_BOX_VALUE:I = 0x16

.field public static final enum SPACER:Lc3/i;

.field public static final SPACER_VALUE:I = 0x9

.field public static final enum SWITCH:Lc3/i;

.field public static final SWITCH_VALUE:I = 0xa

.field public static final enum TEXT:Lc3/i;

.field public static final TEXT_VALUE:I = 0x4

.field public static final enum UNKNOWN_TYPE:Lc3/i;

.field public static final UNKNOWN_TYPE_VALUE:I = 0x0

.field public static final enum UNRECOGNIZED:Lc3/i;

.field public static final enum VERTICAL_GRID_ITEM:Lc3/i;

.field public static final VERTICAL_GRID_ITEM_VALUE:I = 0x11

.field private static final internalValueMap:Landroidx/glance/appwidget/protobuf/z$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/z$b<",
            "Lc3/i;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 27

    .line 1
    new-instance v1, Lc3/i;

    .line 2
    .line 3
    const-string v0, "UNKNOWN_TYPE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2, v2}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v1, Lc3/i;->UNKNOWN_TYPE:Lc3/i;

    .line 10
    .line 11
    new-instance v2, Lc3/i;

    .line 12
    .line 13
    const-string v0, "ROW"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v0, v3, v3}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v2, Lc3/i;->ROW:Lc3/i;

    .line 20
    .line 21
    new-instance v3, Lc3/i;

    .line 22
    .line 23
    const-string v0, "COLUMN"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v3, v0, v4, v4}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Lc3/i;->COLUMN:Lc3/i;

    .line 30
    .line 31
    new-instance v4, Lc3/i;

    .line 32
    .line 33
    const-string v0, "BOX"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v4, v0, v5, v5}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v4, Lc3/i;->BOX:Lc3/i;

    .line 40
    .line 41
    new-instance v5, Lc3/i;

    .line 42
    .line 43
    const-string v0, "TEXT"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v5, v0, v6, v6}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v5, Lc3/i;->TEXT:Lc3/i;

    .line 50
    .line 51
    new-instance v6, Lc3/i;

    .line 52
    .line 53
    const-string v0, "LAZY_COLUMN"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v6, v0, v7, v7}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v6, Lc3/i;->LAZY_COLUMN:Lc3/i;

    .line 60
    .line 61
    new-instance v7, Lc3/i;

    .line 62
    .line 63
    const-string v0, "LIST_ITEM"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v7, v0, v8, v8}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v7, Lc3/i;->LIST_ITEM:Lc3/i;

    .line 70
    .line 71
    new-instance v8, Lc3/i;

    .line 72
    .line 73
    const-string v0, "CHECK_BOX"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v8, v0, v9, v9}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v8, Lc3/i;->CHECK_BOX:Lc3/i;

    .line 80
    .line 81
    new-instance v9, Lc3/i;

    .line 82
    .line 83
    const-string v0, "BUTTON"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    invoke-direct {v9, v0, v10, v10}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v9, Lc3/i;->BUTTON:Lc3/i;

    .line 91
    .line 92
    new-instance v10, Lc3/i;

    .line 93
    .line 94
    const-string v0, "SPACER"

    .line 95
    .line 96
    const/16 v11, 0x9

    .line 97
    .line 98
    invoke-direct {v10, v0, v11, v11}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 99
    .line 100
    .line 101
    sput-object v10, Lc3/i;->SPACER:Lc3/i;

    .line 102
    .line 103
    new-instance v11, Lc3/i;

    .line 104
    .line 105
    const-string v0, "SWITCH"

    .line 106
    .line 107
    const/16 v12, 0xa

    .line 108
    .line 109
    invoke-direct {v11, v0, v12, v12}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 110
    .line 111
    .line 112
    sput-object v11, Lc3/i;->SWITCH:Lc3/i;

    .line 113
    .line 114
    new-instance v12, Lc3/i;

    .line 115
    .line 116
    const-string v0, "ANDROID_REMOTE_VIEWS"

    .line 117
    .line 118
    const/16 v13, 0xb

    .line 119
    .line 120
    invoke-direct {v12, v0, v13, v13}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 121
    .line 122
    .line 123
    sput-object v12, Lc3/i;->ANDROID_REMOTE_VIEWS:Lc3/i;

    .line 124
    .line 125
    new-instance v13, Lc3/i;

    .line 126
    .line 127
    const-string v0, "REMOTE_VIEWS_ROOT"

    .line 128
    .line 129
    const/16 v14, 0xc

    .line 130
    .line 131
    invoke-direct {v13, v0, v14, v14}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    sput-object v13, Lc3/i;->REMOTE_VIEWS_ROOT:Lc3/i;

    .line 135
    .line 136
    new-instance v14, Lc3/i;

    .line 137
    .line 138
    const-string v0, "IMAGE"

    .line 139
    .line 140
    const/16 v15, 0xd

    .line 141
    .line 142
    invoke-direct {v14, v0, v15, v15}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 143
    .line 144
    .line 145
    sput-object v14, Lc3/i;->IMAGE:Lc3/i;

    .line 146
    .line 147
    new-instance v15, Lc3/i;

    .line 148
    .line 149
    const-string v0, "LINEAR_PROGRESS_INDICATOR"

    .line 150
    .line 151
    move-object/from16 v16, v1

    .line 152
    .line 153
    const/16 v1, 0xe

    .line 154
    .line 155
    invoke-direct {v15, v0, v1, v1}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 156
    .line 157
    .line 158
    sput-object v15, Lc3/i;->LINEAR_PROGRESS_INDICATOR:Lc3/i;

    .line 159
    .line 160
    new-instance v0, Lc3/i;

    .line 161
    .line 162
    const-string v1, "CIRCULAR_PROGRESS_INDICATOR"

    .line 163
    .line 164
    move-object/from16 v17, v2

    .line 165
    .line 166
    const/16 v2, 0xf

    .line 167
    .line 168
    invoke-direct {v0, v1, v2, v2}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 169
    .line 170
    .line 171
    sput-object v0, Lc3/i;->CIRCULAR_PROGRESS_INDICATOR:Lc3/i;

    .line 172
    .line 173
    new-instance v1, Lc3/i;

    .line 174
    .line 175
    const-string v2, "LAZY_VERTICAL_GRID"

    .line 176
    .line 177
    move-object/from16 v18, v0

    .line 178
    .line 179
    const/16 v0, 0x10

    .line 180
    .line 181
    invoke-direct {v1, v2, v0, v0}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 182
    .line 183
    .line 184
    sput-object v1, Lc3/i;->LAZY_VERTICAL_GRID:Lc3/i;

    .line 185
    .line 186
    new-instance v0, Lc3/i;

    .line 187
    .line 188
    const-string v2, "VERTICAL_GRID_ITEM"

    .line 189
    .line 190
    move-object/from16 v19, v1

    .line 191
    .line 192
    const/16 v1, 0x11

    .line 193
    .line 194
    invoke-direct {v0, v2, v1, v1}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 195
    .line 196
    .line 197
    sput-object v0, Lc3/i;->VERTICAL_GRID_ITEM:Lc3/i;

    .line 198
    .line 199
    new-instance v1, Lc3/i;

    .line 200
    .line 201
    const-string v2, "RADIO_GROUP"

    .line 202
    .line 203
    move-object/from16 v20, v0

    .line 204
    .line 205
    const/16 v0, 0x12

    .line 206
    .line 207
    invoke-direct {v1, v2, v0, v0}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 208
    .line 209
    .line 210
    sput-object v1, Lc3/i;->RADIO_GROUP:Lc3/i;

    .line 211
    .line 212
    new-instance v0, Lc3/i;

    .line 213
    .line 214
    const-string v2, "RADIO_BUTTON"

    .line 215
    .line 216
    move-object/from16 v21, v1

    .line 217
    .line 218
    const/16 v1, 0x13

    .line 219
    .line 220
    invoke-direct {v0, v2, v1, v1}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 221
    .line 222
    .line 223
    sput-object v0, Lc3/i;->RADIO_BUTTON:Lc3/i;

    .line 224
    .line 225
    new-instance v1, Lc3/i;

    .line 226
    .line 227
    const-string v2, "RADIO_ROW"

    .line 228
    .line 229
    move-object/from16 v22, v0

    .line 230
    .line 231
    const/16 v0, 0x14

    .line 232
    .line 233
    invoke-direct {v1, v2, v0, v0}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 234
    .line 235
    .line 236
    sput-object v1, Lc3/i;->RADIO_ROW:Lc3/i;

    .line 237
    .line 238
    new-instance v0, Lc3/i;

    .line 239
    .line 240
    const-string v2, "RADIO_COLUMN"

    .line 241
    .line 242
    move-object/from16 v23, v1

    .line 243
    .line 244
    const/16 v1, 0x15

    .line 245
    .line 246
    invoke-direct {v0, v2, v1, v1}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 247
    .line 248
    .line 249
    sput-object v0, Lc3/i;->RADIO_COLUMN:Lc3/i;

    .line 250
    .line 251
    new-instance v1, Lc3/i;

    .line 252
    .line 253
    const/16 v2, 0x16

    .line 254
    .line 255
    move-object/from16 v24, v0

    .line 256
    .line 257
    const-string v0, "SIZE_BOX"

    .line 258
    .line 259
    invoke-direct {v1, v0, v2, v2}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 260
    .line 261
    .line 262
    sput-object v1, Lc3/i;->SIZE_BOX:Lc3/i;

    .line 263
    .line 264
    new-instance v0, Lc3/i;

    .line 265
    .line 266
    const/4 v2, -0x1

    .line 267
    move-object/from16 v25, v1

    .line 268
    .line 269
    const-string v1, "UNRECOGNIZED"

    .line 270
    .line 271
    move-object/from16 v26, v3

    .line 272
    .line 273
    const/16 v3, 0x17

    .line 274
    .line 275
    invoke-direct {v0, v1, v3, v2}, Lc3/i;-><init>(Ljava/lang/String;II)V

    .line 276
    .line 277
    .line 278
    sput-object v0, Lc3/i;->UNRECOGNIZED:Lc3/i;

    .line 279
    .line 280
    move-object/from16 v1, v16

    .line 281
    .line 282
    move-object/from16 v2, v17

    .line 283
    .line 284
    move-object/from16 v16, v18

    .line 285
    .line 286
    move-object/from16 v17, v19

    .line 287
    .line 288
    move-object/from16 v18, v20

    .line 289
    .line 290
    move-object/from16 v19, v21

    .line 291
    .line 292
    move-object/from16 v20, v22

    .line 293
    .line 294
    move-object/from16 v21, v23

    .line 295
    .line 296
    move-object/from16 v22, v24

    .line 297
    .line 298
    move-object/from16 v23, v25

    .line 299
    .line 300
    move-object/from16 v3, v26

    .line 301
    .line 302
    move-object/from16 v24, v0

    .line 303
    .line 304
    filled-new-array/range {v1 .. v24}, [Lc3/i;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    sput-object v0, Lc3/i;->$VALUES:[Lc3/i;

    .line 309
    .line 310
    new-instance v0, Lc3/i$a;

    .line 311
    .line 312
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 313
    .line 314
    .line 315
    sput-object v0, Lc3/i;->internalValueMap:Landroidx/glance/appwidget/protobuf/z$b;

    .line 316
    .line 317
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
    iput p3, p0, Lc3/i;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lc3/i;
    .locals 1

    .line 1
    const-class v0, Lc3/i;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lc3/i;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lc3/i;
    .locals 1

    .line 1
    sget-object v0, Lc3/i;->$VALUES:[Lc3/i;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lc3/i;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lc3/i;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    .line 1
    sget-object v0, Lc3/i;->UNRECOGNIZED:Lc3/i;

    .line 2
    .line 3
    if-eq p0, v0, :cond_0

    .line 4
    .line 5
    iget p0, p0, Lc3/i;->value:I

    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v0, "Can\'t get the number of an unknown enum value."

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
.end method
