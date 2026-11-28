.class Lcom/savitech_ic/lhdclib/LHDCLib$16$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/savitech_ic/lhdclib/LHDCLib$16;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/savitech_ic/lhdclib/LHDCLib$16;


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib$16;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;->this$1:Lcom/savitech_ic/lhdclib/LHDCLib$16;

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
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;->this$1:Lcom/savitech_ic/lhdclib/LHDCLib$16;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->val$firmwarebin:[B

    .line 4
    .line 5
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->dldr_init([B)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;->this$1:Lcom/savitech_ic/lhdclib/LHDCLib$16;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2502(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;->this$1:Lcom/savitech_ic/lhdclib/LHDCLib$16;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 23
    .line 24
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->dldr_remaining_jobs()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2402(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "total jobs: "

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$16$1;->this$1:Lcom/savitech_ic/lhdclib/LHDCLib$16;

    .line 46
    .line 47
    iget-object v2, v2, Lcom/savitech_ic/lhdclib/LHDCLib$16;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 48
    .line 49
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2400(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1900()Landroid/os/Handler;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->upgradeFirmwareTimerRunnable:Ljava/lang/Runnable;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 73
    .line 74
    .line 75
    return-void
.end method
