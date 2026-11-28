.class Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/GetMetaInfoHandle$GetMetaInfoCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Callback"
.end annotation


# instance fields
.field mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

.field mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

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
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->index()I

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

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
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 74
    .line 75
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->startLocation()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    iput p2, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->startLocation:I

    .line 80
    .line 81
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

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
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->length()I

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
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 109
    .line 110
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 111
    .line 112
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;

    .line 113
    .line 114
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker;

    .line 115
    .line 116
    invoke-direct {v1, v0, p1, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker;)V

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
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 124
    .line 125
    const/4 v0, -0x1

    .line 126
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 127
    .line 128
    invoke-interface {p2, v0, v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public onErr(Ljava/lang/String;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mCb:Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioCooker$Callback;->mInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, -0x1

    .line 7
    invoke-interface {p1, v1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;->onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
