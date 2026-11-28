.class public final Lׅ/k52;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Landroid/os/Handler;

.field public final B:Lcom/maxmpz/audioplayer/processing/Pipeline2;

.field public X:Landroid/hardware/usb/UsbDeviceConnection;

.field public x:Landroid/hardware/usb/UsbDevice;

.field public final y:Lׅ/sx1;

.field public final А:I

.field public final В:Landroid/content/Context;

.field public final Х:Ljava/lang/Object;

.field public final х:Lׅ/mm;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/processing/Pipeline2;I)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/k52;->В:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/k52;->B:Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 7
    .line 8
    iput p3, p0, Lׅ/k52;->А:I

    .line 9
    .line 10
    new-instance p3, Landroid/os/Handler;

    .line 11
    .line 12
    iget-object v0, p2, Lcom/maxmpz/audioplayer/processing/Pipeline2;->A:Lׅ/g7;

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/g7;->A:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->O:Lׅ/h11;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-direct {p3, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 25
    .line 26
    .line 27
    iput-object p3, p0, Lׅ/k52;->A:Landroid/os/Handler;

    .line 28
    .line 29
    new-instance v0, Lׅ/mm;

    .line 30
    .line 31
    invoke-direct {v0, p1, p3, p2}, Lׅ/mm;-><init>(Landroid/content/Context;Landroid/os/Handler;Lcom/maxmpz/audioplayer/processing/Pipeline2;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, Lׅ/k52;->х:Lׅ/mm;

    .line 35
    .line 36
    new-instance p2, Ljava/lang/Object;

    .line 37
    .line 38
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Lׅ/k52;->Х:Ljava/lang/Object;

    .line 42
    .line 43
    new-instance p2, Lׅ/sx1;

    .line 44
    .line 45
    new-instance v0, Lׅ/e11;

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-direct {v0, v1, p0}, Lׅ/e11;-><init>(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p2, p1, p3, v0}, Lׅ/sx1;-><init>(Landroid/content/Context;Landroid/os/Handler;Lׅ/e11;)V

    .line 52
    .line 53
    .line 54
    iget-object p3, p2, Lׅ/sx1;->K:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p3, Lׅ/j52;

    .line 57
    .line 58
    iget-object v0, p2, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Landroid/content/Context;

    .line 61
    .line 62
    iput-object p2, p0, Lׅ/k52;->y:Lׅ/sx1;

    .line 63
    .line 64
    iget-object v1, p2, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v1, Landroid/hardware/usb/UsbManager;

    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-eqz v3, :cond_4

    .line 85
    .line 86
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    check-cast v3, Landroid/hardware/usb/UsbDevice;

    .line 91
    .line 92
    invoke-virtual {v3}, Landroid/hardware/usb/UsbDevice;->getInterfaceCount()I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    const/4 v5, 0x0

    .line 97
    const/4 v6, 0x0

    .line 98
    :goto_0
    if-ge v6, v4, :cond_0

    .line 99
    .line 100
    invoke-virtual {v3, v6}, Landroid/hardware/usb/UsbDevice;->getInterface(I)Landroid/hardware/usb/UsbInterface;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-virtual {v7}, Landroid/hardware/usb/UsbInterface;->getInterfaceClass()I

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    const/4 v8, 0x1

    .line 109
    if-ne v7, v8, :cond_3

    .line 110
    .line 111
    invoke-virtual {v1, v3}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_2

    .line 116
    .line 117
    iget-boolean v2, p2, Lׅ/sx1;->B:Z

    .line 118
    .line 119
    if-eqz v2, :cond_1

    .line 120
    .line 121
    iput-boolean v5, p2, Lׅ/sx1;->B:Z

    .line 122
    .line 123
    :try_start_0
    invoke-virtual {v0, p3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    .line 125
    .line 126
    :catchall_0
    :cond_1
    new-instance v2, Landroid/content/IntentFilter;

    .line 127
    .line 128
    const-string v4, "com.maxmpz.audioplayer.USB_PERMISSION"

    .line 129
    .line 130
    invoke-direct {v2, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    iget-object v6, p2, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v6, Landroid/os/Handler;

    .line 136
    .line 137
    const/4 v7, 0x4

    .line 138
    invoke-static {v0, p3, v2, v6, v7}, Lׅ/t8;->К(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 139
    .line 140
    .line 141
    iput-boolean v8, p2, Lׅ/sx1;->B:Z

    .line 142
    .line 143
    new-instance p2, Landroid/content/Intent;

    .line 144
    .line 145
    invoke-direct {p2, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p3

    .line 152
    invoke-virtual {p2, p3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    const/high16 p3, 0x2000000

    .line 157
    .line 158
    invoke-static {p1, v5, p2, p3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {v1, v3, p1}, Landroid/hardware/usb/UsbManager;->requestPermission(Landroid/hardware/usb/UsbDevice;Landroid/app/PendingIntent;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_2
    iget-object p1, p2, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast p1, Lׅ/e11;

    .line 169
    .line 170
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 171
    .line 172
    invoke-virtual {p1, v3, p2}, Lׅ/e11;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_3
    add-int/lit8 v6, v6, 0x1

    .line 177
    .line 178
    goto :goto_0

    .line 179
    :cond_4
    return-void
.end method
