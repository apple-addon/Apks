.class Lcom/savitech_ic/lhdclib/LHDCLib$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;->postEventOnBackgroundThread(Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

.field final synthetic val$cd:Ljava/util/concurrent/CountDownLatch;

.field final synthetic val$data:Landroid/os/Bundle;

.field final synthetic val$nowwhat:Lcom/savitech_ic/lhdclib/LHDCLib$Events;


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$9;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$9;->val$nowwhat:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/savitech_ic/lhdclib/LHDCLib$9;->val$data:Landroid/os/Bundle;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/savitech_ic/lhdclib/LHDCLib$9;->val$cd:Ljava/util/concurrent/CountDownLatch;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$9;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->eventNotifies:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibEventNotify;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$9;->val$nowwhat:Lcom/savitech_ic/lhdclib/LHDCLib$Events;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/savitech_ic/lhdclib/LHDCLib$9;->val$data:Landroid/os/Bundle;

    .line 24
    .line 25
    invoke-interface {v1, v2, v3}, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCLibEventNotify;->StreamEventNotify(Lcom/savitech_ic/lhdclib/LHDCLib$Events;Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$9;->val$cd:Ljava/util/concurrent/CountDownLatch;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
