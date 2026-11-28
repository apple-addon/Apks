.class public final enum Lcom/apple/android/music/library/model/LibrarySections;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum COMPILATIONS:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum CURRENTLY_DOWNLOADING:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum GENRES:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final MADE_FOR_YOU_TARGET_ID:Ljava/lang/String; = "MadeForYou"

.field public static final enum MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum PINS:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum RECENTLY_ADDED:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

.field public static final enum SONGS:Lcom/apple/android/music/library/model/LibrarySections;


# instance fields
.field private final iconResource:I

.field private isEnabled:Z

.field private final isHidden:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final playActivityFeatureName:Ljava/lang/String;

.field private final position:I

.field private final titleResourceId:I


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/library/model/LibrarySections;
    .locals 14

    .line 1
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->SONGS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 8
    .line 9
    sget-object v4, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 10
    .line 11
    sget-object v5, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 12
    .line 13
    sget-object v6, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 14
    .line 15
    sget-object v7, Lcom/apple/android/music/library/model/LibrarySections;->COMPILATIONS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 16
    .line 17
    sget-object v8, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 18
    .line 19
    sget-object v9, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 20
    .line 21
    sget-object v10, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 22
    .line 23
    sget-object v11, Lcom/apple/android/music/library/model/LibrarySections;->RECENTLY_ADDED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 24
    .line 25
    sget-object v12, Lcom/apple/android/music/library/model/LibrarySections;->PINS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 26
    .line 27
    sget-object v13, Lcom/apple/android/music/library/model/LibrarySections;->CURRENTLY_DOWNLOADING:Lcom/apple/android/music/library/model/LibrarySections;

    .line 28
    .line 29
    filled-new-array/range {v0 .. v13}, [Lcom/apple/android/music/library/model/LibrarySections;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    const-string v5, "playlists"

    .line 4
    .line 5
    const v6, 0x7f08053a

    .line 6
    .line 7
    .line 8
    const-string v1, "PLAYLISTS"

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const v3, 0x7f14080c

    .line 12
    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 19
    .line 20
    new-instance v1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 21
    .line 22
    const-string v6, "artists"

    .line 23
    .line 24
    const v7, 0x7f080533

    .line 25
    .line 26
    .line 27
    const-string v2, "ARTISTS"

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    const v4, 0x7f14020f

    .line 31
    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    sput-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 38
    .line 39
    new-instance v2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 40
    .line 41
    const-string v7, "albums"

    .line 42
    .line 43
    const v8, 0x7f080532

    .line 44
    .line 45
    .line 46
    const-string v3, "ALBUMS"

    .line 47
    .line 48
    const/4 v4, 0x2

    .line 49
    const v5, 0x7f14018d

    .line 50
    .line 51
    .line 52
    const/4 v6, 0x2

    .line 53
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    sput-object v2, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 57
    .line 58
    new-instance v3, Lcom/apple/android/music/library/model/LibrarySections;

    .line 59
    .line 60
    const-string v8, "songs"

    .line 61
    .line 62
    const v9, 0x7f08053c

    .line 63
    .line 64
    .line 65
    const-string v4, "SONGS"

    .line 66
    .line 67
    const/4 v5, 0x3

    .line 68
    const v6, 0x7f140ab4

    .line 69
    .line 70
    .line 71
    const/4 v7, 0x3

    .line 72
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    sput-object v3, Lcom/apple/android/music/library/model/LibrarySections;->SONGS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 76
    .line 77
    new-instance v4, Lcom/apple/android/music/library/model/LibrarySections;

    .line 78
    .line 79
    const-string v9, "made_for_you"

    .line 80
    .line 81
    const v10, 0x7f080538

    .line 82
    .line 83
    .line 84
    const-string v5, "MADEFORYOU"

    .line 85
    .line 86
    const/4 v6, 0x4

    .line 87
    const v7, 0x7f1406aa

    .line 88
    .line 89
    .line 90
    const/4 v8, 0x4

    .line 91
    invoke-direct/range {v4 .. v10}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 92
    .line 93
    .line 94
    sput-object v4, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 95
    .line 96
    new-instance v5, Lcom/apple/android/music/library/model/LibrarySections;

    .line 97
    .line 98
    const-string v10, "music_videos"

    .line 99
    .line 100
    const v11, 0x7f080539

    .line 101
    .line 102
    .line 103
    const-string v6, "MUSICVIDEOS"

    .line 104
    .line 105
    const/4 v7, 0x5

    .line 106
    const v8, 0x7f140b04

    .line 107
    .line 108
    .line 109
    const/4 v9, 0x5

    .line 110
    invoke-direct/range {v5 .. v11}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 111
    .line 112
    .line 113
    sput-object v5, Lcom/apple/android/music/library/model/LibrarySections;->MUSICVIDEOS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 114
    .line 115
    new-instance v6, Lcom/apple/android/music/library/model/LibrarySections;

    .line 116
    .line 117
    const-string v11, "genres"

    .line 118
    .line 119
    const v12, 0x7f080537

    .line 120
    .line 121
    .line 122
    const-string v7, "GENRES"

    .line 123
    .line 124
    const/4 v8, 0x6

    .line 125
    const v9, 0x7f14058d

    .line 126
    .line 127
    .line 128
    const/4 v10, 0x6

    .line 129
    invoke-direct/range {v6 .. v12}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 130
    .line 131
    .line 132
    sput-object v6, Lcom/apple/android/music/library/model/LibrarySections;->GENRES:Lcom/apple/android/music/library/model/LibrarySections;

    .line 133
    .line 134
    new-instance v7, Lcom/apple/android/music/library/model/LibrarySections;

    .line 135
    .line 136
    const-string v12, "compilations"

    .line 137
    .line 138
    const v13, 0x7f080534

    .line 139
    .line 140
    .line 141
    const-string v8, "COMPILATIONS"

    .line 142
    .line 143
    const/4 v9, 0x7

    .line 144
    const v10, 0x7f140353

    .line 145
    .line 146
    .line 147
    const/4 v11, 0x7

    .line 148
    invoke-direct/range {v7 .. v13}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 149
    .line 150
    .line 151
    sput-object v7, Lcom/apple/android/music/library/model/LibrarySections;->COMPILATIONS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 152
    .line 153
    new-instance v0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 154
    .line 155
    const-string v5, "composers"

    .line 156
    .line 157
    const v6, 0x7f080535

    .line 158
    .line 159
    .line 160
    const-string v1, "COMPOSERS"

    .line 161
    .line 162
    const/16 v2, 0x8

    .line 163
    .line 164
    const v3, 0x7f14036a

    .line 165
    .line 166
    .line 167
    const/16 v4, 0x8

    .line 168
    .line 169
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 170
    .line 171
    .line 172
    sput-object v0, Lcom/apple/android/music/library/model/LibrarySections;->COMPOSERS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 173
    .line 174
    new-instance v1, Lcom/apple/android/music/library/model/LibrarySections;

    .line 175
    .line 176
    const-string v6, "downloaded_music"

    .line 177
    .line 178
    const v7, 0x7f080536

    .line 179
    .line 180
    .line 181
    const-string v2, "DOWNLOADED"

    .line 182
    .line 183
    const/16 v3, 0x9

    .line 184
    .line 185
    const v4, 0x7f140487

    .line 186
    .line 187
    .line 188
    const/16 v5, 0x9

    .line 189
    .line 190
    invoke-direct/range {v1 .. v7}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 191
    .line 192
    .line 193
    sput-object v1, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 194
    .line 195
    new-instance v2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 196
    .line 197
    const-string v7, "tv_and_movies"

    .line 198
    .line 199
    const v8, 0x7f08053d

    .line 200
    .line 201
    .line 202
    const-string v3, "SHOWS"

    .line 203
    .line 204
    const/16 v4, 0xa

    .line 205
    .line 206
    const v5, 0x7f140a08

    .line 207
    .line 208
    .line 209
    const/16 v6, 0xa

    .line 210
    .line 211
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 212
    .line 213
    .line 214
    sput-object v2, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 215
    .line 216
    new-instance v3, Lcom/apple/android/music/library/model/LibrarySections;

    .line 217
    .line 218
    const v9, 0x7f08053b

    .line 219
    .line 220
    .line 221
    const/4 v10, 0x1

    .line 222
    const-string v4, "RECENTLY_ADDED"

    .line 223
    .line 224
    const/16 v5, 0xb

    .line 225
    .line 226
    const v6, 0x7f140861

    .line 227
    .line 228
    .line 229
    const/16 v7, 0xb

    .line 230
    .line 231
    const-string v8, "recently_added"

    .line 232
    .line 233
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;IZ)V

    .line 234
    .line 235
    .line 236
    sput-object v3, Lcom/apple/android/music/library/model/LibrarySections;->RECENTLY_ADDED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 237
    .line 238
    new-instance v4, Lcom/apple/android/music/library/model/LibrarySections;

    .line 239
    .line 240
    const v10, 0x7f080338

    .line 241
    .line 242
    .line 243
    const/4 v11, 0x1

    .line 244
    const-string v5, "PINS"

    .line 245
    .line 246
    const/16 v6, 0xc

    .line 247
    .line 248
    const v7, 0x7f1407c5

    .line 249
    .line 250
    .line 251
    const/16 v8, 0xc

    .line 252
    .line 253
    const-string v9, "pins"

    .line 254
    .line 255
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;IZ)V

    .line 256
    .line 257
    .line 258
    sput-object v4, Lcom/apple/android/music/library/model/LibrarySections;->PINS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 259
    .line 260
    new-instance v5, Lcom/apple/android/music/library/model/LibrarySections;

    .line 261
    .line 262
    const v11, 0x7f080536

    .line 263
    .line 264
    .line 265
    const/4 v12, 0x1

    .line 266
    const-string v6, "CURRENTLY_DOWNLOADING"

    .line 267
    .line 268
    const/16 v7, 0xd

    .line 269
    .line 270
    const v8, 0x7f140489

    .line 271
    .line 272
    .line 273
    const/16 v9, 0xd

    .line 274
    .line 275
    const-string v10, "currently_downloading"

    .line 276
    .line 277
    invoke-direct/range {v5 .. v12}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;IZ)V

    .line 278
    .line 279
    .line 280
    sput-object v5, Lcom/apple/android/music/library/model/LibrarySections;->CURRENTLY_DOWNLOADING:Lcom/apple/android/music/library/model/LibrarySections;

    .line 281
    .line 282
    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->$values()[Lcom/apple/android/music/library/model/LibrarySections;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    sput-object v0, Lcom/apple/android/music/library/model/LibrarySections;->$VALUES:[Lcom/apple/android/music/library/model/LibrarySections;

    .line 287
    .line 288
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IIILjava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled:Z

    .line 3
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/apple/android/music/library/model/LibrarySections;->isHidden:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    iput p3, p0, Lcom/apple/android/music/library/model/LibrarySections;->titleResourceId:I

    .line 5
    iput p4, p0, Lcom/apple/android/music/library/model/LibrarySections;->position:I

    .line 6
    iput-object p5, p0, Lcom/apple/android/music/library/model/LibrarySections;->playActivityFeatureName:Ljava/lang/String;

    .line 7
    iput p6, p0, Lcom/apple/android/music/library/model/LibrarySections;->iconResource:I

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IIILjava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/String;",
            "IZ)V"
        }
    .end annotation

    .line 8
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/library/model/LibrarySections;-><init>(Ljava/lang/String;IIILjava/lang/String;I)V

    .line 9
    invoke-virtual {p0, p7}, Lcom/apple/android/music/library/model/LibrarySections;->setHidden(Z)V

    return-void
.end method

.method public static getDefaultEnabledSections(Z)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->PINS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->SONGS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    if-nez p0, :cond_0

    .line 39
    .line 40
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 41
    .line 42
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_0
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->SHOWS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    sget-object p0, Lcom/apple/android/music/library/model/LibrarySections;->RECENTLY_ADDED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 51
    .line 52
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    return-object v0
.end method

.method public static getItemAtPosition(I)Lcom/apple/android/music/library/model/LibrarySections;
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/music/library/model/LibrarySections;->values()[Lcom/apple/android/music/library/model/LibrarySections;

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
    invoke-virtual {v3}, Lcom/apple/android/music/library/model/LibrarySections;->getPosition()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    if-ne v4, p0, :cond_0

    .line 16
    .line 17
    return-object v3

    .line 18
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/library/model/LibrarySections;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/library/model/LibrarySections;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->$VALUES:[Lcom/apple/android/music/library/model/LibrarySections;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/library/model/LibrarySections;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/library/model/LibrarySections;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getIconResource()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/model/LibrarySections;->iconResource:I

    .line 2
    .line 3
    return p0
.end method

.method public getPlayActivityFeatureName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibrarySections;->playActivityFeatureName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPosition()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/model/LibrarySections;->position:I

    .line 2
    .line 3
    return p0
.end method

.method public getTitleResourceId()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/library/model/LibrarySections;->titleResourceId:I

    .line 2
    .line 3
    return p0
.end method

.method public isEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public isHidden()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibrarySections;->isHidden:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public setEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/library/model/LibrarySections;->isEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public setHidden(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/model/LibrarySections;->isHidden:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
