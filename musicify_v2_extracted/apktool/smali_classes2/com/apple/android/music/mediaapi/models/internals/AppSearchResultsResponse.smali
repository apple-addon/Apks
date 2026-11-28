.class public final Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0010\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0008\u0010\u000c\u001a\u0004\u0018\u00010\tJ\u0008\u0010\r\u001a\u0004\u0018\u00010\tJ\u0008\u0010\u000e\u001a\u0004\u0018\u00010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;",
        "",
        "searchResultsResponse",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "<init>",
        "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V",
        "getSearchResultsResponse",
        "()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "getResponseOfType",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;",
        "type",
        "",
        "getSharedPlaylist",
        "getSharedTop",
        "getTop",
        "ResultDisplayDetails",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getResponseOfType(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->TOP:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    return-object v1

    .line 29
    :cond_1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->ARTIST:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getArtist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_2
    return-object v1

    .line 51
    :cond_3
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->ALBUM:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 64
    .line 65
    if-eqz p0, :cond_4

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getAlbum()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :cond_4
    return-object v1

    .line 73
    :cond_5
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->SONG:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 86
    .line 87
    if-eqz p0, :cond_6

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getSong()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_6
    return-object v1

    .line 95
    :cond_7
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->PLAYLIST:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_9

    .line 106
    .line 107
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 108
    .line 109
    if-eqz p0, :cond_8

    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    return-object p0

    .line 116
    :cond_8
    return-object v1

    .line 117
    :cond_9
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->RADIO_EPISODE:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 118
    .line 119
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_b

    .line 128
    .line 129
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 130
    .line 131
    if-eqz p0, :cond_a

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getRadio_episode()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    return-object p0

    .line 138
    :cond_a
    return-object v1

    .line 139
    :cond_b
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->RADIO_SHOW:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_d

    .line 150
    .line 151
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 152
    .line 153
    if-eqz p0, :cond_c

    .line 154
    .line 155
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getRadio_show()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    return-object p0

    .line 160
    :cond_c
    return-object v1

    .line 161
    :cond_d
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->STATIONS:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_f

    .line 172
    .line 173
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 174
    .line 175
    if-eqz p0, :cond_e

    .line 176
    .line 177
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getStation()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    return-object p0

    .line 182
    :cond_e
    return-object v1

    .line 183
    :cond_f
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->MUSIC_VIDEOS:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 184
    .line 185
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-eqz v0, :cond_11

    .line 194
    .line 195
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 196
    .line 197
    if-eqz p0, :cond_10

    .line 198
    .line 199
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getMusic_video()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    return-object p0

    .line 204
    :cond_10
    return-object v1

    .line 205
    :cond_11
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->CATEGORIES:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 206
    .line 207
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_13

    .line 216
    .line 217
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 218
    .line 219
    if-eqz p0, :cond_12

    .line 220
    .line 221
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getCategory()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    return-object p0

    .line 226
    :cond_12
    return-object v1

    .line 227
    :cond_13
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->CURATOR:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 228
    .line 229
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_15

    .line 238
    .line 239
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 240
    .line 241
    if-eqz p0, :cond_14

    .line 242
    .line 243
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getCurator()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    return-object p0

    .line 248
    :cond_14
    return-object v1

    .line 249
    :cond_15
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->VIDEO_EXTRAS:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 250
    .line 251
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_17

    .line 260
    .line 261
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 262
    .line 263
    if-eqz p0, :cond_16

    .line 264
    .line 265
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getVideo_extra()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    return-object p0

    .line 270
    :cond_16
    return-object v1

    .line 271
    :cond_17
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->RECORD_LABEL:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 272
    .line 273
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    if-eqz v0, :cond_19

    .line 282
    .line 283
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 284
    .line 285
    if-eqz p0, :cond_18

    .line 286
    .line 287
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getRecord_label()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    return-object p0

    .line 292
    :cond_18
    return-object v1

    .line 293
    :cond_19
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->PROFILES:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 294
    .line 295
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v0

    .line 303
    if-eqz v0, :cond_1b

    .line 304
    .line 305
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 306
    .line 307
    if-eqz p0, :cond_1a

    .line 308
    .line 309
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getProfile()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 310
    .line 311
    .line 312
    move-result-object p0

    .line 313
    return-object p0

    .line 314
    :cond_1a
    return-object v1

    .line 315
    :cond_1b
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->TV_MOVIES:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 316
    .line 317
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-eqz v0, :cond_1d

    .line 326
    .line 327
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 328
    .line 329
    if-eqz p0, :cond_1c

    .line 330
    .line 331
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTv_movies()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 332
    .line 333
    .line 334
    move-result-object p0

    .line 335
    return-object p0

    .line 336
    :cond_1c
    return-object v1

    .line 337
    :cond_1d
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->COMPOSER:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 338
    .line 339
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 344
    .line 345
    .line 346
    move-result p1

    .line 347
    if-eqz p1, :cond_1e

    .line 348
    .line 349
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 350
    .line 351
    if-eqz p0, :cond_1e

    .line 352
    .line 353
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getComposer()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 354
    .line 355
    .line 356
    move-result-object p0

    .line 357
    return-object p0

    .line 358
    :cond_1e
    return-object v1
.end method

.method public final getSearchResultsResponse()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSharedPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getShared_playlist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getSharedTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getShared_top()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->searchResultsResponse:Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method
