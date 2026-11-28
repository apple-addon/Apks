.class public final LRe/a3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/k4;

.field public final synthetic b:Lcom/google/android/gms/internal/measurement/p0;

.field public final synthetic c:LRe/K2;


# direct methods
.method public constructor <init>(LRe/K2;LRe/k4;Lcom/google/android/gms/internal/measurement/p0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/a3;->a:LRe/k4;

    .line 5
    .line 6
    iput-object p3, p0, LRe/a3;->b:Lcom/google/android/gms/internal/measurement/p0;

    .line 7
    .line 8
    iput-object p1, p0, LRe/a3;->c:LRe/K2;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LRe/a3;->a:LRe/k4;

    .line 2
    .line 3
    const-string v1, "Failed to get app instance id"

    .line 4
    .line 5
    iget-object v2, p0, LRe/a3;->b:Lcom/google/android/gms/internal/measurement/p0;

    .line 6
    .line 7
    iget-object p0, p0, LRe/a3;->c:LRe/K2;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    :try_start_0
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    invoke-virtual {v4}, LRe/x0;->s()LRe/y1;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    sget-object v5, LRe/y1$a;->zzb:LRe/y1$a;

    .line 19
    .line 20
    invoke-virtual {v4, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v0, v0, LRe/m0;->l:LRe/o0;

    .line 31
    .line 32
    const-string v4, "Analytics storage consent denied; will not get app instance id"

    .line 33
    .line 34
    invoke-virtual {v0, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, LRe/O;->h()LRe/I1;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, v3}, LRe/I1;->J(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v0, v0, LRe/x0;->h:LRe/A0;

    .line 49
    .line 50
    invoke-virtual {v0, v3}, LRe/A0;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0, v3, v2}, LRe/o4;->M(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :catchall_0
    move-exception v0

    .line 62
    goto :goto_1

    .line 63
    :catch_0
    move-exception v0

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    :try_start_1
    iget-object v4, p0, LRe/K2;->d:LRe/U;

    .line 66
    .line 67
    if-nez v4, :cond_1

    .line 68
    .line 69
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-object v0, v0, LRe/m0;->f:LRe/o0;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0, v3, v2}, LRe/o4;->M(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_1
    :try_start_2
    invoke-interface {v4, v0}, LRe/U;->x0(LRe/k4;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    if-eqz v3, :cond_2

    .line 91
    .line 92
    invoke-virtual {p0}, LRe/O;->h()LRe/I1;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0, v3}, LRe/I1;->J(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    iget-object v0, v0, LRe/x0;->h:LRe/A0;

    .line 104
    .line 105
    invoke-virtual {v0, v3}, LRe/A0;->b(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    :cond_2
    invoke-virtual {p0}, LRe/K2;->A()V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p0, v3, v2}, LRe/o4;->M(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :goto_0
    :try_start_3
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    iget-object v4, v4, LRe/m0;->f:LRe/o0;

    .line 124
    .line 125
    invoke-virtual {v4, v0, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {p0, v3, v2}, LRe/o4;->M(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :goto_1
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-virtual {p0, v3, v2}, LRe/o4;->M(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/p0;)V

    .line 141
    .line 142
    .line 143
    throw v0
.end method
