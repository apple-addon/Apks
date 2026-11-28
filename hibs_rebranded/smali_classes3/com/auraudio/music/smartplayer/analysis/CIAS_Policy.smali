.class public Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;,
        Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountErrtListener;,
        Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioListener;,
        Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;
    }
.end annotation


# static fields
.field static logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addAudio(Ljava/lang/String;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    .line 3
    .line 4
    if-eqz p2, :cond_2

    .line 5
    .line 6
    iget-object v1, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->userEmail:Ljava/lang/String;

    .line 7
    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_2

    .line 13
    .line 14
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v3, "https://www.hibymusic.com:8444/hiby2server/statistical/p/"

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v3, "/"

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    sget-object p1, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;->logger:Lorg/apache/log4j/Logger;

    .line 36
    .line 37
    new-instance v3, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v4, "addAudio uriBuilder="

    .line 43
    .line 44
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {p1, v3}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    new-instance p1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;

    .line 62
    .line 63
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;-><init>()V

    .line 64
    .line 65
    .line 66
    :try_start_0
    new-instance v3, Ljava/lang/String;

    .line 67
    .line 68
    iget-object v4, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->name:Ljava/lang/String;

    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/lang/String;->getBytes()[B

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    const-string v5, "utf-8"

    .line 75
    .line 76
    invoke-direct {v3, v4, v5}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setName(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :catch_0
    move-exception v3

    .line 84
    invoke-virtual {v3}, Ljava/lang/Throwable;->printStackTrace()V

    .line 85
    .line 86
    .line 87
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->name:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setName(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    :goto_0
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->bits:Ljava/lang/Integer;

    .line 93
    .line 94
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setBits(Ljava/lang/Integer;)V

    .line 95
    .line 96
    .line 97
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->channels:Ljava/lang/Integer;

    .line 98
    .line 99
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setChannels(Ljava/lang/Integer;)V

    .line 100
    .line 101
    .line 102
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->bits:Ljava/lang/Integer;

    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-ne v3, v0, :cond_1

    .line 109
    .line 110
    const/4 v3, 0x3

    .line 111
    goto :goto_1

    .line 112
    :cond_1
    const/4 v3, 0x1

    .line 113
    :goto_1
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setFormat(Ljava/lang/Integer;)V

    .line 118
    .line 119
    .line 120
    new-instance v3, Ljava/util/Date;

    .line 121
    .line 122
    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setLastListenTime(Ljava/util/Date;)V

    .line 126
    .line 127
    .line 128
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->rate:Ljava/lang/Integer;

    .line 129
    .line 130
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setRate(Ljava/lang/Integer;)V

    .line 134
    .line 135
    .line 136
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->style:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setStyle(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->totalCounts:Ljava/lang/Integer;

    .line 142
    .line 143
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setTotalCounts(Ljava/lang/Integer;)V

    .line 144
    .line 145
    .line 146
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->duration:Ljava/lang/Integer;

    .line 147
    .line 148
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setDuration(Ljava/lang/Integer;)V

    .line 149
    .line 150
    .line 151
    iget-object v3, p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->pathOnClient:Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setPathOnClient(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->setUserEmail(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    new-array v0, v0, [Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;

    .line 160
    .line 161
    const/4 v1, 0x0

    .line 162
    aput-object p1, v0, v1

    .line 163
    .line 164
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getObjectMapper()Lcom/google/gson/Gson;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p1, v0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    sget-object v0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;->logger:Lorg/apache/log4j/Logger;

    .line 177
    .line 178
    new-instance v1, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    const-string v3, "infostr="

    .line 184
    .line 185
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    new-instance v8, Ljava/util/HashMap;

    .line 199
    .line 200
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 201
    .line 202
    .line 203
    const-string v0, "audiostatistical"

    .line 204
    .line 205
    invoke-interface {v8, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    new-instance p1, Lcom/hiby/music/sdk/util/MultipartEntityRequest;

    .line 209
    .line 210
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v5

    .line 214
    new-instance v6, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioListener;

    .line 215
    .line 216
    invoke-direct {v6, p0, p2, p3, p4}, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioListener;-><init>(Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V

    .line 217
    .line 218
    .line 219
    new-instance v7, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;

    .line 220
    .line 221
    invoke-direct {v7, p0, p2, p3, p4}, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$AddAudioErrtListener;-><init>(Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V

    .line 222
    .line 223
    .line 224
    const/4 v4, 0x1

    .line 225
    move-object v3, p1

    .line 226
    invoke-direct/range {v3 .. v8}, Lcom/hiby/music/sdk/util/MultipartEntityRequest;-><init>(ILjava/lang/String;LG2/o$b;LG2/o$a;Ljava/util/Map;)V

    .line 227
    .line 228
    .line 229
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 234
    .line 235
    .line 236
    move-result-object p2

    .line 237
    invoke-virtual {p2, p1}, LG2/n;->a(LG2/m;)LG2/m;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 238
    .line 239
    .line 240
    goto :goto_2

    .line 241
    :catch_1
    move-exception p1

    .line 242
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 243
    .line 244
    .line 245
    :cond_2
    :goto_2
    return-void
.end method

.method public createRecord(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->valueOf(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getRecordCounts()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/activeandroid/Cache;->openDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "SELECT COUNT(*) FROM nativedb_audiostatistical"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v0, v1, v2}, Landroid/database/DatabaseUtils;->longForQuery(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/String;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    long-to-int v1, v0

    .line 13
    return v1
.end method

.method public getRecords(II)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/activeandroid/query/Select;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/activeandroid/query/Select;-><init>()V

    .line 9
    .line 10
    .line 11
    const-class v2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, p1}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1, p2}, Lcom/activeandroid/query/From;->offset(I)Lcom/activeandroid/query/From;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-eqz p2, :cond_0

    .line 40
    .line 41
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    check-cast p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    .line 46
    .line 47
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    return-object v0
.end method

.method public increaseAudioCount(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;Z)V
    .locals 12

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    .line 3
    .line 4
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getEmail()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getToken()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-eqz v2, :cond_4

    .line 24
    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    goto/16 :goto_4

    .line 28
    .line 29
    :cond_1
    iget-object p1, v4, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->uuid:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    iget-object p1, v4, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->pathOnClient:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v0, v4, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->duration:Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    int-to-long v0, v0

    .line 43
    invoke-static {v2, p1, v0, v1}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->calculateAudioUuid(Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v1, "https://www.hibymusic.com:8444/hiby2server/statistical/p/2/"

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v1, "/"

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v1, "/"

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p1, "/"

    .line 77
    .line 78
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p1, "totalCounts"

    .line 82
    .line 83
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string p1, "/"

    .line 87
    .line 88
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    new-instance p1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v1, "accumulate-"

    .line 97
    .line 98
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget-object v1, v4, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->totalCounts:Ljava/lang/Integer;

    .line 102
    .line 103
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    sget-object p1, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;->logger:Lorg/apache/log4j/Logger;

    .line 114
    .line 115
    new-instance v1, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v5, "sendIncreaseCount uriBuilder="

    .line 121
    .line 122
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-virtual {p1, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    if-eqz p3, :cond_3

    .line 140
    .line 141
    new-instance p1, Ljava/lang/Object;

    .line 142
    .line 143
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 144
    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_3
    const/4 p1, 0x0

    .line 148
    :goto_1
    new-instance v11, Lcom/auraudio/music/smartplayer/utils/SmartJsonObjectRequest;

    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    new-instance v9, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;

    .line 155
    .line 156
    move-object v0, v9

    .line 157
    move-object v1, p0

    .line 158
    move-object v5, p1

    .line 159
    move-object v6, p2

    .line 160
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountListener;-><init>(Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V

    .line 161
    .line 162
    .line 163
    new-instance v10, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountErrtListener;

    .line 164
    .line 165
    invoke-direct {v10, p0, p1, p2}, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy$IncreaseAudioCountErrtListener;-><init>(Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V

    .line 166
    .line 167
    .line 168
    const/4 v6, 0x1

    .line 169
    const/4 v8, 0x0

    .line 170
    move-object v5, v11

    .line 171
    invoke-direct/range {v5 .. v10}, Lcom/auraudio/music/smartplayer/utils/SmartJsonObjectRequest;-><init>(ILjava/lang/String;Lorg/json/JSONObject;LG2/o$b;LG2/o$a;)V

    .line 172
    .line 173
    .line 174
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-virtual {p2, v11}, LG2/n;->a(LG2/m;)LG2/m;

    .line 183
    .line 184
    .line 185
    if-eqz p3, :cond_4

    .line 186
    .line 187
    monitor-enter p1

    .line 188
    const-wide/16 p2, 0x2710

    .line 189
    .line 190
    :try_start_0
    invoke-virtual {p1, p2, p3}, Ljava/lang/Object;->wait(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 191
    .line 192
    .line 193
    goto :goto_2

    .line 194
    :catchall_0
    move-exception p2

    .line 195
    goto :goto_3

    .line 196
    :catch_0
    move-exception p2

    .line 197
    :try_start_1
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 198
    .line 199
    .line 200
    :goto_2
    monitor-exit p1

    .line 201
    goto :goto_4

    .line 202
    :goto_3
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 203
    throw p2

    .line 204
    :cond_4
    :goto_4
    return-void
.end method

.method public saveRecord(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)Z
    .locals 7

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/activeandroid/Model;->getId()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const-string v2, "audio="

    .line 9
    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    sget-object v0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;->logger:Lorg/apache/log4j/Logger;

    .line 13
    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->name:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v2, ", saved."

    .line 28
    .line 29
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    new-instance v0, Lcom/activeandroid/query/Select;

    .line 40
    .line 41
    invoke-direct {v0}, Lcom/activeandroid/query/Select;-><init>()V

    .line 42
    .line 43
    .line 44
    const-class v2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-array v2, v1, [Ljava/lang/Object;

    .line 51
    .line 52
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->uuid:Ljava/lang/String;

    .line 53
    .line 54
    if-eqz v3, :cond_0

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    iget-object v3, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->userEmail:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v4, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->pathOnClient:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v5, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->duration:Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    int-to-long v5, v5

    .line 68
    invoke-static {v3, v4, v5, v6}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioStatistical;->calculateAudioUuid(Ljava/lang/String;Ljava/lang/String;J)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    :goto_0
    const/4 v4, 0x0

    .line 73
    aput-object v3, v2, v4

    .line 74
    .line 75
    const-string v3, "uuid=?"

    .line 76
    .line 77
    invoke-virtual {v0, v3, v2}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;

    .line 86
    .line 87
    if-eqz v0, :cond_1

    .line 88
    .line 89
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->totalCounts:Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->totalCounts:Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    add-int/2addr v2, p1

    .line 102
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->totalCounts:Ljava/lang/Integer;

    .line 107
    .line 108
    new-instance p1, Ljava/util/Date;

    .line 109
    .line 110
    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    .line 111
    .line 112
    .line 113
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->lastListenTime:Ljava/util/Date;

    .line 114
    .line 115
    new-instance p1, Ljava/util/Date;

    .line 116
    .line 117
    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    .line 118
    .line 119
    .line 120
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->lastCommitTime:Ljava/util/Date;

    .line 121
    .line 122
    invoke-virtual {v0}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_1
    new-instance v0, Ljava/util/Date;

    .line 127
    .line 128
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 129
    .line 130
    .line 131
    iput-object v0, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->lastCommitTime:Ljava/util/Date;

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/analysis/CIAS_Policy;->logger:Lorg/apache/log4j/Logger;

    .line 138
    .line 139
    new-instance v3, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_CIAS;->name:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string p1, " already has id column."

    .line 153
    .line 154
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    :goto_1
    return v1
.end method
