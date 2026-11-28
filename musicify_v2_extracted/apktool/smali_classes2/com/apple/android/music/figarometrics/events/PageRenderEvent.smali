.class public Lcom/apple/android/music/figarometrics/events/PageRenderEvent;
.super Lcom/apple/android/music/figarometrics/events/NetworkEvent;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;
    }
.end annotation


# static fields
.field private static BLOCKING_DATA_REQUEST_START_TIME:Ljava/lang/String; = "blockingDataRequestStartTime"

.field private static DATA_PARSE_END:Ljava/lang/String; = "primaryDataParseEndTime"

.field private static DATA_PARSE_START:Ljava/lang/String; = "primaryDataParseStartTime"

.field private static DATA_REQUEST_END:Ljava/lang/String; = "primaryDataResponseEndTime"

.field private static DATA_REQUEST_START:Ljava/lang/String; = "primaryDataRequestStartTime"

.field private static IS_APP_LAUNCH:Ljava/lang/String; = "isAppLaunch"

.field private static IS_CACHED:Ljava/lang/String; = "isPrimaryDataResponseCached"

.field private static LOADER_PAGE_APPEAR_TIME:Ljava/lang/String; = "interstitialPageAppearTime"

.field private static PAGE_LOADED:Ljava/lang/String; = "pageEndTime"

.field private static PAGE_STARTED:Ljava/lang/String; = "pageRequestTime"

.field private static RESOURCE_REQUEST_END:Ljava/lang/String; = "resourceRequestEndTime"

.field private static RESOURCE_REQUEST_START:Ljava/lang/String; = "resourceRequestStartTime"


# instance fields
.field private blockingDataArray:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;",
            ">;"
        }
    .end annotation
.end field

.field private blockingDataRequestStartTime:J

.field private interstitialPageAppearTime:J

.field private isAppLaunch:Z

.field private isPrimaryDataResponseCached:Z

.field private pageEndTime:J

.field private pageRequestTime:J

.field private primaryDataParseEndTime:J

.field private primaryDataParseStartTime:J

.field private primaryDataRequestStartTime:J

.field private primaryDataResponseEndTime:J

.field private resourceRequestEndTime:J

.field private resourceRequestStartTime:J


# direct methods
.method public constructor <init>(LN8/q;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$EventType;->pageRender:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/figarometrics/events/NetworkEvent;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;LN8/q;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->isAppLaunch:Z

    .line 8
    .line 9
    const-wide/16 v0, -0x1

    .line 10
    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->pageRequestTime:J

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->pageEndTime:J

    .line 14
    .line 15
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->interstitialPageAppearTime:J

    .line 16
    .line 17
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataRequestStartTime:J

    .line 18
    .line 19
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataResponseEndTime:J

    .line 20
    .line 21
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataParseStartTime:J

    .line 22
    .line 23
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataParseEndTime:J

    .line 24
    .line 25
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->resourceRequestStartTime:J

    .line 26
    .line 27
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->resourceRequestEndTime:J

    .line 28
    .line 29
    iput-wide v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->blockingDataRequestStartTime:J

    .line 30
    .line 31
    new-instance v0, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v1, "PROVIDER: "

    .line 34
    .line 35
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p1}, LN8/q;->getMetricPageId()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {p0, p1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private getDate(J)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance p0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v0, "MMM dd HH:mm:ss.SSS"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljava/util/Date;

    .line 9
    .line 10
    invoke-direct {v0, p1, p2}, Ljava/util/Date;-><init>(J)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private logEventData(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/Event;->getPage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/Event;->getPage()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method public addBlockingData(Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->blockingDataArray:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->blockingDataArray:Ljava/util/ArrayList;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->blockingDataArray:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public collectData()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 2
    .line 3
    const-string v1, "topic"

    .line 4
    .line 5
    const-string v2, "xp_amp_music_perf"

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 11
    .line 12
    sget-object v1, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->IS_CACHED:Ljava/lang/String;

    .line 13
    .line 14
    iget-boolean v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->isPrimaryDataResponseCached:Z

    .line 15
    .line 16
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    sget-object v1, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->IS_CACHED:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ": "

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->isPrimaryDataResponseCached:Z

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    const-string v2, "true"

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const-string v2, "false"

    .line 46
    .line 47
    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->interstitialPageAppearTime:J

    .line 58
    .line 59
    const-wide/16 v4, -0x1

    .line 60
    .line 61
    cmp-long v0, v2, v4

    .line 62
    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 66
    .line 67
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->LOADER_PAGE_APPEAR_TIME:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    new-instance v0, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->LOADER_PAGE_APPEAR_TIME:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->interstitialPageAppearTime:J

    .line 90
    .line 91
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->pageRequestTime:J

    .line 106
    .line 107
    cmp-long v0, v2, v4

    .line 108
    .line 109
    if-eqz v0, :cond_2

    .line 110
    .line 111
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 112
    .line 113
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->PAGE_STARTED:Ljava/lang/String;

    .line 114
    .line 115
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    new-instance v0, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 125
    .line 126
    .line 127
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->PAGE_STARTED:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->pageRequestTime:J

    .line 136
    .line 137
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    :cond_2
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->pageEndTime:J

    .line 152
    .line 153
    cmp-long v0, v2, v4

    .line 154
    .line 155
    if-eqz v0, :cond_3

    .line 156
    .line 157
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 158
    .line 159
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->PAGE_LOADED:Ljava/lang/String;

    .line 160
    .line 161
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    new-instance v0, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->PAGE_LOADED:Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->pageEndTime:J

    .line 182
    .line 183
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v2

    .line 187
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :cond_3
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataRequestStartTime:J

    .line 198
    .line 199
    cmp-long v0, v2, v4

    .line 200
    .line 201
    if-eqz v0, :cond_4

    .line 202
    .line 203
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 204
    .line 205
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->DATA_REQUEST_START:Ljava/lang/String;

    .line 206
    .line 207
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    new-instance v0, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 217
    .line 218
    .line 219
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->DATA_REQUEST_START:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataRequestStartTime:J

    .line 228
    .line 229
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    :cond_4
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataResponseEndTime:J

    .line 244
    .line 245
    cmp-long v0, v2, v4

    .line 246
    .line 247
    if-eqz v0, :cond_5

    .line 248
    .line 249
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 250
    .line 251
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->DATA_REQUEST_END:Ljava/lang/String;

    .line 252
    .line 253
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 254
    .line 255
    .line 256
    move-result-object v2

    .line 257
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    new-instance v0, Ljava/lang/StringBuilder;

    .line 261
    .line 262
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 263
    .line 264
    .line 265
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->DATA_REQUEST_END:Ljava/lang/String;

    .line 266
    .line 267
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataResponseEndTime:J

    .line 274
    .line 275
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    :cond_5
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataParseStartTime:J

    .line 290
    .line 291
    cmp-long v0, v2, v4

    .line 292
    .line 293
    if-eqz v0, :cond_6

    .line 294
    .line 295
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 296
    .line 297
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->DATA_PARSE_START:Ljava/lang/String;

    .line 298
    .line 299
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    new-instance v0, Ljava/lang/StringBuilder;

    .line 307
    .line 308
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 309
    .line 310
    .line 311
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->DATA_PARSE_START:Ljava/lang/String;

    .line 312
    .line 313
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataParseStartTime:J

    .line 320
    .line 321
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 326
    .line 327
    .line 328
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    :cond_6
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataParseEndTime:J

    .line 336
    .line 337
    cmp-long v0, v2, v4

    .line 338
    .line 339
    if-eqz v0, :cond_7

    .line 340
    .line 341
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 342
    .line 343
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->DATA_PARSE_END:Ljava/lang/String;

    .line 344
    .line 345
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    new-instance v0, Ljava/lang/StringBuilder;

    .line 353
    .line 354
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 355
    .line 356
    .line 357
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->DATA_PARSE_END:Ljava/lang/String;

    .line 358
    .line 359
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 360
    .line 361
    .line 362
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 363
    .line 364
    .line 365
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataParseEndTime:J

    .line 366
    .line 367
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v0

    .line 378
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    :cond_7
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->resourceRequestStartTime:J

    .line 382
    .line 383
    cmp-long v0, v2, v4

    .line 384
    .line 385
    if-eqz v0, :cond_8

    .line 386
    .line 387
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 388
    .line 389
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->RESOURCE_REQUEST_START:Ljava/lang/String;

    .line 390
    .line 391
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    new-instance v0, Ljava/lang/StringBuilder;

    .line 399
    .line 400
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 401
    .line 402
    .line 403
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->RESOURCE_REQUEST_START:Ljava/lang/String;

    .line 404
    .line 405
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 406
    .line 407
    .line 408
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 409
    .line 410
    .line 411
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->resourceRequestStartTime:J

    .line 412
    .line 413
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    :cond_8
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->resourceRequestEndTime:J

    .line 428
    .line 429
    cmp-long v0, v2, v4

    .line 430
    .line 431
    if-eqz v0, :cond_9

    .line 432
    .line 433
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 434
    .line 435
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->RESOURCE_REQUEST_END:Ljava/lang/String;

    .line 436
    .line 437
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    new-instance v0, Ljava/lang/StringBuilder;

    .line 445
    .line 446
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 447
    .line 448
    .line 449
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->RESOURCE_REQUEST_END:Ljava/lang/String;

    .line 450
    .line 451
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->resourceRequestEndTime:J

    .line 458
    .line 459
    invoke-direct {p0, v2, v3}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v2

    .line 463
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 464
    .line 465
    .line 466
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 471
    .line 472
    .line 473
    :cond_9
    iget-wide v2, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->blockingDataRequestStartTime:J

    .line 474
    .line 475
    cmp-long v0, v2, v4

    .line 476
    .line 477
    if-eqz v0, :cond_a

    .line 478
    .line 479
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 480
    .line 481
    sget-object v6, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->BLOCKING_DATA_REQUEST_START_TIME:Ljava/lang/String;

    .line 482
    .line 483
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    new-instance v0, Ljava/lang/StringBuilder;

    .line 491
    .line 492
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 493
    .line 494
    .line 495
    sget-object v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->BLOCKING_DATA_REQUEST_START_TIME:Ljava/lang/String;

    .line 496
    .line 497
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 498
    .line 499
    .line 500
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 501
    .line 502
    .line 503
    iget-wide v1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->blockingDataRequestStartTime:J

    .line 504
    .line 505
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->getDate(J)Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v1

    .line 509
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->logEventData(Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->blockingDataArray:Ljava/util/ArrayList;

    .line 520
    .line 521
    if-eqz v0, :cond_11

    .line 522
    .line 523
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 524
    .line 525
    .line 526
    move-result v0

    .line 527
    if-lez v0, :cond_11

    .line 528
    .line 529
    new-instance v0, Ljava/util/ArrayList;

    .line 530
    .line 531
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 532
    .line 533
    .line 534
    iget-object v1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->blockingDataArray:Ljava/util/ArrayList;

    .line 535
    .line 536
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 541
    .line 542
    .line 543
    move-result v2

    .line 544
    if-eqz v2, :cond_10

    .line 545
    .line 546
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 547
    .line 548
    .line 549
    move-result-object v2

    .line 550
    check-cast v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;

    .line 551
    .line 552
    new-instance v3, Ljava/util/HashMap;

    .line 553
    .line 554
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 555
    .line 556
    .line 557
    iget-boolean v6, v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->isResponseCached:Z

    .line 558
    .line 559
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 560
    .line 561
    .line 562
    move-result-object v6

    .line 563
    const-string v7, "isResponseCached"

    .line 564
    .line 565
    invoke-virtual {v3, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 566
    .line 567
    .line 568
    iget-wide v6, v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->requestStartTime:J

    .line 569
    .line 570
    cmp-long v8, v6, v4

    .line 571
    .line 572
    if-eqz v8, :cond_b

    .line 573
    .line 574
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 575
    .line 576
    .line 577
    move-result-object v6

    .line 578
    const-string v7, "requestStartTime"

    .line 579
    .line 580
    invoke-virtual {v3, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 581
    .line 582
    .line 583
    :cond_b
    iget-wide v6, v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->responseStartTime:J

    .line 584
    .line 585
    cmp-long v8, v6, v4

    .line 586
    .line 587
    if-eqz v8, :cond_c

    .line 588
    .line 589
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 590
    .line 591
    .line 592
    move-result-object v6

    .line 593
    const-string v7, "responseStartTime"

    .line 594
    .line 595
    invoke-virtual {v3, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 596
    .line 597
    .line 598
    :cond_c
    iget-wide v6, v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->responseEndTime:J

    .line 599
    .line 600
    cmp-long v8, v6, v4

    .line 601
    .line 602
    if-eqz v8, :cond_d

    .line 603
    .line 604
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 605
    .line 606
    .line 607
    move-result-object v6

    .line 608
    const-string v7, "responseEndTime"

    .line 609
    .line 610
    invoke-virtual {v3, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    :cond_d
    iget-wide v6, v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->parseStartTime:J

    .line 614
    .line 615
    cmp-long v8, v6, v4

    .line 616
    .line 617
    if-eqz v8, :cond_e

    .line 618
    .line 619
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 620
    .line 621
    .line 622
    move-result-object v6

    .line 623
    const-string v7, "parseStartTime"

    .line 624
    .line 625
    invoke-virtual {v3, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    :cond_e
    iget-wide v6, v2, Lcom/apple/android/music/figarometrics/events/PageRenderEvent$BlockingData;->parseEndTime:J

    .line 629
    .line 630
    cmp-long v2, v6, v4

    .line 631
    .line 632
    if-eqz v2, :cond_f

    .line 633
    .line 634
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 635
    .line 636
    .line 637
    move-result-object v2

    .line 638
    const-string v6, "parseEndTime"

    .line 639
    .line 640
    invoke-virtual {v3, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 641
    .line 642
    .line 643
    :cond_f
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 644
    .line 645
    .line 646
    goto :goto_1

    .line 647
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 648
    .line 649
    const-string v2, "blockingData"

    .line 650
    .line 651
    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 652
    .line 653
    .line 654
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 655
    .line 656
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/NetworkEvent;->getNumberOfCores()I

    .line 657
    .line 658
    .line 659
    move-result v1

    .line 660
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 661
    .line 662
    .line 663
    move-result-object v1

    .line 664
    const-string v2, "cores"

    .line 665
    .line 666
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 670
    .line 671
    sget-object v1, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    .line 672
    .line 673
    const/4 v2, 0x0

    .line 674
    aget-object v1, v1, v2

    .line 675
    .line 676
    const-string v2, "abi"

    .line 677
    .line 678
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 679
    .line 680
    .line 681
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 682
    .line 683
    const-string v1, "application-state"

    .line 684
    .line 685
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/NetworkEvent;->getApplicationState()Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v2

    .line 689
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 690
    .line 691
    .line 692
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 693
    .line 694
    const-string v1, "device-state"

    .line 695
    .line 696
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/NetworkEvent;->getDeviceState()Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    iget-object v0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 704
    .line 705
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/NetworkEvent;->getNetworkCapabilities()Ljava/util/Map;

    .line 706
    .line 707
    .line 708
    move-result-object v1

    .line 709
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 710
    .line 711
    .line 712
    :cond_11
    iget-boolean v0, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->isAppLaunch:Z

    .line 713
    .line 714
    if-eqz v0, :cond_12

    .line 715
    .line 716
    iget-object p0, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 717
    .line 718
    sget-object v0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->IS_APP_LAUNCH:Ljava/lang/String;

    .line 719
    .line 720
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 721
    .line 722
    invoke-virtual {p0, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 723
    .line 724
    .line 725
    :cond_12
    return-void
.end method

.method public setAppLaunch(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->isAppLaunch:Z

    .line 2
    .line 3
    return-void
.end method

.method public setBlockingDataRequestStartTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->blockingDataRequestStartTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setInterstitialPageAppearTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->interstitialPageAppearTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setPageEndTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->pageEndTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setPageRequestTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->pageRequestTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setPrimaryDataParseEndTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataParseEndTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setPrimaryDataParseStartTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataParseStartTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setPrimaryDataRequestStartTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataRequestStartTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setPrimaryDataResponseCached(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->isPrimaryDataResponseCached:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPrimaryDataResponseEndTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->primaryDataResponseEndTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setResourceRequestEndTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->resourceRequestEndTime:J

    .line 2
    .line 3
    return-void
.end method

.method public setResourceRequestStartTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->resourceRequestStartTime:J

    .line 2
    .line 3
    return-void
.end method
