.class public Lcom/auraudio/music/Activity/AudioPlayActivity$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/CircularSeekBar3$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/AudioPlayActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "m"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/AudioPlayActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$m;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getInstance()Lcom/auraudio/music/helpers/SamplerateDateGetHelper;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper;->getCurrentHelper()Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/helpers/SamplerateDateGetHelper$BaseMmqHelper;->updateMmqInfoOnceTime()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public b(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$m;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->d4(Lcom/auraudio/music/Activity/AudioPlayActivity;)Lt5/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lt5/l;->closeTimingUpdate()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c(Lcom/auraudio/music/ui/widgets/CircularSeekBar3;IZ)V
    .locals 0

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p3, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$m;->b:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 13
    .line 14
    invoke-virtual {p3, p1, p2}, Lcom/auraudio/music/Activity/AudioPlayActivity;->N(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V

    .line 15
    .line 16
    .line 17
    iput p2, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$m;->a:I

    .line 18
    .line 19
    return-void
.end method
