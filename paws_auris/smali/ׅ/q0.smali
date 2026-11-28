.class public final Lׅ/q0;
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
    iput p1, p0, Lׅ/q0;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/q0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final В()V
    .locals 15

    .line 1
    iget-object v0, p0, Lׅ/q0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/e02;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget v1, v0, Lׅ/e02;->X:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    add-int/2addr v1, v2

    .line 10
    iput v1, v0, Lׅ/e02;->X:I

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/e02;->B()Lׅ/uz1;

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
    iget-object v6, v1, Lׅ/uz1;->В:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v6}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-object v6, p0, Lׅ/q0;->A:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v6, Lׅ/e02;

    .line 38
    .line 39
    iget-object v6, v6, Lׅ/e02;->B:Ljava/util/logging/Logger;

    .line 40
    .line 41
    iget-object v7, v1, Lׅ/uz1;->А:Lׅ/d02;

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
    invoke-static {v6, v1, v7, v11}, Lׅ/b02;->B(Ljava/util/logging/Logger;Lׅ/uz1;Lׅ/d02;Ljava/lang/String;)V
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
    invoke-virtual {v1}, Lׅ/uz1;->В()J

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
    invoke-static {v13, v14}, Lׅ/b02;->К(J)Ljava/lang/String;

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
    invoke-static {v6, v1, v7, v8}, Lׅ/b02;->B(Ljava/util/logging/Logger;Lׅ/uz1;Lׅ/d02;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_2
    iget-object v6, p0, Lׅ/q0;->A:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v6, Lׅ/e02;

    .line 105
    .line 106
    monitor-enter v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 107
    :try_start_4
    invoke-static {v6, v1, v11, v12, v2}, Lׅ/e02;->В(Lׅ/e02;Lׅ/uz1;JZ)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6}, Lׅ/e02;->B()Lׅ/uz1;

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
    invoke-static {v11, v12}, Lׅ/b02;->К(J)Ljava/lang/String;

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
    invoke-static {v6, v1, v7, v8}, Lׅ/b02;->B(Ljava/util/logging/Logger;Lׅ/uz1;Lׅ/d02;Ljava/lang/String;)V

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
    iget-object v6, p0, Lׅ/q0;->A:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v6, Lׅ/e02;

    .line 162
    .line 163
    monitor-enter v6
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 164
    const/4 v7, 0x0

    .line 165
    :try_start_8
    invoke-static {v6, v1, v4, v5, v7}, Lׅ/e02;->В(Lׅ/e02;Lׅ/uz1;JZ)V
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
    iget v0, v1, Lׅ/q0;->B:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const v3, 0x7f0d0034

    .line 7
    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x1

    .line 12
    const/4 v7, 0x0

    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lׅ/bd2;

    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/bd2;->В()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lׅ/m92;

    .line 27
    .line 28
    iget-object v2, v0, Lׅ/m92;->l:Lׅ/gh0;

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    iget-boolean v3, v0, Lׅ/m92;->s:Z

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    invoke-virtual {v2}, Lׅ/gh0;->В()F

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    iput v3, v0, Lׅ/m92;->m:F

    .line 41
    .line 42
    iget-boolean v2, v2, Lׅ/gh0;->A:Z

    .line 43
    .line 44
    iput-boolean v7, v0, Lׅ/m92;->s:Z

    .line 45
    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    invoke-virtual {v0}, Lׅ/m92;->C()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    iget-object v2, v0, Lׅ/m92;->j:[F

    .line 53
    .line 54
    iput-object v2, v0, Lׅ/m92;->i:[F

    .line 55
    .line 56
    iput-object v5, v0, Lׅ/m92;->j:[F

    .line 57
    .line 58
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void

    .line 62
    :pswitch_1
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Landroid/view/View;

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    const-string v3, "input_method"

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Landroid/view/inputmethod/InputMethodManager;

    .line 77
    .line 78
    invoke-virtual {v2, v0, v6}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :pswitch_2
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 85
    .line 86
    invoke-virtual {v0, v7}, Landroidx/viewpager/widget/ViewPager;->b(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->о()V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :pswitch_3
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, Lׅ/w72;

    .line 96
    .line 97
    invoke-virtual {v0, v7}, Lׅ/w72;->Н(I)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :pswitch_4
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Lcom/google/android/material/appbar/MaterialToolbar;

    .line 104
    .line 105
    iget-object v0, v0, Lcom/google/android/material/appbar/MaterialToolbar;->B:Lׅ/i2;

    .line 106
    .line 107
    if-eqz v0, :cond_2

    .line 108
    .line 109
    iget-object v0, v0, Lׅ/i2;->с:Lׅ/f2;

    .line 110
    .line 111
    if-eqz v0, :cond_2

    .line 112
    .line 113
    invoke-virtual {v0}, Lׅ/f2;->К()Z

    .line 114
    .line 115
    .line 116
    :cond_2
    return-void

    .line 117
    :pswitch_5
    invoke-direct {v1}, Lׅ/q0;->В()V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :pswitch_6
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    .line 124
    .line 125
    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->j0()Z

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :pswitch_7
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 130
    .line 131
    check-cast v0, Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;

    .line 132
    .line 133
    iget-object v2, v0, Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;->B:Lcom/auris/audioplayer/plugin/SkinInfo;

    .line 134
    .line 135
    if-eqz v2, :cond_5

    .line 136
    .line 137
    invoke-virtual {v0}, Landroid/preference/Preference;->getContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    const-string v4, "__ThemeManager"

    .line 146
    .line 147
    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Lׅ/wv1;

    .line 152
    .line 153
    iget-object v0, v0, Lcom/auris/audioplayer/preference/SkinRestoreDefaultPreference;->A:Lcom/auris/audioplayer/plugin/SkinPageOptions;

    .line 154
    .line 155
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    if-eqz v0, :cond_3

    .line 159
    .line 160
    iget-object v0, v0, Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_3
    iget-object v0, v2, Lcom/auris/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 164
    .line 165
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-lez v4, :cond_5

    .line 170
    .line 171
    sget-object v4, Lׅ/pv1;->B:Lׅ/pv1;

    .line 172
    .line 173
    invoke-virtual {v4, v2}, Lׅ/pv1;->x(Lcom/auris/audioplayer/plugin/SkinInfo;)Lׅ/o30;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    new-instance v5, Lׅ/p30;

    .line 178
    .line 179
    invoke-direct {v5, v4}, Lׅ/p30;-><init>(Lׅ/x30;)V

    .line 180
    .line 181
    .line 182
    invoke-static {v0, v5}, Lׅ/wv1;->p(Ljava/util/List;Lׅ/p30;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v5}, Lׅ/p30;->apply()V

    .line 186
    .line 187
    .line 188
    iget-boolean v0, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->Р:Z

    .line 189
    .line 190
    if-eqz v0, :cond_4

    .line 191
    .line 192
    iget-object v0, v3, Lׅ/y02;->В:Lcom/auris/audioplayer/Application;

    .line 193
    .line 194
    iget v4, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 195
    .line 196
    invoke-static {v0, v7, v4, v7}, Lׅ/wv1;->Х(Lcom/auris/audioplayer/Application;IIZ)V

    .line 197
    .line 198
    .line 199
    :cond_4
    iget-object v0, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 200
    .line 201
    iget v2, v2, Lcom/auris/audioplayer/plugin/SkinInfo;->O:I

    .line 202
    .line 203
    invoke-virtual {v3, v2, v0}, Lׅ/wv1;->р(ILjava/lang/String;)V

    .line 204
    .line 205
    .line 206
    :cond_5
    return-void

    .line 207
    :pswitch_8
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v0, Lׅ/nt1;

    .line 210
    .line 211
    iget-boolean v2, v0, Lׅ/js1;->С:Z

    .line 212
    .line 213
    if-eqz v2, :cond_6

    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_6
    invoke-virtual {v0}, Lׅ/nt1;->J()V

    .line 217
    .line 218
    .line 219
    iget-object v2, v0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 220
    .line 221
    iget-object v0, v0, Lׅ/nt1;->l:Lׅ/q0;

    .line 222
    .line 223
    const-wide/16 v3, 0x3e8

    .line 224
    .line 225
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 226
    .line 227
    .line 228
    :goto_2
    return-void

    .line 229
    :pswitch_9
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 230
    .line 231
    check-cast v0, Lׅ/ks1;

    .line 232
    .line 233
    iget-boolean v2, v0, Lׅ/js1;->С:Z

    .line 234
    .line 235
    if-eqz v2, :cond_7

    .line 236
    .line 237
    goto :goto_3

    .line 238
    :cond_7
    sget-object v2, Lׅ/e51;->В:Lׅ/e51;

    .line 239
    .line 240
    monitor-enter v2

    .line 241
    :try_start_0
    sget v3, Lׅ/e51;->A:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 242
    .line 243
    monitor-exit v2

    .line 244
    iget v2, v0, Lׅ/ks1;->j:I

    .line 245
    .line 246
    if-eq v3, v2, :cond_8

    .line 247
    .line 248
    invoke-virtual {v0}, Lׅ/ks1;->G()V

    .line 249
    .line 250
    .line 251
    :cond_8
    iget-object v2, v0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 252
    .line 253
    iget-object v0, v0, Lׅ/ks1;->m:Lׅ/q0;

    .line 254
    .line 255
    const-wide/16 v3, 0xfa

    .line 256
    .line 257
    invoke-virtual {v2, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 258
    .line 259
    .line 260
    :goto_3
    return-void

    .line 261
    :catchall_0
    move-exception v0

    .line 262
    monitor-exit v2

    .line 263
    throw v0

    .line 264
    :pswitch_a
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v0, Lׅ/js1;

    .line 267
    .line 268
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 269
    .line 270
    invoke-static {v0, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    const v2, 0x7f0d00d6

    .line 275
    .line 276
    .line 277
    invoke-interface {v0, v2, v7, v7, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 278
    .line 279
    .line 280
    return-void

    .line 281
    :pswitch_b
    :try_start_1
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 282
    .line 283
    check-cast v0, Ljava/lang/Runnable;

    .line 284
    .line 285
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 286
    .line 287
    .line 288
    goto :goto_4

    .line 289
    :catch_0
    move-exception v0

    .line 290
    const-string v2, "Executor"

    .line 291
    .line 292
    const-string v3, "Background execution failure."

    .line 293
    .line 294
    invoke-static {v2, v3, v0}, Lׅ/lp1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 295
    .line 296
    .line 297
    :goto_4
    return-void

    .line 298
    :pswitch_c
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 299
    .line 300
    check-cast v0, Lׅ/bd1;

    .line 301
    .line 302
    invoke-virtual {v0}, Lׅ/bd1;->В()V

    .line 303
    .line 304
    .line 305
    return-void

    .line 306
    :pswitch_d
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 307
    .line 308
    check-cast v0, Lׅ/ya1;

    .line 309
    .line 310
    invoke-virtual {v0}, Lׅ/ya1;->х()V

    .line 311
    .line 312
    .line 313
    return-void

    .line 314
    :pswitch_e
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast v0, Lׅ/xr0;

    .line 317
    .line 318
    iget-object v0, v0, Lׅ/xr0;->A:Lcom/auris/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 319
    .line 320
    iget-object v2, v0, Lcom/auris/audioplayer/dialogs/MediaRouteControllerActivity;->t:Lׅ/ns0;

    .line 321
    .line 322
    if-eqz v2, :cond_9

    .line 323
    .line 324
    iput-object v5, v0, Lcom/auris/audioplayer/dialogs/MediaRouteControllerActivity;->t:Lׅ/ns0;

    .line 325
    .line 326
    :cond_9
    return-void

    .line 327
    :pswitch_f
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 328
    .line 329
    check-cast v0, Lׅ/sq0;

    .line 330
    .line 331
    iget-object v2, v0, Lׅ/sq0;->y:Lׅ/er0;

    .line 332
    .line 333
    iget-object v2, v2, Lׅ/er0;->y:Lׅ/k9;

    .line 334
    .line 335
    iget-object v0, v0, Lׅ/sq0;->Х:Lׅ/yf0;

    .line 336
    .line 337
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 338
    .line 339
    check-cast v0, Landroid/os/Messenger;

    .line 340
    .line 341
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    invoke-virtual {v2, v0}, Lׅ/lv1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    return-void

    .line 349
    :pswitch_10
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 350
    .line 351
    move-object v2, v0

    .line 352
    check-cast v2, Lcom/auris/audioplayer/dialogs/LyricsActivity;

    .line 353
    .line 354
    :try_start_2
    iget-object v0, v2, Lcom/auris/audioplayer/dialogs/LyricsActivity;->l:Lׅ/qo0;

    .line 355
    .line 356
    if-eqz v0, :cond_a

    .line 357
    .line 358
    invoke-virtual {v2}, Lcom/auris/audioplayer/dialogs/LyricsActivity;->P()V

    .line 359
    .line 360
    .line 361
    goto :goto_6

    .line 362
    :catch_1
    move-exception v0

    .line 363
    goto :goto_5

    .line 364
    :cond_a
    invoke-virtual {v2}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 365
    .line 366
    .line 367
    goto :goto_6

    .line 368
    :goto_5
    const-string v3, "LyricsActivity"

    .line 369
    .line 370
    const-string v4, ""

    .line 371
    .line 372
    invoke-static {v3, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 373
    .line 374
    .line 375
    invoke-virtual {v2}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    .line 376
    .line 377
    .line 378
    :goto_6
    return-void

    .line 379
    :pswitch_11
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast v0, Landroidx/fragment/app/A;

    .line 382
    .line 383
    invoke-virtual {v0, v6}, Landroidx/fragment/app/A;->с(Z)Z

    .line 384
    .line 385
    .line 386
    return-void

    .line 387
    :pswitch_12
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 388
    .line 389
    check-cast v0, Lׅ/du;

    .line 390
    .line 391
    iget-object v2, v0, Lׅ/du;->B:Ljava/util/ArrayList;

    .line 392
    .line 393
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 394
    .line 395
    .line 396
    move-result v2

    .line 397
    if-nez v2, :cond_b

    .line 398
    .line 399
    invoke-virtual {v0}, Lׅ/du;->х()V

    .line 400
    .line 401
    .line 402
    :cond_b
    return-void

    .line 403
    :pswitch_13
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 404
    .line 405
    check-cast v0, Lׅ/v40;

    .line 406
    .line 407
    iget-object v3, v0, Lׅ/v40;->d:Landroid/animation/ValueAnimator;

    .line 408
    .line 409
    iget v5, v0, Lׅ/v40;->e:I

    .line 410
    .line 411
    if-eq v5, v6, :cond_c

    .line 412
    .line 413
    if-eq v5, v4, :cond_d

    .line 414
    .line 415
    goto :goto_7

    .line 416
    :cond_c
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->cancel()V

    .line 417
    .line 418
    .line 419
    :cond_d
    iput v2, v0, Lׅ/v40;->e:I

    .line 420
    .line 421
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    check-cast v0, Ljava/lang/Float;

    .line 426
    .line 427
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    new-array v2, v4, [F

    .line 432
    .line 433
    aput v0, v2, v7

    .line 434
    .line 435
    const/4 v0, 0x0

    .line 436
    aput v0, v2, v6

    .line 437
    .line 438
    invoke-virtual {v3, v2}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    .line 439
    .line 440
    .line 441
    const/16 v0, 0x1f4

    .line 442
    .line 443
    int-to-long v4, v0

    .line 444
    invoke-virtual {v3, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->start()V

    .line 448
    .line 449
    .line 450
    :goto_7
    return-void

    .line 451
    :pswitch_14
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 452
    .line 453
    check-cast v0, Lׅ/kk2;

    .line 454
    .line 455
    iget-object v0, v0, Lׅ/kk2;->X:Ljava/lang/Object;

    .line 456
    .line 457
    move-object v6, v0

    .line 458
    check-cast v6, Lcom/auris/audioplayer/dialogs/EditTagActivity;

    .line 459
    .line 460
    invoke-virtual {v6}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    invoke-static {v0, v3}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 465
    .line 466
    .line 467
    move-result-object v0

    .line 468
    const/4 v4, 0x0

    .line 469
    const/4 v5, 0x0

    .line 470
    const v2, 0x7f0d00df

    .line 471
    .line 472
    .line 473
    const/4 v3, 0x0

    .line 474
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 475
    .line 476
    .line 477
    iget-boolean v1, v6, Lcom/auris/audioplayer/dialogs/EditTagActivity;->m:Z

    .line 478
    .line 479
    if-eqz v1, :cond_e

    .line 480
    .line 481
    const/4 v4, 0x0

    .line 482
    const-string v5, "editTags"

    .line 483
    .line 484
    const v2, 0x7f0d00cd

    .line 485
    .line 486
    .line 487
    const/4 v3, 0x0

    .line 488
    move-object/from16 v1, p0

    .line 489
    .line 490
    invoke-interface/range {v0 .. v5}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    goto :goto_8

    .line 494
    :cond_e
    move-object/from16 v1, p0

    .line 495
    .line 496
    :goto_8
    const/4 v0, -0x1

    .line 497
    invoke-virtual {v6, v0}, Landroid/app/Activity;->setResult(I)V

    .line 498
    .line 499
    .line 500
    invoke-static {v6}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    const v2, 0x7f0801b7

    .line 505
    .line 506
    .line 507
    invoke-virtual {v0, v2}, Lcom/auris/widget/base/DialogBehavior;->С(I)V

    .line 508
    .line 509
    .line 510
    return-void

    .line 511
    :pswitch_15
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 512
    .line 513
    check-cast v0, Lׅ/wx;

    .line 514
    .line 515
    iput-object v5, v0, Lׅ/wx;->O:Lׅ/q0;

    .line 516
    .line 517
    invoke-virtual {v0}, Lׅ/wx;->drawableStateChanged()V

    .line 518
    .line 519
    .line 520
    return-void

    .line 521
    :pswitch_16
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 522
    .line 523
    check-cast v0, Lׅ/n5;

    .line 524
    .line 525
    invoke-virtual {v0, v6}, Lׅ/kx;->В(Z)V

    .line 526
    .line 527
    .line 528
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 529
    .line 530
    .line 531
    return-void

    .line 532
    :pswitch_17
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 533
    .line 534
    check-cast v0, Lׅ/av;

    .line 535
    .line 536
    iget-object v2, v0, Lׅ/av;->z1:Lׅ/yu;

    .line 537
    .line 538
    iget-object v0, v0, Lׅ/av;->H1:Landroid/app/Dialog;

    .line 539
    .line 540
    invoke-virtual {v2, v0}, Lׅ/yu;->onDismiss(Landroid/content/DialogInterface;)V

    .line 541
    .line 542
    .line 543
    return-void

    .line 544
    :pswitch_18
    :try_start_3
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 545
    .line 546
    check-cast v0, Lׅ/ao;

    .line 547
    .line 548
    invoke-static {v0}, Lׅ/ao;->В(Lׅ/ao;)V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Ljava/lang/NullPointerException; {:try_start_3 .. :try_end_3} :catch_2

    .line 549
    .line 550
    .line 551
    goto :goto_b

    .line 552
    :catch_2
    move-exception v0

    .line 553
    goto :goto_9

    .line 554
    :catch_3
    move-exception v0

    .line 555
    goto :goto_a

    .line 556
    :goto_9
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 557
    .line 558
    .line 559
    move-result-object v2

    .line 560
    const-string v3, "Attempt to invoke virtual method \'android.os.Handler android.app.FragmentHostCallback.getHandler()\' on a null object reference"

    .line 561
    .line 562
    invoke-static {v2, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 563
    .line 564
    .line 565
    move-result v2

    .line 566
    if-eqz v2, :cond_f

    .line 567
    .line 568
    goto :goto_b

    .line 569
    :cond_f
    throw v0

    .line 570
    :goto_a
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v2

    .line 574
    const-string v3, "Can not perform this action after onSaveInstanceState"

    .line 575
    .line 576
    invoke-static {v2, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 577
    .line 578
    .line 579
    move-result v2

    .line 580
    if-eqz v2, :cond_10

    .line 581
    .line 582
    :goto_b
    return-void

    .line 583
    :cond_10
    throw v0

    .line 584
    :pswitch_19
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 585
    .line 586
    check-cast v0, Lׅ/jf;

    .line 587
    .line 588
    iget-object v0, v0, Lׅ/jf;->В:Lׅ/mf;

    .line 589
    .line 590
    invoke-virtual {v0}, Lׅ/mf;->А()V

    .line 591
    .line 592
    .line 593
    return-void

    .line 594
    :pswitch_1a
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 595
    .line 596
    check-cast v0, Lׅ/mm0;

    .line 597
    .line 598
    iget-object v2, v0, Lׅ/mm0;->X:Lׅ/wx;

    .line 599
    .line 600
    iget-object v3, v0, Lׅ/mm0;->B:Lׅ/xa;

    .line 601
    .line 602
    iget-boolean v4, v0, Lׅ/mm0;->o:Z

    .line 603
    .line 604
    if-nez v4, :cond_11

    .line 605
    .line 606
    goto/16 :goto_d

    .line 607
    .line 608
    :cond_11
    iget-boolean v4, v0, Lׅ/mm0;->O:Z

    .line 609
    .line 610
    if-eqz v4, :cond_12

    .line 611
    .line 612
    iput-boolean v7, v0, Lׅ/mm0;->O:Z

    .line 613
    .line 614
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 615
    .line 616
    .line 617
    move-result-wide v4

    .line 618
    iput-wide v4, v3, Lׅ/xa;->х:J

    .line 619
    .line 620
    const-wide/16 v8, -0x1

    .line 621
    .line 622
    iput-wide v8, v3, Lׅ/xa;->X:J

    .line 623
    .line 624
    iput-wide v4, v3, Lׅ/xa;->Х:J

    .line 625
    .line 626
    const/high16 v4, 0x3f000000    # 0.5f

    .line 627
    .line 628
    iput v4, v3, Lׅ/xa;->x:F

    .line 629
    .line 630
    :cond_12
    iget-wide v4, v3, Lׅ/xa;->X:J

    .line 631
    .line 632
    const-wide/16 v8, 0x0

    .line 633
    .line 634
    cmp-long v6, v4, v8

    .line 635
    .line 636
    if-lez v6, :cond_13

    .line 637
    .line 638
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 639
    .line 640
    .line 641
    move-result-wide v4

    .line 642
    iget-wide v10, v3, Lׅ/xa;->X:J

    .line 643
    .line 644
    iget v6, v3, Lׅ/xa;->y:I

    .line 645
    .line 646
    int-to-long v12, v6

    .line 647
    add-long/2addr v10, v12

    .line 648
    cmp-long v6, v4, v10

    .line 649
    .line 650
    if-lez v6, :cond_13

    .line 651
    .line 652
    goto :goto_c

    .line 653
    :cond_13
    invoke-virtual {v0}, Lׅ/mm0;->х()Z

    .line 654
    .line 655
    .line 656
    move-result v4

    .line 657
    if-nez v4, :cond_14

    .line 658
    .line 659
    :goto_c
    iput-boolean v7, v0, Lׅ/mm0;->o:Z

    .line 660
    .line 661
    goto :goto_d

    .line 662
    :cond_14
    iget-boolean v4, v0, Lׅ/mm0;->о:Z

    .line 663
    .line 664
    if-eqz v4, :cond_15

    .line 665
    .line 666
    iput-boolean v7, v0, Lׅ/mm0;->о:Z

    .line 667
    .line 668
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 669
    .line 670
    .line 671
    move-result-wide v10

    .line 672
    const/16 v16, 0x0

    .line 673
    .line 674
    const/16 v17, 0x0

    .line 675
    .line 676
    const/4 v14, 0x3

    .line 677
    const/4 v15, 0x0

    .line 678
    move-wide v12, v10

    .line 679
    invoke-static/range {v10 .. v17}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 680
    .line 681
    .line 682
    move-result-object v4

    .line 683
    invoke-virtual {v2, v4}, Lׅ/wx;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 684
    .line 685
    .line 686
    invoke-virtual {v4}, Landroid/view/MotionEvent;->recycle()V

    .line 687
    .line 688
    .line 689
    :cond_15
    iget-wide v4, v3, Lׅ/xa;->Х:J

    .line 690
    .line 691
    cmp-long v6, v4, v8

    .line 692
    .line 693
    if-eqz v6, :cond_16

    .line 694
    .line 695
    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    .line 696
    .line 697
    .line 698
    move-result-wide v4

    .line 699
    invoke-virtual {v3, v4, v5}, Lׅ/xa;->В(J)F

    .line 700
    .line 701
    .line 702
    move-result v6

    .line 703
    const/high16 v7, -0x3f800000    # -4.0f

    .line 704
    .line 705
    mul-float v7, v7, v6

    .line 706
    .line 707
    mul-float v7, v7, v6

    .line 708
    .line 709
    const/high16 v8, 0x40800000    # 4.0f

    .line 710
    .line 711
    mul-float v6, v6, v8

    .line 712
    .line 713
    add-float/2addr v6, v7

    .line 714
    iget-wide v7, v3, Lׅ/xa;->Х:J

    .line 715
    .line 716
    sub-long v7, v4, v7

    .line 717
    .line 718
    iput-wide v4, v3, Lׅ/xa;->Х:J

    .line 719
    .line 720
    long-to-float v4, v7

    .line 721
    mul-float v4, v4, v6

    .line 722
    .line 723
    iget v3, v3, Lׅ/xa;->A:F

    .line 724
    .line 725
    mul-float v4, v4, v3

    .line 726
    .line 727
    float-to-int v3, v4

    .line 728
    iget-object v0, v0, Lׅ/mm0;->С:Lׅ/wx;

    .line 729
    .line 730
    invoke-virtual {v0, v3}, Landroid/widget/AbsListView;->scrollListBy(I)V

    .line 731
    .line 732
    .line 733
    sget-object v0, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 734
    .line 735
    invoke-virtual {v2, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 736
    .line 737
    .line 738
    :goto_d
    return-void

    .line 739
    :cond_16
    new-instance v0, Ljava/lang/RuntimeException;

    .line 740
    .line 741
    const-string v2, "Cannot compute scroll delta before calling start()"

    .line 742
    .line 743
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 744
    .line 745
    .line 746
    throw v0

    .line 747
    :pswitch_1b
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 748
    .line 749
    check-cast v0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;

    .line 750
    .line 751
    iget-object v2, v0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->A:Landroid/view/ViewGroup;

    .line 752
    .line 753
    invoke-static {v2}, Lׅ/yu0;->P(Landroid/view/ViewGroup;)Lׅ/yn1;

    .line 754
    .line 755
    .line 756
    move-result-object v3

    .line 757
    if-eqz v3, :cond_1a

    .line 758
    .line 759
    check-cast v3, Lׅ/do1;

    .line 760
    .line 761
    iget v4, v3, Lׅ/do1;->X:I

    .line 762
    .line 763
    if-eqz v4, :cond_17

    .line 764
    .line 765
    const v7, 0x7f0d0133

    .line 766
    .line 767
    .line 768
    if-eq v4, v7, :cond_17

    .line 769
    .line 770
    invoke-virtual {v2, v7}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 771
    .line 772
    .line 773
    move-result-object v7

    .line 774
    check-cast v7, Lׅ/zn1;

    .line 775
    .line 776
    if-eqz v7, :cond_17

    .line 777
    .line 778
    iget-object v7, v7, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 779
    .line 780
    check-cast v7, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 781
    .line 782
    if-eqz v7, :cond_17

    .line 783
    .line 784
    iget v8, v0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->B:I

    .line 785
    .line 786
    iput v8, v7, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 787
    .line 788
    :cond_17
    invoke-virtual {v2, v4}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 789
    .line 790
    .line 791
    move-result-object v2

    .line 792
    check-cast v2, Lׅ/zn1;

    .line 793
    .line 794
    if-eqz v2, :cond_1a

    .line 795
    .line 796
    iget-object v2, v2, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 797
    .line 798
    check-cast v2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 799
    .line 800
    if-eqz v2, :cond_18

    .line 801
    .line 802
    iget v0, v0, Lcom/auris/widget/base/AdjustToSoftKeyboardBehavior;->B:I

    .line 803
    .line 804
    iput v0, v2, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 805
    .line 806
    :cond_18
    iget-object v0, v3, Lׅ/do1;->Р:Lׅ/ao1;

    .line 807
    .line 808
    if-eqz v0, :cond_19

    .line 809
    .line 810
    iget-wide v7, v0, Lׅ/h5;->y:J

    .line 811
    .line 812
    long-to-float v0, v7

    .line 813
    const/high16 v2, 0x447a0000    # 1000.0f

    .line 814
    .line 815
    div-float/2addr v0, v2

    .line 816
    goto :goto_e

    .line 817
    :cond_19
    const/high16 v0, 0x3f800000    # 1.0f

    .line 818
    .line 819
    :goto_e
    invoke-virtual {v3, v4, v0, v6, v5}, Lׅ/do1;->X(IFZLׅ/sn1;)Z

    .line 820
    .line 821
    .line 822
    :cond_1a
    return-void

    .line 823
    :pswitch_1c
    iget-object v0, v1, Lׅ/q0;->A:Ljava/lang/Object;

    .line 824
    .line 825
    move-object v3, v0

    .line 826
    check-cast v3, Lׅ/s0;

    .line 827
    .line 828
    iget-boolean v0, v3, Lׅ/s0;->К:Z

    .line 829
    .line 830
    if-nez v0, :cond_1b

    .line 831
    .line 832
    goto/16 :goto_13

    .line 833
    .line 834
    :cond_1b
    iget-object v0, v3, Lׅ/s0;->В:Landroid/content/Context;

    .line 835
    .line 836
    :try_start_4
    iget-object v8, v3, Lׅ/s0;->х:Lׅ/dh;

    .line 837
    .line 838
    iget-object v9, v3, Lׅ/s0;->Х:Lׅ/i7;

    .line 839
    .line 840
    if-eqz v8, :cond_1f

    .line 841
    .line 842
    if-nez v9, :cond_1c

    .line 843
    .line 844
    goto :goto_f

    .line 845
    :cond_1c
    invoke-interface {v8}, Lׅ/dh;->B()Z

    .line 846
    .line 847
    .line 848
    move-result v0

    .line 849
    if-eqz v0, :cond_1d

    .line 850
    .line 851
    iget-object v0, v3, Lׅ/s0;->B:Lcom/auris/widget/StateBus;

    .line 852
    .line 853
    const v9, 0x7f0d00bb

    .line 854
    .line 855
    .line 856
    invoke-interface {v0, v9}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 857
    .line 858
    .line 859
    move-result v0

    .line 860
    if-ne v0, v4, :cond_1d

    .line 861
    .line 862
    invoke-virtual {v3}, Lׅ/s0;->В()I

    .line 863
    .line 864
    .line 865
    move-result v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 866
    const/4 v0, 0x4

    .line 867
    if-ne v2, v0, :cond_23

    .line 868
    .line 869
    :try_start_5
    iput-boolean v6, v3, Lׅ/s0;->у:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 870
    .line 871
    goto :goto_12

    .line 872
    :catchall_1
    move-exception v0

    .line 873
    goto :goto_11

    .line 874
    :catchall_2
    move-exception v0

    .line 875
    const/4 v2, 0x0

    .line 876
    goto :goto_11

    .line 877
    :cond_1d
    :try_start_6
    invoke-interface {v8}, Lׅ/dh;->А()Z

    .line 878
    .line 879
    .line 880
    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 881
    if-eqz v0, :cond_1e

    .line 882
    .line 883
    goto :goto_12

    .line 884
    :cond_1e
    :try_start_7
    invoke-interface {v8}, Lׅ/dh;->х()Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 885
    .line 886
    .line 887
    goto :goto_12

    .line 888
    :cond_1f
    :goto_f
    if-eqz v8, :cond_20

    .line 889
    .line 890
    :try_start_8
    invoke-interface {v8}, Lׅ/dh;->destroy()V

    .line 891
    .line 892
    .line 893
    :cond_20
    if-eqz v9, :cond_21

    .line 894
    .line 895
    invoke-virtual {v9}, Lׅ/i7;->В()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 896
    .line 897
    .line 898
    :cond_21
    :try_start_9
    new-instance v4, Lׅ/r0;

    .line 899
    .line 900
    invoke-direct {v4, v7, v3}, Lׅ/r0;-><init>(ILjava/lang/Object;)V

    .line 901
    .line 902
    .line 903
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 904
    .line 905
    const/16 v9, 0x22

    .line 906
    .line 907
    if-lt v8, v9, :cond_22

    .line 908
    .line 909
    new-instance v8, Lׅ/t41;

    .line 910
    .line 911
    invoke-direct {v8, v0, v4}, Lׅ/t41;-><init>(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    .line 912
    .line 913
    .line 914
    goto :goto_10

    .line 915
    :cond_22
    new-instance v8, Lׅ/fh;

    .line 916
    .line 917
    invoke-direct {v8, v0, v4}, Lׅ/fh;-><init>(Landroid/content/Context;Landroid/content/ServiceConnection;)V

    .line 918
    .line 919
    .line 920
    :goto_10
    iput-object v8, v3, Lׅ/s0;->х:Lׅ/dh;

    .line 921
    .line 922
    new-instance v4, Lׅ/i7;

    .line 923
    .line 924
    iget-object v9, v3, Lׅ/s0;->А:Landroid/media/AudioManager;

    .line 925
    .line 926
    invoke-direct {v4, v0, v9, v8}, Lׅ/i7;-><init>(Landroid/content/Context;Landroid/media/AudioManager;Lׅ/dh;)V

    .line 927
    .line 928
    .line 929
    iput-object v4, v3, Lׅ/s0;->Х:Lׅ/i7;

    .line 930
    .line 931
    invoke-interface {v8}, Lׅ/dh;->х()Z
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 932
    .line 933
    .line 934
    goto :goto_12

    .line 935
    :goto_11
    const-string v4, "AbsVolPollerViaBluetoothA2dp"

    .line 936
    .line 937
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 938
    .line 939
    .line 940
    move-result-object v0

    .line 941
    invoke-static {v4, v0, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 942
    .line 943
    .line 944
    iput-boolean v6, v3, Lׅ/s0;->у:Z

    .line 945
    .line 946
    :cond_23
    :goto_12
    iget-object v0, v3, Lׅ/s0;->y:Landroid/os/Handler;

    .line 947
    .line 948
    new-instance v4, Lׅ/p0;

    .line 949
    .line 950
    invoke-direct {v4, v2, v7, v3}, Lׅ/p0;-><init>(IILjava/lang/Object;)V

    .line 951
    .line 952
    .line 953
    invoke-virtual {v0, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 954
    .line 955
    .line 956
    iget-boolean v0, v3, Lׅ/s0;->у:Z

    .line 957
    .line 958
    if-nez v0, :cond_24

    .line 959
    .line 960
    iget-object v0, v3, Lׅ/s0;->x:Landroid/os/Handler;

    .line 961
    .line 962
    if-eqz v0, :cond_24

    .line 963
    .line 964
    iget-object v2, v3, Lׅ/s0;->K:Lׅ/q0;

    .line 965
    .line 966
    const-wide/16 v3, 0x7d0

    .line 967
    .line 968
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 969
    .line 970
    .line 971
    :cond_24
    :goto_13
    return-void

    .line 972
    nop

    .line 973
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
.end method
