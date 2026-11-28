.class Lcom/auraudio/music/tools/StatisticTool$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/StatisticTool;->addDeviceInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/StatisticTool;

.field final synthetic val$today:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/StatisticTool;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/StatisticTool$1;->this$0:Lcom/auraudio/music/tools/StatisticTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/StatisticTool$1;->val$today:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Boolean;)V
    .locals 3

    .line 2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool$1;->val$today:Ljava/lang/String;

    iget-object v1, p0, Lcom/auraudio/music/tools/StatisticTool$1;->this$0:Lcom/auraudio/music/tools/StatisticTool;

    invoke-static {v1}, Lcom/auraudio/music/tools/StatisticTool;->access$000(Lcom/auraudio/music/tools/StatisticTool;)Landroid/content/Context;

    move-result-object v1

    const-string v2, "start_date"

    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/StatisticTool$1;->onSuccess(Ljava/lang/Boolean;)V

    return-void
.end method
