.class Lcom/auraudio/music/Presenter/AudioFragmentPresenter$InitViewBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "InitViewBroadcastReceiver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$InitViewBroadcastReceiver;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "scanfile_broadcast"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 v0, 0x1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$InitViewBroadcastReceiver;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 15
    .line 16
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mAudioFragmentView:Lt5/k$a;

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    invoke-interface {p1, p2}, Lt5/k$a;->e0(Z)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$InitViewBroadcastReceiver;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mAudioFragmentView:Lt5/k$a;

    .line 25
    .line 26
    invoke-interface {p1, v0}, Lt5/k$a;->X0(Z)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v1, "InitView_AudioFragment"

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$InitViewBroadcastReceiver;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 43
    .line 44
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mAudioFragmentView:Lt5/k$a;

    .line 45
    .line 46
    invoke-interface {p1, v0}, Lt5/k$a;->X0(Z)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    const-string p2, "start_lastsong"

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter$InitViewBroadcastReceiver;->this$0:Lcom/auraudio/music/Presenter/AudioFragmentPresenter;

    .line 63
    .line 64
    invoke-static {p1}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/AudioFragmentPresenter;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    :goto_0
    return-void
.end method
