.class Lcom/auraudio/music/tools/HibyPayTool$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/HibyPayTool;->payFromAlipay(Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/HibyPayTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HibyPayTool;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$1;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Map;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool$1;->accept(Ljava/util/Map;)V

    return-void
.end method

.method public accept(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/auraudio/music/tools/AliPayResult;

    invoke-direct {v0, p1}, Lcom/auraudio/music/tools/AliPayResult;-><init>(Ljava/util/Map;)V

    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AliPayResult;->getResultStatus()Ljava/lang/String;

    move-result-object p1

    .line 4
    const-string v0, "9000"

    invoke-static {p1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 5
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/smartplayer/event/PayResultEvent;

    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$1;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    invoke-static {v1}, Lcom/auraudio/music/tools/HibyPayTool;->access$000(Lcom/auraudio/music/tools/HibyPayTool;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/event/PayResultEvent;-><init>(Ljava/lang/String;Z)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
