.class Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;->onFailed()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;

    .line 14
    .line 15
    iget-object v1, v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 16
    .line 17
    invoke-static {v1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Landroid/app/Activity;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const v2, 0x7f130210

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;

    .line 36
    .line 37
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)LE5/c;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;

    .line 44
    .line 45
    iget v1, v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;->val$toRecycleviewItemPosition:I

    .line 46
    .line 47
    invoke-virtual {v0, v1}, LE5/c;->A(I)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
