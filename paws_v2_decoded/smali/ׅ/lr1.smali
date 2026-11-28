.class public final Lׅ/lr1;
.super Lׅ/yq1;
.source "_"


# instance fields
.field public final l:Ljava/lang/Object;

.field public m:Lcom/maxmpz/audioplayer/preference/ProgressPreference;

.field public n:Z

.field public q:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/go1;I)V
    .locals 1

    .line 1
    const v0, 0x7f160026

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 5
    .line 6
    .line 7
    new-instance p1, Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lׅ/lr1;->l:Ljava/lang/Object;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic J(Lׅ/lr1;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    const-string v0, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 4
    .line 5
    filled-new-array {v0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/16 v1, 0x2711

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Landroid/preference/PreferenceActivity;->requestPermissions([Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final L()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/a20;->f1:Lׅ/mt1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lׅ/hh;->у(Z)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lׅ/a20;->Н:Lׅ/a20;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v2}, Lׅ/m30;->c(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lׅ/yq1;->k(Z)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lׅ/lr1;->q:Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    if-nez v0, :cond_1

    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-virtual {v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->dismiss()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final M()V
    .locals 4

    .line 1
    const-string v0, "music_folders_button"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lׅ/hr1;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, Lׅ/hr1;-><init>(Lׅ/lr1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 16
    .line 17
    .line 18
    sget-boolean v1, Lׅ/gk1;->x:Z

    .line 19
    .line 20
    const v3, 0x7f0807ca

    .line 21
    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const v1, 0x7f020231

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setIcon(I)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v3, "\n\n"

    .line 46
    .line 47
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const v3, 0x7f080504

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v3, "\n"

    .line 61
    .line 62
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const v3, 0x7f0804d8

    .line 66
    .line 67
    .line 68
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_0
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setIcon(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setSummary(I)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final N(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    const-string v1, "rescan_folders"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    move-object v5, v0

    .line 10
    check-cast v5, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 11
    .line 12
    iput-object v5, p0, Lׅ/lr1;->m:Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 15
    .line 16
    const-string v1, "erase_and_rescan"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    move-object v6, v0

    .line 23
    check-cast v6, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 24
    .line 25
    if-eqz v5, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lׅ/yq1;->B:Landroid/os/Handler;

    .line 28
    .line 29
    iget-object v7, p0, Lׅ/lr1;->l:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 35
    .line 36
    const v2, 0x7f0d015b

    .line 37
    .line 38
    .line 39
    invoke-static {v1, v2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const v2, 0x7f0d004c

    .line 44
    .line 45
    .line 46
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    new-instance v1, Lׅ/gr1;

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    move-object v4, p0

    .line 54
    invoke-direct/range {v1 .. v6}, Lׅ/gr1;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 60
    .line 61
    .line 62
    move-result-wide v2

    .line 63
    const-wide/16 v4, 0x64

    .line 64
    .line 65
    add-long/2addr v2, v4

    .line 66
    invoke-virtual {v0, v1, v7, v2, v3}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_0
    invoke-virtual {v1}, Lׅ/gr1;->run()V

    .line 71
    .line 72
    .line 73
    :cond_1
    return-void
.end method

.method public final a()V
    .locals 3

    .line 1
    invoke-super {p0}, Lׅ/yq1;->a()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x21

    .line 7
    .line 8
    if-lt v0, v1, :cond_1

    .line 9
    .line 10
    iget-boolean v0, p0, Lׅ/lr1;->n:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lׅ/lr1;->n:Z

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 18
    .line 19
    invoke-static {v1}, Lׅ/ip0;->B(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lׅ/lr1;->L()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const-string v1, "file_access_legacy"

    .line 30
    .line 31
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/preference/TwoStatePreference;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    const v3, 0x7f0d0045

    .line 8
    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lׅ/lr1;->M()V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 v4, 0x1

    .line 16
    const v5, 0x7f160016

    .line 17
    .line 18
    .line 19
    iget v6, v0, Lׅ/yq1;->A:I

    .line 20
    .line 21
    if-eq v1, v3, :cond_1

    .line 22
    .line 23
    const v3, 0x7f0d0046

    .line 24
    .line 25
    .line 26
    if-eq v1, v3, :cond_1

    .line 27
    .line 28
    const v3, 0x7f0d0047

    .line 29
    .line 30
    .line 31
    if-eq v1, v3, :cond_1

    .line 32
    .line 33
    const v3, 0x7f0d0048

    .line 34
    .line 35
    .line 36
    if-ne v1, v3, :cond_2

    .line 37
    .line 38
    :cond_1
    move/from16 v14, p3

    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_2
    const v3, 0x7f0d03d5

    .line 43
    .line 44
    .line 45
    const/4 v7, 0x0

    .line 46
    const/4 v8, 0x2

    .line 47
    const-string v9, ", "

    .line 48
    .line 49
    const v10, 0x7f0803b6

    .line 50
    .line 51
    .line 52
    iget-object v11, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 53
    .line 54
    if-ne v1, v3, :cond_4

    .line 55
    .line 56
    if-ne v6, v5, :cond_3

    .line 57
    .line 58
    iget-object v3, v0, Lׅ/lr1;->m:Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 59
    .line 60
    if-eqz v3, :cond_3

    .line 61
    .line 62
    sget v5, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 63
    .line 64
    if-ne v5, v4, :cond_3

    .line 65
    .line 66
    const v5, 0x7f08028b

    .line 67
    .line 68
    .line 69
    invoke-virtual {v11, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    const v6, 0x7f080282

    .line 74
    .line 75
    .line 76
    invoke-virtual {v11, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    invoke-virtual {v11, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v10

    .line 84
    new-instance v11, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v12

    .line 93
    new-array v13, v8, [Ljava/lang/Object;

    .line 94
    .line 95
    aput-object v5, v13, v7

    .line 96
    .line 97
    aput-object v12, v13, v4

    .line 98
    .line 99
    invoke-static {v10, v13}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    new-array v8, v8, [Ljava/lang/Object;

    .line 114
    .line 115
    aput-object v6, v8, v7

    .line 116
    .line 117
    aput-object v5, v8, v4

    .line 118
    .line 119
    invoke-static {v10, v8}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-virtual {v3, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    :cond_3
    move/from16 v14, p3

    .line 134
    .line 135
    goto/16 :goto_2

    .line 136
    .line 137
    :cond_4
    const v3, 0x7f0d03d6

    .line 138
    .line 139
    .line 140
    if-ne v1, v3, :cond_3

    .line 141
    .line 142
    if-ne v6, v5, :cond_3

    .line 143
    .line 144
    instance-of v3, v2, Ljava/lang/Integer;

    .line 145
    .line 146
    if-eqz v3, :cond_5

    .line 147
    .line 148
    move-object v3, v2

    .line 149
    check-cast v3, Ljava/lang/Integer;

    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    goto :goto_0

    .line 156
    :cond_5
    const/4 v3, 0x0

    .line 157
    :goto_0
    iget-object v5, v0, Lׅ/lr1;->m:Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 158
    .line 159
    if-eqz v5, :cond_3

    .line 160
    .line 161
    sget v6, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 162
    .line 163
    if-ne v6, v8, :cond_3

    .line 164
    .line 165
    const v6, 0x7f080527

    .line 166
    .line 167
    .line 168
    invoke-virtual {v11, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    const v12, 0x7f0809d7

    .line 173
    .line 174
    .line 175
    invoke-virtual {v11, v12}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v12

    .line 179
    invoke-virtual {v11, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v10

    .line 183
    new-instance v11, Ljava/lang/StringBuilder;

    .line 184
    .line 185
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 186
    .line 187
    .line 188
    new-instance v13, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    move/from16 v14, p3

    .line 194
    .line 195
    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string v15, "/"

    .line 199
    .line 200
    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    new-array v13, v8, [Ljava/lang/Object;

    .line 211
    .line 212
    aput-object v12, v13, v7

    .line 213
    .line 214
    aput-object v3, v13, v4

    .line 215
    .line 216
    invoke-static {v10, v13}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    new-array v8, v8, [Ljava/lang/Object;

    .line 231
    .line 232
    aput-object v6, v8, v7

    .line 233
    .line 234
    aput-object v3, v8, v4

    .line 235
    .line 236
    invoke-static {v10, v8}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    invoke-virtual {v5, v3}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    goto :goto_2

    .line 251
    :goto_1
    if-ne v6, v5, :cond_6

    .line 252
    .line 253
    invoke-virtual {v0, v4}, Lׅ/lr1;->N(Z)V

    .line 254
    .line 255
    .line 256
    :cond_6
    :goto_2
    invoke-super/range {p0 .. p5}, Lׅ/yq1;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    return-void
.end method

.method public final w()V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    const-string v1, "rescan_folders"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lׅ/hr1;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-direct {v1, p0, v2}, Lׅ/hr1;-><init>(Lׅ/lr1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, v0}, Lׅ/lr1;->N(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/lr1;->M()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 26
    .line 27
    const-string v3, "auto_find_button"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-boolean v3, Lׅ/p31;->О:Z

    .line 34
    .line 35
    const/4 v4, 0x2

    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 39
    .line 40
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance v3, Lׅ/hr1;

    .line 45
    .line 46
    invoke-direct {v3, p0, v4}, Lׅ/hr1;-><init>(Lׅ/lr1;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 53
    .line 54
    const-string v3, "skip_video"

    .line 55
    .line 56
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    new-instance v3, Lׅ/jr1;

    .line 61
    .line 62
    invoke-direct {v3, p0, v0}, Lׅ/jr1;-><init>(Lׅ/lr1;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 66
    .line 67
    .line 68
    const-string v1, "erase_and_rescan"

    .line 69
    .line 70
    iget-object v3, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 71
    .line 72
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    new-instance v3, Lׅ/ws1;

    .line 77
    .line 78
    iget-object v5, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 79
    .line 80
    invoke-direct {v3, p0, v5, v0}, Lׅ/ws1;-><init>(Lׅ/yq1;Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 84
    .line 85
    .line 86
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 87
    .line 88
    const-string v3, "scan_min_track_duration"

    .line 89
    .line 90
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    new-instance v3, Lׅ/jr1;

    .line 95
    .line 96
    invoke-direct {v3, p0, v2}, Lׅ/jr1;-><init>(Lׅ/lr1;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 100
    .line 101
    .line 102
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 103
    .line 104
    const-string v2, "long_skip_rewind"

    .line 105
    .line 106
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iget-object v2, p0, Lׅ/yq1;->j:Lׅ/nq1;

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 113
    .line 114
    .line 115
    const-string v1, "_legacy_access_warning"

    .line 116
    .line 117
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 118
    .line 119
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    const/16 v2, 0x1f

    .line 124
    .line 125
    const-class v3, Lׅ/p8;

    .line 126
    .line 127
    const/16 v6, 0x20

    .line 128
    .line 129
    const/16 v7, 0x1d

    .line 130
    .line 131
    if-eqz v1, :cond_8

    .line 132
    .line 133
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 134
    .line 135
    const/16 v9, 0x21

    .line 136
    .line 137
    const-string v10, "\n\n"

    .line 138
    .line 139
    if-lt v8, v9, :cond_5

    .line 140
    .line 141
    sget-object v8, Lׅ/a20;->f1:Lׅ/mt1;

    .line 142
    .line 143
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 144
    .line 145
    const v9, 0x7f08037a

    .line 146
    .line 147
    .line 148
    const v11, 0x7f080379

    .line 149
    .line 150
    .line 151
    if-nez v8, :cond_2

    .line 152
    .line 153
    invoke-static {v5}, Lׅ/ip0;->В(Landroid/content/Context;)Z

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    if-eqz v8, :cond_1

    .line 158
    .line 159
    iget-object v8, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 160
    .line 161
    invoke-virtual {v8, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 162
    .line 163
    .line 164
    goto/16 :goto_1

    .line 165
    .line 166
    :cond_1
    new-instance v8, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v5, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v5, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v9

    .line 185
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v8

    .line 192
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 193
    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :cond_2
    invoke-static {v5}, Lׅ/ip0;->В(Landroid/content/Context;)Z

    .line 198
    .line 199
    .line 200
    move-result v8

    .line 201
    if-eqz v8, :cond_4

    .line 202
    .line 203
    invoke-static {v5}, Lׅ/ip0;->B(Landroid/content/Context;)Z

    .line 204
    .line 205
    .line 206
    move-result v8

    .line 207
    if-eqz v8, :cond_3

    .line 208
    .line 209
    iget-object v8, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 210
    .line 211
    invoke-virtual {v8, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 212
    .line 213
    .line 214
    goto/16 :goto_1

    .line 215
    .line 216
    :cond_3
    new-instance v8, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 219
    .line 220
    .line 221
    const v9, 0x7f080057

    .line 222
    .line 223
    .line 224
    invoke-virtual {v5, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const v9, 0x7f0804d6

    .line 235
    .line 236
    .line 237
    invoke-virtual {v5, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v9

    .line 241
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    const v9, 0x7f08084a

    .line 248
    .line 249
    .line 250
    invoke-virtual {v5, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v9

    .line 254
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v8

    .line 261
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 262
    .line 263
    .line 264
    new-instance v8, Lׅ/hr1;

    .line 265
    .line 266
    const/4 v9, 0x3

    .line 267
    invoke-direct {v8, p0, v9}, Lׅ/hr1;-><init>(Lׅ/lr1;I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 271
    .line 272
    .line 273
    goto/16 :goto_1

    .line 274
    .line 275
    :cond_4
    new-instance v8, Ljava/lang/StringBuilder;

    .line 276
    .line 277
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v5, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v11

    .line 284
    invoke-virtual {v8, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {v5, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v9

    .line 294
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 298
    .line 299
    .line 300
    const v9, 0x7f08037b

    .line 301
    .line 302
    .line 303
    invoke-virtual {v5, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v9

    .line 307
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v8

    .line 314
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 315
    .line 316
    .line 317
    goto :goto_1

    .line 318
    :cond_5
    if-lt v8, v7, :cond_7

    .line 319
    .line 320
    if-le v8, v6, :cond_6

    .line 321
    .line 322
    invoke-static {v5, v3}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 323
    .line 324
    .line 325
    move-result-object v9

    .line 326
    check-cast v9, Lׅ/p8;

    .line 327
    .line 328
    if-eqz v9, :cond_7

    .line 329
    .line 330
    check-cast v9, Lcom/maxmpz/audioplayer/Application;

    .line 331
    .line 332
    if-lt v8, v7, :cond_7

    .line 333
    .line 334
    if-le v8, v2, :cond_6

    .line 335
    .line 336
    invoke-static {v9}, Lׅ/ip0;->В(Landroid/content/Context;)Z

    .line 337
    .line 338
    .line 339
    move-result v9

    .line 340
    if-eqz v9, :cond_7

    .line 341
    .line 342
    :cond_6
    if-gt v8, v6, :cond_7

    .line 343
    .line 344
    sget-object v8, Lׅ/a20;->f1:Lׅ/mt1;

    .line 345
    .line 346
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    .line 347
    .line 348
    if-eqz v8, :cond_7

    .line 349
    .line 350
    const-string v8, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 351
    .line 352
    invoke-virtual {v5, v8}, Landroid/preference/PreferenceActivity;->checkSelfPermission(Ljava/lang/String;)I

    .line 353
    .line 354
    .line 355
    move-result v8

    .line 356
    if-eqz v8, :cond_7

    .line 357
    .line 358
    new-instance v8, Ljava/lang/StringBuilder;

    .line 359
    .line 360
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 361
    .line 362
    .line 363
    const v9, 0x7f080377

    .line 364
    .line 365
    .line 366
    invoke-virtual {v5, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v9

    .line 370
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 371
    .line 372
    .line 373
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 374
    .line 375
    .line 376
    const v9, 0x7f08084b

    .line 377
    .line 378
    .line 379
    invoke-virtual {v5, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v9

    .line 383
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 384
    .line 385
    .line 386
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v8

    .line 390
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 391
    .line 392
    .line 393
    new-instance v8, Lׅ/hr1;

    .line 394
    .line 395
    const/4 v9, 0x4

    .line 396
    invoke-direct {v8, p0, v9}, Lׅ/hr1;-><init>(Lׅ/lr1;I)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 400
    .line 401
    .line 402
    goto :goto_1

    .line 403
    :cond_7
    iget-object v8, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 404
    .line 405
    invoke-virtual {v8, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 406
    .line 407
    .line 408
    :cond_8
    :goto_1
    const-string v1, "some_saf_folders_unavailable"

    .line 409
    .line 410
    iget-object v8, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 411
    .line 412
    invoke-virtual {v8, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    if-eqz v1, :cond_9

    .line 417
    .line 418
    invoke-static {v5}, Lׅ/jp;->y(Landroid/content/Context;)Z

    .line 419
    .line 420
    .line 421
    move-result v8

    .line 422
    if-nez v8, :cond_9

    .line 423
    .line 424
    iget-object v8, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 425
    .line 426
    invoke-virtual {v8, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 427
    .line 428
    .line 429
    :cond_9
    const-string v1, "file_access_legacy"

    .line 430
    .line 431
    iget-object v8, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 432
    .line 433
    invoke-virtual {v8, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 438
    .line 439
    if-lt v8, v7, :cond_b

    .line 440
    .line 441
    if-le v8, v6, :cond_a

    .line 442
    .line 443
    invoke-static {v5, v3}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 444
    .line 445
    .line 446
    move-result-object v3

    .line 447
    check-cast v3, Lׅ/p8;

    .line 448
    .line 449
    if-eqz v3, :cond_b

    .line 450
    .line 451
    check-cast v3, Lcom/maxmpz/audioplayer/Application;

    .line 452
    .line 453
    if-lt v8, v7, :cond_b

    .line 454
    .line 455
    if-le v8, v2, :cond_a

    .line 456
    .line 457
    invoke-static {v3}, Lׅ/ip0;->В(Landroid/content/Context;)Z

    .line 458
    .line 459
    .line 460
    move-result v2

    .line 461
    if-eqz v2, :cond_b

    .line 462
    .line 463
    :cond_a
    new-instance v0, Lׅ/jr1;

    .line 464
    .line 465
    invoke-direct {v0, p0, v4}, Lׅ/jr1;-><init>(Lׅ/lr1;I)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 469
    .line 470
    .line 471
    goto :goto_2

    .line 472
    :cond_b
    if-lt v8, v7, :cond_c

    .line 473
    .line 474
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 475
    .line 476
    .line 477
    const v0, 0x7f0803b5

    .line 478
    .line 479
    .line 480
    invoke-virtual {v5, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 485
    .line 486
    .line 487
    goto :goto_2

    .line 488
    :cond_c
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 489
    .line 490
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 491
    .line 492
    .line 493
    :goto_2
    const-string v0, "reset_stats"

    .line 494
    .line 495
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 496
    .line 497
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    if-eqz v0, :cond_d

    .line 502
    .line 503
    new-instance v1, Lׅ/hr1;

    .line 504
    .line 505
    const/4 v2, 0x5

    .line 506
    invoke-direct {v1, p0, v2}, Lׅ/hr1;-><init>(Lׅ/lr1;I)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 510
    .line 511
    .line 512
    :cond_d
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 513
    .line 514
    const-string v1, "restore_defaults"

    .line 515
    .line 516
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    new-instance v1, Lׅ/hr1;

    .line 521
    .line 522
    const/4 v2, 0x6

    .line 523
    invoke-direct {v1, p0, v2}, Lׅ/hr1;-><init>(Lׅ/lr1;I)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 527
    .line 528
    .line 529
    return-void
.end method

.method public final с(I[Ljava/lang/String;[I)Z
    .locals 2

    .line 1
    const/16 v0, 0x2711

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    array-length p1, p2

    .line 7
    const/4 v0, 0x1

    .line 8
    if-ne p1, v0, :cond_1

    .line 9
    .line 10
    array-length p1, p3

    .line 11
    if-ne p1, v0, :cond_1

    .line 12
    .line 13
    aget-object p1, p2, v1

    .line 14
    .line 15
    const-string p2, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 16
    .line 17
    invoke-static {p1, p2}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    aget p1, p3, v1

    .line 24
    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lׅ/yq1;->k(Z)V

    .line 28
    .line 29
    .line 30
    return v0

    .line 31
    :cond_0
    new-instance p1, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 32
    .line 33
    iget-object p2, p0, Lׅ/yq1;->x:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 34
    .line 35
    invoke-direct {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 36
    .line 37
    .line 38
    const p2, 0x7f0805d0

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const p2, 0x7f0809e4

    .line 46
    .line 47
    .line 48
    iget-object p3, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 49
    .line 50
    invoke-virtual {p3, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p1, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const p2, 0x7f080169

    .line 59
    .line 60
    .line 61
    const/4 p3, 0x0

    .line 62
    invoke-virtual {p1, p2, p3}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance p2, Lׅ/ir1;

    .line 67
    .line 68
    invoke-direct {p2, p0, v1}, Lׅ/ir1;-><init>(Lׅ/lr1;I)V

    .line 69
    .line 70
    .line 71
    const p3, 0x7f0801dd

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, p3, p2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 79
    .line 80
    .line 81
    return v0

    .line 82
    :cond_1
    return v1
.end method
