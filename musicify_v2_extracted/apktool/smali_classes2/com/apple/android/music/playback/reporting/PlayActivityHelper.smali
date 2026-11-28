.class public Lcom/apple/android/music/playback/reporting/PlayActivityHelper;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;
    }
.end annotation


# static fields
.field private static final INDENT_SPACES:I = 0x2

.field private static final PAF_FILE:Ljava/lang/String; = "paflogs.json"

.field private static final PAF_FOLDER:Ljava/lang/String; = "PAF"

.field private static final TAG:Ljava/lang/String; = "PlayActivityHelper"

.field private static playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;


# instance fields
.field private final eventRecorder:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

.field private eventsDatabase:Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sput-object p1, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventRecorder:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventsDatabase:Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;

    .line 19
    .line 20
    return-void
.end method

.method private static add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Lorg/json/JSONObject;",
            ")V"
        }
    .end annotation

    if-eqz p2, :cond_0

    .line 7
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    invoke-static {p3, p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method private static add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Lorg/json/JSONObject;",
            ")V"
        }
    .end annotation

    if-eqz p2, :cond_0

    .line 3
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-static {p3, p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method private static add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            "Lorg/json/JSONObject;",
            ")V"
        }
    .end annotation

    if-eqz p2, :cond_0

    .line 5
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-static {p3, p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method private static add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lorg/json/JSONObject;",
            ")V"
        }
    .end annotation

    if-eqz p2, :cond_0

    .line 1
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-static {p3, p1, p2}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method private static addContainerIds(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Ljava/util/Map;Lorg/json/JSONObject;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lorg/json/JSONObject;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    new-instance v1, Lorg/json/JSONObject;

    .line 9
    .line 10
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    iget v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 16
    .line 17
    if-eqz v2, :cond_b

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x2

    .line 21
    if-eq v2, v3, :cond_8

    .line 22
    .line 23
    const-wide/16 v5, 0x0

    .line 24
    .line 25
    if-eq v2, v4, :cond_5

    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    if-eq v2, v3, :cond_3

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    if-eq v2, v3, :cond_2

    .line 32
    .line 33
    const/4 v3, 0x5

    .line 34
    if-eq v2, v3, :cond_1

    .line 35
    .line 36
    goto/16 :goto_1

    .line 37
    .line 38
    :cond_1
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 39
    .line 40
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const-string v3, "season-id"

    .line 45
    .line 46
    invoke-static {v0, v3, v2, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_1

    .line 50
    .line 51
    :cond_2
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 52
    .line 53
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    const-string v3, "artist-adam-id"

    .line 58
    .line 59
    invoke-static {v0, v3, v2, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 60
    .line 61
    .line 62
    goto/16 :goto_1

    .line 63
    .line 64
    :cond_3
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerAdamId:J

    .line 65
    .line 66
    cmp-long v4, v2, v5

    .line 67
    .line 68
    if-eqz v4, :cond_4

    .line 69
    .line 70
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    const-string v3, "album-adam-id"

    .line 75
    .line 76
    invoke-static {v0, v3, v2, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 77
    .line 78
    .line 79
    :cond_4
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerCloudAlbumId:Ljava/lang/String;

    .line 80
    .line 81
    if-eqz v2, :cond_a

    .line 82
    .line 83
    const-string v3, "cloud-album-id"

    .line 84
    .line 85
    invoke-static {v0, v3, v2, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_5
    iget-wide v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistCloudId:J

    .line 90
    .line 91
    cmp-long v4, v2, v5

    .line 92
    .line 93
    if-eqz v4, :cond_6

    .line 94
    .line 95
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const-string v3, "cloud-playlist-id"

    .line 100
    .line 101
    invoke-static {v0, v3, v2, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 102
    .line 103
    .line 104
    :cond_6
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 105
    .line 106
    if-eqz v2, :cond_7

    .line 107
    .line 108
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_7

    .line 113
    .line 114
    const-string v2, "global-playlist-id"

    .line 115
    .line 116
    iget-object v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistGlobalId:Ljava/lang/String;

    .line 117
    .line 118
    invoke-static {v0, v2, v3, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 119
    .line 120
    .line 121
    :cond_7
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistVersionHash:Ljava/lang/String;

    .line 122
    .line 123
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-nez v2, :cond_a

    .line 128
    .line 129
    const-string v2, "playlist-version-hash"

    .line 130
    .line 131
    iget-object v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playlistVersionHash:Ljava/lang/String;

    .line 132
    .line 133
    invoke-static {v0, v2, v3, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_8
    const-string v2, "station-id"

    .line 138
    .line 139
    iget-object v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 140
    .line 141
    invoke-static {v0, v2, v3, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 142
    .line 143
    .line 144
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationHash:Ljava/lang/String;

    .line 145
    .line 146
    if-eqz v2, :cond_a

    .line 147
    .line 148
    iget v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 149
    .line 150
    if-eq v3, v4, :cond_9

    .line 151
    .line 152
    const-string v3, "station-hash"

    .line 153
    .line 154
    invoke-static {v0, v3, v2, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 155
    .line 156
    .line 157
    :cond_9
    iget-object v2, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 158
    .line 159
    if-eqz v2, :cond_a

    .line 160
    .line 161
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    const-string v3, "st."

    .line 166
    .line 167
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    if-eqz v2, :cond_a

    .line 172
    .line 173
    :try_start_0
    new-instance v2, Ljava/util/Scanner;

    .line 174
    .line 175
    iget-object v3, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->stationId:Ljava/lang/String;

    .line 176
    .line 177
    invoke-direct {v2, v3}, Ljava/util/Scanner;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    const-string v3, "\\D+"

    .line 181
    .line 182
    invoke-virtual {v2, v3}, Ljava/util/Scanner;->useDelimiter(Ljava/lang/String;)Ljava/util/Scanner;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-virtual {v2}, Ljava/util/Scanner;->nextLong()J

    .line 187
    .line 188
    .line 189
    move-result-wide v2

    .line 190
    const-string v4, "station-personalized-id"

    .line 191
    .line 192
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-static {v0, v4, v2, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Ljava/util/NoSuchElementException; {:try_start_0 .. :try_end_0} :catch_0

    .line 197
    .line 198
    .line 199
    :catch_0
    :cond_a
    :goto_1
    iget p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 200
    .line 201
    if-eqz p0, :cond_b

    .line 202
    .line 203
    const-string p0, "container-ids"

    .line 204
    .line 205
    invoke-interface {p1, p0, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    if-eqz p2, :cond_b

    .line 209
    .line 210
    :try_start_1
    invoke-virtual {p2, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :catch_1
    move-exception p0

    .line 215
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 216
    .line 217
    .line 218
    :cond_b
    :goto_2
    return-void
.end method

.method private static addIds(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Ljava/util/Map;Lorg/json/JSONObject;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lorg/json/JSONObject;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    new-instance v2, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-wide v3, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemSubscriptionId:J

    .line 11
    .line 12
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    iget-wide v6, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemCloudId:J

    .line 17
    .line 18
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object v8

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    new-instance v9, Lorg/json/JSONObject;

    .line 25
    .line 26
    invoke-direct {v9}, Lorg/json/JSONObject;-><init>()V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v9, 0x0

    .line 31
    :goto_0
    iget v10, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 32
    .line 33
    const/4 v11, 0x1

    .line 34
    const-wide/16 v12, 0x0

    .line 35
    .line 36
    if-ne v10, v11, :cond_1

    .line 37
    .line 38
    const-string v3, "radio-adam-id"

    .line 39
    .line 40
    invoke-static {v2, v3, v5, v9}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    iget v10, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 45
    .line 46
    const/16 v14, 0x8

    .line 47
    .line 48
    if-ne v10, v14, :cond_2

    .line 49
    .line 50
    const-string v3, "auc-adam-id"

    .line 51
    .line 52
    invoke-static {v2, v3, v5, v9}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    const/16 v14, 0xb

    .line 57
    .line 58
    if-ne v10, v14, :cond_3

    .line 59
    .line 60
    const-string v10, "show-adam-id"

    .line 61
    .line 62
    invoke-static {v2, v10, v5, v9}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 63
    .line 64
    .line 65
    :cond_3
    iget-wide v14, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemPurchaseId:J

    .line 66
    .line 67
    cmp-long v10, v14, v12

    .line 68
    .line 69
    if-eqz v10, :cond_4

    .line 70
    .line 71
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    const-string v14, "purchased-adam-id"

    .line 76
    .line 77
    invoke-static {v2, v14, v10, v9}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 78
    .line 79
    .line 80
    :cond_4
    cmp-long v3, v3, v12

    .line 81
    .line 82
    if-eqz v3, :cond_5

    .line 83
    .line 84
    const-string v3, "subscription-adam-id"

    .line 85
    .line 86
    invoke-static {v2, v3, v5, v9}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 87
    .line 88
    .line 89
    :cond_5
    cmp-long v3, v6, v12

    .line 90
    .line 91
    if-eqz v3, :cond_6

    .line 92
    .line 93
    const-string v3, "cloud-id"

    .line 94
    .line 95
    invoke-static {v2, v3, v8, v9}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 96
    .line 97
    .line 98
    :cond_6
    :goto_1
    iget v3, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 99
    .line 100
    const/4 v4, 0x2

    .line 101
    if-ne v3, v4, :cond_7

    .line 102
    .line 103
    iget-object v3, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemLyricsId:Ljava/lang/String;

    .line 104
    .line 105
    if-eqz v3, :cond_7

    .line 106
    .line 107
    const-string v4, "lyric-id"

    .line 108
    .line 109
    invoke-static {v2, v4, v3, v9}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 110
    .line 111
    .line 112
    :cond_7
    iget-wide v3, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->reportingAdamId:J

    .line 113
    .line 114
    cmp-long v5, v3, v12

    .line 115
    .line 116
    if-eqz v5, :cond_8

    .line 117
    .line 118
    iget v0, v0, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 119
    .line 120
    if-eq v0, v11, :cond_8

    .line 121
    .line 122
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    const-string v3, "reporting-adam-id"

    .line 127
    .line 128
    invoke-static {v2, v3, v0, v9}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 129
    .line 130
    .line 131
    :cond_8
    invoke-virtual {v2}, Ljava/util/HashMap;->isEmpty()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-nez v0, :cond_9

    .line 136
    .line 137
    const-string v0, "ids"

    .line 138
    .line 139
    move-object/from16 v3, p1

    .line 140
    .line 141
    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    if-eqz v1, :cond_9

    .line 145
    .line 146
    :try_start_0
    invoke-virtual {v1, v0, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :catch_0
    move-exception v0

    .line 151
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 152
    .line 153
    .line 154
    :cond_9
    return-void
.end method

.method public static completePAFLog()V
    .locals 7

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/a;->m()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Ljava/io/File;

    .line 28
    .line 29
    invoke-static {v0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 34
    .line 35
    const-string v3, "PAF"

    .line 36
    .line 37
    invoke-static {v0, v2, v3}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 45
    .line 46
    .line 47
    new-instance v0, Ljava/io/File;

    .line 48
    .line 49
    const-string v2, "paflogs.json"

    .line 50
    .line 51
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v2, Ljava/io/File;

    .line 55
    .line 56
    const-string v3, "completedpaflogs.json"

    .line 57
    .line 58
    invoke-direct {v2, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :try_start_0
    new-instance v1, Ljava/util/Scanner;

    .line 62
    .line 63
    invoke-direct {v1, v0}, Ljava/util/Scanner;-><init>(Ljava/io/File;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Ljava/io/FileOutputStream;

    .line 67
    .line 68
    const/4 v3, 0x1

    .line 69
    invoke-direct {v0, v2, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Ljava/io/PrintWriter;

    .line 73
    .line 74
    invoke-direct {v2, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/OutputStream;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    invoke-virtual {v1}, Ljava/util/Scanner;->hasNextLine()Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-eqz v4, :cond_1

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/util/Scanner;->nextLine()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v1}, Ljava/util/Scanner;->hasNextLine()Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-nez v5, :cond_0

    .line 92
    .line 93
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    sub-int/2addr v5, v3

    .line 98
    const/4 v6, 0x0

    .line 99
    invoke-virtual {v4, v6, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    :cond_0
    invoke-virtual {v2, v4}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    const-string v5, "\r\n"

    .line 108
    .line 109
    invoke-virtual {v4, v5}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/io/PrintWriter;->flush()V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_1
    const-string v1, "]\r}"

    .line 117
    .line 118
    invoke-virtual {v2, v1}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/io/PrintWriter;->flush()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Ljava/io/PrintWriter;->close()V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :catch_0
    move-exception v0

    .line 132
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :catch_1
    move-exception v0

    .line 137
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    :cond_2
    :goto_1
    return-void
.end method

.method private createEventPayload(Ljava/util/List;Ljava/lang/String;)Ljava/util/Map;
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "audio-quality-targeted"

    .line 2
    .line 3
    const-string v1, "audio-quality-provided"

    .line 4
    .line 5
    const-string v2, "play-mode"

    .line 6
    .line 7
    const-string v3, "Android/"

    .line 8
    .line 9
    const-string v4, " "

    .line 10
    .line 11
    const-string v5, "timed-metadata"

    .line 12
    .line 13
    const-string v6, "track-info"

    .line 14
    .line 15
    const-string v7, "reco-data"

    .line 16
    .line 17
    new-instance v8, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v9, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v10

    .line 28
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 32
    .line 33
    .line 34
    move-result-wide v10

    .line 35
    new-instance v12, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 41
    .line 42
    .line 43
    move-result-object v13

    .line 44
    invoke-virtual {v13}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isPAFWriteToFileEnabled()Z

    .line 45
    .line 46
    .line 47
    move-result v13

    .line 48
    :try_start_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 49
    .line 50
    .line 51
    invoke-static {}, Llb/a;->j()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v14

    .line 55
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 56
    .line 57
    .line 58
    move-result-object v15

    .line 59
    invoke-virtual {v15}, Llb/a;->a()LCk/b0;

    .line 60
    .line 61
    .line 62
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v15

    .line 66
    move/from16 v16, v13

    .line 67
    .line 68
    const/16 v17, 0x0

    .line 69
    .line 70
    :goto_0
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v18
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_2

    .line 74
    const-string v13, "User-Agent"

    .line 75
    .line 76
    move-object/from16 v19, v15

    .line 77
    .line 78
    const-string v15, "X-Dsid"

    .line 79
    .line 80
    move-object/from16 v20, v8

    .line 81
    .line 82
    const-string v8, "X-Guid"

    .line 83
    .line 84
    if-eqz v18, :cond_1f

    .line 85
    .line 86
    :try_start_1
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v18

    .line 90
    move-object/from16 v21, v12

    .line 91
    .line 92
    move-object/from16 v12, v18

    .line 93
    .line 94
    check-cast v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;

    .line 95
    .line 96
    if-eqz v16, :cond_0

    .line 97
    .line 98
    move-object/from16 v18, v13

    .line 99
    .line 100
    new-instance v13, Lorg/json/JSONObject;

    .line 101
    .line 102
    invoke-direct {v13}, Lorg/json/JSONObject;-><init>()V

    .line 103
    .line 104
    .line 105
    move-object/from16 v22, v15

    .line 106
    .line 107
    const-string v15, "reportUrl"

    .line 108
    .line 109
    move-object/from16 v23, v8

    .line 110
    .line 111
    move-object/from16 v8, p2

    .line 112
    .line 113
    invoke-virtual {v13, v15, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 114
    .line 115
    .line 116
    const-string v15, "httpRequestTime"

    .line 117
    .line 118
    invoke-virtual {v13, v15, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :catch_0
    move-exception v0

    .line 123
    move-object/from16 v2, v20

    .line 124
    .line 125
    goto/16 :goto_13

    .line 126
    .line 127
    :cond_0
    move-object/from16 v23, v8

    .line 128
    .line 129
    move-object/from16 v18, v13

    .line 130
    .line 131
    move-object/from16 v22, v15

    .line 132
    .line 133
    move-object/from16 v8, p2

    .line 134
    .line 135
    move-object/from16 v13, v17

    .line 136
    .line 137
    :goto_1
    new-instance v15, Ljava/util/HashMap;

    .line 138
    .line 139
    invoke-direct {v15}, Ljava/util/HashMap;-><init>()V

    .line 140
    .line 141
    .line 142
    const-string v8, "event-type"

    .line 143
    .line 144
    move-wide/from16 v24, v10

    .line 145
    .line 146
    iget v10, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 147
    .line 148
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v10

    .line 152
    invoke-static {v15, v8, v10, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 153
    .line 154
    .line 155
    invoke-static {v12, v15, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->addIds(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Ljava/util/Map;Lorg/json/JSONObject;)V

    .line 156
    .line 157
    .line 158
    invoke-static {v12, v15, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->addContainerIds(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Ljava/util/Map;Lorg/json/JSONObject;)V

    .line 159
    .line 160
    .line 161
    iget v8, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 162
    .line 163
    const/4 v10, 0x1

    .line 164
    if-ne v8, v10, :cond_1

    .line 165
    .line 166
    const-string v8, "event-reason-hint-type"

    .line 167
    .line 168
    iget v11, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventReasonHintType:I

    .line 169
    .line 170
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v11

    .line 174
    invoke-static {v15, v8, v11, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 175
    .line 176
    .line 177
    :cond_1
    const-string v8, "container-type"

    .line 178
    .line 179
    iget v11, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->containerType:I

    .line 180
    .line 181
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    invoke-static {v15, v8, v11, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 186
    .line 187
    .line 188
    const-string v8, "device-name"

    .line 189
    .line 190
    invoke-direct/range {p0 .. p0}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->getDeviceName()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v11

    .line 194
    invoke-static {v15, v8, v11, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 195
    .line 196
    .line 197
    iget-wide v10, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemDuration:J

    .line 198
    .line 199
    const-wide/16 v26, 0x0

    .line 200
    .line 201
    cmp-long v17, v10, v26

    .line 202
    .line 203
    const/4 v8, 0x2

    .line 204
    if-gtz v17, :cond_2

    .line 205
    .line 206
    move-wide/from16 v27, v10

    .line 207
    .line 208
    iget v10, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 209
    .line 210
    if-ne v10, v8, :cond_3

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_2
    move-wide/from16 v27, v10

    .line 214
    .line 215
    :goto_2
    const-string v10, "media-duration-in-milliseconds"

    .line 216
    .line 217
    invoke-static/range {v27 .. v28}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 218
    .line 219
    .line 220
    move-result-object v11

    .line 221
    invoke-static {v15, v10, v11, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 222
    .line 223
    .line 224
    :cond_3
    iget v10, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 225
    .line 226
    const/4 v11, 0x1

    .line 227
    if-eq v10, v11, :cond_4

    .line 228
    .line 229
    const-string v10, "end-position-in-milliseconds"

    .line 230
    .line 231
    move-object v11, v9

    .line 232
    iget-wide v8, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemEndPosition:J

    .line 233
    .line 234
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 235
    .line 236
    .line 237
    move-result-object v8

    .line 238
    invoke-static {v15, v10, v8, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 239
    .line 240
    .line 241
    goto :goto_3

    .line 242
    :cond_4
    move-object v11, v9

    .line 243
    :goto_3
    iget v8, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 244
    .line 245
    const/4 v9, 0x1

    .line 246
    if-eq v8, v9, :cond_5

    .line 247
    .line 248
    const/4 v9, 0x2

    .line 249
    if-eq v8, v9, :cond_5

    .line 250
    .line 251
    const-string v8, "end-reason-type"

    .line 252
    .line 253
    iget v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventEndReasonType:I

    .line 254
    .line 255
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 256
    .line 257
    .line 258
    move-result-object v9

    .line 259
    invoke-static {v15, v8, v9, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 260
    .line 261
    .line 262
    :cond_5
    const-string v8, "feature-name"

    .line 263
    .line 264
    iget-object v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->featureName:Ljava/lang/String;

    .line 265
    .line 266
    invoke-static {v15, v8, v9, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 267
    .line 268
    .line 269
    const-string v8, "media-type"

    .line 270
    .line 271
    iget v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemMediaType:I

    .line 272
    .line 273
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 274
    .line 275
    .line 276
    move-result-object v9

    .line 277
    invoke-static {v15, v8, v9, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 278
    .line 279
    .line 280
    const-string v8, "milliseconds-since-play"

    .line 281
    .line 282
    iget-wide v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timestamp:J

    .line 283
    .line 284
    sub-long v9, v24, v9

    .line 285
    .line 286
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 287
    .line 288
    .line 289
    move-result-object v9

    .line 290
    invoke-static {v15, v8, v9, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 291
    .line 292
    .line 293
    const-string v8, "offline"

    .line 294
    .line 295
    iget-boolean v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->offline:Z

    .line 296
    .line 297
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 298
    .line 299
    .line 300
    move-result-object v9

    .line 301
    invoke-static {v15, v8, v9, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;)V

    .line 302
    .line 303
    .line 304
    const-string v8, "source-type"

    .line 305
    .line 306
    const/4 v9, 0x0

    .line 307
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 308
    .line 309
    .line 310
    move-result-object v10

    .line 311
    invoke-static {v15, v8, v10, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 312
    .line 313
    .line 314
    const-string v8, "start-position-in-milliseconds"

    .line 315
    .line 316
    move/from16 v27, v9

    .line 317
    .line 318
    iget-wide v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemStartPosition:J

    .line 319
    .line 320
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 321
    .line 322
    .line 323
    move-result-object v9

    .line 324
    invoke-static {v15, v8, v9, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 325
    .line 326
    .line 327
    const-string v8, "type"

    .line 328
    .line 329
    iget v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 330
    .line 331
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    invoke-static {v15, v8, v9, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 336
    .line 337
    .line 338
    iget v8, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 339
    .line 340
    const/16 v9, 0x9

    .line 341
    .line 342
    if-eq v8, v9, :cond_6

    .line 343
    .line 344
    iget v8, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timeZoneOffset:I

    .line 345
    .line 346
    goto :goto_4

    .line 347
    :cond_6
    move/from16 v8, v27

    .line 348
    .line 349
    :goto_4
    const-string v10, "utc-offset-in-seconds"

    .line 350
    .line 351
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 352
    .line 353
    .line 354
    move-result-object v8

    .line 355
    invoke-static {v15, v10, v8, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 356
    .line 357
    .line 358
    const-string v8, "sb-enabled"

    .line 359
    .line 360
    iget-boolean v10, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->subscriptionEnabled:Z

    .line 361
    .line 362
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 363
    .line 364
    .line 365
    move-result-object v10

    .line 366
    invoke-static {v15, v8, v10, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;)V

    .line 367
    .line 368
    .line 369
    const-string v8, "persistent-id"

    .line 370
    .line 371
    iget-wide v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->persistentId:J

    .line 372
    .line 373
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v9

    .line 377
    invoke-static {v15, v8, v9, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 378
    .line 379
    .line 380
    iget-object v8, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->recommendationId:Ljava/lang/String;

    .line 381
    .line 382
    if-eqz v8, :cond_7

    .line 383
    .line 384
    invoke-virtual {v8}, Ljava/lang/String;->getBytes()[B

    .line 385
    .line 386
    .line 387
    move-result-object v8

    .line 388
    invoke-virtual {v15, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    iget-object v8, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->recommendationId:Ljava/lang/String;

    .line 392
    .line 393
    invoke-virtual {v8}, Ljava/lang/String;->getBytes()[B

    .line 394
    .line 395
    .line 396
    move-result-object v8

    .line 397
    invoke-static {v13, v7, v8}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    :cond_7
    iget-object v8, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->trackInfo:Ljava/util/Map;

    .line 401
    .line 402
    if-eqz v8, :cond_8

    .line 403
    .line 404
    iget v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 405
    .line 406
    const/4 v10, 0x1

    .line 407
    if-eq v9, v10, :cond_9

    .line 408
    .line 409
    if-nez v9, :cond_8

    .line 410
    .line 411
    goto :goto_5

    .line 412
    :cond_8
    move-object/from16 v29, v7

    .line 413
    .line 414
    goto :goto_7

    .line 415
    :cond_9
    :goto_5
    invoke-virtual {v15, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    new-instance v8, Lorg/json/JSONObject;

    .line 419
    .line 420
    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V

    .line 421
    .line 422
    .line 423
    iget-object v9, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->trackInfo:Ljava/util/Map;

    .line 424
    .line 425
    invoke-interface {v9}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 426
    .line 427
    .line 428
    move-result-object v9

    .line 429
    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 430
    .line 431
    .line 432
    move-result-object v9

    .line 433
    :goto_6
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 434
    .line 435
    .line 436
    move-result v26

    .line 437
    if-eqz v26, :cond_a

    .line 438
    .line 439
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v26

    .line 443
    check-cast v26, Ljava/util/Map$Entry;

    .line 444
    .line 445
    invoke-interface/range {v26 .. v26}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v29

    .line 449
    invoke-virtual/range {v29 .. v29}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v10

    .line 453
    move-object/from16 v29, v7

    .line 454
    .line 455
    invoke-interface/range {v26 .. v26}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v7

    .line 459
    invoke-static {v8, v10, v7}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 460
    .line 461
    .line 462
    move-object/from16 v7, v29

    .line 463
    .line 464
    const/4 v10, 0x1

    .line 465
    goto :goto_6

    .line 466
    :cond_a
    move-object/from16 v29, v7

    .line 467
    .line 468
    invoke-static {v13, v6, v8}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 469
    .line 470
    .line 471
    :goto_7
    iget-object v7, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timedMetadata:[B

    .line 472
    .line 473
    if-eqz v7, :cond_b

    .line 474
    .line 475
    invoke-virtual {v15, v5, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    iget-object v7, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->timedMetadata:[B

    .line 479
    .line 480
    invoke-static {v7}, Lse/c;->a([B)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v7

    .line 484
    invoke-static {v13, v5, v7}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 485
    .line 486
    .line 487
    :cond_b
    if-eqz v14, :cond_11

    .line 488
    .line 489
    new-instance v7, Ljava/lang/StringBuilder;

    .line 490
    .line 491
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 492
    .line 493
    .line 494
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 495
    .line 496
    .line 497
    move-result-object v8

    .line 498
    invoke-virtual {v8}, Llb/a;->m()Z

    .line 499
    .line 500
    .line 501
    move-result v8

    .line 502
    if-eqz v8, :cond_10

    .line 503
    .line 504
    invoke-virtual {v14, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v8

    .line 508
    array-length v9, v8

    .line 509
    if-lez v9, :cond_f

    .line 510
    .line 511
    array-length v9, v8

    .line 512
    move/from16 v10, v27

    .line 513
    .line 514
    :goto_8
    if-ge v10, v9, :cond_f

    .line 515
    .line 516
    move-object/from16 v26, v5

    .line 517
    .line 518
    aget-object v5, v8, v10

    .line 519
    .line 520
    move-object/from16 v30, v6

    .line 521
    .line 522
    const-string v6, "model/"

    .line 523
    .line 524
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 525
    .line 526
    .line 527
    move-result v6

    .line 528
    if-eqz v6, :cond_c

    .line 529
    .line 530
    goto :goto_9

    .line 531
    :cond_c
    invoke-virtual {v5, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 532
    .line 533
    .line 534
    move-result v6

    .line 535
    if-eqz v6, :cond_d

    .line 536
    .line 537
    const-string v6, "AAOS/"

    .line 538
    .line 539
    invoke-virtual {v5, v3, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v5

    .line 543
    :cond_d
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->length()I

    .line 544
    .line 545
    .line 546
    move-result v6

    .line 547
    if-lez v6, :cond_e

    .line 548
    .line 549
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 550
    .line 551
    .line 552
    :cond_e
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    :goto_9
    add-int/lit8 v10, v10, 0x1

    .line 556
    .line 557
    move-object/from16 v5, v26

    .line 558
    .line 559
    move-object/from16 v6, v30

    .line 560
    .line 561
    goto :goto_8

    .line 562
    :cond_f
    move-object/from16 v26, v5

    .line 563
    .line 564
    move-object/from16 v30, v6

    .line 565
    .line 566
    goto :goto_a

    .line 567
    :cond_10
    move-object/from16 v26, v5

    .line 568
    .line 569
    move-object/from16 v30, v6

    .line 570
    .line 571
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 572
    .line 573
    .line 574
    :goto_a
    const-string v5, "build-version"

    .line 575
    .line 576
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 577
    .line 578
    .line 579
    move-result-object v6

    .line 580
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 581
    .line 582
    .line 583
    goto :goto_b

    .line 584
    :cond_11
    move-object/from16 v26, v5

    .line 585
    .line 586
    move-object/from16 v30, v6

    .line 587
    .line 588
    :goto_b
    const-string v5, "private-enabled"

    .line 589
    .line 590
    iget-boolean v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->privateEnabled:Z

    .line 591
    .line 592
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 593
    .line 594
    .line 595
    move-result-object v6

    .line 596
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;)V

    .line 597
    .line 598
    .line 599
    const-string v5, "store-front"

    .line 600
    .line 601
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->storeFrontId:Ljava/lang/String;

    .line 602
    .line 603
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 604
    .line 605
    .line 606
    iget-object v5, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppPackageName:Ljava/lang/String;

    .line 607
    .line 608
    if-eqz v5, :cond_12

    .line 609
    .line 610
    const-string v6, "com.apple.android.music"

    .line 611
    .line 612
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 613
    .line 614
    .line 615
    move-result v5

    .line 616
    if-nez v5, :cond_12

    .line 617
    .line 618
    const-string v5, "bundle-id"

    .line 619
    .line 620
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppPackageName:Ljava/lang/String;

    .line 621
    .line 622
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 623
    .line 624
    .line 625
    const-string v5, "bundle-version"

    .line 626
    .line 627
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->clientAppVersion:Ljava/lang/String;

    .line 628
    .line 629
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 630
    .line 631
    .line 632
    :cond_12
    const-string v5, "internal-build"

    .line 633
    .line 634
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 635
    .line 636
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;)V

    .line 637
    .line 638
    .line 639
    iget-object v5, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->debugInformation:Ljava/lang/String;

    .line 640
    .line 641
    if-eqz v5, :cond_13

    .line 642
    .line 643
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 644
    .line 645
    .line 646
    move-result v6

    .line 647
    if-nez v6, :cond_13

    .line 648
    .line 649
    const-string v6, "debug"

    .line 650
    .line 651
    invoke-static {v15, v6, v5, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 652
    .line 653
    .line 654
    :cond_13
    iget v5, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 655
    .line 656
    const/4 v9, 0x2

    .line 657
    if-ne v5, v9, :cond_14

    .line 658
    .line 659
    const-string v5, "display-type"

    .line 660
    .line 661
    iget-wide v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayType:J

    .line 662
    .line 663
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 664
    .line 665
    .line 666
    move-result-object v6

    .line 667
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;Lorg/json/JSONObject;)V

    .line 668
    .line 669
    .line 670
    const-string v5, "lyric-language"

    .line 671
    .line 672
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->lyricsLanguage:Ljava/lang/String;

    .line 673
    .line 674
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 675
    .line 676
    .line 677
    const-string v5, "user-preference-lyrics-syllable"

    .line 678
    .line 679
    iget v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->userPreferenceLyricsSyllable:I

    .line 680
    .line 681
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 682
    .line 683
    .line 684
    move-result-object v6

    .line 685
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 686
    .line 687
    .line 688
    const-string v5, "display-translation"

    .line 689
    .line 690
    iget-boolean v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTranslation:Z

    .line 691
    .line 692
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 693
    .line 694
    .line 695
    move-result-object v6

    .line 696
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;)V

    .line 697
    .line 698
    .line 699
    const-string v5, "display-transliteration"

    .line 700
    .line 701
    iget-boolean v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->displayTransliteration:Z

    .line 702
    .line 703
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 704
    .line 705
    .line 706
    move-result-object v6

    .line 707
    invoke-static {v15, v5, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;)V

    .line 708
    .line 709
    .line 710
    :cond_14
    new-instance v5, Lorg/json/JSONObject;

    .line 711
    .line 712
    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 713
    .line 714
    .line 715
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 716
    .line 717
    const-string v7, "auto-play-mode"

    .line 718
    .line 719
    const-string v8, "repeat-play-mode"

    .line 720
    .line 721
    const-string v9, "shuffle-play-mode"

    .line 722
    .line 723
    if-eqz v6, :cond_16

    .line 724
    .line 725
    :try_start_2
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    .line 726
    .line 727
    .line 728
    move-result v6

    .line 729
    if-nez v6, :cond_16

    .line 730
    .line 731
    iget v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 732
    .line 733
    const/4 v10, 0x2

    .line 734
    if-eq v6, v10, :cond_16

    .line 735
    .line 736
    iget v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 737
    .line 738
    const/16 v10, 0x9

    .line 739
    .line 740
    if-ne v6, v10, :cond_15

    .line 741
    .line 742
    goto :goto_c

    .line 743
    :cond_15
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 744
    .line 745
    invoke-interface {v6, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v6

    .line 749
    invoke-static {v5, v9, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 750
    .line 751
    .line 752
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 753
    .line 754
    invoke-interface {v6, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    move-result-object v6

    .line 758
    invoke-static {v5, v8, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 759
    .line 760
    .line 761
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 762
    .line 763
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 764
    .line 765
    .line 766
    move-result-object v6

    .line 767
    invoke-static {v5, v7, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 768
    .line 769
    .line 770
    goto :goto_d

    .line 771
    :cond_16
    :goto_c
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 772
    .line 773
    .line 774
    move-result-object v6

    .line 775
    invoke-static {v5, v9, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 776
    .line 777
    .line 778
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 779
    .line 780
    .line 781
    move-result-object v6

    .line 782
    invoke-static {v5, v8, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 783
    .line 784
    .line 785
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 786
    .line 787
    .line 788
    move-result-object v6

    .line 789
    invoke-static {v5, v7, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 790
    .line 791
    .line 792
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 793
    .line 794
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 795
    .line 796
    .line 797
    move-result-object v10

    .line 798
    invoke-interface {v6, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 799
    .line 800
    .line 801
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 802
    .line 803
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 804
    .line 805
    .line 806
    move-result-object v9

    .line 807
    invoke-interface {v6, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 808
    .line 809
    .line 810
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 811
    .line 812
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 813
    .line 814
    .line 815
    move-result-object v8

    .line 816
    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    :goto_d
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->playMode:Ljava/util/Map;

    .line 820
    .line 821
    invoke-virtual {v15, v2, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 822
    .line 823
    .line 824
    invoke-static {v13, v2, v5}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 825
    .line 826
    .line 827
    sget-object v5, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 828
    .line 829
    invoke-interface {v5}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->isHlsStreamingEnabled()Z

    .line 830
    .line 831
    .line 832
    move-result v5

    .line 833
    if-eqz v5, :cond_1a

    .line 834
    .line 835
    iget v5, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->itemType:I

    .line 836
    .line 837
    const/16 v10, 0x9

    .line 838
    .line 839
    if-eq v5, v10, :cond_1a

    .line 840
    .line 841
    const/16 v6, 0x8

    .line 842
    .line 843
    if-eq v5, v6, :cond_1a

    .line 844
    .line 845
    const/16 v6, 0xa

    .line 846
    .line 847
    if-eq v5, v6, :cond_1a

    .line 848
    .line 849
    const/16 v6, 0xb

    .line 850
    .line 851
    if-eq v5, v6, :cond_1a

    .line 852
    .line 853
    move-object/from16 v5, p0

    .line 854
    .line 855
    invoke-direct {v5, v12}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->isOasisTrack(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)Z

    .line 856
    .line 857
    .line 858
    move-result v6

    .line 859
    if-eqz v6, :cond_1b

    .line 860
    .line 861
    iget v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 862
    .line 863
    if-nez v6, :cond_1b

    .line 864
    .line 865
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 866
    .line 867
    invoke-virtual {v15, v1, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 868
    .line 869
    .line 870
    new-instance v6, Lorg/json/JSONObject;

    .line 871
    .line 872
    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 873
    .line 874
    .line 875
    iget-object v7, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 876
    .line 877
    invoke-interface {v7}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 878
    .line 879
    .line 880
    move-result-object v7

    .line 881
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 882
    .line 883
    .line 884
    move-result-object v7

    .line 885
    :goto_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 886
    .line 887
    .line 888
    move-result v8

    .line 889
    if-eqz v8, :cond_17

    .line 890
    .line 891
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 892
    .line 893
    .line 894
    move-result-object v8

    .line 895
    check-cast v8, Ljava/util/Map$Entry;

    .line 896
    .line 897
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 898
    .line 899
    .line 900
    move-result-object v9

    .line 901
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v9

    .line 905
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 906
    .line 907
    .line 908
    move-result-object v8

    .line 909
    invoke-static {v6, v9, v8}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 910
    .line 911
    .line 912
    goto :goto_e

    .line 913
    :cond_17
    invoke-static {v13, v1, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 914
    .line 915
    .line 916
    iget v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioVariantIndex:I

    .line 917
    .line 918
    invoke-static {v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->pafAudioQualityFromSettingsAudioQuality(I)Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 919
    .line 920
    .line 921
    move-result-object v6

    .line 922
    const-string v7, "user-preference-audio-quality"

    .line 923
    .line 924
    invoke-static {v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->a(Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;)I

    .line 925
    .line 926
    .line 927
    move-result v6

    .line 928
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 929
    .line 930
    .line 931
    move-result-object v6

    .line 932
    invoke-static {v15, v7, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 933
    .line 934
    .line 935
    sget-object v6, Lcom/apple/android/music/playback/model/DolbyAtmosState;->ALWAYS_ON:Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 936
    .line 937
    sget-object v7, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 938
    .line 939
    invoke-interface {v7}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getDolbyAtmosState()Lcom/apple/android/music/playback/model/DolbyAtmosState;

    .line 940
    .line 941
    .line 942
    move-result-object v7

    .line 943
    if-ne v6, v7, :cond_18

    .line 944
    .line 945
    const/4 v10, 0x2

    .line 946
    goto :goto_f

    .line 947
    :cond_18
    const/4 v10, 0x1

    .line 948
    :goto_f
    const-string v6, "user-preference-playback-format"

    .line 949
    .line 950
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 951
    .line 952
    .line 953
    move-result-object v7

    .line 954
    invoke-static {v15, v6, v7, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 955
    .line 956
    .line 957
    iget-object v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 958
    .line 959
    invoke-virtual {v15, v0, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 960
    .line 961
    .line 962
    new-instance v6, Lorg/json/JSONObject;

    .line 963
    .line 964
    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 965
    .line 966
    .line 967
    iget-object v7, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityTargeted:Ljava/util/Map;

    .line 968
    .line 969
    invoke-interface {v7}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 970
    .line 971
    .line 972
    move-result-object v7

    .line 973
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 974
    .line 975
    .line 976
    move-result-object v7

    .line 977
    :goto_10
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 978
    .line 979
    .line 980
    move-result v8

    .line 981
    if-eqz v8, :cond_19

    .line 982
    .line 983
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 984
    .line 985
    .line 986
    move-result-object v8

    .line 987
    check-cast v8, Ljava/util/Map$Entry;

    .line 988
    .line 989
    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 990
    .line 991
    .line 992
    move-result-object v9

    .line 993
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v9

    .line 997
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 998
    .line 999
    .line 1000
    move-result-object v8

    .line 1001
    invoke-static {v6, v9, v8}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1002
    .line 1003
    .line 1004
    goto :goto_10

    .line 1005
    :cond_19
    invoke-static {v13, v0, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1006
    .line 1007
    .line 1008
    goto :goto_11

    .line 1009
    :cond_1a
    move-object/from16 v5, p0

    .line 1010
    .line 1011
    :cond_1b
    :goto_11
    iget v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 1012
    .line 1013
    if-nez v6, :cond_1c

    .line 1014
    .line 1015
    const-string v6, "attenuation-available"

    .line 1016
    .line 1017
    iget v7, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->attenuationAvailable:I

    .line 1018
    .line 1019
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v7

    .line 1023
    invoke-static {v15, v6, v7, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 1024
    .line 1025
    .line 1026
    const-string v6, "vocal-attenuation-duration-in-milliseconds"

    .line 1027
    .line 1028
    iget v7, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->vocalAttenuationDurationMs:I

    .line 1029
    .line 1030
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v7

    .line 1034
    invoke-static {v15, v6, v7, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Integer;Lorg/json/JSONObject;)V

    .line 1035
    .line 1036
    .line 1037
    :cond_1c
    iget v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 1038
    .line 1039
    if-nez v6, :cond_1d

    .line 1040
    .line 1041
    iget-boolean v6, v12, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->isCollaborative:Z

    .line 1042
    .line 1043
    if-eqz v6, :cond_1d

    .line 1044
    .line 1045
    const-string v7, "is-collaborative"

    .line 1046
    .line 1047
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v6

    .line 1051
    invoke-static {v15, v7, v6, v13}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Boolean;Lorg/json/JSONObject;)V

    .line 1052
    .line 1053
    .line 1054
    :cond_1d
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1055
    .line 1056
    .line 1057
    if-eqz v16, :cond_1e

    .line 1058
    .line 1059
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v6

    .line 1063
    invoke-virtual {v6}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v6

    .line 1067
    invoke-virtual {v6}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v6

    .line 1071
    move-object/from16 v7, v23

    .line 1072
    .line 1073
    invoke-static {v13, v7, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1074
    .line 1075
    .line 1076
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->getDsid()Ljava/lang/String;

    .line 1077
    .line 1078
    .line 1079
    move-result-object v6

    .line 1080
    move-object/from16 v8, v22

    .line 1081
    .line 1082
    invoke-static {v13, v8, v6}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1083
    .line 1084
    .line 1085
    move-object/from16 v6, v18

    .line 1086
    .line 1087
    invoke-static {v13, v6, v14}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V

    .line 1088
    .line 1089
    .line 1090
    const/4 v9, 0x2

    .line 1091
    invoke-virtual {v13, v9}, Lorg/json/JSONObject;->toString(I)Ljava/lang/String;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v6

    .line 1095
    const-string v7, ",\r\n"

    .line 1096
    .line 1097
    invoke-virtual {v6, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v6

    .line 1101
    move-object/from16 v9, v21

    .line 1102
    .line 1103
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1104
    .line 1105
    .line 1106
    goto :goto_12

    .line 1107
    :cond_1e
    move-object/from16 v9, v21

    .line 1108
    .line 1109
    :goto_12
    move-object v12, v9

    .line 1110
    move-object v9, v11

    .line 1111
    move-object/from16 v17, v13

    .line 1112
    .line 1113
    move-object/from16 v15, v19

    .line 1114
    .line 1115
    move-object/from16 v8, v20

    .line 1116
    .line 1117
    move-wide/from16 v10, v24

    .line 1118
    .line 1119
    move-object/from16 v5, v26

    .line 1120
    .line 1121
    move-object/from16 v7, v29

    .line 1122
    .line 1123
    move-object/from16 v6, v30

    .line 1124
    .line 1125
    goto/16 :goto_0

    .line 1126
    .line 1127
    :cond_1f
    move-object v7, v8

    .line 1128
    move-object v11, v9

    .line 1129
    move-object v9, v12

    .line 1130
    move-object v6, v13

    .line 1131
    move-object v8, v15

    .line 1132
    new-instance v0, Ljava/util/HashMap;

    .line 1133
    .line 1134
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 1135
    .line 1136
    .line 1137
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v1

    .line 1141
    invoke-virtual {v1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v1

    .line 1145
    invoke-virtual {v1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 1146
    .line 1147
    .line 1148
    move-result-object v1

    .line 1149
    const/4 v2, 0x0

    .line 1150
    invoke-static {v0, v7, v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 1151
    .line 1152
    .line 1153
    invoke-static {}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->getDsid()Ljava/lang/String;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v1

    .line 1157
    invoke-static {v0, v8, v1, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 1158
    .line 1159
    .line 1160
    if-eqz v14, :cond_20

    .line 1161
    .line 1162
    invoke-static {v0, v6, v14, v2}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->add(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 1163
    .line 1164
    .line 1165
    :cond_20
    const-string v1, "override-headers"
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 1166
    .line 1167
    move-object/from16 v2, v20

    .line 1168
    .line 1169
    :try_start_3
    invoke-virtual {v2, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1170
    .line 1171
    .line 1172
    const-string v0, "events"

    .line 1173
    .line 1174
    invoke-virtual {v2, v0, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1175
    .line 1176
    .line 1177
    if-eqz v16, :cond_21

    .line 1178
    .line 1179
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1180
    .line 1181
    .line 1182
    move-result-object v0

    .line 1183
    const-string v1, "\\\\"

    .line 1184
    .line 1185
    const-string v3, ""

    .line 1186
    .line 1187
    invoke-virtual {v0, v1, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v0

    .line 1191
    const-string v1, "^(?=\\S)"

    .line 1192
    .line 1193
    const-string v3, "  "

    .line 1194
    .line 1195
    invoke-virtual {v0, v1, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v0

    .line 1199
    invoke-static {v0}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->writePAFLog(Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_1

    .line 1200
    .line 1201
    .line 1202
    return-object v2

    .line 1203
    :catch_1
    move-exception v0

    .line 1204
    goto :goto_13

    .line 1205
    :catch_2
    move-exception v0

    .line 1206
    move-object v2, v8

    .line 1207
    :goto_13
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 1208
    .line 1209
    .line 1210
    :cond_21
    return-object v2
.end method

.method public static deletePAFLog()V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Llb/a;->m()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 16
    .line 17
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    sget-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 31
    .line 32
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-virtual {v0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :goto_0
    new-instance v1, Ljava/io/File;

    .line 46
    .line 47
    invoke-static {v0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 52
    .line 53
    const-string v3, "PAF"

    .line 54
    .line 55
    invoke-static {v0, v2, v3}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 63
    .line 64
    .line 65
    new-instance v0, Ljava/io/File;

    .line 66
    .line 67
    const-string v2, "paflogs.json"

    .line 68
    .line 69
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Ljava/io/File;

    .line 73
    .line 74
    const-string v3, "completedpaflogs.json"

    .line 75
    .line 76
    invoke-direct {v2, v1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 83
    .line 84
    .line 85
    :cond_1
    return-void
.end method

.method private getDeviceName()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/a;->m()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const-string p0, "AAOS"

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Llb/a;->d()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method private static getDsid()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method private isOasisTrack(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)Z
    .locals 1

    .line 1
    iget-object p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 2
    .line 3
    const-string v0, "codec"

    .line 4
    .line 5
    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->audioQualityProvided:Ljava/util/Map;

    .line 12
    .line 13
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string p0, ""

    .line 25
    .line 26
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string p1, "alac"

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_2

    .line 37
    .line 38
    const-string p1, "ac-3"

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_2

    .line 45
    .line 46
    const-string p1, "ec-3"

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_2

    .line 53
    .line 54
    const-string p1, "ec+3"

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    const/4 p0, 0x0

    .line 64
    return p0

    .line 65
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 66
    return p0
.end method

.method private static pafAudioQualityFromSettingsAudioQuality(I)Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;
    .locals 1

    .line 1
    if-eqz p0, :cond_7

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_6

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_5

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_4

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x5

    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->UNKNOWN_QUALITY:Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 22
    .line 23
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getAudioQualitySetting()Lcom/apple/android/music/playback/model/AudioQuality;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_RES_LOSSLESS:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 28
    .line 29
    if-ne p0, v0, :cond_1

    .line 30
    .line 31
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->HIGH_RESOLUTION_LOSSLESS:Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 35
    .line 36
    if-ne p0, v0, :cond_2

    .line 37
    .line 38
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_2
    sget-object v0, Lcom/apple/android/music/playback/model/AudioQuality;->HIGH_EFFICIENCY:Lcom/apple/android/music/playback/model/AudioQuality;

    .line 42
    .line 43
    if-ne p0, v0, :cond_3

    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->HIGH_EFFICENCY:Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_3
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_4
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->HIGH_RESOLUTION_LOSSLESS:Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_5
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->LOSSLESS:Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_6
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->HIGH_QUALITY:Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_7
    sget-object p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;->HIGH_EFFICENCY:Lcom/apple/android/music/playback/reporting/PlayActivityHelper$PafAudioQuality;

    .line 61
    .line 62
    return-object p0
.end method

.method private recreateEventsDatabase()V
    .locals 2

    .line 1
    :try_start_0
    sget-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventsDatabase:Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getDatabaseName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->deleteDatabase(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;

    .line 17
    .line 18
    sget-object v1, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventsDatabase:Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    return-void

    .line 26
    :catch_0
    move-exception p0

    .line 27
    new-instance v0, Lcom/apple/android/music/playback/reporting/PlayActivityException;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityException;-><init>(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private static writeKeyValueInJsonObject(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catch_0
    move-exception p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method private static writePAFLog(Ljava/lang/String;)V
    .locals 8

    .line 1
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/a;->m()Z

    .line 6
    .line 7
    .line 8
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Llb/a;->m()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    sget-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    sget-object v0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 34
    .line 35
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {v0, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    goto :goto_0

    .line 45
    :goto_1
    new-instance v1, Ljava/io/File;

    .line 46
    .line 47
    invoke-static {v0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 52
    .line 53
    const-string v3, "PAF"

    .line 54
    .line 55
    invoke-static {v0, v2, v3}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 63
    .line 64
    .line 65
    new-instance v0, Ljava/io/File;

    .line 66
    .line 67
    const-string v2, "paflogs.json"

    .line 68
    .line 69
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :try_start_0
    new-instance v1, Ljava/io/FileOutputStream;

    .line 73
    .line 74
    const/4 v2, 0x1

    .line 75
    invoke-direct {v1, v0, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    .line 76
    .line 77
    .line 78
    new-instance v3, Ljava/io/PrintWriter;

    .line 79
    .line 80
    invoke-direct {v3, v1, v2}, Ljava/io/PrintWriter;-><init>(Ljava/io/OutputStream;Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 84
    .line 85
    .line 86
    move-result-wide v4

    .line 87
    const-wide/16 v6, 0x0

    .line 88
    .line 89
    cmp-long v0, v4, v6

    .line 90
    .line 91
    if-nez v0, :cond_1

    .line 92
    .line 93
    const-string v0, "{\r  \"data\": [\r"

    .line 94
    .line 95
    invoke-virtual {v3, v0}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3}, Ljava/io/PrintWriter;->flush()V

    .line 99
    .line 100
    .line 101
    :cond_1
    invoke-virtual {v3, p0}, Ljava/io/PrintWriter;->append(Ljava/lang/CharSequence;)Ljava/io/PrintWriter;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/io/PrintWriter;->flush()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3}, Ljava/io/PrintWriter;->close()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :catch_0
    move-exception p0

    .line 115
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 116
    .line 117
    .line 118
    goto :goto_2

    .line 119
    :catch_1
    move-exception p0

    .line 120
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    :goto_2
    return-void
.end method


# virtual methods
.method public getPostFrequency()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventRecorder:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;->getPostFrequency()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public recordEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V
    .locals 2

    .line 1
    const-string v0, "Recording play activity event: "

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventsDatabase:Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;->recordEvent(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteDatabaseCorruptException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception p1

    .line 21
    goto :goto_0

    .line 22
    :catch_1
    move-exception p0

    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/playback/reporting/PlayActivityException;

    .line 27
    .line 28
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityException;-><init>(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    new-instance v0, Lcom/apple/android/music/playback/reporting/PlayActivityException;

    .line 39
    .line 40
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/reporting/PlayActivityException;-><init>(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->recreateEventsDatabase()V

    .line 47
    .line 48
    .line 49
    :goto_1
    return-void
.end method

.method public release()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventsDatabase:Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public sendEvents()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventsDatabase:Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;->getUnreportedEvents()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "Sending %d play activity events"

    .line 29
    .line 30
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventRecorder:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;->getFeedRequestPostUrl()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->createEventPayload(Ljava/util/List;Ljava/lang/String;)Ljava/util/Map;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventRecorder:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;->sendEventData(Ljava/util/Map;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventsDatabase:Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/playback/reporting/PlayActivityEventsDataBase;->deleteAllEvents()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method public shouldSendEventsNow(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)Z
    .locals 3

    .line 1
    iget v0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventType:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_2

    .line 6
    .line 7
    iget p1, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventReasonHintType:I

    .line 8
    .line 9
    if-eq p1, v2, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->eventRecorder:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;->shouldPostAllPlayStartEvents()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return v1

    .line 21
    :cond_1
    :goto_0
    return v2

    .line 22
    :cond_2
    if-nez v0, :cond_5

    .line 23
    .line 24
    iget p0, p1, Lcom/apple/android/music/playback/reporting/PlayActivityEvent;->eventEndReasonType:I

    .line 25
    .line 26
    const/4 p1, 0x3

    .line 27
    if-eq p0, p1, :cond_4

    .line 28
    .line 29
    const/4 p1, 0x7

    .line 30
    if-ne p0, p1, :cond_3

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_3
    return v1

    .line 34
    :cond_4
    :goto_1
    return v2

    .line 35
    :cond_5
    const/4 p0, 0x2

    .line 36
    if-ne v0, p0, :cond_6

    .line 37
    .line 38
    return v2

    .line 39
    :cond_6
    return v1
.end method
