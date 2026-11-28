.class public final Lq8/s1;
.super Lq8/r1;
.source "MusicApp"


# static fields
.field public static final d0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public c0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/s1;->d0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "button_b"

    .line 10
    .line 11
    filled-new-array {v1, v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    const/4 v3, 0x2

    .line 17
    filled-new-array {v2, v3}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f0d0158

    .line 22
    .line 23
    .line 24
    filled-new-array {v3, v3}, [I

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Lq8/f1;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/s1;->c0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/s1;->c0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :cond_1
    check-cast p3, Lq8/f1;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/s1;->c0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/s1;->c0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/16 v0, 0x150

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x5f

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 17
    .line 18
    iput-object p2, p0, Lq8/r1;->a0:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    monitor-enter p0

    .line 21
    :try_start_0
    iget-wide p1, p0, Lq8/s1;->c0:J

    .line 22
    .line 23
    const-wide/16 v2, 0x8

    .line 24
    .line 25
    or-long/2addr p1, v2

    .line 26
    iput-wide p1, p0, Lq8/s1;->c0:J

    .line 27
    .line 28
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw p1

    .line 39
    :cond_1
    const/16 v0, 0xd3

    .line 40
    .line 41
    if-ne v0, p1, :cond_2

    .line 42
    .line 43
    check-cast p2, Ljava/lang/Boolean;

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput-boolean p1, p0, Lq8/r1;->b0:Z

    .line 50
    .line 51
    monitor-enter p0

    .line 52
    :try_start_2
    iget-wide p1, p0, Lq8/s1;->c0:J

    .line 53
    .line 54
    const-wide/16 v2, 0x10

    .line 55
    .line 56
    or-long/2addr p1, v2

    .line 57
    iput-wide p1, p0, Lq8/s1;->c0:J

    .line 58
    .line 59
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 60
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 64
    .line 65
    .line 66
    return v1

    .line 67
    :catchall_1
    move-exception p1

    .line 68
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 69
    throw p1

    .line 70
    :cond_2
    const/16 p0, 0x107

    .line 71
    .line 72
    if-ne p0, p1, :cond_3

    .line 73
    .line 74
    check-cast p2, Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    return v1

    .line 80
    :cond_3
    const/4 p0, 0x0

    .line 81
    return p0
.end method

.method public final l()V
    .locals 11

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/s1;->c0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/s1;->c0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/r1;->a0:Lcom/apple/android/music/common/R0;

    .line 10
    .line 11
    iget-boolean v5, p0, Lq8/r1;->b0:Z

    .line 12
    .line 13
    const-wide/16 v6, 0x50

    .line 14
    .line 15
    and-long v8, v0, v6

    .line 16
    .line 17
    cmp-long v8, v8, v2

    .line 18
    .line 19
    if-eqz v8, :cond_4

    .line 20
    .line 21
    if-eqz v8, :cond_1

    .line 22
    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    const-wide/16 v8, 0x500

    .line 26
    .line 27
    :goto_0
    or-long/2addr v0, v8

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const-wide/16 v8, 0x280

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    :goto_1
    if-eqz v5, :cond_2

    .line 33
    .line 34
    iget-object v8, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 35
    .line 36
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object v8

    .line 40
    const v9, 0x7f0803b9

    .line 41
    .line 42
    .line 43
    :goto_2
    invoke-static {v8, v9}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    goto :goto_3

    .line 48
    :cond_2
    iget-object v8, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 49
    .line 50
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    const v9, 0x7f0803bb

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :goto_3
    if-eqz v5, :cond_3

    .line 59
    .line 60
    iget-object v9, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 61
    .line 62
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    const v10, 0x7f0803b3

    .line 67
    .line 68
    .line 69
    :goto_4
    invoke-static {v9, v10}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    goto :goto_5

    .line 74
    :cond_3
    iget-object v9, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 75
    .line 76
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v9

    .line 80
    const v10, 0x7f0803b5

    .line 81
    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    const/4 v8, 0x0

    .line 85
    move-object v9, v8

    .line 86
    :goto_5
    and-long/2addr v6, v0

    .line 87
    cmp-long v6, v6, v2

    .line 88
    .line 89
    if-eqz v6, :cond_5

    .line 90
    .line 91
    iget-object v6, p0, Lq8/r1;->Y:Lq8/f1;

    .line 92
    .line 93
    invoke-virtual {v6, v9}, Lq8/f1;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 94
    .line 95
    .line 96
    iget-object v6, p0, Lq8/r1;->Y:Lq8/f1;

    .line 97
    .line 98
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    invoke-virtual {v6, v7}, Lq8/f1;->s0(Ljava/lang/Boolean;)V

    .line 103
    .line 104
    .line 105
    iget-object v6, p0, Lq8/r1;->Z:Lq8/f1;

    .line 106
    .line 107
    invoke-virtual {v6, v8}, Lq8/f1;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 108
    .line 109
    .line 110
    iget-object v6, p0, Lq8/r1;->Z:Lq8/f1;

    .line 111
    .line 112
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    invoke-virtual {v6, v5}, Lq8/f1;->s0(Ljava/lang/Boolean;)V

    .line 117
    .line 118
    .line 119
    :cond_5
    const-wide/16 v5, 0x40

    .line 120
    .line 121
    and-long/2addr v5, v0

    .line 122
    cmp-long v5, v5, v2

    .line 123
    .line 124
    if-eqz v5, :cond_6

    .line 125
    .line 126
    iget-object v5, p0, Lq8/r1;->Y:Lq8/f1;

    .line 127
    .line 128
    iget-object v6, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 129
    .line 130
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    const v7, 0x7f1407d1

    .line 135
    .line 136
    .line 137
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    invoke-virtual {v5, v6}, Lq8/f1;->q0(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    iget-object v5, p0, Lq8/r1;->Y:Lq8/f1;

    .line 149
    .line 150
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    iget-object v5, p0, Lq8/r1;->Y:Lq8/f1;

    .line 154
    .line 155
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 156
    .line 157
    invoke-virtual {v5, v6}, Lq8/f1;->t0(Ljava/lang/Boolean;)V

    .line 158
    .line 159
    .line 160
    iget-object v5, p0, Lq8/r1;->Z:Lq8/f1;

    .line 161
    .line 162
    iget-object v6, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 163
    .line 164
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 165
    .line 166
    .line 167
    move-result-object v6

    .line 168
    const v7, 0x7f1407da

    .line 169
    .line 170
    .line 171
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-virtual {v5, v6}, Lq8/f1;->o0(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    iget-object v5, p0, Lq8/r1;->Z:Lq8/f1;

    .line 179
    .line 180
    iget-object v6, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 181
    .line 182
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 183
    .line 184
    .line 185
    move-result-object v6

    .line 186
    const v7, 0x7f140a0e

    .line 187
    .line 188
    .line 189
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    invoke-virtual {v5, v6}, Lq8/f1;->q0(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-object v5, p0, Lq8/r1;->Z:Lq8/f1;

    .line 197
    .line 198
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 199
    .line 200
    .line 201
    iget-object v5, p0, Lq8/r1;->Z:Lq8/f1;

    .line 202
    .line 203
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 204
    .line 205
    invoke-virtual {v5, v6}, Lq8/f1;->t0(Ljava/lang/Boolean;)V

    .line 206
    .line 207
    .line 208
    :cond_6
    const-wide/16 v5, 0x48

    .line 209
    .line 210
    and-long/2addr v0, v5

    .line 211
    cmp-long v0, v0, v2

    .line 212
    .line 213
    if-eqz v0, :cond_7

    .line 214
    .line 215
    iget-object v0, p0, Lq8/r1;->Y:Lq8/f1;

    .line 216
    .line 217
    invoke-virtual {v0, v4}, Lq8/f1;->r0(Lcom/apple/android/music/common/R0;)V

    .line 218
    .line 219
    .line 220
    iget-object v0, p0, Lq8/r1;->Z:Lq8/f1;

    .line 221
    .line 222
    invoke-virtual {v0, v4}, Lq8/f1;->r0(Lcom/apple/android/music/common/R0;)V

    .line 223
    .line 224
    .line 225
    :cond_7
    iget-object v0, p0, Lq8/r1;->Y:Lq8/f1;

    .line 226
    .line 227
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 228
    .line 229
    .line 230
    iget-object p0, p0, Lq8/r1;->Z:Lq8/f1;

    .line 231
    .line 232
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 233
    .line 234
    .line 235
    return-void

    .line 236
    :catchall_0
    move-exception v0

    .line 237
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 238
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/s1;->c0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object v0, p0, Lq8/r1;->Y:Lq8/f1;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    iget-object p0, p0, Lq8/r1;->Z:Lq8/f1;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/s1;->c0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/r1;->Y:Lq8/f1;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/r1;->Z:Lq8/f1;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method
