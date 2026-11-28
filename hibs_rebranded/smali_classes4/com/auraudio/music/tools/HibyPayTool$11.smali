.class Lcom/auraudio/music/tools/HibyPayTool$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/HibyPayTool;->querySkuDetailsAsync(Ljava/lang/String;Lcom/android/billingclient/api/B;)V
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

.field final synthetic val$itemType:Ljava/lang/String;

.field final synthetic val$listener:Lcom/android/billingclient/api/B;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/HibyPayTool;Ljava/lang/String;Lcom/android/billingclient/api/B;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$11;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/HibyPayTool$11;->val$itemType:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/HibyPayTool$11;->val$listener:Lcom/android/billingclient/api/B;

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
    iget-object p1, p0, Lcom/auraudio/music/tools/HibyPayTool$11;->this$0:Lcom/auraudio/music/tools/HibyPayTool;

    iget-object v0, p0, Lcom/auraudio/music/tools/HibyPayTool$11;->val$itemType:Ljava/lang/String;

    iget-object v1, p0, Lcom/auraudio/music/tools/HibyPayTool$11;->val$listener:Lcom/android/billingclient/api/B;

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/tools/HibyPayTool;->access$1200(Lcom/auraudio/music/tools/HibyPayTool;Ljava/lang/String;Lcom/android/billingclient/api/B;)V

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/HibyPayTool$11;->accept(Ljava/lang/Long;)V

    return-void
.end method
