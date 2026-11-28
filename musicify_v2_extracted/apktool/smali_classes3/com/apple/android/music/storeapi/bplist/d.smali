.class public final enum Lcom/apple/android/music/storeapi/bplist/d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/storeapi/bplist/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerASCIIString:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerArray:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerData:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerDate:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerDict:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerFalse:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerFill:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerNull:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerReal:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerSet:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerTrue:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerUID:Lcom/apple/android/music/storeapi/bplist/d;

.field public static final enum kCFBinaryPlistMarkerUnicode16String:Lcom/apple/android/music/storeapi/bplist/d;


# instance fields
.field _fixedLength:Z

.field _name:Ljava/lang/String;

.field _value:I


# direct methods
.method static constructor <clinit>()V
    .locals 19

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/bplist/d;

    .line 2
    .line 3
    const-string v2, "kCFBinaryPlistMarkerNull"

    .line 4
    .line 5
    const/4 v4, 0x1

    .line 6
    const-string v1, "kCFBinaryPlistMarkerNull"

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerNull:Lcom/apple/android/music/storeapi/bplist/d;

    .line 14
    .line 15
    new-instance v1, Lcom/apple/android/music/storeapi/bplist/d;

    .line 16
    .line 17
    const-string v3, "kCFBinaryPlistMarkerFalse"

    .line 18
    .line 19
    const/4 v5, 0x1

    .line 20
    const-string v2, "kCFBinaryPlistMarkerFalse"

    .line 21
    .line 22
    const/16 v6, 0x8

    .line 23
    .line 24
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 25
    .line 26
    .line 27
    sput-object v1, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerFalse:Lcom/apple/android/music/storeapi/bplist/d;

    .line 28
    .line 29
    new-instance v2, Lcom/apple/android/music/storeapi/bplist/d;

    .line 30
    .line 31
    const-string v4, "kCFBinaryPlistMarkerTrue"

    .line 32
    .line 33
    const/4 v6, 0x1

    .line 34
    const-string v3, "kCFBinaryPlistMarkerTrue"

    .line 35
    .line 36
    const/4 v5, 0x2

    .line 37
    const/16 v7, 0x9

    .line 38
    .line 39
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 40
    .line 41
    .line 42
    sput-object v2, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerTrue:Lcom/apple/android/music/storeapi/bplist/d;

    .line 43
    .line 44
    new-instance v3, Lcom/apple/android/music/storeapi/bplist/d;

    .line 45
    .line 46
    const-string v5, "kCFBinaryPlistMarkerFill"

    .line 47
    .line 48
    const/4 v7, 0x1

    .line 49
    const-string v4, "kCFBinaryPlistMarkerFill"

    .line 50
    .line 51
    const/4 v6, 0x3

    .line 52
    const/16 v8, 0xf

    .line 53
    .line 54
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 55
    .line 56
    .line 57
    sput-object v3, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerFill:Lcom/apple/android/music/storeapi/bplist/d;

    .line 58
    .line 59
    new-instance v4, Lcom/apple/android/music/storeapi/bplist/d;

    .line 60
    .line 61
    const-string v6, "kCFBinaryPlistMarkerInt"

    .line 62
    .line 63
    const/4 v8, 0x1

    .line 64
    const-string v5, "kCFBinaryPlistMarkerInt"

    .line 65
    .line 66
    const/4 v7, 0x4

    .line 67
    const/16 v9, 0x10

    .line 68
    .line 69
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 70
    .line 71
    .line 72
    sput-object v4, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerInt:Lcom/apple/android/music/storeapi/bplist/d;

    .line 73
    .line 74
    new-instance v5, Lcom/apple/android/music/storeapi/bplist/d;

    .line 75
    .line 76
    const-string v7, "kCFBinaryPlistMarkerReal"

    .line 77
    .line 78
    const/4 v9, 0x1

    .line 79
    const-string v6, "kCFBinaryPlistMarkerReal"

    .line 80
    .line 81
    const/4 v8, 0x5

    .line 82
    const/16 v10, 0x20

    .line 83
    .line 84
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 85
    .line 86
    .line 87
    sput-object v5, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerReal:Lcom/apple/android/music/storeapi/bplist/d;

    .line 88
    .line 89
    new-instance v6, Lcom/apple/android/music/storeapi/bplist/d;

    .line 90
    .line 91
    const-string v8, "kCFBinaryPlistMarkerDate"

    .line 92
    .line 93
    const/4 v10, 0x1

    .line 94
    const-string v7, "kCFBinaryPlistMarkerDate"

    .line 95
    .line 96
    const/4 v9, 0x6

    .line 97
    const/16 v11, 0x30

    .line 98
    .line 99
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 100
    .line 101
    .line 102
    sput-object v6, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerDate:Lcom/apple/android/music/storeapi/bplist/d;

    .line 103
    .line 104
    new-instance v7, Lcom/apple/android/music/storeapi/bplist/d;

    .line 105
    .line 106
    const-string v9, "kCFBinaryPlistMarkerData"

    .line 107
    .line 108
    const/4 v11, 0x0

    .line 109
    const-string v8, "kCFBinaryPlistMarkerData"

    .line 110
    .line 111
    const/4 v10, 0x7

    .line 112
    const/16 v12, 0x40

    .line 113
    .line 114
    invoke-direct/range {v7 .. v12}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 115
    .line 116
    .line 117
    sput-object v7, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerData:Lcom/apple/android/music/storeapi/bplist/d;

    .line 118
    .line 119
    new-instance v8, Lcom/apple/android/music/storeapi/bplist/d;

    .line 120
    .line 121
    const-string v10, "kCFBinaryPlistMarkerASCIIString"

    .line 122
    .line 123
    const/4 v12, 0x0

    .line 124
    const-string v9, "kCFBinaryPlistMarkerASCIIString"

    .line 125
    .line 126
    const/16 v11, 0x8

    .line 127
    .line 128
    const/16 v13, 0x50

    .line 129
    .line 130
    invoke-direct/range {v8 .. v13}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 131
    .line 132
    .line 133
    sput-object v8, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerASCIIString:Lcom/apple/android/music/storeapi/bplist/d;

    .line 134
    .line 135
    new-instance v9, Lcom/apple/android/music/storeapi/bplist/d;

    .line 136
    .line 137
    const-string v11, "kCFBinaryPlistMarkerUnicode16String"

    .line 138
    .line 139
    const/4 v13, 0x0

    .line 140
    const-string v10, "kCFBinaryPlistMarkerUnicode16String"

    .line 141
    .line 142
    const/16 v12, 0x9

    .line 143
    .line 144
    const/16 v14, 0x60

    .line 145
    .line 146
    invoke-direct/range {v9 .. v14}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 147
    .line 148
    .line 149
    sput-object v9, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerUnicode16String:Lcom/apple/android/music/storeapi/bplist/d;

    .line 150
    .line 151
    new-instance v10, Lcom/apple/android/music/storeapi/bplist/d;

    .line 152
    .line 153
    const-string v12, "kCFBinaryPlistMarkerUID"

    .line 154
    .line 155
    const/4 v14, 0x1

    .line 156
    const-string v11, "kCFBinaryPlistMarkerUID"

    .line 157
    .line 158
    const/16 v13, 0xa

    .line 159
    .line 160
    const/16 v15, 0x80

    .line 161
    .line 162
    invoke-direct/range {v10 .. v15}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 163
    .line 164
    .line 165
    sput-object v10, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerUID:Lcom/apple/android/music/storeapi/bplist/d;

    .line 166
    .line 167
    new-instance v11, Lcom/apple/android/music/storeapi/bplist/d;

    .line 168
    .line 169
    const-string v13, "kCFBinaryPlistMarkerArray"

    .line 170
    .line 171
    const/4 v15, 0x0

    .line 172
    const-string v12, "kCFBinaryPlistMarkerArray"

    .line 173
    .line 174
    const/16 v14, 0xb

    .line 175
    .line 176
    const/16 v16, 0xa0

    .line 177
    .line 178
    invoke-direct/range {v11 .. v16}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 179
    .line 180
    .line 181
    sput-object v11, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerArray:Lcom/apple/android/music/storeapi/bplist/d;

    .line 182
    .line 183
    new-instance v12, Lcom/apple/android/music/storeapi/bplist/d;

    .line 184
    .line 185
    const-string v14, "kCFBinaryPlistMarkerSet"

    .line 186
    .line 187
    const/16 v16, 0x0

    .line 188
    .line 189
    const-string v13, "kCFBinaryPlistMarkerSet"

    .line 190
    .line 191
    const/16 v15, 0xc

    .line 192
    .line 193
    const/16 v17, 0xc0

    .line 194
    .line 195
    invoke-direct/range {v12 .. v17}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 196
    .line 197
    .line 198
    sput-object v12, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerSet:Lcom/apple/android/music/storeapi/bplist/d;

    .line 199
    .line 200
    new-instance v13, Lcom/apple/android/music/storeapi/bplist/d;

    .line 201
    .line 202
    const-string v15, "kCFBinaryPlistMarkerDict"

    .line 203
    .line 204
    const/16 v17, 0x0

    .line 205
    .line 206
    const-string v14, "kCFBinaryPlistMarkerDict"

    .line 207
    .line 208
    const/16 v16, 0xd

    .line 209
    .line 210
    const/16 v18, 0xd0

    .line 211
    .line 212
    invoke-direct/range {v13 .. v18}, Lcom/apple/android/music/storeapi/bplist/d;-><init>(Ljava/lang/String;Ljava/lang/String;IZI)V

    .line 213
    .line 214
    .line 215
    sput-object v13, Lcom/apple/android/music/storeapi/bplist/d;->kCFBinaryPlistMarkerDict:Lcom/apple/android/music/storeapi/bplist/d;

    .line 216
    .line 217
    filled-new-array/range {v0 .. v13}, [Lcom/apple/android/music/storeapi/bplist/d;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    sput-object v0, Lcom/apple/android/music/storeapi/bplist/d;->$VALUES:[Lcom/apple/android/music/storeapi/bplist/d;

    .line 222
    .line 223
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IZI)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p5, p0, Lcom/apple/android/music/storeapi/bplist/d;->_value:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/storeapi/bplist/d;->_name:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p4, p0, Lcom/apple/android/music/storeapi/bplist/d;->_fixedLength:Z

    .line 9
    .line 10
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/storeapi/bplist/d;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/storeapi/bplist/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/storeapi/bplist/d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/storeapi/bplist/d;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/bplist/d;->$VALUES:[Lcom/apple/android/music/storeapi/bplist/d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/storeapi/bplist/d;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/storeapi/bplist/d;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/bplist/d;->_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
