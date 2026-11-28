.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$11;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$11;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 3

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/16 v0, 0x66

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$11;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$11;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Landroid/os/Handler;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$11;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 19
    .line 20
    iget-wide v1, v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPeriod:J

    .line 21
    .line 22
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
