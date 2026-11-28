.class Lcom/hiby/uatlib/UATlib$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlib;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->SessionOpened:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/hiby/uatlib/UATlib$UATlibStatus;->StreamStop:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "Session not opened!!!!!"

    .line 22
    .line 23
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :cond_0
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$200()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "startStream : Request start stream"

    .line 33
    .line 34
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/hiby/uatlib/UATlibJNI;->getInstance()Lcom/hiby/uatlib/UATlibJNI;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$400()I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1600()Lcom/hiby/uatlib/UATlibConf;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget v2, v2, Lcom/hiby/uatlib/UATlibConf;->SampleRate:I

    .line 50
    .line 51
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1600()Lcom/hiby/uatlib/UATlibConf;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    iget v3, v3, Lcom/hiby/uatlib/UATlibConf;->Channels:I

    .line 56
    .line 57
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1600()Lcom/hiby/uatlib/UATlibConf;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    iget v4, v4, Lcom/hiby/uatlib/UATlibConf;->BitsPerSample:I

    .line 62
    .line 63
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/hiby/uatlib/UATlibJNI;->native_uatlib_start_stream(IIII)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    sget v1, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_NONE:I

    .line 68
    .line 69
    if-ne v0, v1, :cond_1

    .line 70
    .line 71
    sget-object v0, Lcom/hiby/uatlib/UATlib$UATlibStatus;->StreamStarted:Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/hiby/uatlib/UATlib;->access$302(Lcom/hiby/uatlib/UATlib$UATlibStatus;)Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 74
    .line 75
    .line 76
    new-instance v0, Landroid/os/Bundle;

    .line 77
    .line 78
    const-class v1, Lcom/hiby/uatlib/UATlibDevice;

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Ljava/lang/ClassLoader;)V

    .line 85
    .line 86
    .line 87
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->BTDevice:Lcom/hiby/uatlib/UATlib$Keys;

    .line 88
    .line 89
    iget-object v1, v1, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 90
    .line 91
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$500()Lcom/hiby/uatlib/UATlibDevice;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 96
    .line 97
    .line 98
    sget-object v1, Lcom/hiby/uatlib/UATlib$Keys;->StreamState:Lcom/hiby/uatlib/UATlib$Keys;

    .line 99
    .line 100
    iget-object v1, v1, Lcom/hiby/uatlib/UATlib$Keys;->name:Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$300()Lcom/hiby/uatlib/UATlib$UATlibStatus;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 107
    .line 108
    .line 109
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->getInstance()Lcom/hiby/uatlib/UATlib;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    sget-object v2, Lcom/hiby/uatlib/UATlib$Events;->StatusChanged:Lcom/hiby/uatlib/UATlib$Events;

    .line 114
    .line 115
    const/4 v3, 0x0

    .line 116
    invoke-static {v1, v2, v0, v3}, Lcom/hiby/uatlib/UATlib;->access$600(Lcom/hiby/uatlib/UATlib;Lcom/hiby/uatlib/UATlib$Events;Landroid/os/Bundle;Z)V

    .line 117
    .line 118
    .line 119
    new-instance v0, Lcom/hiby/uatlib/CircularByteBuffer;

    .line 120
    .line 121
    const/high16 v1, 0x20000

    .line 122
    .line 123
    invoke-direct {v0, v1}, Lcom/hiby/uatlib/CircularByteBuffer;-><init>(I)V

    .line 124
    .line 125
    .line 126
    invoke-static {v0}, Lcom/hiby/uatlib/UATlib;->access$1102(Lcom/hiby/uatlib/CircularByteBuffer;)Lcom/hiby/uatlib/CircularByteBuffer;

    .line 127
    .line 128
    .line 129
    const/4 v0, 0x1

    .line 130
    invoke-static {v0}, Lcom/hiby/uatlib/UATlib;->access$802(Z)Z

    .line 131
    .line 132
    .line 133
    const-wide/16 v0, 0x1

    .line 134
    .line 135
    invoke-static {v0, v1}, Lcom/hiby/uatlib/UATlib;->access$702(J)J

    .line 136
    .line 137
    .line 138
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1500()Landroid/os/Handler;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {}, Lcom/hiby/uatlib/UATlib;->access$1400()Ljava/lang/Runnable;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 147
    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_1
    sget v0, Lcom/hiby/uatlib/UATlibJNI;->UATLIB_ERR_TIMEOUT:I

    .line 151
    .line 152
    :goto_0
    return-void
.end method
