.class Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$2;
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

.field final synthetic val$value:I


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$2;->this$1:Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler;

    .line 2
    .line 3
    iput p2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$2;->val$value:I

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
    const v1, 0x7fffffff

    .line 6
    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1102(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget v1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$serviceMessageHandler$2;->val$value:I

    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1402(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1502(Lcom/savitech_ic/lhdclib/LHDCLib;I)I

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v0, v0, Lcom/savitech_ic/lhdclib/LHDCLib;->status:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    sget-object v1, Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;->SessionOpened:Lcom/savitech_ic/lhdclib/LHDCLib$LHDCStatus;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-ge v0, v1, :cond_0

    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 62
    .line 63
    const v2, 0x8000

    .line 64
    .line 65
    .line 66
    invoke-direct {v1, v2}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;-><init>(I)V

    .line 67
    .line 68
    .line 69
    invoke-static {v0, v1}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1002(Lcom/savitech_ic/lhdclib/LHDCLib;Lcom/savitech_ic/lhdclib/ByteRingBuffer;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 70
    .line 71
    .line 72
    :cond_1
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 77
    .line 78
    .line 79
    move-result-wide v1

    .line 80
    invoke-static {v0, v1, v2}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$802(Lcom/savitech_ic/lhdclib/LHDCLib;J)J

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1000(Lcom/savitech_ic/lhdclib/LHDCLib;)Lcom/savitech_ic/lhdclib/ByteRingBuffer;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Lcom/savitech_ic/lhdclib/ByteRingBuffer;->clear()V

    .line 92
    .line 93
    .line 94
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->LHDC_ResetLHDCEncAlignmentBuf()V

    .line 95
    .line 96
    .line 97
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->packageUnblockData()[B

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1, v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->writeCmd([B)V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$900(Lcom/savitech_ic/lhdclib/LHDCLib;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    const/4 v1, 0x1

    .line 117
    if-ne v0, v1, :cond_2

    .line 118
    .line 119
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$000()Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 120
    .line 121
    .line 122
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1300()Landroid/os/Handler;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-static {}, Lcom/savitech_ic/lhdclib/LHDCLib;->access$1200()Ljava/lang/Runnable;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 131
    .line 132
    .line 133
    :cond_2
    return-void
.end method
