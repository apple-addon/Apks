.class public final enum Lz9/f;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz9/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lz9/f;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lz9/f;

.field private static final $cachedSerializer$delegate:Lai/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lai/k<",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final enum ALBUMS:Lz9/f;

.field public static final enum ARTISTS:Lz9/f;

.field public static final enum CATEGORIES:Lz9/f;

.field public static final enum COMPOSERS:Lz9/f;

.field public static final enum CURATORS:Lz9/f;

.field public static final Companion:Lz9/f$a;

.field public static final enum MUSIC_VIDEOS:Lz9/f;

.field public static final enum NONE:Lz9/f;

.field public static final enum PLAYLISTS:Lz9/f;

.field public static final enum PROFILES:Lz9/f;

.field public static final enum RADIO_EPISODES:Lz9/f;

.field public static final enum RADIO_SHOWS:Lz9/f;

.field public static final enum RECORD_LABELS:Lz9/f;

.field public static final enum SONGS:Lz9/f;

.field public static final enum STATIONS:Lz9/f;

.field public static final enum TOP_RESULTS:Lz9/f;

.field public static final enum TV_MOVIES:Lz9/f;

.field public static final enum VIDEO_EXTRAS:Lz9/f;


# instance fields
.field private final filterName:Ljava/lang/String;

.field private final metricPageId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .line 1
    new-instance v1, Lz9/f;

    .line 2
    .line 3
    const-string v0, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "None"

    .line 7
    .line 8
    const-string v4, "none"

    .line 9
    .line 10
    invoke-direct {v1, v0, v2, v3, v4}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lz9/f;->NONE:Lz9/f;

    .line 14
    .line 15
    new-instance v2, Lz9/f;

    .line 16
    .line 17
    const-string v0, "TOP_RESULTS"

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    const-string v4, "TopResults"

    .line 21
    .line 22
    const-string v5, "top"

    .line 23
    .line 24
    invoke-direct {v2, v0, v3, v4, v5}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    sput-object v2, Lz9/f;->TOP_RESULTS:Lz9/f;

    .line 28
    .line 29
    new-instance v3, Lz9/f;

    .line 30
    .line 31
    const-string v0, "ARTISTS"

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    const-string v5, "Artists"

    .line 35
    .line 36
    const-string v6, "artist"

    .line 37
    .line 38
    invoke-direct {v3, v0, v4, v5, v6}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sput-object v3, Lz9/f;->ARTISTS:Lz9/f;

    .line 42
    .line 43
    new-instance v4, Lz9/f;

    .line 44
    .line 45
    const-string v0, "ALBUMS"

    .line 46
    .line 47
    const/4 v5, 0x3

    .line 48
    const-string v6, "Albums"

    .line 49
    .line 50
    const-string v7, "album"

    .line 51
    .line 52
    invoke-direct {v4, v0, v5, v6, v7}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    sput-object v4, Lz9/f;->ALBUMS:Lz9/f;

    .line 56
    .line 57
    new-instance v5, Lz9/f;

    .line 58
    .line 59
    const-string v0, "SONGS"

    .line 60
    .line 61
    const/4 v6, 0x4

    .line 62
    const-string v7, "Songs"

    .line 63
    .line 64
    const-string v8, "song"

    .line 65
    .line 66
    invoke-direct {v5, v0, v6, v7, v8}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sput-object v5, Lz9/f;->SONGS:Lz9/f;

    .line 70
    .line 71
    new-instance v6, Lz9/f;

    .line 72
    .line 73
    const-string v0, "PLAYLISTS"

    .line 74
    .line 75
    const/4 v7, 0x5

    .line 76
    const-string v8, "Playlists"

    .line 77
    .line 78
    const-string v9, "playlist"

    .line 79
    .line 80
    invoke-direct {v6, v0, v7, v8, v9}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v6, Lz9/f;->PLAYLISTS:Lz9/f;

    .line 84
    .line 85
    new-instance v7, Lz9/f;

    .line 86
    .line 87
    const-string v0, "RADIO_SHOWS"

    .line 88
    .line 89
    const/4 v8, 0x6

    .line 90
    const-string v9, "RadioShows"

    .line 91
    .line 92
    const-string v10, "radio_show"

    .line 93
    .line 94
    invoke-direct {v7, v0, v8, v9, v10}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    sput-object v7, Lz9/f;->RADIO_SHOWS:Lz9/f;

    .line 98
    .line 99
    new-instance v8, Lz9/f;

    .line 100
    .line 101
    const-string v0, "RADIO_EPISODES"

    .line 102
    .line 103
    const/4 v9, 0x7

    .line 104
    const-string v10, "RadioEpisodes"

    .line 105
    .line 106
    const-string v11, "radio_episode"

    .line 107
    .line 108
    invoke-direct {v8, v0, v9, v10, v11}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    sput-object v8, Lz9/f;->RADIO_EPISODES:Lz9/f;

    .line 112
    .line 113
    new-instance v9, Lz9/f;

    .line 114
    .line 115
    const-string v0, "STATIONS"

    .line 116
    .line 117
    const/16 v10, 0x8

    .line 118
    .line 119
    const-string v11, "Stations"

    .line 120
    .line 121
    const-string v12, "station"

    .line 122
    .line 123
    invoke-direct {v9, v0, v10, v11, v12}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    sput-object v9, Lz9/f;->STATIONS:Lz9/f;

    .line 127
    .line 128
    new-instance v10, Lz9/f;

    .line 129
    .line 130
    const-string v0, "MUSIC_VIDEOS"

    .line 131
    .line 132
    const/16 v11, 0x9

    .line 133
    .line 134
    const-string v12, "MusicVideos"

    .line 135
    .line 136
    const-string v13, "music_video"

    .line 137
    .line 138
    invoke-direct {v10, v0, v11, v12, v13}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    sput-object v10, Lz9/f;->MUSIC_VIDEOS:Lz9/f;

    .line 142
    .line 143
    new-instance v11, Lz9/f;

    .line 144
    .line 145
    const-string v0, "VIDEO_EXTRAS"

    .line 146
    .line 147
    const/16 v12, 0xa

    .line 148
    .line 149
    const-string v13, "VideoExtras"

    .line 150
    .line 151
    const-string v14, "video_extra"

    .line 152
    .line 153
    invoke-direct {v11, v0, v12, v13, v14}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    sput-object v11, Lz9/f;->VIDEO_EXTRAS:Lz9/f;

    .line 157
    .line 158
    new-instance v12, Lz9/f;

    .line 159
    .line 160
    const-string v0, "CATEGORIES"

    .line 161
    .line 162
    const/16 v13, 0xb

    .line 163
    .line 164
    const-string v14, "Categories"

    .line 165
    .line 166
    const-string v15, "category"

    .line 167
    .line 168
    invoke-direct {v12, v0, v13, v14, v15}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    sput-object v12, Lz9/f;->CATEGORIES:Lz9/f;

    .line 172
    .line 173
    new-instance v13, Lz9/f;

    .line 174
    .line 175
    const-string v0, "CURATORS"

    .line 176
    .line 177
    const/16 v14, 0xc

    .line 178
    .line 179
    const-string v15, "Curators"

    .line 180
    .line 181
    move-object/from16 v16, v1

    .line 182
    .line 183
    const-string v1, "curator"

    .line 184
    .line 185
    invoke-direct {v13, v0, v14, v15, v1}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    sput-object v13, Lz9/f;->CURATORS:Lz9/f;

    .line 189
    .line 190
    new-instance v14, Lz9/f;

    .line 191
    .line 192
    const-string v0, "PROFILES"

    .line 193
    .line 194
    const/16 v1, 0xd

    .line 195
    .line 196
    const-string v15, "Profiles"

    .line 197
    .line 198
    move-object/from16 v17, v2

    .line 199
    .line 200
    const-string v2, "profile"

    .line 201
    .line 202
    invoke-direct {v14, v0, v1, v15, v2}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    sput-object v14, Lz9/f;->PROFILES:Lz9/f;

    .line 206
    .line 207
    new-instance v15, Lz9/f;

    .line 208
    .line 209
    const-string v0, "COMPOSERS"

    .line 210
    .line 211
    const/16 v1, 0xe

    .line 212
    .line 213
    const-string v2, "Composers"

    .line 214
    .line 215
    move-object/from16 v18, v3

    .line 216
    .line 217
    const-string v3, "composer"

    .line 218
    .line 219
    invoke-direct {v15, v0, v1, v2, v3}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    sput-object v15, Lz9/f;->COMPOSERS:Lz9/f;

    .line 223
    .line 224
    new-instance v0, Lz9/f;

    .line 225
    .line 226
    const-string v1, "TV_MOVIES"

    .line 227
    .line 228
    const/16 v2, 0xf

    .line 229
    .line 230
    const-string v3, "TVMovies"

    .line 231
    .line 232
    move-object/from16 v19, v4

    .line 233
    .line 234
    const-string v4, "tv_movies"

    .line 235
    .line 236
    invoke-direct {v0, v1, v2, v3, v4}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    sput-object v0, Lz9/f;->TV_MOVIES:Lz9/f;

    .line 240
    .line 241
    new-instance v1, Lz9/f;

    .line 242
    .line 243
    const-string v2, "RECORD_LABELS"

    .line 244
    .line 245
    const/16 v3, 0x10

    .line 246
    .line 247
    const-string v4, "RecordLabels"

    .line 248
    .line 249
    move-object/from16 v20, v0

    .line 250
    .line 251
    const-string v0, "record_label"

    .line 252
    .line 253
    invoke-direct {v1, v2, v3, v4, v0}, Lz9/f;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    sput-object v1, Lz9/f;->RECORD_LABELS:Lz9/f;

    .line 257
    .line 258
    move-object/from16 v2, v17

    .line 259
    .line 260
    move-object/from16 v3, v18

    .line 261
    .line 262
    move-object/from16 v4, v19

    .line 263
    .line 264
    move-object/from16 v17, v1

    .line 265
    .line 266
    move-object/from16 v1, v16

    .line 267
    .line 268
    move-object/from16 v16, v20

    .line 269
    .line 270
    filled-new-array/range {v1 .. v17}, [Lz9/f;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    sput-object v0, Lz9/f;->$VALUES:[Lz9/f;

    .line 275
    .line 276
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    sput-object v0, Lz9/f;->$ENTRIES:Lhi/a;

    .line 281
    .line 282
    new-instance v0, Lz9/f$a;

    .line 283
    .line 284
    invoke-direct {v0}, Lz9/f$a;-><init>()V

    .line 285
    .line 286
    .line 287
    sput-object v0, Lz9/f;->Companion:Lz9/f$a;

    .line 288
    .line 289
    sget-object v0, Lai/m;->PUBLICATION:Lai/m;

    .line 290
    .line 291
    new-instance v1, LRb/h;

    .line 292
    .line 293
    const/4 v2, 0x7

    .line 294
    invoke-direct {v1, v2}, LRb/h;-><init>(I)V

    .line 295
    .line 296
    .line 297
    invoke-static {v0, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    sput-object v0, Lz9/f;->$cachedSerializer$delegate:Lai/k;

    .line 302
    .line 303
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lz9/f;->filterName:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, Lz9/f;->metricPageId:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public static final synthetic a()Lai/k;
    .locals 1

    .line 1
    sget-object v0, Lz9/f;->$cachedSerializer$delegate:Lai/k;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lz9/f;
    .locals 1

    .line 1
    const-class v0, Lz9/f;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lz9/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lz9/f;
    .locals 1

    .line 1
    sget-object v0, Lz9/f;->$VALUES:[Lz9/f;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lz9/f;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lz9/f;->filterName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lz9/f;->metricPageId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
