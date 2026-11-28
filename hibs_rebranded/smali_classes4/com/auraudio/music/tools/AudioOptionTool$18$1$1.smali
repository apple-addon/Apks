.class Lcom/auraudio/music/tools/AudioOptionTool$18$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/meta/MetaGetter$IMetaGetCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool$18$1;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/tools/AudioOptionTool$18$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool$18$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$18$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool$18$1$1;->lambda$onSuccess$0(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V

    return-void
.end method

.method private static synthetic lambda$onSuccess$0(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1200()LP6/A;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0, p1, p2}, Lcom/auraudio/music/tools/AudioOptionTool;->access$1300(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailed(Ljava/lang/Throwable;Lcom/hiby/music/sdk/meta/MetaGetter$MetaGetTask;)V
    .locals 0

    return-void
.end method

.method public onSuccess(Lcom/hiby/music/sdk/MediaInfo;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$18$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->val$result:Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->path:Ljava/lang/String;

    .line 12
    .line 13
    iget-wide v1, p1, Lcom/hiby/music/sdk/MediaInfo;->size:J

    .line 14
    .line 15
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->size:J

    .line 16
    .line 17
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->style:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->style:Ljava/lang/String;

    .line 20
    .line 21
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->startLocationMilli:I

    .line 22
    .line 23
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->startLocation:I

    .line 24
    .line 25
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->isMmqEncoding:I

    .line 26
    .line 27
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->isMmqEncoding:I

    .line 28
    .line 29
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->year:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->year:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->album:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->album:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->albumArtist:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->albumArtist:Ljava/lang/String;

    .line 40
    .line 41
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->audiotype:I

    .line 42
    .line 43
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->audiotype:I

    .line 44
    .line 45
    iget-wide v1, p1, Lcom/hiby/music/sdk/MediaInfo;->bitRate:J

    .line 46
    .line 47
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->bitRate:J

    .line 48
    .line 49
    iget-object v1, p1, Lcom/hiby/music/sdk/MediaInfo;->artist:Ljava/lang/String;

    .line 50
    .line 51
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->artist:Ljava/lang/String;

    .line 52
    .line 53
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->channel:I

    .line 54
    .line 55
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->channel:I

    .line 56
    .line 57
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->diskNo:I

    .line 58
    .line 59
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->diskno:I

    .line 60
    .line 61
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->length:I

    .line 62
    .line 63
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->length:I

    .line 64
    .line 65
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->quality:I

    .line 66
    .line 67
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->quality:I

    .line 68
    .line 69
    iget v1, p1, Lcom/hiby/music/sdk/MediaInfo;->saFormat:I

    .line 70
    .line 71
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->saformat:I

    .line 72
    .line 73
    iget-wide v1, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleRate:J

    .line 74
    .line 75
    iput-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleRate:J

    .line 76
    .line 77
    iget p1, p1, Lcom/hiby/music/sdk/MediaInfo;->sampleSize:I

    .line 78
    .line 79
    iput p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->sampleSize:I

    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$18$1;

    .line 82
    .line 83
    iget-object p1, p1, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 84
    .line 85
    iget-object p1, p1, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->playCount()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    iput p1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;->playCount:I

    .line 92
    .line 93
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->access$300()Landroid/os/Handler;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    iget-object v1, p0, Lcom/auraudio/music/tools/AudioOptionTool$18$1$1;->this$1:Lcom/auraudio/music/tools/AudioOptionTool$18$1;

    .line 98
    .line 99
    iget-object v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$18$1;->this$0:Lcom/auraudio/music/tools/AudioOptionTool$18;

    .line 100
    .line 101
    iget-object v2, v1, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$mContext:Landroid/content/Context;

    .line 102
    .line 103
    iget v1, v1, Lcom/auraudio/music/tools/AudioOptionTool$18;->val$queryPlayCountByDisplayName:I

    .line 104
    .line 105
    new-instance v3, Lcom/auraudio/music/tools/f0;

    .line 106
    .line 107
    invoke-direct {v3, v2, v0, v1}, Lcom/auraudio/music/tools/f0;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 111
    .line 112
    .line 113
    return-void
.end method
