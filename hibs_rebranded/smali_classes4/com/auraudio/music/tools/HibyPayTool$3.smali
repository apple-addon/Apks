.class Lcom/auraudio/music/tools/HibyPayTool$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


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
        "Lja/E<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/HibyPayTool;

.field final synthetic val$activity:Landroid/app/Activity;

.field final synthetic val$billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HibyPayTool;Landroid/app/Activity;Lcom/auraudio/music/online/sony/BillInfoV3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$3;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/HibyPayTool$3;->val$activity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/HibyPayTool$3;->val$billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/alipay/sdk/app/PayTask;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$3;->val$activity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/alipay/sdk/app/PayTask;-><init>(Landroid/app/Activity;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$3;->val$billInfoV3:Lcom/auraudio/music/online/sony/BillInfoV3;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/BillInfoV3;->getOrderInfo()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    new-instance v2, Ljava/lang/Exception;

    .line 21
    .line 22
    const-string v3, "orderInfo is null"

    .line 23
    .line 24
    invoke-direct {v2, v3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, v2}, Lja/k;->onError(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    const/4 v2, 0x1

    .line 31
    invoke-virtual {v0, v1, v2}, Lcom/alipay/sdk/app/PayTask;->payV2(Ljava/lang/String;Z)Ljava/util/Map;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-interface {p1, v0}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
