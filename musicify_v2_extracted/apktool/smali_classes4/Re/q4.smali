.class public final LRe/q4;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# instance fields
.field public final a:LRe/R0;


# direct methods
.method public constructor <init>(LRe/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRe/q4;->a:LRe/R0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .line 1
    iget-object p1, p0, LRe/q4;->a:LRe/R0;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    iget-object p0, p1, LRe/R0;->j:LRe/m0;

    .line 6
    .line 7
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 8
    .line 9
    .line 10
    const-string p1, "App receiver called with null intent"

    .line 11
    .line 12
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_1

    .line 23
    .line 24
    iget-object p0, p1, LRe/R0;->j:LRe/m0;

    .line 25
    .line 26
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 27
    .line 28
    .line 29
    const-string p1, "App receiver called with null action"

    .line 30
    .line 31
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    const-string v1, "com.google.android.gms.measurement.TRIGGERS_AVAILABLE"

    .line 39
    .line 40
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_3

    .line 45
    .line 46
    const-string v1, "com.google.android.gms.measurement.BATCHES_AVAILABLE"

    .line 47
    .line 48
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-nez p2, :cond_2

    .line 53
    .line 54
    iget-object p0, p1, LRe/R0;->j:LRe/m0;

    .line 55
    .line 56
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 57
    .line 58
    .line 59
    const-string p1, "App receiver called with unknown action"

    .line 60
    .line 61
    iget-object p0, p0, LRe/m0;->j:LRe/o0;

    .line 62
    .line 63
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    iget-object p2, p1, LRe/R0;->g:LRe/j;

    .line 68
    .line 69
    sget-object v1, LRe/I;->Q0:LRe/S;

    .line 70
    .line 71
    invoke-virtual {p2, v0, v1}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-eqz p2, :cond_4

    .line 76
    .line 77
    iget-object p2, p1, LRe/R0;->j:LRe/m0;

    .line 78
    .line 79
    invoke-static {p2}, LRe/R0;->h(LRe/x1;)V

    .line 80
    .line 81
    .line 82
    const-string v0, "[sgtm] App Receiver notified batches are available"

    .line 83
    .line 84
    iget-object p2, p2, LRe/m0;->H:LRe/o0;

    .line 85
    .line 86
    invoke-virtual {p2, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p1, LRe/R0;->k:LRe/O0;

    .line 90
    .line 91
    invoke-static {p1}, LRe/R0;->h(LRe/x1;)V

    .line 92
    .line 93
    .line 94
    new-instance p2, LRe/r4;

    .line 95
    .line 96
    invoke-direct {p2}, LRe/r4;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object p0, p2, LRe/r4;->b:Ljava/lang/Object;

    .line 100
    .line 101
    invoke-virtual {p1, p2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 106
    .line 107
    .line 108
    iget-object p0, p1, LRe/R0;->g:LRe/j;

    .line 109
    .line 110
    sget-object p2, LRe/I;->V0:LRe/S;

    .line 111
    .line 112
    invoke-virtual {p0, v0, p2}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-nez p0, :cond_5

    .line 117
    .line 118
    :cond_4
    return-void

    .line 119
    :cond_5
    iget-object p0, p1, LRe/R0;->j:LRe/m0;

    .line 120
    .line 121
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 122
    .line 123
    .line 124
    const-string p2, "App receiver notified triggers are available"

    .line 125
    .line 126
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 127
    .line 128
    invoke-virtual {p0, p2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    iget-object p0, p1, LRe/R0;->k:LRe/O0;

    .line 132
    .line 133
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 134
    .line 135
    .line 136
    new-instance p2, LKc/b;

    .line 137
    .line 138
    invoke-direct {p2}, LKc/b;-><init>()V

    .line 139
    .line 140
    .line 141
    iput-object p1, p2, LKc/b;->b:Ljava/lang/Object;

    .line 142
    .line 143
    invoke-virtual {p0, p2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method
