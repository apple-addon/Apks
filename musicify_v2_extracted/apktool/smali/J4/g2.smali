.class public final synthetic LJ4/g2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LT1/c$c;


# instance fields
.field public final synthetic a:LJ4/o2;

.field public final synthetic b:LJ4/q2;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(LJ4/o2;LJ4/q2;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/g2;->a:LJ4/o2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/g2;->b:LJ4/q2;

    .line 7
    .line 8
    iput-boolean p3, p0, LJ4/g2;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final g(LT1/c$a;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v1, p0, LJ4/g2;->a:LJ4/o2;

    .line 2
    .line 3
    iget-object v0, v1, LJ4/o2;->a:LJ4/k3;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/g2;->b:LJ4/q2;

    .line 6
    .line 7
    invoke-virtual {v0, v2}, LJ4/k3;->e(LJ4/q2;)Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x1

    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1, v2}, LJ4/o2;->e(LJ4/q2;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    :cond_0
    move-object v6, p1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget v0, v1, LJ4/o2;->k:I

    .line 23
    .line 24
    add-int/2addr v0, v4

    .line 25
    iput v0, v1, LJ4/o2;->k:I

    .line 26
    .line 27
    invoke-virtual {v1, v2}, LJ4/o2;->c(LJ4/q2;)LJ4/B;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, LJ4/B;->r0()V

    .line 35
    .line 36
    .line 37
    iget-object v3, v3, LJ4/B;->c:LJ4/B$b;

    .line 38
    .line 39
    invoke-interface {v3}, LJ4/B$b;->k()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    invoke-interface {v3}, LJ4/B$b;->o0()LUf/E;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    sget-object v3, LUf/E;->b:LUf/E$b;

    .line 51
    .line 52
    sget-object v3, LUf/l0;->e:LUf/l0;

    .line 53
    .line 54
    :goto_0
    new-instance v4, LJ4/j2;

    .line 55
    .line 56
    invoke-direct {v4, v1, v0, v2}, LJ4/j2;-><init>(LJ4/o2;ILJ4/q2;)V

    .line 57
    .line 58
    .line 59
    new-instance v7, Landroid/os/Handler;

    .line 60
    .line 61
    invoke-virtual {v2}, LJ4/q2;->c()Lz3/F;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v0}, Lz3/F;->getApplicationLooper()Landroid/os/Looper;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-direct {v7, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 70
    .line 71
    .line 72
    new-instance v0, LJ4/k2;

    .line 73
    .line 74
    iget-boolean v5, p0, LJ4/g2;->c:Z

    .line 75
    .line 76
    move-object v6, p1

    .line 77
    invoke-direct/range {v0 .. v6}, LJ4/k2;-><init>(LJ4/o2;LJ4/q2;LUf/E;LJ4/j2;ZLT1/c$a;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v7, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 81
    .line 82
    .line 83
    const-string p0, "notificationUpdated"

    .line 84
    .line 85
    return-object p0

    .line 86
    :goto_1
    sget p0, LC3/d0;->a:I

    .line 87
    .line 88
    invoke-virtual {v0, v4}, Landroid/app/Service;->stopForeground(I)V

    .line 89
    .line 90
    .line 91
    iget-object p0, v1, LJ4/o2;->l:LJ4/c2;

    .line 92
    .line 93
    const/4 p1, 0x0

    .line 94
    if-eqz p0, :cond_3

    .line 95
    .line 96
    iget-object p0, v1, LJ4/o2;->c:Landroid/app/NotificationManager;

    .line 97
    .line 98
    const/16 v0, 0x3e9

    .line 99
    .line 100
    invoke-virtual {p0, v0}, Landroid/app/NotificationManager;->cancel(I)V

    .line 101
    .line 102
    .line 103
    iget p0, v1, LJ4/o2;->k:I

    .line 104
    .line 105
    add-int/2addr p0, v4

    .line 106
    iput p0, v1, LJ4/o2;->k:I

    .line 107
    .line 108
    iput-object p1, v1, LJ4/o2;->l:LJ4/c2;

    .line 109
    .line 110
    :cond_3
    invoke-virtual {v6, p1}, LT1/c$a;->a(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    const-string p0, "notificationRemoved"

    .line 114
    .line 115
    return-object p0
.end method
