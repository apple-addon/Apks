.class Lcom/auraudio/music/tools/HibyPayTool$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/HibyPayTool;->queryPurchaseHistoryAsync(Ljava/lang/String;Lcom/android/billingclient/api/D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/HibyPayTool;

.field final synthetic val$listener:Lcom/android/billingclient/api/D;

.field final synthetic val$params:Lcom/android/billingclient/api/I;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HibyPayTool;Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/D;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$12;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/HibyPayTool$12;->val$params:Lcom/android/billingclient/api/I;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/HibyPayTool$12;->val$listener:Lcom/android/billingclient/api/D;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Long;)V
    .locals 2
    .param p1    # Ljava/lang/Long;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$12;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    invoke-static {p1}, Lcom/auraudio/music/tools/HibyPayTool;->access$1300(Lcom/auraudio/music/tools/HibyPayTool;)Lcom/android/billingclient/api/h;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$12;->val$params:Lcom/android/billingclient/api/I;

    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$12;->val$listener:Lcom/android/billingclient/api/D;

    invoke-virtual {p1, v0, v1}, Lcom/android/billingclient/api/h;->m(Lcom/android/billingclient/api/I;Lcom/android/billingclient/api/D;)V

    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool$12;->accept(Ljava/lang/Long;)V

    return-void
.end method
