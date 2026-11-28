.class public final synthetic Lׅ/yb0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/yb0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private final B()Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/aw1;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/od0;

    .line 8
    .line 9
    iget-object v2, v0, Lׅ/aw1;->H:Lׅ/od0;

    .line 10
    .line 11
    if-eq v2, v1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    iget-object v2, v0, Lׅ/of;->B:Lׅ/ju;

    .line 16
    .line 17
    iget-object v2, v2, Lׅ/ju;->С:Lׅ/u82;

    .line 18
    .line 19
    if-eq v2, v0, :cond_1

    .line 20
    .line 21
    goto/16 :goto_2

    .line 22
    .line 23
    :cond_1
    iget-boolean v2, v1, Lׅ/od0;->A:Z

    .line 24
    .line 25
    if-nez v2, :cond_7

    .line 26
    .line 27
    iget-object v2, v1, Lׅ/od0;->А:Landroid/os/IBinder;

    .line 28
    .line 29
    if-eqz v2, :cond_7

    .line 30
    .line 31
    iget-boolean v2, v1, Lׅ/od0;->A:Z

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    move-object v2, v3

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    iget-object v2, v1, Lׅ/od0;->А:Landroid/os/IBinder;

    .line 39
    .line 40
    :goto_0
    const/4 v4, 0x0

    .line 41
    const/4 v5, -0x1

    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 46
    .line 47
    .line 48
    move-result-object v6

    .line 49
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    :try_start_0
    const-string v8, "com.sony.walkman.volumectrlpanel.IMasterVolumeService"

    .line 54
    .line 55
    invoke-virtual {v6, v8}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    const/4 v8, 0x5

    .line 59
    invoke-interface {v2, v8, v6, v7, v4}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_4

    .line 64
    .line 65
    invoke-virtual {v7}, Landroid/os/Parcel;->readException()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v7}, Landroid/os/Parcel;->readInt()I

    .line 69
    .line 70
    .line 71
    move-result v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    :catch_0
    :cond_4
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_0
    move-exception v0

    .line 80
    invoke-virtual {v6}, Landroid/os/Parcel;->recycle()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v7}, Landroid/os/Parcel;->recycle()V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :goto_1
    const/16 v2, 0x78

    .line 88
    .line 89
    if-eq v5, v2, :cond_6

    .line 90
    .line 91
    const-string v2, "SonyDAPVolumeControllerHelper"

    .line 92
    .line 93
    new-instance v6, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    const-string v7, "IMasterVolumeService validation failed maxVolume="

    .line 96
    .line 97
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v5, " expected=120"

    .line 104
    .line 105
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-static {v2, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, Lׅ/od0;->А()V

    .line 116
    .line 117
    .line 118
    iget-object v2, v0, Lׅ/aw1;->H:Lׅ/od0;

    .line 119
    .line 120
    if-ne v2, v1, :cond_5

    .line 121
    .line 122
    iput-object v3, v0, Lׅ/aw1;->H:Lׅ/od0;

    .line 123
    .line 124
    :cond_5
    iput-boolean v4, v0, Lׅ/aw1;->Р:Z

    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_6
    const/4 v1, 0x1

    .line 128
    iput-boolean v1, v0, Lׅ/aw1;->Р:Z

    .line 129
    .line 130
    iget-object v0, v0, Lׅ/of;->B:Lׅ/ju;

    .line 131
    .line 132
    iget-object v1, v0, Lׅ/ju;->х:Ljava/lang/Object;

    .line 133
    .line 134
    monitor-enter v1

    .line 135
    :try_start_1
    invoke-virtual {v0}, Lׅ/ju;->Р()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 136
    .line 137
    .line 138
    monitor-exit v1

    .line 139
    goto :goto_2

    .line 140
    :catchall_1
    move-exception v0

    .line 141
    monitor-exit v1

    .line 142
    throw v0

    .line 143
    :cond_7
    :goto_2
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 144
    .line 145
    return-object v0
.end method

.method private final В()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Landroid/os/IBinder;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/od0;

    .line 8
    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    iget-boolean v2, v1, Lׅ/od0;->A:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    monitor-exit v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    :try_start_1
    iput-object v0, v1, Lׅ/od0;->А:Landroid/os/IBinder;

    .line 17
    .line 18
    iget-object v0, v1, Lׅ/od0;->Х:Lkotlin/jvm/functions/Function0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    .line 20
    monitor-exit v1

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v2, v1, Lׅ/od0;->В:Landroid/os/Handler;

    .line 25
    .line 26
    new-instance v3, Lׅ/ka;

    .line 27
    .line 28
    const/16 v4, 0xe

    .line 29
    .line 30
    invoke-direct {v3, v1, v4, v0}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 34
    .line 35
    .line 36
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 37
    .line 38
    return-object v0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    monitor-exit v1

    .line 41
    throw v0
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget v0, v1, Lׅ/yb0;->B:I

    .line 4
    .line 5
    const v2, 0x7f0809b4

    .line 6
    .line 7
    .line 8
    const v3, 0x7f0809b3

    .line 9
    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    packed-switch v0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lcom/maxmpz/widget/player/SubAAButtonsLayout;

    .line 19
    .line 20
    iget-object v2, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v2, Lׅ/dy1;

    .line 23
    .line 24
    sget v3, Lcom/maxmpz/widget/player/SubAAButtonsLayout;->k0:I

    .line 25
    .line 26
    iget v2, v2, Lׅ/dy1;->Н:F

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationZ(F)V

    .line 29
    .line 30
    .line 31
    :goto_0
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 32
    .line 33
    return-object v0

    .line 34
    :pswitch_0
    invoke-direct {v1}, Lׅ/yb0;->B()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0

    .line 39
    :pswitch_1
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Landroid/content/DialogInterface;

    .line 42
    .line 43
    iget-object v6, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v6, Lׅ/fv1;

    .line 46
    .line 47
    const-string v7, "null cannot be cast to non-null type com.maxmpz.widget.app.PseudoAlertDialog"

    .line 48
    .line 49
    invoke-static {v0, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 53
    .line 54
    iget-object v7, v6, Lׅ/fv1;->В:Lׅ/m81;

    .line 55
    .line 56
    invoke-interface {v7}, Lׅ/m81;->getActivityForAlertDialogSupport()Landroid/app/Activity;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    iget-object v8, v6, Lׅ/fv1;->А:Lׅ/nv1;

    .line 61
    .line 62
    iget v8, v8, Lׅ/nv1;->o:I

    .line 63
    .line 64
    if-nez v8, :cond_0

    .line 65
    .line 66
    invoke-virtual {v7, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    goto :goto_1

    .line 71
    :cond_0
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    new-array v4, v4, [Ljava/lang/Object;

    .line 76
    .line 77
    aput-object v3, v4, v5

    .line 78
    .line 79
    invoke-virtual {v7, v2, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    :goto_1
    iget-object v3, v6, Lׅ/fv1;->B:Lcom/maxmpz/audioplayer/plugin/SkinInfo;

    .line 84
    .line 85
    iget-object v3, v3, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 86
    .line 87
    const/16 v4, 0x7d0

    .line 88
    .line 89
    invoke-virtual {v0, v5, v2, v3, v4}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->toToast(ILjava/lang/CharSequence;Ljava/lang/CharSequence;I)Lcom/maxmpz/widget/PseudoAlertDialogAPI;

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :pswitch_2
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, Landroid/app/Activity;

    .line 96
    .line 97
    iget-object v6, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v6, Lׅ/fv1;

    .line 100
    .line 101
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 102
    .line 103
    .line 104
    move-result v7

    .line 105
    if-nez v7, :cond_2

    .line 106
    .line 107
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_2

    .line 112
    .line 113
    iget-object v0, v6, Lׅ/fv1;->В:Lׅ/m81;

    .line 114
    .line 115
    invoke-interface {v0}, Lׅ/m81;->getActivityForAlertDialogSupport()Landroid/app/Activity;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    iget-object v6, v6, Lׅ/fv1;->А:Lׅ/nv1;

    .line 120
    .line 121
    iget v6, v6, Lׅ/nv1;->o:I

    .line 122
    .line 123
    if-nez v6, :cond_1

    .line 124
    .line 125
    invoke-virtual {v7, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    goto :goto_2

    .line 130
    :cond_1
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    new-array v4, v4, [Ljava/lang/Object;

    .line 135
    .line 136
    aput-object v3, v4, v5

    .line 137
    .line 138
    invoke-virtual {v7, v2, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    :goto_2
    const v3, 0x7f080707

    .line 143
    .line 144
    .line 145
    invoke-static {v0, v3, v2, v5}, Lׅ/gv1;->В(Lׅ/m81;ILjava/lang/String;Z)V

    .line 146
    .line 147
    .line 148
    :cond_2
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 149
    .line 150
    return-object v0

    .line 151
    :pswitch_3
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v0, Lׅ/zp1;

    .line 154
    .line 155
    iget-object v2, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v2, Lׅ/x10;

    .line 158
    .line 159
    iget-object v2, v2, Lׅ/x10;->F:Lׅ/zh0;

    .line 160
    .line 161
    invoke-virtual {v2, v4}, Lׅ/hh;->у(Z)V

    .line 162
    .line 163
    .line 164
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 165
    .line 166
    const-string v3, "shizuku_absvol"

    .line 167
    .line 168
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    check-cast v2, Landroid/preference/TwoStatePreference;

    .line 173
    .line 174
    if-eqz v2, :cond_3

    .line 175
    .line 176
    invoke-virtual {v2, v4}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 177
    .line 178
    .line 179
    :cond_3
    const/4 v3, 0x5

    .line 180
    invoke-static {v0, v3}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 181
    .line 182
    .line 183
    const/16 v3, 0x64

    .line 184
    .line 185
    invoke-virtual {v0, v3, v2}, Lׅ/zp1;->g0(ILandroid/preference/Preference;)V

    .line 186
    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :pswitch_4
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast v0, Lׅ/bf1;

    .line 193
    .line 194
    iget-object v2, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v2, Lׅ/ue1;

    .line 197
    .line 198
    new-instance v3, Lׅ/xe1;

    .line 199
    .line 200
    invoke-direct {v3, v0, v2}, Lׅ/xe1;-><init>(Lׅ/bf1;Lׅ/ue1;)V

    .line 201
    .line 202
    .line 203
    return-object v3

    .line 204
    :pswitch_5
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v0, Lׅ/bf1;

    .line 207
    .line 208
    iget-object v2, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v2, Lׅ/cd1;

    .line 211
    .line 212
    new-instance v3, Lׅ/ed1;

    .line 213
    .line 214
    invoke-direct {v3, v0, v2}, Lׅ/ed1;-><init>(Lׅ/bf1;Lׅ/cd1;)V

    .line 215
    .line 216
    .line 217
    return-object v3

    .line 218
    :pswitch_6
    invoke-direct {v1}, Lׅ/yb0;->В()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    return-object v0

    .line 223
    :pswitch_7
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 224
    .line 225
    check-cast v0, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;

    .line 226
    .line 227
    iget-object v2, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 228
    .line 229
    check-cast v2, Lׅ/dd0;

    .line 230
    .line 231
    sget-object v3, Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;->Companion:Lׅ/ad0;

    .line 232
    .line 233
    new-instance v3, Lׅ/p01;

    .line 234
    .line 235
    new-instance v5, Ljava/io/File;

    .line 236
    .line 237
    invoke-virtual {v0}, Landroid/content/Context;->getNoBackupFilesDir()Ljava/io/File;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    const-string v7, "migration"

    .line 242
    .line 243
    invoke-direct {v5, v6, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-direct {v3, v0, v5}, Lׅ/p01;-><init>(Landroid/content/Context;Ljava/io/File;)V

    .line 247
    .line 248
    .line 249
    iget-object v5, v3, Lׅ/p01;->X:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v5, Ljava/io/File;

    .line 252
    .line 253
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    .line 254
    .line 255
    .line 256
    move-result v6

    .line 257
    if-nez v6, :cond_4

    .line 258
    .line 259
    goto :goto_3

    .line 260
    :cond_4
    const-string v6, "HuaweiMigrationSwap"

    .line 261
    .line 262
    const-string v7, "discardReplaced"

    .line 263
    .line 264
    invoke-static {v6, v7}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 265
    .line 266
    .line 267
    const-string v6, "discard replaced"

    .line 268
    .line 269
    invoke-virtual {v3, v6}, Lׅ/p01;->p(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    invoke-static {v5}, Lׅ/th;->H(Ljava/io/File;)V

    .line 273
    .line 274
    .line 275
    :goto_3
    invoke-virtual {v2}, Lׅ/dd0;->B()Lׅ/sc0;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    iget-object v3, v0, Lcom/maxmpz/audioplayer/common/BaseActivity;->С:Landroid/os/Handler;

    .line 280
    .line 281
    new-instance v5, Lׅ/wc0;

    .line 282
    .line 283
    invoke-direct {v5, v0, v2, v4}, Lׅ/wc0;-><init>(Lcom/maxmpz/audioplayer/dialogs/HuaweiMigrationActivity;Lׅ/sc0;I)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v3, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 287
    .line 288
    .line 289
    goto/16 :goto_0

    .line 290
    .line 291
    :pswitch_8
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 292
    .line 293
    check-cast v0, Lׅ/ac0;

    .line 294
    .line 295
    iget-object v2, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 296
    .line 297
    check-cast v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 298
    .line 299
    iget-object v3, v0, Lׅ/ac0;->B:Lׅ/wb0;

    .line 300
    .line 301
    iget-object v2, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v2, Lׅ/do1;

    .line 304
    .line 305
    invoke-virtual {v3, v0, v2}, Lׅ/wb0;->В(Lׅ/ac0;Lׅ/do1;)V

    .line 306
    .line 307
    .line 308
    goto/16 :goto_0

    .line 309
    .line 310
    :pswitch_9
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast v0, Lׅ/zb0;

    .line 313
    .line 314
    iget-object v2, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 315
    .line 316
    check-cast v2, Lׅ/do1;

    .line 317
    .line 318
    new-instance v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 319
    .line 320
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 321
    .line 322
    .line 323
    iget-object v4, v0, Lׅ/zb0;->A:Lׅ/ac0;

    .line 324
    .line 325
    iget-object v6, v4, Lׅ/ac0;->f:Lׅ/ic0;

    .line 326
    .line 327
    monitor-enter v6

    .line 328
    :try_start_0
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 329
    :try_start_1
    iget-object v0, v4, Lׅ/ac0;->с:Lׅ/do1;

    .line 330
    .line 331
    new-instance v7, Lׅ/do1;

    .line 332
    .line 333
    invoke-direct {v7}, Lׅ/do1;-><init>()V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v7, v0}, Lׅ/do1;->B(Lׅ/do1;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v7, v2}, Lׅ/do1;->B(Lׅ/do1;)V

    .line 340
    .line 341
    .line 342
    iput-object v7, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 343
    .line 344
    invoke-virtual {v7}, Lׅ/do1;->В()I

    .line 345
    .line 346
    .line 347
    move-result v2

    .line 348
    int-to-long v7, v2

    .line 349
    invoke-virtual {v0}, Lׅ/do1;->В()I

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    int-to-long v9, v0

    .line 354
    sub-long/2addr v7, v9

    .line 355
    const-wide/16 v9, 0x0

    .line 356
    .line 357
    cmp-long v2, v7, v9

    .line 358
    .line 359
    if-eqz v2, :cond_6

    .line 360
    .line 361
    iget-object v0, v4, Lׅ/ac0;->A:Ljava/util/LinkedHashMap;

    .line 362
    .line 363
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 364
    .line 365
    .line 366
    move-result v0

    .line 367
    if-eqz v0, :cond_5

    .line 368
    .line 369
    goto :goto_5

    .line 370
    :cond_5
    iget-object v0, v4, Lׅ/ac0;->A:Ljava/util/LinkedHashMap;

    .line 371
    .line 372
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    new-array v9, v5, [Lׅ/hc0;

    .line 377
    .line 378
    invoke-interface {v0, v9}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v0

    .line 382
    check-cast v0, [Lׅ/hc0;

    .line 383
    .line 384
    :goto_4
    move-object v9, v0

    .line 385
    goto :goto_6

    .line 386
    :catchall_0
    move-exception v0

    .line 387
    goto :goto_9

    .line 388
    :cond_6
    :goto_5
    const/4 v0, 0x0

    .line 389
    goto :goto_4

    .line 390
    :goto_6
    iget-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 391
    .line 392
    check-cast v0, Lׅ/do1;

    .line 393
    .line 394
    const-string v10, "<set-?>"

    .line 395
    .line 396
    invoke-static {v0, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 397
    .line 398
    .line 399
    iput-object v0, v4, Lׅ/ac0;->с:Lׅ/do1;

    .line 400
    .line 401
    iget-object v11, v4, Lׅ/ac0;->р:Lׅ/f02;

    .line 402
    .line 403
    new-instance v0, Ljava/lang/StringBuilder;

    .line 404
    .line 405
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 406
    .line 407
    .line 408
    iget-object v10, v4, Lׅ/ac0;->X:Ljava/lang/String;

    .line 409
    .line 410
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    const-string v10, " onSettings"

    .line 414
    .line 415
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v12

    .line 422
    new-instance v15, Lׅ/yb0;

    .line 423
    .line 424
    const/4 v0, 0x2

    .line 425
    invoke-direct {v15, v4, v0, v3}, Lׅ/yb0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 426
    .line 427
    .line 428
    const/16 v16, 0x6

    .line 429
    .line 430
    const-wide/16 v13, 0x0

    .line 431
    .line 432
    invoke-static/range {v11 .. v16}, Lׅ/f02;->А(Lׅ/f02;Ljava/lang/String;JLkotlin/jvm/functions/Function0;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 433
    .line 434
    .line 435
    :try_start_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 436
    :try_start_3
    iget-object v0, v4, Lׅ/ac0;->f:Lׅ/ic0;

    .line 437
    .line 438
    iget-object v3, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 439
    .line 440
    check-cast v3, Lׅ/do1;

    .line 441
    .line 442
    invoke-virtual {v0, v3}, Lׅ/ic0;->В(Lׅ/do1;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 443
    .line 444
    .line 445
    goto :goto_7

    .line 446
    :catchall_1
    move-exception v0

    .line 447
    goto :goto_a

    .line 448
    :catch_0
    move-exception v0

    .line 449
    :try_start_4
    sget-object v3, Lׅ/i00;->x:Lׅ/i00;

    .line 450
    .line 451
    invoke-virtual {v4, v3, v3, v0}, Lׅ/ac0;->В(Lׅ/i00;Lׅ/i00;Ljava/io/IOException;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 452
    .line 453
    .line 454
    :goto_7
    monitor-exit v6

    .line 455
    if-eqz v9, :cond_8

    .line 456
    .line 457
    array-length v0, v9

    .line 458
    :goto_8
    if-ge v5, v0, :cond_8

    .line 459
    .line 460
    aget-object v3, v9, v5

    .line 461
    .line 462
    monitor-enter v3

    .line 463
    :try_start_5
    iget-wide v10, v3, Lׅ/hc0;->y:J

    .line 464
    .line 465
    add-long/2addr v10, v7

    .line 466
    iput-wide v10, v3, Lׅ/hc0;->y:J

    .line 467
    .line 468
    if-lez v2, :cond_7

    .line 469
    .line 470
    invoke-virtual {v3}, Ljava/lang/Object;->notifyAll()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 471
    .line 472
    .line 473
    :cond_7
    monitor-exit v3

    .line 474
    add-int/lit8 v5, v5, 0x1

    .line 475
    .line 476
    goto :goto_8

    .line 477
    :catchall_2
    move-exception v0

    .line 478
    monitor-exit v3

    .line 479
    throw v0

    .line 480
    :cond_8
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 481
    .line 482
    return-object v0

    .line 483
    :goto_9
    :try_start_6
    monitor-exit v4

    .line 484
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 485
    :goto_a
    monitor-exit v6

    .line 486
    throw v0

    .line 487
    :pswitch_a
    iget-object v0, v1, Lׅ/yb0;->A:Ljava/lang/Object;

    .line 488
    .line 489
    move-object v2, v0

    .line 490
    check-cast v2, Lׅ/ac0;

    .line 491
    .line 492
    iget-object v0, v1, Lׅ/yb0;->X:Ljava/lang/Object;

    .line 493
    .line 494
    move-object v3, v0

    .line 495
    check-cast v3, Lׅ/hc0;

    .line 496
    .line 497
    :try_start_7
    iget-object v0, v2, Lׅ/ac0;->B:Lׅ/wb0;

    .line 498
    .line 499
    invoke-virtual {v0, v3}, Lׅ/wb0;->B(Lׅ/hc0;)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1

    .line 500
    .line 501
    .line 502
    goto :goto_b

    .line 503
    :catch_1
    move-exception v0

    .line 504
    sget-object v4, Lׅ/o31;->В:Lׅ/o31;

    .line 505
    .line 506
    sget-object v4, Lׅ/o31;->В:Lׅ/o31;

    .line 507
    .line 508
    new-instance v5, Ljava/lang/StringBuilder;

    .line 509
    .line 510
    const-string v6, "Http2Connection.Listener failure for "

    .line 511
    .line 512
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 513
    .line 514
    .line 515
    iget-object v2, v2, Lׅ/ac0;->X:Ljava/lang/String;

    .line 516
    .line 517
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    const/4 v5, 0x4

    .line 525
    invoke-virtual {v4, v2, v5, v0}, Lׅ/o31;->у(Ljava/lang/String;ILjava/lang/Throwable;)V

    .line 526
    .line 527
    .line 528
    :try_start_8
    sget-object v2, Lׅ/i00;->x:Lׅ/i00;

    .line 529
    .line 530
    invoke-virtual {v3, v2, v0}, Lׅ/hc0;->А(Lׅ/i00;Ljava/io/IOException;)V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_2

    .line 531
    .line 532
    .line 533
    :catch_2
    :goto_b
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 534
    .line 535
    return-object v0

    .line 536
    nop

    .line 537
    :pswitch_data_0
    .packed-switch 0x0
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
