.class Lcom/hiby/uatlib/UATlib$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/uatlib/UATlib;->stopStream()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/uatlib/UATlib;


# direct methods
.method public constructor <init>(Lcom/hiby/uatlib/UATlib;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlib$4;->this$0:Lcom/hiby/uatlib/UATlib;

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
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->StreamStarted:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 6
    .line 7
    if-ne v0, v1, :cond_2

    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "stopStream : Request stop stream"

    .line 14
    .line 15
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    const-wide/16 v0, 0x0

    .line 19
    .line 20
    invoke-static {v0, v1}, Lcom/hiby/uatlib/UATlib;->access$702(J)J

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-static {v0}, Lcom/hiby/uatlib/UATlib;->access$802(Z)Z

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$400()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {v1, v2}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_get_independent_data(I)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_0

    .line 40
    .line 41
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Lcom/hiby/uatlib/UATlibJNI;->UATlibIOFlushData(Z)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 49
    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    invoke-static {v1}, Lcom/hiby/uatlib/UATlibJNI;->UATlibIOFlushData(Z)V

    .line 53
    .line 54
    .line 55
    :goto_0
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$400()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-virtual {v1, v2}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_stop_stream(I)I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    sget v2, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_NONE:I

    .line 68
    .line 69
    if-ne v1, v2, :cond_1

    .line 70
    .line 71
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->StreamStop:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 72
    .line 73
    invoke-static {v1}, Lcom/hiby/uatlib/UATlib;->access$302(Lcom/hiby/uatlib/UATlib$UATlibStatus;)Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 74
    .line 75
    .line 76
    new-instance v1, Landroid/os/Bundle;

    .line 77
    .line 78
    const-class v2, Lcom/hiby/uatlib/UATlibDevice;

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-direct {v1, v2}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 85
    .line 86
    .line 87
    sget-object v2, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 88
    .line 89
    iget-object v2, v2, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 90
    .line 91
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$500()Lcom/hiby/uatlib/UATlibDevice;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 96
    .line 97
    .line 98
    sget-object v2, Lcom/hiby/uatlib/UATlib$Keys;->StreamState:Lcom/hiby/uatlib/UATlib$Keys;

    .line 99
    .line 100
    iget-object v2, v2, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->getInstance()Lcom/hiby/uatlib/UATlib;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    sget-object v3, Lcom/hiby/uatlib/UATlib$Events;->StatusChanged:Lcom/hiby/uatlib/UATlib$Events;

    .line 114
    .line 115
    invoke-static {v2, v3, v1, v0}, Lcom/hiby/uatlib/UATlib;->access$600(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_1
    sget v0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_TIMEOUT:I

    .line 120
    .line 121
    :cond_2
    :goto_1
    return-void
.end method
