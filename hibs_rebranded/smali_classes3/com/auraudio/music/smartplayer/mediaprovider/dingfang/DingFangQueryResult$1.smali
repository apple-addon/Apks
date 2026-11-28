.class Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->loadAlbumInfo(J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onResult(ILjava/lang/Object;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;Z)Z

    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    monitor-enter p1

    .line 16
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 17
    .line 18
    invoke-static {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;Z)Z

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 22
    .line 23
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p2}, Ljava/lang/Object;->notifyAll()V

    .line 28
    .line 29
    .line 30
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 32
    .line 33
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p2

    .line 38
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw p2

    .line 40
    :cond_0
    :try_start_2
    check-cast p2, Lorg/json/JSONObject;

    .line 41
    .line 42
    const-string p1, "disks"

    .line 43
    .line 44
    invoke-virtual {p2, p1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/4 p2, 0x0

    .line 49
    invoke-virtual {p1, p2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string p2, "musics"

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->createFromJSONArray(Lorg/json/JSONArray;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 78
    .line 79
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 80
    .line 81
    new-instance v3, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v4, "tag-n debug 12-21 audio name : "

    .line 87
    .line 88
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catch_0
    move-exception p1

    .line 107
    goto :goto_1

    .line 108
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 109
    .line 110
    iput-object p1, p2, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->mList_AudioInfo:Ljava/util/List;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :goto_1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 114
    .line 115
    .line 116
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 117
    .line 118
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    monitor-enter p1

    .line 123
    :try_start_3
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 124
    .line 125
    invoke-static {p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->access$602(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;Z)Z

    .line 126
    .line 127
    .line 128
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 129
    .line 130
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {p2}, Ljava/lang/Object;->notifyAll()V

    .line 135
    .line 136
    .line 137
    monitor-exit p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 138
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 139
    .line 140
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :catchall_1
    move-exception p2

    .line 145
    :try_start_4
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 146
    throw p2
.end method
