.class Lcom/savitech_ic/lhdclib/LHDCLib$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;->setVolume(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

.field final synthetic val$volume:I


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$10;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    iput p2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$10;->val$volume:I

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
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->SessionOpened:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-ge v0, v1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "self.status.ordinal():"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object v2, v2, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1600()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "setVoluem:writeCmd"

    .line 59
    .line 60
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$10;->val$volume:I

    .line 64
    .line 65
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->packageSetVolume(I)[B

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->writeCmd([B)V

    .line 74
    .line 75
    .line 76
    return-void
.end method
