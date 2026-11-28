.class public final Lׅ/xs1;
.super Lׅ/js1;
.source "_"


# instance fields
.field public final j:Ljava/lang/Object;

.field public k:Lcom/auris/audioplayer/preference/ProgressPreference;

.field public l:Z

.field public m:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/tp1;I)V
    .locals 1

    .line 1
    const v0, 0x7f160026

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lׅ/js1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/is1;II)V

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
    iput-object p1, p0, Lׅ/xs1;->j:Ljava/lang/Object;

    .line 13
    .line 14
    return-void
.end method

.method public static synthetic F(Lׅ/xs1;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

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
.method public final C(I[Ljava/lang/String;[I)Z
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
    invoke-static {p1, p2}, Lcom/auris/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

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
    invoke-virtual {p0, v0}, Lׅ/js1;->h(Z)V

    .line 28
    .line 29
    .line 30
    return v0

    .line 31
    :cond_0
    new-instance p1, Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 32
    .line 33
    iget-object p2, p0, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 34
    .line 35
    invoke-direct {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/t91;)V

    .line 36
    .line 37
    .line 38
    const p2, 0x7f080545

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setTitle(I)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const p2, 0x7f080923

    .line 46
    .line 47
    .line 48
    iget-object p3, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 49
    .line 50
    invoke-virtual {p3, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p1, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const p2, 0x7f0800f9

    .line 59
    .line 60
    .line 61
    const/4 p3, 0x0

    .line 62
    invoke-virtual {p1, p2, p3}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    new-instance p2, Lׅ/ts1;

    .line 67
    .line 68
    const/4 p3, 0x0

    .line 69
    invoke-direct {p2, p0, p3}, Lׅ/ts1;-><init>(Lׅ/xs1;I)V

    .line 70
    .line 71
    .line 72
    const p3, 0x7f080178

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p3, p2}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/auris/widget/app/PseudoAlertDialog$Builder;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Lcom/auris/widget/app/PseudoAlertDialog$Builder;->show()Lcom/auris/widget/app/PseudoAlertDialog;

    .line 80
    .line 81
    .line 82
    return v0

    .line 83
    :cond_1
    return v1
.end method

.method public final G()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/m30;->e1:Lׅ/xu1;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lׅ/ih;->у(Z)V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lׅ/m30;->K:Lׅ/m30;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v2}, Lׅ/y40;->С(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Lׅ/js1;->h(Z)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lׅ/xs1;->m:Ljava/lang/ref/WeakReference;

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
    check-cast v0, Lcom/auris/widget/app/PseudoAlertDialog;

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
    invoke-virtual {v0}, Lcom/auris/widget/app/PseudoAlertDialog;->dismiss()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final I()V
    .locals 4

    .line 1
    const-string v0, "music_folders_button"

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lׅ/ss1;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v1, p0, v2}, Lׅ/ss1;-><init>(Lׅ/xs1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 16
    .line 17
    .line 18
    sget-boolean v1, Lׅ/sl1;->x:Z

    .line 19
    .line 20
    const v2, 0x7f080736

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
    iget-object v3, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 37
    .line 38
    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, "\n\n"

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const v2, 0x7f08047a

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v2, "\n"

    .line 61
    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const v2, 0x7f08044e

    .line 66
    .line 67
    .line 68
    invoke-virtual {v3, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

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
    const/4 v1, 0x0

    .line 84
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setIcon(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setSummary(I)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final J(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    check-cast v0, Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 10
    .line 11
    iput-object v0, p0, Lׅ/xs1;->k:Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 12
    .line 13
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 14
    .line 15
    const-string v2, "erase_and_rescan"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v2, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 26
    .line 27
    iget-object v3, p0, Lׅ/xs1;->j:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object v4, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 33
    .line 34
    const v5, 0x7f0d015b

    .line 35
    .line 36
    .line 37
    invoke-static {v4, v5}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const v5, 0x7f0d004c

    .line 42
    .line 43
    .line 44
    invoke-interface {v4, v5}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    new-instance v5, Lׅ/rs1;

    .line 49
    .line 50
    invoke-direct {v5, p0, v4, v0, v1}, Lׅ/rs1;-><init>(Lׅ/xs1;ILcom/auris/audioplayer/preference/ProgressPreference;Lcom/auris/audioplayer/preference/ProgressPreference;)V

    .line 51
    .line 52
    .line 53
    if-eqz p1, :cond_0

    .line 54
    .line 55
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 56
    .line 57
    .line 58
    move-result-wide v0

    .line 59
    const-wide/16 v6, 0x64

    .line 60
    .line 61
    add-long/2addr v0, v6

    .line 62
    invoke-virtual {v2, v5, v3, v0, v1}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_0
    invoke-virtual {v5}, Lׅ/rs1;->run()V

    .line 67
    .line 68
    .line 69
    :cond_1
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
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
    invoke-virtual {v0}, Lׅ/xs1;->I()V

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
    iget v6, v0, Lׅ/js1;->A:I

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
    iget-object v11, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 53
    .line 54
    if-ne v1, v3, :cond_4

    .line 55
    .line 56
    if-ne v6, v5, :cond_3

    .line 57
    .line 58
    iget-object v3, v0, Lׅ/xs1;->k:Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 59
    .line 60
    if-eqz v3, :cond_3

    .line 61
    .line 62
    sget v5, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 63
    .line 64
    if-ne v5, v4, :cond_3

    .line 65
    .line 66
    const v5, 0x7f08021e

    .line 67
    .line 68
    .line 69
    invoke-virtual {v11, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    const v6, 0x7f080215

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
    invoke-static {v10, v13}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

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
    invoke-static {v10, v8}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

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
    invoke-virtual {v3, v4}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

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
    iget-object v5, v0, Lׅ/xs1;->k:Lcom/auris/audioplayer/preference/ProgressPreference;

    .line 158
    .line 159
    if-eqz v5, :cond_3

    .line 160
    .line 161
    sget v6, Lcom/auris/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 162
    .line 163
    if-ne v6, v8, :cond_3

    .line 164
    .line 165
    const v6, 0x7f08049d

    .line 166
    .line 167
    .line 168
    invoke-virtual {v11, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v6

    .line 172
    const v12, 0x7f080916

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
    invoke-static {v10, v13}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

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
    invoke-static {v10, v8}, Lcom/auris/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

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
    invoke-virtual {v5, v3}, Lcom/auris/audioplayer/preference/RawTextPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    goto :goto_2

    .line 251
    :goto_1
    if-ne v6, v5, :cond_6

    .line 252
    .line 253
    invoke-virtual {v0, v4}, Lׅ/xs1;->J(Z)V

    .line 254
    .line 255
    .line 256
    :cond_6
    :goto_2
    invoke-super/range {p0 .. p5}, Lׅ/js1;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    return-void
.end method

.method public final t()V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    new-instance v1, Lׅ/ss1;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-direct {v1, p0, v2}, Lׅ/ss1;-><init>(Lׅ/xs1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, v0}, Lׅ/xs1;->J(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lׅ/xs1;->I()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 26
    .line 27
    const-string v2, "auto_find_button"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sget-boolean v2, Lׅ/s41;->О:Z

    .line 34
    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 38
    .line 39
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    new-instance v2, Lׅ/ss1;

    .line 44
    .line 45
    const/4 v3, 0x2

    .line 46
    invoke-direct {v2, p0, v3}, Lׅ/ss1;-><init>(Lׅ/xs1;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 53
    .line 54
    const-string v2, "skip_video"

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    new-instance v2, Lׅ/vs1;

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    invoke-direct {v2, p0, v3}, Lׅ/vs1;-><init>(Lׅ/xs1;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 67
    .line 68
    .line 69
    const-string v1, "erase_and_rescan"

    .line 70
    .line 71
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 72
    .line 73
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    new-instance v2, Lׅ/hu1;

    .line 78
    .line 79
    iget-object v4, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 80
    .line 81
    invoke-direct {v2, p0, v4, v3}, Lׅ/hu1;-><init>(Lׅ/js1;Lcom/auris/audioplayer/preference/SettingsActivity;I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 85
    .line 86
    .line 87
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 88
    .line 89
    const-string v2, "scan_min_track_duration"

    .line 90
    .line 91
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    new-instance v2, Lׅ/vs1;

    .line 96
    .line 97
    const/4 v3, 0x1

    .line 98
    invoke-direct {v2, p0, v3}, Lׅ/vs1;-><init>(Lׅ/xs1;I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 102
    .line 103
    .line 104
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 105
    .line 106
    const-string v2, "long_skip_rewind"

    .line 107
    .line 108
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    iget-object v2, p0, Lׅ/js1;->h:Lׅ/as1;

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 115
    .line 116
    .line 117
    const-string v1, "_legacy_access_warning"

    .line 118
    .line 119
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 120
    .line 121
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    const/16 v2, 0x1f

    .line 126
    .line 127
    const-class v3, Lׅ/r8;

    .line 128
    .line 129
    const/16 v5, 0x20

    .line 130
    .line 131
    const/16 v6, 0x1d

    .line 132
    .line 133
    if-eqz v1, :cond_8

    .line 134
    .line 135
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 136
    .line 137
    const/16 v8, 0x21

    .line 138
    .line 139
    const-string v9, "\n\n"

    .line 140
    .line 141
    if-lt v7, v8, :cond_5

    .line 142
    .line 143
    sget-object v7, Lׅ/m30;->e1:Lׅ/xu1;

    .line 144
    .line 145
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 146
    .line 147
    const v8, 0x7f0802ed

    .line 148
    .line 149
    .line 150
    const v10, 0x7f0802eb

    .line 151
    .line 152
    .line 153
    if-nez v7, :cond_2

    .line 154
    .line 155
    invoke-static {v4}, Lׅ/wp0;->В(Landroid/content/Context;)Z

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    if-eqz v7, :cond_1

    .line 160
    .line 161
    iget-object v7, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 162
    .line 163
    invoke-virtual {v7, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 164
    .line 165
    .line 166
    goto/16 :goto_1

    .line 167
    .line 168
    :cond_1
    new-instance v7, Ljava/lang/StringBuilder;

    .line 169
    .line 170
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v4, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v10

    .line 177
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v8

    .line 187
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v7

    .line 194
    invoke-virtual {v1, v7}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 195
    .line 196
    .line 197
    goto/16 :goto_1

    .line 198
    .line 199
    :cond_2
    invoke-static {v4}, Lׅ/wp0;->В(Landroid/content/Context;)Z

    .line 200
    .line 201
    .line 202
    move-result v7

    .line 203
    if-eqz v7, :cond_4

    .line 204
    .line 205
    invoke-static {v4}, Lׅ/wp0;->B(Landroid/content/Context;)Z

    .line 206
    .line 207
    .line 208
    move-result v7

    .line 209
    if-eqz v7, :cond_3

    .line 210
    .line 211
    iget-object v7, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 212
    .line 213
    invoke-virtual {v7, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 214
    .line 215
    .line 216
    goto/16 :goto_1

    .line 217
    .line 218
    :cond_3
    new-instance v7, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 221
    .line 222
    .line 223
    const v8, 0x7f080056

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const v8, 0x7f08044c

    .line 237
    .line 238
    .line 239
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    const v8, 0x7f0807b5

    .line 250
    .line 251
    .line 252
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v8

    .line 256
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v7

    .line 263
    invoke-virtual {v1, v7}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 264
    .line 265
    .line 266
    new-instance v7, Lׅ/ss1;

    .line 267
    .line 268
    const/4 v8, 0x3

    .line 269
    invoke-direct {v7, p0, v8}, Lׅ/ss1;-><init>(Lׅ/xs1;I)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v1, v7}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 273
    .line 274
    .line 275
    goto/16 :goto_1

    .line 276
    .line 277
    :cond_4
    new-instance v7, Ljava/lang/StringBuilder;

    .line 278
    .line 279
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v4, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v10

    .line 286
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v8

    .line 296
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    const v8, 0x7f0802ee

    .line 303
    .line 304
    .line 305
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v8

    .line 309
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    .line 311
    .line 312
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    invoke-virtual {v1, v7}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 317
    .line 318
    .line 319
    goto :goto_1

    .line 320
    :cond_5
    if-lt v7, v6, :cond_7

    .line 321
    .line 322
    if-le v7, v5, :cond_6

    .line 323
    .line 324
    invoke-static {v4, v3}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 325
    .line 326
    .line 327
    move-result-object v8

    .line 328
    check-cast v8, Lׅ/r8;

    .line 329
    .line 330
    if-eqz v8, :cond_7

    .line 331
    .line 332
    check-cast v8, Lcom/auris/audioplayer/Application;

    .line 333
    .line 334
    if-lt v7, v6, :cond_7

    .line 335
    .line 336
    if-le v7, v2, :cond_6

    .line 337
    .line 338
    invoke-static {v8}, Lׅ/wp0;->В(Landroid/content/Context;)Z

    .line 339
    .line 340
    .line 341
    move-result v8

    .line 342
    if-eqz v8, :cond_7

    .line 343
    .line 344
    :cond_6
    if-gt v7, v5, :cond_7

    .line 345
    .line 346
    sget-object v7, Lׅ/m30;->e1:Lׅ/xu1;

    .line 347
    .line 348
    iget-boolean v7, v7, Lׅ/ih;->А:Z

    .line 349
    .line 350
    if-eqz v7, :cond_7

    .line 351
    .line 352
    const-string v7, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 353
    .line 354
    invoke-virtual {v4, v7}, Landroid/preference/PreferenceActivity;->checkSelfPermission(Ljava/lang/String;)I

    .line 355
    .line 356
    .line 357
    move-result v7

    .line 358
    if-eqz v7, :cond_7

    .line 359
    .line 360
    new-instance v7, Ljava/lang/StringBuilder;

    .line 361
    .line 362
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 363
    .line 364
    .line 365
    const v8, 0x7f0802e7

    .line 366
    .line 367
    .line 368
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v8

    .line 372
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 376
    .line 377
    .line 378
    const v8, 0x7f0807b6

    .line 379
    .line 380
    .line 381
    invoke-virtual {v4, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v8

    .line 385
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 386
    .line 387
    .line 388
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v7

    .line 392
    invoke-virtual {v1, v7}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 393
    .line 394
    .line 395
    new-instance v7, Lׅ/ss1;

    .line 396
    .line 397
    const/4 v8, 0x4

    .line 398
    invoke-direct {v7, p0, v8}, Lׅ/ss1;-><init>(Lׅ/xs1;I)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v1, v7}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 402
    .line 403
    .line 404
    goto :goto_1

    .line 405
    :cond_7
    iget-object v7, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 406
    .line 407
    invoke-virtual {v7, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 408
    .line 409
    .line 410
    :cond_8
    :goto_1
    const-string v1, "some_saf_folders_unavailable"

    .line 411
    .line 412
    iget-object v7, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 413
    .line 414
    invoke-virtual {v7, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    if-eqz v1, :cond_9

    .line 419
    .line 420
    invoke-static {v4}, Lׅ/qq;->y(Landroid/content/Context;)Z

    .line 421
    .line 422
    .line 423
    move-result v7

    .line 424
    if-nez v7, :cond_9

    .line 425
    .line 426
    iget-object v7, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 427
    .line 428
    invoke-virtual {v7, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 429
    .line 430
    .line 431
    :cond_9
    const-string v1, "file_access_legacy"

    .line 432
    .line 433
    iget-object v7, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 434
    .line 435
    invoke-virtual {v7, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 440
    .line 441
    if-lt v7, v6, :cond_b

    .line 442
    .line 443
    if-le v7, v5, :cond_a

    .line 444
    .line 445
    invoke-static {v4, v3}, Lcom/auris/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 446
    .line 447
    .line 448
    move-result-object v3

    .line 449
    check-cast v3, Lׅ/r8;

    .line 450
    .line 451
    if-eqz v3, :cond_b

    .line 452
    .line 453
    check-cast v3, Lcom/auris/audioplayer/Application;

    .line 454
    .line 455
    if-lt v7, v6, :cond_b

    .line 456
    .line 457
    if-le v7, v2, :cond_a

    .line 458
    .line 459
    invoke-static {v3}, Lׅ/wp0;->В(Landroid/content/Context;)Z

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    if-eqz v2, :cond_b

    .line 464
    .line 465
    :cond_a
    new-instance v0, Lׅ/vs1;

    .line 466
    .line 467
    const/4 v2, 0x2

    .line 468
    invoke-direct {v0, p0, v2}, Lׅ/vs1;-><init>(Lׅ/xs1;I)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 472
    .line 473
    .line 474
    goto :goto_2

    .line 475
    :cond_b
    if-lt v7, v6, :cond_c

    .line 476
    .line 477
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 478
    .line 479
    .line 480
    const v0, 0x7f0803b5

    .line 481
    .line 482
    .line 483
    invoke-virtual {v4, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 488
    .line 489
    .line 490
    goto :goto_2

    .line 491
    :cond_c
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 492
    .line 493
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 494
    .line 495
    .line 496
    :goto_2
    const-string v0, "reset_stats"

    .line 497
    .line 498
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 499
    .line 500
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    if-eqz v0, :cond_d

    .line 505
    .line 506
    new-instance v1, Lׅ/ss1;

    .line 507
    .line 508
    const/4 v2, 0x5

    .line 509
    invoke-direct {v1, p0, v2}, Lׅ/ss1;-><init>(Lׅ/xs1;I)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 513
    .line 514
    .line 515
    :cond_d
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 516
    .line 517
    const-string v1, "restore_defaults"

    .line 518
    .line 519
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 520
    .line 521
    .line 522
    move-result-object v0

    .line 523
    new-instance v1, Lׅ/ss1;

    .line 524
    .line 525
    const/4 v2, 0x6

    .line 526
    invoke-direct {v1, p0, v2}, Lׅ/ss1;-><init>(Lׅ/xs1;I)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 530
    .line 531
    .line 532
    return-void
.end method

.method public final С()V
    .locals 3

    .line 1
    invoke-super {p0}, Lׅ/js1;->С()V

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
    iget-boolean v0, p0, Lׅ/xs1;->l:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lׅ/xs1;->l:Z

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 18
    .line 19
    invoke-static {v1}, Lׅ/wp0;->B(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lׅ/xs1;->G()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const-string v1, "file_access_legacy"

    .line 30
    .line 31
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
