.class public final enum Lod/v;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lqd/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lod/v;",
        ">;",
        "Lqd/b;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lod/v;

.field public static final enum CLOSE_CLOSEABLE:Lod/v;

.field public static final enum EAGER_SERIALIZER_FETCH:Lod/v;

.field public static final enum FAIL_ON_EMPTY_BEANS:Lod/v;

.field public static final enum FAIL_ON_SELF_REFERENCES:Lod/v;

.field public static final enum FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS:Lod/v;

.field public static final enum FLUSH_AFTER_WRITE_VALUE:Lod/v;

.field public static final enum INDENT_OUTPUT:Lod/v;

.field public static final enum ORDER_MAP_ENTRIES_BY_KEYS:Lod/v;

.field public static final enum USE_EQUALITY_FOR_OBJECT_ID:Lod/v;

.field public static final enum WRAP_EXCEPTIONS:Lod/v;

.field public static final enum WRAP_ROOT_VALUE:Lod/v;

.field public static final enum WRITE_BIGDECIMAL_AS_PLAIN:Lod/v;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS:Lod/v;

.field public static final enum WRITE_DATES_AS_TIMESTAMPS:Lod/v;

.field public static final enum WRITE_DATES_WITH_ZONE_ID:Lod/v;

.field public static final enum WRITE_DATE_KEYS_AS_TIMESTAMPS:Lod/v;

.field public static final enum WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS:Lod/v;

.field public static final enum WRITE_DURATIONS_AS_TIMESTAMPS:Lod/v;

.field public static final enum WRITE_EMPTY_JSON_ARRAYS:Lod/v;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum WRITE_ENUMS_USING_INDEX:Lod/v;

.field public static final enum WRITE_ENUMS_USING_TO_STRING:Lod/v;

.field public static final enum WRITE_NULL_MAP_VALUES:Lod/v;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lod/v;


# instance fields
.field private final _defaultState:Z

.field private final _mask:I


# direct methods
.method static constructor <clinit>()V
    .locals 27

    .line 1
    new-instance v1, Lod/v;

    .line 2
    .line 3
    const-string v0, "WRAP_ROOT_VALUE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 7
    .line 8
    .line 9
    sput-object v1, Lod/v;->WRAP_ROOT_VALUE:Lod/v;

    .line 10
    .line 11
    new-instance v0, Lod/v;

    .line 12
    .line 13
    const-string v3, "INDENT_OUTPUT"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v0, v3, v4, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lod/v;->INDENT_OUTPUT:Lod/v;

    .line 20
    .line 21
    new-instance v3, Lod/v;

    .line 22
    .line 23
    const-string v5, "FAIL_ON_EMPTY_BEANS"

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v3, v5, v6, v4}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Lod/v;->FAIL_ON_EMPTY_BEANS:Lod/v;

    .line 30
    .line 31
    new-instance v5, Lod/v;

    .line 32
    .line 33
    const-string v6, "FAIL_ON_SELF_REFERENCES"

    .line 34
    .line 35
    const/4 v7, 0x3

    .line 36
    invoke-direct {v5, v6, v7, v4}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 37
    .line 38
    .line 39
    sput-object v5, Lod/v;->FAIL_ON_SELF_REFERENCES:Lod/v;

    .line 40
    .line 41
    move-object v6, v5

    .line 42
    new-instance v5, Lod/v;

    .line 43
    .line 44
    const-string v7, "WRAP_EXCEPTIONS"

    .line 45
    .line 46
    const/4 v8, 0x4

    .line 47
    invoke-direct {v5, v7, v8, v4}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 48
    .line 49
    .line 50
    sput-object v5, Lod/v;->WRAP_EXCEPTIONS:Lod/v;

    .line 51
    .line 52
    move-object v7, v6

    .line 53
    new-instance v6, Lod/v;

    .line 54
    .line 55
    const-string v8, "FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS"

    .line 56
    .line 57
    const/4 v9, 0x5

    .line 58
    invoke-direct {v6, v8, v9, v4}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 59
    .line 60
    .line 61
    sput-object v6, Lod/v;->FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS:Lod/v;

    .line 62
    .line 63
    move-object v8, v7

    .line 64
    new-instance v7, Lod/v;

    .line 65
    .line 66
    const-string v9, "CLOSE_CLOSEABLE"

    .line 67
    .line 68
    const/4 v10, 0x6

    .line 69
    invoke-direct {v7, v9, v10, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 70
    .line 71
    .line 72
    sput-object v7, Lod/v;->CLOSE_CLOSEABLE:Lod/v;

    .line 73
    .line 74
    move-object v9, v8

    .line 75
    new-instance v8, Lod/v;

    .line 76
    .line 77
    const-string v10, "FLUSH_AFTER_WRITE_VALUE"

    .line 78
    .line 79
    const/4 v11, 0x7

    .line 80
    invoke-direct {v8, v10, v11, v4}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 81
    .line 82
    .line 83
    sput-object v8, Lod/v;->FLUSH_AFTER_WRITE_VALUE:Lod/v;

    .line 84
    .line 85
    move-object v10, v9

    .line 86
    new-instance v9, Lod/v;

    .line 87
    .line 88
    const-string v11, "WRITE_DATES_AS_TIMESTAMPS"

    .line 89
    .line 90
    const/16 v12, 0x8

    .line 91
    .line 92
    invoke-direct {v9, v11, v12, v4}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 93
    .line 94
    .line 95
    sput-object v9, Lod/v;->WRITE_DATES_AS_TIMESTAMPS:Lod/v;

    .line 96
    .line 97
    move-object v11, v10

    .line 98
    new-instance v10, Lod/v;

    .line 99
    .line 100
    const-string v12, "WRITE_DATE_KEYS_AS_TIMESTAMPS"

    .line 101
    .line 102
    const/16 v13, 0x9

    .line 103
    .line 104
    invoke-direct {v10, v12, v13, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 105
    .line 106
    .line 107
    sput-object v10, Lod/v;->WRITE_DATE_KEYS_AS_TIMESTAMPS:Lod/v;

    .line 108
    .line 109
    move-object v12, v11

    .line 110
    new-instance v11, Lod/v;

    .line 111
    .line 112
    const-string v13, "WRITE_DATES_WITH_ZONE_ID"

    .line 113
    .line 114
    const/16 v14, 0xa

    .line 115
    .line 116
    invoke-direct {v11, v13, v14, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 117
    .line 118
    .line 119
    sput-object v11, Lod/v;->WRITE_DATES_WITH_ZONE_ID:Lod/v;

    .line 120
    .line 121
    move-object v13, v12

    .line 122
    new-instance v12, Lod/v;

    .line 123
    .line 124
    const-string v14, "WRITE_DURATIONS_AS_TIMESTAMPS"

    .line 125
    .line 126
    const/16 v15, 0xb

    .line 127
    .line 128
    invoke-direct {v12, v14, v15, v4}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 129
    .line 130
    .line 131
    sput-object v12, Lod/v;->WRITE_DURATIONS_AS_TIMESTAMPS:Lod/v;

    .line 132
    .line 133
    move-object v14, v13

    .line 134
    new-instance v13, Lod/v;

    .line 135
    .line 136
    const-string v15, "WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS"

    .line 137
    .line 138
    const/16 v4, 0xc

    .line 139
    .line 140
    invoke-direct {v13, v15, v4, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 141
    .line 142
    .line 143
    sput-object v13, Lod/v;->WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS:Lod/v;

    .line 144
    .line 145
    move-object v4, v14

    .line 146
    new-instance v14, Lod/v;

    .line 147
    .line 148
    const-string v15, "WRITE_ENUMS_USING_TO_STRING"

    .line 149
    .line 150
    move-object/from16 v17, v0

    .line 151
    .line 152
    const/16 v0, 0xd

    .line 153
    .line 154
    invoke-direct {v14, v15, v0, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 155
    .line 156
    .line 157
    sput-object v14, Lod/v;->WRITE_ENUMS_USING_TO_STRING:Lod/v;

    .line 158
    .line 159
    new-instance v15, Lod/v;

    .line 160
    .line 161
    const-string v0, "WRITE_ENUMS_USING_INDEX"

    .line 162
    .line 163
    move-object/from16 v18, v1

    .line 164
    .line 165
    const/16 v1, 0xe

    .line 166
    .line 167
    invoke-direct {v15, v0, v1, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 168
    .line 169
    .line 170
    sput-object v15, Lod/v;->WRITE_ENUMS_USING_INDEX:Lod/v;

    .line 171
    .line 172
    new-instance v0, Lod/v;

    .line 173
    .line 174
    const-string v1, "WRITE_NULL_MAP_VALUES"

    .line 175
    .line 176
    const/16 v2, 0xf

    .line 177
    .line 178
    move-object/from16 v20, v3

    .line 179
    .line 180
    const/4 v3, 0x1

    .line 181
    invoke-direct {v0, v1, v2, v3}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 182
    .line 183
    .line 184
    sput-object v0, Lod/v;->WRITE_NULL_MAP_VALUES:Lod/v;

    .line 185
    .line 186
    new-instance v1, Lod/v;

    .line 187
    .line 188
    const-string v2, "WRITE_EMPTY_JSON_ARRAYS"

    .line 189
    .line 190
    move-object/from16 v21, v0

    .line 191
    .line 192
    const/16 v0, 0x10

    .line 193
    .line 194
    invoke-direct {v1, v2, v0, v3}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 195
    .line 196
    .line 197
    sput-object v1, Lod/v;->WRITE_EMPTY_JSON_ARRAYS:Lod/v;

    .line 198
    .line 199
    new-instance v0, Lod/v;

    .line 200
    .line 201
    const-string v2, "WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED"

    .line 202
    .line 203
    const/16 v3, 0x11

    .line 204
    .line 205
    move-object/from16 v22, v1

    .line 206
    .line 207
    const/4 v1, 0x0

    .line 208
    invoke-direct {v0, v2, v3, v1}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 209
    .line 210
    .line 211
    sput-object v0, Lod/v;->WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED:Lod/v;

    .line 212
    .line 213
    new-instance v2, Lod/v;

    .line 214
    .line 215
    const-string v3, "WRITE_BIGDECIMAL_AS_PLAIN"

    .line 216
    .line 217
    move-object/from16 v19, v0

    .line 218
    .line 219
    const/16 v0, 0x12

    .line 220
    .line 221
    invoke-direct {v2, v3, v0, v1}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 222
    .line 223
    .line 224
    sput-object v2, Lod/v;->WRITE_BIGDECIMAL_AS_PLAIN:Lod/v;

    .line 225
    .line 226
    new-instance v0, Lod/v;

    .line 227
    .line 228
    const-string v3, "WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS"

    .line 229
    .line 230
    const/16 v1, 0x13

    .line 231
    .line 232
    move-object/from16 v24, v2

    .line 233
    .line 234
    const/4 v2, 0x1

    .line 235
    invoke-direct {v0, v3, v1, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 236
    .line 237
    .line 238
    sput-object v0, Lod/v;->WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS:Lod/v;

    .line 239
    .line 240
    new-instance v1, Lod/v;

    .line 241
    .line 242
    const-string v3, "ORDER_MAP_ENTRIES_BY_KEYS"

    .line 243
    .line 244
    const/16 v2, 0x14

    .line 245
    .line 246
    move-object/from16 v25, v0

    .line 247
    .line 248
    const/4 v0, 0x0

    .line 249
    invoke-direct {v1, v3, v2, v0}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 250
    .line 251
    .line 252
    sput-object v1, Lod/v;->ORDER_MAP_ENTRIES_BY_KEYS:Lod/v;

    .line 253
    .line 254
    new-instance v2, Lod/v;

    .line 255
    .line 256
    const-string v3, "EAGER_SERIALIZER_FETCH"

    .line 257
    .line 258
    const/16 v0, 0x15

    .line 259
    .line 260
    move-object/from16 v26, v1

    .line 261
    .line 262
    const/4 v1, 0x1

    .line 263
    invoke-direct {v2, v3, v0, v1}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 264
    .line 265
    .line 266
    sput-object v2, Lod/v;->EAGER_SERIALIZER_FETCH:Lod/v;

    .line 267
    .line 268
    new-instance v0, Lod/v;

    .line 269
    .line 270
    const-string v1, "USE_EQUALITY_FOR_OBJECT_ID"

    .line 271
    .line 272
    const/16 v3, 0x16

    .line 273
    .line 274
    move-object/from16 v16, v2

    .line 275
    .line 276
    const/4 v2, 0x0

    .line 277
    invoke-direct {v0, v1, v3, v2}, Lod/v;-><init>(Ljava/lang/String;IZ)V

    .line 278
    .line 279
    .line 280
    sput-object v0, Lod/v;->USE_EQUALITY_FOR_OBJECT_ID:Lod/v;

    .line 281
    .line 282
    move-object/from16 v23, v0

    .line 283
    .line 284
    move-object/from16 v2, v17

    .line 285
    .line 286
    move-object/from16 v1, v18

    .line 287
    .line 288
    move-object/from16 v18, v19

    .line 289
    .line 290
    move-object/from16 v3, v20

    .line 291
    .line 292
    move-object/from16 v17, v22

    .line 293
    .line 294
    move-object/from16 v19, v24

    .line 295
    .line 296
    move-object/from16 v20, v25

    .line 297
    .line 298
    move-object/from16 v22, v16

    .line 299
    .line 300
    move-object/from16 v16, v21

    .line 301
    .line 302
    move-object/from16 v21, v26

    .line 303
    .line 304
    filled-new-array/range {v1 .. v23}, [Lod/v;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    sput-object v0, Lod/v;->$VALUES:[Lod/v;

    .line 309
    .line 310
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lod/v;->_defaultState:Z

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    shl-int/2addr p1, p2

    .line 12
    iput p1, p0, Lod/v;->_mask:I

    .line 13
    .line 14
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lod/v;
    .locals 1

    .line 1
    const-class v0, Lod/v;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lod/v;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lod/v;
    .locals 1

    .line 1
    sget-object v0, Lod/v;->$VALUES:[Lod/v;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lod/v;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lod/v;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lod/v;->_defaultState:Z

    .line 2
    .line 3
    return p0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lod/v;->_mask:I

    .line 2
    .line 3
    return p0
.end method

.method public final g(I)Z
    .locals 0

    .line 1
    iget p0, p0, Lod/v;->_mask:I

    .line 2
    .line 3
    and-int/2addr p0, p1

    .line 4
    if-eqz p0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method
