.class public final Lׅ/wz0;
.super Landroid/os/Handler;
.source "_"


# static fields
.field public static final x:I

.field public static final y:I


# instance fields
.field public final A:Lׅ/vz0;

.field public final B:Lׅ/ch;

.field public X:Z

.field public volatile А:I

.field public В:Z

.field public final Х:Lׅ/g7;

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0xdac

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v0, 0x1388

    .line 11
    .line 12
    :goto_0
    sput v0, Lׅ/wz0;->x:I

    .line 13
    .line 14
    div-int/lit16 v0, v0, 0x1f4

    .line 15
    .line 16
    sput v0, Lׅ/wz0;->y:I

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/player/PlayerService;Landroid/os/Looper;Landroid/media/AudioManager;Lׅ/vz0;Z)V
    .locals 1

    .line 1
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 2
    .line 3
    .line 4
    const/4 p2, -0x1

    .line 5
    iput p2, p0, Lׅ/wz0;->А:I

    .line 6
    .line 7
    iput-object p4, p0, Lׅ/wz0;->A:Lׅ/vz0;

    .line 8
    .line 9
    iput-boolean p5, p0, Lׅ/wz0;->X:Z

    .line 10
    .line 11
    new-instance p2, Lׅ/u0;

    .line 12
    .line 13
    const/4 p4, 0x1

    .line 14
    invoke-direct {p2, p4, p0}, Lׅ/u0;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    sget p5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v0, 0x22

    .line 24
    .line 25
    if-lt p5, v0, :cond_0

    .line 26
    .line 27
    new-instance p5, Lׅ/q31;

    .line 28
    .line 29
    invoke-direct {p5, p4, p2}, Lׅ/q31;-><init>(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p5, Lׅ/eh;

    .line 34
    .line 35
    invoke-direct {p5, p4, p2}, Lׅ/eh;-><init>(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iput-object p5, p0, Lׅ/wz0;->B:Lׅ/ch;

    .line 39
    .line 40
    new-instance p2, Lׅ/g7;

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {p2, p1, p3, p5}, Lׅ/g7;-><init>(Landroid/content/Context;Landroid/media/AudioManager;Lׅ/ch;)V

    .line 47
    .line 48
    .line 49
    iput-object p2, p0, Lׅ/wz0;->Х:Lׅ/g7;

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final A(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lׅ/wz0;->X:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lׅ/wz0;->А()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p1, p0, Lׅ/wz0;->B:Lׅ/ch;

    .line 10
    .line 11
    invoke-interface {p1}, Lׅ/ch;->B()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_3

    .line 16
    .line 17
    invoke-interface {p1}, Lׅ/ch;->В()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-interface {p1}, Lׅ/ch;->A()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_2

    .line 29
    .line 30
    invoke-interface {p1}, Lׅ/ch;->х()Z

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void

    .line 34
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lׅ/wz0;->А()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final B()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/wz0;->Х:Lׅ/g7;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/g7;->А()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lׅ/wz0;->В:Z

    .line 8
    .line 9
    iput v0, p0, Lׅ/wz0;->х:I

    .line 10
    .line 11
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 4

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_b

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_3

    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lׅ/wz0;->B:Lׅ/ch;

    .line 12
    .line 13
    invoke-interface {p1}, Lׅ/ch;->B()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    :try_start_0
    iget-object p1, p0, Lׅ/wz0;->Х:Lׅ/g7;

    .line 20
    .line 21
    invoke-virtual {p1}, Lׅ/g7;->х()I

    .line 22
    .line 23
    .line 24
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v1, 0x0

    .line 32
    const-string v2, "PSAbsVolWatcher"

    .line 33
    .line 34
    invoke-static {v2, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 35
    .line 36
    .line 37
    :cond_1
    const/4 p1, -0x1

    .line 38
    :goto_0
    iget v1, p0, Lׅ/wz0;->А:I

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    if-eq p1, v1, :cond_3

    .line 42
    .line 43
    iput p1, p0, Lׅ/wz0;->А:I

    .line 44
    .line 45
    iget-object v1, p0, Lׅ/wz0;->A:Lׅ/vz0;

    .line 46
    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    iget-object v1, v1, Lׅ/vz0;->В:Lׅ/yx;

    .line 50
    .line 51
    iget-object v3, v1, Lׅ/yx;->B:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v3, Lׅ/s01;

    .line 54
    .line 55
    iget-object v1, v1, Lׅ/yx;->A:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, Lׅ/j11;

    .line 58
    .line 59
    iget v1, v1, Lׅ/j11;->Х:I

    .line 60
    .line 61
    if-nez v1, :cond_2

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    const/4 v1, 0x0

    .line 66
    :goto_1
    xor-int/2addr v1, v0

    .line 67
    invoke-virtual {v3, p1, v1}, Lׅ/s01;->К(IZ)V

    .line 68
    .line 69
    .line 70
    :cond_3
    iget v1, p0, Lׅ/wz0;->х:I

    .line 71
    .line 72
    if-lez v1, :cond_a

    .line 73
    .line 74
    const/4 v1, -0x3

    .line 75
    if-ne p1, v1, :cond_4

    .line 76
    .line 77
    const/4 v2, 0x1

    .line 78
    :cond_4
    if-eq p1, v0, :cond_8

    .line 79
    .line 80
    if-eqz v2, :cond_5

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_5
    if-nez p1, :cond_7

    .line 84
    .line 85
    iget-boolean p1, p0, Lׅ/wz0;->В:Z

    .line 86
    .line 87
    if-eqz p1, :cond_6

    .line 88
    .line 89
    invoke-virtual {p0}, Lׅ/wz0;->B()V

    .line 90
    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_6
    invoke-virtual {p0}, Lׅ/wz0;->В()V

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_7
    invoke-virtual {p0}, Lׅ/wz0;->В()V

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_8
    :goto_2
    iput-boolean v0, p0, Lׅ/wz0;->В:Z

    .line 102
    .line 103
    if-nez v2, :cond_9

    .line 104
    .line 105
    invoke-virtual {p0}, Lׅ/wz0;->В()V

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_9
    invoke-virtual {p0}, Lׅ/wz0;->B()V

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_a
    invoke-virtual {p0}, Lׅ/wz0;->B()V

    .line 114
    .line 115
    .line 116
    :goto_3
    return-void

    .line 117
    :cond_b
    invoke-virtual {p0}, Lׅ/wz0;->А()V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public final А()V
    .locals 7

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 3
    .line 4
    .line 5
    iget-boolean v1, p0, Lׅ/wz0;->X:Z

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    sget-wide v1, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->А:J

    .line 10
    .line 11
    const-wide/16 v3, 0x0

    .line 12
    .line 13
    sget v5, Lׅ/wz0;->x:I

    .line 14
    .line 15
    cmp-long v6, v1, v3

    .line 16
    .line 17
    if-eqz v6, :cond_0

    .line 18
    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    sget-wide v3, Lcom/maxmpz/audioplayer/player/bt/BTReceiver;->А:J

    .line 24
    .line 25
    sub-long/2addr v1, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    int-to-long v1, v5

    .line 28
    :goto_0
    int-to-long v3, v5

    .line 29
    cmp-long v5, v1, v3

    .line 30
    .line 31
    if-gtz v5, :cond_1

    .line 32
    .line 33
    long-to-int v2, v1

    .line 34
    add-int/lit16 v2, v2, 0xfa

    .line 35
    .line 36
    div-int/lit16 v2, v2, 0x1f4

    .line 37
    .line 38
    sget v1, Lׅ/wz0;->y:I

    .line 39
    .line 40
    invoke-static {v2, v0, v1}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/4 v1, 0x2

    .line 46
    :goto_1
    iput v1, p0, Lׅ/wz0;->х:I

    .line 47
    .line 48
    add-int/lit8 v1, v1, -0x1

    .line 49
    .line 50
    const/4 v2, 0x7

    .line 51
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 52
    .line 53
    .line 54
    const-wide/16 v1, 0x1f4

    .line 55
    .line 56
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public final В()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/wz0;->х:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Lׅ/wz0;->х:I

    .line 6
    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    const-wide/16 v1, 0x1f4

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1, v2}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lׅ/wz0;->B()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
