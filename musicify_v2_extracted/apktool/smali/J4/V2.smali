.class public final synthetic LJ4/V2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/V2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/V2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/V2;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LJ4/V2;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/V2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LJ4/V2;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, LK3/x$b;

    .line 11
    .line 12
    iget-object p0, v1, LK3/x$b;->d:LK3/y;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p0, v1, LK3/x$b;->b:LK3/x$a;

    .line 18
    .line 19
    check-cast p0, LK3/E$b;

    .line 20
    .line 21
    iget-object p0, p0, LK3/E$b;->a:LK3/E;

    .line 22
    .line 23
    iget-object p0, p0, LK3/E;->i:LK3/c;

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    check-cast v0, Landroid/media/AudioDeviceInfo;

    .line 28
    .line 29
    iget-object v1, p0, LK3/c;->i:Landroid/media/AudioDeviceInfo;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iput-object v0, p0, LK3/c;->i:Landroid/media/AudioDeviceInfo;

    .line 39
    .line 40
    iget-object v1, p0, LK3/c;->j:Lz3/f;

    .line 41
    .line 42
    invoke-virtual {p0}, LK3/c;->a()LUf/l0;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    sget-object v3, LK3/a;->e:LUf/l0;

    .line 47
    .line 48
    new-instance v3, Landroid/content/IntentFilter;

    .line 49
    .line 50
    const-string v4, "android.media.action.HDMI_AUDIO_PLUG"

    .line 51
    .line 52
    invoke-direct {v3, v4}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object v4, p0, LK3/c;->a:Landroid/content/Context;

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    invoke-virtual {v4, v5, v3}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-static {v4, v3, v1, v0, v2}, LK3/a;->b(Landroid/content/Context;Landroid/content/Intent;Lz3/f;Landroid/media/AudioDeviceInfo;LUf/l0;)LK3/a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0, v0}, LK3/c;->b(LK3/a;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_0
    return-void

    .line 70
    :pswitch_0
    check-cast v1, LJ4/a3;

    .line 71
    .line 72
    check-cast v0, LJ4/n4;

    .line 73
    .line 74
    invoke-virtual {v1, v0}, LJ4/a3;->E(LJ4/n4;)LK4/C;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    iget-object v2, v1, LJ4/a3;->l:LK4/A;

    .line 79
    .line 80
    invoke-virtual {v2, p0}, LK4/A;->b(LK4/C;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, LJ4/n4;->L()Lz3/F$a;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    const/16 v2, 0x11

    .line 88
    .line 89
    invoke-virtual {p0, v2}, Lz3/F$a;->a(I)Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    if-eqz p0, :cond_3

    .line 94
    .line 95
    invoke-virtual {v0}, LJ4/n4;->getCurrentTimeline()Lz3/M;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    sget-object p0, Lz3/M;->a:Lz3/M$a;

    .line 101
    .line 102
    :goto_1
    iget-object v0, v1, LJ4/a3;->h:LJ4/a3$d;

    .line 103
    .line 104
    invoke-virtual {v0, p0}, LJ4/a3$d;->v(Lz3/M;)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
