.class Lcom/savitech_ic/lhdclib/LHDCLib$17;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;->upgradeFirmware([B)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

.field final synthetic val$firmwarebin:[B


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib;[B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$17;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$17;->val$firmwarebin:[B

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$17;->val$firmwarebin:[B

    .line 2
    .line 3
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->dldr_init([B)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$17;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 11
    .line 12
    const/4 v1, -0x1

    .line 13
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2502(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$17;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 17
    .line 18
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->dldr_remaining_jobs()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2402(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "total jobs: "

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget-object v2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$17;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 40
    .line 41
    invoke-static {v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$2400(Lcom/savitech_ic/lhdclib/LHDCLib;)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1900()Landroid/os/Handler;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib;->upgradeFirmwareTimerRunnable:Ljava/lang/Runnable;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 65
    .line 66
    .line 67
    return-void
.end method
