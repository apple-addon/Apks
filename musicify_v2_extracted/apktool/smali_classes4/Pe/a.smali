.class public final LPe/a;
.super Lke/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lke/f<",
        "Lke/a$d$c;",
        ">;"
    }
.end annotation


# virtual methods
.method public final e(LE5/b;)LVe/F;
    .locals 14

    .line 1
    new-instance v1, Lcom/google/android/gms/location/LocationRequest;

    .line 2
    .line 3
    invoke-direct {v1}, Lcom/google/android/gms/location/LocationRequest;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v13, 0x1

    .line 7
    iput-boolean v13, v1, Lcom/google/android/gms/location/LocationRequest;->j:Z

    .line 8
    .line 9
    const/16 v0, 0x66

    .line 10
    .line 11
    iput v0, v1, Lcom/google/android/gms/location/LocationRequest;->a:I

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    iput-wide v2, v1, Lcom/google/android/gms/location/LocationRequest;->b:J

    .line 16
    .line 17
    iget-boolean v0, v1, Lcom/google/android/gms/location/LocationRequest;->d:Z

    .line 18
    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    long-to-double v4, v2

    .line 22
    const-wide/high16 v6, 0x4018000000000000L    # 6.0

    .line 23
    .line 24
    div-double/2addr v4, v6

    .line 25
    double-to-long v4, v4

    .line 26
    iput-wide v4, v1, Lcom/google/android/gms/location/LocationRequest;->c:J

    .line 27
    .line 28
    :cond_0
    iput-boolean v13, v1, Lcom/google/android/gms/location/LocationRequest;->d:Z

    .line 29
    .line 30
    iput-wide v2, v1, Lcom/google/android/gms/location/LocationRequest;->c:J

    .line 31
    .line 32
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 33
    .line 34
    .line 35
    move-result-wide v4

    .line 36
    const-wide v6, 0x7fffffffffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    sub-long v8, v6, v4

    .line 42
    .line 43
    const-wide/16 v10, 0x7530

    .line 44
    .line 45
    cmp-long v0, v10, v8

    .line 46
    .line 47
    if-lez v0, :cond_1

    .line 48
    .line 49
    :goto_0
    iput-wide v6, v1, Lcom/google/android/gms/location/LocationRequest;->e:J

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    add-long v6, v10, v4

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :goto_1
    cmp-long v0, v6, v2

    .line 56
    .line 57
    if-gez v0, :cond_2

    .line 58
    .line 59
    iput-wide v2, v1, Lcom/google/android/gms/location/LocationRequest;->e:J

    .line 60
    .line 61
    :cond_2
    new-instance v0, LLe/q;

    .line 62
    .line 63
    sget-object v2, LLe/q;->x:Ljava/util/List;

    .line 64
    .line 65
    const/4 v10, 0x0

    .line 66
    const-wide v11, 0x7fffffffffffffffL

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    const/4 v4, 0x0

    .line 73
    const/4 v5, 0x0

    .line 74
    const/4 v6, 0x0

    .line 75
    const/4 v7, 0x0

    .line 76
    const/4 v8, 0x0

    .line 77
    const/4 v9, 0x0

    .line 78
    invoke-direct/range {v0 .. v12}, LLe/q;-><init>(Lcom/google/android/gms/location/LocationRequest;Ljava/util/List;Ljava/lang/String;ZZZLjava/lang/String;ZZLjava/lang/String;J)V

    .line 79
    .line 80
    .line 81
    iput-boolean v13, v0, LLe/q;->j:Z

    .line 82
    .line 83
    iget-object v1, v0, LLe/q;->a:Lcom/google/android/gms/location/LocationRequest;

    .line 84
    .line 85
    iget-wide v2, v1, Lcom/google/android/gms/location/LocationRequest;->b:J

    .line 86
    .line 87
    iget-wide v4, v1, Lcom/google/android/gms/location/LocationRequest;->h:J

    .line 88
    .line 89
    cmp-long v6, v4, v2

    .line 90
    .line 91
    if-gez v6, :cond_3

    .line 92
    .line 93
    move-wide v4, v2

    .line 94
    :cond_3
    cmp-long v2, v4, v2

    .line 95
    .line 96
    if-gtz v2, :cond_5

    .line 97
    .line 98
    const-wide/16 v1, 0x2710

    .line 99
    .line 100
    iput-wide v1, v0, LLe/q;->l:J

    .line 101
    .line 102
    new-instance v1, LPe/e;

    .line 103
    .line 104
    invoke-direct {v1, p0, p1, v0}, LPe/e;-><init>(LPe/a;LE5/b;LLe/q;)V

    .line 105
    .line 106
    .line 107
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iput-object v1, v0, Lle/p$a;->a:Lle/n;

    .line 112
    .line 113
    sget-object v1, LPe/C;->b:Lje/d;

    .line 114
    .line 115
    filled-new-array {v1}, [Lje/d;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    iput-object v1, v0, Lle/p$a;->c:[Lje/d;

    .line 120
    .line 121
    const/16 v1, 0x96f

    .line 122
    .line 123
    iput v1, v0, Lle/p$a;->d:I

    .line 124
    .line 125
    invoke-virtual {v0}, Lle/p$a;->a()Lle/P;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const/4 v1, 0x0

    .line 130
    invoke-virtual {p0, v1, v0}, Lke/f;->d(ILle/P;)LVe/F;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-eqz p1, :cond_4

    .line 135
    .line 136
    new-instance v0, LVe/l;

    .line 137
    .line 138
    invoke-direct {v0, p1}, LVe/l;-><init>(LE5/b;)V

    .line 139
    .line 140
    .line 141
    new-instance p1, LCk/q0;

    .line 142
    .line 143
    invoke-direct {p1, v0}, LCk/q0;-><init>(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    sget-object v1, LVe/m;->a:LVe/E;

    .line 150
    .line 151
    invoke-virtual {p0, v1, p1}, LVe/F;->i(Ljava/util/concurrent/Executor;LVe/b;)LVe/k;

    .line 152
    .line 153
    .line 154
    iget-object p0, v0, LVe/l;->a:LVe/F;

    .line 155
    .line 156
    :cond_4
    return-object p0

    .line 157
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 158
    .line 159
    iget-wide v2, v1, Lcom/google/android/gms/location/LocationRequest;->b:J

    .line 160
    .line 161
    iget-wide v0, v1, Lcom/google/android/gms/location/LocationRequest;->h:J

    .line 162
    .line 163
    cmp-long p1, v0, v2

    .line 164
    .line 165
    if-gez p1, :cond_6

    .line 166
    .line 167
    move-wide v0, v2

    .line 168
    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    const/16 v4, 0x78

    .line 171
    .line 172
    invoke-direct {p1, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 173
    .line 174
    .line 175
    const-string v4, "could not set max age when location batching is requested, interval="

    .line 176
    .line 177
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v2, "maxWaitTime="

    .line 184
    .line 185
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p0
.end method

.method public final f(LPe/g;)V
    .locals 2

    .line 1
    const-class v0, LPe/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Listener type must not be empty"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lne/m;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lle/h$a;

    .line 13
    .line 14
    invoke-direct {v1, p1, v0}, Lle/h$a;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-virtual {p0, v1, p1}, Lke/f;->c(Lle/h$a;I)LVe/F;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance p1, Lle/Q;

    .line 23
    .line 24
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    sget-object v0, LVe/m;->a:LVe/E;

    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, LVe/F;->h(Ljava/util/concurrent/Executor;LVe/b;)LVe/k;

    .line 33
    .line 34
    .line 35
    return-void
.end method
