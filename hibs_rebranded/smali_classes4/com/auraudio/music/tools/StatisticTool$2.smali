.class Lcom/auraudio/music/tools/StatisticTool$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/StatisticTool;->uploadRecordTime()V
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

.field final synthetic val$remainArray:Lorg/json/JSONArray;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/StatisticTool;Lorg/json/JSONArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/StatisticTool$2;->this$0:Lcom/auraudio/music/tools/StatisticTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/StatisticTool$2;->val$remainArray:Lorg/json/JSONArray;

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
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->access$400()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/tools/StatisticTool$2;->this$0:Lcom/auraudio/music/tools/StatisticTool;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/StatisticTool;->access$302(Lcom/auraudio/music/tools/StatisticTool;Z)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onSuccess(Ljava/lang/Boolean;)V
    .locals 1

    .line 2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/StatisticTool$2;->this$0:Lcom/auraudio/music/tools/StatisticTool;

    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool$2;->val$remainArray:Lorg/json/JSONArray;

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/StatisticTool;->access$102(Lcom/auraudio/music/tools/StatisticTool;Lorg/json/JSONArray;)Lorg/json/JSONArray;

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/tools/StatisticTool$2;->this$0:Lcom/auraudio/music/tools/StatisticTool;

    iget-object v0, p0, Lcom/auraudio/music/tools/StatisticTool$2;->val$remainArray:Lorg/json/JSONArray;

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/StatisticTool;->access$200(Lcom/auraudio/music/tools/StatisticTool;Lorg/json/JSONArray;)V

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/StatisticTool$2;->this$0:Lcom/auraudio/music/tools/StatisticTool;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/StatisticTool;->access$302(Lcom/auraudio/music/tools/StatisticTool;Z)Z

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/StatisticTool$2;->onSuccess(Ljava/lang/Boolean;)V

    return-void
.end method
