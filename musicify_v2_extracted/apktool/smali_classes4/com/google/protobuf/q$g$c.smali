.class public final enum Lcom/google/protobuf/q$g$c;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/q$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/protobuf/q$g$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/google/protobuf/q$g$c;

.field public static final enum BOOL:Lcom/google/protobuf/q$g$c;

.field public static final enum BYTES:Lcom/google/protobuf/q$g$c;

.field public static final enum DOUBLE:Lcom/google/protobuf/q$g$c;

.field public static final enum ENUM:Lcom/google/protobuf/q$g$c;

.field public static final enum FIXED32:Lcom/google/protobuf/q$g$c;

.field public static final enum FIXED64:Lcom/google/protobuf/q$g$c;

.field public static final enum FLOAT:Lcom/google/protobuf/q$g$c;

.field public static final enum GROUP:Lcom/google/protobuf/q$g$c;

.field public static final enum INT32:Lcom/google/protobuf/q$g$c;

.field public static final enum INT64:Lcom/google/protobuf/q$g$c;

.field public static final enum MESSAGE:Lcom/google/protobuf/q$g$c;

.field public static final enum SFIXED32:Lcom/google/protobuf/q$g$c;

.field public static final enum SFIXED64:Lcom/google/protobuf/q$g$c;

.field public static final enum SINT32:Lcom/google/protobuf/q$g$c;

.field public static final enum SINT64:Lcom/google/protobuf/q$g$c;

.field public static final enum STRING:Lcom/google/protobuf/q$g$c;

.field public static final enum UINT32:Lcom/google/protobuf/q$g$c;

.field public static final enum UINT64:Lcom/google/protobuf/q$g$c;

.field private static final types:[Lcom/google/protobuf/q$g$c;


# instance fields
.field private final javaType:Lcom/google/protobuf/q$g$b;


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .line 1
    new-instance v1, Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    sget-object v0, Lcom/google/protobuf/q$g$b;->DOUBLE:Lcom/google/protobuf/q$g$b;

    .line 4
    .line 5
    const-string v2, "DOUBLE"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v1, v2, v3, v0}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 9
    .line 10
    .line 11
    sput-object v1, Lcom/google/protobuf/q$g$c;->DOUBLE:Lcom/google/protobuf/q$g$c;

    .line 12
    .line 13
    new-instance v2, Lcom/google/protobuf/q$g$c;

    .line 14
    .line 15
    sget-object v0, Lcom/google/protobuf/q$g$b;->FLOAT:Lcom/google/protobuf/q$g$b;

    .line 16
    .line 17
    const-string v3, "FLOAT"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v2, v3, v4, v0}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 21
    .line 22
    .line 23
    sput-object v2, Lcom/google/protobuf/q$g$c;->FLOAT:Lcom/google/protobuf/q$g$c;

    .line 24
    .line 25
    new-instance v3, Lcom/google/protobuf/q$g$c;

    .line 26
    .line 27
    sget-object v0, Lcom/google/protobuf/q$g$b;->LONG:Lcom/google/protobuf/q$g$b;

    .line 28
    .line 29
    const-string v4, "INT64"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v3, v4, v5, v0}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 33
    .line 34
    .line 35
    sput-object v3, Lcom/google/protobuf/q$g$c;->INT64:Lcom/google/protobuf/q$g$c;

    .line 36
    .line 37
    new-instance v4, Lcom/google/protobuf/q$g$c;

    .line 38
    .line 39
    const-string v5, "UINT64"

    .line 40
    .line 41
    const/4 v6, 0x3

    .line 42
    invoke-direct {v4, v5, v6, v0}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 43
    .line 44
    .line 45
    sput-object v4, Lcom/google/protobuf/q$g$c;->UINT64:Lcom/google/protobuf/q$g$c;

    .line 46
    .line 47
    new-instance v5, Lcom/google/protobuf/q$g$c;

    .line 48
    .line 49
    sget-object v6, Lcom/google/protobuf/q$g$b;->INT:Lcom/google/protobuf/q$g$b;

    .line 50
    .line 51
    const-string v7, "INT32"

    .line 52
    .line 53
    const/4 v8, 0x4

    .line 54
    invoke-direct {v5, v7, v8, v6}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 55
    .line 56
    .line 57
    sput-object v5, Lcom/google/protobuf/q$g$c;->INT32:Lcom/google/protobuf/q$g$c;

    .line 58
    .line 59
    new-instance v7, Lcom/google/protobuf/q$g$c;

    .line 60
    .line 61
    const-string v8, "FIXED64"

    .line 62
    .line 63
    const/4 v9, 0x5

    .line 64
    invoke-direct {v7, v8, v9, v0}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 65
    .line 66
    .line 67
    sput-object v7, Lcom/google/protobuf/q$g$c;->FIXED64:Lcom/google/protobuf/q$g$c;

    .line 68
    .line 69
    move-object v8, v7

    .line 70
    new-instance v7, Lcom/google/protobuf/q$g$c;

    .line 71
    .line 72
    const-string v9, "FIXED32"

    .line 73
    .line 74
    const/4 v10, 0x6

    .line 75
    invoke-direct {v7, v9, v10, v6}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 76
    .line 77
    .line 78
    sput-object v7, Lcom/google/protobuf/q$g$c;->FIXED32:Lcom/google/protobuf/q$g$c;

    .line 79
    .line 80
    move-object v9, v8

    .line 81
    new-instance v8, Lcom/google/protobuf/q$g$c;

    .line 82
    .line 83
    sget-object v10, Lcom/google/protobuf/q$g$b;->BOOLEAN:Lcom/google/protobuf/q$g$b;

    .line 84
    .line 85
    const-string v11, "BOOL"

    .line 86
    .line 87
    const/4 v12, 0x7

    .line 88
    invoke-direct {v8, v11, v12, v10}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 89
    .line 90
    .line 91
    sput-object v8, Lcom/google/protobuf/q$g$c;->BOOL:Lcom/google/protobuf/q$g$c;

    .line 92
    .line 93
    move-object v10, v9

    .line 94
    new-instance v9, Lcom/google/protobuf/q$g$c;

    .line 95
    .line 96
    sget-object v11, Lcom/google/protobuf/q$g$b;->STRING:Lcom/google/protobuf/q$g$b;

    .line 97
    .line 98
    const-string v12, "STRING"

    .line 99
    .line 100
    const/16 v13, 0x8

    .line 101
    .line 102
    invoke-direct {v9, v12, v13, v11}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 103
    .line 104
    .line 105
    sput-object v9, Lcom/google/protobuf/q$g$c;->STRING:Lcom/google/protobuf/q$g$c;

    .line 106
    .line 107
    move-object v11, v10

    .line 108
    new-instance v10, Lcom/google/protobuf/q$g$c;

    .line 109
    .line 110
    sget-object v12, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 111
    .line 112
    const-string v13, "GROUP"

    .line 113
    .line 114
    const/16 v14, 0x9

    .line 115
    .line 116
    invoke-direct {v10, v13, v14, v12}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 117
    .line 118
    .line 119
    sput-object v10, Lcom/google/protobuf/q$g$c;->GROUP:Lcom/google/protobuf/q$g$c;

    .line 120
    .line 121
    move-object v13, v11

    .line 122
    new-instance v11, Lcom/google/protobuf/q$g$c;

    .line 123
    .line 124
    const-string v14, "MESSAGE"

    .line 125
    .line 126
    const/16 v15, 0xa

    .line 127
    .line 128
    invoke-direct {v11, v14, v15, v12}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 129
    .line 130
    .line 131
    sput-object v11, Lcom/google/protobuf/q$g$c;->MESSAGE:Lcom/google/protobuf/q$g$c;

    .line 132
    .line 133
    new-instance v12, Lcom/google/protobuf/q$g$c;

    .line 134
    .line 135
    sget-object v14, Lcom/google/protobuf/q$g$b;->BYTE_STRING:Lcom/google/protobuf/q$g$b;

    .line 136
    .line 137
    const-string v15, "BYTES"

    .line 138
    .line 139
    move-object/from16 v16, v1

    .line 140
    .line 141
    const/16 v1, 0xb

    .line 142
    .line 143
    invoke-direct {v12, v15, v1, v14}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 144
    .line 145
    .line 146
    sput-object v12, Lcom/google/protobuf/q$g$c;->BYTES:Lcom/google/protobuf/q$g$c;

    .line 147
    .line 148
    move-object v1, v13

    .line 149
    new-instance v13, Lcom/google/protobuf/q$g$c;

    .line 150
    .line 151
    const-string v14, "UINT32"

    .line 152
    .line 153
    const/16 v15, 0xc

    .line 154
    .line 155
    invoke-direct {v13, v14, v15, v6}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 156
    .line 157
    .line 158
    sput-object v13, Lcom/google/protobuf/q$g$c;->UINT32:Lcom/google/protobuf/q$g$c;

    .line 159
    .line 160
    new-instance v14, Lcom/google/protobuf/q$g$c;

    .line 161
    .line 162
    sget-object v15, Lcom/google/protobuf/q$g$b;->ENUM:Lcom/google/protobuf/q$g$b;

    .line 163
    .line 164
    move-object/from16 v17, v1

    .line 165
    .line 166
    const-string v1, "ENUM"

    .line 167
    .line 168
    move-object/from16 v18, v2

    .line 169
    .line 170
    const/16 v2, 0xd

    .line 171
    .line 172
    invoke-direct {v14, v1, v2, v15}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 173
    .line 174
    .line 175
    sput-object v14, Lcom/google/protobuf/q$g$c;->ENUM:Lcom/google/protobuf/q$g$c;

    .line 176
    .line 177
    new-instance v15, Lcom/google/protobuf/q$g$c;

    .line 178
    .line 179
    const-string v1, "SFIXED32"

    .line 180
    .line 181
    const/16 v2, 0xe

    .line 182
    .line 183
    invoke-direct {v15, v1, v2, v6}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 184
    .line 185
    .line 186
    sput-object v15, Lcom/google/protobuf/q$g$c;->SFIXED32:Lcom/google/protobuf/q$g$c;

    .line 187
    .line 188
    new-instance v1, Lcom/google/protobuf/q$g$c;

    .line 189
    .line 190
    const-string v2, "SFIXED64"

    .line 191
    .line 192
    move-object/from16 v19, v3

    .line 193
    .line 194
    const/16 v3, 0xf

    .line 195
    .line 196
    invoke-direct {v1, v2, v3, v0}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 197
    .line 198
    .line 199
    sput-object v1, Lcom/google/protobuf/q$g$c;->SFIXED64:Lcom/google/protobuf/q$g$c;

    .line 200
    .line 201
    new-instance v2, Lcom/google/protobuf/q$g$c;

    .line 202
    .line 203
    const-string v3, "SINT32"

    .line 204
    .line 205
    move-object/from16 v20, v1

    .line 206
    .line 207
    const/16 v1, 0x10

    .line 208
    .line 209
    invoke-direct {v2, v3, v1, v6}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 210
    .line 211
    .line 212
    sput-object v2, Lcom/google/protobuf/q$g$c;->SINT32:Lcom/google/protobuf/q$g$c;

    .line 213
    .line 214
    new-instance v1, Lcom/google/protobuf/q$g$c;

    .line 215
    .line 216
    const-string v3, "SINT64"

    .line 217
    .line 218
    const/16 v6, 0x11

    .line 219
    .line 220
    invoke-direct {v1, v3, v6, v0}, Lcom/google/protobuf/q$g$c;-><init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V

    .line 221
    .line 222
    .line 223
    sput-object v1, Lcom/google/protobuf/q$g$c;->SINT64:Lcom/google/protobuf/q$g$c;

    .line 224
    .line 225
    move-object/from16 v6, v17

    .line 226
    .line 227
    move-object/from16 v3, v19

    .line 228
    .line 229
    move-object/from16 v17, v2

    .line 230
    .line 231
    move-object/from16 v2, v18

    .line 232
    .line 233
    move-object/from16 v18, v1

    .line 234
    .line 235
    move-object/from16 v1, v16

    .line 236
    .line 237
    move-object/from16 v16, v20

    .line 238
    .line 239
    filled-new-array/range {v1 .. v18}, [Lcom/google/protobuf/q$g$c;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    sput-object v0, Lcom/google/protobuf/q$g$c;->$VALUES:[Lcom/google/protobuf/q$g$c;

    .line 244
    .line 245
    invoke-static {}, Lcom/google/protobuf/q$g$c;->values()[Lcom/google/protobuf/q$g$c;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    sput-object v0, Lcom/google/protobuf/q$g$c;->types:[Lcom/google/protobuf/q$g$c;

    .line 250
    .line 251
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILcom/google/protobuf/q$g$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/q$g$b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/google/protobuf/q$g$c;->javaType:Lcom/google/protobuf/q$g$b;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()[Lcom/google/protobuf/q$g$c;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/q$g$c;->types:[Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static g(Lcom/google/protobuf/p$g$d;)Lcom/google/protobuf/q$g$c;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/q$g$c;->types:[Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/p$g$d;->getNumber()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    add-int/lit8 p0, p0, -0x1

    .line 8
    .line 9
    aget-object p0, v0, p0

    .line 10
    .line 11
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/protobuf/q$g$c;
    .locals 1

    .line 1
    const-class v0, Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/protobuf/q$g$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/google/protobuf/q$g$c;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/q$g$c;->$VALUES:[Lcom/google/protobuf/q$g$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/google/protobuf/q$g$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/protobuf/q$g$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e()Lcom/google/protobuf/q$g$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/q$g$c;->javaType:Lcom/google/protobuf/q$g$b;

    .line 2
    .line 3
    return-object p0
.end method
