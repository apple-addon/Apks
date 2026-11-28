.class public final synthetic LRe/S1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/u2;


# instance fields
.field public synthetic a:LRe/I1;

.field public synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public synthetic c:LRe/R3;


# virtual methods
.method public final a(ILjava/io/IOException;[B)V
    .locals 8

    .line 1
    iget-object p3, p0, LRe/S1;->a:LRe/I1;

    .line 2
    .line 3
    iget-object v1, p0, LRe/S1;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    iget-object p0, p0, LRe/S1;->c:LRe/R3;

    .line 6
    .line 7
    invoke-virtual {p3}, LRe/O;->g()V

    .line 8
    .line 9
    .line 10
    const/16 v0, 0xc8

    .line 11
    .line 12
    if-eq p1, v0, :cond_0

    .line 13
    .line 14
    const/16 v0, 0xcc

    .line 15
    .line 16
    if-eq p1, v0, :cond_0

    .line 17
    .line 18
    const/16 v0, 0x130

    .line 19
    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    :cond_0
    if-nez p2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p3}, LRe/u1;->j()LRe/m0;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p1, p1, LRe/m0;->H:LRe/o0;

    .line 29
    .line 30
    const-string p2, "[sgtm] Upload succeeded for row_id"

    .line 31
    .line 32
    iget-wide v2, p0, LRe/R3;->a:J

    .line 33
    .line 34
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1, v0, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sget-object p1, LRe/C2;->zzb:LRe/C2;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {p3}, LRe/u1;->j()LRe/m0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v0, v0, LRe/m0;->j:LRe/o0;

    .line 49
    .line 50
    const-string v2, "[sgtm] Upload failed for row_id. response, exception"

    .line 51
    .line 52
    iget-wide v3, p0, LRe/R3;->a:J

    .line 53
    .line 54
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v0, v2, v3, v4, p2}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    sget-object p2, LRe/I;->u:LRe/S;

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    invoke-virtual {p2, v0}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    check-cast p2, Ljava/lang/String;

    .line 73
    .line 74
    const-string v0, ","

    .line 75
    .line 76
    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p2, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_2

    .line 93
    .line 94
    sget-object p1, LRe/C2;->zzd:LRe/C2;

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    sget-object p1, LRe/C2;->zzc:LRe/C2;

    .line 98
    .line 99
    :goto_0
    iget-object p2, p3, LRe/u1;->a:LRe/R0;

    .line 100
    .line 101
    invoke-virtual {p2}, LRe/R0;->s()LRe/K2;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    new-instance v2, LRe/g;

    .line 106
    .line 107
    iget-wide v3, p0, LRe/R3;->a:J

    .line 108
    .line 109
    invoke-virtual {p1}, LRe/C2;->a()I

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    iget-wide v6, p0, LRe/R3;->f:J

    .line 114
    .line 115
    invoke-direct/range {v2 .. v7}, LRe/g;-><init>(JIJ)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2}, LRe/O;->g()V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2}, LRe/j0;->n()V

    .line 122
    .line 123
    .line 124
    const/4 v0, 0x1

    .line 125
    invoke-virtual {p2, v0}, LRe/K2;->B(Z)LRe/k4;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    new-instance v3, LRe/P2;

    .line 130
    .line 131
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 132
    .line 133
    .line 134
    iput-object p2, v3, LRe/P2;->a:LRe/K2;

    .line 135
    .line 136
    iput-object v0, v3, LRe/P2;->b:LRe/k4;

    .line 137
    .line 138
    iput-object v2, v3, LRe/P2;->c:LRe/g;

    .line 139
    .line 140
    invoke-virtual {p2, v3}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p3}, LRe/u1;->j()LRe/m0;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    iget-object p2, p2, LRe/m0;->H:LRe/o0;

    .line 148
    .line 149
    const-string p3, "[sgtm] Updated status for row_id"

    .line 150
    .line 151
    iget-wide v2, p0, LRe/R3;->a:J

    .line 152
    .line 153
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-virtual {p2, p3, p0, p1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    monitor-enter v1

    .line 161
    :try_start_0
    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 165
    .line 166
    .line 167
    monitor-exit v1

    .line 168
    return-void

    .line 169
    :catchall_0
    move-exception v0

    .line 170
    move-object p0, v0

    .line 171
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 172
    throw p0
.end method
