.class public LZ6/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZ6/e$d;
    }
.end annotation


# static fields
.field public static final A:I = 0x7

.field public static final B:I = 0x8

.field public static final C:I = 0x9

.field public static final D:I = 0xa

.field public static final E:I = 0xb

.field public static final F:I = 0xd

.field public static final G:I = 0xe

.field public static final H:I = 0xf

.field public static final I:I = 0x10

.field public static final J:I = 0x11

.field public static final K:I = 0x12

.field public static final L:I = 0xdc

.field public static final M:I = 0xe0

.field public static final N:I = 0xef

.field public static final O:I = 0xfe

.field public static final P:I = 0xff

.field public static final Q:I = 0x0

.field public static final R:I = 0x1

.field public static final S:I = 0x2

.field public static final T:I = 0x3

.field public static final U:I = 0x0

.field public static final V:I = 0x1

.field public static final W:I = 0x3

.field public static final X:I = 0x5

.field public static final Y:I = 0x6

.field public static final Z:I = 0x7

.field public static final a0:I = 0x8

.field public static final b0:I = 0x9

.field public static final c:Ljava/lang/String; = "UsbHIdInterfanceManager"

.field public static final c0:I = 0x1

.field public static d:Z = false

.field public static final d0:I = 0x9

.field public static final e:B = 0x1t

.field public static final e0:I = 0x2

.field public static final f:B = 0x2t

.field public static final f0:I = 0x3

.field public static final g:B = 0x3t

.field public static final g0:I = 0xa

.field public static final h:B = 0x4t

.field public static final h0:I = 0xb

.field public static final i:B = 0x5t

.field public static final i0:I = 0x21

.field public static final j:B = 0xbt

.field public static final j0:I = 0xa1

.field public static final k:B = 0xft

.field public static final k0:I = 0x1

.field public static final l:B = 0x10t

.field public static final l0:I = 0x2

.field public static final m:B = 0x21t

.field public static final m0:I = 0x3

.field public static final n:B = 0x22t

.field public static volatile n0:LZ6/e; = null

.field public static final o:B = 0x23t

.field public static final p:B = 0x24t

.field public static final q:B = 0x25t

.field public static final r:B = 0x29t

.field public static final s:B = 0x2at

.field public static final t:B = 0x30t

.field public static final u:I = 0x0

.field public static final v:I = 0x1

.field public static final w:I = 0x2

.field public static final x:I = 0x3

.field public static final y:I = 0x5

.field public static final z:I = 0x6


# instance fields
.field public final a:Landroid/hardware/usb/UsbManager;

.field public b:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LZ6/e;->b:Landroid/content/Context;

    .line 9
    .line 10
    const-string v0, "usb"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroid/hardware/usb/UsbManager;

    .line 17
    .line 18
    iput-object p1, p0, LZ6/e;->a:Landroid/hardware/usb/UsbManager;

    .line 19
    .line 20
    return-void
.end method

.method public static synthetic a()Z
    .locals 1

    .line 1
    sget-boolean v0, LZ6/e;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic b(LZ6/e;)Landroid/hardware/usb/UsbManager;
    .locals 0

    .line 1
    iget-object p0, p0, LZ6/e;->a:Landroid/hardware/usb/UsbManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static d(Landroid/content/Context;)LZ6/e;
    .locals 2

    .line 1
    sget-object v0, LZ6/e;->n0:LZ6/e;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, LZ6/e;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LZ6/e;->n0:LZ6/e;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LZ6/e;

    .line 13
    .line 14
    invoke-direct {v1, p0}, LZ6/e;-><init>(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    sput-object v1, LZ6/e;->n0:LZ6/e;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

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
    throw p0

    .line 26
    :cond_1
    :goto_2
    sget-object p0, LZ6/e;->n0:LZ6/e;

    .line 27
    .line 28
    return-object p0
.end method


# virtual methods
.method public final c(Landroid/hardware/usb/UsbDevice;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/hardware/usb/UsbDevice;",
            ")",
            "Ljava/util/List<",
            "Landroid/hardware/usb/UsbInterface;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getInterfaceCount()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ge v1, v2, :cond_2

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/hardware/usb/UsbDevice;->getInterface(I)Landroid/hardware/usb/UsbInterface;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceClass()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v4, 0x3

    .line 25
    if-ne v3, v4, :cond_1

    .line 26
    .line 27
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return-object v0
.end method

.method public e(Landroid/hardware/usb/UsbDevice;LZ6/e$d;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/hardware/usb/UsbDevice;",
            "LZ6/e$d;",
            ")",
            "Lja/B<",
            "LZ6/p;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LZ6/e;->c(Landroid/hardware/usb/UsbDevice;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lja/B;->fromIterable(Ljava/lang/Iterable;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LZ6/e$c;

    .line 18
    .line 19
    invoke-direct {v1, p0, p1}, LZ6/e$c;-><init>(LZ6/e;Landroid/hardware/usb/UsbDevice;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v0, LZ6/e$b;

    .line 27
    .line 28
    invoke-direct {v0, p0}, LZ6/e$b;-><init>(LZ6/e;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v0, LZ6/e$a;

    .line 36
    .line 37
    invoke-direct {v0, p0, p2}, LZ6/e$a;-><init>(LZ6/e;LZ6/e$d;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method
