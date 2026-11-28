.class public final enum Leh/b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Leh/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Leh/b;

.field public static final enum AZTEC_LAYERS:Leh/b;

.field public static final enum CHARACTER_SET:Leh/b;

.field public static final enum CODE128_COMPACT:Leh/b;

.field public static final enum DATA_MATRIX_COMPACT:Leh/b;

.field public static final enum DATA_MATRIX_SHAPE:Leh/b;

.field public static final enum ERROR_CORRECTION:Leh/b;

.field public static final enum FORCE_C40:Leh/b;

.field public static final enum FORCE_CODE_SET:Leh/b;

.field public static final enum GS1_FORMAT:Leh/b;

.field public static final enum MARGIN:Leh/b;

.field public static final enum MAX_SIZE:Leh/b;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum MIN_SIZE:Leh/b;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum PDF417_AUTO_ECI:Leh/b;

.field public static final enum PDF417_COMPACT:Leh/b;

.field public static final enum PDF417_COMPACTION:Leh/b;

.field public static final enum PDF417_DIMENSIONS:Leh/b;

.field public static final enum QR_COMPACT:Leh/b;

.field public static final enum QR_MASK_PATTERN:Leh/b;

.field public static final enum QR_VERSION:Leh/b;


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .line 1
    new-instance v1, Leh/b;

    .line 2
    .line 3
    const-string v0, "ERROR_CORRECTION"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v1, Leh/b;->ERROR_CORRECTION:Leh/b;

    .line 10
    .line 11
    new-instance v2, Leh/b;

    .line 12
    .line 13
    const-string v0, "CHARACTER_SET"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v0, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v2, Leh/b;->CHARACTER_SET:Leh/b;

    .line 20
    .line 21
    new-instance v3, Leh/b;

    .line 22
    .line 23
    const-string v0, "DATA_MATRIX_SHAPE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v3, v0, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Leh/b;->DATA_MATRIX_SHAPE:Leh/b;

    .line 30
    .line 31
    new-instance v4, Leh/b;

    .line 32
    .line 33
    const-string v0, "DATA_MATRIX_COMPACT"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v4, v0, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v4, Leh/b;->DATA_MATRIX_COMPACT:Leh/b;

    .line 40
    .line 41
    new-instance v5, Leh/b;

    .line 42
    .line 43
    const-string v0, "MIN_SIZE"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v5, v0, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v5, Leh/b;->MIN_SIZE:Leh/b;

    .line 50
    .line 51
    new-instance v6, Leh/b;

    .line 52
    .line 53
    const-string v0, "MAX_SIZE"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v6, v0, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v6, Leh/b;->MAX_SIZE:Leh/b;

    .line 60
    .line 61
    new-instance v7, Leh/b;

    .line 62
    .line 63
    const-string v0, "MARGIN"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v7, v0, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v7, Leh/b;->MARGIN:Leh/b;

    .line 70
    .line 71
    new-instance v8, Leh/b;

    .line 72
    .line 73
    const-string v0, "PDF417_COMPACT"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v8, v0, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v8, Leh/b;->PDF417_COMPACT:Leh/b;

    .line 80
    .line 81
    new-instance v9, Leh/b;

    .line 82
    .line 83
    const-string v0, "PDF417_COMPACTION"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    invoke-direct {v9, v0, v10}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v9, Leh/b;->PDF417_COMPACTION:Leh/b;

    .line 91
    .line 92
    new-instance v10, Leh/b;

    .line 93
    .line 94
    const-string v0, "PDF417_DIMENSIONS"

    .line 95
    .line 96
    const/16 v11, 0x9

    .line 97
    .line 98
    invoke-direct {v10, v0, v11}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v10, Leh/b;->PDF417_DIMENSIONS:Leh/b;

    .line 102
    .line 103
    new-instance v11, Leh/b;

    .line 104
    .line 105
    const-string v0, "PDF417_AUTO_ECI"

    .line 106
    .line 107
    const/16 v12, 0xa

    .line 108
    .line 109
    invoke-direct {v11, v0, v12}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    sput-object v11, Leh/b;->PDF417_AUTO_ECI:Leh/b;

    .line 113
    .line 114
    new-instance v12, Leh/b;

    .line 115
    .line 116
    const-string v0, "AZTEC_LAYERS"

    .line 117
    .line 118
    const/16 v13, 0xb

    .line 119
    .line 120
    invoke-direct {v12, v0, v13}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    sput-object v12, Leh/b;->AZTEC_LAYERS:Leh/b;

    .line 124
    .line 125
    new-instance v13, Leh/b;

    .line 126
    .line 127
    const-string v0, "QR_VERSION"

    .line 128
    .line 129
    const/16 v14, 0xc

    .line 130
    .line 131
    invoke-direct {v13, v0, v14}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    sput-object v13, Leh/b;->QR_VERSION:Leh/b;

    .line 135
    .line 136
    new-instance v14, Leh/b;

    .line 137
    .line 138
    const-string v0, "QR_MASK_PATTERN"

    .line 139
    .line 140
    const/16 v15, 0xd

    .line 141
    .line 142
    invoke-direct {v14, v0, v15}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 143
    .line 144
    .line 145
    sput-object v14, Leh/b;->QR_MASK_PATTERN:Leh/b;

    .line 146
    .line 147
    new-instance v15, Leh/b;

    .line 148
    .line 149
    const-string v0, "QR_COMPACT"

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
    sput-object v15, Leh/b;->QR_COMPACT:Leh/b;

    .line 159
    .line 160
    new-instance v0, Leh/b;

    .line 161
    .line 162
    const-string v1, "GS1_FORMAT"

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
    sput-object v0, Leh/b;->GS1_FORMAT:Leh/b;

    .line 172
    .line 173
    new-instance v1, Leh/b;

    .line 174
    .line 175
    const-string v2, "FORCE_CODE_SET"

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
    sput-object v1, Leh/b;->FORCE_CODE_SET:Leh/b;

    .line 185
    .line 186
    new-instance v0, Leh/b;

    .line 187
    .line 188
    const-string v2, "FORCE_C40"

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
    sput-object v0, Leh/b;->FORCE_C40:Leh/b;

    .line 198
    .line 199
    new-instance v1, Leh/b;

    .line 200
    .line 201
    const-string v2, "CODE128_COMPACT"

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
    sput-object v1, Leh/b;->CODE128_COMPACT:Leh/b;

    .line 211
    .line 212
    move-object/from16 v2, v17

    .line 213
    .line 214
    move-object/from16 v17, v19

    .line 215
    .line 216
    move-object/from16 v19, v1

    .line 217
    .line 218
    move-object/from16 v1, v16

    .line 219
    .line 220
    move-object/from16 v16, v18

    .line 221
    .line 222
    move-object/from16 v18, v20

    .line 223
    .line 224
    filled-new-array/range {v1 .. v19}, [Leh/b;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    sput-object v0, Leh/b;->$VALUES:[Leh/b;

    .line 229
    .line 230
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Leh/b;
    .locals 1

    .line 1
    const-class v0, Leh/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Leh/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Leh/b;
    .locals 1

    .line 1
    sget-object v0, Leh/b;->$VALUES:[Leh/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Leh/b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Leh/b;

    .line 8
    .line 9
    return-object v0
.end method
