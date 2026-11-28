.class Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;->onSuccess()V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 4
    .line 5
    iget v2, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;->val$toRecycleviewItemPosition:I

    .line 6
    .line 7
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$3;->val$plugin_name:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v1, v2, v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;ILjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
