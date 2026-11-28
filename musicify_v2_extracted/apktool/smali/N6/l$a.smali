.class public final enum LN6/l$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LN6/l$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LN6/l$a;

.field public static final enum BY_ALBUM_NAME:LN6/l$a;

.field public static final enum BY_ARTIST_NAME:LN6/l$a;

.field public static final enum BY_DATE_ADDED:LN6/l$a;

.field public static final enum BY_DATE_MODIFIED:LN6/l$a;

.field public static final enum BY_DATE_PLAYED:LN6/l$a;

.field public static final enum BY_DATE_RELEASED:LN6/l$a;

.field public static final enum BY_ENTITY_FILTER:LN6/l$a;

.field public static final enum BY_ENTITY_LIKE_DATE:LN6/l$a;

.field public static final enum BY_EXPECTED_RELEASE_DATE:LN6/l$a;

.field public static final enum BY_FOLDERS_FIRST:LN6/l$a;

.field public static final enum BY_PIN_POSITION:LN6/l$a;

.field public static final enum BY_PLAYBACK_INFO:LN6/l$a;

.field public static final enum BY_RECENTLY_ADDED:LN6/l$a;

.field public static final enum BY_RECENTLY_DOWNLOADED:LN6/l$a;

.field public static final enum BY_TITLE:LN6/l$a;

.field public static final enum BY_TITLE_ONLY:LN6/l$a;

.field public static final enum NONE:LN6/l$a;

.field private static allValues:[LN6/l$a;


# instance fields
.field private descriptor:I


# direct methods
.method static constructor <clinit>()V
    .locals 19

    .line 1
    new-instance v1, LN6/l$a;

    .line 2
    .line 3
    const-string v0, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2, v2}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v1, LN6/l$a;->NONE:LN6/l$a;

    .line 10
    .line 11
    new-instance v2, LN6/l$a;

    .line 12
    .line 13
    const-string v0, "BY_TITLE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v2, v0, v3, v3}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v2, LN6/l$a;->BY_TITLE:LN6/l$a;

    .line 20
    .line 21
    new-instance v3, LN6/l$a;

    .line 22
    .line 23
    const-string v0, "BY_DATE_ADDED"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v3, v0, v4, v4}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v3, LN6/l$a;->BY_DATE_ADDED:LN6/l$a;

    .line 30
    .line 31
    new-instance v4, LN6/l$a;

    .line 32
    .line 33
    const-string v0, "BY_ARTIST_NAME"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v4, v0, v5, v5}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v4, LN6/l$a;->BY_ARTIST_NAME:LN6/l$a;

    .line 40
    .line 41
    new-instance v5, LN6/l$a;

    .line 42
    .line 43
    const-string v0, "BY_ALBUM_NAME"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v5, v0, v6, v6}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v5, LN6/l$a;->BY_ALBUM_NAME:LN6/l$a;

    .line 50
    .line 51
    new-instance v6, LN6/l$a;

    .line 52
    .line 53
    const-string v0, "BY_RECENTLY_ADDED"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v6, v0, v7, v7}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v6, LN6/l$a;->BY_RECENTLY_ADDED:LN6/l$a;

    .line 60
    .line 61
    new-instance v7, LN6/l$a;

    .line 62
    .line 63
    const-string v0, "BY_DATE_MODIFIED"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v7, v0, v8, v8}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v7, LN6/l$a;->BY_DATE_MODIFIED:LN6/l$a;

    .line 70
    .line 71
    new-instance v8, LN6/l$a;

    .line 72
    .line 73
    const-string v0, "BY_DATE_RELEASED"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v8, v0, v9, v9}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v8, LN6/l$a;->BY_DATE_RELEASED:LN6/l$a;

    .line 80
    .line 81
    new-instance v9, LN6/l$a;

    .line 82
    .line 83
    const-string v0, "BY_TITLE_ONLY"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    invoke-direct {v9, v0, v10, v10}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v9, LN6/l$a;->BY_TITLE_ONLY:LN6/l$a;

    .line 91
    .line 92
    new-instance v10, LN6/l$a;

    .line 93
    .line 94
    const-string v0, "BY_PLAYBACK_INFO"

    .line 95
    .line 96
    const/16 v11, 0x9

    .line 97
    .line 98
    invoke-direct {v10, v0, v11, v11}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 99
    .line 100
    .line 101
    sput-object v10, LN6/l$a;->BY_PLAYBACK_INFO:LN6/l$a;

    .line 102
    .line 103
    new-instance v11, LN6/l$a;

    .line 104
    .line 105
    const-string v0, "BY_DATE_PLAYED"

    .line 106
    .line 107
    const/16 v12, 0xa

    .line 108
    .line 109
    invoke-direct {v11, v0, v12, v12}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 110
    .line 111
    .line 112
    sput-object v11, LN6/l$a;->BY_DATE_PLAYED:LN6/l$a;

    .line 113
    .line 114
    new-instance v12, LN6/l$a;

    .line 115
    .line 116
    const-string v0, "BY_RECENTLY_DOWNLOADED"

    .line 117
    .line 118
    const/16 v13, 0xb

    .line 119
    .line 120
    invoke-direct {v12, v0, v13, v13}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 121
    .line 122
    .line 123
    sput-object v12, LN6/l$a;->BY_RECENTLY_DOWNLOADED:LN6/l$a;

    .line 124
    .line 125
    new-instance v13, LN6/l$a;

    .line 126
    .line 127
    const-string v0, "BY_ENTITY_FILTER"

    .line 128
    .line 129
    const/16 v14, 0xc

    .line 130
    .line 131
    invoke-direct {v13, v0, v14, v14}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    sput-object v13, LN6/l$a;->BY_ENTITY_FILTER:LN6/l$a;

    .line 135
    .line 136
    new-instance v14, LN6/l$a;

    .line 137
    .line 138
    const-string v0, "BY_ENTITY_LIKE_DATE"

    .line 139
    .line 140
    const/16 v15, 0xd

    .line 141
    .line 142
    invoke-direct {v14, v0, v15, v15}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 143
    .line 144
    .line 145
    sput-object v14, LN6/l$a;->BY_ENTITY_LIKE_DATE:LN6/l$a;

    .line 146
    .line 147
    new-instance v15, LN6/l$a;

    .line 148
    .line 149
    const-string v0, "BY_FOLDERS_FIRST"

    .line 150
    .line 151
    move-object/from16 v16, v1

    .line 152
    .line 153
    const/16 v1, 0xe

    .line 154
    .line 155
    invoke-direct {v15, v0, v1, v1}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 156
    .line 157
    .line 158
    sput-object v15, LN6/l$a;->BY_FOLDERS_FIRST:LN6/l$a;

    .line 159
    .line 160
    new-instance v0, LN6/l$a;

    .line 161
    .line 162
    const-string v1, "BY_PIN_POSITION"

    .line 163
    .line 164
    move-object/from16 v17, v2

    .line 165
    .line 166
    const/16 v2, 0xf

    .line 167
    .line 168
    invoke-direct {v0, v1, v2, v2}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 169
    .line 170
    .line 171
    sput-object v0, LN6/l$a;->BY_PIN_POSITION:LN6/l$a;

    .line 172
    .line 173
    new-instance v1, LN6/l$a;

    .line 174
    .line 175
    const-string v2, "BY_EXPECTED_RELEASE_DATE"

    .line 176
    .line 177
    move-object/from16 v18, v0

    .line 178
    .line 179
    const/16 v0, 0x10

    .line 180
    .line 181
    invoke-direct {v1, v2, v0, v0}, LN6/l$a;-><init>(Ljava/lang/String;II)V

    .line 182
    .line 183
    .line 184
    sput-object v1, LN6/l$a;->BY_EXPECTED_RELEASE_DATE:LN6/l$a;

    .line 185
    .line 186
    move-object/from16 v2, v17

    .line 187
    .line 188
    move-object/from16 v17, v1

    .line 189
    .line 190
    move-object/from16 v1, v16

    .line 191
    .line 192
    move-object/from16 v16, v18

    .line 193
    .line 194
    filled-new-array/range {v1 .. v17}, [LN6/l$a;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    sput-object v0, LN6/l$a;->$VALUES:[LN6/l$a;

    .line 199
    .line 200
    invoke-static {}, LN6/l$a;->values()[LN6/l$a;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    sput-object v0, LN6/l$a;->allValues:[LN6/l$a;

    .line 205
    .line 206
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
    iput p3, p0, LN6/l$a;->descriptor:I

    .line 5
    .line 6
    return-void
.end method

.method public static a(I)LN6/l$a;
    .locals 1

    .line 1
    sget-object v0, LN6/l$a;->allValues:[LN6/l$a;

    .line 2
    .line 3
    aget-object p0, v0, p0

    .line 4
    .line 5
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LN6/l$a;
    .locals 1

    .line 1
    const-class v0, LN6/l$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LN6/l$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LN6/l$a;
    .locals 1

    .line 1
    sget-object v0, LN6/l$a;->$VALUES:[LN6/l$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [LN6/l$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LN6/l$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, LN6/l$a;->descriptor:I

    .line 2
    .line 3
    return p0
.end method
