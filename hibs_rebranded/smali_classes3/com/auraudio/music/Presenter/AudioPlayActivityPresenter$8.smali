.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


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
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "*** run() gqz"

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/tencent/mm/opensdk/utils/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)LZ6/n;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, LZ6/n;->Q0()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 40
    .line 41
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Landroid/os/Handler;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Landroid/os/Handler;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-wide/16 v1, 0x3e8

    .line 55
    .line 56
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 57
    .line 58
    .line 59
    return-void
.end method
