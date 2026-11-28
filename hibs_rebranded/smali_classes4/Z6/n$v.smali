.class public LZ6/n$v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/n;->Z0(Landroid/hardware/usb/UsbDevice;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/hardware/usb/UsbDevice;

.field public final synthetic c:LZ6/n;


# direct methods
.method public constructor <init>(LZ6/n;ILandroid/hardware/usb/UsbDevice;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/n$v;->c:LZ6/n;

    .line 2
    .line 3
    iput p2, p0, LZ6/n$v;->a:I

    .line 4
    .line 5
    iput-object p3, p0, LZ6/n$v;->b:Landroid/hardware/usb/UsbDevice;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, LZ6/n$v;->c:LZ6/n;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, LZ6/n$v;->a:I

    .line 5
    .line 6
    iget-object v2, p0, LZ6/n$v;->c:LZ6/n;

    .line 7
    .line 8
    invoke-static {v2}, LZ6/n;->h(LZ6/n;)I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :cond_0
    const-string v1, "UsbHidDeviceManager"

    .line 20
    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v3, "openUsbHidDevice: "

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v3, p0, LZ6/n$v;->b:Landroid/hardware/usb/UsbDevice;

    .line 32
    .line 33
    invoke-virtual {v3}, Landroid/hardware/usb/UsbDevice;->getDeviceName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    :try_start_1
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 48
    .line 49
    invoke-static {v1}, LZ6/n;->i(LZ6/n;)Landroid/hardware/usb/UsbManager;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, p0, LZ6/n$v;->b:Landroid/hardware/usb/UsbDevice;

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_1

    .line 60
    .line 61
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 62
    .line 63
    invoke-static {v1}, LZ6/n;->v(LZ6/n;)Landroid/os/Handler;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const-wide/16 v2, 0x3e8

    .line 68
    .line 69
    invoke-virtual {v1, p0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    .line 71
    .line 72
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 73
    return-void

    .line 74
    :catch_0
    move-exception v1

    .line 75
    goto :goto_0

    .line 76
    :cond_1
    :try_start_3
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 77
    .line 78
    invoke-static {v1}, LZ6/n;->F(LZ6/n;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 85
    .line 86
    invoke-static {v1}, LZ6/n;->Q(LZ6/n;)Landroid/hardware/usb/UsbInterface;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-eqz v1, :cond_2

    .line 91
    .line 92
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 93
    .line 94
    invoke-static {v1}, LZ6/n;->F(LZ6/n;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    iget-object v2, p0, LZ6/n$v;->c:LZ6/n;

    .line 99
    .line 100
    invoke-static {v2}, LZ6/n;->Q(LZ6/n;)Landroid/hardware/usb/UsbInterface;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v1, v2}, Landroid/hardware/usb/UsbDeviceConnection;->releaseInterface(Landroid/hardware/usb/UsbInterface;)Z

    .line 105
    .line 106
    .line 107
    :cond_2
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 108
    .line 109
    invoke-static {v1}, LZ6/n;->F(LZ6/n;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    .line 114
    .line 115
    .line 116
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 117
    .line 118
    const/4 v2, 0x0

    .line 119
    invoke-static {v1, v2}, LZ6/n;->H(LZ6/n;Landroid/hardware/usb/UsbDeviceConnection;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 120
    .line 121
    .line 122
    :cond_3
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 123
    .line 124
    invoke-static {v1}, LZ6/n;->i(LZ6/n;)Landroid/hardware/usb/UsbManager;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    iget-object v3, p0, LZ6/n$v;->b:Landroid/hardware/usb/UsbDevice;

    .line 129
    .line 130
    invoke-virtual {v2, v3}, Landroid/hardware/usb/UsbManager;->openDevice(Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-static {v1, v2}, LZ6/n;->H(LZ6/n;Landroid/hardware/usb/UsbDeviceConnection;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 135
    .line 136
    .line 137
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 138
    .line 139
    invoke-static {v1}, LZ6/n;->F(LZ6/n;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    if-nez v1, :cond_4

    .line 144
    .line 145
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 146
    .line 147
    iget v2, p0, LZ6/n$v;->a:I

    .line 148
    .line 149
    invoke-static {v1, v2}, LZ6/n;->S(LZ6/n;I)V
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 150
    .line 151
    .line 152
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 153
    return-void

    .line 154
    :cond_4
    :try_start_5
    iget-object v1, p0, LZ6/n$v;->c:LZ6/n;

    .line 155
    .line 156
    sget-object v2, LZ6/e$d;->h:LZ6/e$d;

    .line 157
    .line 158
    iget v3, p0, LZ6/n$v;->a:I

    .line 159
    .line 160
    invoke-static {v1, v2, v3}, LZ6/n;->T(LZ6/n;LZ6/e$d;I)V
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 161
    .line 162
    .line 163
    goto :goto_1

    .line 164
    :goto_0
    :try_start_6
    iget-object v2, p0, LZ6/n$v;->c:LZ6/n;

    .line 165
    .line 166
    const/4 v3, 0x0

    .line 167
    invoke-static {v2, v3}, LZ6/n;->V(LZ6/n;Z)Z

    .line 168
    .line 169
    .line 170
    iget-object v2, p0, LZ6/n$v;->c:LZ6/n;

    .line 171
    .line 172
    iget v3, p0, LZ6/n$v;->a:I

    .line 173
    .line 174
    invoke-static {v2, v3}, LZ6/n;->S(LZ6/n;I)V

    .line 175
    .line 176
    .line 177
    const-string v2, "UsbHidDeviceManager"

    .line 178
    .line 179
    const-string v3, "openUsbHidDevice failed"

    .line 180
    .line 181
    invoke-static {v2, v3, v1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 182
    .line 183
    .line 184
    :goto_1
    monitor-exit v0

    .line 185
    return-void

    .line 186
    :goto_2
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 187
    throw v1
.end method
