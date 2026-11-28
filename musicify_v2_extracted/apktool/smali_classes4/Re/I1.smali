.class public final LRe/I1;
.super LRe/j0;
.source "MusicApp"


# instance fields
.field public H:Z

.field public L:LRe/y1;

.field public final M:Ljava/util/concurrent/atomic/AtomicLong;

.field public Q:J

.field public final T:LRe/t4;

.field public U:Z

.field public V:LRe/g2;

.field public W:LRe/U1;

.field public X:LRe/d2;

.field public final Y:LG5/m;

.field public c:LRe/r2;

.field public d:LRe/E1;

.field public final e:Ljava/util/concurrent/CopyOnWriteArraySet;

.field public f:Z

.field public final g:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/lang/Object;

.field public j:Z

.field public k:I

.field public l:LRe/a2;

.field public x:LRe/W1;

.field public y:Ljava/util/PriorityQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/PriorityQueue<",
            "LRe/O3;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRe/R0;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, LRe/j0;-><init>(LRe/R0;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LRe/I1;->e:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LRe/I1;->h:Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, LRe/I1;->j:Z

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput v0, p0, LRe/I1;->k:I

    .line 23
    .line 24
    iput-boolean v0, p0, LRe/I1;->U:Z

    .line 25
    .line 26
    new-instance v0, LG5/m;

    .line 27
    .line 28
    invoke-direct {v0, p0}, LG5/m;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LRe/I1;->Y:LG5/m;

    .line 32
    .line 33
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, LRe/I1;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 39
    .line 40
    sget-object v0, LRe/y1;->c:LRe/y1;

    .line 41
    .line 42
    iput-object v0, p0, LRe/I1;->L:LRe/y1;

    .line 43
    .line 44
    const-wide/16 v0, -0x1

    .line 45
    .line 46
    iput-wide v0, p0, LRe/I1;->Q:J

    .line 47
    .line 48
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 49
    .line 50
    const-wide/16 v1, 0x0

    .line 51
    .line 52
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, LRe/I1;->M:Ljava/util/concurrent/atomic/AtomicLong;

    .line 56
    .line 57
    new-instance v0, LRe/t4;

    .line 58
    .line 59
    invoke-direct {v0, p1}, LRe/t4;-><init>(LRe/R0;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, LRe/I1;->T:LRe/t4;

    .line 63
    .line 64
    return-void
.end method

.method public static u(LRe/I1;LRe/y1;JZZ)V
    .locals 4

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 8
    .line 9
    .line 10
    move-result-object p4

    .line 11
    invoke-virtual {p4}, LRe/x0;->s()LRe/y1;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    iget-wide v0, p0, LRe/I1;->Q:J

    .line 16
    .line 17
    cmp-long v0, p2, v0

    .line 18
    .line 19
    iget v1, p1, LRe/y1;->b:I

    .line 20
    .line 21
    if-gtz v0, :cond_0

    .line 22
    .line 23
    iget p4, p4, LRe/y1;->b:I

    .line 24
    .line 25
    invoke-static {p4, v1}, LRe/y1;->h(II)Z

    .line 26
    .line 27
    .line 28
    move-result p4

    .line 29
    if-eqz p4, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string p2, "Dropped out-of-date consent setting, proposed settings"

    .line 36
    .line 37
    iget-object p0, p0, LRe/m0;->x:LRe/o0;

    .line 38
    .line 39
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 44
    .line 45
    .line 46
    move-result-object p4

    .line 47
    invoke-virtual {p4}, LRe/u1;->g()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p4}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const/16 v2, 0x64

    .line 55
    .line 56
    const-string v3, "consent_source"

    .line 57
    .line 58
    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-static {v1, v0}, LRe/y1;->h(II)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    invoke-virtual {p4}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 69
    .line 70
    .line 71
    move-result-object p4

    .line 72
    invoke-interface {p4}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 73
    .line 74
    .line 75
    move-result-object p4

    .line 76
    const-string v0, "consent_settings"

    .line 77
    .line 78
    invoke-virtual {p1}, LRe/y1;->l()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-interface {p4, v0, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 83
    .line 84
    .line 85
    invoke-interface {p4, v3, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 86
    .line 87
    .line 88
    invoke-interface {p4}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 92
    .line 93
    .line 94
    move-result-object p4

    .line 95
    const-string v0, "Setting storage consent(FE)"

    .line 96
    .line 97
    iget-object p4, p4, LRe/m0;->H:LRe/o0;

    .line 98
    .line 99
    invoke-virtual {p4, p1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    iput-wide p2, p0, LRe/I1;->Q:J

    .line 103
    .line 104
    iget-object p0, p0, LRe/u1;->a:LRe/R0;

    .line 105
    .line 106
    invoke-static {p0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1}, LRe/K2;->y()Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-nez p2, :cond_1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    invoke-virtual {p1}, LRe/u1;->e()LRe/o4;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, LRe/o4;->n0()I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    const p2, 0x3ae30

    .line 126
    .line 127
    .line 128
    if-lt p1, p2, :cond_2

    .line 129
    .line 130
    :goto_0
    invoke-static {p0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    new-instance p2, LRe/N2;

    .line 135
    .line 136
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 137
    .line 138
    .line 139
    iput-object p1, p2, LRe/N2;->a:LRe/K2;

    .line 140
    .line 141
    invoke-virtual {p1, p2}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_2
    invoke-static {p0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1}, LRe/K2;->x()Z

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    if-eqz p2, :cond_3

    .line 154
    .line 155
    const/4 p2, 0x0

    .line 156
    invoke-virtual {p1, p2}, LRe/K2;->B(Z)LRe/k4;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    new-instance p3, LRe/N1;

    .line 161
    .line 162
    const/4 p4, 0x1

    .line 163
    invoke-direct {p3, p1, p4, p2}, LRe/N1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, p3}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 167
    .line 168
    .line 169
    :cond_3
    :goto_1
    if-eqz p5, :cond_4

    .line 170
    .line 171
    invoke-virtual {p0}, LRe/R0;->s()LRe/K2;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 176
    .line 177
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, p1}, LRe/K2;->s(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 181
    .line 182
    .line 183
    :cond_4
    return-void

    .line 184
    :cond_5
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    iget-object p0, p0, LRe/m0;->x:LRe/o0;

    .line 193
    .line 194
    const-string p2, "Lower precedence consent source ignored, proposed source"

    .line 195
    .line 196
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZJ)V
    .locals 14

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "app"

    .line 4
    .line 5
    :cond_0
    move-object v2, p1

    .line 6
    if-nez p3, :cond_1

    .line 7
    .line 8
    new-instance p1, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    move-object v5, p1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move-object/from16 v5, p3

    .line 16
    .line 17
    :goto_0
    const-string p1, "screen_view"

    .line 18
    .line 19
    move-object/from16 v3, p2

    .line 20
    .line 21
    invoke-static {v3, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/4 v0, 0x0

    .line 26
    if-eqz p1, :cond_d

    .line 27
    .line 28
    invoke-virtual {p0}, LRe/O;->i()LRe/F2;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iget-object p1, v4, LRe/F2;->x:Ljava/lang/Object;

    .line 33
    .line 34
    monitor-enter p1

    .line 35
    :try_start_0
    iget-boolean p0, v4, LRe/F2;->l:Z

    .line 36
    .line 37
    if-nez p0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 44
    .line 45
    const-string v0, "Cannot log screen view event when the app is in the background."

    .line 46
    .line 47
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    monitor-exit p1

    .line 51
    return-void

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    move-object p0, v0

    .line 54
    goto/16 :goto_6

    .line 55
    .line 56
    :cond_2
    const-string p0, "screen_name"

    .line 57
    .line 58
    invoke-virtual {v5, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    const/16 p0, 0x1f4

    .line 63
    .line 64
    if-eqz v7, :cond_4

    .line 65
    .line 66
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-lez v1, :cond_3

    .line 71
    .line 72
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    iget-object v2, v4, LRe/u1;->a:LRe/R0;

    .line 77
    .line 78
    iget-object v2, v2, LRe/R0;->g:LRe/j;

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    if-le v1, p0, :cond_4

    .line 84
    .line 85
    :cond_3
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 90
    .line 91
    const-string v0, "Invalid screen name length for screen view. Length"

    .line 92
    .line 93
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {p0, v1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    monitor-exit p1

    .line 105
    return-void

    .line 106
    :cond_4
    const-string v1, "screen_class"

    .line 107
    .line 108
    invoke-virtual {v5, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    if-eqz v1, :cond_6

    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-lez v2, :cond_5

    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    iget-object v3, v4, LRe/u1;->a:LRe/R0;

    .line 125
    .line 126
    iget-object v3, v3, LRe/R0;->g:LRe/j;

    .line 127
    .line 128
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    if-le v2, p0, :cond_6

    .line 132
    .line 133
    :cond_5
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 138
    .line 139
    const-string v0, "Invalid screen class length for screen view. Length"

    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {p0, v1, v0}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    monitor-exit p1

    .line 153
    return-void

    .line 154
    :cond_6
    if-nez v1, :cond_8

    .line 155
    .line 156
    iget-object p0, v4, LRe/F2;->g:Lcom/google/android/gms/internal/measurement/A0;

    .line 157
    .line 158
    if-eqz p0, :cond_7

    .line 159
    .line 160
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/A0;->b:Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {v4, p0}, LRe/F2;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    :goto_1
    move-object v1, p0

    .line 167
    goto :goto_2

    .line 168
    :cond_7
    const-string p0, "Activity"

    .line 169
    .line 170
    goto :goto_1

    .line 171
    :cond_8
    :goto_2
    move-object v8, v1

    .line 172
    iget-object p0, v4, LRe/F2;->c:LRe/D2;

    .line 173
    .line 174
    iget-boolean v1, v4, LRe/F2;->h:Z

    .line 175
    .line 176
    if-eqz v1, :cond_9

    .line 177
    .line 178
    if-eqz p0, :cond_9

    .line 179
    .line 180
    iput-boolean v0, v4, LRe/F2;->h:Z

    .line 181
    .line 182
    iget-object v0, p0, LRe/D2;->b:Ljava/lang/String;

    .line 183
    .line 184
    invoke-static {v0, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    iget-object p0, p0, LRe/D2;->a:Ljava/lang/String;

    .line 189
    .line 190
    invoke-static {p0, v7}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result p0

    .line 194
    if-eqz v0, :cond_9

    .line 195
    .line 196
    if-eqz p0, :cond_9

    .line 197
    .line 198
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 203
    .line 204
    const-string v0, "Ignoring call to log screen view event with duplicate parameters."

    .line 205
    .line 206
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    monitor-exit p1

    .line 210
    return-void

    .line 211
    :cond_9
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 212
    invoke-virtual {v4}, LRe/u1;->j()LRe/m0;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 217
    .line 218
    const-string p1, "Logging screen view with name, class"

    .line 219
    .line 220
    if-nez v7, :cond_a

    .line 221
    .line 222
    const-string v0, "null"

    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_a
    move-object v0, v7

    .line 226
    :goto_3
    if-nez v8, :cond_b

    .line 227
    .line 228
    const-string v1, "null"

    .line 229
    .line 230
    goto :goto_4

    .line 231
    :cond_b
    move-object v1, v8

    .line 232
    :goto_4
    invoke-virtual {p0, p1, v0, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    iget-object p0, v4, LRe/F2;->c:LRe/D2;

    .line 236
    .line 237
    if-nez p0, :cond_c

    .line 238
    .line 239
    iget-object p0, v4, LRe/F2;->d:LRe/D2;

    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_c
    iget-object p0, v4, LRe/F2;->c:LRe/D2;

    .line 243
    .line 244
    :goto_5
    new-instance v6, LRe/D2;

    .line 245
    .line 246
    invoke-virtual {v4}, LRe/u1;->e()LRe/o4;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-virtual {p1}, LRe/o4;->r0()J

    .line 251
    .line 252
    .line 253
    move-result-wide v9

    .line 254
    const/4 v11, 0x1

    .line 255
    move-wide/from16 v12, p6

    .line 256
    .line 257
    invoke-direct/range {v6 .. v13}, LRe/D2;-><init>(Ljava/lang/String;Ljava/lang/String;JZJ)V

    .line 258
    .line 259
    .line 260
    iput-object v6, v4, LRe/F2;->c:LRe/D2;

    .line 261
    .line 262
    iput-object p0, v4, LRe/F2;->d:LRe/D2;

    .line 263
    .line 264
    iput-object v6, v4, LRe/F2;->j:LRe/D2;

    .line 265
    .line 266
    iget-object p1, v4, LRe/u1;->a:LRe/R0;

    .line 267
    .line 268
    iget-object p1, p1, LRe/R0;->H:Lse/a;

    .line 269
    .line 270
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 271
    .line 272
    .line 273
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 274
    .line 275
    .line 276
    move-result-wide v8

    .line 277
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    new-instance v3, LRe/E2;

    .line 282
    .line 283
    move-object v7, p0

    .line 284
    invoke-direct/range {v3 .. v9}, LRe/E2;-><init>(LRe/F2;Landroid/os/Bundle;LRe/D2;LRe/D2;J)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {p1, v3}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :goto_6
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 292
    throw p0

    .line 293
    :cond_d
    if-eqz p5, :cond_f

    .line 294
    .line 295
    iget-object p1, p0, LRe/I1;->d:LRe/E1;

    .line 296
    .line 297
    if-eqz p1, :cond_f

    .line 298
    .line 299
    invoke-static {v3}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 300
    .line 301
    .line 302
    move-result p1

    .line 303
    if-eqz p1, :cond_e

    .line 304
    .line 305
    goto :goto_7

    .line 306
    :cond_e
    move v8, v0

    .line 307
    goto :goto_8

    .line 308
    :cond_f
    :goto_7
    const/4 p1, 0x1

    .line 309
    move v8, p1

    .line 310
    :goto_8
    new-instance v6, Landroid/os/Bundle;

    .line 311
    .line 312
    invoke-direct {v6, v5}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v6}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    :cond_10
    :goto_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 324
    .line 325
    .line 326
    move-result v1

    .line 327
    if-eqz v1, :cond_15

    .line 328
    .line 329
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    check-cast v1, Ljava/lang/String;

    .line 334
    .line 335
    invoke-virtual {v6, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v4

    .line 339
    instance-of v5, v4, Landroid/os/Bundle;

    .line 340
    .line 341
    if-eqz v5, :cond_11

    .line 342
    .line 343
    new-instance v5, Landroid/os/Bundle;

    .line 344
    .line 345
    check-cast v4, Landroid/os/Bundle;

    .line 346
    .line 347
    invoke-direct {v5, v4}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v6, v1, v5}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 351
    .line 352
    .line 353
    goto :goto_9

    .line 354
    :cond_11
    instance-of v1, v4, [Landroid/os/Parcelable;

    .line 355
    .line 356
    if-eqz v1, :cond_13

    .line 357
    .line 358
    check-cast v4, [Landroid/os/Parcelable;

    .line 359
    .line 360
    move v1, v0

    .line 361
    :goto_a
    array-length v5, v4

    .line 362
    if-ge v1, v5, :cond_10

    .line 363
    .line 364
    aget-object v5, v4, v1

    .line 365
    .line 366
    instance-of v5, v5, Landroid/os/Bundle;

    .line 367
    .line 368
    if-eqz v5, :cond_12

    .line 369
    .line 370
    new-instance v5, Landroid/os/Bundle;

    .line 371
    .line 372
    aget-object v7, v4, v1

    .line 373
    .line 374
    check-cast v7, Landroid/os/Bundle;

    .line 375
    .line 376
    invoke-direct {v5, v7}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 377
    .line 378
    .line 379
    aput-object v5, v4, v1

    .line 380
    .line 381
    :cond_12
    add-int/lit8 v1, v1, 0x1

    .line 382
    .line 383
    goto :goto_a

    .line 384
    :cond_13
    instance-of v1, v4, Ljava/util/List;

    .line 385
    .line 386
    if-eqz v1, :cond_10

    .line 387
    .line 388
    check-cast v4, Ljava/util/List;

    .line 389
    .line 390
    move v1, v0

    .line 391
    :goto_b
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 392
    .line 393
    .line 394
    move-result v5

    .line 395
    if-ge v1, v5, :cond_10

    .line 396
    .line 397
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object v5

    .line 401
    instance-of v7, v5, Landroid/os/Bundle;

    .line 402
    .line 403
    if-eqz v7, :cond_14

    .line 404
    .line 405
    new-instance v7, Landroid/os/Bundle;

    .line 406
    .line 407
    check-cast v5, Landroid/os/Bundle;

    .line 408
    .line 409
    invoke-direct {v7, v5}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 410
    .line 411
    .line 412
    invoke-interface {v4, v1, v7}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    :cond_14
    add-int/lit8 v1, v1, 0x1

    .line 416
    .line 417
    goto :goto_b

    .line 418
    :cond_15
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 419
    .line 420
    .line 421
    move-result-object p1

    .line 422
    new-instance v0, LRe/c2;

    .line 423
    .line 424
    move-object v1, p0

    .line 425
    move/from16 v9, p4

    .line 426
    .line 427
    move/from16 v7, p5

    .line 428
    .line 429
    move-wide/from16 v4, p6

    .line 430
    .line 431
    invoke-direct/range {v0 .. v9}, LRe/c2;-><init>(LRe/I1;Ljava/lang/String;Ljava/lang/String;JLandroid/os/Bundle;ZZZ)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {p1, v0}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 435
    .line 436
    .line 437
    return-void
.end method

.method public final B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V
    .locals 11

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string v2, "app"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    move-object v2, p1

    .line 7
    :goto_0
    const/4 v4, 0x0

    .line 8
    const/16 v5, 0x18

    .line 9
    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 13
    .line 14
    .line 15
    move-result-object v6

    .line 16
    invoke-virtual {v6, p2}, LRe/o4;->a0(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    goto :goto_2

    .line 21
    :cond_1
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    const-string v7, "user property"

    .line 26
    .line 27
    invoke-virtual {v6, v7, p2}, LRe/o4;->i0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v8

    .line 31
    const/4 v9, 0x6

    .line 32
    if-nez v8, :cond_2

    .line 33
    .line 34
    :goto_1
    move v6, v9

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    sget-object v8, LRe/F1;->b:[Ljava/lang/String;

    .line 37
    .line 38
    const/4 v10, 0x0

    .line 39
    invoke-virtual {v6, v7, v8, v10, p2}, LRe/o4;->X(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v8

    .line 43
    if-nez v8, :cond_3

    .line 44
    .line 45
    const/16 v6, 0xf

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    invoke-virtual {v6, v5, v7, p2}, LRe/o4;->Q(ILjava/lang/String;Ljava/lang/String;)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-nez v6, :cond_4

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_4
    move v6, v4

    .line 56
    :goto_2
    iget-object v7, p0, LRe/I1;->Y:LG5/m;

    .line 57
    .line 58
    iget-object v8, p0, LRe/u1;->a:LRe/R0;

    .line 59
    .line 60
    const/4 v9, 0x1

    .line 61
    if-eqz v6, :cond_6

    .line 62
    .line 63
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 64
    .line 65
    .line 66
    invoke-static {v5, p2, v9}, LRe/o4;->x(ILjava/lang/String;Z)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz p2, :cond_5

    .line 71
    .line 72
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    :cond_5
    invoke-virtual {v8}, LRe/R0;->t()V

    .line 77
    .line 78
    .line 79
    const/4 v1, 0x0

    .line 80
    const-string v2, "_ev"

    .line 81
    .line 82
    move-object p4, v0

    .line 83
    move-object p1, v1

    .line 84
    move-object p3, v2

    .line 85
    move/from16 p5, v4

    .line 86
    .line 87
    move p2, v6

    .line 88
    move-object p0, v7

    .line 89
    invoke-static/range {p0 .. p5}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_6
    move-object v6, v7

    .line 94
    if-eqz p3, :cond_b

    .line 95
    .line 96
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    invoke-virtual {v7, p3, p2}, LRe/o4;->m(Ljava/lang/Object;Ljava/lang/String;)I

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-eqz v7, :cond_9

    .line 105
    .line 106
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 107
    .line 108
    .line 109
    invoke-static {v5, p2, v9}, LRe/o4;->x(ILjava/lang/String;Z)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    instance-of v2, p3, Ljava/lang/String;

    .line 114
    .line 115
    if-nez v2, :cond_7

    .line 116
    .line 117
    instance-of v2, p3, Ljava/lang/CharSequence;

    .line 118
    .line 119
    if-eqz v2, :cond_8

    .line 120
    .line 121
    :cond_7
    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    :cond_8
    invoke-virtual {v8}, LRe/R0;->t()V

    .line 130
    .line 131
    .line 132
    const/4 v0, 0x0

    .line 133
    const-string v2, "_ev"

    .line 134
    .line 135
    move-object p1, v0

    .line 136
    move-object p4, v1

    .line 137
    move-object p3, v2

    .line 138
    move/from16 p5, v4

    .line 139
    .line 140
    move-object p0, v6

    .line 141
    move p2, v7

    .line 142
    invoke-static/range {p0 .. p5}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_9
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-virtual {v4, p3, p2}, LRe/o4;->g0(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    if-eqz v4, :cond_a

    .line 155
    .line 156
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 157
    .line 158
    .line 159
    move-result-object v7

    .line 160
    new-instance v0, LRe/f2;

    .line 161
    .line 162
    move-object v1, p0

    .line 163
    move-object v3, p2

    .line 164
    move-wide/from16 v5, p5

    .line 165
    .line 166
    invoke-direct/range {v0 .. v6}, LRe/f2;-><init>(LRe/I1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;J)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v7, v0}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 170
    .line 171
    .line 172
    :cond_a
    return-void

    .line 173
    :cond_b
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    new-instance v0, LRe/f2;

    .line 178
    .line 179
    const/4 v4, 0x0

    .line 180
    move-object v1, p0

    .line 181
    move-object v3, p2

    .line 182
    move-wide/from16 v5, p5

    .line 183
    .line 184
    invoke-direct/range {v0 .. v6}, LRe/f2;-><init>(LRe/I1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;J)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v7, v0}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 188
    .line 189
    .line 190
    return-void
.end method

.method public final C()Ljava/util/PriorityQueue;
    .locals 4
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1e
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/PriorityQueue<",
            "LRe/O3;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRe/I1;->y:Ljava/util/PriorityQueue;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/PriorityQueue;

    .line 6
    .line 7
    new-instance v1, LRe/K1;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v2, LRe/J1;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v2, v3}, LRe/J1;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v1, v2}, Ljava/util/Comparator;->comparing(Ljava/util/function/Function;Ljava/util/Comparator;)Ljava/util/Comparator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {v0, v1}, Ljava/util/PriorityQueue;-><init>(Ljava/util/Comparator;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, LRe/I1;->y:Ljava/util/PriorityQueue;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, LRe/I1;->y:Ljava/util/PriorityQueue;

    .line 28
    .line 29
    return-object p0
.end method

.method public final D()V
    .locals 7

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 8
    .line 9
    invoke-virtual {v0}, LRe/R0;->l()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_0

    .line 16
    .line 17
    :cond_0
    const-string v1, "google_analytics_deferred_deep_link_enabled"

    .line 18
    .line 19
    iget-object v2, v0, LRe/R0;->g:LRe/j;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, LRe/j;->q(Ljava/lang/String;)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v2, "Deferred Deep Link feature enabled."

    .line 38
    .line 39
    iget-object v1, v1, LRe/m0;->y:LRe/o0;

    .line 40
    .line 41
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    new-instance v2, LRe/R1;

    .line 49
    .line 50
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object p0, v2, LRe/R1;->a:LRe/I1;

    .line 54
    .line 55
    invoke-virtual {v1, v2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-static {v0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const/4 v2, 0x1

    .line 63
    invoke-virtual {v1, v2}, LRe/K2;->B(Z)LRe/k4;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget-object v3, v1, LRe/u1;->a:LRe/R0;

    .line 68
    .line 69
    invoke-virtual {v3}, LRe/R0;->p()LRe/e0;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    const/4 v4, 0x0

    .line 74
    new-array v5, v4, [B

    .line 75
    .line 76
    const/4 v6, 0x3

    .line 77
    invoke-virtual {v3, v6, v5}, LRe/e0;->q(I[B)Z

    .line 78
    .line 79
    .line 80
    new-instance v3, LRe/C1;

    .line 81
    .line 82
    const/4 v5, 0x1

    .line 83
    invoke-direct {v3, v1, v5, v2}, LRe/C1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, v3}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 87
    .line 88
    .line 89
    iput-boolean v4, p0, LRe/I1;->U:Z

    .line 90
    .line 91
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, LRe/u1;->g()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    const/4 v3, 0x0

    .line 103
    const-string v4, "previous_os_version"

    .line 104
    .line 105
    invoke-interface {v2, v4, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    iget-object v3, v1, LRe/u1;->a:LRe/R0;

    .line 110
    .line 111
    invoke-virtual {v3}, LRe/R0;->n()LRe/A;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v3}, LRe/x1;->h()V

    .line 116
    .line 117
    .line 118
    sget-object v3, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-nez v5, :cond_2

    .line 125
    .line 126
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-nez v5, :cond_2

    .line 131
    .line 132
    invoke-virtual {v1}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-interface {v1, v4, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 141
    .line 142
    .line 143
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 144
    .line 145
    .line 146
    :cond_2
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-nez v1, :cond_3

    .line 151
    .line 152
    invoke-virtual {v0}, LRe/R0;->n()LRe/A;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v0}, LRe/x1;->h()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-nez v0, :cond_3

    .line 164
    .line 165
    new-instance v0, Landroid/os/Bundle;

    .line 166
    .line 167
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 168
    .line 169
    .line 170
    const-string v1, "_po"

    .line 171
    .line 172
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    const-string v1, "auto"

    .line 176
    .line 177
    const-string v2, "_ou"

    .line 178
    .line 179
    invoke-virtual {p0, v1, v2, v0}, LRe/I1;->K(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 180
    .line 181
    .line 182
    :cond_3
    :goto_0
    return-void
.end method

.method public final E()V
    .locals 2

    .line 1
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/R0;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    instance-of v1, v1, Landroid/app/Application;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LRe/I1;->c:LRe/r2;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v0, v0, LRe/R0;->a:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroid/app/Application;

    .line 24
    .line 25
    iget-object p0, p0, LRe/I1;->c:LRe/r2;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final F()V
    .locals 8

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/t5;->a()Z

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->g:LRe/j;

    .line 7
    .line 8
    sget-object v1, LRe/I;->V0:LRe/S;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v2, v1}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, LRe/O0;->t()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    const-string v0, "Cannot get trigger URIs from analytics worker thread"

    .line 33
    .line 34
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 35
    .line 36
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-static {}, LRe/e;->g()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const-string v0, "Cannot get trigger URIs from main thread"

    .line 51
    .line 52
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-string v1, "Getting trigger URIs (FE)"

    .line 66
    .line 67
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance v3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 73
    .line 74
    invoke-direct {v3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    new-instance v7, LRe/L1;

    .line 82
    .line 83
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object p0, v7, LRe/L1;->a:LRe/I1;

    .line 87
    .line 88
    iput-object v3, v7, LRe/L1;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 89
    .line 90
    const-wide/16 v4, 0x2710

    .line 91
    .line 92
    const-string v6, "get trigger URIs"

    .line 93
    .line 94
    invoke-virtual/range {v2 .. v7}, LRe/O0;->n(Ljava/util/concurrent/atomic/AtomicReference;JLjava/lang/String;Ljava/lang/Runnable;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Ljava/util/List;

    .line 102
    .line 103
    if-nez v0, :cond_3

    .line 104
    .line 105
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    const-string v0, "Timed out waiting for get trigger URIs"

    .line 110
    .line 111
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 112
    .line 113
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_3
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    new-instance v2, LRe/O1;

    .line 122
    .line 123
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 124
    .line 125
    .line 126
    iput-object p0, v2, LRe/O1;->a:LRe/I1;

    .line 127
    .line 128
    iput-object v0, v2, LRe/O1;->b:Ljava/util/List;

    .line 129
    .line 130
    invoke-virtual {v1, v2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public final G()V
    .locals 34

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "Handle tcf update."

    .line 11
    .line 12
    iget-object v1, v1, LRe/m0;->y:LRe/o0;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, LRe/x0;->p()Landroid/content/SharedPreferences;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    sget-object v3, LRe/I;->k1:LRe/S;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-virtual {v3, v4}, LRe/S;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    const-string v7, "CmpSdkID"

    .line 44
    .line 45
    const-string v8, "PolicyVersion"

    .line 46
    .line 47
    const-string v9, "EnableAdvertiserConsentMode"

    .line 48
    .line 49
    const-string v10, "gdprApplies"

    .line 50
    .line 51
    const-string v11, "1"

    .line 52
    .line 53
    const-string v12, "0"

    .line 54
    .line 55
    const-string v13, "Version"

    .line 56
    .line 57
    const-string v14, ""

    .line 58
    .line 59
    if-eqz v5, :cond_d

    .line 60
    .line 61
    new-instance v2, LRe/K3;

    .line 62
    .line 63
    invoke-direct {v2, v1}, LRe/K3;-><init>(Landroid/content/SharedPreferences;)V

    .line 64
    .line 65
    .line 66
    new-instance v1, LRe/I3;

    .line 67
    .line 68
    sget-object v5, Lcom/google/android/gms/internal/measurement/P2;->zza:Lcom/google/android/gms/internal/measurement/P2;

    .line 69
    .line 70
    iget-object v15, v2, LRe/K3;->b:LUf/m0;

    .line 71
    .line 72
    invoke-virtual {v15, v5}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v16

    .line 76
    check-cast v16, Lcom/google/android/gms/internal/measurement/O2;

    .line 77
    .line 78
    sget-object v4, Lcom/google/android/gms/internal/measurement/P2;->zzc:Lcom/google/android/gms/internal/measurement/P2;

    .line 79
    .line 80
    invoke-virtual {v15, v4}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v17

    .line 84
    check-cast v17, Lcom/google/android/gms/internal/measurement/O2;

    .line 85
    .line 86
    sget-object v6, Lcom/google/android/gms/internal/measurement/P2;->zzd:Lcom/google/android/gms/internal/measurement/P2;

    .line 87
    .line 88
    invoke-virtual {v15, v6}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v19

    .line 92
    check-cast v19, Lcom/google/android/gms/internal/measurement/O2;

    .line 93
    .line 94
    move-object/from16 v20, v11

    .line 95
    .line 96
    sget-object v11, Lcom/google/android/gms/internal/measurement/P2;->zze:Lcom/google/android/gms/internal/measurement/P2;

    .line 97
    .line 98
    invoke-virtual {v15, v11}, LUf/m0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v15

    .line 102
    check-cast v15, Lcom/google/android/gms/internal/measurement/O2;

    .line 103
    .line 104
    move-object/from16 v21, v12

    .line 105
    .line 106
    invoke-static {}, LUf/G;->a()LUf/G$a;

    .line 107
    .line 108
    .line 109
    move-result-object v12

    .line 110
    move-object/from16 v22, v15

    .line 111
    .line 112
    const-string v15, "2"

    .line 113
    .line 114
    invoke-virtual {v12, v13, v15}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 115
    .line 116
    .line 117
    iget-boolean v15, v2, LRe/K3;->m:Z

    .line 118
    .line 119
    if-eqz v15, :cond_0

    .line 120
    .line 121
    move-object/from16 v15, v20

    .line 122
    .line 123
    :goto_0
    move-object/from16 v23, v13

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_0
    move-object/from16 v15, v21

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :goto_1
    const-string v13, "VendorConsent"

    .line 130
    .line 131
    invoke-virtual {v12, v13, v15}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 132
    .line 133
    .line 134
    iget-boolean v13, v2, LRe/K3;->n:Z

    .line 135
    .line 136
    if-eqz v13, :cond_1

    .line 137
    .line 138
    move-object/from16 v13, v20

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_1
    move-object/from16 v13, v21

    .line 142
    .line 143
    :goto_2
    const-string v15, "VendorLegitimateInterest"

    .line 144
    .line 145
    invoke-virtual {v12, v15, v13}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 146
    .line 147
    .line 148
    iget v13, v2, LRe/K3;->g:I

    .line 149
    .line 150
    const/4 v15, 0x1

    .line 151
    if-ne v13, v15, :cond_2

    .line 152
    .line 153
    move-object/from16 v13, v20

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_2
    move-object/from16 v13, v21

    .line 157
    .line 158
    :goto_3
    invoke-virtual {v12, v10, v13}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 159
    .line 160
    .line 161
    iget v10, v2, LRe/K3;->f:I

    .line 162
    .line 163
    if-ne v10, v15, :cond_3

    .line 164
    .line 165
    move-object/from16 v10, v20

    .line 166
    .line 167
    goto :goto_4

    .line 168
    :cond_3
    move-object/from16 v10, v21

    .line 169
    .line 170
    :goto_4
    invoke-virtual {v12, v9, v10}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 171
    .line 172
    .line 173
    iget v9, v2, LRe/K3;->h:I

    .line 174
    .line 175
    invoke-static {v9}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-virtual {v12, v8, v9}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 180
    .line 181
    .line 182
    iget v8, v2, LRe/K3;->e:I

    .line 183
    .line 184
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    invoke-virtual {v12, v7, v8}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 189
    .line 190
    .line 191
    iget v7, v2, LRe/K3;->i:I

    .line 192
    .line 193
    if-ne v7, v15, :cond_4

    .line 194
    .line 195
    move-object/from16 v7, v20

    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_4
    move-object/from16 v7, v21

    .line 199
    .line 200
    :goto_5
    const-string v8, "PurposeOneTreatment"

    .line 201
    .line 202
    invoke-virtual {v12, v8, v7}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 203
    .line 204
    .line 205
    const-string v7, "PublisherCC"

    .line 206
    .line 207
    iget-object v8, v2, LRe/K3;->j:Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {v12, v7, v8}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 210
    .line 211
    .line 212
    if-eqz v16, :cond_5

    .line 213
    .line 214
    invoke-virtual/range {v16 .. v16}, Lcom/google/android/gms/internal/measurement/O2;->a()I

    .line 215
    .line 216
    .line 217
    move-result v7

    .line 218
    goto :goto_6

    .line 219
    :cond_5
    sget-object v7, Lcom/google/android/gms/internal/measurement/O2;->zzd:Lcom/google/android/gms/internal/measurement/O2;

    .line 220
    .line 221
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O2;->a()I

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    :goto_6
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v7

    .line 229
    const-string v8, "PublisherRestrictions1"

    .line 230
    .line 231
    invoke-virtual {v12, v8, v7}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 232
    .line 233
    .line 234
    if-eqz v17, :cond_6

    .line 235
    .line 236
    invoke-virtual/range {v17 .. v17}, Lcom/google/android/gms/internal/measurement/O2;->a()I

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    goto :goto_7

    .line 241
    :cond_6
    sget-object v7, Lcom/google/android/gms/internal/measurement/O2;->zzd:Lcom/google/android/gms/internal/measurement/O2;

    .line 242
    .line 243
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O2;->a()I

    .line 244
    .line 245
    .line 246
    move-result v7

    .line 247
    :goto_7
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    const-string v8, "PublisherRestrictions3"

    .line 252
    .line 253
    invoke-virtual {v12, v8, v7}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 254
    .line 255
    .line 256
    if-eqz v19, :cond_7

    .line 257
    .line 258
    invoke-virtual/range {v19 .. v19}, Lcom/google/android/gms/internal/measurement/O2;->a()I

    .line 259
    .line 260
    .line 261
    move-result v7

    .line 262
    goto :goto_8

    .line 263
    :cond_7
    sget-object v7, Lcom/google/android/gms/internal/measurement/O2;->zzd:Lcom/google/android/gms/internal/measurement/O2;

    .line 264
    .line 265
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O2;->a()I

    .line 266
    .line 267
    .line 268
    move-result v7

    .line 269
    :goto_8
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v7

    .line 273
    const-string v8, "PublisherRestrictions4"

    .line 274
    .line 275
    invoke-virtual {v12, v8, v7}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 276
    .line 277
    .line 278
    if-eqz v22, :cond_8

    .line 279
    .line 280
    invoke-virtual/range {v22 .. v22}, Lcom/google/android/gms/internal/measurement/O2;->a()I

    .line 281
    .line 282
    .line 283
    move-result v7

    .line 284
    goto :goto_9

    .line 285
    :cond_8
    sget-object v7, Lcom/google/android/gms/internal/measurement/O2;->zzd:Lcom/google/android/gms/internal/measurement/O2;

    .line 286
    .line 287
    invoke-virtual {v7}, Lcom/google/android/gms/internal/measurement/O2;->a()I

    .line 288
    .line 289
    .line 290
    move-result v7

    .line 291
    :goto_9
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v7

    .line 295
    const-string v8, "PublisherRestrictions7"

    .line 296
    .line 297
    invoke-virtual {v12, v8, v7}, LUf/G$a;->d(Ljava/lang/Object;Ljava/lang/Object;)LUf/G$a;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v2, v5}, LRe/K3;->e(Lcom/google/android/gms/internal/measurement/P2;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v7

    .line 304
    invoke-virtual {v2, v4}, LRe/K3;->e(Lcom/google/android/gms/internal/measurement/P2;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v8

    .line 308
    invoke-virtual {v2, v6}, LRe/K3;->e(Lcom/google/android/gms/internal/measurement/P2;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v9

    .line 312
    invoke-virtual {v2, v11}, LRe/K3;->e(Lcom/google/android/gms/internal/measurement/P2;)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v10

    .line 316
    const-string v13, "Purpose1"

    .line 317
    .line 318
    invoke-static {v13, v7}, LFi/i;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 319
    .line 320
    .line 321
    const-string v15, "Purpose3"

    .line 322
    .line 323
    invoke-static {v15, v8}, LFi/i;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    move-object/from16 v25, v7

    .line 327
    .line 328
    const-string v7, "Purpose4"

    .line 329
    .line 330
    invoke-static {v7, v9}, LFi/i;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    move-object/from16 v28, v7

    .line 334
    .line 335
    const-string v7, "Purpose7"

    .line 336
    .line 337
    invoke-static {v7, v10}, LFi/i;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    move-object/from16 v30, v7

    .line 341
    .line 342
    move-object/from16 v27, v8

    .line 343
    .line 344
    move-object/from16 v29, v9

    .line 345
    .line 346
    move-object/from16 v31, v10

    .line 347
    .line 348
    move-object/from16 v24, v13

    .line 349
    .line 350
    move-object/from16 v26, v15

    .line 351
    .line 352
    filled-new-array/range {v24 .. v31}, [Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object v7

    .line 356
    const/4 v8, 0x4

    .line 357
    const/4 v9, 0x0

    .line 358
    invoke-static {v8, v7, v9}, LUf/m0;->j(I[Ljava/lang/Object;LUf/G$a;)LUf/m0;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    invoke-virtual {v12, v7}, LUf/G$a;->f(Ljava/util/Map;)LUf/G$a;

    .line 363
    .line 364
    .line 365
    move-result-object v7

    .line 366
    invoke-virtual {v2, v5}, LRe/K3;->h(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 367
    .line 368
    .line 369
    move-result v5

    .line 370
    if-eqz v5, :cond_9

    .line 371
    .line 372
    move-object/from16 v25, v20

    .line 373
    .line 374
    goto :goto_a

    .line 375
    :cond_9
    move-object/from16 v25, v21

    .line 376
    .line 377
    :goto_a
    invoke-virtual {v2, v4}, LRe/K3;->h(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 378
    .line 379
    .line 380
    move-result v4

    .line 381
    if-eqz v4, :cond_a

    .line 382
    .line 383
    move-object/from16 v27, v20

    .line 384
    .line 385
    goto :goto_b

    .line 386
    :cond_a
    move-object/from16 v27, v21

    .line 387
    .line 388
    :goto_b
    invoke-virtual {v2, v6}, LRe/K3;->h(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 389
    .line 390
    .line 391
    move-result v4

    .line 392
    if-eqz v4, :cond_b

    .line 393
    .line 394
    move-object/from16 v29, v20

    .line 395
    .line 396
    goto :goto_c

    .line 397
    :cond_b
    move-object/from16 v29, v21

    .line 398
    .line 399
    :goto_c
    invoke-virtual {v2, v11}, LRe/K3;->h(Lcom/google/android/gms/internal/measurement/P2;)Z

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    if-eqz v4, :cond_c

    .line 404
    .line 405
    move-object/from16 v31, v20

    .line 406
    .line 407
    goto :goto_d

    .line 408
    :cond_c
    move-object/from16 v31, v21

    .line 409
    .line 410
    :goto_d
    new-instance v4, Ljava/lang/String;

    .line 411
    .line 412
    iget-object v2, v2, LRe/K3;->d:[C

    .line 413
    .line 414
    invoke-direct {v4, v2}, Ljava/lang/String;-><init>([C)V

    .line 415
    .line 416
    .line 417
    const-string v26, "AuthorizePurpose3"

    .line 418
    .line 419
    const-string v28, "AuthorizePurpose4"

    .line 420
    .line 421
    const-string v24, "AuthorizePurpose1"

    .line 422
    .line 423
    const-string v30, "AuthorizePurpose7"

    .line 424
    .line 425
    const-string v32, "PurposeDiagnostics"

    .line 426
    .line 427
    move-object/from16 v33, v4

    .line 428
    .line 429
    filled-new-array/range {v24 .. v33}, [Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    move-result-object v2

    .line 433
    const/4 v4, 0x5

    .line 434
    const/4 v9, 0x0

    .line 435
    invoke-static {v4, v2, v9}, LUf/m0;->j(I[Ljava/lang/Object;LUf/G$a;)LUf/m0;

    .line 436
    .line 437
    .line 438
    move-result-object v2

    .line 439
    invoke-virtual {v7, v2}, LUf/G$a;->f(Ljava/util/Map;)LUf/G$a;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    invoke-virtual {v2}, LUf/G$a;->c()LUf/G;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    invoke-direct {v1, v2}, LRe/I3;-><init>(Ljava/util/Map;)V

    .line 448
    .line 449
    .line 450
    goto/16 :goto_e

    .line 451
    .line 452
    :cond_d
    move-object/from16 v20, v11

    .line 453
    .line 454
    move-object/from16 v21, v12

    .line 455
    .line 456
    move-object/from16 v23, v13

    .line 457
    .line 458
    const-string v4, "IABTCF_VendorConsents"

    .line 459
    .line 460
    invoke-static {v1, v4}, LRe/K3;->d(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v4

    .line 464
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 465
    .line 466
    .line 467
    move-result v5

    .line 468
    if-nez v5, :cond_e

    .line 469
    .line 470
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 471
    .line 472
    .line 473
    move-result v5

    .line 474
    const/16 v6, 0x2f2

    .line 475
    .line 476
    if-le v5, v6, :cond_e

    .line 477
    .line 478
    invoke-virtual {v4, v6}, Ljava/lang/String;->charAt(I)C

    .line 479
    .line 480
    .line 481
    move-result v4

    .line 482
    invoke-static {v4}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    const-string v5, "GoogleConsent"

    .line 487
    .line 488
    invoke-virtual {v2, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    :cond_e
    const-string v4, "IABTCF_gdprApplies"

    .line 492
    .line 493
    invoke-static {v1, v4}, LRe/K3;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)I

    .line 494
    .line 495
    .line 496
    move-result v4

    .line 497
    const/4 v5, -0x1

    .line 498
    if-eq v4, v5, :cond_f

    .line 499
    .line 500
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v4

    .line 504
    invoke-virtual {v2, v10, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    :cond_f
    const-string v4, "IABTCF_EnableAdvertiserConsentMode"

    .line 508
    .line 509
    invoke-static {v1, v4}, LRe/K3;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)I

    .line 510
    .line 511
    .line 512
    move-result v4

    .line 513
    if-eq v4, v5, :cond_10

    .line 514
    .line 515
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    invoke-virtual {v2, v9, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 520
    .line 521
    .line 522
    :cond_10
    const-string v4, "IABTCF_PolicyVersion"

    .line 523
    .line 524
    invoke-static {v1, v4}, LRe/K3;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)I

    .line 525
    .line 526
    .line 527
    move-result v4

    .line 528
    if-eq v4, v5, :cond_11

    .line 529
    .line 530
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v4

    .line 534
    invoke-virtual {v2, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 535
    .line 536
    .line 537
    :cond_11
    const-string v4, "IABTCF_PurposeConsents"

    .line 538
    .line 539
    invoke-static {v1, v4}, LRe/K3;->d(Landroid/content/SharedPreferences;Ljava/lang/String;)Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object v4

    .line 543
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 544
    .line 545
    .line 546
    move-result v6

    .line 547
    if-nez v6, :cond_12

    .line 548
    .line 549
    const-string v6, "PurposeConsents"

    .line 550
    .line 551
    invoke-virtual {v2, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    :cond_12
    const-string v4, "IABTCF_CmpSdkID"

    .line 555
    .line 556
    invoke-static {v1, v4}, LRe/K3;->a(Landroid/content/SharedPreferences;Ljava/lang/String;)I

    .line 557
    .line 558
    .line 559
    move-result v1

    .line 560
    if-eq v1, v5, :cond_13

    .line 561
    .line 562
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object v1

    .line 566
    invoke-virtual {v2, v7, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    :cond_13
    new-instance v1, LRe/I3;

    .line 570
    .line 571
    invoke-direct {v1, v2}, LRe/I3;-><init>(Ljava/util/Map;)V

    .line 572
    .line 573
    .line 574
    :goto_e
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 575
    .line 576
    .line 577
    move-result-object v2

    .line 578
    const-string v4, "Tcf preferences read"

    .line 579
    .line 580
    iget-object v2, v2, LRe/m0;->H:LRe/o0;

    .line 581
    .line 582
    invoke-virtual {v2, v1, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 583
    .line 584
    .line 585
    iget-object v2, v0, LRe/u1;->a:LRe/R0;

    .line 586
    .line 587
    iget-object v4, v2, LRe/R0;->g:LRe/j;

    .line 588
    .line 589
    const/4 v9, 0x0

    .line 590
    invoke-virtual {v4, v9, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 591
    .line 592
    .line 593
    move-result v3

    .line 594
    iget-object v2, v2, LRe/R0;->H:Lse/a;

    .line 595
    .line 596
    const-string v4, "_tcf"

    .line 597
    .line 598
    const-string v5, "auto"

    .line 599
    .line 600
    const-string v6, "_tcfd"

    .line 601
    .line 602
    const/16 v7, -0x1e

    .line 603
    .line 604
    const-string v8, "Consent generated from Tcf"

    .line 605
    .line 606
    if-eqz v3, :cond_1e

    .line 607
    .line 608
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 609
    .line 610
    .line 611
    move-result-object v3

    .line 612
    invoke-virtual {v3}, LRe/u1;->g()V

    .line 613
    .line 614
    .line 615
    invoke-virtual {v3}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 616
    .line 617
    .line 618
    move-result-object v3

    .line 619
    const-string v9, "stored_tcf_param"

    .line 620
    .line 621
    invoke-interface {v3, v9, v14}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v3

    .line 625
    new-instance v9, Ljava/util/HashMap;

    .line 626
    .line 627
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 628
    .line 629
    .line 630
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 631
    .line 632
    .line 633
    move-result v10

    .line 634
    if-eqz v10, :cond_14

    .line 635
    .line 636
    new-instance v3, LRe/I3;

    .line 637
    .line 638
    invoke-direct {v3, v9}, LRe/I3;-><init>(Ljava/util/Map;)V

    .line 639
    .line 640
    .line 641
    goto :goto_11

    .line 642
    :cond_14
    const-string v10, ";"

    .line 643
    .line 644
    invoke-virtual {v3, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object v3

    .line 648
    array-length v10, v3

    .line 649
    const/4 v11, 0x0

    .line 650
    move v12, v11

    .line 651
    :goto_f
    if-ge v12, v10, :cond_16

    .line 652
    .line 653
    aget-object v13, v3, v12

    .line 654
    .line 655
    const-string v14, "="

    .line 656
    .line 657
    invoke-virtual {v13, v14}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 658
    .line 659
    .line 660
    move-result-object v13

    .line 661
    array-length v14, v13

    .line 662
    const/4 v15, 0x2

    .line 663
    if-lt v14, v15, :cond_15

    .line 664
    .line 665
    sget-object v14, LRe/K3;->o:LUf/l0;

    .line 666
    .line 667
    aget-object v15, v13, v11

    .line 668
    .line 669
    invoke-virtual {v14, v15}, LUf/E;->contains(Ljava/lang/Object;)Z

    .line 670
    .line 671
    .line 672
    move-result v14

    .line 673
    if-eqz v14, :cond_15

    .line 674
    .line 675
    aget-object v14, v13, v11

    .line 676
    .line 677
    const/16 v18, 0x1

    .line 678
    .line 679
    aget-object v13, v13, v18

    .line 680
    .line 681
    invoke-virtual {v9, v14, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 682
    .line 683
    .line 684
    goto :goto_10

    .line 685
    :cond_15
    const/16 v18, 0x1

    .line 686
    .line 687
    :goto_10
    add-int/lit8 v12, v12, 0x1

    .line 688
    .line 689
    goto :goto_f

    .line 690
    :cond_16
    new-instance v3, LRe/I3;

    .line 691
    .line 692
    invoke-direct {v3, v9}, LRe/I3;-><init>(Ljava/util/Map;)V

    .line 693
    .line 694
    .line 695
    :goto_11
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 696
    .line 697
    .line 698
    move-result-object v9

    .line 699
    invoke-virtual {v9, v1}, LRe/x0;->n(LRe/I3;)Z

    .line 700
    .line 701
    .line 702
    move-result v9

    .line 703
    if-eqz v9, :cond_20

    .line 704
    .line 705
    invoke-virtual {v1}, LRe/I3;->a()Landroid/os/Bundle;

    .line 706
    .line 707
    .line 708
    move-result-object v9

    .line 709
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 710
    .line 711
    .line 712
    move-result-object v10

    .line 713
    iget-object v10, v10, LRe/m0;->H:LRe/o0;

    .line 714
    .line 715
    invoke-virtual {v10, v9, v8}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 716
    .line 717
    .line 718
    sget-object v8, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 719
    .line 720
    if-eq v9, v8, :cond_17

    .line 721
    .line 722
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 723
    .line 724
    .line 725
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 726
    .line 727
    .line 728
    move-result-wide v10

    .line 729
    invoke-virtual {v0, v9, v7, v10, v11}, LRe/I1;->v(Landroid/os/Bundle;IJ)V

    .line 730
    .line 731
    .line 732
    :cond_17
    new-instance v2, Landroid/os/Bundle;

    .line 733
    .line 734
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 735
    .line 736
    .line 737
    iget-object v7, v3, LRe/I3;->a:Ljava/util/HashMap;

    .line 738
    .line 739
    invoke-virtual {v7}, Ljava/util/HashMap;->isEmpty()Z

    .line 740
    .line 741
    .line 742
    move-result v8

    .line 743
    if-nez v8, :cond_18

    .line 744
    .line 745
    move-object/from16 v8, v23

    .line 746
    .line 747
    invoke-virtual {v7, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 748
    .line 749
    .line 750
    move-result-object v7

    .line 751
    check-cast v7, Ljava/lang/String;

    .line 752
    .line 753
    if-nez v7, :cond_18

    .line 754
    .line 755
    move-object/from16 v7, v20

    .line 756
    .line 757
    goto :goto_12

    .line 758
    :cond_18
    move-object/from16 v7, v21

    .line 759
    .line 760
    :goto_12
    invoke-virtual {v1}, LRe/I3;->a()Landroid/os/Bundle;

    .line 761
    .line 762
    .line 763
    move-result-object v8

    .line 764
    invoke-virtual {v3}, LRe/I3;->a()Landroid/os/Bundle;

    .line 765
    .line 766
    .line 767
    move-result-object v3

    .line 768
    invoke-virtual {v8}, Landroid/os/BaseBundle;->size()I

    .line 769
    .line 770
    .line 771
    move-result v9

    .line 772
    invoke-virtual {v3}, Landroid/os/BaseBundle;->size()I

    .line 773
    .line 774
    .line 775
    move-result v10

    .line 776
    if-eq v9, v10, :cond_19

    .line 777
    .line 778
    goto :goto_13

    .line 779
    :cond_19
    const-string v9, "ad_storage"

    .line 780
    .line 781
    invoke-virtual {v8, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v10

    .line 785
    invoke-virtual {v3, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 786
    .line 787
    .line 788
    move-result-object v9

    .line 789
    invoke-static {v10, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 790
    .line 791
    .line 792
    move-result v9

    .line 793
    if-nez v9, :cond_1a

    .line 794
    .line 795
    goto :goto_13

    .line 796
    :cond_1a
    const-string v9, "ad_personalization"

    .line 797
    .line 798
    invoke-virtual {v8, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v10

    .line 802
    invoke-virtual {v3, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    move-result-object v9

    .line 806
    invoke-static {v10, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 807
    .line 808
    .line 809
    move-result v9

    .line 810
    if-nez v9, :cond_1b

    .line 811
    .line 812
    goto :goto_13

    .line 813
    :cond_1b
    const-string v9, "ad_user_data"

    .line 814
    .line 815
    invoke-virtual {v8, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 816
    .line 817
    .line 818
    move-result-object v8

    .line 819
    invoke-virtual {v3, v9}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 820
    .line 821
    .line 822
    move-result-object v3

    .line 823
    invoke-static {v8, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 824
    .line 825
    .line 826
    move-result v3

    .line 827
    if-nez v3, :cond_1c

    .line 828
    .line 829
    :goto_13
    move-object/from16 v11, v20

    .line 830
    .line 831
    goto :goto_14

    .line 832
    :cond_1c
    move-object/from16 v11, v21

    .line 833
    .line 834
    :goto_14
    invoke-virtual {v7, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 835
    .line 836
    .line 837
    move-result-object v3

    .line 838
    const-string v7, "_tcfm"

    .line 839
    .line 840
    invoke-virtual {v2, v7, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 841
    .line 842
    .line 843
    iget-object v3, v1, LRe/I3;->a:Ljava/util/HashMap;

    .line 844
    .line 845
    const-string v7, "PurposeDiagnostics"

    .line 846
    .line 847
    invoke-virtual {v3, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v3

    .line 851
    check-cast v3, Ljava/lang/String;

    .line 852
    .line 853
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 854
    .line 855
    .line 856
    move-result v7

    .line 857
    if-eqz v7, :cond_1d

    .line 858
    .line 859
    const-string v3, "200000"

    .line 860
    .line 861
    :cond_1d
    const-string v7, "_tcfd2"

    .line 862
    .line 863
    invoke-virtual {v2, v7, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    invoke-virtual {v1}, LRe/I3;->b()Ljava/lang/String;

    .line 867
    .line 868
    .line 869
    move-result-object v1

    .line 870
    invoke-virtual {v2, v6, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 871
    .line 872
    .line 873
    invoke-virtual {v0, v5, v4, v2}, LRe/I1;->K(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 874
    .line 875
    .line 876
    return-void

    .line 877
    :cond_1e
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 878
    .line 879
    .line 880
    move-result-object v3

    .line 881
    invoke-virtual {v3, v1}, LRe/x0;->n(LRe/I3;)Z

    .line 882
    .line 883
    .line 884
    move-result v3

    .line 885
    if-eqz v3, :cond_20

    .line 886
    .line 887
    invoke-virtual {v1}, LRe/I3;->a()Landroid/os/Bundle;

    .line 888
    .line 889
    .line 890
    move-result-object v3

    .line 891
    invoke-virtual {v0}, LRe/u1;->j()LRe/m0;

    .line 892
    .line 893
    .line 894
    move-result-object v9

    .line 895
    iget-object v9, v9, LRe/m0;->H:LRe/o0;

    .line 896
    .line 897
    invoke-virtual {v9, v3, v8}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 898
    .line 899
    .line 900
    sget-object v8, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 901
    .line 902
    if-eq v3, v8, :cond_1f

    .line 903
    .line 904
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 905
    .line 906
    .line 907
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 908
    .line 909
    .line 910
    move-result-wide v8

    .line 911
    invoke-virtual {v0, v3, v7, v8, v9}, LRe/I1;->v(Landroid/os/Bundle;IJ)V

    .line 912
    .line 913
    .line 914
    :cond_1f
    new-instance v2, Landroid/os/Bundle;

    .line 915
    .line 916
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 917
    .line 918
    .line 919
    invoke-virtual {v1}, LRe/I3;->b()Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object v1

    .line 923
    invoke-virtual {v2, v6, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 924
    .line 925
    .line 926
    invoke-virtual {v0, v5, v4, v2}, LRe/I1;->K(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 927
    .line 928
    .line 929
    :cond_20
    return-void
.end method

.method public final H()V
    .locals 6
    .annotation build Landroid/annotation/TargetApi;
        value = 0x1e
    .end annotation

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LRe/I1;->H:Z

    .line 6
    .line 7
    invoke-virtual {p0}, LRe/I1;->C()Ljava/util/PriorityQueue;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_4

    .line 16
    .line 17
    iget-boolean v1, p0, LRe/I1;->j:Z

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, LRe/I1;->C()Ljava/util/PriorityQueue;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, LRe/O3;

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, LRe/o4;->s0()LZ4/a;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    if-nez v2, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/4 v3, 0x1

    .line 47
    iput-boolean v3, p0, LRe/I1;->j:Z

    .line 48
    .line 49
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    iget-object v3, v3, LRe/m0;->H:LRe/o0;

    .line 54
    .line 55
    const-string v4, "Registering trigger URI"

    .line 56
    .line 57
    iget-object v5, v1, LRe/O3;->a:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v3, v5, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v5}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v2, v3}, LZ4/a;->b(Landroid/net/Uri;)LZf/q;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-nez v2, :cond_3

    .line 71
    .line 72
    iput-boolean v0, p0, LRe/I1;->j:Z

    .line 73
    .line 74
    invoke-virtual {p0}, LRe/I1;->C()Ljava/util/PriorityQueue;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0, v1}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_3
    new-instance v0, LRe/Y1;

    .line 83
    .line 84
    invoke-direct {v0, p0}, LRe/Y1;-><init>(LRe/I1;)V

    .line 85
    .line 86
    .line 87
    new-instance v3, LRe/X1;

    .line 88
    .line 89
    invoke-direct {v3, p0, v1}, LRe/X1;-><init>(LRe/I1;LRe/O3;)V

    .line 90
    .line 91
    .line 92
    new-instance p0, LZf/m$a;

    .line 93
    .line 94
    invoke-direct {p0, v2, v3}, LZf/m$a;-><init>(LZf/q;LZf/l;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v2, p0, v0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 98
    .line 99
    .line 100
    :cond_4
    :goto_0
    return-void
.end method

.method public final I()V
    .locals 14

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, LRe/x0;->H:LRe/A0;

    .line 9
    .line 10
    invoke-virtual {v0}, LRe/A0;->a()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    const-string v2, "unset"

    .line 19
    .line 20
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    iget-object v0, v1, LRe/R0;->H:Lse/a;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    const-string v7, "_npa"

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    const-string v6, "app"

    .line 39
    .line 40
    move-object v2, p0

    .line 41
    invoke-virtual/range {v2 .. v7}, LRe/I1;->q(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_0
    move-object v2, p0

    .line 46
    const-string p0, "true"

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_1

    .line 53
    .line 54
    const-wide/16 v3, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const-wide/16 v3, 0x0

    .line 58
    .line 59
    :goto_0
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object v11

    .line 63
    iget-object p0, v1, LRe/R0;->H:Lse/a;

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 69
    .line 70
    .line 71
    move-result-wide v9

    .line 72
    const-string v12, "app"

    .line 73
    .line 74
    const-string v13, "_npa"

    .line 75
    .line 76
    move-object v8, v2

    .line 77
    invoke-virtual/range {v8 .. v13}, LRe/I1;->q(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    move-object v2, p0

    .line 82
    :goto_1
    invoke-virtual {v1}, LRe/R0;->i()Z

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-eqz p0, :cond_3

    .line 87
    .line 88
    iget-boolean p0, v2, LRe/I1;->U:Z

    .line 89
    .line 90
    if-eqz p0, :cond_3

    .line 91
    .line 92
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    const-string v0, "Recording app launch after enabling measurement for the first time (FE)"

    .line 97
    .line 98
    iget-object p0, p0, LRe/m0;->y:LRe/o0;

    .line 99
    .line 100
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v2}, LRe/I1;->D()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, LRe/O;->l()LRe/B3;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    iget-object p0, p0, LRe/B3;->e:LRe/J3;

    .line 111
    .line 112
    invoke-virtual {p0}, LRe/J3;->a()V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, LRe/u1;->k()LRe/O0;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    new-instance v0, LRe/u0;

    .line 120
    .line 121
    const/4 v1, 0x1

    .line 122
    invoke-direct {v0, v2, v1}, LRe/u0;-><init>(Ljava/lang/Object;I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, v0}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :cond_3
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    const-string v0, "Updating Scion state (FE)"

    .line 134
    .line 135
    iget-object p0, p0, LRe/m0;->y:LRe/o0;

    .line 136
    .line 137
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1}, LRe/R0;->s()LRe/K2;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {p0}, LRe/O;->g()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 148
    .line 149
    .line 150
    const/4 v0, 0x1

    .line 151
    invoke-virtual {p0, v0}, LRe/K2;->B(Z)LRe/k4;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    new-instance v1, LRe/f3;

    .line 156
    .line 157
    invoke-direct {v1, p0, v0}, LRe/f3;-><init>(LRe/K2;LRe/k4;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0, v1}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 161
    .line 162
    .line 163
    return-void
.end method

.method public final J(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, LRe/I1;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final K(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 5
    .line 6
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    move-object v1, p0

    .line 16
    move-object v5, p1

    .line 17
    move-object v6, p2

    .line 18
    move-object v4, p3

    .line 19
    invoke-virtual/range {v1 .. v6}, LRe/I1;->p(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final m()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final p(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V
    .locals 10

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LRe/I1;->d:LRe/E1;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-static {p5}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    move v8, v0

    .line 17
    goto :goto_2

    .line 18
    :cond_1
    :goto_1
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :goto_2
    const/4 v9, 0x1

    .line 21
    const/4 v7, 0x1

    .line 22
    move-object v1, p0

    .line 23
    move-wide v4, p1

    .line 24
    move-object v6, p3

    .line 25
    move-object v2, p4

    .line 26
    move-object v3, p5

    .line 27
    invoke-virtual/range {v1 .. v9}, LRe/I1;->y(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Bundle;ZZZ)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final q(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    .locals 9

    .line 1
    invoke-static {p4}, Lne/m;->e(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p5}, Lne/m;->e(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/O;->g()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 11
    .line 12
    .line 13
    const-string v0, "allow_personalized_ads"

    .line 14
    .line 15
    invoke-virtual {v0, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_4

    .line 20
    .line 21
    instance-of v0, p3, Ljava/lang/String;

    .line 22
    .line 23
    const-string v1, "_npa"

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    move-object v0, p3

    .line 28
    check-cast v0, Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_2

    .line 35
    .line 36
    sget-object p3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 37
    .line 38
    invoke-virtual {v0, p3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    const-string p5, "false"

    .line 43
    .line 44
    invoke-virtual {p5, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    const-wide/16 v2, 0x1

    .line 49
    .line 50
    if-eqz p3, :cond_0

    .line 51
    .line 52
    move-wide v4, v2

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const-wide/16 v4, 0x0

    .line 55
    .line 56
    :goto_0
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 57
    .line 58
    .line 59
    move-result-object p3

    .line 60
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    cmp-long v2, v4, v2

    .line 65
    .line 66
    if-nez v2, :cond_1

    .line 67
    .line 68
    const-string p5, "true"

    .line 69
    .line 70
    :cond_1
    iget-object v0, v0, LRe/x0;->H:LRe/A0;

    .line 71
    .line 72
    invoke-virtual {v0, p5}, LRe/A0;->b(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :goto_1
    move-object p5, v1

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    if-nez p3, :cond_3

    .line 78
    .line 79
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 80
    .line 81
    .line 82
    move-result-object p5

    .line 83
    iget-object p5, p5, LRe/x0;->H:LRe/A0;

    .line 84
    .line 85
    const-string v0, "unset"

    .line 86
    .line 87
    invoke-virtual {p5, v0}, LRe/A0;->b(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    :goto_2
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const-string v1, "non_personalized_ads(_npa)"

    .line 96
    .line 97
    iget-object v0, v0, LRe/m0;->H:LRe/o0;

    .line 98
    .line 99
    const-string v2, "Setting user property(FE)"

    .line 100
    .line 101
    invoke-virtual {v0, v2, v1, p3}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_4
    move-object v6, p3

    .line 105
    move-object v7, p5

    .line 106
    iget-object p3, p0, LRe/u1;->a:LRe/R0;

    .line 107
    .line 108
    invoke-virtual {p3}, LRe/R0;->i()Z

    .line 109
    .line 110
    .line 111
    move-result p5

    .line 112
    if-nez p5, :cond_5

    .line 113
    .line 114
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    const-string p1, "User property not set since app measurement is disabled"

    .line 119
    .line 120
    iget-object p0, p0, LRe/m0;->H:LRe/o0;

    .line 121
    .line 122
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :cond_5
    invoke-virtual {p3}, LRe/R0;->l()Z

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    if-nez p0, :cond_6

    .line 131
    .line 132
    return-void

    .line 133
    :cond_6
    new-instance v3, LRe/i4;

    .line 134
    .line 135
    move-wide v4, p1

    .line 136
    move-object v8, p4

    .line 137
    invoke-direct/range {v3 .. v8}, LRe/i4;-><init>(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-static {p3}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    iget-object p1, p0, LRe/u1;->a:LRe/R0;

    .line 145
    .line 146
    invoke-virtual {p1}, LRe/R0;->p()LRe/e0;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    const/4 p3, 0x0

    .line 158
    invoke-virtual {v3, p2, p3}, LRe/i4;->writeToParcel(Landroid/os/Parcel;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p2}, Landroid/os/Parcel;->marshall()[B

    .line 162
    .line 163
    .line 164
    move-result-object p4

    .line 165
    invoke-virtual {p2}, Landroid/os/Parcel;->recycle()V

    .line 166
    .line 167
    .line 168
    array-length p2, p4

    .line 169
    const/high16 p5, 0x20000

    .line 170
    .line 171
    const/4 v0, 0x1

    .line 172
    if-le p2, p5, :cond_7

    .line 173
    .line 174
    invoke-virtual {p1}, LRe/u1;->j()LRe/m0;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    const-string p2, "User property too long for local database. Sending directly to service"

    .line 179
    .line 180
    iget-object p1, p1, LRe/m0;->g:LRe/o0;

    .line 181
    .line 182
    invoke-virtual {p1, p2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    goto :goto_3

    .line 186
    :cond_7
    invoke-virtual {p1, v0, p4}, LRe/e0;->q(I[B)Z

    .line 187
    .line 188
    .line 189
    move-result p3

    .line 190
    :goto_3
    invoke-virtual {p0, v0}, LRe/K2;->B(Z)LRe/k4;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    new-instance p2, LRe/W2;

    .line 195
    .line 196
    invoke-direct {p2, p0, p1, p3, v3}, LRe/W2;-><init>(LRe/K2;LRe/k4;ZLRe/i4;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0, p2}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 200
    .line 201
    .line 202
    return-void
.end method

.method public final r(LRe/y;Z)V
    .locals 2

    .line 1
    new-instance v0, LO5/a;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1, p1}, LO5/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LRe/O;->g()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, LO5/a;->run()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0, v0}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final s(LRe/y1;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LRe/y1$a;->zzb:LRe/y1$a;

    .line 5
    .line 6
    invoke-virtual {p1, v0}, LRe/y1;->i(LRe/y1$a;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    sget-object v0, LRe/y1$a;->zza:LRe/y1$a;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, LRe/y1;->i(LRe/y1$a;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, LRe/u1;->a:LRe/R0;

    .line 23
    .line 24
    invoke-virtual {p1}, LRe/R0;->s()LRe/K2;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, LRe/K2;->x()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    :cond_1
    move p1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move p1, v1

    .line 37
    :goto_0
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 38
    .line 39
    iget-object v3, v0, LRe/R0;->k:LRe/O0;

    .line 40
    .line 41
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 45
    .line 46
    .line 47
    iget-boolean v0, v0, LRe/R0;->e0:Z

    .line 48
    .line 49
    if-eq p1, v0, :cond_5

    .line 50
    .line 51
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 52
    .line 53
    iget-object v3, v0, LRe/R0;->k:LRe/O0;

    .line 54
    .line 55
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 59
    .line 60
    .line 61
    iput-boolean p1, v0, LRe/R0;->e0:Z

    .line 62
    .line 63
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    const-string v4, "measurement_enabled_from_api"

    .line 75
    .line 76
    invoke-interface {v3, v4}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_3

    .line 81
    .line 82
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-interface {v0, v4, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    goto :goto_1

    .line 95
    :cond_3
    const/4 v0, 0x0

    .line 96
    :goto_1
    if-eqz p1, :cond_4

    .line 97
    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_5

    .line 105
    .line 106
    :cond_4
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0, p1, v1}, LRe/I1;->x(Ljava/lang/Boolean;Z)V

    .line 111
    .line 112
    .line 113
    :cond_5
    return-void
.end method

.method public final t(LRe/y1;Z)V
    .locals 13

    .line 1
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 2
    .line 3
    .line 4
    iget v0, p1, LRe/y1;->b:I

    .line 5
    .line 6
    const/16 v1, -0xa

    .line 7
    .line 8
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    iget-object v2, p1, LRe/y1;->a:Ljava/util/EnumMap;

    .line 11
    .line 12
    sget-object v3, LRe/y1$a;->zza:LRe/y1$a;

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, LRe/A1;

    .line 19
    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    sget-object v2, LRe/A1;->zza:LRe/A1;

    .line 23
    .line 24
    :cond_0
    sget-object v3, LRe/A1;->zza:LRe/A1;

    .line 25
    .line 26
    if-ne v2, v3, :cond_2

    .line 27
    .line 28
    iget-object v2, p1, LRe/y1;->a:Ljava/util/EnumMap;

    .line 29
    .line 30
    sget-object v4, LRe/y1$a;->zzb:LRe/y1$a;

    .line 31
    .line 32
    invoke-virtual {v2, v4}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, LRe/A1;

    .line 37
    .line 38
    if-nez v2, :cond_1

    .line 39
    .line 40
    move-object v2, v3

    .line 41
    :cond_1
    if-ne v2, v3, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    iget-object p0, p0, LRe/m0;->l:LRe/o0;

    .line 48
    .line 49
    const-string p1, "Ignoring empty consent settings"

    .line 50
    .line 51
    invoke-virtual {p0, p1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    iget-object v2, p0, LRe/I1;->h:Ljava/lang/Object;

    .line 56
    .line 57
    monitor-enter v2

    .line 58
    :try_start_0
    iget-object v3, p0, LRe/I1;->L:LRe/y1;

    .line 59
    .line 60
    iget v3, v3, LRe/y1;->b:I

    .line 61
    .line 62
    invoke-static {v0, v3}, LRe/y1;->h(II)Z

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    const/4 v4, 0x0

    .line 67
    if-eqz v3, :cond_6

    .line 68
    .line 69
    iget-object v3, p0, LRe/I1;->L:LRe/y1;

    .line 70
    .line 71
    iget-object v5, p1, LRe/y1;->a:Ljava/util/EnumMap;

    .line 72
    .line 73
    invoke-virtual {v5}, Ljava/util/EnumMap;->keySet()Ljava/util/Set;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    new-array v7, v4, [LRe/y1$a;

    .line 78
    .line 79
    invoke-interface {v6, v7}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    check-cast v6, [LRe/y1$a;

    .line 84
    .line 85
    array-length v7, v6

    .line 86
    move v8, v4

    .line 87
    :goto_0
    const/4 v9, 0x1

    .line 88
    if-ge v8, v7, :cond_4

    .line 89
    .line 90
    aget-object v10, v6, v8

    .line 91
    .line 92
    invoke-virtual {v5, v10}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    check-cast v11, LRe/A1;

    .line 97
    .line 98
    iget-object v12, v3, LRe/y1;->a:Ljava/util/EnumMap;

    .line 99
    .line 100
    invoke-virtual {v12, v10}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    check-cast v10, LRe/A1;

    .line 105
    .line 106
    sget-object v12, LRe/A1;->zzc:LRe/A1;

    .line 107
    .line 108
    if-ne v11, v12, :cond_3

    .line 109
    .line 110
    if-eq v10, v12, :cond_3

    .line 111
    .line 112
    move v3, v9

    .line 113
    goto :goto_1

    .line 114
    :cond_3
    add-int/lit8 v8, v8, 0x1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_4
    move v3, v4

    .line 118
    :goto_1
    sget-object v5, LRe/y1$a;->zzb:LRe/y1$a;

    .line 119
    .line 120
    invoke-virtual {p1, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    if-eqz v6, :cond_5

    .line 125
    .line 126
    iget-object v6, p0, LRe/I1;->L:LRe/y1;

    .line 127
    .line 128
    invoke-virtual {v6, v5}, LRe/y1;->i(LRe/y1$a;)Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-nez v5, :cond_5

    .line 133
    .line 134
    move v4, v9

    .line 135
    goto :goto_2

    .line 136
    :catchall_0
    move-exception v0

    .line 137
    move-object p0, v0

    .line 138
    goto/16 :goto_6

    .line 139
    .line 140
    :cond_5
    :goto_2
    iget-object v5, p0, LRe/I1;->L:LRe/y1;

    .line 141
    .line 142
    invoke-virtual {p1, v5}, LRe/y1;->j(LRe/y1;)LRe/y1;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    iput-object p1, p0, LRe/I1;->L:LRe/y1;

    .line 147
    .line 148
    move v8, v4

    .line 149
    move v4, v9

    .line 150
    :goto_3
    move-object v5, p1

    .line 151
    goto :goto_4

    .line 152
    :cond_6
    move v3, v4

    .line 153
    move v8, v3

    .line 154
    goto :goto_3

    .line 155
    :goto_4
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 156
    if-nez v4, :cond_7

    .line 157
    .line 158
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    iget-object p0, p0, LRe/m0;->x:LRe/o0;

    .line 163
    .line 164
    const-string p1, "Ignoring lower-priority consent settings, proposed settings"

    .line 165
    .line 166
    invoke-virtual {p0, v5, p1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    return-void

    .line 170
    :cond_7
    iget-object p1, p0, LRe/I1;->M:Ljava/util/concurrent/atomic/AtomicLong;

    .line 171
    .line 172
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 173
    .line 174
    .line 175
    move-result-wide v6

    .line 176
    if-eqz v3, :cond_9

    .line 177
    .line 178
    const/4 p1, 0x0

    .line 179
    invoke-virtual {p0, p1}, LRe/I1;->J(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    new-instance v3, LRe/q2;

    .line 183
    .line 184
    move-object v4, p0

    .line 185
    invoke-direct/range {v3 .. v8}, LRe/q2;-><init>(LRe/I1;LRe/y1;JZ)V

    .line 186
    .line 187
    .line 188
    if-eqz p2, :cond_8

    .line 189
    .line 190
    invoke-virtual {v4}, LRe/O;->g()V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v3}, LRe/q2;->run()V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_8
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-virtual {p0, v3}, LRe/O0;->s(Ljava/lang/Runnable;)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :cond_9
    move-object v4, p0

    .line 206
    new-instance v3, LRe/p2;

    .line 207
    .line 208
    invoke-direct/range {v3 .. v8}, LRe/p2;-><init>(LRe/I1;LRe/y1;JZ)V

    .line 209
    .line 210
    .line 211
    if-eqz p2, :cond_a

    .line 212
    .line 213
    invoke-virtual {v4}, LRe/O;->g()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v3}, LRe/p2;->run()V

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :cond_a
    const/16 p0, 0x1e

    .line 221
    .line 222
    if-eq v0, p0, :cond_c

    .line 223
    .line 224
    if-ne v0, v1, :cond_b

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_b
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p0, v3}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 232
    .line 233
    .line 234
    return-void

    .line 235
    :cond_c
    :goto_5
    invoke-virtual {v4}, LRe/u1;->k()LRe/O0;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    invoke-virtual {p0, v3}, LRe/O0;->s(Ljava/lang/Runnable;)V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :goto_6
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 244
    throw p0
.end method

.method public final v(Landroid/os/Bundle;IJ)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LRe/y1;->c:LRe/y1;

    .line 5
    .line 6
    sget-object v0, LRe/z1;->zza:LRe/z1;

    .line 7
    .line 8
    invoke-static {v0}, LRe/z1;->e(LRe/z1;)[LRe/y1$a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    array-length v1, v0

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    const/4 v3, 0x0

    .line 15
    if-ge v2, v1, :cond_3

    .line 16
    .line 17
    aget-object v4, v0, v2

    .line 18
    .line 19
    iget-object v5, v4, LRe/y1$a;->zze:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_2

    .line 26
    .line 27
    iget-object v4, v4, LRe/y1$a;->zze:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    const-string v5, "granted"

    .line 36
    .line 37
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_0

    .line 42
    .line 43
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    const-string v5, "denied"

    .line 47
    .line 48
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_1

    .line 53
    .line 54
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    .line 56
    :cond_1
    :goto_1
    if-nez v3, :cond_2

    .line 57
    .line 58
    move-object v3, v4

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_3
    :goto_2
    if-eqz v3, :cond_4

    .line 64
    .line 65
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-string v1, "Ignoring invalid consent setting"

    .line 70
    .line 71
    iget-object v0, v0, LRe/m0;->l:LRe/o0;

    .line 72
    .line 73
    invoke-virtual {v0, v3, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const-string v1, "Valid consent values are \'granted\', \'denied\'"

    .line 81
    .line 82
    iget-object v0, v0, LRe/m0;->l:LRe/o0;

    .line 83
    .line 84
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_4
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, LRe/O0;->t()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    invoke-static {p2, p1}, LRe/y1;->b(ILandroid/os/Bundle;)LRe/y1;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    iget-object v2, v1, LRe/y1;->a:Ljava/util/EnumMap;

    .line 100
    .line 101
    invoke-virtual {v2}, Ljava/util/EnumMap;->values()Ljava/util/Collection;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    :cond_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    if-eqz v3, :cond_6

    .line 114
    .line 115
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    check-cast v3, LRe/A1;

    .line 120
    .line 121
    sget-object v4, LRe/A1;->zza:LRe/A1;

    .line 122
    .line 123
    if-eq v3, v4, :cond_5

    .line 124
    .line 125
    invoke-virtual {p0, v1, v0}, LRe/I1;->t(LRe/y1;Z)V

    .line 126
    .line 127
    .line 128
    :cond_6
    invoke-static {p2, p1}, LRe/y;->a(ILandroid/os/Bundle;)LRe/y;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    iget-object v2, v1, LRe/y;->e:Ljava/util/EnumMap;

    .line 133
    .line 134
    invoke-virtual {v2}, Ljava/util/EnumMap;->values()Ljava/util/Collection;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    :cond_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    if-eqz v3, :cond_8

    .line 147
    .line 148
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    check-cast v3, LRe/A1;

    .line 153
    .line 154
    sget-object v4, LRe/A1;->zza:LRe/A1;

    .line 155
    .line 156
    if-eq v3, v4, :cond_7

    .line 157
    .line 158
    invoke-virtual {p0, v1, v0}, LRe/I1;->r(LRe/y;Z)V

    .line 159
    .line 160
    .line 161
    :cond_8
    invoke-static {p1}, LRe/y;->c(Landroid/os/Bundle;)Ljava/lang/Boolean;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    if-eqz p1, :cond_b

    .line 166
    .line 167
    const/16 v1, -0x1e

    .line 168
    .line 169
    if-ne p2, v1, :cond_9

    .line 170
    .line 171
    const-string p2, "tcf"

    .line 172
    .line 173
    :goto_3
    move-object v2, p2

    .line 174
    goto :goto_4

    .line 175
    :cond_9
    const-string p2, "app"

    .line 176
    .line 177
    goto :goto_3

    .line 178
    :goto_4
    if-eqz v0, :cond_a

    .line 179
    .line 180
    const-string v6, "allow_personalized_ads"

    .line 181
    .line 182
    invoke-virtual {p1}, Ljava/lang/Boolean;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    move-object v1, p0

    .line 187
    move-object v5, v2

    .line 188
    move-wide v2, p3

    .line 189
    invoke-virtual/range {v1 .. v6}, LRe/I1;->q(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :cond_a
    move-object v1, p0

    .line 194
    move-object v5, v2

    .line 195
    move-wide v2, p3

    .line 196
    invoke-virtual {p1}, Ljava/lang/Boolean;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    move-wide v6, v2

    .line 201
    move-object v2, v5

    .line 202
    const/4 v5, 0x0

    .line 203
    const-string v3, "allow_personalized_ads"

    .line 204
    .line 205
    invoke-virtual/range {v1 .. v7}, LRe/I1;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZJ)V

    .line 206
    .line 207
    .line 208
    :cond_b
    return-void
.end method

.method public final w(Landroid/os/Bundle;J)V
    .locals 12

    .line 1
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Bundle;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    const-string p1, "app_id"

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "Package name should be null when calling setConditionalUserProperty"

    .line 26
    .line 27
    iget-object v1, v1, LRe/m0;->j:LRe/o0;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {v0, p1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-class v1, Ljava/lang/String;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-static {v0, p1, v1, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    const-string p1, "origin"

    .line 42
    .line 43
    invoke-static {v0, p1, v1, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    const-string v3, "name"

    .line 47
    .line 48
    invoke-static {v0, v3, v1, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    const-string v4, "value"

    .line 52
    .line 53
    const-class v5, Ljava/lang/Object;

    .line 54
    .line 55
    invoke-static {v0, v4, v5, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    const-string v5, "trigger_event_name"

    .line 59
    .line 60
    invoke-static {v0, v5, v1, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    const-wide/16 v6, 0x0

    .line 64
    .line 65
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    const-string v9, "trigger_timeout"

    .line 70
    .line 71
    const-class v10, Ljava/lang/Long;

    .line 72
    .line 73
    invoke-static {v0, v9, v10, v8}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    const-string v8, "timed_out_event_name"

    .line 77
    .line 78
    invoke-static {v0, v8, v1, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    const-string v8, "timed_out_event_params"

    .line 82
    .line 83
    const-class v11, Landroid/os/Bundle;

    .line 84
    .line 85
    invoke-static {v0, v8, v11, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    const-string v8, "triggered_event_name"

    .line 89
    .line 90
    invoke-static {v0, v8, v1, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    const-string v8, "triggered_event_params"

    .line 94
    .line 95
    invoke-static {v0, v8, v11, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    const-string v7, "time_to_live"

    .line 103
    .line 104
    invoke-static {v0, v7, v10, v6}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    const-string v6, "expired_event_name"

    .line 108
    .line 109
    invoke-static {v0, v6, v1, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    const-string v1, "expired_event_params"

    .line 113
    .line 114
    invoke-static {v0, v1, v11, v2}, LB3/h;->s(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-static {v1}, Lne/m;->e(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    const-string p1, "creation_timestamp"

    .line 139
    .line 140
    invoke-virtual {v0, p1, p2, p3}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 152
    .line 153
    .line 154
    move-result-object p3

    .line 155
    invoke-virtual {p3, p1}, LRe/o4;->a0(Ljava/lang/String;)I

    .line 156
    .line 157
    .line 158
    move-result p3

    .line 159
    iget-object v1, p0, LRe/u1;->a:LRe/R0;

    .line 160
    .line 161
    if-eqz p3, :cond_1

    .line 162
    .line 163
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    iget-object p2, v1, LRe/R0;->y:LRe/f0;

    .line 168
    .line 169
    invoke-virtual {p2, p1}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 174
    .line 175
    const-string p2, "Invalid conditional user property name"

    .line 176
    .line 177
    invoke-virtual {p0, p1, p2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :cond_1
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 182
    .line 183
    .line 184
    move-result-object p3

    .line 185
    invoke-virtual {p3, p2, p1}, LRe/o4;->m(Ljava/lang/Object;Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    move-result p3

    .line 189
    if-eqz p3, :cond_2

    .line 190
    .line 191
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    iget-object p3, v1, LRe/R0;->y:LRe/f0;

    .line 196
    .line 197
    invoke-virtual {p3, p1}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 202
    .line 203
    const-string p3, "Invalid conditional user property value"

    .line 204
    .line 205
    invoke-virtual {p0, p3, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_2
    invoke-virtual {p0}, LRe/u1;->e()LRe/o4;

    .line 210
    .line 211
    .line 212
    move-result-object p3

    .line 213
    invoke-virtual {p3, p2, p1}, LRe/o4;->g0(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p3

    .line 217
    if-nez p3, :cond_3

    .line 218
    .line 219
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 220
    .line 221
    .line 222
    move-result-object p0

    .line 223
    iget-object p3, v1, LRe/R0;->y:LRe/f0;

    .line 224
    .line 225
    invoke-virtual {p3, p1}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 230
    .line 231
    const-string p3, "Unable to normalize conditional user property value"

    .line 232
    .line 233
    invoke-virtual {p0, p3, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_3
    invoke-static {v0, p3}, LB3/h;->t(Landroid/os/Bundle;Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0, v9}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 241
    .line 242
    .line 243
    move-result-wide p2

    .line 244
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    const-wide/16 v3, 0x1

    .line 253
    .line 254
    const-wide v5, 0x39ef8b000L

    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    if-nez v2, :cond_5

    .line 260
    .line 261
    cmp-long v2, p2, v5

    .line 262
    .line 263
    if-gtz v2, :cond_4

    .line 264
    .line 265
    cmp-long v2, p2, v3

    .line 266
    .line 267
    if-gez v2, :cond_5

    .line 268
    .line 269
    :cond_4
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 270
    .line 271
    .line 272
    move-result-object p0

    .line 273
    iget-object v0, v1, LRe/R0;->y:LRe/f0;

    .line 274
    .line 275
    invoke-virtual {v0, p1}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 280
    .line 281
    .line 282
    move-result-object p2

    .line 283
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 284
    .line 285
    const-string p3, "Invalid conditional user property timeout"

    .line 286
    .line 287
    invoke-virtual {p0, p3, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :cond_5
    invoke-virtual {v0, v7}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 292
    .line 293
    .line 294
    move-result-wide p2

    .line 295
    cmp-long v2, p2, v5

    .line 296
    .line 297
    if-gtz v2, :cond_7

    .line 298
    .line 299
    cmp-long v2, p2, v3

    .line 300
    .line 301
    if-gez v2, :cond_6

    .line 302
    .line 303
    goto :goto_0

    .line 304
    :cond_6
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    new-instance p2, LRe/h2;

    .line 309
    .line 310
    invoke-direct {p2, p0, v0}, LRe/h2;-><init>(LRe/I1;Landroid/os/Bundle;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {p1, p2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 314
    .line 315
    .line 316
    return-void

    .line 317
    :cond_7
    :goto_0
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    iget-object v0, v1, LRe/R0;->y:LRe/f0;

    .line 322
    .line 323
    invoke-virtual {v0, p1}, LRe/f0;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 328
    .line 329
    .line 330
    move-result-object p2

    .line 331
    iget-object p0, p0, LRe/m0;->f:LRe/o0;

    .line 332
    .line 333
    const-string p3, "Invalid conditional user property time to live"

    .line 334
    .line 335
    invoke-virtual {p0, p3, p1, p2}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 336
    .line 337
    .line 338
    return-void
.end method

.method public final x(Ljava/lang/Boolean;Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LRe/O;->g()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LRe/j0;->n()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, LRe/u1;->j()LRe/m0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "Setting app measurement enabled (FE)"

    .line 12
    .line 13
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 14
    .line 15
    invoke-virtual {v0, p1, v1}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, LRe/u1;->g()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "measurement_enabled"

    .line 34
    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 46
    .line 47
    .line 48
    :goto_0
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 49
    .line 50
    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0}, LRe/u1;->d()LRe/x0;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p2}, LRe/u1;->g()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, LRe/x0;->q()Landroid/content/SharedPreferences;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    const-string v0, "measurement_enabled_from_api"

    .line 69
    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    invoke-interface {p2, v0, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    invoke-interface {p2, v0}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 81
    .line 82
    .line 83
    :goto_1
    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 84
    .line 85
    .line 86
    :cond_2
    iget-object p2, p0, LRe/u1;->a:LRe/R0;

    .line 87
    .line 88
    iget-object v0, p2, LRe/R0;->k:LRe/O0;

    .line 89
    .line 90
    invoke-static {v0}, LRe/R0;->h(LRe/x1;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, LRe/O0;->g()V

    .line 94
    .line 95
    .line 96
    iget-boolean p2, p2, LRe/R0;->e0:Z

    .line 97
    .line 98
    if-nez p2, :cond_4

    .line 99
    .line 100
    if-eqz p1, :cond_3

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-nez p1, :cond_3

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_3
    return-void

    .line 110
    :cond_4
    :goto_2
    invoke-virtual {p0}, LRe/I1;->I()V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public final y(Ljava/lang/String;Ljava/lang/String;JLandroid/os/Bundle;ZZZ)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v8, p2

    .line 6
    .line 7
    move-object/from16 v9, p5

    .line 8
    .line 9
    move/from16 v10, p8

    .line 10
    .line 11
    const/4 v11, 0x1

    .line 12
    invoke-static {v7}, Lne/m;->e(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v9}, Lne/m;->h(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, LRe/O;->g()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, LRe/j0;->n()V

    .line 22
    .line 23
    .line 24
    iget-object v12, v1, LRe/u1;->a:LRe/R0;

    .line 25
    .line 26
    invoke-virtual {v12}, LRe/R0;->i()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v1, "Event not sent since app measurement is disabled"

    .line 37
    .line 38
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    invoke-virtual {v12}, LRe/R0;->o()LRe/b0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v0, v0, LRe/b0;->k:Ljava/util/List;

    .line 49
    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    invoke-interface {v0, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_1

    .line 57
    .line 58
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v1, "Dropping non-safelisted event. event name, origin"

    .line 63
    .line 64
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 65
    .line 66
    invoke-virtual {v0, v1, v8, v7}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_1
    iget-boolean v0, v1, LRe/I1;->f:Z

    .line 71
    .line 72
    const/4 v13, 0x0

    .line 73
    if-nez v0, :cond_3

    .line 74
    .line 75
    iput-boolean v11, v1, LRe/I1;->f:Z

    .line 76
    .line 77
    :try_start_0
    iget-boolean v0, v12, LRe/R0;->e:Z
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1

    .line 78
    .line 79
    iget-object v2, v12, LRe/R0;->a:Landroid/content/Context;

    .line 80
    .line 81
    const-string v3, "com.google.android.gms.tagmanager.TagManagerService"

    .line 82
    .line 83
    if-nez v0, :cond_2

    .line 84
    .line 85
    :try_start_1
    invoke-virtual {v2}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {v3, v11, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    goto :goto_0

    .line 94
    :cond_2
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 98
    :goto_0
    :try_start_2
    const-string v3, "initialize"

    .line 99
    .line 100
    const-class v4, Landroid/content/Context;

    .line 101
    .line 102
    filled-new-array {v4}, [Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-virtual {v0, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v0, v13, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 115
    .line 116
    .line 117
    goto :goto_1

    .line 118
    :catch_0
    move-exception v0

    .line 119
    :try_start_3
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    iget-object v2, v2, LRe/m0;->j:LRe/o0;

    .line 124
    .line 125
    const-string v3, "Failed to invoke Tag Manager\'s initialize() method"

    .line 126
    .line 127
    invoke-virtual {v2, v0, v3}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_3 .. :try_end_3} :catch_1

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :catch_1
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const-string v2, "Tag Manager is not found and thus will not be used"

    .line 136
    .line 137
    iget-object v0, v0, LRe/m0;->x:LRe/o0;

    .line 138
    .line 139
    invoke-virtual {v0, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :cond_3
    :goto_1
    const-string v0, "_cmp"

    .line 143
    .line 144
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    iget-object v14, v12, LRe/R0;->H:Lse/a;

    .line 149
    .line 150
    if-eqz v0, :cond_4

    .line 151
    .line 152
    const-string v0, "gclid"

    .line 153
    .line 154
    invoke-virtual {v9, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_4

    .line 159
    .line 160
    invoke-virtual {v9, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v4

    .line 164
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 165
    .line 166
    .line 167
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 168
    .line 169
    .line 170
    move-result-wide v2

    .line 171
    const-string v5, "auto"

    .line 172
    .line 173
    const-string v6, "_lgclid"

    .line 174
    .line 175
    invoke-virtual/range {v1 .. v6}, LRe/I1;->q(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    :cond_4
    const/4 v15, 0x0

    .line 179
    if-eqz p6, :cond_5

    .line 180
    .line 181
    sget-object v0, LRe/o4;->k:[Ljava/lang/String;

    .line 182
    .line 183
    aget-object v0, v0, v15

    .line 184
    .line 185
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_5

    .line 190
    .line 191
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    iget-object v2, v2, LRe/x0;->b0:LRe/z0;

    .line 200
    .line 201
    invoke-virtual {v2}, LRe/z0;->a()Landroid/os/Bundle;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-virtual {v0, v9, v2}, LRe/o4;->D(Landroid/os/Bundle;Landroid/os/Bundle;)V

    .line 206
    .line 207
    .line 208
    :cond_5
    iget-object v0, v12, LRe/R0;->y:LRe/f0;

    .line 209
    .line 210
    iget-object v2, v1, LRe/I1;->Y:LG5/m;

    .line 211
    .line 212
    const/16 v3, 0x28

    .line 213
    .line 214
    if-nez v10, :cond_a

    .line 215
    .line 216
    const-string v4, "_iap"

    .line 217
    .line 218
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    if-nez v4, :cond_a

    .line 223
    .line 224
    iget-object v4, v12, LRe/R0;->x:LRe/o4;

    .line 225
    .line 226
    invoke-static {v4}, LRe/R0;->g(LRe/u1;)V

    .line 227
    .line 228
    .line 229
    const-string v5, "event"

    .line 230
    .line 231
    invoke-virtual {v4, v5, v8}, LRe/o4;->i0(Ljava/lang/String;Ljava/lang/String;)Z

    .line 232
    .line 233
    .line 234
    move-result v6

    .line 235
    const/16 v16, 0x2

    .line 236
    .line 237
    if-nez v6, :cond_6

    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_6
    sget-object v6, LRe/D1;->b:[Ljava/lang/String;

    .line 241
    .line 242
    sget-object v13, LRe/D1;->c:[Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {v4, v5, v6, v13, v8}, LRe/o4;->X(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Z

    .line 245
    .line 246
    .line 247
    move-result v6

    .line 248
    if-nez v6, :cond_7

    .line 249
    .line 250
    const/16 v16, 0xd

    .line 251
    .line 252
    goto :goto_2

    .line 253
    :cond_7
    invoke-virtual {v4, v3, v5, v8}, LRe/o4;->Q(ILjava/lang/String;Ljava/lang/String;)Z

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    if-nez v4, :cond_8

    .line 258
    .line 259
    goto :goto_2

    .line 260
    :cond_8
    move/from16 v16, v15

    .line 261
    .line 262
    :goto_2
    if-eqz v16, :cond_a

    .line 263
    .line 264
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {v0, v8}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    iget-object v1, v1, LRe/m0;->h:LRe/o0;

    .line 273
    .line 274
    const-string v4, "Invalid public event name. Event will not be logged (FE)"

    .line 275
    .line 276
    invoke-virtual {v1, v0, v4}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v12}, LRe/R0;->t()V

    .line 280
    .line 281
    .line 282
    invoke-static {v3, v8, v11}, LRe/o4;->x(ILjava/lang/String;Z)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    if-eqz v8, :cond_9

    .line 287
    .line 288
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 289
    .line 290
    .line 291
    move-result v15

    .line 292
    :cond_9
    invoke-virtual {v12}, LRe/R0;->t()V

    .line 293
    .line 294
    .line 295
    const/4 v1, 0x0

    .line 296
    const-string v3, "_ev"

    .line 297
    .line 298
    move-object/from16 p4, v0

    .line 299
    .line 300
    move-object/from16 p1, v1

    .line 301
    .line 302
    move-object/from16 p0, v2

    .line 303
    .line 304
    move-object/from16 p3, v3

    .line 305
    .line 306
    move/from16 p5, v15

    .line 307
    .line 308
    move/from16 p2, v16

    .line 309
    .line 310
    invoke-static/range {p0 .. p5}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_13

    .line 314
    .line 315
    :cond_a
    invoke-virtual {v1}, LRe/O;->i()LRe/F2;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    invoke-virtual {v4, v15}, LRe/F2;->p(Z)LRe/D2;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    const-string v5, "_sc"

    .line 324
    .line 325
    if-eqz v4, :cond_b

    .line 326
    .line 327
    invoke-virtual {v9, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 328
    .line 329
    .line 330
    move-result v6

    .line 331
    if-nez v6, :cond_b

    .line 332
    .line 333
    iput-boolean v11, v4, LRe/D2;->d:Z

    .line 334
    .line 335
    :cond_b
    if-eqz p6, :cond_c

    .line 336
    .line 337
    if-nez v10, :cond_c

    .line 338
    .line 339
    move v6, v11

    .line 340
    goto :goto_3

    .line 341
    :cond_c
    move v6, v15

    .line 342
    :goto_3
    invoke-static {v4, v9, v6}, LRe/o4;->z(LRe/D2;Landroid/os/Bundle;Z)V

    .line 343
    .line 344
    .line 345
    const-string v4, "am"

    .line 346
    .line 347
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 348
    .line 349
    .line 350
    move-result v13

    .line 351
    invoke-static {v8}, LRe/o4;->m0(Ljava/lang/String;)Z

    .line 352
    .line 353
    .line 354
    move-result v4

    .line 355
    if-eqz p6, :cond_d

    .line 356
    .line 357
    iget-object v6, v1, LRe/I1;->d:LRe/E1;

    .line 358
    .line 359
    if-eqz v6, :cond_d

    .line 360
    .line 361
    if-nez v4, :cond_d

    .line 362
    .line 363
    if-nez v13, :cond_d

    .line 364
    .line 365
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 366
    .line 367
    .line 368
    move-result-object v2

    .line 369
    invoke-virtual {v0, v8}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v3

    .line 373
    invoke-virtual {v0, v9}, LRe/f0;->b(Landroid/os/Bundle;)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v0

    .line 377
    iget-object v2, v2, LRe/m0;->y:LRe/o0;

    .line 378
    .line 379
    const-string v4, "Passing event to registered event handler (FE)"

    .line 380
    .line 381
    invoke-virtual {v2, v4, v3, v0}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    iget-object v0, v1, LRe/I1;->d:LRe/E1;

    .line 385
    .line 386
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    iget-object v0, v1, LRe/I1;->d:LRe/E1;

    .line 390
    .line 391
    move-object v6, v0

    .line 392
    check-cast v6, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$b;

    .line 393
    .line 394
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 395
    .line 396
    .line 397
    :try_start_4
    iget-object v0, v6, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$b;->a:Lcom/google/android/gms/internal/measurement/u0;

    .line 398
    .line 399
    move-wide/from16 v1, p3

    .line 400
    .line 401
    move-object v4, v7

    .line 402
    move-object v5, v8

    .line 403
    move-object v3, v9

    .line 404
    invoke-interface/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/u0;->m1(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_2

    .line 405
    .line 406
    .line 407
    goto/16 :goto_13

    .line 408
    .line 409
    :catch_2
    move-exception v0

    .line 410
    iget-object v1, v6, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService$b;->b:Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;

    .line 411
    .line 412
    iget-object v1, v1, Lcom/google/android/gms/measurement/internal/AppMeasurementDynamiteService;->f:LRe/R0;

    .line 413
    .line 414
    if-eqz v1, :cond_27

    .line 415
    .line 416
    iget-object v1, v1, LRe/R0;->j:LRe/m0;

    .line 417
    .line 418
    invoke-static {v1}, LRe/R0;->h(LRe/x1;)V

    .line 419
    .line 420
    .line 421
    const-string v2, "Event interceptor threw exception"

    .line 422
    .line 423
    iget-object v1, v1, LRe/m0;->j:LRe/o0;

    .line 424
    .line 425
    invoke-virtual {v1, v0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    goto/16 :goto_13

    .line 429
    .line 430
    :cond_d
    invoke-virtual {v12}, LRe/R0;->l()Z

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    if-nez v4, :cond_e

    .line 435
    .line 436
    goto/16 :goto_13

    .line 437
    .line 438
    :cond_e
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 439
    .line 440
    .line 441
    move-result-object v4

    .line 442
    invoke-virtual {v4, v8}, LRe/o4;->n(Ljava/lang/String;)I

    .line 443
    .line 444
    .line 445
    move-result v4

    .line 446
    if-eqz v4, :cond_10

    .line 447
    .line 448
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 449
    .line 450
    .line 451
    move-result-object v5

    .line 452
    invoke-virtual {v0, v8}, LRe/f0;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v0

    .line 456
    iget-object v5, v5, LRe/m0;->h:LRe/o0;

    .line 457
    .line 458
    const-string v6, "Invalid event name. Event will not be logged (FE)"

    .line 459
    .line 460
    invoke-virtual {v5, v0, v6}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 464
    .line 465
    .line 466
    invoke-static {v3, v8, v11}, LRe/o4;->x(ILjava/lang/String;Z)Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    if-eqz v8, :cond_f

    .line 471
    .line 472
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 473
    .line 474
    .line 475
    move-result v15

    .line 476
    :cond_f
    invoke-virtual {v12}, LRe/R0;->t()V

    .line 477
    .line 478
    .line 479
    const-string v1, "_ev"

    .line 480
    .line 481
    const/4 v3, 0x0

    .line 482
    move-object/from16 p4, v0

    .line 483
    .line 484
    move-object/from16 p3, v1

    .line 485
    .line 486
    move-object/from16 p0, v2

    .line 487
    .line 488
    move-object/from16 p1, v3

    .line 489
    .line 490
    move/from16 p2, v4

    .line 491
    .line 492
    move/from16 p5, v15

    .line 493
    .line 494
    invoke-static/range {p0 .. p5}, LRe/o4;->A(LRe/n4;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V

    .line 495
    .line 496
    .line 497
    return-void

    .line 498
    :cond_10
    const-string v0, "_o"

    .line 499
    .line 500
    const-string v2, "_sn"

    .line 501
    .line 502
    const-string v3, "_si"

    .line 503
    .line 504
    filled-new-array {v0, v2, v5, v3}, [Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    move-result-object v2

    .line 508
    invoke-static {v2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 509
    .line 510
    .line 511
    move-result-object v2

    .line 512
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 517
    .line 518
    .line 519
    move-result-object v3

    .line 520
    invoke-virtual {v3, v8, v9, v2, v10}, LRe/o4;->u(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)Landroid/os/Bundle;

    .line 521
    .line 522
    .line 523
    move-result-object v9

    .line 524
    invoke-static {v9}, Lne/m;->h(Ljava/lang/Object;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v1}, LRe/O;->i()LRe/F2;

    .line 528
    .line 529
    .line 530
    move-result-object v2

    .line 531
    invoke-virtual {v2, v15}, LRe/F2;->p(Z)LRe/D2;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    const-string v10, "_ae"

    .line 536
    .line 537
    if-eqz v2, :cond_11

    .line 538
    .line 539
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v2

    .line 543
    if-eqz v2, :cond_11

    .line 544
    .line 545
    invoke-virtual {v1}, LRe/O;->l()LRe/B3;

    .line 546
    .line 547
    .line 548
    move-result-object v2

    .line 549
    iget-object v2, v2, LRe/B3;->f:LRe/H3;

    .line 550
    .line 551
    iget-object v5, v2, LRe/H3;->d:LRe/B3;

    .line 552
    .line 553
    iget-object v5, v5, LRe/u1;->a:LRe/R0;

    .line 554
    .line 555
    iget-object v5, v5, LRe/R0;->H:Lse/a;

    .line 556
    .line 557
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 558
    .line 559
    .line 560
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 561
    .line 562
    .line 563
    move-result-wide v5

    .line 564
    const-wide/16 p5, 0x0

    .line 565
    .line 566
    iget-wide v3, v2, LRe/H3;->b:J

    .line 567
    .line 568
    sub-long v3, v5, v3

    .line 569
    .line 570
    iput-wide v5, v2, LRe/H3;->b:J

    .line 571
    .line 572
    cmp-long v2, v3, p5

    .line 573
    .line 574
    if-lez v2, :cond_12

    .line 575
    .line 576
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 577
    .line 578
    .line 579
    move-result-object v2

    .line 580
    invoke-virtual {v2, v9, v3, v4}, LRe/o4;->C(Landroid/os/Bundle;J)V

    .line 581
    .line 582
    .line 583
    goto :goto_4

    .line 584
    :cond_11
    const-wide/16 p5, 0x0

    .line 585
    .line 586
    :cond_12
    :goto_4
    const-string v2, "auto"

    .line 587
    .line 588
    invoke-virtual {v2, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 589
    .line 590
    .line 591
    move-result v2

    .line 592
    const-string v3, "_ffr"

    .line 593
    .line 594
    if-nez v2, :cond_17

    .line 595
    .line 596
    const-string v2, "_ssr"

    .line 597
    .line 598
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v2

    .line 602
    if-eqz v2, :cond_17

    .line 603
    .line 604
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 605
    .line 606
    .line 607
    move-result-object v2

    .line 608
    invoke-virtual {v9, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v3

    .line 612
    sget v4, Lse/g;->a:I

    .line 613
    .line 614
    if-eqz v3, :cond_14

    .line 615
    .line 616
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v4

    .line 620
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 621
    .line 622
    .line 623
    move-result v4

    .line 624
    if-eqz v4, :cond_13

    .line 625
    .line 626
    goto :goto_5

    .line 627
    :cond_13
    if-eqz v3, :cond_15

    .line 628
    .line 629
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v3

    .line 633
    goto :goto_6

    .line 634
    :cond_14
    :goto_5
    const/4 v3, 0x0

    .line 635
    :cond_15
    :goto_6
    invoke-virtual {v2}, LRe/u1;->d()LRe/x0;

    .line 636
    .line 637
    .line 638
    move-result-object v4

    .line 639
    iget-object v4, v4, LRe/x0;->Y:LRe/A0;

    .line 640
    .line 641
    invoke-virtual {v4}, LRe/A0;->a()Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    move-result-object v4

    .line 645
    invoke-static {v3, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 646
    .line 647
    .line 648
    move-result v4

    .line 649
    if-eqz v4, :cond_16

    .line 650
    .line 651
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    const-string v1, "Not logging duplicate session_start_with_rollout event"

    .line 656
    .line 657
    iget-object v0, v0, LRe/m0;->y:LRe/o0;

    .line 658
    .line 659
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    goto/16 :goto_13

    .line 663
    .line 664
    :cond_16
    invoke-virtual {v2}, LRe/u1;->d()LRe/x0;

    .line 665
    .line 666
    .line 667
    move-result-object v2

    .line 668
    iget-object v2, v2, LRe/x0;->Y:LRe/A0;

    .line 669
    .line 670
    invoke-virtual {v2, v3}, LRe/A0;->b(Ljava/lang/String;)V

    .line 671
    .line 672
    .line 673
    goto :goto_7

    .line 674
    :cond_17
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 675
    .line 676
    .line 677
    move-result v2

    .line 678
    if-eqz v2, :cond_18

    .line 679
    .line 680
    invoke-virtual {v1}, LRe/u1;->e()LRe/o4;

    .line 681
    .line 682
    .line 683
    move-result-object v2

    .line 684
    invoke-virtual {v2}, LRe/u1;->d()LRe/x0;

    .line 685
    .line 686
    .line 687
    move-result-object v2

    .line 688
    iget-object v2, v2, LRe/x0;->Y:LRe/A0;

    .line 689
    .line 690
    invoke-virtual {v2}, LRe/A0;->a()Ljava/lang/String;

    .line 691
    .line 692
    .line 693
    move-result-object v2

    .line 694
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 695
    .line 696
    .line 697
    move-result v4

    .line 698
    if-nez v4, :cond_18

    .line 699
    .line 700
    invoke-virtual {v9, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 701
    .line 702
    .line 703
    :cond_18
    :goto_7
    new-instance v2, Ljava/util/ArrayList;

    .line 704
    .line 705
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 706
    .line 707
    .line 708
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 709
    .line 710
    .line 711
    sget-object v3, LRe/I;->a1:LRe/S;

    .line 712
    .line 713
    iget-object v4, v12, LRe/R0;->g:LRe/j;

    .line 714
    .line 715
    const/4 v5, 0x0

    .line 716
    invoke-virtual {v4, v5, v3}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 717
    .line 718
    .line 719
    move-result v3

    .line 720
    if-eqz v3, :cond_19

    .line 721
    .line 722
    invoke-virtual {v1}, LRe/O;->l()LRe/B3;

    .line 723
    .line 724
    .line 725
    move-result-object v3

    .line 726
    invoke-virtual {v3}, LRe/O;->g()V

    .line 727
    .line 728
    .line 729
    iget-boolean v3, v3, LRe/B3;->d:Z

    .line 730
    .line 731
    goto :goto_8

    .line 732
    :cond_19
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 733
    .line 734
    .line 735
    move-result-object v3

    .line 736
    iget-object v3, v3, LRe/x0;->V:LRe/w0;

    .line 737
    .line 738
    invoke-virtual {v3}, LRe/w0;->b()Z

    .line 739
    .line 740
    .line 741
    move-result v3

    .line 742
    :goto_8
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 743
    .line 744
    .line 745
    move-result-object v4

    .line 746
    iget-object v4, v4, LRe/x0;->Q:LRe/y0;

    .line 747
    .line 748
    invoke-virtual {v4}, LRe/y0;->a()J

    .line 749
    .line 750
    .line 751
    move-result-wide v16

    .line 752
    cmp-long v4, v16, p5

    .line 753
    .line 754
    if-lez v4, :cond_1b

    .line 755
    .line 756
    invoke-virtual {v1}, LRe/u1;->d()LRe/x0;

    .line 757
    .line 758
    .line 759
    move-result-object v4

    .line 760
    move/from16 v16, v11

    .line 761
    .line 762
    move-object/from16 v17, v12

    .line 763
    .line 764
    move-wide/from16 v11, p3

    .line 765
    .line 766
    invoke-virtual {v4, v11, v12}, LRe/x0;->m(J)Z

    .line 767
    .line 768
    .line 769
    move-result v4

    .line 770
    if-eqz v4, :cond_1a

    .line 771
    .line 772
    if-eqz v3, :cond_1a

    .line 773
    .line 774
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 775
    .line 776
    .line 777
    move-result-object v3

    .line 778
    const-string v4, "Current session is expired, remove the session number, ID, and engagement time"

    .line 779
    .line 780
    iget-object v3, v3, LRe/m0;->H:LRe/o0;

    .line 781
    .line 782
    invoke-virtual {v3, v4}, LRe/o0;->b(Ljava/lang/String;)V

    .line 783
    .line 784
    .line 785
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 786
    .line 787
    .line 788
    move-object v4, v2

    .line 789
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 790
    .line 791
    .line 792
    move-result-wide v2

    .line 793
    const-string v6, "_sid"

    .line 794
    .line 795
    move-object/from16 v18, v4

    .line 796
    .line 797
    const/4 v4, 0x0

    .line 798
    move-object/from16 v19, v5

    .line 799
    .line 800
    const-string v5, "auto"

    .line 801
    .line 802
    move/from16 v20, v13

    .line 803
    .line 804
    move-object/from16 v21, v18

    .line 805
    .line 806
    move-object/from16 v18, v14

    .line 807
    .line 808
    move-wide/from16 v13, p5

    .line 809
    .line 810
    move-object/from16 p5, v21

    .line 811
    .line 812
    invoke-virtual/range {v1 .. v6}, LRe/I1;->q(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 813
    .line 814
    .line 815
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 816
    .line 817
    .line 818
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 819
    .line 820
    .line 821
    move-result-wide v2

    .line 822
    const-string v6, "_sno"

    .line 823
    .line 824
    const/4 v4, 0x0

    .line 825
    const-string v5, "auto"

    .line 826
    .line 827
    move-object/from16 v1, p0

    .line 828
    .line 829
    invoke-virtual/range {v1 .. v6}, LRe/I1;->q(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 830
    .line 831
    .line 832
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 833
    .line 834
    .line 835
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 836
    .line 837
    .line 838
    move-result-wide v2

    .line 839
    const-string v6, "_se"

    .line 840
    .line 841
    const/4 v4, 0x0

    .line 842
    const-string v5, "auto"

    .line 843
    .line 844
    move-object/from16 v1, p0

    .line 845
    .line 846
    invoke-virtual/range {v1 .. v6}, LRe/I1;->q(JLjava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 847
    .line 848
    .line 849
    move-object v6, v1

    .line 850
    invoke-virtual {v6}, LRe/u1;->d()LRe/x0;

    .line 851
    .line 852
    .line 853
    move-result-object v1

    .line 854
    iget-object v1, v1, LRe/x0;->T:LRe/y0;

    .line 855
    .line 856
    invoke-virtual {v1, v13, v14}, LRe/y0;->b(J)V

    .line 857
    .line 858
    .line 859
    goto :goto_a

    .line 860
    :cond_1a
    move-object v6, v1

    .line 861
    move-object/from16 v19, v5

    .line 862
    .line 863
    move/from16 v20, v13

    .line 864
    .line 865
    move-object/from16 v18, v14

    .line 866
    .line 867
    :goto_9
    move-wide/from16 v13, p5

    .line 868
    .line 869
    move-object/from16 p5, v2

    .line 870
    .line 871
    goto :goto_a

    .line 872
    :cond_1b
    move-object v6, v1

    .line 873
    move-object/from16 v19, v5

    .line 874
    .line 875
    move/from16 v16, v11

    .line 876
    .line 877
    move-object/from16 v17, v12

    .line 878
    .line 879
    move/from16 v20, v13

    .line 880
    .line 881
    move-object/from16 v18, v14

    .line 882
    .line 883
    move-wide/from16 v11, p3

    .line 884
    .line 885
    goto :goto_9

    .line 886
    :goto_a
    const-string v1, "extend_session"

    .line 887
    .line 888
    invoke-virtual {v9, v1, v13, v14}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 889
    .line 890
    .line 891
    move-result-wide v1

    .line 892
    const-wide/16 v3, 0x1

    .line 893
    .line 894
    cmp-long v1, v1, v3

    .line 895
    .line 896
    if-nez v1, :cond_1c

    .line 897
    .line 898
    invoke-virtual {v6}, LRe/u1;->j()LRe/m0;

    .line 899
    .line 900
    .line 901
    move-result-object v1

    .line 902
    const-string v2, "EXTEND_SESSION param attached: initiate a new session or extend the current active session"

    .line 903
    .line 904
    iget-object v1, v1, LRe/m0;->H:LRe/o0;

    .line 905
    .line 906
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 907
    .line 908
    .line 909
    move-object/from16 v13, v17

    .line 910
    .line 911
    iget-object v1, v13, LRe/R0;->l:LRe/B3;

    .line 912
    .line 913
    invoke-static {v1}, LRe/R0;->e(LRe/j0;)V

    .line 914
    .line 915
    .line 916
    iget-object v1, v1, LRe/B3;->e:LRe/J3;

    .line 917
    .line 918
    invoke-virtual {v1, v11, v12}, LRe/J3;->b(J)V

    .line 919
    .line 920
    .line 921
    goto :goto_b

    .line 922
    :cond_1c
    move-object/from16 v13, v17

    .line 923
    .line 924
    :goto_b
    new-instance v1, Ljava/util/ArrayList;

    .line 925
    .line 926
    invoke-virtual {v9}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 927
    .line 928
    .line 929
    move-result-object v2

    .line 930
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 931
    .line 932
    .line 933
    invoke-static {v1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 934
    .line 935
    .line 936
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 937
    .line 938
    .line 939
    move-result v2

    .line 940
    move v3, v15

    .line 941
    :goto_c
    if-ge v3, v2, :cond_21

    .line 942
    .line 943
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 944
    .line 945
    .line 946
    move-result-object v4

    .line 947
    add-int/lit8 v3, v3, 0x1

    .line 948
    .line 949
    check-cast v4, Ljava/lang/String;

    .line 950
    .line 951
    if-eqz v4, :cond_20

    .line 952
    .line 953
    invoke-virtual {v6}, LRe/u1;->e()LRe/o4;

    .line 954
    .line 955
    .line 956
    invoke-virtual {v9, v4}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 957
    .line 958
    .line 959
    move-result-object v5

    .line 960
    instance-of v14, v5, Landroid/os/Bundle;

    .line 961
    .line 962
    if-eqz v14, :cond_1d

    .line 963
    .line 964
    check-cast v5, Landroid/os/Bundle;

    .line 965
    .line 966
    filled-new-array {v5}, [Landroid/os/Bundle;

    .line 967
    .line 968
    .line 969
    move-result-object v5

    .line 970
    goto :goto_d

    .line 971
    :cond_1d
    instance-of v14, v5, [Landroid/os/Parcelable;

    .line 972
    .line 973
    if-eqz v14, :cond_1e

    .line 974
    .line 975
    check-cast v5, [Landroid/os/Parcelable;

    .line 976
    .line 977
    array-length v14, v5

    .line 978
    const-class v15, [Landroid/os/Bundle;

    .line 979
    .line 980
    invoke-static {v5, v14, v15}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;ILjava/lang/Class;)[Ljava/lang/Object;

    .line 981
    .line 982
    .line 983
    move-result-object v5

    .line 984
    check-cast v5, [Landroid/os/Bundle;

    .line 985
    .line 986
    goto :goto_d

    .line 987
    :cond_1e
    instance-of v14, v5, Ljava/util/ArrayList;

    .line 988
    .line 989
    if-eqz v14, :cond_1f

    .line 990
    .line 991
    check-cast v5, Ljava/util/ArrayList;

    .line 992
    .line 993
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 994
    .line 995
    .line 996
    move-result v14

    .line 997
    new-array v14, v14, [Landroid/os/Bundle;

    .line 998
    .line 999
    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v5

    .line 1003
    check-cast v5, [Landroid/os/Bundle;

    .line 1004
    .line 1005
    goto :goto_d

    .line 1006
    :cond_1f
    move-object/from16 v5, v19

    .line 1007
    .line 1008
    :goto_d
    if-eqz v5, :cond_20

    .line 1009
    .line 1010
    invoke-virtual {v9, v4, v5}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 1011
    .line 1012
    .line 1013
    :cond_20
    const/4 v15, 0x0

    .line 1014
    goto :goto_c

    .line 1015
    :cond_21
    const/4 v9, 0x0

    .line 1016
    :goto_e
    invoke-virtual/range {p5 .. p5}, Ljava/util/ArrayList;->size()I

    .line 1017
    .line 1018
    .line 1019
    move-result v1

    .line 1020
    if-ge v9, v1, :cond_26

    .line 1021
    .line 1022
    move-object/from16 v14, p5

    .line 1023
    .line 1024
    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v1

    .line 1028
    check-cast v1, Landroid/os/Bundle;

    .line 1029
    .line 1030
    if-eqz v9, :cond_22

    .line 1031
    .line 1032
    const-string v2, "_ep"

    .line 1033
    .line 1034
    goto :goto_f

    .line 1035
    :cond_22
    move-object v2, v8

    .line 1036
    :goto_f
    invoke-virtual {v1, v0, v7}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 1037
    .line 1038
    .line 1039
    if-eqz p7, :cond_23

    .line 1040
    .line 1041
    invoke-virtual {v6}, LRe/u1;->e()LRe/o4;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v3

    .line 1045
    invoke-virtual {v3, v1}, LRe/o4;->t(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v1

    .line 1049
    :cond_23
    move-object v15, v1

    .line 1050
    move-object v1, v0

    .line 1051
    new-instance v0, LRe/G;

    .line 1052
    .line 1053
    move-object v3, v1

    .line 1054
    move-object v1, v2

    .line 1055
    new-instance v2, LRe/F;

    .line 1056
    .line 1057
    invoke-direct {v2, v15}, LRe/F;-><init>(Landroid/os/Bundle;)V

    .line 1058
    .line 1059
    .line 1060
    move-object v4, v7

    .line 1061
    move-object v7, v3

    .line 1062
    move-object v3, v4

    .line 1063
    move-wide v4, v11

    .line 1064
    invoke-direct/range {v0 .. v5}, LRe/G;-><init>(Ljava/lang/String;LRe/F;Ljava/lang/String;J)V

    .line 1065
    .line 1066
    .line 1067
    invoke-virtual {v13}, LRe/R0;->s()LRe/K2;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v1

    .line 1071
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1072
    .line 1073
    .line 1074
    invoke-virtual {v1}, LRe/O;->g()V

    .line 1075
    .line 1076
    .line 1077
    invoke-virtual {v1}, LRe/j0;->n()V

    .line 1078
    .line 1079
    .line 1080
    iget-object v2, v1, LRe/u1;->a:LRe/R0;

    .line 1081
    .line 1082
    invoke-virtual {v2}, LRe/R0;->p()LRe/e0;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v2

    .line 1086
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1087
    .line 1088
    .line 1089
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 1090
    .line 1091
    .line 1092
    move-result-object v3

    .line 1093
    const/4 v4, 0x0

    .line 1094
    invoke-virtual {v0, v3, v4}, LRe/G;->writeToParcel(Landroid/os/Parcel;I)V

    .line 1095
    .line 1096
    .line 1097
    invoke-virtual {v3}, Landroid/os/Parcel;->marshall()[B

    .line 1098
    .line 1099
    .line 1100
    move-result-object v4

    .line 1101
    invoke-virtual {v3}, Landroid/os/Parcel;->recycle()V

    .line 1102
    .line 1103
    .line 1104
    array-length v3, v4

    .line 1105
    const/high16 v5, 0x20000

    .line 1106
    .line 1107
    if-le v3, v5, :cond_24

    .line 1108
    .line 1109
    invoke-virtual {v2}, LRe/u1;->j()LRe/m0;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v2

    .line 1113
    const-string v3, "Event is too long for local database. Sending event directly to service"

    .line 1114
    .line 1115
    iget-object v2, v2, LRe/m0;->g:LRe/o0;

    .line 1116
    .line 1117
    invoke-virtual {v2, v3}, LRe/o0;->b(Ljava/lang/String;)V

    .line 1118
    .line 1119
    .line 1120
    const/4 v4, 0x0

    .line 1121
    :goto_10
    move/from16 v2, v16

    .line 1122
    .line 1123
    goto :goto_11

    .line 1124
    :cond_24
    const/4 v3, 0x0

    .line 1125
    invoke-virtual {v2, v3, v4}, LRe/e0;->q(I[B)Z

    .line 1126
    .line 1127
    .line 1128
    move-result v4

    .line 1129
    goto :goto_10

    .line 1130
    :goto_11
    invoke-virtual {v1, v2}, LRe/K2;->B(Z)LRe/k4;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v3

    .line 1134
    new-instance v2, LRe/h3;

    .line 1135
    .line 1136
    invoke-direct {v2, v1, v3, v4, v0}, LRe/h3;-><init>(LRe/K2;LRe/k4;ZLRe/G;)V

    .line 1137
    .line 1138
    .line 1139
    invoke-virtual {v1, v2}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 1140
    .line 1141
    .line 1142
    if-nez v20, :cond_25

    .line 1143
    .line 1144
    iget-object v0, v6, LRe/I1;->e:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 1145
    .line 1146
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v11

    .line 1150
    :goto_12
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 1151
    .line 1152
    .line 1153
    move-result v0

    .line 1154
    if-eqz v0, :cond_25

    .line 1155
    .line 1156
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v0

    .line 1160
    check-cast v0, LRe/H1;

    .line 1161
    .line 1162
    new-instance v3, Landroid/os/Bundle;

    .line 1163
    .line 1164
    invoke-direct {v3, v15}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 1165
    .line 1166
    .line 1167
    move-object/from16 v4, p1

    .line 1168
    .line 1169
    move-wide/from16 v1, p3

    .line 1170
    .line 1171
    move-object v5, v8

    .line 1172
    invoke-interface/range {v0 .. v5}, LRe/H1;->a(JLandroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 1173
    .line 1174
    .line 1175
    goto :goto_12

    .line 1176
    :cond_25
    const/16 v16, 0x1

    .line 1177
    .line 1178
    add-int/lit8 v9, v9, 0x1

    .line 1179
    .line 1180
    move-wide/from16 v11, p3

    .line 1181
    .line 1182
    move-object v0, v7

    .line 1183
    move-object/from16 p5, v14

    .line 1184
    .line 1185
    const/16 v16, 0x1

    .line 1186
    .line 1187
    move-object/from16 v7, p1

    .line 1188
    .line 1189
    goto/16 :goto_e

    .line 1190
    .line 1191
    :cond_26
    invoke-virtual {v6}, LRe/O;->i()LRe/F2;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v0

    .line 1195
    const/4 v3, 0x0

    .line 1196
    invoke-virtual {v0, v3}, LRe/F2;->p(Z)LRe/D2;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v0

    .line 1200
    if-eqz v0, :cond_27

    .line 1201
    .line 1202
    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1203
    .line 1204
    .line 1205
    move-result v0

    .line 1206
    if-eqz v0, :cond_27

    .line 1207
    .line 1208
    invoke-virtual {v6}, LRe/O;->l()LRe/B3;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v0

    .line 1212
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1213
    .line 1214
    .line 1215
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 1216
    .line 1217
    .line 1218
    move-result-wide v1

    .line 1219
    iget-object v0, v0, LRe/B3;->f:LRe/H3;

    .line 1220
    .line 1221
    const/4 v3, 0x1

    .line 1222
    invoke-virtual {v0, v1, v2, v3, v3}, LRe/H3;->a(JZZ)Z

    .line 1223
    .line 1224
    .line 1225
    :cond_27
    :goto_13
    return-void
.end method

.method public final z(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/u1;->a:LRe/R0;

    .line 2
    .line 3
    iget-object v0, v0, LRe/R0;->H:Lse/a;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {p1}, Lne/m;->e(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v2, Landroid/os/Bundle;

    .line 16
    .line 17
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v3, "name"

    .line 21
    .line 22
    invoke-virtual {v2, v3, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string p1, "creation_timestamp"

    .line 26
    .line 27
    invoke-virtual {v2, p1, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 28
    .line 29
    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    const-string p1, "expired_event_name"

    .line 33
    .line 34
    invoke-virtual {v2, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const-string p1, "expired_event_params"

    .line 38
    .line 39
    invoke-virtual {v2, p1, p3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-virtual {p0}, LRe/u1;->k()LRe/O0;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance p2, LRe/k2;

    .line 47
    .line 48
    invoke-direct {p2, p0, v2}, LRe/k2;-><init>(LRe/I1;Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
