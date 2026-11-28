.class public final Lׅ/t0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final A:Ljava/lang/Object;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/t0;->B:I

    iput-object p2, p0, Lׅ/t0;->A:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lׅ/mc2;Lׅ/y3;)V
    .locals 0

    const/16 p1, 0x1d

    iput p1, p0, Lׅ/t0;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lׅ/t0;->A:Ljava/lang/Object;

    return-void
.end method

.method private final В()V
    .locals 15

    .line 1
    iget-object v0, p0, Lׅ/t0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/g02;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget v1, v0, Lׅ/g02;->X:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    add-int/2addr v1, v2

    .line 10
    iput v1, v0, Lׅ/g02;->X:I

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/g02;->B()Lׅ/zz1;

    .line 13
    .line 14
    .line 15
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 16
    monitor-exit v0

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    :goto_0
    const-wide/16 v4, -0x1

    .line 29
    .line 30
    :try_start_1
    iget-object v6, v1, Lׅ/zz1;->В:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v6}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v6, p0, Lׅ/t0;->A:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v6, Lׅ/g02;

    .line 38
    .line 39
    iget-object v6, v6, Lׅ/g02;->B:Ljava/util/logging/Logger;

    .line 40
    .line 41
    iget-object v7, v1, Lׅ/zz1;->А:Lׅ/f02;

    .line 42
    .line 43
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    sget-object v8, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    .line 47
    .line 48
    invoke-virtual {v6, v8}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 49
    .line 50
    .line 51
    move-result v8

    .line 52
    if-eqz v8, :cond_1

    .line 53
    .line 54
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 55
    .line 56
    .line 57
    move-result-wide v9

    .line 58
    const-string v11, "starting"

    .line 59
    .line 60
    invoke-static {v6, v1, v7, v11}, Lׅ/my1;->B(Ljava/util/logging/Logger;Lׅ/zz1;Lׅ/f02;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catchall_0
    move-exception v2

    .line 65
    goto :goto_2

    .line 66
    :cond_1
    move-wide v9, v4

    .line 67
    :goto_1
    :try_start_2
    invoke-virtual {v1}, Lׅ/zz1;->В()J

    .line 68
    .line 69
    .line 70
    move-result-wide v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 71
    if-eqz v8, :cond_2

    .line 72
    .line 73
    :try_start_3
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 74
    .line 75
    .line 76
    move-result-wide v13

    .line 77
    sub-long/2addr v13, v9

    .line 78
    new-instance v8, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v9, "finished run in "

    .line 84
    .line 85
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-static {v13, v14}, Lׅ/my1;->А(J)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v9

    .line 92
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    invoke-static {v6, v1, v7, v8}, Lׅ/my1;->B(Ljava/util/logging/Logger;Lׅ/zz1;Lׅ/f02;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    iget-object v6, p0, Lׅ/t0;->A:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v6, Lׅ/g02;

    .line 105
    .line 106
    monitor-enter v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 107
    :try_start_4
    invoke-static {v6, v1, v11, v12, v2}, Lׅ/g02;->В(Lׅ/g02;Lׅ/zz1;JZ)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6}, Lׅ/g02;->B()Lׅ/zz1;

    .line 111
    .line 112
    .line 113
    move-result-object v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 114
    :try_start_5
    monitor-exit v6
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 115
    if-nez v7, :cond_3

    .line 116
    .line 117
    invoke-virtual {v0, v3}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_3
    move-object v1, v7

    .line 122
    goto :goto_0

    .line 123
    :catchall_1
    move-exception v2

    .line 124
    :try_start_6
    monitor-exit v6

    .line 125
    throw v2

    .line 126
    :catchall_2
    move-exception v2

    .line 127
    if-eqz v8, :cond_4

    .line 128
    .line 129
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 130
    .line 131
    .line 132
    move-result-wide v11

    .line 133
    sub-long/2addr v11, v9

    .line 134
    new-instance v8, Ljava/lang/StringBuilder;

    .line 135
    .line 136
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 137
    .line 138
    .line 139
    const-string v9, "failed a run in "

    .line 140
    .line 141
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-static {v11, v12}, Lׅ/my1;->А(J)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    invoke-static {v6, v1, v7, v8}, Lׅ/my1;->B(Ljava/util/logging/Logger;Lׅ/zz1;Lׅ/f02;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    :cond_4
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 159
    :goto_2
    :try_start_7
    iget-object v6, p0, Lׅ/t0;->A:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v6, Lׅ/g02;

    .line 162
    .line 163
    monitor-enter v6
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 164
    const/4 v7, 0x0

    .line 165
    :try_start_8
    invoke-static {v6, v1, v4, v5, v7}, Lׅ/g02;->В(Lׅ/g02;Lׅ/zz1;JZ)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 166
    .line 167
    .line 168
    :try_start_9
    monitor-exit v6

    .line 169
    instance-of v1, v2, Ljava/lang/InterruptedException;

    .line 170
    .line 171
    if-eqz v1, :cond_5

    .line 172
    .line 173
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v3}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :catchall_3
    move-exception v1

    .line 185
    goto :goto_3

    .line 186
    :cond_5
    :try_start_a
    throw v2

    .line 187
    :catchall_4
    move-exception v1

    .line 188
    monitor-exit v6

    .line 189
    throw v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 190
    :goto_3
    invoke-virtual {v0, v3}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw v1

    .line 194
    :catchall_5
    move-exception v1

    .line 195
    monitor-exit v0

    .line 196
    throw v1
.end method


# virtual methods
.method public final run()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/t0;->B:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    throw v6

    .line 14
    :pswitch_0
    new-instance v0, Lcom/google/android/gms/common/ConnectionResult;

    .line 15
    .line 16
    invoke-direct {v0, v3}, Lcom/google/android/gms/common/ConnectionResult;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iget-object v2, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Lׅ/yc2;

    .line 22
    .line 23
    iget-object v2, v2, Lׅ/yc2;->К:Lׅ/sx1;

    .line 24
    .line 25
    invoke-virtual {v2, v0}, Lׅ/sx1;->X(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_1
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Lׅ/xz1;

    .line 32
    .line 33
    iget-object v0, v0, Lׅ/xz1;->A:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Lׅ/oc2;

    .line 36
    .line 37
    iget-object v2, v0, Lׅ/oc2;->х:Lׅ/v5;

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const-string v3, " disconnecting because it was signed out."

    .line 48
    .line 49
    iget-object v0, v0, Lׅ/oc2;->х:Lׅ/v5;

    .line 50
    .line 51
    invoke-virtual {v2, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v0, Lׅ/ed;

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Lׅ/ed;->х(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_2
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lׅ/oc2;

    .line 64
    .line 65
    invoke-virtual {v0}, Lׅ/oc2;->В()V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_3
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v0, Lׅ/b92;

    .line 72
    .line 73
    iget-object v2, v0, Lׅ/b92;->l:Lׅ/pg0;

    .line 74
    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    iget-boolean v3, v0, Lׅ/b92;->s:Z

    .line 78
    .line 79
    if-eqz v3, :cond_1

    .line 80
    .line 81
    invoke-virtual {v2}, Lׅ/pg0;->В()F

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    iput v3, v0, Lׅ/b92;->m:F

    .line 86
    .line 87
    iget-boolean v2, v2, Lׅ/pg0;->A:Z

    .line 88
    .line 89
    iput-boolean v7, v0, Lׅ/b92;->s:Z

    .line 90
    .line 91
    if-nez v2, :cond_0

    .line 92
    .line 93
    invoke-virtual {v0}, Lׅ/b92;->C()V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_0
    iget-object v2, v0, Lׅ/b92;->j:[F

    .line 98
    .line 99
    iput-object v2, v0, Lׅ/b92;->i:[F

    .line 100
    .line 101
    iput-object v6, v0, Lׅ/b92;->j:[F

    .line 102
    .line 103
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 104
    .line 105
    .line 106
    :cond_1
    return-void

    .line 107
    :pswitch_4
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 110
    .line 111
    invoke-virtual {v0, v7}, Landroidx/viewpager/widget/ViewPager;->d(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->o()V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :pswitch_5
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, Lׅ/m72;

    .line 121
    .line 122
    invoke-virtual {v0, v7}, Lׅ/m72;->Н(I)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :pswitch_6
    invoke-direct {v1}, Lׅ/t0;->В()V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :pswitch_7
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    .line 133
    .line 134
    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->j0()Z

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :pswitch_8
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v0, Lcom/maxmpz/audioplayer/preference/SkinRestoreDefaultPreference;

    .line 141
    .line 142
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/SkinActionPreference;->getSkinInfo()Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    if-eqz v2, :cond_4

    .line 147
    .line 148
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    const-string v4, "__ThemeManager"

    .line 157
    .line 158
    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    check-cast v3, Lׅ/sv1;

    .line 163
    .line 164
    iget-object v0, v0, Lcom/maxmpz/audioplayer/preference/SkinRestoreDefaultPreference;->x:Lcom/maxmpz/audioplayer/plugin/SkinPageOptions;

    .line 165
    .line 166
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    if-eqz v0, :cond_2

    .line 170
    .line 171
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_2
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 175
    .line 176
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    if-lez v4, :cond_4

    .line 181
    .line 182
    sget-object v4, Lׅ/zu1;->B:Lׅ/zu1;

    .line 183
    .line 184
    invoke-virtual {v4, v2}, Lׅ/zu1;->x(Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Lׅ/c20;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    new-instance v5, Lׅ/d20;

    .line 189
    .line 190
    invoke-direct {v5, v4}, Lׅ/d20;-><init>(Lׅ/l20;)V

    .line 191
    .line 192
    .line 193
    invoke-static {v0, v5}, Lׅ/sv1;->о(Ljava/util/List;Lׅ/d20;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5}, Lׅ/d20;->apply()V

    .line 197
    .line 198
    .line 199
    iget-boolean v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Р:Z

    .line 200
    .line 201
    if-eqz v0, :cond_3

    .line 202
    .line 203
    iget-object v0, v3, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 204
    .line 205
    iget v4, v2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 206
    .line 207
    invoke-static {v0, v7, v4, v7}, Lׅ/sv1;->Х(Lcom/maxmpz/audioplayer/Application;IIZ)V

    .line 208
    .line 209
    .line 210
    :cond_3
    iget-object v0, v2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 211
    .line 212
    iget v2, v2, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 213
    .line 214
    invoke-virtual {v3, v2, v0}, Lׅ/sv1;->p(ILjava/lang/String;)V

    .line 215
    .line 216
    .line 217
    :cond_4
    return-void

    .line 218
    :pswitch_9
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 219
    .line 220
    check-cast v0, Lׅ/cs1;

    .line 221
    .line 222
    iget-boolean v2, v0, Lׅ/yq1;->с:Z

    .line 223
    .line 224
    if-eqz v2, :cond_5

    .line 225
    .line 226
    goto :goto_2

    .line 227
    :cond_5
    invoke-virtual {v0}, Lׅ/cs1;->N()V

    .line 228
    .line 229
    .line 230
    iget-object v2, v0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 231
    .line 232
    iget-object v0, v0, Lׅ/cs1;->q:Lׅ/t0;

    .line 233
    .line 234
    const-wide/16 v3, 0x3e8

    .line 235
    .line 236
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 237
    .line 238
    .line 239
    :goto_2
    return-void

    .line 240
    :pswitch_a
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 241
    .line 242
    check-cast v0, Lׅ/zq1;

    .line 243
    .line 244
    iget-boolean v2, v0, Lׅ/yq1;->с:Z

    .line 245
    .line 246
    if-eqz v2, :cond_6

    .line 247
    .line 248
    goto :goto_3

    .line 249
    :cond_6
    sget-object v2, Lׅ/b41;->В:Lׅ/b41;

    .line 250
    .line 251
    monitor-enter v2

    .line 252
    :try_start_0
    sget v3, Lׅ/b41;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 253
    .line 254
    monitor-exit v2

    .line 255
    iget v2, v0, Lׅ/zq1;->l:I

    .line 256
    .line 257
    if-eq v3, v2, :cond_7

    .line 258
    .line 259
    invoke-virtual {v0}, Lׅ/zq1;->L()V

    .line 260
    .line 261
    .line 262
    :cond_7
    iget-object v2, v0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 263
    .line 264
    iget-object v0, v0, Lׅ/zq1;->q:Lׅ/t0;

    .line 265
    .line 266
    const-wide/16 v3, 0xfa

    .line 267
    .line 268
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 269
    .line 270
    .line 271
    :goto_3
    return-void

    .line 272
    :catchall_0
    move-exception v0

    .line 273
    monitor-exit v2

    .line 274
    throw v0

    .line 275
    :pswitch_b
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 276
    .line 277
    check-cast v0, Lׅ/yq1;

    .line 278
    .line 279
    iget-object v0, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 280
    .line 281
    const v2, 0x7f0d0034

    .line 282
    .line 283
    .line 284
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    const v2, 0x7f0d00d6

    .line 289
    .line 290
    .line 291
    invoke-interface {v0, v2, v7, v7, v6}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    return-void

    .line 295
    :pswitch_c
    :try_start_1
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 296
    .line 297
    check-cast v0, Ljava/lang/Runnable;

    .line 298
    .line 299
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 300
    .line 301
    .line 302
    goto :goto_4

    .line 303
    :catch_0
    move-exception v0

    .line 304
    const-string v2, "Executor"

    .line 305
    .line 306
    const-string v3, "Background execution failure."

    .line 307
    .line 308
    invoke-static {v2, v3, v0}, Lׅ/mr;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 309
    .line 310
    .line 311
    :goto_4
    return-void

    .line 312
    :pswitch_d
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 313
    .line 314
    check-cast v0, Lׅ/pb1;

    .line 315
    .line 316
    invoke-virtual {v0}, Lׅ/pb1;->В()V

    .line 317
    .line 318
    .line 319
    return-void

    .line 320
    :pswitch_e
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v0, Lׅ/dr0;

    .line 323
    .line 324
    iget-object v0, v0, Lׅ/dr0;->A:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 325
    .line 326
    iget-object v2, v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->t:Lׅ/tr0;

    .line 327
    .line 328
    if-eqz v2, :cond_8

    .line 329
    .line 330
    iput-object v6, v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->t:Lׅ/tr0;

    .line 331
    .line 332
    :cond_8
    return-void

    .line 333
    :pswitch_f
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 334
    .line 335
    check-cast v0, Lׅ/xp0;

    .line 336
    .line 337
    iget-object v2, v0, Lׅ/xp0;->y:Lׅ/kq0;

    .line 338
    .line 339
    iget-object v2, v2, Lׅ/kq0;->y:Lׅ/h9;

    .line 340
    .line 341
    iget-object v0, v0, Lׅ/xp0;->Х:Lׅ/ul0;

    .line 342
    .line 343
    iget-object v0, v0, Lׅ/ul0;->A:Ljava/lang/Object;

    .line 344
    .line 345
    check-cast v0, Landroid/os/Messenger;

    .line 346
    .line 347
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    invoke-virtual {v2, v0}, Lׅ/wu1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    return-void

    .line 355
    :pswitch_10
    const-string v2, "\n"

    .line 356
    .line 357
    :goto_5
    :try_start_2
    invoke-static {}, Landroid/os/Looper;->loop()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 358
    .line 359
    .line 360
    goto :goto_5

    .line 361
    :catchall_1
    move-exception v0

    .line 362
    move-object v3, v0

    .line 363
    const-string v0, "Bad notification for startForeground"

    .line 364
    .line 365
    const-string v4, ""

    .line 366
    .line 367
    const-string v8, "crash"

    .line 368
    .line 369
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 370
    .line 371
    .line 372
    move-result-object v9

    .line 373
    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v9

    .line 377
    const-string v10, "java.lang.RuntimeException"

    .line 378
    .line 379
    invoke-virtual {v9, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v9

    .line 383
    if-eqz v9, :cond_b

    .line 384
    .line 385
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 386
    .line 387
    .line 388
    move-result-object v9

    .line 389
    if-eqz v9, :cond_9

    .line 390
    .line 391
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 392
    .line 393
    .line 394
    move-result-object v9

    .line 395
    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v9

    .line 399
    goto :goto_6

    .line 400
    :cond_9
    move-object v9, v6

    .line 401
    :goto_6
    const-string v10, "android.os.DeadSystemRuntimeException"

    .line 402
    .line 403
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v9

    .line 407
    if-eqz v9, :cond_b

    .line 408
    .line 409
    invoke-virtual {v3}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 410
    .line 411
    .line 412
    move-result-object v9

    .line 413
    array-length v10, v9

    .line 414
    const/4 v11, 0x0

    .line 415
    :goto_7
    if-ge v11, v10, :cond_b

    .line 416
    .line 417
    aget-object v12, v9, v11

    .line 418
    .line 419
    invoke-virtual {v12}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v13

    .line 423
    const-string v14, "android.app.ActivityThread"

    .line 424
    .line 425
    invoke-static {v13, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v13

    .line 429
    if-eqz v13, :cond_a

    .line 430
    .line 431
    invoke-virtual {v12}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v12

    .line 435
    const-string v13, "handleUnbindService"

    .line 436
    .line 437
    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 438
    .line 439
    .line 440
    move-result v12

    .line 441
    if-eqz v12, :cond_a

    .line 442
    .line 443
    const-string v0, "System died while unbinding service"

    .line 444
    .line 445
    invoke-static {v8, v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 446
    .line 447
    .line 448
    const/4 v5, 0x1

    .line 449
    const/16 v16, 0x0

    .line 450
    .line 451
    goto/16 :goto_14

    .line 452
    .line 453
    :cond_a
    add-int/lit8 v11, v11, 0x1

    .line 454
    .line 455
    goto :goto_7

    .line 456
    :cond_b
    new-instance v9, Ljava/util/HashSet;

    .line 457
    .line 458
    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    .line 459
    .line 460
    .line 461
    move-object v10, v3

    .line 462
    const/4 v11, 0x0

    .line 463
    :goto_8
    if-eqz v10, :cond_c

    .line 464
    .line 465
    invoke-virtual {v9, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 466
    .line 467
    .line 468
    move-result v12

    .line 469
    if-eqz v12, :cond_c

    .line 470
    .line 471
    instance-of v12, v10, Ljava/lang/Error;

    .line 472
    .line 473
    if-eqz v12, :cond_d

    .line 474
    .line 475
    const/4 v11, 0x0

    .line 476
    :cond_c
    const/16 v16, 0x0

    .line 477
    .line 478
    goto/16 :goto_f

    .line 479
    .line 480
    :cond_d
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 481
    .line 482
    .line 483
    move-result-object v12

    .line 484
    invoke-virtual {v12}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v12

    .line 488
    invoke-virtual {v12}, Ljava/lang/String;->hashCode()I

    .line 489
    .line 490
    .line 491
    move-result v13

    .line 492
    sparse-switch v13, :sswitch_data_0

    .line 493
    .line 494
    .line 495
    :goto_9
    goto :goto_a

    .line 496
    :sswitch_0
    const-string v13, "com.maxmpz.widget.base.BadSkinException"

    .line 497
    .line 498
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v12

    .line 502
    if-nez v12, :cond_e

    .line 503
    .line 504
    goto :goto_9

    .line 505
    :sswitch_1
    const-string v13, "android.view.InflateException"

    .line 506
    .line 507
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 508
    .line 509
    .line 510
    move-result v12

    .line 511
    if-nez v12, :cond_e

    .line 512
    .line 513
    goto :goto_9

    .line 514
    :cond_e
    const/4 v11, 0x1

    .line 515
    :cond_f
    :goto_a
    const/16 v16, 0x0

    .line 516
    .line 517
    goto :goto_e

    .line 518
    :sswitch_2
    const-string v13, "android.content.res.Resources$NotFoundException"

    .line 519
    .line 520
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    move-result v12

    .line 524
    if-nez v12, :cond_10

    .line 525
    .line 526
    goto :goto_9

    .line 527
    :sswitch_3
    const-string v13, "java.io.FileNotFoundException"

    .line 528
    .line 529
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v12

    .line 533
    if-nez v12, :cond_10

    .line 534
    .line 535
    goto :goto_9

    .line 536
    :cond_10
    invoke-virtual {v10}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 537
    .line 538
    .line 539
    move-result-object v12

    .line 540
    array-length v13, v12

    .line 541
    const/4 v14, 0x0

    .line 542
    :goto_b
    if-ge v14, v13, :cond_f

    .line 543
    .line 544
    aget-object v15, v12, v14

    .line 545
    .line 546
    const/16 v16, 0x0

    .line 547
    .line 548
    invoke-virtual {v15}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object v7

    .line 552
    const-string v5, "android.content.res.Resources"

    .line 553
    .line 554
    invoke-static {v7, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    move-result v5

    .line 558
    if-nez v5, :cond_12

    .line 559
    .line 560
    invoke-virtual {v15}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v5

    .line 564
    const-string v7, "android.content.res.ResourcesImpl"

    .line 565
    .line 566
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 567
    .line 568
    .line 569
    move-result v5

    .line 570
    if-eqz v5, :cond_11

    .line 571
    .line 572
    goto :goto_c

    .line 573
    :cond_11
    add-int/lit8 v14, v14, 0x1

    .line 574
    .line 575
    const/4 v7, 0x0

    .line 576
    goto :goto_b

    .line 577
    :cond_12
    :goto_c
    const/4 v11, 0x1

    .line 578
    goto :goto_e

    .line 579
    :sswitch_4
    const/16 v16, 0x0

    .line 580
    .line 581
    const-string v5, "java.lang.UnsupportedOperationException"

    .line 582
    .line 583
    invoke-virtual {v12, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    move-result v5

    .line 587
    if-nez v5, :cond_13

    .line 588
    .line 589
    goto :goto_e

    .line 590
    :cond_13
    invoke-virtual {v10}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 591
    .line 592
    .line 593
    move-result-object v5

    .line 594
    array-length v7, v5

    .line 595
    const/4 v12, 0x0

    .line 596
    :goto_d
    if-ge v12, v7, :cond_15

    .line 597
    .line 598
    aget-object v13, v5, v12

    .line 599
    .line 600
    invoke-virtual {v13}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v13

    .line 604
    const-string v14, "android.content.res.TypedArray"

    .line 605
    .line 606
    invoke-static {v13, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 607
    .line 608
    .line 609
    move-result v13

    .line 610
    if-eqz v13, :cond_14

    .line 611
    .line 612
    goto :goto_c

    .line 613
    :cond_14
    add-int/lit8 v12, v12, 0x1

    .line 614
    .line 615
    goto :goto_d

    .line 616
    :cond_15
    :goto_e
    invoke-virtual {v10}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 617
    .line 618
    .line 619
    move-result-object v10

    .line 620
    const/4 v7, 0x0

    .line 621
    goto/16 :goto_8

    .line 622
    .line 623
    :goto_f
    if-eqz v11, :cond_18

    .line 624
    .line 625
    :try_start_3
    iget-object v5, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 626
    .line 627
    check-cast v5, Lׅ/y0;

    .line 628
    .line 629
    invoke-virtual {v5, v3}, Lׅ/y0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 630
    .line 631
    .line 632
    move-result-object v5

    .line 633
    check-cast v5, Ljava/lang/Boolean;

    .line 634
    .line 635
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 636
    .line 637
    .line 638
    move-result v5

    .line 639
    if-eqz v5, :cond_18

    .line 640
    .line 641
    const-string v0, "Reset external skin after resource failure"

    .line 642
    .line 643
    invoke-static {v8, v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 644
    .line 645
    .line 646
    :cond_16
    :goto_10
    const/4 v5, 0x1

    .line 647
    goto/16 :goto_14

    .line 648
    .line 649
    :catchall_2
    move-exception v0

    .line 650
    const-string v4, "Failed to reset external skin"

    .line 651
    .line 652
    invoke-static {v8, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 653
    .line 654
    .line 655
    :cond_17
    :goto_11
    const/4 v5, 0x0

    .line 656
    goto/16 :goto_14

    .line 657
    .line 658
    :cond_18
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 659
    .line 660
    .line 661
    move-result-object v5

    .line 662
    invoke-virtual {v5}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v5

    .line 666
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v7

    .line 670
    if-nez v7, :cond_19

    .line 671
    .line 672
    goto :goto_11

    .line 673
    :cond_19
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 674
    .line 675
    .line 676
    move-result v9

    .line 677
    const/16 v10, 0x3e

    .line 678
    .line 679
    sparse-switch v9, :sswitch_data_1

    .line 680
    .line 681
    .line 682
    goto :goto_11

    .line 683
    :sswitch_5
    const-string v9, "android.app.RemoteServiceException$CannotPostForegroundServiceNotificationException"

    .line 684
    .line 685
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 686
    .line 687
    .line 688
    move-result v5

    .line 689
    if-nez v5, :cond_1a

    .line 690
    .line 691
    goto :goto_11

    .line 692
    :cond_1a
    invoke-static {v0, v7}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 693
    .line 694
    .line 695
    move-result v0

    .line 696
    if-eqz v0, :cond_17

    .line 697
    .line 698
    invoke-static {v8, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 699
    .line 700
    .line 701
    goto :goto_10

    .line 702
    :sswitch_6
    const-string v0, "java.lang.NullPointerException"

    .line 703
    .line 704
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 705
    .line 706
    .line 707
    move-result v0

    .line 708
    if-nez v0, :cond_1b

    .line 709
    .line 710
    goto :goto_11

    .line 711
    :cond_1b
    const-string v0, "android.content.res.Resources.getConfiguration()"

    .line 712
    .line 713
    invoke-virtual {v7, v0}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 714
    .line 715
    .line 716
    move-result v0

    .line 717
    if-eqz v0, :cond_1c

    .line 718
    .line 719
    invoke-static {v8, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 720
    .line 721
    .line 722
    goto :goto_10

    .line 723
    :cond_1c
    invoke-virtual {v3}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->P([Ljava/lang/Object;)Ljava/lang/Object;

    .line 728
    .line 729
    .line 730
    move-result-object v0

    .line 731
    check-cast v0, Ljava/lang/StackTraceElement;

    .line 732
    .line 733
    if-eqz v0, :cond_1d

    .line 734
    .line 735
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 736
    .line 737
    .line 738
    move-result-object v5

    .line 739
    goto :goto_12

    .line 740
    :cond_1d
    move-object v5, v6

    .line 741
    :goto_12
    const-string v7, "android.os.Handler"

    .line 742
    .line 743
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 744
    .line 745
    .line 746
    move-result v5

    .line 747
    if-eqz v5, :cond_1e

    .line 748
    .line 749
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 750
    .line 751
    .line 752
    move-result-object v0

    .line 753
    const-string v5, "dispatchMessage"

    .line 754
    .line 755
    invoke-static {v0, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 756
    .line 757
    .line 758
    move-result v0

    .line 759
    if-eqz v0, :cond_1e

    .line 760
    .line 761
    invoke-static {v8, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 762
    .line 763
    .line 764
    goto :goto_10

    .line 765
    :cond_1e
    invoke-virtual {v3}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 766
    .line 767
    .line 768
    move-result-object v0

    .line 769
    invoke-static {v0, v2, v6, v10}, Lkotlin/collections/ArraysKt;->о([Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    const-string v5, "dispatchDetachedFromWindow"

    .line 774
    .line 775
    invoke-static {v5, v0}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 776
    .line 777
    .line 778
    move-result v5

    .line 779
    if-eqz v5, :cond_17

    .line 780
    .line 781
    const-string v5, "clearContentView"

    .line 782
    .line 783
    invoke-static {v5, v0}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 784
    .line 785
    .line 786
    move-result v0

    .line 787
    if-eqz v0, :cond_17

    .line 788
    .line 789
    invoke-static {v8, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 790
    .line 791
    .line 792
    goto/16 :goto_10

    .line 793
    .line 794
    :sswitch_7
    const-string v0, "java.lang.IndexOutOfBoundsException"

    .line 795
    .line 796
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 797
    .line 798
    .line 799
    move-result v0

    .line 800
    if-nez v0, :cond_1f

    .line 801
    .line 802
    goto/16 :goto_11

    .line 803
    .line 804
    :cond_1f
    invoke-virtual {v3}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 805
    .line 806
    .line 807
    move-result-object v0

    .line 808
    invoke-static {v0, v2, v6, v10}, Lkotlin/collections/ArraysKt;->о([Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v0

    .line 812
    const-string v4, "OplusLongshotViewDump"

    .line 813
    .line 814
    invoke-static {v4, v0}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 815
    .line 816
    .line 817
    move-result v4

    .line 818
    if-nez v4, :cond_16

    .line 819
    .line 820
    const-string v4, "dispatchScrollCaptureSearch"

    .line 821
    .line 822
    invoke-static {v4, v0}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 823
    .line 824
    .line 825
    move-result v0

    .line 826
    if-eqz v0, :cond_17

    .line 827
    .line 828
    goto/16 :goto_10

    .line 829
    .line 830
    :sswitch_8
    const-string v9, "android.app.RemoteServiceException"

    .line 831
    .line 832
    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 833
    .line 834
    .line 835
    move-result v5

    .line 836
    if-nez v5, :cond_20

    .line 837
    .line 838
    goto/16 :goto_11

    .line 839
    .line 840
    :cond_20
    invoke-virtual {v7, v0}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 841
    .line 842
    .line 843
    move-result v0

    .line 844
    if-eqz v0, :cond_17

    .line 845
    .line 846
    invoke-static {v8, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 847
    .line 848
    .line 849
    goto/16 :goto_10

    .line 850
    .line 851
    :sswitch_9
    const-string v0, "java.lang.IllegalArgumentException"

    .line 852
    .line 853
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 854
    .line 855
    .line 856
    move-result v0

    .line 857
    if-nez v0, :cond_21

    .line 858
    .line 859
    goto/16 :goto_11

    .line 860
    .line 861
    :cond_21
    const-string v0, "Duplicate key in ArrayMap: "

    .line 862
    .line 863
    invoke-static {v0, v7}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 864
    .line 865
    .line 866
    move-result v0

    .line 867
    if-eqz v0, :cond_17

    .line 868
    .line 869
    invoke-static {v8, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 870
    .line 871
    .line 872
    goto/16 :goto_10

    .line 873
    .line 874
    :sswitch_a
    const-string v0, "android.app.RemoteServiceException$BadForegroundServiceNotificationException"

    .line 875
    .line 876
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 877
    .line 878
    .line 879
    move-result v0

    .line 880
    if-nez v0, :cond_22

    .line 881
    .line 882
    goto/16 :goto_11

    .line 883
    .line 884
    :cond_22
    invoke-static {v8, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 885
    .line 886
    .line 887
    goto/16 :goto_10

    .line 888
    .line 889
    :sswitch_b
    const-string v0, "android.app.RemoteServiceException$CannotDeliverBroadcastException"

    .line 890
    .line 891
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 892
    .line 893
    .line 894
    move-result v0

    .line 895
    if-nez v0, :cond_23

    .line 896
    .line 897
    goto/16 :goto_11

    .line 898
    .line 899
    :cond_23
    invoke-static {v8, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 900
    .line 901
    .line 902
    goto/16 :goto_10

    .line 903
    .line 904
    :sswitch_c
    const-string v0, "java.lang.RuntimeException"

    .line 905
    .line 906
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 907
    .line 908
    .line 909
    move-result v0

    .line 910
    if-nez v0, :cond_24

    .line 911
    .line 912
    goto/16 :goto_11

    .line 913
    .line 914
    :cond_24
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 915
    .line 916
    .line 917
    move-result-object v0

    .line 918
    const-string v5, "Error receiving broadcast"

    .line 919
    .line 920
    invoke-static {v7, v5}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 921
    .line 922
    .line 923
    move-result v5

    .line 924
    if-eqz v5, :cond_17

    .line 925
    .line 926
    instance-of v5, v0, Ljava/lang/IllegalArgumentException;

    .line 927
    .line 928
    if-eqz v5, :cond_17

    .line 929
    .line 930
    check-cast v0, Ljava/lang/IllegalArgumentException;

    .line 931
    .line 932
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 933
    .line 934
    .line 935
    move-result-object v0

    .line 936
    if-eqz v0, :cond_25

    .line 937
    .line 938
    const-string v5, "Duplicate key in ArrayMap: android.media.EXTRA_"

    .line 939
    .line 940
    invoke-static {v5, v0}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 941
    .line 942
    .line 943
    move-result v0

    .line 944
    const/4 v5, 0x1

    .line 945
    if-ne v0, v5, :cond_25

    .line 946
    .line 947
    const/4 v0, 0x1

    .line 948
    goto :goto_13

    .line 949
    :cond_25
    const/4 v0, 0x0

    .line 950
    :goto_13
    if-eqz v0, :cond_17

    .line 951
    .line 952
    invoke-static {v8, v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 953
    .line 954
    .line 955
    goto/16 :goto_10

    .line 956
    .line 957
    :goto_14
    if-nez v5, :cond_26

    .line 958
    .line 959
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 960
    .line 961
    .line 962
    move-result-object v0

    .line 963
    if-eqz v0, :cond_27

    .line 964
    .line 965
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 966
    .line 967
    .line 968
    move-result-object v4

    .line 969
    invoke-interface {v0, v4, v3}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 970
    .line 971
    .line 972
    :cond_26
    const/4 v7, 0x0

    .line 973
    goto/16 :goto_5

    .line 974
    .line 975
    :cond_27
    throw v3

    .line 976
    :pswitch_11
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 977
    .line 978
    move-object v2, v0

    .line 979
    check-cast v2, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;

    .line 980
    .line 981
    :try_start_4
    iget-object v0, v2, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->l:Lׅ/zn0;

    .line 982
    .line 983
    if-eqz v0, :cond_28

    .line 984
    .line 985
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/dialogs/LyricsActivity;->О()V

    .line 986
    .line 987
    .line 988
    goto :goto_16

    .line 989
    :catch_1
    move-exception v0

    .line 990
    goto :goto_15

    .line 991
    :cond_28
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    .line 992
    .line 993
    .line 994
    goto :goto_16

    .line 995
    :goto_15
    const-string v3, "LyricsActivity"

    .line 996
    .line 997
    const-string v4, ""

    .line 998
    .line 999
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1000
    .line 1001
    .line 1002
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 1003
    .line 1004
    .line 1005
    :goto_16
    return-void

    .line 1006
    :pswitch_12
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1007
    .line 1008
    check-cast v0, Landroidx/fragment/app/A;

    .line 1009
    .line 1010
    const/4 v5, 0x1

    .line 1011
    invoke-virtual {v0, v5}, Landroidx/fragment/app/A;->с(Z)Z

    .line 1012
    .line 1013
    .line 1014
    return-void

    .line 1015
    :pswitch_13
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1016
    .line 1017
    check-cast v0, Lׅ/ts;

    .line 1018
    .line 1019
    iget-object v2, v0, Lׅ/ts;->B:Ljava/util/ArrayList;

    .line 1020
    .line 1021
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1022
    .line 1023
    .line 1024
    move-result v2

    .line 1025
    if-nez v2, :cond_29

    .line 1026
    .line 1027
    invoke-virtual {v0}, Lׅ/ts;->х()V

    .line 1028
    .line 1029
    .line 1030
    :cond_29
    return-void

    .line 1031
    :pswitch_14
    const/16 v16, 0x0

    .line 1032
    .line 1033
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1034
    .line 1035
    check-cast v0, Lׅ/j30;

    .line 1036
    .line 1037
    iget-object v3, v0, Lׅ/j30;->d:Landroid/animation/ValueAnimator;

    .line 1038
    .line 1039
    iget v5, v0, Lׅ/j30;->e:I

    .line 1040
    .line 1041
    const/4 v6, 0x1

    .line 1042
    if-eq v5, v6, :cond_2a

    .line 1043
    .line 1044
    if-eq v5, v4, :cond_2b

    .line 1045
    .line 1046
    goto :goto_17

    .line 1047
    :cond_2a
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->cancel()V

    .line 1048
    .line 1049
    .line 1050
    :cond_2b
    iput v2, v0, Lׅ/j30;->e:I

    .line 1051
    .line 1052
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v0

    .line 1056
    check-cast v0, Ljava/lang/Float;

    .line 1057
    .line 1058
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 1059
    .line 1060
    .line 1061
    move-result v0

    .line 1062
    new-array v2, v4, [F

    .line 1063
    .line 1064
    aput v0, v2, v16

    .line 1065
    .line 1066
    const/4 v0, 0x0

    .line 1067
    const/16 v17, 0x1

    .line 1068
    .line 1069
    aput v0, v2, v17

    .line 1070
    .line 1071
    invoke-virtual {v3, v2}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 1072
    .line 1073
    .line 1074
    const/16 v0, 0x1f4

    .line 1075
    .line 1076
    int-to-long v4, v0

    .line 1077
    invoke-virtual {v3, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 1078
    .line 1079
    .line 1080
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->start()V

    .line 1081
    .line 1082
    .line 1083
    :goto_17
    return-void

    .line 1084
    :pswitch_15
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1085
    .line 1086
    check-cast v0, Lׅ/kw;

    .line 1087
    .line 1088
    iput-object v6, v0, Lׅ/kw;->O:Lׅ/t0;

    .line 1089
    .line 1090
    invoke-virtual {v0}, Lׅ/kw;->drawableStateChanged()V

    .line 1091
    .line 1092
    .line 1093
    return-void

    .line 1094
    :pswitch_16
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1095
    .line 1096
    check-cast v0, Lׅ/k5;

    .line 1097
    .line 1098
    const/4 v5, 0x1

    .line 1099
    invoke-virtual {v0, v5}, Lׅ/yv;->В(Z)V

    .line 1100
    .line 1101
    .line 1102
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 1103
    .line 1104
    .line 1105
    return-void

    .line 1106
    :pswitch_17
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1107
    .line 1108
    check-cast v0, Lׅ/mt;

    .line 1109
    .line 1110
    iget-object v2, v0, Lׅ/mt;->z1:Lׅ/kt;

    .line 1111
    .line 1112
    iget-object v0, v0, Lׅ/mt;->H1:Landroid/app/Dialog;

    .line 1113
    .line 1114
    invoke-virtual {v2, v0}, Lׅ/kt;->onDismiss(Landroid/content/DialogInterface;)V

    .line 1115
    .line 1116
    .line 1117
    return-void

    .line 1118
    :pswitch_18
    :try_start_5
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1119
    .line 1120
    check-cast v0, Lׅ/jn;

    .line 1121
    .line 1122
    invoke-static {v0}, Lׅ/jn;->В(Lׅ/jn;)V
    :try_end_5
    .catch Ljava/lang/IllegalStateException; {:try_start_5 .. :try_end_5} :catch_3
    .catch Ljava/lang/NullPointerException; {:try_start_5 .. :try_end_5} :catch_2

    .line 1123
    .line 1124
    .line 1125
    goto :goto_1a

    .line 1126
    :catch_2
    move-exception v0

    .line 1127
    goto :goto_18

    .line 1128
    :catch_3
    move-exception v0

    .line 1129
    goto :goto_19

    .line 1130
    :goto_18
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v2

    .line 1134
    const-string v3, "Attempt to invoke virtual method \'android.os.Handler android.app.FragmentHostCallback.getHandler()\' on a null object reference"

    .line 1135
    .line 1136
    invoke-static {v2, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 1137
    .line 1138
    .line 1139
    move-result v2

    .line 1140
    if-eqz v2, :cond_2c

    .line 1141
    .line 1142
    goto :goto_1a

    .line 1143
    :cond_2c
    throw v0

    .line 1144
    :goto_19
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v2

    .line 1148
    const-string v3, "Can not perform this action after onSaveInstanceState"

    .line 1149
    .line 1150
    invoke-static {v2, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 1151
    .line 1152
    .line 1153
    move-result v2

    .line 1154
    if-eqz v2, :cond_2d

    .line 1155
    .line 1156
    :goto_1a
    return-void

    .line 1157
    :cond_2d
    throw v0

    .line 1158
    :pswitch_19
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1159
    .line 1160
    check-cast v0, Lׅ/kf;

    .line 1161
    .line 1162
    iget-object v0, v0, Lׅ/kf;->В:Lׅ/nf;

    .line 1163
    .line 1164
    invoke-virtual {v0}, Lׅ/nf;->А()V

    .line 1165
    .line 1166
    .line 1167
    return-void

    .line 1168
    :pswitch_1a
    const/16 v16, 0x0

    .line 1169
    .line 1170
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1171
    .line 1172
    check-cast v0, Lׅ/sl0;

    .line 1173
    .line 1174
    iget-object v2, v0, Lׅ/sl0;->X:Lׅ/kw;

    .line 1175
    .line 1176
    iget-object v3, v0, Lׅ/sl0;->B:Lׅ/xa;

    .line 1177
    .line 1178
    iget-boolean v4, v0, Lׅ/sl0;->o:Z

    .line 1179
    .line 1180
    if-nez v4, :cond_2e

    .line 1181
    .line 1182
    goto/16 :goto_1d

    .line 1183
    .line 1184
    :cond_2e
    iget-boolean v4, v0, Lׅ/sl0;->O:Z

    .line 1185
    .line 1186
    if-eqz v4, :cond_2f

    .line 1187
    .line 1188
    const/4 v4, 0x0

    .line 1189
    iput-boolean v4, v0, Lׅ/sl0;->O:Z

    .line 1190
    .line 1191
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 1192
    .line 1193
    .line 1194
    move-result-wide v4

    .line 1195
    iput-wide v4, v3, Lׅ/xa;->х:J

    .line 1196
    .line 1197
    const-wide/16 v6, -0x1

    .line 1198
    .line 1199
    iput-wide v6, v3, Lׅ/xa;->X:J

    .line 1200
    .line 1201
    iput-wide v4, v3, Lׅ/xa;->Х:J

    .line 1202
    .line 1203
    const/high16 v4, 0x3f000000    # 0.5f

    .line 1204
    .line 1205
    iput v4, v3, Lׅ/xa;->x:F

    .line 1206
    .line 1207
    :cond_2f
    iget-wide v4, v3, Lׅ/xa;->X:J

    .line 1208
    .line 1209
    const-wide/16 v6, 0x0

    .line 1210
    .line 1211
    cmp-long v8, v4, v6

    .line 1212
    .line 1213
    if-lez v8, :cond_30

    .line 1214
    .line 1215
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 1216
    .line 1217
    .line 1218
    move-result-wide v4

    .line 1219
    iget-wide v8, v3, Lׅ/xa;->X:J

    .line 1220
    .line 1221
    iget v10, v3, Lׅ/xa;->y:I

    .line 1222
    .line 1223
    int-to-long v10, v10

    .line 1224
    add-long/2addr v8, v10

    .line 1225
    cmp-long v10, v4, v8

    .line 1226
    .line 1227
    if-lez v10, :cond_30

    .line 1228
    .line 1229
    :goto_1b
    const/4 v4, 0x0

    .line 1230
    goto :goto_1c

    .line 1231
    :cond_30
    invoke-virtual {v0}, Lׅ/sl0;->х()Z

    .line 1232
    .line 1233
    .line 1234
    move-result v4

    .line 1235
    if-nez v4, :cond_31

    .line 1236
    .line 1237
    goto :goto_1b

    .line 1238
    :goto_1c
    iput-boolean v4, v0, Lׅ/sl0;->o:Z

    .line 1239
    .line 1240
    goto :goto_1d

    .line 1241
    :cond_31
    const/4 v4, 0x0

    .line 1242
    iget-boolean v5, v0, Lׅ/sl0;->о:Z

    .line 1243
    .line 1244
    if-eqz v5, :cond_32

    .line 1245
    .line 1246
    iput-boolean v4, v0, Lׅ/sl0;->о:Z

    .line 1247
    .line 1248
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 1249
    .line 1250
    .line 1251
    move-result-wide v8

    .line 1252
    const/4 v14, 0x0

    .line 1253
    const/4 v15, 0x0

    .line 1254
    const/4 v12, 0x3

    .line 1255
    const/4 v13, 0x0

    .line 1256
    move-wide v10, v8

    .line 1257
    invoke-static/range {v8 .. v15}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v4

    .line 1261
    invoke-virtual {v2, v4}, Lׅ/kw;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 1262
    .line 1263
    .line 1264
    invoke-virtual {v4}, Landroid/view/MotionEvent;->recycle()V

    .line 1265
    .line 1266
    .line 1267
    :cond_32
    iget-wide v4, v3, Lׅ/xa;->Х:J

    .line 1268
    .line 1269
    cmp-long v8, v4, v6

    .line 1270
    .line 1271
    if-eqz v8, :cond_33

    .line 1272
    .line 1273
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 1274
    .line 1275
    .line 1276
    move-result-wide v4

    .line 1277
    invoke-virtual {v3, v4, v5}, Lׅ/xa;->В(J)F

    .line 1278
    .line 1279
    .line 1280
    move-result v6

    .line 1281
    const/high16 v7, -0x3f800000    # -4.0f

    .line 1282
    .line 1283
    mul-float v7, v7, v6

    .line 1284
    .line 1285
    mul-float v7, v7, v6

    .line 1286
    .line 1287
    const/high16 v8, 0x40800000    # 4.0f

    .line 1288
    .line 1289
    mul-float v6, v6, v8

    .line 1290
    .line 1291
    add-float/2addr v6, v7

    .line 1292
    iget-wide v7, v3, Lׅ/xa;->Х:J

    .line 1293
    .line 1294
    sub-long v7, v4, v7

    .line 1295
    .line 1296
    iput-wide v4, v3, Lׅ/xa;->Х:J

    .line 1297
    .line 1298
    long-to-float v4, v7

    .line 1299
    mul-float v4, v4, v6

    .line 1300
    .line 1301
    iget v3, v3, Lׅ/xa;->A:F

    .line 1302
    .line 1303
    mul-float v4, v4, v3

    .line 1304
    .line 1305
    float-to-int v3, v4

    .line 1306
    iget-object v0, v0, Lׅ/sl0;->С:Lׅ/kw;

    .line 1307
    .line 1308
    invoke-virtual {v0, v3}, Landroid/widget/AbsListView;->scrollListBy(I)V

    .line 1309
    .line 1310
    .line 1311
    sget-object v0, Lׅ/j72;->В:Ljava/lang/reflect/Method;

    .line 1312
    .line 1313
    invoke-virtual {v2, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 1314
    .line 1315
    .line 1316
    :goto_1d
    return-void

    .line 1317
    :cond_33
    new-instance v0, Ljava/lang/RuntimeException;

    .line 1318
    .line 1319
    const-string v2, "Cannot compute scroll delta before calling start()"

    .line 1320
    .line 1321
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 1322
    .line 1323
    .line 1324
    throw v0

    .line 1325
    :pswitch_1b
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1326
    .line 1327
    check-cast v0, Lcom/maxmpz/widget/base/AdjustToSoftKeyboardBehavior;

    .line 1328
    .line 1329
    iget-object v2, v0, Lcom/maxmpz/widget/base/AdjustToSoftKeyboardBehavior;->A:Landroid/view/ViewGroup;

    .line 1330
    .line 1331
    invoke-static {v2}, Lׅ/yn1;->у(Landroid/view/ViewGroup;)Lׅ/mm1;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v3

    .line 1335
    if-eqz v3, :cond_37

    .line 1336
    .line 1337
    check-cast v3, Lׅ/rm1;

    .line 1338
    .line 1339
    iget v4, v3, Lׅ/rm1;->X:I

    .line 1340
    .line 1341
    if-eqz v4, :cond_34

    .line 1342
    .line 1343
    const v5, 0x7f0d0133

    .line 1344
    .line 1345
    .line 1346
    if-eq v4, v5, :cond_34

    .line 1347
    .line 1348
    invoke-virtual {v2, v5}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 1349
    .line 1350
    .line 1351
    move-result-object v5

    .line 1352
    check-cast v5, Lׅ/nm1;

    .line 1353
    .line 1354
    if-eqz v5, :cond_34

    .line 1355
    .line 1356
    iget-object v5, v5, Lׅ/nm1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 1357
    .line 1358
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 1359
    .line 1360
    if-eqz v5, :cond_34

    .line 1361
    .line 1362
    iget v7, v0, Lcom/maxmpz/widget/base/AdjustToSoftKeyboardBehavior;->B:I

    .line 1363
    .line 1364
    iput v7, v5, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 1365
    .line 1366
    :cond_34
    invoke-virtual {v2, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v2

    .line 1370
    check-cast v2, Lׅ/nm1;

    .line 1371
    .line 1372
    if-eqz v2, :cond_37

    .line 1373
    .line 1374
    iget-object v2, v2, Lׅ/nm1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 1375
    .line 1376
    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 1377
    .line 1378
    if-eqz v2, :cond_35

    .line 1379
    .line 1380
    iget v0, v0, Lcom/maxmpz/widget/base/AdjustToSoftKeyboardBehavior;->B:I

    .line 1381
    .line 1382
    iput v0, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 1383
    .line 1384
    :cond_35
    iget-object v0, v3, Lׅ/rm1;->Р:Lׅ/om1;

    .line 1385
    .line 1386
    if-eqz v0, :cond_36

    .line 1387
    .line 1388
    iget-wide v7, v0, Lׅ/e5;->y:J

    .line 1389
    .line 1390
    long-to-float v0, v7

    .line 1391
    const/high16 v2, 0x447a0000    # 1000.0f

    .line 1392
    .line 1393
    div-float/2addr v0, v2

    .line 1394
    :goto_1e
    const/4 v5, 0x1

    .line 1395
    goto :goto_1f

    .line 1396
    :cond_36
    const/high16 v0, 0x3f800000    # 1.0f

    .line 1397
    .line 1398
    goto :goto_1e

    .line 1399
    :goto_1f
    invoke-virtual {v3, v4, v0, v5, v6}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 1400
    .line 1401
    .line 1402
    :cond_37
    return-void

    .line 1403
    :pswitch_1c
    iget-object v0, v1, Lׅ/t0;->A:Ljava/lang/Object;

    .line 1404
    .line 1405
    move-object v5, v0

    .line 1406
    check-cast v5, Lׅ/v0;

    .line 1407
    .line 1408
    iget-boolean v0, v5, Lׅ/v0;->К:Z

    .line 1409
    .line 1410
    if-nez v0, :cond_38

    .line 1411
    .line 1412
    goto/16 :goto_24

    .line 1413
    .line 1414
    :cond_38
    iget-object v0, v5, Lׅ/v0;->В:Landroid/content/Context;

    .line 1415
    .line 1416
    :try_start_6
    iget-object v7, v5, Lׅ/v0;->х:Lׅ/ch;

    .line 1417
    .line 1418
    iget-object v8, v5, Lׅ/v0;->Х:Lׅ/g7;

    .line 1419
    .line 1420
    if-eqz v7, :cond_3c

    .line 1421
    .line 1422
    if-nez v8, :cond_39

    .line 1423
    .line 1424
    goto :goto_20

    .line 1425
    :cond_39
    invoke-interface {v7}, Lׅ/ch;->B()Z

    .line 1426
    .line 1427
    .line 1428
    move-result v0

    .line 1429
    if-eqz v0, :cond_3a

    .line 1430
    .line 1431
    iget-object v0, v5, Lׅ/v0;->B:Lcom/maxmpz/widget/StateBus;

    .line 1432
    .line 1433
    const v8, 0x7f0d00bb

    .line 1434
    .line 1435
    .line 1436
    invoke-interface {v0, v8}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 1437
    .line 1438
    .line 1439
    move-result v0

    .line 1440
    if-ne v0, v4, :cond_3a

    .line 1441
    .line 1442
    invoke-virtual {v5}, Lׅ/v0;->В()I

    .line 1443
    .line 1444
    .line 1445
    move-result v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 1446
    if-ne v2, v3, :cond_40

    .line 1447
    .line 1448
    const/4 v3, 0x1

    .line 1449
    :try_start_7
    iput-boolean v3, v5, Lׅ/v0;->у:Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 1450
    .line 1451
    goto :goto_23

    .line 1452
    :catchall_3
    move-exception v0

    .line 1453
    goto :goto_22

    .line 1454
    :catchall_4
    move-exception v0

    .line 1455
    const/4 v2, 0x0

    .line 1456
    goto :goto_22

    .line 1457
    :cond_3a
    :try_start_8
    invoke-interface {v7}, Lׅ/ch;->А()Z

    .line 1458
    .line 1459
    .line 1460
    move-result v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 1461
    if-eqz v0, :cond_3b

    .line 1462
    .line 1463
    goto :goto_23

    .line 1464
    :cond_3b
    :try_start_9
    invoke-interface {v7}, Lׅ/ch;->х()Z
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 1465
    .line 1466
    .line 1467
    goto :goto_23

    .line 1468
    :cond_3c
    :goto_20
    if-eqz v7, :cond_3d

    .line 1469
    .line 1470
    :try_start_a
    invoke-interface {v7}, Lׅ/ch;->destroy()V

    .line 1471
    .line 1472
    .line 1473
    :cond_3d
    if-eqz v8, :cond_3e

    .line 1474
    .line 1475
    invoke-virtual {v8}, Lׅ/g7;->В()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 1476
    .line 1477
    .line 1478
    :cond_3e
    :try_start_b
    new-instance v3, Lׅ/u0;

    .line 1479
    .line 1480
    const/4 v4, 0x0

    .line 1481
    invoke-direct {v3, v4, v5}, Lׅ/u0;-><init>(ILjava/lang/Object;)V

    .line 1482
    .line 1483
    .line 1484
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1485
    .line 1486
    const/16 v7, 0x22

    .line 1487
    .line 1488
    if-lt v4, v7, :cond_3f

    .line 1489
    .line 1490
    new-instance v4, Lׅ/q31;

    .line 1491
    .line 1492
    invoke-direct {v4, v0, v3}, Lׅ/q31;-><init>(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    .line 1493
    .line 1494
    .line 1495
    goto :goto_21

    .line 1496
    :cond_3f
    new-instance v4, Lׅ/eh;

    .line 1497
    .line 1498
    invoke-direct {v4, v0, v3}, Lׅ/eh;-><init>(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    .line 1499
    .line 1500
    .line 1501
    :goto_21
    iput-object v4, v5, Lׅ/v0;->х:Lׅ/ch;

    .line 1502
    .line 1503
    new-instance v3, Lׅ/g7;

    .line 1504
    .line 1505
    iget-object v7, v5, Lׅ/v0;->А:Landroid/media/AudioManager;

    .line 1506
    .line 1507
    invoke-direct {v3, v0, v7, v4}, Lׅ/g7;-><init>(Landroid/content/Context;Landroid/media/AudioManager;Lׅ/ch;)V

    .line 1508
    .line 1509
    .line 1510
    iput-object v3, v5, Lׅ/v0;->Х:Lׅ/g7;

    .line 1511
    .line 1512
    invoke-interface {v4}, Lׅ/ch;->х()Z
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 1513
    .line 1514
    .line 1515
    goto :goto_23

    .line 1516
    :goto_22
    const-string v3, "AbsVolPollerViaBluetoothA2dp"

    .line 1517
    .line 1518
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v0

    .line 1522
    invoke-static {v3, v0, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 1523
    .line 1524
    .line 1525
    const/4 v3, 0x1

    .line 1526
    iput-boolean v3, v5, Lׅ/v0;->у:Z

    .line 1527
    .line 1528
    :cond_40
    :goto_23
    iget-object v0, v5, Lׅ/v0;->y:Landroid/os/Handler;

    .line 1529
    .line 1530
    new-instance v3, Lׅ/s0;

    .line 1531
    .line 1532
    const/4 v4, 0x0

    .line 1533
    invoke-direct {v3, v2, v4, v5}, Lׅ/s0;-><init>(IILjava/lang/Object;)V

    .line 1534
    .line 1535
    .line 1536
    invoke-virtual {v0, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 1537
    .line 1538
    .line 1539
    iget-boolean v0, v5, Lׅ/v0;->у:Z

    .line 1540
    .line 1541
    if-nez v0, :cond_41

    .line 1542
    .line 1543
    iget-object v0, v5, Lׅ/v0;->x:Landroid/os/Handler;

    .line 1544
    .line 1545
    if-eqz v0, :cond_41

    .line 1546
    .line 1547
    iget-object v2, v5, Lׅ/v0;->K:Lׅ/t0;

    .line 1548
    .line 1549
    const-wide/16 v3, 0x7d0

    .line 1550
    .line 1551
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 1552
    .line 1553
    .line 1554
    :cond_41
    :goto_24
    return-void

    .line 1555
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    :sswitch_data_0
    .sparse-switch
        -0x4c77db17 -> :sswitch_4
        -0x4bb9fe18 -> :sswitch_3
        0x1279115f -> :sswitch_2
        0x1e269412 -> :sswitch_1
        0x6e12138e -> :sswitch_0
    .end sparse-switch

    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    :sswitch_data_1
    .sparse-switch
        -0x7a3f8f55 -> :sswitch_c
        -0x3bd5ab08 -> :sswitch_b
        -0x24d450a1 -> :sswitch_a
        -0x1283f970 -> :sswitch_9
        0x404ffaec -> :sswitch_8
        0x4bb2edb3 -> :sswitch_7
        0x7003b58d -> :sswitch_6
        0x704e6bcd -> :sswitch_5
    .end sparse-switch
.end method
