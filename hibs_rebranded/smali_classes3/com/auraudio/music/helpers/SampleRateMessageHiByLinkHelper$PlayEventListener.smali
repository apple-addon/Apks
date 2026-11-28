.class Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;
.super LH4/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayEventListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 2
    .line 3
    invoke-direct {p0}, LH4/v;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->updateMmqInfoOnceTime()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$000(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->updateMmqInfoOnceTime()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->updateMmqInfoOnceTime()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$100(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->updateMmqInfoOnceTime()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$000(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->updateMmqInfoOnceTime()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper$PlayEventListener;->this$0:Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;->access$100(Lcom/auraudio/music/helpers/SampleRateMessageHiByLinkHelper;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
