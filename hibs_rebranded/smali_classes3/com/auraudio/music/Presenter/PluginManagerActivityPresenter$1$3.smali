.class Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->onFailedOnline(Lcom/auraudio/music/helpers/PluginDownloadHelper$DspOnlineDataGetLisenter$ERROR_OLINE;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$3;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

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
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$3;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LE5/f;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/Display;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$3;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 24
    .line 25
    iget-object v2, v2, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 26
    .line 27
    invoke-static {v2}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v2}, Lt5/N$a;->o1()Lm4/b;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-object v3, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$3;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 36
    .line 37
    iget-object v3, v3, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 38
    .line 39
    invoke-static {v3}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-interface {v3}, Lt5/N$a;->f2()Lm4/d;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const/4 v4, 0x0

    .line 48
    invoke-direct {v1, v4, v0, v2, v3}, LE5/f;-><init>(Ljava/util/List;ILm4/b;Lm4/d;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$3;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 52
    .line 53
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 54
    .line 55
    invoke-virtual {v1, v0}, LE5/f;->D(LE5/f$g;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$3;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 59
    .line 60
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 61
    .line 62
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {v0, v1}, Lt5/N$a;->z1(LE5/f;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method
