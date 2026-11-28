.class Lcom/auraudio/music/tools/HibyPayTool$6$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/HibyPayTool$6;->onSuccess(Lcom/auraudio/music/online/sony/BillInfoV3;)V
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
.field final synthetic this$1:Lcom/auraudio/music/tools/HibyPayTool$6;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HibyPayTool$6;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$6$1;->this$1:Lcom/auraudio/music/tools/HibyPayTool$6;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$6$1;->this$1:Lcom/auraudio/music/tools/HibyPayTool$6;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/tools/HibyPayTool$6;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/tools/HibyPayTool;->access$400(Lcom/auraudio/music/tools/HibyPayTool;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$6$1;->this$1:Lcom/auraudio/music/tools/HibyPayTool$6;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/auraudio/music/tools/HibyPayTool$6;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/tools/HibyPayTool$6;->val$activity:Landroid/app/Activity;

    .line 13
    .line 14
    const-string v1, "\u5151\u6362\u5931\u8d25!"

    .line 15
    .line 16
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/tools/HibyPayTool;->access$600(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onSuccess(Ljava/lang/Boolean;)V
    .locals 2

    .line 2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$6$1;->this$1:Lcom/auraudio/music/tools/HibyPayTool$6;

    iget-object v0, p1, Lcom/auraudio/music/tools/HibyPayTool$6;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    iget-object p1, p1, Lcom/auraudio/music/tools/HibyPayTool$6;->val$activity:Landroid/app/Activity;

    const-string v1, "\u5151\u6362\u6210\u529f!"

    invoke-static {v0, p1, v1}, Lcom/auraudio/music/tools/HibyPayTool;->access$600(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Ljava/lang/String;)V

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$6$1;->this$1:Lcom/auraudio/music/tools/HibyPayTool$6;

    iget-object p1, p1, Lcom/auraudio/music/tools/HibyPayTool$6;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    invoke-static {p1}, Lcom/auraudio/music/tools/HibyPayTool;->access$400(Lcom/auraudio/music/tools/HibyPayTool;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool$6$1;->onSuccess(Ljava/lang/Boolean;)V

    return-void
.end method
