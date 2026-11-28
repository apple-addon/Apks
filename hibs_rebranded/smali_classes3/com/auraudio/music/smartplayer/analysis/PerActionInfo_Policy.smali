.class public Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/analysis/IStatisticalPolicy;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy$IncreaseAudioCountListener;,
        Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy$IncreaseAudioCountErrtListener;
    }
.end annotation


# static fields
.field static logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy;->logger:Lorg/apache/log4j/Logger;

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
.method public createRecord(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;
    .locals 14

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRenderType()I

    .line 6
    .line 7
    .line 8
    move-result v11

    .line 9
    const/16 v0, 0xe3

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-ne v11, v0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/hiby/music/sdk/usb/SmartUsb;->native_get_usb_pid()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Lcom/hiby/music/sdk/usb/SmartUsb;->native_get_usb_vid()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3}, Lcom/hiby/music/sdk/usb/SmartUsb;->native_get_usb_version()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-static {}, Lcom/hiby/music/sdk/usb/SmartUsb;->get()Lcom/hiby/music/sdk/usb/SmartUsb;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v4}, Lcom/hiby/music/sdk/usb/SmartUsb;->native_get_usb_product_name()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    new-instance v5, Lcom/auraudio/music/smartplayer/userlogin/model/DacInfo;

    .line 63
    .line 64
    invoke-direct {v5, v2, v0, v4, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/DacInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getObjectMapper()Lcom/google/gson/Gson;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0, v5}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 79
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Base64;->encode([B)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 87
    :goto_0
    move-object v12, v0

    .line 88
    goto :goto_2

    .line 89
    :catch_0
    move-exception v2

    .line 90
    goto :goto_1

    .line 91
    :catch_1
    move-exception v2

    .line 92
    move-object v0, v1

    .line 93
    :goto_1
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    move-object v12, v1

    .line 98
    :goto_2
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getmHibyUserBaseInfo()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v13, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;

    .line 111
    .line 112
    new-instance v2, Ljava/util/Date;

    .line 113
    .line 114
    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    .line 115
    .line 116
    .line 117
    iget v3, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 118
    .line 119
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    iget-wide v4, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleRate:J

    .line 124
    .line 125
    long-to-int v5, v4

    .line 126
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    iget v5, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->sampleSize:I

    .line 131
    .line 132
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    iget v6, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->channel:I

    .line 137
    .line 138
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    iget v7, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 143
    .line 144
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v7

    .line 148
    iget-object v8, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 149
    .line 150
    invoke-static {v8}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v8

    .line 154
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 155
    .line 156
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUitls;->source(Ljava/lang/String;)I

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    if-eqz v0, :cond_1

    .line 165
    .line 166
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getEmail()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    move-object v10, p1

    .line 171
    goto :goto_3

    .line 172
    :cond_1
    move-object v10, v1

    .line 173
    :goto_3
    move-object v1, v13

    .line 174
    invoke-direct/range {v1 .. v12}, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;-><init>(Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;)V

    .line 175
    .line 176
    .line 177
    return-object v13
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
    const-string v1, "SELECT COUNT(*) FROM nativedb_peractioninfo"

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
    const-class v2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;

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
    check-cast p2, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;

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
    .locals 11

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "http://www.hibymusic.com:8444/hiby2server/statistical/p/3/v2"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;

    .line 14
    .line 15
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->bits:Ljava/lang/Integer;

    .line 19
    .line 20
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->bits:Ljava/lang/Integer;

    .line 21
    .line 22
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->channels:Ljava/lang/Integer;

    .line 23
    .line 24
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->channels:Ljava/lang/Integer;

    .line 25
    .line 26
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->duration:Ljava/lang/Integer;

    .line 27
    .line 28
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->duration:Ljava/lang/Integer;

    .line 29
    .line 30
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->format:Ljava/lang/Integer;

    .line 31
    .line 32
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->format:Ljava/lang/Integer;

    .line 33
    .line 34
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->rate:Ljava/lang/Integer;

    .line 35
    .line 36
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->rate:Ljava/lang/Integer;

    .line 37
    .line 38
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->source:Ljava/lang/Integer;

    .line 39
    .line 40
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->source:Ljava/lang/Integer;

    .line 41
    .line 42
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->suffix:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->suffix:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->time:Ljava/util/Date;

    .line 47
    .line 48
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->time:Ljava/util/Date;

    .line 49
    .line 50
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->userId:Ljava/lang/String;

    .line 51
    .line 52
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->user:Ljava/lang/String;

    .line 53
    .line 54
    iget v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->renderType:I

    .line 55
    .line 56
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->renderType:Ljava/lang/Integer;

    .line 61
    .line 62
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;->dacInfo:Ljava/lang/String;

    .line 63
    .line 64
    iput-object v2, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoPerActionInfoV2;->dacInfo:Ljava/lang/String;

    .line 65
    .line 66
    if-eqz p3, :cond_0

    .line 67
    .line 68
    new-instance v2, Ljava/lang/Object;

    .line 69
    .line 70
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    const/4 v2, 0x0

    .line 75
    :goto_0
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getObjectMapper()Lcom/google/gson/Gson;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-virtual {v3, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    sget-object v3, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy;->logger:Lorg/apache/log4j/Logger;

    .line 88
    .line 89
    new-instance v4, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v5, "infostr="

    .line 95
    .line 96
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v3, v4}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    new-instance v10, Ljava/util/HashMap;

    .line 110
    .line 111
    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 112
    .line 113
    .line 114
    const-string v3, "as_per_action_info"

    .line 115
    .line 116
    invoke-interface {v10, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    const-string v1, "deviceid"

    .line 120
    .line 121
    invoke-static {}, Lcom/auraudio/music/smartplayer/analysis/StatisticalUitls;->getDeviceId()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-interface {v10, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    new-instance v1, Lcom/hiby/music/sdk/util/MultipartEntityRequest;

    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    new-instance v8, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy$IncreaseAudioCountListener;

    .line 135
    .line 136
    invoke-direct {v8, p0, p1, v2, p2}, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy$IncreaseAudioCountListener;-><init>(Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy;Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V

    .line 137
    .line 138
    .line 139
    new-instance v9, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy$IncreaseAudioCountErrtListener;

    .line 140
    .line 141
    invoke-direct {v9, p0, v2, p2}, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy$IncreaseAudioCountErrtListener;-><init>(Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy;Ljava/lang/Object;Lcom/auraudio/music/smartplayer/analysis/StatisticalUploadManager$ResponseListener;)V

    .line 142
    .line 143
    .line 144
    const/4 v6, 0x1

    .line 145
    move-object v5, v1

    .line 146
    invoke-direct/range {v5 .. v10}, Lcom/hiby/music/sdk/util/MultipartEntityRequest;-><init>(ILjava/lang/String;LG2/o$b;LG2/o$a;Ljava/util/Map;)V

    .line 147
    .line 148
    .line 149
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getRequestQueue()LG2/n;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1, v1}, LG2/n;->a(LG2/m;)LG2/m;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 158
    .line 159
    .line 160
    if-eqz p3, :cond_1

    .line 161
    .line 162
    monitor-enter v2

    .line 163
    const-wide/16 p1, 0x2710

    .line 164
    .line 165
    :try_start_1
    invoke-virtual {v2, p1, p2}, Ljava/lang/Object;->wait(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :catchall_0
    move-exception p1

    .line 170
    goto :goto_2

    .line 171
    :catch_0
    move-exception p1

    .line 172
    :try_start_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    :goto_1
    monitor-exit v2

    .line 176
    goto :goto_3

    .line 177
    :goto_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 178
    throw p1

    .line 179
    :catch_1
    move-exception p1

    .line 180
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 181
    .line 182
    .line 183
    :cond_1
    :goto_3
    return-void
.end method

.method public saveRecord(Lcom/auraudio/music/smartplayer/analysis/IStatisticalRecord;)Z
    .locals 3

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/analysis/NativeDB_PerActionInfo;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/activeandroid/Model;->getId()Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/activeandroid/Model;->save()Ljava/lang/Long;

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/analysis/PerActionInfo_Policy;->logger:Lorg/apache/log4j/Logger;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "audio="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/activeandroid/Model;->getId()Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p1, " already has id column."

    .line 33
    .line 34
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    const/4 p1, 0x1

    .line 45
    return p1
.end method
