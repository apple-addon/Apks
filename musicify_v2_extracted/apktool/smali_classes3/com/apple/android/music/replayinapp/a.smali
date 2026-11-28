.class public final enum Lcom/apple/android/music/replayinapp/a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/replayinapp/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/replayinapp/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/replayinapp/a;

.field public static final enum AllTimeSummary:Lcom/apple/android/music/replayinapp/a;

.field public static final enum AllTimeTopAlbum:Lcom/apple/android/music/replayinapp/a;

.field public static final enum AllTimeTopArtist:Lcom/apple/android/music/replayinapp/a;

.field public static final enum AllTimeTopSong:Lcom/apple/android/music/replayinapp/a;

.field public static final Companion:Lcom/apple/android/music/replayinapp/a$a;

.field public static final enum Milestone:Lcom/apple/android/music/replayinapp/a;

.field public static final enum MonthlySummary:Lcom/apple/android/music/replayinapp/a;

.field public static final enum MonthlyTopAlbums:Lcom/apple/android/music/replayinapp/a;

.field public static final enum MonthlyTopArtists:Lcom/apple/android/music/replayinapp/a;

.field public static final enum MonthlyTopSongs:Lcom/apple/android/music/replayinapp/a;

.field public static final enum TopAlbumByMonth:Lcom/apple/android/music/replayinapp/a;

.field public static final enum TopArtistByMonth:Lcom/apple/android/music/replayinapp/a;

.field public static final enum TopSongByMonth:Lcom/apple/android/music/replayinapp/a;

.field public static final enum YearSummaryAlbumComparison:Lcom/apple/android/music/replayinapp/a;

.field public static final enum YearSummaryArtistComparison:Lcom/apple/android/music/replayinapp/a;

.field public static final enum YearSummarySongComparison:Lcom/apple/android/music/replayinapp/a;

.field public static final enum YearlySummary:Lcom/apple/android/music/replayinapp/a;

.field public static final enum YearlyTopAlbums:Lcom/apple/android/music/replayinapp/a;

.field public static final enum YearlyTopArtists:Lcom/apple/android/music/replayinapp/a;

.field public static final enum YearlyTopGenres:Lcom/apple/android/music/replayinapp/a;

.field public static final enum YearlyTopSongs:Lcom/apple/android/music/replayinapp/a;


# instance fields
.field private final kind:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 23

    .line 1
    new-instance v1, Lcom/apple/android/music/replayinapp/a;

    .line 2
    .line 3
    const-string v0, "monthly-summary"

    .line 4
    .line 5
    const-string v2, "MonthlySummary"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v1, v2, v3, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v1, Lcom/apple/android/music/replayinapp/a;->MonthlySummary:Lcom/apple/android/music/replayinapp/a;

    .line 12
    .line 13
    new-instance v2, Lcom/apple/android/music/replayinapp/a;

    .line 14
    .line 15
    const-string v0, "monthly-top-artists"

    .line 16
    .line 17
    const-string v3, "MonthlyTopArtists"

    .line 18
    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-direct {v2, v3, v4, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v2, Lcom/apple/android/music/replayinapp/a;->MonthlyTopArtists:Lcom/apple/android/music/replayinapp/a;

    .line 24
    .line 25
    new-instance v3, Lcom/apple/android/music/replayinapp/a;

    .line 26
    .line 27
    const-string v0, "monthly-top-songs"

    .line 28
    .line 29
    const-string v4, "MonthlyTopSongs"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    invoke-direct {v3, v4, v5, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v3, Lcom/apple/android/music/replayinapp/a;->MonthlyTopSongs:Lcom/apple/android/music/replayinapp/a;

    .line 36
    .line 37
    new-instance v4, Lcom/apple/android/music/replayinapp/a;

    .line 38
    .line 39
    const-string v0, "monthly-top-albums"

    .line 40
    .line 41
    const-string v5, "MonthlyTopAlbums"

    .line 42
    .line 43
    const/4 v6, 0x3

    .line 44
    invoke-direct {v4, v5, v6, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v4, Lcom/apple/android/music/replayinapp/a;->MonthlyTopAlbums:Lcom/apple/android/music/replayinapp/a;

    .line 48
    .line 49
    new-instance v5, Lcom/apple/android/music/replayinapp/a;

    .line 50
    .line 51
    const-string v0, "yearly-summary"

    .line 52
    .line 53
    const-string v6, "YearlySummary"

    .line 54
    .line 55
    const/4 v7, 0x4

    .line 56
    invoke-direct {v5, v6, v7, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Lcom/apple/android/music/replayinapp/a;->YearlySummary:Lcom/apple/android/music/replayinapp/a;

    .line 60
    .line 61
    new-instance v6, Lcom/apple/android/music/replayinapp/a;

    .line 62
    .line 63
    const-string v0, "yearly-top-artists"

    .line 64
    .line 65
    const-string v7, "YearlyTopArtists"

    .line 66
    .line 67
    const/4 v8, 0x5

    .line 68
    invoke-direct {v6, v7, v8, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v6, Lcom/apple/android/music/replayinapp/a;->YearlyTopArtists:Lcom/apple/android/music/replayinapp/a;

    .line 72
    .line 73
    new-instance v7, Lcom/apple/android/music/replayinapp/a;

    .line 74
    .line 75
    const-string v0, "yearly-top-songs"

    .line 76
    .line 77
    const-string v8, "YearlyTopSongs"

    .line 78
    .line 79
    const/4 v9, 0x6

    .line 80
    invoke-direct {v7, v8, v9, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v7, Lcom/apple/android/music/replayinapp/a;->YearlyTopSongs:Lcom/apple/android/music/replayinapp/a;

    .line 84
    .line 85
    new-instance v8, Lcom/apple/android/music/replayinapp/a;

    .line 86
    .line 87
    const-string v0, "yearly-top-albums"

    .line 88
    .line 89
    const-string v9, "YearlyTopAlbums"

    .line 90
    .line 91
    const/4 v10, 0x7

    .line 92
    invoke-direct {v8, v9, v10, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v8, Lcom/apple/android/music/replayinapp/a;->YearlyTopAlbums:Lcom/apple/android/music/replayinapp/a;

    .line 96
    .line 97
    new-instance v9, Lcom/apple/android/music/replayinapp/a;

    .line 98
    .line 99
    const-string v0, "yearly-top-genres"

    .line 100
    .line 101
    const-string v10, "YearlyTopGenres"

    .line 102
    .line 103
    const/16 v11, 0x8

    .line 104
    .line 105
    invoke-direct {v9, v10, v11, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sput-object v9, Lcom/apple/android/music/replayinapp/a;->YearlyTopGenres:Lcom/apple/android/music/replayinapp/a;

    .line 109
    .line 110
    new-instance v10, Lcom/apple/android/music/replayinapp/a;

    .line 111
    .line 112
    const-string v0, "top-artist-by-month"

    .line 113
    .line 114
    const-string v11, "TopArtistByMonth"

    .line 115
    .line 116
    const/16 v12, 0x9

    .line 117
    .line 118
    invoke-direct {v10, v11, v12, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sput-object v10, Lcom/apple/android/music/replayinapp/a;->TopArtistByMonth:Lcom/apple/android/music/replayinapp/a;

    .line 122
    .line 123
    new-instance v11, Lcom/apple/android/music/replayinapp/a;

    .line 124
    .line 125
    const-string v0, "top-song-by-month"

    .line 126
    .line 127
    const-string v12, "TopSongByMonth"

    .line 128
    .line 129
    const/16 v13, 0xa

    .line 130
    .line 131
    invoke-direct {v11, v12, v13, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 132
    .line 133
    .line 134
    sput-object v11, Lcom/apple/android/music/replayinapp/a;->TopSongByMonth:Lcom/apple/android/music/replayinapp/a;

    .line 135
    .line 136
    new-instance v12, Lcom/apple/android/music/replayinapp/a;

    .line 137
    .line 138
    const-string v0, "top-album-by-month"

    .line 139
    .line 140
    const-string v13, "TopAlbumByMonth"

    .line 141
    .line 142
    const/16 v14, 0xb

    .line 143
    .line 144
    invoke-direct {v12, v13, v14, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 145
    .line 146
    .line 147
    sput-object v12, Lcom/apple/android/music/replayinapp/a;->TopAlbumByMonth:Lcom/apple/android/music/replayinapp/a;

    .line 148
    .line 149
    new-instance v13, Lcom/apple/android/music/replayinapp/a;

    .line 150
    .line 151
    const-string v0, "year-summary-artist-comparison"

    .line 152
    .line 153
    const-string v14, "YearSummaryArtistComparison"

    .line 154
    .line 155
    const/16 v15, 0xc

    .line 156
    .line 157
    invoke-direct {v13, v14, v15, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 158
    .line 159
    .line 160
    sput-object v13, Lcom/apple/android/music/replayinapp/a;->YearSummaryArtistComparison:Lcom/apple/android/music/replayinapp/a;

    .line 161
    .line 162
    new-instance v14, Lcom/apple/android/music/replayinapp/a;

    .line 163
    .line 164
    const-string v0, "year-summary-album-comparison"

    .line 165
    .line 166
    const-string v15, "YearSummaryAlbumComparison"

    .line 167
    .line 168
    move-object/from16 v16, v1

    .line 169
    .line 170
    const/16 v1, 0xd

    .line 171
    .line 172
    invoke-direct {v14, v15, v1, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 173
    .line 174
    .line 175
    sput-object v14, Lcom/apple/android/music/replayinapp/a;->YearSummaryAlbumComparison:Lcom/apple/android/music/replayinapp/a;

    .line 176
    .line 177
    new-instance v15, Lcom/apple/android/music/replayinapp/a;

    .line 178
    .line 179
    const-string v0, "year-summary-song-comparison"

    .line 180
    .line 181
    const-string v1, "YearSummarySongComparison"

    .line 182
    .line 183
    move-object/from16 v17, v2

    .line 184
    .line 185
    const/16 v2, 0xe

    .line 186
    .line 187
    invoke-direct {v15, v1, v2, v0}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 188
    .line 189
    .line 190
    sput-object v15, Lcom/apple/android/music/replayinapp/a;->YearSummarySongComparison:Lcom/apple/android/music/replayinapp/a;

    .line 191
    .line 192
    new-instance v0, Lcom/apple/android/music/replayinapp/a;

    .line 193
    .line 194
    const-string v1, "all-time-summary"

    .line 195
    .line 196
    const-string v2, "AllTimeSummary"

    .line 197
    .line 198
    move-object/from16 v18, v3

    .line 199
    .line 200
    const/16 v3, 0xf

    .line 201
    .line 202
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 203
    .line 204
    .line 205
    sput-object v0, Lcom/apple/android/music/replayinapp/a;->AllTimeSummary:Lcom/apple/android/music/replayinapp/a;

    .line 206
    .line 207
    new-instance v1, Lcom/apple/android/music/replayinapp/a;

    .line 208
    .line 209
    const-string v2, "all-time-top-artists"

    .line 210
    .line 211
    const-string v3, "AllTimeTopArtist"

    .line 212
    .line 213
    move-object/from16 v19, v0

    .line 214
    .line 215
    const/16 v0, 0x10

    .line 216
    .line 217
    invoke-direct {v1, v3, v0, v2}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 218
    .line 219
    .line 220
    sput-object v1, Lcom/apple/android/music/replayinapp/a;->AllTimeTopArtist:Lcom/apple/android/music/replayinapp/a;

    .line 221
    .line 222
    new-instance v0, Lcom/apple/android/music/replayinapp/a;

    .line 223
    .line 224
    const-string v2, "all-time-top-songs"

    .line 225
    .line 226
    const-string v3, "AllTimeTopSong"

    .line 227
    .line 228
    move-object/from16 v20, v1

    .line 229
    .line 230
    const/16 v1, 0x11

    .line 231
    .line 232
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 233
    .line 234
    .line 235
    sput-object v0, Lcom/apple/android/music/replayinapp/a;->AllTimeTopSong:Lcom/apple/android/music/replayinapp/a;

    .line 236
    .line 237
    new-instance v1, Lcom/apple/android/music/replayinapp/a;

    .line 238
    .line 239
    const-string v2, "all-time-top-albums"

    .line 240
    .line 241
    const-string v3, "AllTimeTopAlbum"

    .line 242
    .line 243
    move-object/from16 v21, v0

    .line 244
    .line 245
    const/16 v0, 0x12

    .line 246
    .line 247
    invoke-direct {v1, v3, v0, v2}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 248
    .line 249
    .line 250
    sput-object v1, Lcom/apple/android/music/replayinapp/a;->AllTimeTopAlbum:Lcom/apple/android/music/replayinapp/a;

    .line 251
    .line 252
    new-instance v0, Lcom/apple/android/music/replayinapp/a;

    .line 253
    .line 254
    const-string v2, "milestone"

    .line 255
    .line 256
    const-string v3, "Milestone"

    .line 257
    .line 258
    move-object/from16 v22, v1

    .line 259
    .line 260
    const/16 v1, 0x13

    .line 261
    .line 262
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/replayinapp/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 263
    .line 264
    .line 265
    sput-object v0, Lcom/apple/android/music/replayinapp/a;->Milestone:Lcom/apple/android/music/replayinapp/a;

    .line 266
    .line 267
    move-object/from16 v1, v16

    .line 268
    .line 269
    move-object/from16 v2, v17

    .line 270
    .line 271
    move-object/from16 v3, v18

    .line 272
    .line 273
    move-object/from16 v16, v19

    .line 274
    .line 275
    move-object/from16 v17, v20

    .line 276
    .line 277
    move-object/from16 v18, v21

    .line 278
    .line 279
    move-object/from16 v19, v22

    .line 280
    .line 281
    move-object/from16 v20, v0

    .line 282
    .line 283
    filled-new-array/range {v1 .. v20}, [Lcom/apple/android/music/replayinapp/a;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    sput-object v0, Lcom/apple/android/music/replayinapp/a;->$VALUES:[Lcom/apple/android/music/replayinapp/a;

    .line 288
    .line 289
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    sput-object v0, Lcom/apple/android/music/replayinapp/a;->$ENTRIES:Lhi/a;

    .line 294
    .line 295
    new-instance v0, Lcom/apple/android/music/replayinapp/a$a;

    .line 296
    .line 297
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 298
    .line 299
    .line 300
    sput-object v0, Lcom/apple/android/music/replayinapp/a;->Companion:Lcom/apple/android/music/replayinapp/a$a;

    .line 301
    .line 302
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/replayinapp/a;->kind:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/replayinapp/a;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/replayinapp/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/replayinapp/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/replayinapp/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/replayinapp/a;->$VALUES:[Lcom/apple/android/music/replayinapp/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/replayinapp/a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/a;->kind:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
