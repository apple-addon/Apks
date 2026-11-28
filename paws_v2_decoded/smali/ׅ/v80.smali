.class public abstract Lׅ/v80;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Lׅ/g7;

.field public final B:Ljava/lang/String;

.field public final X:Landroid/os/Looper;

.field public final x:I

.field public final y:Lׅ/qa0;

.field public final А:Lׅ/z4;

.field public final В:Landroid/content/Context;

.field public final Х:Lׅ/y5;

.field public final у:Lׅ/a90;

.field public final х:Lׅ/u5;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/g7;Lׅ/u5;Lׅ/u80;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Null context is not permitted."

    .line 5
    .line 6
    invoke-static {p1, v0}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "Api must not be null."

    .line 10
    .line 11
    invoke-static {p2, v0}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead."

    .line 15
    .line 16
    invoke-static {p4, v0}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "The provided context did not have an application context."

    .line 24
    .line 25
    invoke-static {v0, v1}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lׅ/v80;->В:Landroid/content/Context;

    .line 29
    .line 30
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    const/16 v3, 0x1e

    .line 34
    .line 35
    if-lt v1, v3, :cond_0

    .line 36
    .line 37
    if-lt v1, v3, :cond_0

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/content/Context;->getAttributionTag()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-object v3, v2

    .line 45
    :goto_0
    iput-object v3, p0, Lׅ/v80;->B:Ljava/lang/String;

    .line 46
    .line 47
    const/16 v4, 0x1f

    .line 48
    .line 49
    if-lt v1, v4, :cond_1

    .line 50
    .line 51
    new-instance v2, Lׅ/z4;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/content/Context;->getAttributionSource()Landroid/content/AttributionSource;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const/16 v1, 0xa

    .line 58
    .line 59
    invoke-direct {v2, v1, p1}, Lׅ/z4;-><init>(ILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    iput-object v2, p0, Lׅ/v80;->А:Lׅ/z4;

    .line 63
    .line 64
    iput-object p2, p0, Lׅ/v80;->A:Lׅ/g7;

    .line 65
    .line 66
    iput-object p3, p0, Lׅ/v80;->х:Lׅ/u5;

    .line 67
    .line 68
    iget-object p1, p4, Lׅ/u80;->B:Landroid/os/Looper;

    .line 69
    .line 70
    iput-object p1, p0, Lׅ/v80;->X:Landroid/os/Looper;

    .line 71
    .line 72
    new-instance p1, Lׅ/y5;

    .line 73
    .line 74
    invoke-direct {p1, p2, p3, v3}, Lׅ/y5;-><init>(Lׅ/g7;Lׅ/u5;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, Lׅ/v80;->Х:Lׅ/y5;

    .line 78
    .line 79
    new-instance p1, Lׅ/qc2;

    .line 80
    .line 81
    invoke-static {v0}, Lׅ/a90;->A(Landroid/content/Context;)Lׅ/a90;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, Lׅ/v80;->у:Lׅ/a90;

    .line 86
    .line 87
    iget-object p2, p1, Lׅ/a90;->x:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 88
    .line 89
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    iput p2, p0, Lׅ/v80;->x:I

    .line 94
    .line 95
    iget-object p2, p4, Lׅ/u80;->В:Lׅ/qa0;

    .line 96
    .line 97
    iput-object p2, p0, Lׅ/v80;->y:Lׅ/qa0;

    .line 98
    .line 99
    iget-object p1, p1, Lׅ/a90;->Н:Lׅ/fd;

    .line 100
    .line 101
    const/4 p2, 0x7

    .line 102
    invoke-virtual {p1, p2, p0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 107
    .line 108
    .line 109
    return-void
.end method


# virtual methods
.method public final B(Lׅ/af2;)Lׅ/yl0;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/v80;->X:Landroid/os/Looper;

    .line 2
    .line 3
    const-string v1, "Listener must not be null"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "Looper must not be null"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lׅ/vp0;->K(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lׅ/yl0;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v2, Lׅ/fd;

    .line 19
    .line 20
    const/4 v3, 0x6

    .line 21
    invoke-direct {v2, v0, v3}, Lׅ/fd;-><init>(Landroid/os/Looper;I)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lׅ/xl0;

    .line 25
    .line 26
    const-string v2, "castDeviceControllerListenerKey"

    .line 27
    .line 28
    invoke-static {v2}, Lׅ/vp0;->y(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v0, p1}, Lׅ/xl0;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, v1, Lׅ/yl0;->В:Lׅ/xl0;

    .line 35
    .line 36
    return-object v1
.end method

.method public final А(ILׅ/bu1;)Lׅ/ew0;
    .locals 4

    .line 1
    new-instance v0, Lׅ/b02;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/b02;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/v80;->у:Lׅ/a90;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget v2, p2, Lׅ/bu1;->B:I

    .line 12
    .line 13
    invoke-virtual {v1, v0, v2, p0}, Lׅ/a90;->B(Lׅ/b02;ILׅ/v80;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lׅ/fd2;

    .line 17
    .line 18
    iget-object v3, p0, Lׅ/v80;->y:Lׅ/qa0;

    .line 19
    .line 20
    invoke-direct {v2, p1, p2, v0, v3}, Lׅ/fd2;-><init>(ILׅ/bu1;Lׅ/b02;Lׅ/qa0;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, v1, Lׅ/a90;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    new-instance p2, Lׅ/wc2;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    invoke-direct {p2, v2, p1, p0}, Lׅ/wc2;-><init>(Lׅ/vc2;ILׅ/v80;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, v1, Lׅ/a90;->Н:Lׅ/fd;

    .line 35
    .line 36
    const/4 v1, 0x4

    .line 37
    invoke-virtual {p1, v1, p2}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p1, p2}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 42
    .line 43
    .line 44
    iget-object p1, v0, Lׅ/b02;->В:Lׅ/ew0;

    .line 45
    .line 46
    return-object p1
.end method

.method public final В()Lׅ/ls0;
    .locals 4

    .line 1
    new-instance v0, Lׅ/ls0;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/ls0;-><init>(IZ)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 10
    .line 11
    iget-object v2, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Lׅ/i9;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    new-instance v2, Lׅ/i9;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, v3}, Lׅ/i9;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iput-object v2, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 24
    .line 25
    :cond_0
    iget-object v2, v0, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Lׅ/i9;

    .line 28
    .line 29
    invoke-virtual {v2, v1}, Lׅ/i9;->addAll(Ljava/util/Collection;)Z

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lׅ/v80;->В:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iput-object v2, v0, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, v0, Lׅ/ls0;->X:Ljava/lang/Object;

    .line 49
    .line 50
    return-object v0
.end method
