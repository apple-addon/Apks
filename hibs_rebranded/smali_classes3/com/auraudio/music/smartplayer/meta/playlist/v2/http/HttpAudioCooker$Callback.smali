.class Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Callback"
.end annotation


# instance fields
.field mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onComplete(Ljava/lang/String;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    if-eqz p2, :cond_5

    .line 3
    .line 4
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    if-ne v0, v1, :cond_2

    .line 21
    .line 22
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :cond_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_4

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/hiby/music/sdk/MediaInfo;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->index()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget v3, v0, Lcom/hiby/music/sdk/MediaInfo;->index:I

    .line 45
    .line 46
    if-ne v1, v3, :cond_1

    .line 47
    .line 48
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 60
    .line 61
    if-ne p1, v0, :cond_3

    .line 62
    .line 63
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Lcom/hiby/music/sdk/MediaInfo;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 74
    .line 75
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->startLocation()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    iput p2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 80
    .line 81
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 82
    .line 83
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    iput-object p2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 88
    .line 89
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;->length()I

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    iput p2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->length:I

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/hiby/music/sdk/MediaInfo;

    .line 103
    .line 104
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    :cond_4
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 109
    .line 110
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 111
    .line 112
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpCookedAudioInfo;

    .line 113
    .line 114
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker;

    .line 115
    .line 116
    invoke-direct {v1, v0, p1, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p2, v2, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_5
    :goto_1
    const-string p2, "###err code->-1###"

    .line 124
    .line 125
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 129
    .line 130
    const/4 v0, -0x1

    .line 131
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 132
    .line 133
    invoke-interface {p2, v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 134
    .line 135
    .line 136
    return-void
.end method

.method public onErr(Ljava/lang/String;I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###err uri->"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, ",errCode->"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    const/4 v1, -0x1

    .line 35
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
