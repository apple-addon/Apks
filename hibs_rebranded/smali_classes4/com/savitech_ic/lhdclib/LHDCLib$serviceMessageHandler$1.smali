.class Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;->handleMessage(Landroid/os/Message;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;

.field final synthetic val$size:I


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$1;->this$1:Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;

    .line 2
    .line 3
    iput p2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$1;->val$size:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$1;->val$size:I

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1402(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$900(Lcom/savitech_ic/lhdclib/LHDCLib;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1300()Landroid/os/Handler;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1200()Ljava/lang/Runnable;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method
