.class Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->startSendMuteData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$mData:[B


# direct methods
.method public constructor <init>([B)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils$1;->val$mData:[B

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->access$000()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->access$000()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onNext(Ljava/lang/Long;)V
    .locals 3

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->access$200()Landroid/media/AudioTrack;

    move-result-object p1

    if-nez p1, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->access$000()V

    return-void

    .line 4
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->access$200()Landroid/media/AudioTrack;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils$1;->val$mData:[B

    array-length v1, v0

    const/4 v2, 0x0

    invoke-virtual {p1, v0, v2, v1}, Landroid/media/AudioTrack;->write([BII)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 5
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils$1;->onNext(Ljava/lang/Long;)V

    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->access$000()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/AudioTrackUtils;->access$102(Loa/c;)Loa/c;

    .line 5
    .line 6
    .line 7
    return-void
.end method
