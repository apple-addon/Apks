.class Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONObjectDataListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;->getMusicUrl(Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

.field final synthetic val$listener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;

.field final synthetic val$musicInfo:Lcom/auraudio/music/online/df/MusicInfo;

.field final synthetic val$url:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;Lcom/auraudio/music/online/df/MusicInfo;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$musicInfo:Lcom/auraudio/music/online/df/MusicInfo;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$listener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$url:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$listener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;->onFail(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Lorg/json/JSONObject;)V
    .locals 5

    .line 1
    :try_start_0
    const-string v0, "resultcode"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x5

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    const/16 v0, 0x1e

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$listener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$url:Ljava/lang/String;

    .line 19
    .line 20
    invoke-interface {p1, v0, v1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;->onSuccess(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    goto :goto_3

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :goto_0
    new-instance p1, Ljava/util/ArrayList;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$musicInfo:Lcom/auraudio/music/online/df/MusicInfo;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/MusicInfo;->audioFileList()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-ge v0, v2, :cond_3

    .line 43
    .line 44
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lcom/auraudio/music/online/df/AudioList;

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/auraudio/music/online/df/AudioList;->bitDepth()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    const/16 v4, 0x18

    .line 55
    .line 56
    if-ne v3, v4, :cond_2

    .line 57
    .line 58
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$listener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/auraudio/music/online/df/AudioList;->musicUrl()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const/4 v1, 0x1

    .line 65
    invoke-interface {p1, v0, v1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;->onSuccess(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$listener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;

    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFangAudioInfoCooker$6;->val$url:Ljava/lang/String;

    .line 75
    .line 76
    invoke-interface {p1, v0, v1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestUrlListener;->onSuccess(Ljava/lang/String;Z)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    .line 78
    .line 79
    goto :goto_3

    .line 80
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    :goto_3
    return-void
.end method
