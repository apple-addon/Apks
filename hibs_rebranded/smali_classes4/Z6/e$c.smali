.class public LZ6/e$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ6/e;->e(Landroid/hardware/usb/UsbDevice;LZ6/e$d;)Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Landroid/hardware/usb/UsbInterface;",
        "LZ6/p;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/hardware/usb/UsbDevice;

.field public final synthetic b:LZ6/e;


# direct methods
.method public constructor <init>(LZ6/e;Landroid/hardware/usb/UsbDevice;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZ6/e$c;->b:LZ6/e;

    .line 2
    .line 3
    iput-object p2, p0, LZ6/e$c;->a:Landroid/hardware/usb/UsbDevice;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroid/hardware/usb/UsbInterface;)LZ6/p;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, LZ6/p;

    .line 2
    .line 3
    invoke-direct {v0}, LZ6/p;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LZ6/e$c;->b:LZ6/e;

    .line 7
    .line 8
    invoke-static {v1}, LZ6/e;->b(LZ6/e;)Landroid/hardware/usb/UsbManager;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    iget-object v2, p0, LZ6/e$c;->a:Landroid/hardware/usb/UsbDevice;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/hardware/usb/UsbManager;->openDevice(Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDeviceConnection;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    const/16 v9, 0xff

    .line 21
    .line 22
    :try_start_0
    new-array v2, v9, [B

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/hardware/usb/UsbInterface;->getId()I

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    const/16 v10, 0x1388

    .line 29
    .line 30
    const/16 v6, 0x2200

    .line 31
    .line 32
    const/16 v4, 0x80

    .line 33
    .line 34
    const/4 v5, 0x6

    .line 35
    move-object v3, v1

    .line 36
    move-object v8, v2

    .line 37
    invoke-virtual/range {v3 .. v10}, Landroid/hardware/usb/UsbDeviceConnection;->controlTransfer(IIII[BII)I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    invoke-static {}, LZ6/e;->a()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_0

    .line 46
    .line 47
    const-string v4, "UsbHIdInterfanceManager"

    .line 48
    .line 49
    new-instance v5, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v6, "getTargetHidInterfanceInfo: readSize: "

    .line 55
    .line 56
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-static {v4, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    goto :goto_1

    .line 72
    :cond_0
    :goto_0
    if-lez v3, :cond_1

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    aget-byte v3, v2, v3

    .line 76
    .line 77
    shl-int/lit8 v3, v3, 0x10

    .line 78
    .line 79
    const/high16 v4, 0xff0000

    .line 80
    .line 81
    and-int/2addr v3, v4

    .line 82
    const/4 v4, 0x1

    .line 83
    aget-byte v4, v2, v4

    .line 84
    .line 85
    shl-int/lit8 v4, v4, 0x8

    .line 86
    .line 87
    const v5, 0xff00

    .line 88
    .line 89
    .line 90
    and-int/2addr v4, v5

    .line 91
    or-int/2addr v3, v4

    .line 92
    const/4 v4, 0x2

    .line 93
    aget-byte v4, v2, v4

    .line 94
    .line 95
    and-int/lit16 v4, v4, 0xff

    .line 96
    .line 97
    or-int/2addr v3, v4

    .line 98
    const/4 v4, 0x3

    .line 99
    aget-byte v4, v2, v4

    .line 100
    .line 101
    shl-int/lit8 v4, v4, 0x8

    .line 102
    .line 103
    and-int/2addr v4, v5

    .line 104
    const/4 v5, 0x4

    .line 105
    aget-byte v2, v2, v5

    .line 106
    .line 107
    and-int/lit16 v2, v2, 0xff

    .line 108
    .line 109
    or-int/2addr v2, v4

    .line 110
    invoke-virtual {v0, v2}, LZ6/p;->d(I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v3}, LZ6/p;->e(I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, p1}, LZ6/p;->f(Landroid/hardware/usb/UsbInterface;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 117
    .line 118
    .line 119
    :cond_1
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :goto_1
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    .line 124
    .line 125
    .line 126
    throw p1

    .line 127
    :cond_2
    :goto_2
    return-object v0
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Landroid/hardware/usb/UsbInterface;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LZ6/e$c;->a(Landroid/hardware/usb/UsbInterface;)LZ6/p;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
