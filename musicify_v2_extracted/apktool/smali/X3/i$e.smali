.class public final LX3/i$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX3/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:LX3/i;


# direct methods
.method public constructor <init>(LX3/i;LO3/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX3/i$e;->a:LX3/i;

    .line 5
    .line 6
    invoke-static {p0}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p2, p0, p1}, LO3/o;->q(LX3/i$e;Landroid/os/Handler;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 7

    .line 1
    iget-object v0, p0, LX3/i$e;->a:LX3/i;

    .line 2
    .line 3
    iget-object v1, v0, LX3/i;->X1:LX3/i$e;

    .line 4
    .line 5
    if-ne p0, v1, :cond_6

    .line 6
    .line 7
    iget-object p0, v0, LO3/u;->p0:LO3/o;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    const-wide v1, 0x7fffffffffffffffL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    cmp-long p0, p1, v1

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-nez p0, :cond_1

    .line 21
    .line 22
    iput-boolean v1, v0, LO3/u;->X0:Z

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    :try_start_0
    invoke-virtual {v0, p1, p2}, LO3/u;->z0(J)V

    .line 26
    .line 27
    .line 28
    iget-object p0, v0, LX3/i;->S1:Lz3/W;

    .line 29
    .line 30
    sget-object v2, Lz3/W;->d:Lz3/W;

    .line 31
    .line 32
    invoke-virtual {p0, v2}, Lz3/W;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2
    :try_end_0
    .catch LI3/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    iget-object v3, v0, LX3/i;->m1:LX3/I;

    .line 37
    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    :try_start_1
    iget-object v2, v0, LX3/i;->T1:Lz3/W;

    .line 41
    .line 42
    invoke-virtual {p0, v2}, Lz3/W;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_2

    .line 47
    .line 48
    iput-object p0, v0, LX3/i;->T1:Lz3/W;

    .line 49
    .line 50
    invoke-virtual {v3, p0}, LX3/I;->a(Lz3/W;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object p0, v0, LO3/u;->Z0:LI3/e;

    .line 54
    .line 55
    iget v2, p0, LI3/e;->e:I

    .line 56
    .line 57
    add-int/2addr v2, v1

    .line 58
    iput v2, p0, LI3/e;->e:I

    .line 59
    .line 60
    iget-object p0, v0, LX3/i;->p1:LX3/o;

    .line 61
    .line 62
    iget v2, p0, LX3/o;->e:I

    .line 63
    .line 64
    const/4 v4, 0x3

    .line 65
    if-eq v2, v4, :cond_3

    .line 66
    .line 67
    move v2, v1

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const/4 v2, 0x0

    .line 70
    :goto_0
    iput v4, p0, LX3/o;->e:I

    .line 71
    .line 72
    iget-object v4, p0, LX3/o;->l:LC3/Q;

    .line 73
    .line 74
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 78
    .line 79
    .line 80
    move-result-wide v4

    .line 81
    invoke-static {v4, v5}, LC3/d0;->N(J)J

    .line 82
    .line 83
    .line 84
    move-result-wide v4

    .line 85
    iput-wide v4, p0, LX3/o;->g:J

    .line 86
    .line 87
    if-eqz v2, :cond_5

    .line 88
    .line 89
    iget-object p0, v0, LX3/i;->C1:Landroid/view/Surface;

    .line 90
    .line 91
    if-eqz p0, :cond_5

    .line 92
    .line 93
    iget-object v2, v3, LX3/I;->a:Landroid/os/Handler;

    .line 94
    .line 95
    if-eqz v2, :cond_4

    .line 96
    .line 97
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 98
    .line 99
    .line 100
    move-result-wide v4

    .line 101
    new-instance v6, LX3/A;

    .line 102
    .line 103
    invoke-direct {v6, v3, p0, v4, v5}, LX3/A;-><init>(LX3/I;Ljava/lang/Object;J)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 107
    .line 108
    .line 109
    :cond_4
    iput-boolean v1, v0, LX3/i;->F1:Z

    .line 110
    .line 111
    :cond_5
    invoke-virtual {v0, p1, p2}, LX3/i;->d0(J)V
    :try_end_1
    .catch LI3/k; {:try_start_1 .. :try_end_1} :catch_0

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :catch_0
    move-exception p0

    .line 116
    iput-object p0, v0, LO3/u;->Y0:LI3/k;

    .line 117
    .line 118
    :cond_6
    :goto_1
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 6

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    iget v0, p1, Landroid/os/Message;->arg1:I

    .line 8
    .line 9
    iget p1, p1, Landroid/os/Message;->arg2:I

    .line 10
    .line 11
    sget v1, LC3/d0;->a:I

    .line 12
    .line 13
    int-to-long v0, v0

    .line 14
    const-wide v2, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr v0, v2

    .line 20
    const/16 v4, 0x20

    .line 21
    .line 22
    shl-long/2addr v0, v4

    .line 23
    int-to-long v4, p1

    .line 24
    and-long/2addr v2, v4

    .line 25
    or-long/2addr v0, v2

    .line 26
    invoke-virtual {p0, v0, v1}, LX3/i$e;->a(J)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0
.end method
