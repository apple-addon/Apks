.class Lcom/hiby/music/smartlink/service/MediaInfoService$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/service/MediaInfoService;->cookAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$tem:[Lcom/hiby/music/smartlink/source/BriefMetaInfo;


# direct methods
.method public constructor <init>([Lcom/hiby/music/smartlink/source/BriefMetaInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/service/MediaInfoService$3;->val$tem:[Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/hiby/music/smartlink/service/MediaInfoService$3;->val$tem:[Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 8
    .line 9
    const/4 p3, 0x0

    .line 10
    invoke-static {p1}, Lcom/hiby/music/smartlink/service/MediaInfoService;->audioDetail2MetaInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    aput-object p1, p2, p3

    .line 15
    .line 16
    :cond_0
    return-void
.end method
