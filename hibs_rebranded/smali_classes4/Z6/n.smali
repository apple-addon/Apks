.class public LZ6/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ6/n$W;,
        LZ6/n$V;
    }
.end annotation


# static fields
.field public static final C1:I = 0x4

.field public static final C2:Ljava/lang/String; = "cancelled by newer generation"

.field public static final I1:I = 0x5

.field public static final I2:Ljava/lang/String; = "queue cleared"

.field public static final I4:I = 0x0

.field public static final R4:I = 0x1

.field public static final R8:I = 0x4

.field public static final Sa:I = 0x1

.field public static final T1:I = 0x6

.field public static final Ta:I = 0x2

.field public static final V1:I = 0x7

.field public static final V2:Z = true

.field public static final V3:I = 0xa

.field public static volatile b1:LZ6/n; = null

.field public static final b2:I = 0x8

.field public static final b4:I = 0xb

.field public static final ba:I = 0x0

.field public static final g1:Ljava/lang/String; = "UsbHidDeviceManager"

.field public static final g2:I = 0x3e8

.field public static final h1:Z = false

.field public static final h2:I = 0x3

.field public static final h3:Ljava/lang/String; = "com.android.example.USB_PERMISSION"

.field public static final h4:Ljava/lang/String; = "usbhid_cover_enable"

.field public static final h5:I = 0x2

.field public static final h6:I = 0x3

.field public static final k1:I = 0x64

.field public static final p1:I = 0x0

.field public static final p2:J = 0x14L

.field public static final q1:I = 0x1

.field public static final q2:J = 0x3e8L

.field public static final q3:I = 0x0

.field public static final x1:I = 0x2

.field public static final x2:J = 0xaL

.field public static final y1:I = 0x3

.field public static final y2:J = 0x14L


# instance fields
.field public C:Ljava/lang/String;

.field public D:[B

.field public E:[B

.field public H:Z

.field public final I:Ljava/util/concurrent/atomic/AtomicInteger;

.field public volatile K:[B

.field public final L:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final M:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final O:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final Q:Ljava/lang/Object;

.field public final T:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final X:Ljava/util/concurrent/atomic/AtomicInteger;

.field public Y:Z

.field public Z:Ljava/lang/Thread;

.field public a:Landroid/hardware/usb/UsbManager;

.field public b:Landroid/content/Context;

.field public c:Landroid/hardware/usb/UsbDevice;

.field public d:Landroid/hardware/usb/UsbDeviceConnection;

.field public e:Landroid/hardware/usb/UsbInterface;

.field public f:Landroid/hardware/usb/UsbEndpoint;

.field public g:Landroid/hardware/usb/UsbEndpoint;

.field public h:Z

.field public i:Z

.field public j:I

.field public k:Ljava/lang/Runnable;

.field public k0:Z

.field public volatile l:J

.field public final m:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public n:LZ6/n$V;

.field public volatile o:Z

.field public p:Ljava/lang/Thread;

.field public q:Landroid/os/Handler;

.field public final r:Ljava/util/concurrent/ArrayBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ArrayBlockingQueue<",
            "LZ6/n$W;",
            ">;"
        }
    .end annotation
.end field

.field public final s:Ljava/util/concurrent/ArrayBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ArrayBlockingQueue<",
            "LZ6/n$W;",
            ">;"
        }
    .end annotation
.end field

.field public final t:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LZ6/n$W;",
            ">;"
        }
    .end annotation
.end field

.field public volatile u:J

.field public final v:Ljava/lang/Object;

.field public w:Ljava/lang/String;

.field public volatile x:J

.field public y:Ljava/lang/String;

.field public z:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LZ6/n;->h:Z

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    iput-wide v1, p0, LZ6/n;->l:J

    .line 10
    .line 11
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 12
    .line 13
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, LZ6/n;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    iput-boolean v0, p0, LZ6/n;->o:Z

    .line 19
    .line 20
    new-instance v1, Landroid/os/Handler;

    .line 21
    .line 22
    new-instance v2, LZ6/n$k;

    .line 23
    .line 24
    invoke-direct {v2, p0}, LZ6/n$k;-><init>(LZ6/n;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, LZ6/n;->q:Landroid/os/Handler;

    .line 31
    .line 32
    new-instance v1, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 33
    .line 34
    const/16 v2, 0x64

    .line 35
    .line 36
    invoke-direct {v1, v2}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, LZ6/n;->r:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 40
    .line 41
    new-instance v1, Ljava/util/concurrent/ArrayBlockingQueue;

    .line 42
    .line 43
    invoke-direct {v1, v2}, Ljava/util/concurrent/ArrayBlockingQueue;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, LZ6/n;->s:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 47
    .line 48
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v1, p0, LZ6/n;->t:Ljava/util/concurrent/atomic/AtomicReference;

    .line 54
    .line 55
    new-instance v1, Ljava/lang/Object;

    .line 56
    .line 57
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, LZ6/n;->v:Ljava/lang/Object;

    .line 61
    .line 62
    const-string v1, ""

    .line 63
    .line 64
    iput-object v1, p0, LZ6/n;->w:Ljava/lang/String;

    .line 65
    .line 66
    const-string v2, "2.0"

    .line 67
    .line 68
    iput-object v2, p0, LZ6/n;->y:Ljava/lang/String;

    .line 69
    .line 70
    iput-boolean v0, p0, LZ6/n;->z:Z

    .line 71
    .line 72
    iput-object v1, p0, LZ6/n;->C:Ljava/lang/String;

    .line 73
    .line 74
    const/4 v1, 0x0

    .line 75
    iput-object v1, p0, LZ6/n;->D:[B

    .line 76
    .line 77
    iput-object v1, p0, LZ6/n;->E:[B

    .line 78
    .line 79
    iput-boolean v0, p0, LZ6/n;->H:Z

    .line 80
    .line 81
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 82
    .line 83
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 84
    .line 85
    .line 86
    iput-object v1, p0, LZ6/n;->I:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 87
    .line 88
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 89
    .line 90
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 91
    .line 92
    .line 93
    iput-object v1, p0, LZ6/n;->L:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 94
    .line 95
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 96
    .line 97
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 98
    .line 99
    .line 100
    iput-object v1, p0, LZ6/n;->M:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 101
    .line 102
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 103
    .line 104
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 105
    .line 106
    .line 107
    iput-object v1, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 108
    .line 109
    new-instance v1, Ljava/lang/Object;

    .line 110
    .line 111
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 112
    .line 113
    .line 114
    iput-object v1, p0, LZ6/n;->Q:Ljava/lang/Object;

    .line 115
    .line 116
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 117
    .line 118
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 119
    .line 120
    .line 121
    iput-object v1, p0, LZ6/n;->T:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 122
    .line 123
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 124
    .line 125
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 126
    .line 127
    .line 128
    iput-object v1, p0, LZ6/n;->X:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 129
    .line 130
    const/4 v0, 0x1

    .line 131
    iput-boolean v0, p0, LZ6/n;->Y:Z

    .line 132
    .line 133
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0, p0}, Lcom/hiby/music/sdk/MediaPlayer;->regeristerUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, LZ6/n;->g0()V

    .line 141
    .line 142
    .line 143
    return-void
.end method

.method public static synthetic A(LZ6/n;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LZ6/n;->H:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic B(LZ6/n;I[BIIILZ6/q;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p6}, LZ6/n;->r1(I[BIIILZ6/q;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(LZ6/n;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->Q:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic D(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic E(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->T:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F(LZ6/n;)Landroid/hardware/usb/UsbDeviceConnection;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 2
    .line 3
    return-object p0
.end method

.method public static F0(I)Ljava/lang/String;
    .locals 2

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "UNKNOWN(0x"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string p0, ")"

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :pswitch_0
    const-string p0, "ERROR_CHECKSUM"

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_1
    const-string p0, "ERROR_TIMEOUT"

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_2
    const-string p0, "ERROR_INTERNAL"

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_3
    const-string p0, "ERROR_AUTH_FAILED"

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_4
    const-string p0, "ERROR_AUTH_REQUIRED"

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_5
    const-string p0, "ERROR_NOT_SUPPORTED"

    .line 47
    .line 48
    return-object p0

    .line 49
    :pswitch_6
    const-string p0, "ERROR_INVALID_PARAM"

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_7
    const-string p0, "ERROR_INVALID_CMD"

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_8
    const-string p0, "SUCCESS"

    .line 56
    .line 57
    return-object p0

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic G(LZ6/n;Ljava/lang/String;[BIILZ6/d;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LZ6/n;->i1(Ljava/lang/String;[BIILZ6/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H(LZ6/n;Landroid/hardware/usb/UsbDeviceConnection;)Landroid/hardware/usb/UsbDeviceConnection;
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic I(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->I:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic J(LZ6/n;)Ljava/util/concurrent/ArrayBlockingQueue;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->s:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic K(LZ6/n;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LZ6/n;->b0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic L(LZ6/n;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->L:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M(LZ6/n;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->M:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic N(LZ6/n;LZ6/q;LZ6/q;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LZ6/n;->q1(LZ6/q;LZ6/q;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O(LZ6/n;Ljava/lang/String;LZ6/q;LZ6/q;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LZ6/n;->l0(Ljava/lang/String;LZ6/q;LZ6/q;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic P(LZ6/n;IILjava/lang/String;LZ6/q;I)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, LZ6/n;->h1(IILjava/lang/String;LZ6/q;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static P1([B)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_2

    .line 3
    .line 4
    array-length v1, p0

    .line 5
    const/16 v2, 0x3e

    .line 6
    .line 7
    if-ge v1, v2, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    const/16 v3, 0x3c

    .line 13
    .line 14
    if-ge v1, v3, :cond_1

    .line 15
    .line 16
    aget-byte v3, p0, v1

    .line 17
    .line 18
    and-int/lit16 v3, v3, 0xff

    .line 19
    .line 20
    xor-int/2addr v2, v3

    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    aget-byte v1, p0, v3

    .line 25
    .line 26
    and-int/lit16 v1, v1, 0xff

    .line 27
    .line 28
    const/16 v3, 0x3d

    .line 29
    .line 30
    aget-byte p0, p0, v3

    .line 31
    .line 32
    and-int/lit16 p0, p0, 0xff

    .line 33
    .line 34
    shl-int/lit8 v1, v1, 0x8

    .line 35
    .line 36
    or-int/2addr p0, v1

    .line 37
    if-ne v2, p0, :cond_2

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    :cond_2
    :goto_1
    return v0
.end method

.method public static synthetic Q(LZ6/n;)Landroid/hardware/usb/UsbInterface;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->e:Landroid/hardware/usb/UsbInterface;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic R(LZ6/n;Landroid/hardware/usb/UsbInterface;)Landroid/hardware/usb/UsbInterface;
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n;->e:Landroid/hardware/usb/UsbInterface;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic S(LZ6/n;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ6/n;->m0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T(LZ6/n;LZ6/e$d;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ6/n;->J0(LZ6/e$d;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T0(Ljava/util/List;)V
    .locals 2

    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LZ6/n$W;

    .line 16
    .line 17
    invoke-static {v0}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-static {v0}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "queue cleared"

    .line 28
    .line 29
    invoke-interface {v0, v1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method public static synthetic U(LZ6/n;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LZ6/n;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic V(LZ6/n;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LZ6/n;->h:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic W(LZ6/n;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LZ6/n;->L0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic X(LZ6/n;)Landroid/hardware/usb/UsbEndpoint;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->f:Landroid/hardware/usb/UsbEndpoint;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic a(Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0}, LZ6/n;->T0(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LZ6/n;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LZ6/n;->U0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LZ6/n;LZ6/q;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ6/n;->S0(LZ6/q;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LZ6/n;[BIILZ6/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LZ6/n;->X0([BIILZ6/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static d0([B)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    const/16 v3, 0x3c

    .line 5
    .line 6
    if-ge v1, v3, :cond_0

    .line 7
    .line 8
    aget-byte v3, p0, v1

    .line 9
    .line 10
    and-int/lit16 v3, v3, 0xff

    .line 11
    .line 12
    xor-int/2addr v2, v3

    .line 13
    add-int/lit8 v1, v1, 0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    int-to-byte v0, v0

    .line 17
    aput-byte v0, p0, v3

    .line 18
    .line 19
    and-int/lit16 v0, v2, 0xff

    .line 20
    .line 21
    int-to-byte v0, v0

    .line 22
    const/16 v1, 0x3d

    .line 23
    .line 24
    aput-byte v0, p0, v1

    .line 25
    .line 26
    return-void
.end method

.method public static synthetic e(LZ6/n;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LZ6/n;->Y0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LZ6/n;IILZ6/q;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LZ6/n;->W0(IILZ6/q;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(LZ6/n;[BIILZ6/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LZ6/n;->V0([BIILZ6/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(LZ6/n;)I
    .locals 0

    .line 1
    iget p0, p0, LZ6/n;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic i(LZ6/n;)Landroid/hardware/usb/UsbManager;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->a:Landroid/hardware/usb/UsbManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(LZ6/n;)Landroid/hardware/usb/UsbEndpoint;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->g:Landroid/hardware/usb/UsbEndpoint;

    .line 2
    .line 3
    return-object p0
.end method

.method public static j1([B)[B
    .locals 2

    .line 1
    array-length v0, p0

    .line 2
    add-int/lit8 v0, v0, -0x2

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p0, v1, v0}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic k(LZ6/n;I[B[BZIILZ6/d;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p7}, LZ6/n;->m1(I[B[BZIILZ6/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(LZ6/n;[B[B)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LZ6/n;->O1([B[B)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m([B)[B
    .locals 0

    .line 1
    invoke-static {p0}, LZ6/n;->j1([B)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(LZ6/n;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->w:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic o(LZ6/n;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n;->w:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic p(LZ6/n;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LZ6/n;->z:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic q(LZ6/n;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LZ6/n;->z:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic r(LZ6/n;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic s(LZ6/n;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic t(LZ6/n;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, LZ6/n;->x:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic u(LZ6/n;[BIILZ6/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, LZ6/n;->d1([BIILZ6/d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(LZ6/n;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->q:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic w(LZ6/n;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n;->C:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic x(LZ6/n;)[B
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->E:[B

    .line 2
    .line 3
    return-object p0
.end method

.method public static x0()LZ6/n;
    .locals 2

    .line 1
    sget-object v0, LZ6/n;->b1:LZ6/n;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, LZ6/n;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LZ6/n;->b1:LZ6/n;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LZ6/n;

    .line 13
    .line 14
    invoke-direct {v1}, LZ6/n;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, LZ6/n;->b1:LZ6/n;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, LZ6/n;->b1:LZ6/n;

    .line 27
    .line 28
    return-object v0
.end method

.method public static synthetic y(LZ6/n;[B)[B
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n;->E:[B

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic z(LZ6/n;)[B
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/n;->D:[B

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final A0()J
    .locals 4

    .line 1
    iget-object v0, p0, LZ6/n;->M:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LZ6/n;->t:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    iget-wide v2, p0, LZ6/n;->u:J

    .line 23
    .line 24
    sub-long/2addr v0, v2

    .line 25
    const-wide/16 v2, 0x3e8

    .line 26
    .line 27
    sub-long/2addr v2, v0

    .line 28
    const-wide/16 v0, 0x1

    .line 29
    .line 30
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    return-wide v0

    .line 35
    :cond_1
    :goto_0
    const-wide/16 v0, 0x0

    .line 36
    .line 37
    return-wide v0
.end method

.method public A1(Ljava/lang/String;LZ6/q;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1, p2}, LZ6/n;->C1(ILjava/lang/String;LZ6/q;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public B0(LZ6/d;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, LZ6/n;->P0()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x5

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    new-array v0, v0, [B

    .line 16
    .line 17
    new-instance v2, LZ6/n$p;

    .line 18
    .line 19
    invoke-direct {v2, p0, p1}, LZ6/n$p;-><init>(LZ6/n;LZ6/d;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v3, v1, v0, v2}, LZ6/n;->Q1(I[B[BLZ6/d;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-array v0, v0, [B

    .line 27
    .line 28
    new-instance v2, LZ6/n$q;

    .line 29
    .line 30
    invoke-direct {v2, p0, p1}, LZ6/n$q;-><init>(LZ6/n;LZ6/d;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v3, v1, v0, v2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :array_0
    .array-data 1
        0xat
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public B1(Ljava/lang/String;LZ6/q;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, p2}, LZ6/n;->C1(ILjava/lang/String;LZ6/q;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public C0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    return-object v0
.end method

.method public C1(ILjava/lang/String;LZ6/q;)V
    .locals 8

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const-string p2, ""

    .line 4
    .line 5
    :cond_0
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 6
    .line 7
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    array-length p2, v3

    .line 12
    add-int/lit8 p2, p2, 0x31

    .line 13
    .line 14
    const/16 v4, 0x32

    .line 15
    .line 16
    div-int/2addr p2, v4

    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    const/4 p2, 0x1

    .line 20
    const/4 v5, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move v5, p2

    .line 23
    :goto_0
    const/4 v6, 0x0

    .line 24
    move-object v1, p0

    .line 25
    move v2, p1

    .line 26
    move-object v7, p3

    .line 27
    invoke-virtual/range {v1 .. v7}, LZ6/n;->r1(I[BIIILZ6/q;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public D0(ILZ6/d;)V
    .locals 3

    .line 1
    if-gez p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const-string p1, "retry times exhausted"

    .line 6
    .line 7
    invoke-interface {p2, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void

    .line 11
    :cond_1
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x4

    .line 13
    new-array v1, v1, [B

    .line 14
    .line 15
    fill-array-data v1, :array_0

    .line 16
    .line 17
    .line 18
    new-array v0, v0, [B

    .line 19
    .line 20
    new-instance v2, LZ6/n$z;

    .line 21
    .line 22
    invoke-direct {v2, p0, p2, p1}, LZ6/n$z;-><init>(LZ6/n;LZ6/d;I)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x5

    .line 26
    invoke-virtual {p0, p1, v1, v0, v2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :array_0
    .array-data 1
        0x6t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public D1(Ljava/lang/String;LZ6/q;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1, p2}, LZ6/n;->C1(ILjava/lang/String;LZ6/q;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public E0(LZ6/d;)V
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    new-array v1, v1, [B

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aput-byte v2, v1, v2

    .line 12
    .line 13
    new-instance v2, LZ6/n$F;

    .line 14
    .line 15
    invoke-direct {v2, p0, p1}, LZ6/n$F;-><init>(LZ6/n;LZ6/d;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x5

    .line 19
    invoke-virtual {p0, p1, v0, v1, v2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :array_0
    .array-data 1
        0x20t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public E1(ILZ6/q;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    and-int/lit16 v2, p1, 0xff

    .line 9
    .line 10
    int-to-byte v2, v2

    .line 11
    const/4 v3, 0x2

    .line 12
    new-array v3, v3, [B

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    aput-byte v4, v3, v0

    .line 16
    .line 17
    aput-byte v2, v3, v4

    .line 18
    .line 19
    new-instance v0, LZ6/n$f;

    .line 20
    .line 21
    invoke-direct {v0, p0, p1, p2}, LZ6/n$f;-><init>(LZ6/n;ILZ6/q;)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x5

    .line 25
    invoke-virtual {p0, p1, v1, v3, v0}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :array_0
    .array-data 1
        0x1t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public F1(ILZ6/q;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x3

    .line 10
    new-array v3, v3, [B

    .line 11
    .line 12
    fill-array-data v3, :array_1

    .line 13
    .line 14
    .line 15
    aget-byte p1, v3, p1

    .line 16
    .line 17
    new-array v2, v2, [B

    .line 18
    .line 19
    aput-byte p1, v2, v0

    .line 20
    .line 21
    new-instance p1, LZ6/n$r;

    .line 22
    .line 23
    invoke-direct {p1, p0, p2}, LZ6/n$r;-><init>(LZ6/n;LZ6/q;)V

    .line 24
    .line 25
    .line 26
    const/4 p2, 0x5

    .line 27
    invoke-virtual {p0, p2, v1, v2, p1}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :array_0
    .array-data 1
        0x12t
        0x0t
        0x0t
        0x10t
    .end array-data

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    :array_1
    .array-data 1
        0x0t
        0x1t
        0x2t
    .end array-data
.end method

.method public G0(ILZ6/d;)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    if-gez p1, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    const/4 v1, 0x4

    .line 6
    new-array v1, v1, [B

    .line 7
    .line 8
    fill-array-data v1, :array_0

    .line 9
    .line 10
    .line 11
    new-array v0, v0, [B

    .line 12
    .line 13
    fill-array-data v0, :array_1

    .line 14
    .line 15
    .line 16
    new-instance v2, LZ6/n$c;

    .line 17
    .line 18
    invoke-direct {v2, p0, p2, p1}, LZ6/n$c;-><init>(LZ6/n;LZ6/d;I)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x5

    .line 22
    invoke-virtual {p0, p1, v1, v0, v2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    :array_1
    .array-data 1
        0x2t
        0x3t
    .end array-data
.end method

.method public G1()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LZ6/n;->o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LZ6/n;->g:Landroid/hardware/usb/UsbEndpoint;

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, LZ6/n;->o:Z

    .line 17
    .line 18
    new-instance v1, Ljava/lang/Thread;

    .line 19
    .line 20
    new-instance v2, LZ6/j;

    .line 21
    .line 22
    invoke-direct {v2, p0}, LZ6/j;-><init>(LZ6/n;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, LZ6/n;->p:Ljava/lang/Thread;

    .line 29
    .line 30
    const-string v2, "usbhid_cover_request_listener"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, LZ6/n;->p:Ljava/lang/Thread;

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, LZ6/n;->p:Ljava/lang/Thread;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    :goto_0
    const-string v0, "UsbHidDeviceManager"

    .line 47
    .line 48
    const-string v1, "startCoverRequestListener: no interrupt IN endpoint or connection"

    .line 49
    .line 50
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public H0(LZ6/d;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, LZ6/n;->G0(ILZ6/d;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public H1(II[BIIIIILZ6/d;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, LZ6/n;->M0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    const-string p1, "UsbHidDeviceManager"

    .line 8
    .line 9
    const-string p2, "startImageTransfer() cover is disabled!"

    .line 10
    .line 11
    invoke-static {p1, p2}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    if-eqz p9, :cond_0

    .line 15
    .line 16
    const-string p1, "cover is disabled"

    .line 17
    .line 18
    invoke-interface {p9, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    if-eqz p3, :cond_7

    .line 23
    .line 24
    array-length v0, p3

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    goto/16 :goto_4

    .line 28
    .line 29
    :cond_2
    const-string v0, "UsbHidDeviceManager"

    .line 30
    .line 31
    const-string v1, "startImageTransfer()"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LZ6/n;->Q:Ljava/lang/Object;

    .line 37
    .line 38
    monitor-enter v0

    .line 39
    :try_start_0
    iget-object v1, p0, LZ6/n;->M:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    const-string v1, "UsbHidDeviceManager"

    .line 48
    .line 49
    const-string v2, "startImageTransfer() preempts ongoing transfer, reset old one"

    .line 50
    .line 51
    invoke-static {v1, v2}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, LZ6/n;->g1()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception p1

    .line 59
    goto/16 :goto_3

    .line 60
    .line 61
    :cond_3
    :goto_0
    iget-object v1, p0, LZ6/n;->M:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 62
    .line 63
    const/4 v2, 0x1

    .line 64
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 65
    .line 66
    .line 67
    iput-object p3, p0, LZ6/n;->K:[B

    .line 68
    .line 69
    iget-object v1, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    const/4 v0, 0x2

    .line 77
    const/4 v3, 0x0

    .line 78
    if-ne p2, v0, :cond_4

    .line 79
    .line 80
    const/4 v0, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    const/4 v0, 0x0

    .line 83
    :goto_1
    const/16 v4, 0x12

    .line 84
    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    const/16 v5, 0x14

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_5
    const/16 v5, 0x12

    .line 91
    .line 92
    :goto_2
    new-array v5, v5, [B

    .line 93
    .line 94
    int-to-byte p1, p1

    .line 95
    aput-byte p1, v5, v3

    .line 96
    .line 97
    array-length p1, p3

    .line 98
    invoke-static {p1}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    array-length p3, p1

    .line 103
    invoke-static {p1, v3, v5, v2, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 104
    .line 105
    .line 106
    const/4 p1, 0x5

    .line 107
    int-to-byte p2, p2

    .line 108
    aput-byte p2, v5, p1

    .line 109
    .line 110
    const/4 p1, 0x6

    .line 111
    aput-byte v3, v5, p1

    .line 112
    .line 113
    const/4 p1, 0x7

    .line 114
    aput-byte v3, v5, p1

    .line 115
    .line 116
    and-int/lit16 p1, p4, 0xff

    .line 117
    .line 118
    int-to-byte p1, p1

    .line 119
    const/16 p2, 0x8

    .line 120
    .line 121
    aput-byte p1, v5, p2

    .line 122
    .line 123
    shr-int/lit8 p1, p4, 0x8

    .line 124
    .line 125
    and-int/lit16 p1, p1, 0xff

    .line 126
    .line 127
    int-to-byte p1, p1

    .line 128
    const/16 p3, 0x9

    .line 129
    .line 130
    aput-byte p1, v5, p3

    .line 131
    .line 132
    and-int/lit16 p1, p5, 0xff

    .line 133
    .line 134
    int-to-byte p1, p1

    .line 135
    const/16 p3, 0xa

    .line 136
    .line 137
    aput-byte p1, v5, p3

    .line 138
    .line 139
    shr-int/lit8 p1, p5, 0x8

    .line 140
    .line 141
    and-int/lit16 p1, p1, 0xff

    .line 142
    .line 143
    int-to-byte p1, p1

    .line 144
    const/16 p3, 0xb

    .line 145
    .line 146
    aput-byte p1, v5, p3

    .line 147
    .line 148
    and-int/lit16 p1, p6, 0xff

    .line 149
    .line 150
    int-to-byte p1, p1

    .line 151
    const/16 p3, 0xc

    .line 152
    .line 153
    aput-byte p1, v5, p3

    .line 154
    .line 155
    shr-int/lit8 p1, p6, 0x8

    .line 156
    .line 157
    and-int/lit16 p1, p1, 0xff

    .line 158
    .line 159
    int-to-byte p1, p1

    .line 160
    const/16 p2, 0xd

    .line 161
    .line 162
    aput-byte p1, v5, p2

    .line 163
    .line 164
    const/16 p1, 0xe

    .line 165
    .line 166
    aput-byte v3, v5, p1

    .line 167
    .line 168
    const/16 p1, 0xf

    .line 169
    .line 170
    aput-byte v3, v5, p1

    .line 171
    .line 172
    const/16 p1, 0x10

    .line 173
    .line 174
    aput-byte v3, v5, p1

    .line 175
    .line 176
    const/16 p1, 0x11

    .line 177
    .line 178
    aput-byte v3, v5, p1

    .line 179
    .line 180
    if-eqz v0, :cond_6

    .line 181
    .line 182
    and-int/lit16 p1, p7, 0xff

    .line 183
    .line 184
    int-to-byte p1, p1

    .line 185
    aput-byte p1, v5, v4

    .line 186
    .line 187
    and-int/lit16 p1, p8, 0xff

    .line 188
    .line 189
    int-to-byte p1, p1

    .line 190
    const/16 p2, 0x13

    .line 191
    .line 192
    aput-byte p1, v5, p2

    .line 193
    .line 194
    invoke-virtual {p0}, LZ6/n;->a1()V

    .line 195
    .line 196
    .line 197
    :cond_6
    invoke-virtual {p0, v5, v1, v3, p9}, LZ6/n;->h0([BIILZ6/d;)V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :goto_3
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 202
    throw p1

    .line 203
    :cond_7
    :goto_4
    const-string p1, "UsbHidDeviceManager"

    .line 204
    .line 205
    const-string p2, "startImageTransfer() image data is empty!"

    .line 206
    .line 207
    invoke-static {p1, p2}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    if-eqz p9, :cond_8

    .line 211
    .line 212
    const-string p1, "image data is empty"

    .line 213
    .line 214
    invoke-interface {p9, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    :cond_8
    return-void
.end method

.method public I0(LZ6/d;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ6/n;->P0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LZ6/n;->s0(LZ6/d;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, LZ6/n;->H0(LZ6/d;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public I1(II[BIILZ6/d;)V
    .locals 10

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v4, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move v1, p1

    .line 6
    move v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move v7, p4

    .line 9
    move v8, p5

    .line 10
    move-object/from16 v9, p6

    .line 11
    .line 12
    invoke-virtual/range {v0 .. v9}, LZ6/n;->H1(II[BIIIIILZ6/d;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final J0(LZ6/e$d;I)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n;->b:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LZ6/e;->d(Landroid/content/Context;)LZ6/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p1}, LZ6/e;->e(Landroid/hardware/usb/UsbDevice;LZ6/e$d;)Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v0, LZ6/n$G;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, LZ6/n$G;-><init>(LZ6/n;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public J1(II[BLZ6/d;)V
    .locals 10

    .line 1
    const/4 v7, 0x0

    .line 2
    const/4 v8, 0x0

    .line 3
    const/4 v4, 0x0

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v6, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v9, p4

    .line 11
    invoke-virtual/range {v0 .. v9}, LZ6/n;->H1(II[BIIIIILZ6/d;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public declared-synchronized K0(Landroid/content/Context;)LZ6/n;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LZ6/n;->i:Z

    .line 3
    .line 4
    if-nez v0, :cond_4

    .line 5
    .line 6
    iget-object v0, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, LZ6/n;->Q0()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, LZ6/n;->b:Landroid/content/Context;

    .line 24
    .line 25
    const-string v0, "usb"

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Landroid/hardware/usb/UsbManager;

    .line 32
    .line 33
    iput-object p1, p0, LZ6/n;->a:Landroid/hardware/usb/UsbManager;

    .line 34
    .line 35
    iget-object p1, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 36
    .line 37
    if-nez p1, :cond_1

    .line 38
    .line 39
    const-string p1, "UsbHidDeviceManager"

    .line 40
    .line 41
    const-string v0, "initUsbHidDevices: mCurrentConnectUsbdevice is null"

    .line 42
    .line 43
    invoke-static {p1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, LZ6/n;->k0()V

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object p1, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 50
    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    iget-object v0, p0, LZ6/n;->a:Landroid/hardware/usb/UsbManager;

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_2

    .line 60
    .line 61
    const-string p1, "UsbHidDeviceManager"

    .line 62
    .line 63
    const-string v0, "initUsbHidDevices: requestPermission"

    .line 64
    .line 65
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return-object p0

    .line 70
    :cond_2
    :try_start_1
    iget-object p1, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 71
    .line 72
    invoke-virtual {p0, p1}, LZ6/n;->Z0(Landroid/hardware/usb/UsbDevice;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    .line 74
    .line 75
    :cond_3
    monitor-exit p0

    .line 76
    return-object p0

    .line 77
    :cond_4
    :goto_0
    monitor-exit p0

    .line 78
    return-object p0

    .line 79
    :goto_1
    monitor-exit p0

    .line 80
    throw p1
.end method

.method public K1()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LZ6/n;->o:Z

    .line 3
    .line 4
    iget-object v0, p0, LZ6/n;->p:Ljava/lang/Thread;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LZ6/n;->p:Ljava/lang/Thread;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final L0()V
    .locals 6

    .line 1
    iget-object v0, p0, LZ6/n;->e:Landroid/hardware/usb/UsbInterface;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/hardware/usb/UsbInterface;->getEndpointCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    if-ge v1, v0, :cond_3

    .line 9
    .line 10
    iget-object v2, p0, LZ6/n;->e:Landroid/hardware/usb/UsbInterface;

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Landroid/hardware/usb/UsbInterface;->getEndpoint(I)Landroid/hardware/usb/UsbEndpoint;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Landroid/hardware/usb/UsbEndpoint;->getDirection()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    invoke-virtual {v2}, Landroid/hardware/usb/UsbEndpoint;->getType()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    const/4 v5, 0x3

    .line 25
    if-ne v4, v5, :cond_0

    .line 26
    .line 27
    new-instance v4, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v5, "initbulkTransfer: endpoint "

    .line 33
    .line 34
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v5, " is interrupt endpoint, dir="

    .line 41
    .line 42
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    const-string v5, "UsbHidDeviceManager"

    .line 53
    .line 54
    invoke-static {v5, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    :cond_0
    const/16 v4, 0x80

    .line 58
    .line 59
    if-ne v3, v4, :cond_1

    .line 60
    .line 61
    iput-object v2, p0, LZ6/n;->g:Landroid/hardware/usb/UsbEndpoint;

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    if-nez v3, :cond_2

    .line 65
    .line 66
    iput-object v2, p0, LZ6/n;->f:Landroid/hardware/usb/UsbEndpoint;

    .line 67
    .line 68
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    return-void
.end method

.method public L1(LZ6/d;)V
    .locals 1

    .line 1
    new-instance v0, LZ6/n$l;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LZ6/n$l;-><init>(LZ6/n;LZ6/d;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LZ6/n;->c1(LZ6/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public M0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LZ6/n;->Y:Z

    .line 2
    .line 3
    return v0
.end method

.method public M1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LZ6/q;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v1, v0, [B

    .line 3
    .line 4
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lcom/hiby/music/sdk/util/ByteUtil;->hexStr2bytes(Ljava/lang/String;)[B

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :cond_0
    const/4 p1, 0x4

    .line 15
    new-array p1, p1, [B

    .line 16
    .line 17
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    invoke-static {p2}, Lcom/hiby/music/sdk/util/ByteUtil;->hexStr2bytes(Ljava/lang/String;)[B

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :cond_1
    new-array p2, v0, [B

    .line 28
    .line 29
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    invoke-static {p3}, Lcom/hiby/music/sdk/util/ByteUtil;->hexStr2bytes(Ljava/lang/String;)[B

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    :cond_2
    invoke-virtual {p0, v1, p1, p2, p4}, LZ6/n;->n1([B[B[BLZ6/q;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final N0()Z
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDevice;->getProductName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    .line 13
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "fc6ii"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_1
    return v0
.end method

.method public N1()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, LZ6/n;->N0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LZ6/n;->Q0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LZ6/n;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    :cond_0
    return v1
.end method

.method public final O0([B)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    array-length v1, p1

    .line 5
    const/4 v2, 0x4

    .line 6
    if-ne v1, v2, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    aget-byte v2, p1, v1

    .line 10
    .line 11
    if-nez v2, :cond_1

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    aget-byte v2, p1, v2

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x3

    .line 19
    aget-byte v2, p1, v2

    .line 20
    .line 21
    const/16 v3, 0x10

    .line 22
    .line 23
    if-ne v2, v3, :cond_1

    .line 24
    .line 25
    aget-byte p1, p1, v0

    .line 26
    .line 27
    const/16 v2, 0x23

    .line 28
    .line 29
    if-eq p1, v2, :cond_0

    .line 30
    .line 31
    const/16 v2, 0x24

    .line 32
    .line 33
    if-eq p1, v2, :cond_0

    .line 34
    .line 35
    const/16 v2, 0x25

    .line 36
    .line 37
    if-ne p1, v2, :cond_1

    .line 38
    .line 39
    :cond_0
    const/4 v0, 0x1

    .line 40
    :cond_1
    return v0
.end method

.method public final O1([B[B)Ljava/lang/String;
    .locals 9

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x4

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x1

    .line 6
    if-eqz p1, :cond_6

    .line 7
    .line 8
    array-length v5, p1

    .line 9
    const/16 v6, 0x3e

    .line 10
    .line 11
    if-ge v5, v6, :cond_0

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    aget-byte v5, p1, v3

    .line 16
    .line 17
    and-int/lit16 v5, v5, 0xff

    .line 18
    .line 19
    const/4 v6, 0x5

    .line 20
    if-eq v5, v6, :cond_1

    .line 21
    .line 22
    new-instance p2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v0, "Invalid reportId: 0x"

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    aget-byte p1, p1, v3

    .line 33
    .line 34
    and-int/lit16 p1, p1, 0xff

    .line 35
    .line 36
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1

    .line 48
    :cond_1
    if-eqz p2, :cond_3

    .line 49
    .line 50
    array-length v5, p2

    .line 51
    if-lt v5, v2, :cond_3

    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    :goto_0
    if-ge v5, v2, :cond_3

    .line 55
    .line 56
    add-int/lit8 v7, v5, 0x1

    .line 57
    .line 58
    aget-byte v8, p1, v7

    .line 59
    .line 60
    aget-byte v5, p2, v5

    .line 61
    .line 62
    if-eq v8, v5, :cond_2

    .line 63
    .line 64
    new-instance v5, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v6, "CMD mismatch: expected "

    .line 70
    .line 71
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-static {p2}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string p2, ", got "

    .line 82
    .line 83
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    aget-byte p2, p1, v4

    .line 87
    .line 88
    and-int/lit16 p2, p2, 0xff

    .line 89
    .line 90
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    aget-byte v6, p1, v1

    .line 95
    .line 96
    and-int/lit16 v6, v6, 0xff

    .line 97
    .line 98
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    aget-byte v7, p1, v0

    .line 103
    .line 104
    and-int/lit16 v7, v7, 0xff

    .line 105
    .line 106
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    aget-byte p1, p1, v2

    .line 111
    .line 112
    and-int/lit16 p1, p1, 0xff

    .line 113
    .line 114
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    new-array v2, v2, [Ljava/lang/Object;

    .line 119
    .line 120
    aput-object p2, v2, v3

    .line 121
    .line 122
    aput-object v6, v2, v4

    .line 123
    .line 124
    aput-object v7, v2, v1

    .line 125
    .line 126
    aput-object p1, v2, v0

    .line 127
    .line 128
    const-string p1, "%02X%02X%02X%02X"

    .line 129
    .line 130
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    return-object p1

    .line 142
    :cond_2
    move v5, v7

    .line 143
    goto :goto_0

    .line 144
    :cond_3
    invoke-static {p1}, LZ6/n;->P1([B)Z

    .line 145
    .line 146
    .line 147
    move-result p2

    .line 148
    if-nez p2, :cond_4

    .line 149
    .line 150
    const-string p1, "Checksum verification failed"

    .line 151
    .line 152
    return-object p1

    .line 153
    :cond_4
    aget-byte p1, p1, v6

    .line 154
    .line 155
    and-int/lit16 p1, p1, 0xff

    .line 156
    .line 157
    if-eqz p1, :cond_5

    .line 158
    .line 159
    new-instance p2, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 162
    .line 163
    .line 164
    const-string v0, "Status error: "

    .line 165
    .line 166
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-static {p1}, LZ6/n;->F0(I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v0, " (0x"

    .line 177
    .line 178
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string p1, ")"

    .line 189
    .line 190
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    return-object p1

    .line 198
    :cond_5
    const/4 p1, 0x0

    .line 199
    return-object p1

    .line 200
    :cond_6
    :goto_1
    new-instance p2, Ljava/lang/StringBuilder;

    .line 201
    .line 202
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 203
    .line 204
    .line 205
    const-string v0, "Invalid response length: "

    .line 206
    .line 207
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    if-nez p1, :cond_7

    .line 211
    .line 212
    const-string p1, "null"

    .line 213
    .line 214
    goto :goto_2

    .line 215
    :cond_7
    array-length p1, p1

    .line 216
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    :goto_2
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    return-object p1
.end method

.method public P0()Z
    .locals 2

    .line 1
    const-string v0, "1.0"

    .line 2
    .line 3
    iget-object v1, p0, LZ6/n;->y:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    xor-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    return v0
.end method

.method public Q0()Z
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    iget-object v1, p0, LZ6/n;->a:Landroid/hardware/usb/UsbManager;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-boolean v0, p0, LZ6/n;->h:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    return v0
.end method

.method public Q1(I[B[BLZ6/d;)V
    .locals 8

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v4, 0x1

    .line 4
    move-object v0, p0

    .line 5
    move v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move-object v7, p4

    .line 9
    invoke-virtual/range {v0 .. v7}, LZ6/n;->m1(I[B[BZIILZ6/d;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public R0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LZ6/n;->H:Z

    .line 2
    .line 3
    return v0
.end method

.method public R1([BLZ6/q;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, LZ6/n$R;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LZ6/n$R;-><init>(LZ6/n;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v0, LZ6/n$Q;

    .line 23
    .line 24
    invoke-direct {v0, p0}, LZ6/n$Q;-><init>(LZ6/n;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v0, LZ6/n$P;

    .line 40
    .line 41
    invoke-direct {v0, p0, p2}, LZ6/n$P;-><init>(LZ6/n;LZ6/q;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lja/B;->subscribe(Lja/I;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public final synthetic S0(LZ6/q;)V
    .locals 7

    .line 1
    const/4 v0, 0x4

    .line 2
    iget-object v1, p0, LZ6/n;->X:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v3, p0, LZ6/n;->T:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    invoke-virtual {v3, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    move v1, v3

    .line 18
    :cond_0
    if-nez v1, :cond_2

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-interface {p1}, LZ6/q;->onSuccess()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void

    .line 26
    :cond_2
    const/16 v3, 0x3e

    .line 27
    .line 28
    :try_start_0
    new-array v3, v3, [B

    .line 29
    .line 30
    const/4 v4, 0x5

    .line 31
    aput-byte v4, v3, v2

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    const/16 v6, 0x25

    .line 35
    .line 36
    aput-byte v6, v3, v5

    .line 37
    .line 38
    const/16 v5, 0x10

    .line 39
    .line 40
    aput-byte v5, v3, v0

    .line 41
    .line 42
    int-to-byte v1, v1

    .line 43
    aput-byte v1, v3, v4

    .line 44
    .line 45
    invoke-virtual {p0}, LZ6/n;->P0()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    invoke-static {v3}, LZ6/n;->d0([B)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catch_0
    move-exception v0

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    :goto_0
    const/4 v1, 0x0

    .line 58
    invoke-virtual {p0, v3, v1}, LZ6/n;->S1([BLZ6/q;)V

    .line 59
    .line 60
    .line 61
    new-array v0, v0, [B

    .line 62
    .line 63
    fill-array-data v0, :array_0

    .line 64
    .line 65
    .line 66
    new-instance v1, LZ6/n$J;

    .line 67
    .line 68
    invoke-direct {v1, p0, p1}, LZ6/n$J;-><init>(LZ6/n;LZ6/q;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0, v2, v2, v1}, LZ6/n;->d1([BIILZ6/d;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :goto_1
    const-string v1, "UsbHidDeviceManager"

    .line 76
    .line 77
    const-string v2, "cancelImageTransfer failed"

    .line 78
    .line 79
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    new-instance v1, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v2, "cancel failed: "

    .line 90
    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-interface {p1, v0}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    :cond_4
    :goto_2
    return-void

    .line 109
    :array_0
    .array-data 1
        0x25t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public declared-synchronized S1([BLZ6/q;)V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LZ6/n;->h:Z

    .line 3
    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    iget-object v1, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :try_start_1
    aget-byte v0, p1, v0

    .line 13
    .line 14
    or-int/lit16 v4, v0, 0x300

    .line 15
    .line 16
    iget-object v0, p0, LZ6/n;->e:Landroid/hardware/usb/UsbInterface;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/hardware/usb/UsbInterface;->getId()I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    array-length v7, p1

    .line 23
    const/16 v8, 0x3e8

    .line 24
    .line 25
    const/16 v2, 0x21

    .line 26
    .line 27
    const/16 v3, 0x9

    .line 28
    .line 29
    move-object v6, p1

    .line 30
    invoke-virtual/range {v1 .. v8}, Landroid/hardware/usb/UsbDeviceConnection;->controlTransfer(IIII[BII)I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p2, :cond_2

    .line 35
    .line 36
    if-lez p1, :cond_1

    .line 37
    .line 38
    invoke-interface {p2}, LZ6/q;->onSuccess()V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_4

    .line 44
    :catch_0
    move-exception p1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v1, "write failed, write="

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-interface {p2, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :goto_0
    :try_start_2
    const-string v0, "UsbHidDeviceManager"

    .line 68
    .line 69
    const-string v1, "writeContrlData error"

    .line 70
    .line 71
    invoke-static {v0, v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    if-eqz p2, :cond_2

    .line 75
    .line 76
    new-instance v0, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v1, "write error: "

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-interface {p2, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 98
    .line 99
    .line 100
    :cond_2
    :goto_1
    monitor-exit p0

    .line 101
    return-void

    .line 102
    :cond_3
    :goto_2
    if-eqz p2, :cond_5

    .line 103
    .line 104
    :try_start_3
    iget-object p1, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 105
    .line 106
    if-nez p1, :cond_4

    .line 107
    .line 108
    const-string p1, "mUsbDeviceConnection is null,"

    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_4
    const-string p1, "isCanHidCommunication is false,please connect usb device"

    .line 112
    .line 113
    :goto_3
    invoke-interface {p2, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 114
    .line 115
    .line 116
    :cond_5
    monitor-exit p0

    .line 117
    return-void

    .line 118
    :goto_4
    monitor-exit p0

    .line 119
    throw p1
.end method

.method public T1(I[B[BLZ6/q;)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n;->r:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 2
    .line 3
    new-instance v1, LZ6/n$W;

    .line 4
    .line 5
    invoke-direct {v1, p1, p2, p3, p4}, LZ6/n$W;-><init>(I[B[BLZ6/q;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_1

    .line 13
    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    const-string p1, "queue full"

    .line 17
    .line 18
    invoke-interface {p4, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    invoke-virtual {p0}, LZ6/n;->a0()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, LZ6/n;->g0()V

    .line 29
    .line 30
    .line 31
    :cond_2
    iget-object p1, p0, LZ6/n;->v:Ljava/lang/Object;

    .line 32
    .line 33
    monitor-enter p1

    .line 34
    :try_start_0
    iget-object p2, p0, LZ6/n;->v:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Object;->notify()V

    .line 37
    .line 38
    .line 39
    monitor-exit p1

    .line 40
    return-void

    .line 41
    :catchall_0
    move-exception p2

    .line 42
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    throw p2
.end method

.method public final synthetic U0()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    const/4 v0, -0x1

    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    move-wide v7, v4

    .line 9
    const/4 v6, -0x1

    .line 10
    :cond_0
    :goto_0
    iget-boolean v0, v1, LZ6/n;->k0:Z

    .line 11
    .line 12
    if-eqz v0, :cond_15

    .line 13
    .line 14
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/Thread;->isInterrupted()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_15

    .line 23
    .line 24
    const/4 v9, 0x0

    .line 25
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LZ6/n;->b1()LZ6/n$W;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    iget-object v0, v1, LZ6/n;->s:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->poll()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, LZ6/n$W;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catch_0
    move-exception v0

    .line 41
    goto/16 :goto_a

    .line 42
    .line 43
    :catch_1
    move-exception v0

    .line 44
    goto/16 :goto_b

    .line 45
    .line 46
    :cond_1
    :goto_1
    if-nez v0, :cond_2

    .line 47
    .line 48
    iget-object v0, v1, LZ6/n;->r:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/util/concurrent/ArrayBlockingQueue;->poll()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, LZ6/n$W;

    .line 55
    .line 56
    :cond_2
    move-object v10, v0

    .line 57
    if-nez v10, :cond_5

    .line 58
    .line 59
    iget-object v10, v1, LZ6/n;->v:Ljava/lang/Object;

    .line 60
    .line 61
    monitor-enter v10
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    :try_start_1
    iget-object v0, v1, LZ6/n;->s:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    iget-object v0, v1, LZ6/n;->r:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    invoke-virtual/range {p0 .. p0}, LZ6/n;->A0()J

    .line 79
    .line 80
    .line 81
    move-result-wide v11

    .line 82
    cmp-long v0, v11, v4

    .line 83
    .line 84
    if-lez v0, :cond_3

    .line 85
    .line 86
    iget-object v0, v1, LZ6/n;->v:Ljava/lang/Object;

    .line 87
    .line 88
    invoke-virtual {v0, v11, v12}, Ljava/lang/Object;->wait(J)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :catchall_0
    move-exception v0

    .line 93
    goto :goto_3

    .line 94
    :cond_3
    iget-object v0, v1, LZ6/n;->v:Ljava/lang/Object;

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V

    .line 97
    .line 98
    .line 99
    :cond_4
    :goto_2
    monitor-exit v10

    .line 100
    goto :goto_0

    .line 101
    :goto_3
    monitor-exit v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 102
    :try_start_2
    throw v0
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 103
    :cond_5
    :try_start_3
    invoke-static {v10}, LZ6/n$W;->d(LZ6/n$W;)Ljava/lang/Runnable;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_6

    .line 108
    .line 109
    invoke-static {v10}, LZ6/n$W;->d(LZ6/n$W;)Ljava/lang/Runnable;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :catch_2
    move-exception v0

    .line 118
    move-object v9, v10

    .line 119
    goto/16 :goto_b

    .line 120
    .line 121
    :cond_6
    invoke-static {v10}, LZ6/n$W;->a(LZ6/n$W;)I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-ltz v0, :cond_7

    .line 126
    .line 127
    invoke-static {v10}, LZ6/n$W;->c(LZ6/n$W;)[B

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    aget-byte v0, v0, v2

    .line 132
    .line 133
    const/16 v9, 0x25

    .line 134
    .line 135
    if-eq v0, v9, :cond_7

    .line 136
    .line 137
    invoke-static {v10}, LZ6/n$W;->a(LZ6/n$W;)I

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    iget-object v9, v1, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 142
    .line 143
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    if-eq v0, v9, :cond_7

    .line 148
    .line 149
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    if-eqz v0, :cond_0

    .line 154
    .line 155
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    const-string v9, "cancelled by newer generation"

    .line 160
    .line 161
    invoke-interface {v0, v9}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_0

    .line 165
    .line 166
    :cond_7
    const/16 v0, 0x3e

    .line 167
    .line 168
    new-array v0, v0, [B

    .line 169
    .line 170
    invoke-static {v10}, LZ6/n$W;->f(LZ6/n$W;)I

    .line 171
    .line 172
    .line 173
    move-result v9

    .line 174
    int-to-byte v9, v9

    .line 175
    aput-byte v9, v0, v2

    .line 176
    .line 177
    invoke-static {v10}, LZ6/n$W;->c(LZ6/n$W;)[B

    .line 178
    .line 179
    .line 180
    move-result-object v9

    .line 181
    invoke-static {v10}, LZ6/n$W;->c(LZ6/n$W;)[B

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    array-length v11, v11

    .line 186
    invoke-static {v9, v2, v0, v3, v11}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 187
    .line 188
    .line 189
    invoke-static {v10}, LZ6/n$W;->c(LZ6/n$W;)[B

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    array-length v9, v9

    .line 194
    add-int/2addr v9, v3

    .line 195
    invoke-static {v10}, LZ6/n$W;->g(LZ6/n$W;)[B

    .line 196
    .line 197
    .line 198
    move-result-object v11

    .line 199
    invoke-static {v10}, LZ6/n$W;->g(LZ6/n$W;)[B

    .line 200
    .line 201
    .line 202
    move-result-object v12

    .line 203
    array-length v12, v12

    .line 204
    invoke-static {v11, v2, v0, v9, v12}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 205
    .line 206
    .line 207
    invoke-static {v10}, LZ6/n$W;->g(LZ6/n$W;)[B

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    array-length v9, v9

    .line 212
    invoke-virtual/range {p0 .. p0}, LZ6/n;->P0()Z

    .line 213
    .line 214
    .line 215
    move-result v9

    .line 216
    if-eqz v9, :cond_8

    .line 217
    .line 218
    invoke-static {v0}, LZ6/n;->d0([B)V

    .line 219
    .line 220
    .line 221
    :cond_8
    const-string v9, "write failed"

    .line 222
    .line 223
    invoke-static {v10}, LZ6/n$W;->a(LZ6/n$W;)I

    .line 224
    .line 225
    .line 226
    move-result v11

    .line 227
    if-ltz v11, :cond_9

    .line 228
    .line 229
    invoke-static {v10}, LZ6/n$W;->c(LZ6/n$W;)[B

    .line 230
    .line 231
    .line 232
    move-result-object v11

    .line 233
    aget-byte v11, v11, v2

    .line 234
    .line 235
    const/16 v12, 0x24

    .line 236
    .line 237
    if-ne v11, v12, :cond_9

    .line 238
    .line 239
    const/4 v11, 0x1

    .line 240
    goto :goto_4

    .line 241
    :cond_9
    const/4 v11, 0x0

    .line 242
    :goto_4
    if-eqz v11, :cond_a

    .line 243
    .line 244
    invoke-virtual/range {p0 .. p0}, LZ6/n;->N0()Z

    .line 245
    .line 246
    .line 247
    move-result v12

    .line 248
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 249
    .line 250
    .line 251
    move-result-wide v13

    .line 252
    sub-long/2addr v13, v7

    .line 253
    invoke-static {v12, v6, v13, v14}, LZ6/c;->a(ZIJ)J

    .line 254
    .line 255
    .line 256
    move-result-wide v12

    .line 257
    invoke-static {v12, v13}, Landroid/os/SystemClock;->sleep(J)V

    .line 258
    .line 259
    .line 260
    invoke-static {v10}, LZ6/n$W;->a(LZ6/n$W;)I

    .line 261
    .line 262
    .line 263
    move-result v12

    .line 264
    iget-object v13, v1, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 265
    .line 266
    invoke-virtual {v13}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 267
    .line 268
    .line 269
    move-result v13

    .line 270
    if-eq v12, v13, :cond_a

    .line 271
    .line 272
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    if-eqz v0, :cond_0

    .line 277
    .line 278
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    const-string v9, "cancelled by newer generation"

    .line 283
    .line 284
    invoke-interface {v0, v9}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    goto/16 :goto_0

    .line 288
    .line 289
    :cond_a
    const/4 v12, 0x0

    .line 290
    :goto_5
    const/4 v13, 0x3

    .line 291
    if-eqz v11, :cond_b

    .line 292
    .line 293
    const/4 v14, 0x1

    .line 294
    goto :goto_6

    .line 295
    :cond_b
    const/4 v14, 0x3

    .line 296
    :goto_6
    if-ge v12, v14, :cond_10

    .line 297
    .line 298
    iget-boolean v14, v1, LZ6/n;->h:Z

    .line 299
    .line 300
    if-eqz v14, :cond_f

    .line 301
    .line 302
    iget-object v14, v1, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 303
    .line 304
    if-nez v14, :cond_c

    .line 305
    .line 306
    goto :goto_7

    .line 307
    :cond_c
    new-array v14, v3, [Z

    .line 308
    .line 309
    aput-boolean v2, v14, v2

    .line 310
    .line 311
    new-array v15, v3, [Ljava/lang/String;

    .line 312
    .line 313
    const-string v16, ""

    .line 314
    .line 315
    aput-object v16, v15, v2

    .line 316
    .line 317
    new-instance v4, LZ6/n$O;

    .line 318
    .line 319
    invoke-direct {v4, v1, v14, v15}, LZ6/n$O;-><init>(LZ6/n;[Z[Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v1, v0, v4}, LZ6/n;->S1([BLZ6/q;)V

    .line 323
    .line 324
    .line 325
    aget-boolean v4, v14, v2

    .line 326
    .line 327
    if-eqz v4, :cond_d

    .line 328
    .line 329
    const/4 v4, 0x1

    .line 330
    goto :goto_8

    .line 331
    :cond_d
    add-int/2addr v12, v3

    .line 332
    aget-object v9, v15, v2

    .line 333
    .line 334
    new-instance v4, Ljava/lang/StringBuilder;

    .line 335
    .line 336
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 337
    .line 338
    .line 339
    const-string v5, "###writeData retry "

    .line 340
    .line 341
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    const-string v5, "/"

    .line 348
    .line 349
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    .line 351
    .line 352
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 353
    .line 354
    .line 355
    const-string v5, ", msg:"

    .line 356
    .line 357
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    invoke-static {v4}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    if-nez v11, :cond_e

    .line 371
    .line 372
    if-ge v12, v13, :cond_e

    .line 373
    .line 374
    const-wide/16 v4, 0x14

    .line 375
    .line 376
    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V

    .line 377
    .line 378
    .line 379
    :cond_e
    const-wide/16 v4, 0x0

    .line 380
    .line 381
    goto :goto_5

    .line 382
    :cond_f
    :goto_7
    const-string v9, "device disconnected"

    .line 383
    .line 384
    :cond_10
    const/4 v4, 0x0

    .line 385
    :goto_8
    if-eqz v4, :cond_11

    .line 386
    .line 387
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    if-eqz v0, :cond_13

    .line 392
    .line 393
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    invoke-interface {v0}, LZ6/q;->onSuccess()V

    .line 398
    .line 399
    .line 400
    goto :goto_9

    .line 401
    :cond_11
    if-eqz v11, :cond_12

    .line 402
    .line 403
    iget-boolean v4, v1, LZ6/n;->h:Z

    .line 404
    .line 405
    if-eqz v4, :cond_12

    .line 406
    .line 407
    iget-object v4, v1, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 408
    .line 409
    if-eqz v4, :cond_12

    .line 410
    .line 411
    const-string v0, "UsbHidDeviceManager"

    .line 412
    .line 413
    new-instance v4, Ljava/lang/StringBuilder;

    .line 414
    .line 415
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 416
    .line 417
    .line 418
    const-string v5, "image chunk write result unknown, continue reading ACK: "

    .line 419
    .line 420
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    invoke-static {v0, v4}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    if-eqz v0, :cond_13

    .line 438
    .line 439
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-interface {v0}, LZ6/q;->onSuccess()V

    .line 444
    .line 445
    .line 446
    goto :goto_9

    .line 447
    :cond_12
    new-instance v4, Ljava/lang/StringBuilder;

    .line 448
    .line 449
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 450
    .line 451
    .line 452
    const-string v5, "###writeData onFaild, msg:"

    .line 453
    .line 454
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 458
    .line 459
    .line 460
    const-string v5, ",pack:"

    .line 461
    .line 462
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    invoke-static {v0}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v0

    .line 469
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v0

    .line 476
    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 477
    .line 478
    .line 479
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    if-eqz v0, :cond_13

    .line 484
    .line 485
    invoke-static {v10}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    invoke-interface {v0, v9}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    :cond_13
    :goto_9
    invoke-static {v10}, LZ6/n$W;->c(LZ6/n$W;)[B

    .line 493
    .line 494
    .line 495
    move-result-object v0

    .line 496
    aget-byte v0, v0, v2

    .line 497
    .line 498
    and-int/lit16 v6, v0, 0xff

    .line 499
    .line 500
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 501
    .line 502
    .line 503
    move-result-wide v4
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 504
    move-wide v7, v4

    .line 505
    goto :goto_c

    .line 506
    :goto_a
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 507
    .line 508
    .line 509
    goto :goto_c

    .line 510
    :goto_b
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 511
    .line 512
    .line 513
    if-eqz v9, :cond_14

    .line 514
    .line 515
    invoke-static {v9}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    if-eqz v0, :cond_14

    .line 520
    .line 521
    invoke-static {v9}, LZ6/n$W;->e(LZ6/n$W;)LZ6/q;

    .line 522
    .line 523
    .line 524
    move-result-object v0

    .line 525
    const-string v4, "write thread interrupted"

    .line 526
    .line 527
    invoke-interface {v0, v4}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    :cond_14
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 531
    .line 532
    .line 533
    move-result-object v0

    .line 534
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 535
    .line 536
    .line 537
    :goto_c
    const-wide/16 v4, 0x0

    .line 538
    .line 539
    goto/16 :goto_0

    .line 540
    .line 541
    :cond_15
    return-void
.end method

.method public U1(I[B[BLZ6/q;)V
    .locals 1

    .line 1
    new-instance v0, LZ6/n$W;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, LZ6/n$W;-><init>(I[B[BLZ6/q;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, LZ6/n;->O0([B)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {v0, p1}, LZ6/n$W;->b(LZ6/n$W;I)I

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, LZ6/n;->s:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_2

    .line 28
    .line 29
    if-eqz p4, :cond_1

    .line 30
    .line 31
    const-string p1, "queue full"

    .line 32
    .line 33
    invoke-interface {p4, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void

    .line 37
    :cond_2
    invoke-virtual {p0}, LZ6/n;->a0()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0}, LZ6/n;->g0()V

    .line 44
    .line 45
    .line 46
    :cond_3
    iget-object p1, p0, LZ6/n;->v:Ljava/lang/Object;

    .line 47
    .line 48
    monitor-enter p1

    .line 49
    :try_start_0
    iget-object p2, p0, LZ6/n;->v:Ljava/lang/Object;

    .line 50
    .line 51
    invoke-virtual {p2}, Ljava/lang/Object;->notify()V

    .line 52
    .line 53
    .line 54
    monitor-exit p1

    .line 55
    return-void

    .line 56
    :catchall_0
    move-exception p2

    .line 57
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    throw p2
.end method

.method public final synthetic V0([BIILZ6/d;)V
    .locals 7

    .line 1
    new-instance v6, LZ6/n$y;

    .line 2
    .line 3
    move-object v0, v6

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move v3, p2

    .line 7
    move v4, p3

    .line 8
    move-object v5, p4

    .line 9
    invoke-direct/range {v0 .. v5}, LZ6/n$y;-><init>(LZ6/n;[BIILZ6/d;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v6}, LZ6/n;->c1(LZ6/d;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final synthetic W0(IILZ6/q;I)V
    .locals 0

    .line 1
    add-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LZ6/n;->f0(IILZ6/q;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic X0([BIILZ6/d;)V
    .locals 0

    .line 1
    add-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LZ6/n;->h0([BIILZ6/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Y(Ljava/lang/String;LZ6/d;)V
    .locals 3

    .line 1
    invoke-static {}, LZ6/b;->a()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, LZ6/n;->D:[B

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "###authorization() \u751f\u6210\u968f\u673a\u6570:"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LZ6/n;->D:[B

    .line 18
    .line 19
    invoke-static {v1}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "UsbHidDeviceManager"

    .line 31
    .line 32
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x4

    .line 36
    new-array v0, v0, [B

    .line 37
    .line 38
    fill-array-data v0, :array_0

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, LZ6/n;->D:[B

    .line 42
    .line 43
    new-instance v2, LZ6/n$E;

    .line 44
    .line 45
    invoke-direct {v2, p0, p1, p2}, LZ6/n$E;-><init>(LZ6/n;Ljava/lang/String;LZ6/d;)V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x5

    .line 49
    invoke-virtual {p0, p1, v0, v1, v2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :array_0
    .array-data 1
        0x30t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public final synthetic Y0()V
    .locals 7

    .line 1
    new-instance v0, Landroid/hardware/usb/UsbRequest;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/hardware/usb/UsbRequest;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 7
    .line 8
    iget-object v2, p0, LZ6/n;->g:Landroid/hardware/usb/UsbEndpoint;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/hardware/usb/UsbRequest;->initialize(Landroid/hardware/usb/UsbDeviceConnection;Landroid/hardware/usb/UsbEndpoint;)Z

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LZ6/n;->g:Landroid/hardware/usb/UsbEndpoint;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/hardware/usb/UsbEndpoint;->getMaxPacketSize()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {v1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v0, v2}, LZ6/f;->a(Landroid/hardware/usb/UsbRequest;Ljava/nio/ByteBuffer;)Z

    .line 24
    .line 25
    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v4, "CoverRequestListener started, packetSize="

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v3, "UsbHidDeviceManager"

    .line 44
    .line 45
    invoke-static {v3, v1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    :goto_0
    iget-boolean v1, p0, LZ6/n;->o:Z

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Ljava/lang/Thread;->isInterrupted()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    :try_start_0
    iget-object v1, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 63
    .line 64
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDeviceConnection;->requestWait()Landroid/hardware/usb/UsbRequest;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    if-eqz v1, :cond_0

    .line 69
    .line 70
    if-ne v1, v0, :cond_0

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    array-length v4, v1

    .line 77
    const/4 v5, 0x6

    .line 78
    if-lt v4, v5, :cond_1

    .line 79
    .line 80
    const/4 v4, 0x0

    .line 81
    aget-byte v4, v1, v4

    .line 82
    .line 83
    and-int/lit16 v4, v4, 0xff

    .line 84
    .line 85
    const/4 v5, 0x5

    .line 86
    if-ne v4, v5, :cond_1

    .line 87
    .line 88
    const/4 v4, 0x1

    .line 89
    aget-byte v4, v1, v4

    .line 90
    .line 91
    and-int/lit16 v4, v4, 0xff

    .line 92
    .line 93
    if-nez v4, :cond_1

    .line 94
    .line 95
    const/4 v4, 0x2

    .line 96
    aget-byte v4, v1, v4

    .line 97
    .line 98
    and-int/lit16 v4, v4, 0xff

    .line 99
    .line 100
    if-nez v4, :cond_1

    .line 101
    .line 102
    const/4 v4, 0x3

    .line 103
    aget-byte v4, v1, v4

    .line 104
    .line 105
    and-int/lit16 v4, v4, 0xff

    .line 106
    .line 107
    if-nez v4, :cond_1

    .line 108
    .line 109
    const/4 v4, 0x4

    .line 110
    aget-byte v4, v1, v4

    .line 111
    .line 112
    and-int/lit16 v4, v4, 0xff

    .line 113
    .line 114
    const/16 v6, 0x20

    .line 115
    .line 116
    if-ne v4, v6, :cond_1

    .line 117
    .line 118
    aget-byte v1, v1, v5

    .line 119
    .line 120
    and-int/lit16 v1, v1, 0xff

    .line 121
    .line 122
    if-nez v1, :cond_1

    .line 123
    .line 124
    const-string v1, "RequestCover received from device (interrupt)"

    .line 125
    .line 126
    invoke-static {v3, v1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    iget-object v1, p0, LZ6/n;->n:LZ6/n$V;

    .line 130
    .line 131
    if-eqz v1, :cond_1

    .line 132
    .line 133
    invoke-interface {v1}, LZ6/n$V;->a()V

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :catch_0
    move-exception v1

    .line 138
    goto :goto_2

    .line 139
    :cond_1
    :goto_1
    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 140
    .line 141
    .line 142
    invoke-static {v0, v2}, LZ6/f;->a(Landroid/hardware/usb/UsbRequest;Ljava/nio/ByteBuffer;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :goto_2
    iget-boolean v2, p0, LZ6/n;->o:Z

    .line 147
    .line 148
    if-eqz v2, :cond_2

    .line 149
    .line 150
    new-instance v2, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    const-string v4, "CoverRequestListener error: "

    .line 156
    .line 157
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-static {v3, v1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_2
    invoke-virtual {v0}, Landroid/hardware/usb/UsbRequest;->close()V

    .line 175
    .line 176
    .line 177
    const-string v0, "CoverRequestListener stopped"

    .line 178
    .line 179
    invoke-static {v3, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    return-void
.end method

.method public Z(LZ6/q;)V
    .locals 3

    .line 1
    iget-object v0, p0, LZ6/n;->Q:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LZ6/n;->I:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v2, p0, LZ6/n;->X:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    invoke-virtual {p0}, LZ6/n;->g1()V

    .line 22
    .line 23
    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    new-instance v0, LZ6/n$W;

    .line 26
    .line 27
    new-instance v1, LZ6/k;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1}, LZ6/k;-><init>(LZ6/n;LZ6/q;)V

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {v0, v1, v2}, LZ6/n$W;-><init>(Ljava/lang/Runnable;LZ6/n$k;)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, LZ6/n;->s:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ArrayBlockingQueue;->offer(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    if-eqz p1, :cond_1

    .line 45
    .line 46
    const-string v0, "cancel queue full"

    .line 47
    .line 48
    invoke-interface {p1, v0}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void

    .line 52
    :cond_2
    invoke-virtual {p0}, LZ6/n;->a0()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0}, LZ6/n;->g0()V

    .line 59
    .line 60
    .line 61
    :cond_3
    iget-object p1, p0, LZ6/n;->v:Ljava/lang/Object;

    .line 62
    .line 63
    monitor-enter p1

    .line 64
    :try_start_1
    iget-object v0, p0, LZ6/n;->v:Ljava/lang/Object;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 67
    .line 68
    .line 69
    monitor-exit p1

    .line 70
    return-void

    .line 71
    :catchall_1
    move-exception v0

    .line 72
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 73
    throw v0

    .line 74
    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 75
    throw p1
.end method

.method public final Z0(Landroid/hardware/usb/UsbDevice;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LZ6/n;->i:Z

    .line 3
    .line 4
    iget v1, p0, LZ6/n;->j:I

    .line 5
    .line 6
    add-int/2addr v1, v0

    .line 7
    iput v1, p0, LZ6/n;->j:I

    .line 8
    .line 9
    new-instance v0, LZ6/n$v;

    .line 10
    .line 11
    invoke-direct {v0, p0, v1, p1}, LZ6/n$v;-><init>(LZ6/n;ILandroid/hardware/usb/UsbDevice;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, LZ6/n;->k:Ljava/lang/Runnable;

    .line 15
    .line 16
    iget-object p1, p0, LZ6/n;->q:Landroid/os/Handler;

    .line 17
    .line 18
    const-wide/16 v1, 0x3e8

    .line 19
    .line 20
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final a0()Z
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n;->Z:Ljava/lang/Thread;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final a1()V
    .locals 5

    .line 1
    iget-wide v0, p0, LZ6/n;->l:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-eqz v4, :cond_0

    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    sub-long/2addr v2, v0

    .line 14
    const-wide/16 v0, 0x14

    .line 15
    .line 16
    cmp-long v4, v2, v0

    .line 17
    .line 18
    if-gez v4, :cond_0

    .line 19
    .line 20
    sub-long/2addr v0, v2

    .line 21
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 30
    .line 31
    .line 32
    :cond_0
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    iput-wide v0, p0, LZ6/n;->l:J

    .line 37
    .line 38
    return-void
.end method

.method public final b0()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LZ6/n;->s:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/util/concurrent/ArrayBlockingQueue;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, LZ6/n$W;

    .line 23
    .line 24
    invoke-static {v2}, LZ6/n$W;->a(LZ6/n$W;)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-ltz v3, :cond_0

    .line 29
    .line 30
    invoke-static {v2}, LZ6/n$W;->c(LZ6/n$W;)[B

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v4, 0x0

    .line 35
    aget-byte v3, v3, v4

    .line 36
    .line 37
    const/16 v4, 0x25

    .line 38
    .line 39
    if-eq v3, v4, :cond_0

    .line 40
    .line 41
    invoke-static {v2}, LZ6/n$W;->a(LZ6/n$W;)I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    iget-object v4, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-eq v3, v4, :cond_0

    .line 52
    .line 53
    iget-object v3, p0, LZ6/n;->s:Ljava/util/concurrent/ArrayBlockingQueue;

    .line 54
    .line 55
    invoke-virtual {v3, v2}, Ljava/util/concurrent/ArrayBlockingQueue;->remove(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    return-void

    .line 72
    :cond_2
    iget-object v1, p0, LZ6/n;->q:Landroid/os/Handler;

    .line 73
    .line 74
    new-instance v2, LZ6/m;

    .line 75
    .line 76
    invoke-direct {v2, v0}, LZ6/m;-><init>(Ljava/util/List;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final b1()LZ6/n$W;
    .locals 8

    .line 1
    iget-object v0, p0, LZ6/n;->t:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LZ6/n$W;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-object v1

    .line 13
    :cond_0
    iget-object v0, p0, LZ6/n;->M:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    iget-wide v4, p0, LZ6/n;->u:J

    .line 26
    .line 27
    sub-long v4, v2, v4

    .line 28
    .line 29
    const-wide/16 v6, 0x3e8

    .line 30
    .line 31
    cmp-long v0, v4, v6

    .line 32
    .line 33
    if-gez v0, :cond_1

    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_1
    iget-object v0, p0, LZ6/n;->t:Ljava/util/concurrent/atomic/AtomicReference;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, LZ6/n$W;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    iput-wide v2, p0, LZ6/n;->u:J

    .line 47
    .line 48
    :cond_2
    return-object v0

    .line 49
    :cond_3
    iget-object v0, p0, LZ6/n;->t:Ljava/util/concurrent/atomic/AtomicReference;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, LZ6/n$W;

    .line 56
    .line 57
    return-object v0
.end method

.method public declared-synchronized c0()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, LZ6/n;->j:I

    .line 3
    .line 4
    invoke-virtual {p0, v0}, LZ6/n;->m0(I)V

    .line 5
    .line 6
    .line 7
    iget v0, p0, LZ6/n;->j:I

    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    iput v0, p0, LZ6/n;->j:I

    .line 12
    .line 13
    const-string v0, "UsbHidDeviceManager"

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "colseUsbCommunication, conn="

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    new-instance v2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v3, ", fd="

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget-object v3, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 45
    .line 46
    invoke-virtual {v3}, Landroid/hardware/usb/UsbDeviceConnection;->getFileDescriptor()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    const-string v2, ""

    .line 61
    .line 62
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 73
    .line 74
    const/4 v1, 0x0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    iget-object v2, p0, LZ6/n;->e:Landroid/hardware/usb/UsbInterface;

    .line 78
    .line 79
    if-eqz v2, :cond_1

    .line 80
    .line 81
    invoke-virtual {v0, v2}, Landroid/hardware/usb/UsbDeviceConnection;->releaseInterface(Landroid/hardware/usb/UsbInterface;)Z

    .line 82
    .line 83
    .line 84
    :cond_1
    iget-object v0, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    .line 87
    .line 88
    .line 89
    iput-object v1, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 90
    .line 91
    :cond_2
    iget-object v0, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 92
    .line 93
    if-eqz v0, :cond_3

    .line 94
    .line 95
    iput-object v1, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 96
    .line 97
    :cond_3
    iput-object v1, p0, LZ6/n;->g:Landroid/hardware/usb/UsbEndpoint;

    .line 98
    .line 99
    iput-object v1, p0, LZ6/n;->f:Landroid/hardware/usb/UsbEndpoint;

    .line 100
    .line 101
    const/4 v0, 0x0

    .line 102
    iput-boolean v0, p0, LZ6/n;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    .line 104
    monitor-exit p0

    .line 105
    return-void

    .line 106
    :goto_1
    monitor-exit p0

    .line 107
    throw v0
.end method

.method public declared-synchronized c1(LZ6/d;)V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LZ6/n;->h:Z

    .line 3
    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    iget-object v1, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    const/16 v7, 0x3e

    .line 12
    .line 13
    :try_start_1
    new-array v0, v7, [B

    .line 14
    .line 15
    iget-object v2, p0, LZ6/n;->e:Landroid/hardware/usb/UsbInterface;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getId()I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    const/16 v8, 0xbb8

    .line 22
    .line 23
    const/16 v4, 0x305

    .line 24
    .line 25
    const/16 v2, 0xa1

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    move-object v6, v0

    .line 29
    invoke-virtual/range {v1 .. v8}, Landroid/hardware/usb/UsbDeviceConnection;->controlTransfer(IIII[BII)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    if-lez v1, :cond_1

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-static {v0, v2, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {p1, v0}, LZ6/d;->onSuccess([B)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_4

    .line 48
    :catch_0
    move-exception v0

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v2, "read failed, read="

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :goto_0
    :try_start_2
    const-string v1, "UsbHidDeviceManager"

    .line 72
    .line 73
    const-string v2, "readContrlData error"

    .line 74
    .line 75
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    new-instance v1, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v2, "read error: "

    .line 86
    .line 87
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 102
    .line 103
    .line 104
    :cond_2
    :goto_1
    monitor-exit p0

    .line 105
    return-void

    .line 106
    :cond_3
    :goto_2
    if-eqz p1, :cond_5

    .line 107
    .line 108
    :try_start_3
    iget-object v0, p0, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 109
    .line 110
    if-nez v0, :cond_4

    .line 111
    .line 112
    const-string v0, "mUsbDeviceConnection is null,"

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_4
    const-string v0, "isCanHidCommunication is false,please connect usb device"

    .line 116
    .line 117
    :goto_3
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 118
    .line 119
    .line 120
    :cond_5
    monitor-exit p0

    .line 121
    return-void

    .line 122
    :goto_4
    monitor-exit p0

    .line 123
    throw p1
.end method

.method public final d1([BIILZ6/d;)V
    .locals 8

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    const/4 v1, 0x4

    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    aget-byte v0, p1, v0

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    aget-byte v0, p1, v0

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x3

    .line 18
    aget-byte v0, p1, v0

    .line 19
    .line 20
    const/16 v1, 0x10

    .line 21
    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, LZ6/n;->N0()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v1, p0, LZ6/n;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/4 v2, 0x0

    .line 35
    aget-byte v2, p1, v2

    .line 36
    .line 37
    and-int/lit16 v2, v2, 0xff

    .line 38
    .line 39
    invoke-static {v0, v1, v2}, LZ6/c;->b(ZZI)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    invoke-static {v0, v1}, Landroid/os/SystemClock;->sleep(J)V

    .line 44
    .line 45
    .line 46
    :cond_0
    new-instance v0, LZ6/g;

    .line 47
    .line 48
    move-object v2, v0

    .line 49
    move-object v3, p0

    .line 50
    move-object v4, p1

    .line 51
    move v5, p3

    .line 52
    move v6, p2

    .line 53
    move-object v7, p4

    .line 54
    invoke-direct/range {v2 .. v7}, LZ6/g;-><init>(LZ6/n;[BIILZ6/d;)V

    .line 55
    .line 56
    .line 57
    if-lez p2, :cond_1

    .line 58
    .line 59
    iget-object p1, p0, LZ6/n;->q:Landroid/os/Handler;

    .line 60
    .line 61
    int-to-long p2, p2

    .line 62
    invoke-virtual {p1, v0, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 67
    .line 68
    .line 69
    :goto_0
    return-void
.end method

.method public e0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LZ6/n;->k0:Z

    .line 3
    .line 4
    iget-object v0, p0, LZ6/n;->Z:Ljava/lang/Thread;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LZ6/n;->Z:Ljava/lang/Thread;

    .line 13
    .line 14
    return-void
.end method

.method public e1(LZ6/d;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, LZ6/n;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/16 v0, 0x1f4

    .line 6
    .line 7
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    invoke-static {v0, v1, v2}, Lja/B;->interval(JLjava/util/concurrent/TimeUnit;)Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, LNa/b;->d()Lja/J;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, LZ6/n$a;

    .line 22
    .line 23
    invoke-direct {v1, p0}, LZ6/n$a;-><init>(LZ6/n;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LZ6/n$U;

    .line 31
    .line 32
    invoke-direct {v1, p0}, LZ6/n$U;-><init>(LZ6/n;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, LZ6/n$T;

    .line 40
    .line 41
    invoke-direct {v1, p0}, LZ6/n$T;-><init>(LZ6/n;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, LZ6/n$S;

    .line 57
    .line 58
    invoke-direct {v1, p0, p1}, LZ6/n$S;-><init>(LZ6/n;LZ6/d;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    const-string v1, "isCanHidCommunication\uff1a "

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget-boolean v1, p0, LZ6/n;->h:Z

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-interface {p1, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :goto_0
    return-void
.end method

.method public final f0(IILZ6/q;I)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eq p2, v1, :cond_1

    .line 9
    .line 10
    new-instance p2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string p4, "endAlbumArtTransfer() transferId:"

    .line 16
    .line 17
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, " attempt cancelled, transfer generation changed"

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string p2, "UsbHidDeviceManager"

    .line 33
    .line 34
    invoke-static {p2, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    if-eqz p3, :cond_0

    .line 38
    .line 39
    const-string p1, "cancelled by newer generation"

    .line 40
    .line 41
    invoke-interface {p3, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void

    .line 45
    :cond_1
    const/4 v1, 0x4

    .line 46
    new-array v1, v1, [B

    .line 47
    .line 48
    fill-array-data v1, :array_0

    .line 49
    .line 50
    .line 51
    int-to-byte v2, p1

    .line 52
    const/4 v3, 0x1

    .line 53
    new-array v3, v3, [B

    .line 54
    .line 55
    aput-byte v2, v3, v0

    .line 56
    .line 57
    new-instance v0, LZ6/n$N;

    .line 58
    .line 59
    move-object v4, v0

    .line 60
    move-object v5, p0

    .line 61
    move-object v6, p3

    .line 62
    move v7, p1

    .line 63
    move v8, p2

    .line 64
    move v9, p4

    .line 65
    invoke-direct/range {v4 .. v9}, LZ6/n$N;-><init>(LZ6/n;LZ6/q;III)V

    .line 66
    .line 67
    .line 68
    const/4 p1, 0x5

    .line 69
    invoke-virtual {p0, p1, v1, v3, v0}, LZ6/n;->U1(I[B[BLZ6/q;)V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :array_0
    .array-data 1
        0x25t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public f1()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    new-array v0, v0, [B

    .line 9
    .line 10
    new-instance v2, LZ6/n$n;

    .line 11
    .line 12
    invoke-direct {v2, p0}, LZ6/n$n;-><init>(LZ6/n;)V

    .line 13
    .line 14
    .line 15
    const/4 v3, 0x5

    .line 16
    invoke-virtual {p0, v3, v1, v0, v2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    :array_0
    .array-data 1
        0xat
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public final g0()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n;->Z:Ljava/lang/Thread;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-boolean v1, p0, LZ6/n;->k0:Z

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LZ6/n;->Z:Ljava/lang/Thread;

    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, LZ6/n;->k0:Z

    .line 16
    .line 17
    new-instance v0, Ljava/lang/Thread;

    .line 18
    .line 19
    new-instance v1, LZ6/h;

    .line 20
    .line 21
    invoke-direct {v1, p0}, LZ6/h;-><init>(LZ6/n;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LZ6/n;->Z:Ljava/lang/Thread;

    .line 28
    .line 29
    const-string v1, "usbhid_write_thread"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, LZ6/n;->Z:Ljava/lang/Thread;

    .line 35
    .line 36
    const/16 v1, 0xa

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/Thread;->setPriority(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LZ6/n;->Z:Ljava/lang/Thread;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final g1()V
    .locals 3

    .line 1
    iget-object v0, p0, LZ6/n;->Q:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LZ6/n;->M:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, LZ6/n;->K:[B

    .line 12
    .line 13
    iget-object v1, p0, LZ6/n;->I:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LZ6/n;->L:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 26
    .line 27
    .line 28
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    invoke-virtual {p0}, LZ6/n;->b0()V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw v1
.end method

.method public final h0([BIILZ6/d;)V
    .locals 8

    .line 1
    iget-object v0, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-ne p2, v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LZ6/n;->M:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-wide/16 v0, 0xa

    .line 19
    .line 20
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x4

    .line 24
    new-array v0, v0, [B

    .line 25
    .line 26
    fill-array-data v0, :array_0

    .line 27
    .line 28
    .line 29
    new-instance v7, LZ6/n$K;

    .line 30
    .line 31
    move-object v1, v7

    .line 32
    move-object v2, p0

    .line 33
    move v3, p2

    .line 34
    move-object v4, p4

    .line 35
    move-object v5, p1

    .line 36
    move v6, p3

    .line 37
    invoke-direct/range {v1 .. v6}, LZ6/n$K;-><init>(LZ6/n;ILZ6/d;[BI)V

    .line 38
    .line 39
    .line 40
    const/4 p2, 0x5

    .line 41
    invoke-virtual {p0, p2, v0, p1, v7}, LZ6/n;->U1(I[B[BLZ6/q;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :catch_0
    move-exception p1

    .line 46
    new-instance p2, Ljava/lang/RuntimeException;

    .line 47
    .line 48
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    throw p2

    .line 52
    :cond_1
    :goto_0
    const-string p1, "UsbHidDeviceManager"

    .line 53
    .line 54
    const-string p2, "startImageTransfer() attempt cancelled, transfer generation changed"

    .line 55
    .line 56
    invoke-static {p1, p2}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    if-eqz p4, :cond_2

    .line 60
    .line 61
    const-string p1, "cancelled by newer generation"

    .line 62
    .line 63
    invoke-interface {p4, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void

    .line 67
    :array_0
    .array-data 1
        0x23t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public final h1(IILjava/lang/String;LZ6/q;I)V
    .locals 7

    .line 1
    iget-object v0, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "endAlbumArtTransfer() transferId:"

    .line 8
    .line 9
    const-string v2, "UsbHidDeviceManager"

    .line 10
    .line 11
    if-eq p2, v0, :cond_1

    .line 12
    .line 13
    new-instance p2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p1, " retry cancelled, transfer generation changed"

    .line 25
    .line 26
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-static {v2, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    if-eqz p4, :cond_0

    .line 37
    .line 38
    const-string p1, "cancelled by newer generation"

    .line 39
    .line 40
    invoke-interface {p4, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void

    .line 44
    :cond_1
    const/4 v0, 0x3

    .line 45
    if-ge p5, v0, :cond_2

    .line 46
    .line 47
    new-instance v3, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v1, " "

    .line 59
    .line 60
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p3, ", retry "

    .line 67
    .line 68
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    add-int/lit8 p3, p5, 0x1

    .line 72
    .line 73
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string p3, "/"

    .line 77
    .line 78
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    invoke-static {v2, p3}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object p3, p0, LZ6/n;->q:Landroid/os/Handler;

    .line 92
    .line 93
    new-instance v6, LZ6/i;

    .line 94
    .line 95
    move-object v0, v6

    .line 96
    move-object v1, p0

    .line 97
    move v2, p1

    .line 98
    move v3, p2

    .line 99
    move-object v4, p4

    .line 100
    move v5, p5

    .line 101
    invoke-direct/range {v0 .. v5}, LZ6/i;-><init>(LZ6/n;IILZ6/q;I)V

    .line 102
    .line 103
    .line 104
    const-wide/16 p1, 0x14

    .line 105
    .line 106
    invoke-virtual {p3, v6, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string p1, " failed after "

    .line 122
    .line 123
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string p1, " retries: "

    .line 130
    .line 131
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-static {v2, p1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    if-eqz p4, :cond_3

    .line 145
    .line 146
    invoke-interface {p4, p3}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    :cond_3
    return-void
.end method

.method public i0(LZ6/q;)V
    .locals 4

    .line 1
    iget-object v0, p0, LZ6/n;->Q:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    const-string v1, "UsbHidDeviceManager"

    .line 5
    .line 6
    new-instance v2, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v3, "endAlbumArtTransfer() "

    .line 12
    .line 13
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v3, p0, LZ6/n;->I:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v1, v2}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, LZ6/n;->I:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    const-string v1, "UsbHidDeviceManager"

    .line 38
    .line 39
    const-string v2, "endAlbumArtTransfer() transfer has not started, skip reset to protect in-flight 0x23"

    .line 40
    .line 41
    invoke-static {v1, v2}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    const-string v1, "The transmission has not started"

    .line 47
    .line 48
    invoke-interface {p1, v1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_1

    .line 54
    :cond_0
    :goto_0
    monitor-exit v0

    .line 55
    return-void

    .line 56
    :cond_1
    invoke-virtual {p0}, LZ6/n;->g1()V

    .line 57
    .line 58
    .line 59
    iget-object v3, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    invoke-virtual {p0, v1, v3, p1, v2}, LZ6/n;->f0(IILZ6/q;I)V

    .line 66
    .line 67
    .line 68
    monitor-exit v0

    .line 69
    return-void

    .line 70
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 71
    throw p1
.end method

.method public final i1(Ljava/lang/String;[BIILZ6/d;)V
    .locals 7

    .line 1
    iget-object v0, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "UsbHidDeviceManager"

    .line 8
    .line 9
    if-eq p3, v0, :cond_1

    .line 10
    .line 11
    new-instance p2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string p3, "startImageTransfer() retry cancelled, transfer generation changed: "

    .line 17
    .line 18
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    if-eqz p5, :cond_0

    .line 32
    .line 33
    const-string p1, "cancelled by newer generation"

    .line 34
    .line 35
    invoke-interface {p5, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void

    .line 39
    :cond_1
    const/4 v0, 0x3

    .line 40
    if-ge p4, v0, :cond_2

    .line 41
    .line 42
    new-instance v2, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string v3, "startImageTransfer() "

    .line 48
    .line 49
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p1, ", retry "

    .line 56
    .line 57
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    add-int/lit8 p1, p4, 0x1

    .line 61
    .line 62
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p1, "/"

    .line 66
    .line 67
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, LZ6/n;->q:Landroid/os/Handler;

    .line 81
    .line 82
    new-instance v6, LZ6/l;

    .line 83
    .line 84
    move-object v0, v6

    .line 85
    move-object v1, p0

    .line 86
    move-object v2, p2

    .line 87
    move v3, p3

    .line 88
    move v4, p4

    .line 89
    move-object v5, p5

    .line 90
    invoke-direct/range {v0 .. v5}, LZ6/l;-><init>(LZ6/n;[BIILZ6/d;)V

    .line 91
    .line 92
    .line 93
    const-wide/16 p2, 0x14

    .line 94
    .line 95
    invoke-virtual {p1, v6, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 102
    .line 103
    .line 104
    const-string p3, "startImageTransfer() failed after 3 retries: "

    .line 105
    .line 106
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-static {v1, p2}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, LZ6/n;->g1()V

    .line 120
    .line 121
    .line 122
    if-eqz p5, :cond_3

    .line 123
    .line 124
    invoke-interface {p5, p1}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_3
    return-void
.end method

.method public final j0(LZ6/n$W;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n;->t:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LZ6/n;->a0()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LZ6/n;->g0()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, LZ6/n;->v:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter p1

    .line 18
    :try_start_0
    iget-object v0, p0, LZ6/n;->v:Ljava/lang/Object;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->notify()V

    .line 21
    .line 22
    .line 23
    monitor-exit p1

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw v0
.end method

.method public final k0()V
    .locals 7

    .line 1
    iget-object v0, p0, LZ6/n;->a:Landroid/hardware/usb/UsbManager;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/hardware/usb/UsbManager;->getDeviceList()Ljava/util/HashMap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x1

    .line 18
    if-lez v1, :cond_0

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Ljava/util/Set;->size()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eq v1, v2, :cond_0

    .line 29
    .line 30
    const-string v1, "UsbHidDeviceManager"

    .line 31
    .line 32
    const-string v3, "enumerate: usb device more then one ,user last device to connect usb hid device"

    .line 33
    .line 34
    invoke-static {v1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_5

    .line 50
    .line 51
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroid/hardware/usb/UsbDevice;

    .line 56
    .line 57
    if-nez v1, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    new-instance v3, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v4, "*** gqz UsbDevice: "

    .line 66
    .line 67
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const-string v4, "UsbHidDeviceManager->"

    .line 78
    .line 79
    invoke-static {v4, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    const/4 v4, 0x0

    .line 84
    :goto_1
    invoke-virtual {v1}, Landroid/hardware/usb/UsbDevice;->getInterfaceCount()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-ge v3, v5, :cond_4

    .line 89
    .line 90
    invoke-virtual {v1, v3}, Landroid/hardware/usb/UsbDevice;->getInterface(I)Landroid/hardware/usb/UsbInterface;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {v5}, Landroid/hardware/usb/UsbInterface;->getInterfaceClass()I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    const/4 v6, 0x3

    .line 99
    if-ne v5, v6, :cond_3

    .line 100
    .line 101
    const/4 v4, 0x1

    .line 102
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_4
    if-eqz v4, :cond_1

    .line 106
    .line 107
    iput-object v1, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_5
    return-void
.end method

.method public k1(I[B[BILZ6/d;)V
    .locals 8

    .line 1
    const/4 v4, 0x1

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move v6, p4

    .line 8
    move-object v7, p5

    .line 9
    invoke-virtual/range {v0 .. v7}, LZ6/n;->m1(I[B[BZIILZ6/d;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final l0(Ljava/lang/String;LZ6/q;LZ6/q;I)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "UsbHidDeviceManager"

    .line 8
    .line 9
    if-eq p4, v0, :cond_1

    .line 10
    .line 11
    new-instance p3, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string p4, "sendImageData() chunk retry cancelled, transfer generation changed: "

    .line 17
    .line 18
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    const-string p1, "cancelled by newer generation"

    .line 34
    .line 35
    invoke-interface {p2, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void

    .line 39
    :cond_1
    new-instance p4, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    const-string v0, "sendImageData() chunk idx:"

    .line 45
    .line 46
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, LZ6/n;->L:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 50
    .line 51
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v0, " failed: "

    .line 55
    .line 56
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v0, ", abort transfer"

    .line 63
    .line 64
    invoke-virtual {p4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p4

    .line 71
    invoke-static {v1, p4}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    if-eqz p2, :cond_2

    .line 75
    .line 76
    invoke-interface {p2, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    new-instance p2, LZ6/n$M;

    .line 80
    .line 81
    invoke-direct {p2, p0, p3, p1}, LZ6/n$M;-><init>(LZ6/n;LZ6/q;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, p2}, LZ6/n;->i0(LZ6/q;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public l1(I[B[BLZ6/d;)V
    .locals 8

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v4, 0x1

    .line 4
    move-object v0, p0

    .line 5
    move v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v3, p3

    .line 8
    move-object v7, p4

    .line 9
    invoke-virtual/range {v0 .. v7}, LZ6/n;->m1(I[B[BZIILZ6/d;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final declared-synchronized m0(I)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, LZ6/n;->j:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    iget-object p1, p0, LZ6/n;->k:Ljava/lang/Runnable;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, LZ6/n;->q:Landroid/os/Handler;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, LZ6/n;->k:Ljava/lang/Runnable;

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    iput-boolean p1, p0, LZ6/n;->i:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    monitor-exit p0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit p0

    .line 29
    throw p1
.end method

.method public final m1(I[B[BZIILZ6/d;)V
    .locals 16

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v6, p3

    .line 6
    .line 7
    move-object/from16 v8, p7

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    const/4 v1, 0x3

    .line 11
    const/4 v2, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    iget-boolean v5, v9, LZ6/n;->h:Z

    .line 14
    .line 15
    if-eqz v5, :cond_2

    .line 16
    .line 17
    iget-object v5, v9, LZ6/n;->d:Landroid/hardware/usb/UsbDeviceConnection;

    .line 18
    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    goto/16 :goto_0

    .line 22
    .line 23
    :cond_0
    const/16 v5, 0x40

    .line 24
    .line 25
    new-array v10, v5, [B

    .line 26
    .line 27
    move/from16 v5, p1

    .line 28
    .line 29
    int-to-byte v7, v5

    .line 30
    aput-byte v7, v10, v4

    .line 31
    .line 32
    array-length v7, v3

    .line 33
    invoke-static {v3, v4, v10, v2, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 34
    .line 35
    .line 36
    array-length v7, v3

    .line 37
    add-int/2addr v7, v2

    .line 38
    if-eqz v6, :cond_1

    .line 39
    .line 40
    array-length v11, v6

    .line 41
    invoke-static {v6, v4, v10, v7, v11}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-static {v10}, LZ6/n;->d0([B)V

    .line 45
    .line 46
    .line 47
    new-instance v7, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v11, "sendCommand [attempt="

    .line 53
    .line 54
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    move/from16 v11, p5

    .line 58
    .line 59
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v12, "/"

    .line 63
    .line 64
    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v12, "] cmd="

    .line 71
    .line 72
    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    aget-byte v12, v3, v4

    .line 76
    .line 77
    and-int/lit16 v12, v12, 0xff

    .line 78
    .line 79
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v12

    .line 83
    aget-byte v13, v3, v2

    .line 84
    .line 85
    and-int/lit16 v13, v13, 0xff

    .line 86
    .line 87
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v13

    .line 91
    aget-byte v14, v3, v0

    .line 92
    .line 93
    and-int/lit16 v14, v14, 0xff

    .line 94
    .line 95
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v14

    .line 99
    aget-byte v15, v3, v1

    .line 100
    .line 101
    and-int/lit16 v15, v15, 0xff

    .line 102
    .line 103
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v15

    .line 107
    const/4 v1, 0x4

    .line 108
    new-array v1, v1, [Ljava/lang/Object;

    .line 109
    .line 110
    aput-object v12, v1, v4

    .line 111
    .line 112
    aput-object v13, v1, v2

    .line 113
    .line 114
    aput-object v14, v1, v0

    .line 115
    .line 116
    const/4 v0, 0x3

    .line 117
    aput-object v15, v1, v0

    .line 118
    .line 119
    const-string v0, "%02X%02X%02X%02X"

    .line 120
    .line 121
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const-string v1, "UsbHidDeviceManager"

    .line 133
    .line 134
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    new-instance v12, LZ6/n$b;

    .line 138
    .line 139
    move-object v0, v12

    .line 140
    move-object/from16 v1, p0

    .line 141
    .line 142
    move/from16 v2, p4

    .line 143
    .line 144
    move-object/from16 v3, p2

    .line 145
    .line 146
    move/from16 v4, p5

    .line 147
    .line 148
    move/from16 v5, p1

    .line 149
    .line 150
    move-object/from16 v6, p3

    .line 151
    .line 152
    move/from16 v7, p6

    .line 153
    .line 154
    move-object/from16 v8, p7

    .line 155
    .line 156
    invoke-direct/range {v0 .. v8}, LZ6/n$b;-><init>(LZ6/n;Z[BII[BILZ6/d;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v9, v10, v12}, LZ6/n;->S1([BLZ6/q;)V

    .line 160
    .line 161
    .line 162
    return-void

    .line 163
    :cond_2
    :goto_0
    if-eqz v8, :cond_3

    .line 164
    .line 165
    const-string v0, "USB not ready"

    .line 166
    .line 167
    invoke-interface {v8, v0}, LZ6/d;->onFailed(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    :cond_3
    return-void
.end method

.method public n0(BILZ6/d;)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    if-gez p2, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 p2, 0x4

    .line 7
    new-array p2, p2, [B

    .line 8
    .line 9
    fill-array-data p2, :array_0

    .line 10
    .line 11
    .line 12
    new-array v2, v0, [B

    .line 13
    .line 14
    aput-byte v0, v2, v1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    aput-byte p1, v2, v0

    .line 18
    .line 19
    new-instance v0, LZ6/n$A;

    .line 20
    .line 21
    invoke-direct {v0, p0, p3, p1}, LZ6/n$A;-><init>(LZ6/n;LZ6/d;B)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x5

    .line 25
    invoke-virtual {p0, p1, p2, v2, v0}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public n1([B[B[BLZ6/q;)V
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/hiby/music/sdk/util/ByteUtil;->byteToInt([B)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    new-instance v0, LZ6/n$m;

    .line 6
    .line 7
    invoke-direct {v0, p0, p4}, LZ6/n$m;-><init>(LZ6/n;LZ6/q;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, p3, v0}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public o0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o1(ILZ6/d;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    and-int/lit16 p1, p1, 0xff

    .line 9
    .line 10
    int-to-byte p1, p1

    .line 11
    const/4 v2, 0x1

    .line 12
    new-array v2, v2, [B

    .line 13
    .line 14
    aput-byte p1, v2, v0

    .line 15
    .line 16
    new-instance p1, LZ6/n$j;

    .line 17
    .line 18
    invoke-direct {p1, p0, p2}, LZ6/n$j;-><init>(LZ6/n;LZ6/d;)V

    .line 19
    .line 20
    .line 21
    const/4 p2, 0x5

    .line 22
    invoke-virtual {p0, p2, v1, v2, p1}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :array_0
    .array-data 1
        0x9t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public onUsbHidDeviceAttached(Landroid/hardware/usb/UsbDevice;)V
    .locals 1

    .line 1
    iput-object p1, p0, LZ6/n;->c:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    iget-object p1, p0, LZ6/n;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 7
    .line 8
    .line 9
    const-string p1, "2.0"

    .line 10
    .line 11
    iput-object p1, p0, LZ6/n;->y:Ljava/lang/String;

    .line 12
    .line 13
    iput-boolean v0, p0, LZ6/n;->z:Z

    .line 14
    .line 15
    return-void
.end method

.method public onUsbdDeviceDetached()V
    .locals 2

    .line 1
    iget-object v0, p0, LZ6/n;->m:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LZ6/n;->g1()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LZ6/n;->c0()V

    .line 11
    .line 12
    .line 13
    iput-boolean v1, p0, LZ6/n;->H:Z

    .line 14
    .line 15
    iput-boolean v1, p0, LZ6/n;->z:Z

    .line 16
    .line 17
    return-void
.end method

.method public p0(LZ6/d;)V
    .locals 2

    .line 1
    new-instance v0, LZ6/n$C;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LZ6/n$C;-><init>(LZ6/n;LZ6/d;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x5

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, p1, v1, v0}, LZ6/n;->n0(BILZ6/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public p1(LZ6/q;LZ6/q;)V
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, p1, p2, v0}, LZ6/n;->q1(LZ6/q;LZ6/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public q0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n;->C:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final q1(LZ6/q;LZ6/q;I)V
    .locals 10

    .line 1
    iget-object v0, p0, LZ6/n;->M:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const-string v1, "UsbHidDeviceManager"

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    const-string p2, "sendImageData() cancelled, not transfering"

    .line 12
    .line 13
    invoke-static {v1, p2}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const-string p2, "transfer cancelled"

    .line 19
    .line 20
    invoke-interface {p1, p2}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :cond_1
    iget-object v0, p0, LZ6/n;->O:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eq p3, v0, :cond_2

    .line 31
    .line 32
    const-string p1, "sendImageData() cancelled, transfer generation changed"

    .line 33
    .line 34
    invoke-static {v1, p1}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    iget-object v0, p0, LZ6/n;->I:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_4

    .line 45
    .line 46
    const-string p2, "sendImageData() imageTransferId is 0, transfer already reset"

    .line 47
    .line 48
    invoke-static {v1, p2}, Lcom/hiby/music/sdk/util/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    const-string p2, "imageTransferId is 0"

    .line 54
    .line 55
    invoke-interface {p1, p2}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :cond_3
    return-void

    .line 59
    :cond_4
    iget-object v4, p0, LZ6/n;->K:[B

    .line 60
    .line 61
    iget-object v0, p0, LZ6/n;->L:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v4, :cond_7

    .line 68
    .line 69
    mul-int/lit8 v2, v0, 0x34

    .line 70
    .line 71
    array-length v3, v4

    .line 72
    if-lt v2, v3, :cond_5

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_5
    const/16 v3, 0x37

    .line 76
    .line 77
    new-array v7, v3, [B

    .line 78
    .line 79
    iget-object v3, p0, LZ6/n;->I:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    and-int/lit16 v3, v3, 0xff

    .line 86
    .line 87
    int-to-byte v3, v3

    .line 88
    const/4 v5, 0x0

    .line 89
    aput-byte v3, v7, v5

    .line 90
    .line 91
    and-int/lit16 v3, v0, 0xff

    .line 92
    .line 93
    int-to-byte v3, v3

    .line 94
    const/4 v5, 0x1

    .line 95
    aput-byte v3, v7, v5

    .line 96
    .line 97
    shr-int/lit8 v3, v0, 0x8

    .line 98
    .line 99
    and-int/lit16 v3, v3, 0xff

    .line 100
    .line 101
    int-to-byte v3, v3

    .line 102
    const/4 v5, 0x2

    .line 103
    aput-byte v3, v7, v5

    .line 104
    .line 105
    array-length v3, v4

    .line 106
    sub-int/2addr v3, v2

    .line 107
    const/16 v5, 0x34

    .line 108
    .line 109
    invoke-static {v5, v3}, Ljava/lang/Math;->min(II)I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    const/4 v6, 0x3

    .line 114
    invoke-static {v4, v2, v7, v6, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 115
    .line 116
    .line 117
    if-eqz v0, :cond_6

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_6
    new-instance v2, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    const-string v3, "sendImageData() imageTransferId:"

    .line 126
    .line 127
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    iget-object v3, p0, LZ6/n;->I:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 131
    .line 132
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v3, ", idx:"

    .line 136
    .line 137
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :goto_0
    const/4 v0, 0x4

    .line 151
    new-array v8, v0, [B

    .line 152
    .line 153
    fill-array-data v8, :array_0

    .line 154
    .line 155
    .line 156
    new-instance v9, LZ6/n$L;

    .line 157
    .line 158
    move-object v0, v9

    .line 159
    move-object v1, p0

    .line 160
    move v2, p3

    .line 161
    move-object v3, p1

    .line 162
    move-object v6, p2

    .line 163
    invoke-direct/range {v0 .. v6}, LZ6/n$L;-><init>(LZ6/n;ILZ6/q;[BILZ6/q;)V

    .line 164
    .line 165
    .line 166
    const/4 p1, 0x5

    .line 167
    invoke-virtual {p0, p1, v8, v7, v9}, LZ6/n;->U1(I[B[BLZ6/q;)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_7
    :goto_1
    invoke-virtual {p0}, LZ6/n;->g1()V

    .line 172
    .line 173
    .line 174
    if-eqz p1, :cond_8

    .line 175
    .line 176
    const-string p2, "imageTransferData invalid"

    .line 177
    .line 178
    invoke-interface {p1, p2}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    :cond_8
    return-void

    .line 182
    nop

    .line 183
    :array_0
    .array-data 1
        0x24t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public r0(LZ6/d;)V
    .locals 2

    .line 1
    new-instance v0, LZ6/n$D;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LZ6/n$D;-><init>(LZ6/n;LZ6/d;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x6

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, p1, v1, v0}, LZ6/n;->n0(BILZ6/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final r1(I[BIIILZ6/q;)V
    .locals 12

    .line 1
    move-object v6, p2

    .line 2
    move v7, p3

    .line 3
    move/from16 v3, p4

    .line 4
    .line 5
    move/from16 v2, p5

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    const/4 v8, 0x5

    .line 9
    if-lt v2, v3, :cond_0

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "setSongInfo all "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, " chunks sent successfully"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "UsbHidDeviceManager"

    .line 34
    .line 35
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    mul-int v1, v2, v7

    .line 40
    .line 41
    array-length v4, v6

    .line 42
    sub-int/2addr v4, v1

    .line 43
    invoke-static {p3, v4}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    add-int/lit8 v5, v7, 0x5

    .line 48
    .line 49
    new-array v9, v5, [B

    .line 50
    .line 51
    invoke-static {p2, v1, v9, v8, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 52
    .line 53
    .line 54
    move v5, p1

    .line 55
    int-to-byte v4, v5

    .line 56
    const/4 v10, 0x0

    .line 57
    aput-byte v4, v9, v10

    .line 58
    .line 59
    array-length v4, v6

    .line 60
    and-int/lit16 v4, v4, 0xff

    .line 61
    .line 62
    int-to-byte v4, v4

    .line 63
    const/4 v10, 0x1

    .line 64
    aput-byte v4, v9, v10

    .line 65
    .line 66
    array-length v4, v6

    .line 67
    shr-int/lit8 v4, v4, 0x8

    .line 68
    .line 69
    and-int/lit16 v4, v4, 0xff

    .line 70
    .line 71
    int-to-byte v4, v4

    .line 72
    const/4 v10, 0x2

    .line 73
    aput-byte v4, v9, v10

    .line 74
    .line 75
    and-int/lit16 v4, v1, 0xff

    .line 76
    .line 77
    int-to-byte v4, v4

    .line 78
    const/4 v10, 0x3

    .line 79
    aput-byte v4, v9, v10

    .line 80
    .line 81
    shr-int/lit8 v1, v1, 0x8

    .line 82
    .line 83
    and-int/lit16 v1, v1, 0xff

    .line 84
    .line 85
    int-to-byte v1, v1

    .line 86
    aput-byte v1, v9, v0

    .line 87
    .line 88
    new-array v10, v0, [B

    .line 89
    .line 90
    fill-array-data v10, :array_0

    .line 91
    .line 92
    .line 93
    new-instance v11, LZ6/n$H;

    .line 94
    .line 95
    move-object v0, v11

    .line 96
    move-object v1, p0

    .line 97
    move/from16 v2, p5

    .line 98
    .line 99
    move/from16 v3, p4

    .line 100
    .line 101
    move-object/from16 v4, p6

    .line 102
    .line 103
    move-object v6, p2

    .line 104
    move v7, p3

    .line 105
    invoke-direct/range {v0 .. v7}, LZ6/n$H;-><init>(LZ6/n;IILZ6/q;I[BI)V

    .line 106
    .line 107
    .line 108
    move-object v0, p0

    .line 109
    invoke-virtual {p0, v8, v10, v9, v11}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :array_0
    .array-data 1
        0x21t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public s0(LZ6/d;)V
    .locals 2

    .line 1
    new-instance v0, LZ6/n$B;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LZ6/n$B;-><init>(LZ6/n;LZ6/d;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x3

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, p1, v1, v0}, LZ6/n;->n0(BILZ6/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public s1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LZ6/n;->Y:Z

    .line 2
    .line 3
    return-void
.end method

.method public setOnCoverRequestListener(LZ6/n$V;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ6/n;->n:LZ6/n$V;

    .line 2
    .line 3
    return-void
.end method

.method public t0(ILZ6/d;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-gez p1, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    const/4 v1, 0x4

    .line 6
    new-array v1, v1, [B

    .line 7
    .line 8
    fill-array-data v1, :array_0

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    new-array v2, v2, [B

    .line 13
    .line 14
    aput-byte v0, v2, v0

    .line 15
    .line 16
    invoke-virtual {p0}, LZ6/n;->P0()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v3, 0x5

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    new-instance v0, LZ6/n$d;

    .line 24
    .line 25
    invoke-direct {v0, p0, p2, p1}, LZ6/n$d;-><init>(LZ6/n;LZ6/d;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v3, v1, v2, v0}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    new-instance p1, LZ6/n$e;

    .line 33
    .line 34
    invoke-direct {p1, p0, p2}, LZ6/n$e;-><init>(LZ6/n;LZ6/d;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v3, v1, v2, p1}, LZ6/n;->Q1(I[B[BLZ6/d;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :array_0
    .array-data 1
        0xbt
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public t1(ILZ6/q;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    int-to-byte p1, p1

    .line 9
    const/4 v2, 0x1

    .line 10
    new-array v2, v2, [B

    .line 11
    .line 12
    aput-byte p1, v2, v0

    .line 13
    .line 14
    new-instance p1, LZ6/n$s;

    .line 15
    .line 16
    invoke-direct {p1, p0, p2}, LZ6/n$s;-><init>(LZ6/n;LZ6/q;)V

    .line 17
    .line 18
    .line 19
    const/4 p2, 0x5

    .line 20
    invoke-virtual {p0, p2, v1, v2, p1}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :array_0
    .array-data 1
        0x10t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public u0(LZ6/d;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, LZ6/n;->t0(ILZ6/d;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public u1(ILZ6/q;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    int-to-byte p1, p1

    .line 9
    const/4 v2, 0x1

    .line 10
    new-array v2, v2, [B

    .line 11
    .line 12
    aput-byte p1, v2, v0

    .line 13
    .line 14
    invoke-virtual {p0}, LZ6/n;->P0()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v0, 0x5

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    new-instance p1, LZ6/n$u;

    .line 22
    .line 23
    invoke-direct {p1, p0, p2}, LZ6/n$u;-><init>(LZ6/n;LZ6/q;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0, v1, v2, p1}, LZ6/n;->Q1(I[B[BLZ6/d;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance p1, LZ6/n$w;

    .line 31
    .line 32
    invoke-direct {p1, p0, p2}, LZ6/n$w;-><init>(LZ6/n;LZ6/q;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, v1, v2, p1}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :array_0
    .array-data 1
        0x11t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public v0()J
    .locals 2

    .line 1
    iget-wide v0, p0, LZ6/n;->x:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public v1(IIIIIILZ6/q;)V
    .locals 4

    .line 1
    const/16 v0, 0x19

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    aput-byte v1, v0, v2

    .line 8
    .line 9
    invoke-static {p1}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    array-length v1, p1

    .line 14
    const/4 v3, 0x1

    .line 15
    invoke-static {p1, v2, v0, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 16
    .line 17
    .line 18
    array-length p1, p1

    .line 19
    add-int/2addr v3, p1

    .line 20
    invoke-static {p2}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    array-length p2, p1

    .line 25
    invoke-static {p1, v2, v0, v3, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    array-length p1, p1

    .line 29
    add-int/2addr v3, p1

    .line 30
    invoke-static {p3}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    array-length p2, p1

    .line 35
    invoke-static {p1, v2, v0, v3, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 36
    .line 37
    .line 38
    array-length p1, p1

    .line 39
    add-int/2addr v3, p1

    .line 40
    invoke-static {p4}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    array-length p2, p1

    .line 45
    invoke-static {p1, v2, v0, v3, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 46
    .line 47
    .line 48
    array-length p1, p1

    .line 49
    add-int/2addr v3, p1

    .line 50
    invoke-static {p5}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    array-length p2, p1

    .line 55
    invoke-static {p1, v2, v0, v3, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 56
    .line 57
    .line 58
    array-length p1, p1

    .line 59
    add-int/2addr v3, p1

    .line 60
    invoke-static {p6}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    array-length p2, p1

    .line 65
    invoke-static {p1, v2, v0, v3, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 66
    .line 67
    .line 68
    const/4 p1, 0x4

    .line 69
    new-array p1, p1, [B

    .line 70
    .line 71
    fill-array-data p1, :array_0

    .line 72
    .line 73
    .line 74
    new-instance p2, LZ6/n$i;

    .line 75
    .line 76
    invoke-direct {p2, p0, p7}, LZ6/n$i;-><init>(LZ6/n;LZ6/q;)V

    .line 77
    .line 78
    .line 79
    const/4 p3, 0x5

    .line 80
    invoke-virtual {p0, p3, p1, v0, p2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    nop

    .line 85
    :array_0
    .array-data 1
        0x7t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public w0()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LZ6/n;->w:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public w1(ILZ6/q;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    and-int/lit16 p1, p1, 0xff

    .line 9
    .line 10
    int-to-byte p1, p1

    .line 11
    const/4 v2, 0x2

    .line 12
    new-array v2, v2, [B

    .line 13
    .line 14
    const/4 v3, 0x3

    .line 15
    aput-byte v3, v2, v0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    aput-byte p1, v2, v0

    .line 19
    .line 20
    new-instance p1, LZ6/n$g;

    .line 21
    .line 22
    invoke-direct {p1, p0, p2}, LZ6/n$g;-><init>(LZ6/n;LZ6/q;)V

    .line 23
    .line 24
    .line 25
    const/4 p2, 0x5

    .line 26
    invoke-virtual {p0, p2, v1, v2, p1}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :array_0
    .array-data 1
        0x7t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public x1(ILZ6/q;)V
    .locals 5

    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v1, v0, [B

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    aput-byte v3, v1, v2

    .line 7
    .line 8
    invoke-static {p1}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    array-length v4, p1

    .line 13
    invoke-static {p1, v2, v1, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x4

    .line 17
    new-array p1, p1, [B

    .line 18
    .line 19
    fill-array-data p1, :array_0

    .line 20
    .line 21
    .line 22
    new-instance v2, LZ6/n$h;

    .line 23
    .line 24
    invoke-direct {v2, p0, p2}, LZ6/n$h;-><init>(LZ6/n;LZ6/q;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0, p1, v1, v2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :array_0
    .array-data 1
        0x7t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public y0(LZ6/d;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    new-array v0, v0, [B

    .line 9
    .line 10
    new-instance v2, LZ6/n$t;

    .line 11
    .line 12
    invoke-direct {v2, p0, p1}, LZ6/n$t;-><init>(LZ6/n;LZ6/d;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x5

    .line 16
    invoke-virtual {p0, p1, v1, v0, v2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    :array_0
    .array-data 1
        0xat
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public y1(IILZ6/q;)V
    .locals 5

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    invoke-static {p1}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    array-length v2, v1

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v1, v3, v0, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 12
    .line 13
    .line 14
    array-length v1, v1

    .line 15
    invoke-static {p2}, Lcom/hiby/music/sdk/util/ByteUtil;->intToBytesLittle(I)[B

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    array-length v4, v2

    .line 20
    invoke-static {v2, v3, v0, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    new-instance v1, LZ6/n$W;

    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    new-array v2, v2, [B

    .line 27
    .line 28
    fill-array-data v2, :array_0

    .line 29
    .line 30
    .line 31
    new-instance v3, LZ6/n$I;

    .line 32
    .line 33
    invoke-direct {v3, p0, p3, p1, p2}, LZ6/n$I;-><init>(LZ6/n;LZ6/q;II)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x5

    .line 37
    invoke-direct {v1, p1, v2, v0, v3}, LZ6/n$W;-><init>(I[B[BLZ6/q;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v1}, LZ6/n;->j0(LZ6/n$W;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    nop

    .line 45
    :array_0
    .array-data 1
        0x22t
        0x0t
        0x0t
        0x10t
    .end array-data
.end method

.method public z0(LZ6/d;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    new-array v0, v0, [B

    .line 9
    .line 10
    new-instance v2, LZ6/n$x;

    .line 11
    .line 12
    invoke-direct {v2, p0, p1}, LZ6/n$x;-><init>(LZ6/n;LZ6/d;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x5

    .line 16
    invoke-virtual {p0, p1, v1, v0, v2}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    nop

    :array_0
    .array-data 1
        0xat
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public z1(ILZ6/q;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x4

    .line 3
    new-array v1, v1, [B

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x3

    .line 10
    new-array v3, v3, [B

    .line 11
    .line 12
    fill-array-data v3, :array_1

    .line 13
    .line 14
    .line 15
    aget-byte p1, v3, p1

    .line 16
    .line 17
    new-array v2, v2, [B

    .line 18
    .line 19
    aput-byte p1, v2, v0

    .line 20
    .line 21
    new-instance p1, LZ6/n$o;

    .line 22
    .line 23
    invoke-direct {p1, p0, p2}, LZ6/n$o;-><init>(LZ6/n;LZ6/q;)V

    .line 24
    .line 25
    .line 26
    const/4 p2, 0x5

    .line 27
    invoke-virtual {p0, p2, v1, v2, p1}, LZ6/n;->T1(I[B[BLZ6/q;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :array_0
    .array-data 1
        0xft
        0x0t
        0x0t
        0x10t
    .end array-data

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    :array_1
    .array-data 1
        0x0t
        0x1t
        0x2t
    .end array-data
.end method
