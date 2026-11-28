.class public final Lׅ/lo1;
.super Lׅ/yq1;
.source "_"


# instance fields
.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;III)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/lo1;->l:I

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/yq1;-><init>(Lcom/maxmpz/audioplayer/preference/SettingsActivity;Lׅ/xq1;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final J()V
    .locals 0

    .line 1
    return-void
.end method

.method private final L()V
    .locals 0

    .line 1
    return-void
.end method

.method private final R()V
    .locals 0

    .line 1
    return-void
.end method

.method private final S()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public M(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    const-string v1, "rg_source"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 15
    .line 16
    const-string v1, "rg_preamp_mb"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 28
    .line 29
    const-string v1, "rg_default_mb"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
.end method

.method public N()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lׅ/sv1;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getSuperResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, v1, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 18
    .line 19
    iget-object v2, v2, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Lׅ/l42;

    .line 22
    .line 23
    iget v3, v2, Lׅ/l42;->X:I

    .line 24
    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    iget v3, v2, Lׅ/l42;->К:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget v3, v0, Landroid/content/res/Configuration;->orientation:I

    .line 31
    .line 32
    :goto_0
    invoke-virtual {v2, v0}, Lׅ/l42;->A(Landroid/content/res/Configuration;)V

    .line 33
    .line 34
    .line 35
    iput v3, v2, Lׅ/l42;->К:I

    .line 36
    .line 37
    invoke-virtual {v1}, Lׅ/sv1;->O()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public Q(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Landroid/content/ComponentName;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v3, "com.maxmpz.audioplayer.USBMainActivity"

    .line 14
    .line 15
    invoke-direct {v2, v0, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    const/4 v0, 0x1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x2

    .line 28
    :goto_0
    invoke-virtual {v1, v2, p1, v0}, Landroid/content/pm/PackageManager;->setComponentEnabledSetting(Landroid/content/ComponentName;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    const-string v0, "SettingsHelperAudioTweaks"

    .line 34
    .line 35
    const-string v1, ""

    .line 36
    .line 37
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public T()V
    .locals 7

    .line 1
    sget-object v0, Lׅ/gx0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {}, Lׅ/fb0;->x()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 8
    .line 9
    const-string v2, "notify_colorize"

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v3, 0x1a

    .line 18
    .line 19
    iget-object v4, p0, Lׅ/yq1;->k:Lׅ/nq1;

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v6, 0x1

    .line 23
    if-lt v2, v3, :cond_1

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    if-ne v0, v6, :cond_0

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v2, 0x0

    .line 32
    :goto_0
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-object v2, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_1
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 47
    .line 48
    const-string v2, "notify_prefer_nav"

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_4

    .line 55
    .line 56
    if-ne v0, v6, :cond_3

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    const/4 v2, 0x0

    .line 61
    :goto_2
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 62
    .line 63
    .line 64
    :cond_4
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 65
    .line 66
    const-string v2, "notification_colors"

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    if-eq v0, v6, :cond_5

    .line 73
    .line 74
    const/4 v0, 0x1

    .line 75
    goto :goto_3

    .line 76
    :cond_5
    const/4 v0, 0x0

    .line 77
    :goto_3
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 84
    .line 85
    const-string v1, "notification_type_msg"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sget-object v2, Lׅ/p20;->H0:Lׅ/pt1;

    .line 92
    .line 93
    iget v3, v2, Lׅ/zf0;->А:I

    .line 94
    .line 95
    if-eqz v3, :cond_6

    .line 96
    .line 97
    if-nez v0, :cond_7

    .line 98
    .line 99
    new-instance v0, Lcom/maxmpz/audioplayer/preference/RawTextPreference;

    .line 100
    .line 101
    iget-object v3, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    invoke-direct {v0, v3, v4}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v5}, Landroid/preference/Preference;->setOrder(I)V

    .line 108
    .line 109
    .line 110
    const v3, 0x7f080650

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setSummary(I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setKey(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v6}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setZeroTopPad(Z)V

    .line 120
    .line 121
    .line 122
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 123
    .line 124
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->addPreference(Landroid/preference/Preference;)Z

    .line 125
    .line 126
    .line 127
    goto :goto_4

    .line 128
    :cond_6
    if-eqz v0, :cond_7

    .line 129
    .line 130
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 131
    .line 132
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 133
    .line 134
    .line 135
    :cond_7
    :goto_4
    const-string v0, "buttons"

    .line 136
    .line 137
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 138
    .line 139
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    if-eqz v0, :cond_b

    .line 144
    .line 145
    sget-boolean v1, Lׅ/e71;->В:Z

    .line 146
    .line 147
    if-nez v1, :cond_8

    .line 148
    .line 149
    iget-object v1, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 150
    .line 151
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_8
    iget v1, v2, Lׅ/zf0;->А:I

    .line 156
    .line 157
    if-eqz v1, :cond_9

    .line 158
    .line 159
    if-ne v1, v6, :cond_a

    .line 160
    .line 161
    :cond_9
    const/4 v5, 0x1

    .line 162
    :cond_a
    invoke-virtual {v0, v5}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 163
    .line 164
    .line 165
    :cond_b
    return-void
.end method

.method public U(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    new-instance v0, Lׅ/rr1;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, p0, v1}, Lׅ/rr1;-><init>(Lׅ/lo1;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public V(Lcom/maxmpz/audioplayer/preference/NumberListPreference;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/maxmpz/audioplayer/preference/NumberListPreference;->getValue()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0807fb

    .line 6
    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "audio"

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Landroid/media/AudioManager;

    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    invoke-virtual {v0, v3}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v3, 0x1

    .line 26
    add-int/2addr v0, v3

    .line 27
    const v4, 0x7f080a26

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v5, 0x2

    .line 39
    new-array v5, v5, [Ljava/lang/Object;

    .line 40
    .line 41
    const/4 v6, 0x0

    .line 42
    aput-object v4, v5, v6

    .line 43
    .line 44
    aput-object v0, v5, v3

    .line 45
    .line 46
    const v0, 0x7f08020b

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v0, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v2, v1, v0}, Lcom/maxmpz/utils/AUtils;->o(Landroid/content/Context;ILjava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p1, v0}, Lcom/maxmpz/audioplayer/preference/PseudoAlertDialogPreference;->setSummary(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    invoke-virtual {p1, v1}, Landroid/preference/Preference;->setSummary(I)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public d()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/lo1;->l:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/yq1;->d()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-super {p0}, Lׅ/yq1;->d()V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lׅ/zu1;->B:Lׅ/zu1;

    .line 14
    .line 15
    sget v1, Lׅ/d91;->ActivityTheme_Black:I

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {v1, v2}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Х(ILjava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lׅ/ps;->А(Ljava/lang/String;)Lׅ/c20;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lׅ/c20;->Н()V

    .line 27
    .line 28
    .line 29
    sget v1, Lׅ/d91;->ActivityTheme_White:I

    .line 30
    .line 31
    invoke-static {v1, v2}, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->Х(ILjava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lׅ/ps;->А(Ljava/lang/String;)Lׅ/c20;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lׅ/c20;->Н()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x12
        :pswitch_0
    .end packed-switch
.end method

.method public final w()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/lo1;->l:I

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/yq1;->g:Lׅ/nq1;

    .line 6
    .line 7
    const-string v3, "get_support"

    .line 8
    .line 9
    iget-object v4, v0, Lׅ/yq1;->h:Lׅ/nq1;

    .line 10
    .line 11
    iget-object v8, v0, Lׅ/yq1;->i:Lׅ/nq1;

    .line 12
    .line 13
    const/4 v9, 0x5

    .line 14
    const/4 v10, 0x6

    .line 15
    iget-object v11, v0, Lׅ/yq1;->j:Lׅ/nq1;

    .line 16
    .line 17
    const/4 v12, 0x3

    .line 18
    const/4 v13, 0x4

    .line 19
    iget-object v14, v0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 20
    .line 21
    const/4 v15, 0x2

    .line 22
    const-string v5, "restore_defaults"

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x1

    .line 26
    packed-switch v1, :pswitch_data_0

    .line 27
    .line 28
    .line 29
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 30
    .line 31
    const-string v2, "cc_button"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v2, Lׅ/ei;

    .line 38
    .line 39
    const/16 v3, 0xa

    .line 40
    .line 41
    invoke-direct {v2, v3, v0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 48
    .line 49
    const-string v2, "hint_5stars"

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    sget-object v2, Lׅ/q20;->с:Lׅ/pt1;

    .line 56
    .line 57
    iget v2, v2, Lׅ/zf0;->А:I

    .line 58
    .line 59
    if-eq v2, v15, :cond_0

    .line 60
    .line 61
    if-eq v2, v12, :cond_0

    .line 62
    .line 63
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 64
    .line 65
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 66
    .line 67
    .line 68
    :cond_0
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 69
    .line 70
    const-string v3, "rating_type"

    .line 71
    .line 72
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    new-instance v3, Lׅ/qp1;

    .line 77
    .line 78
    invoke-direct {v3, v0, v10, v1}, Lׅ/qp1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 82
    .line 83
    .line 84
    sget-object v1, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 85
    .line 86
    invoke-static {v1, v15}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-lt v2, v7, :cond_1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    invoke-virtual {v1, v13}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-ne v1, v13, :cond_2

    .line 98
    .line 99
    :goto_0
    const/4 v6, 0x1

    .line 100
    :cond_2
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 101
    .line 102
    const-string v2, "show_counter"

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-eqz v1, :cond_4

    .line 109
    .line 110
    if-eqz v6, :cond_3

    .line 111
    .line 112
    invoke-virtual {v0, v2}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_3
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 117
    .line 118
    .line 119
    const-string v1, "_counter_hint"

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Lׅ/yq1;->i(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_4
    :goto_1
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 125
    .line 126
    const-string v2, "anim_long_labels"

    .line 127
    .line 128
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 133
    .line 134
    .line 135
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 136
    .line 137
    const-string v2, "anim_long_labels_in_lists"

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 144
    .line 145
    .line 146
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 147
    .line 148
    const-string v2, "hide_menu"

    .line 149
    .line 150
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 155
    .line 156
    .line 157
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 158
    .line 159
    const-string v2, "main_lyrics_button"

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 166
    .line 167
    .line 168
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 169
    .line 170
    const-string v2, "long_skip_rewind"

    .line 171
    .line 172
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 177
    .line 178
    .line 179
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 180
    .line 181
    const-string v2, "sub_aa_buttons_no_gap"

    .line 182
    .line 183
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 188
    .line 189
    .line 190
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 191
    .line 192
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    new-instance v2, Lׅ/si1;

    .line 197
    .line 198
    const/16 v3, 0x18

    .line 199
    .line 200
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :pswitch_0
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 208
    .line 209
    const-string v2, "notification_type"

    .line 210
    .line 211
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    new-instance v2, Lׅ/os1;

    .line 216
    .line 217
    invoke-direct {v2, v0, v6}, Lׅ/os1;-><init>(Lׅ/lo1;I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0}, Lׅ/lo1;->T()V

    .line 224
    .line 225
    .line 226
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 227
    .line 228
    const-string v2, "status_lib"

    .line 229
    .line 230
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    iget-object v2, v0, Lׅ/yq1;->k:Lׅ/nq1;

    .line 235
    .line 236
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 237
    .line 238
    .line 239
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 240
    .line 241
    const-string v3, "notify_prio"

    .line 242
    .line 243
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    if-eqz v1, :cond_6

    .line 248
    .line 249
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 250
    .line 251
    const/16 v4, 0x1a

    .line 252
    .line 253
    if-lt v3, v4, :cond_5

    .line 254
    .line 255
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 256
    .line 257
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 258
    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_5
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 262
    .line 263
    .line 264
    :cond_6
    :goto_2
    const-string v1, "notify_resume"

    .line 265
    .line 266
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 267
    .line 268
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    if-eqz v1, :cond_8

    .line 273
    .line 274
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 275
    .line 276
    const/16 v4, 0x1e

    .line 277
    .line 278
    if-ge v3, v4, :cond_7

    .line 279
    .line 280
    const-string v3, "notification_keeping"

    .line 281
    .line 282
    iget-object v4, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 283
    .line 284
    invoke-virtual {v4, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    check-cast v3, Landroid/preference/PreferenceCategory;

    .line 289
    .line 290
    if-eqz v3, :cond_8

    .line 291
    .line 292
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 293
    .line 294
    .line 295
    const-string v1, "_notify_resume_hint"

    .line 296
    .line 297
    iget-object v4, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 298
    .line 299
    invoke-virtual {v4, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    if-eqz v1, :cond_8

    .line 304
    .line 305
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 306
    .line 307
    .line 308
    goto :goto_3

    .line 309
    :cond_7
    new-instance v3, Lׅ/os1;

    .line 310
    .line 311
    invoke-direct {v3, v0, v7}, Lׅ/os1;-><init>(Lׅ/lo1;I)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 315
    .line 316
    .line 317
    :cond_8
    :goto_3
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 318
    .line 319
    const-string v3, "notify_prefer_nav"

    .line 320
    .line 321
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    if-eqz v1, :cond_a

    .line 326
    .line 327
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 328
    .line 329
    const/16 v4, 0x21

    .line 330
    .line 331
    if-lt v3, v4, :cond_9

    .line 332
    .line 333
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 334
    .line 335
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 336
    .line 337
    .line 338
    goto :goto_4

    .line 339
    :cond_9
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 340
    .line 341
    .line 342
    :cond_a
    :goto_4
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 343
    .line 344
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    new-instance v2, Lׅ/si1;

    .line 349
    .line 350
    const/16 v3, 0x17

    .line 351
    .line 352
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 356
    .line 357
    .line 358
    :pswitch_1
    return-void

    .line 359
    :pswitch_2
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 360
    .line 361
    const-string v2, "lang"

    .line 362
    .line 363
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    sget-object v2, Lׅ/q20;->P:Lׅ/st1;

    .line 368
    .line 369
    iget-object v2, v2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 370
    .line 371
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 372
    .line 373
    .line 374
    move-result v3

    .line 375
    if-nez v3, :cond_c

    .line 376
    .line 377
    const-string v3, "en_US"

    .line 378
    .line 379
    invoke-virtual {v3, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    if-nez v2, :cond_c

    .line 384
    .line 385
    invoke-virtual {v14}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 386
    .line 387
    .line 388
    move-result-object v2

    .line 389
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    invoke-virtual {v2}, Landroid/content/res/Configuration;->getLayoutDirection()I

    .line 394
    .line 395
    .line 396
    move-result v2

    .line 397
    const v3, 0x7f080603

    .line 398
    .line 399
    .line 400
    const v4, 0x7f080604

    .line 401
    .line 402
    .line 403
    if-ne v2, v7, :cond_b

    .line 404
    .line 405
    new-instance v2, Ljava/lang/StringBuilder;

    .line 406
    .line 407
    const-string v10, "("

    .line 408
    .line 409
    invoke-direct {v2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v14, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v4

    .line 416
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    const-string v4, ") "

    .line 420
    .line 421
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 422
    .line 423
    .line 424
    invoke-virtual {v14, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v2

    .line 435
    goto :goto_5

    .line 436
    :cond_b
    new-instance v2, Ljava/lang/StringBuilder;

    .line 437
    .line 438
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v14, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    const-string v3, " ("

    .line 449
    .line 450
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 451
    .line 452
    .line 453
    invoke-virtual {v14, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 458
    .line 459
    .line 460
    const-string v3, ")"

    .line 461
    .line 462
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    :goto_5
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 470
    .line 471
    .line 472
    :cond_c
    new-instance v2, Lׅ/is1;

    .line 473
    .line 474
    invoke-direct {v2, v0, v6}, Lׅ/is1;-><init>(Lׅ/lo1;I)V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 478
    .line 479
    .line 480
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 481
    .line 482
    const-string v2, "orientation"

    .line 483
    .line 484
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 489
    .line 490
    .line 491
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 492
    .line 493
    const-string v2, "start_at_lib"

    .line 494
    .line 495
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    if-eqz v1, :cond_d

    .line 500
    .line 501
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 502
    .line 503
    .line 504
    :cond_d
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 505
    .line 506
    const-string v2, "hide_status_bar"

    .line 507
    .line 508
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 509
    .line 510
    .line 511
    move-result-object v1

    .line 512
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 513
    .line 514
    .line 515
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 516
    .line 517
    const-string v2, "keep_screen_on"

    .line 518
    .line 519
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 520
    .line 521
    .line 522
    move-result-object v1

    .line 523
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 524
    .line 525
    .line 526
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 527
    .line 528
    const-string v2, "settings_theme"

    .line 529
    .line 530
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 531
    .line 532
    .line 533
    move-result-object v1

    .line 534
    new-instance v2, Lׅ/is1;

    .line 535
    .line 536
    invoke-direct {v2, v0, v7}, Lׅ/is1;-><init>(Lׅ/lo1;I)V

    .line 537
    .line 538
    .line 539
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 540
    .line 541
    .line 542
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 543
    .line 544
    const-string v2, "anim_speed"

    .line 545
    .line 546
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 547
    .line 548
    .line 549
    move-result-object v1

    .line 550
    if-eqz v1, :cond_e

    .line 551
    .line 552
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 553
    .line 554
    .line 555
    :cond_e
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 556
    .line 557
    const-string v2, "ui_scale"

    .line 558
    .line 559
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 560
    .line 561
    .line 562
    move-result-object v1

    .line 563
    instance-of v2, v1, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;

    .line 564
    .line 565
    if-eqz v2, :cond_11

    .line 566
    .line 567
    check-cast v1, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;

    .line 568
    .line 569
    invoke-static {v14}, Lׅ/v02;->В(Landroid/content/Context;)Lׅ/v02;

    .line 570
    .line 571
    .line 572
    move-result-object v2

    .line 573
    check-cast v2, Lׅ/sv1;

    .line 574
    .line 575
    iget-object v2, v2, Lׅ/sv1;->Р:Lׅ/sx1;

    .line 576
    .line 577
    iget-object v2, v2, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 578
    .line 579
    check-cast v2, Lׅ/l42;

    .line 580
    .line 581
    invoke-virtual {v2}, Lׅ/l42;->B()Z

    .line 582
    .line 583
    .line 584
    move-result v3

    .line 585
    if-eqz v3, :cond_f

    .line 586
    .line 587
    iget v2, v2, Lׅ/l42;->Х:I

    .line 588
    .line 589
    goto :goto_6

    .line 590
    :cond_f
    const/16 v2, 0x64

    .line 591
    .line 592
    :goto_6
    invoke-static {}, Lׅ/my1;->X()I

    .line 593
    .line 594
    .line 595
    move-result v3

    .line 596
    if-eq v2, v3, :cond_10

    .line 597
    .line 598
    const v3, 0x7f080a4e

    .line 599
    .line 600
    .line 601
    invoke-virtual {v1, v3}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setSummary2(I)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/preference/SeekbarPreference;->setSummary2Value(I)V

    .line 605
    .line 606
    .line 607
    :cond_10
    new-instance v2, Lׅ/qp1;

    .line 608
    .line 609
    invoke-direct {v2, v0, v9, v1}, Lׅ/qp1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 610
    .line 611
    .line 612
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 613
    .line 614
    .line 615
    :cond_11
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 616
    .line 617
    const-string v2, "follow_night_mode"

    .line 618
    .line 619
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 620
    .line 621
    .line 622
    move-result-object v1

    .line 623
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 624
    .line 625
    const/16 v3, 0x1c

    .line 626
    .line 627
    if-ge v2, v3, :cond_12

    .line 628
    .line 629
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 630
    .line 631
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 632
    .line 633
    .line 634
    goto :goto_7

    .line 635
    :cond_12
    new-instance v2, Lׅ/is1;

    .line 636
    .line 637
    invoke-direct {v2, v0, v15}, Lׅ/is1;-><init>(Lׅ/lo1;I)V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 641
    .line 642
    .line 643
    :goto_7
    const-string v1, "settings_font"

    .line 644
    .line 645
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 646
    .line 647
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    new-instance v2, Lׅ/is1;

    .line 652
    .line 653
    invoke-direct {v2, v0, v12}, Lׅ/is1;-><init>(Lׅ/lo1;I)V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 657
    .line 658
    .line 659
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 660
    .line 661
    const-string v2, "stretch_overshoot"

    .line 662
    .line 663
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 664
    .line 665
    .line 666
    move-result-object v1

    .line 667
    if-eqz v1, :cond_13

    .line 668
    .line 669
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 670
    .line 671
    .line 672
    :cond_13
    const-string v1, "num_settings_tags"

    .line 673
    .line 674
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 675
    .line 676
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 677
    .line 678
    .line 679
    move-result-object v1

    .line 680
    new-instance v2, Lׅ/is1;

    .line 681
    .line 682
    invoke-direct {v2, v0, v13}, Lׅ/is1;-><init>(Lׅ/lo1;I)V

    .line 683
    .line 684
    .line 685
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 686
    .line 687
    .line 688
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 689
    .line 690
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 691
    .line 692
    .line 693
    move-result-object v1

    .line 694
    new-instance v2, Lׅ/si1;

    .line 695
    .line 696
    const/16 v3, 0x15

    .line 697
    .line 698
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 699
    .line 700
    .line 701
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 702
    .line 703
    .line 704
    return-void

    .line 705
    :pswitch_3
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 706
    .line 707
    const-string v2, "visit_crowdin"

    .line 708
    .line 709
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 710
    .line 711
    .line 712
    move-result-object v1

    .line 713
    if-eqz v1, :cond_14

    .line 714
    .line 715
    new-instance v2, Lׅ/si1;

    .line 716
    .line 717
    const/16 v3, 0x14

    .line 718
    .line 719
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 720
    .line 721
    .line 722
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 723
    .line 724
    .line 725
    :cond_14
    return-void

    .line 726
    :pswitch_4
    const v1, 0x7f080633

    .line 727
    .line 728
    .line 729
    invoke-virtual {v0, v1}, Lׅ/yq1;->u(I)V

    .line 730
    .line 731
    .line 732
    const-string v1, "clear_aa_cache"

    .line 733
    .line 734
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 735
    .line 736
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 737
    .line 738
    .line 739
    move-result-object v1

    .line 740
    new-instance v2, Lׅ/si1;

    .line 741
    .line 742
    const/16 v3, 0x19

    .line 743
    .line 744
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 745
    .line 746
    .line 747
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 748
    .line 749
    .line 750
    const-string v1, "erase_and_rescan"

    .line 751
    .line 752
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 753
    .line 754
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 755
    .line 756
    .line 757
    move-result-object v1

    .line 758
    new-instance v2, Lׅ/ws1;

    .line 759
    .line 760
    invoke-direct {v2, v0, v14, v6}, Lׅ/ws1;-><init>(Lׅ/yq1;Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 764
    .line 765
    .line 766
    const-string v1, "vis_full_rescan"

    .line 767
    .line 768
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 769
    .line 770
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 771
    .line 772
    .line 773
    move-result-object v1

    .line 774
    new-instance v2, Lׅ/ws1;

    .line 775
    .line 776
    invoke-direct {v2, v0, v14, v7}, Lׅ/ws1;-><init>(Lׅ/yq1;Lcom/maxmpz/audioplayer/preference/SettingsActivity;I)V

    .line 777
    .line 778
    .line 779
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 780
    .line 781
    .line 782
    return-void

    .line 783
    :pswitch_5
    new-instance v1, Lׅ/ei;

    .line 784
    .line 785
    const/16 v2, 0x8

    .line 786
    .line 787
    invoke-direct {v1, v2, v0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 788
    .line 789
    .line 790
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 791
    .line 792
    const-string v3, "rg_type"

    .line 793
    .line 794
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 795
    .line 796
    .line 797
    move-result-object v2

    .line 798
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 799
    .line 800
    .line 801
    sget-object v2, Lׅ/p20;->t:Lׅ/pt1;

    .line 802
    .line 803
    iget v2, v2, Lׅ/zf0;->А:I

    .line 804
    .line 805
    if-eqz v2, :cond_15

    .line 806
    .line 807
    const/4 v2, 0x1

    .line 808
    goto :goto_8

    .line 809
    :cond_15
    const/4 v2, 0x0

    .line 810
    :goto_8
    invoke-virtual {v0, v2}, Lׅ/lo1;->M(Z)V

    .line 811
    .line 812
    .line 813
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 814
    .line 815
    const-string v3, "rg_source"

    .line 816
    .line 817
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 818
    .line 819
    .line 820
    move-result-object v2

    .line 821
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 822
    .line 823
    .line 824
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 825
    .line 826
    const-string v2, "rg_preamp_mb"

    .line 827
    .line 828
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 829
    .line 830
    .line 831
    move-result-object v1

    .line 832
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;

    .line 833
    .line 834
    new-instance v2, Lׅ/ds1;

    .line 835
    .line 836
    invoke-direct {v2, v0, v6}, Lׅ/ds1;-><init>(Lׅ/lo1;I)V

    .line 837
    .line 838
    .line 839
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/kj1;)V

    .line 840
    .line 841
    .line 842
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 843
    .line 844
    const-string v2, "rg_default_mb"

    .line 845
    .line 846
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 847
    .line 848
    .line 849
    move-result-object v1

    .line 850
    check-cast v1, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;

    .line 851
    .line 852
    new-instance v2, Lׅ/ds1;

    .line 853
    .line 854
    invoke-direct {v2, v0, v7}, Lׅ/ds1;-><init>(Lׅ/lo1;I)V

    .line 855
    .line 856
    .line 857
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/kj1;)V

    .line 858
    .line 859
    .line 860
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 861
    .line 862
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 863
    .line 864
    .line 865
    move-result-object v1

    .line 866
    new-instance v2, Lׅ/si1;

    .line 867
    .line 868
    const/16 v3, 0x13

    .line 869
    .line 870
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 871
    .line 872
    .line 873
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 874
    .line 875
    .line 876
    return-void

    .line 877
    :pswitch_6
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 878
    .line 879
    const-string v2, "resampler_type"

    .line 880
    .line 881
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 882
    .line 883
    .line 884
    move-result-object v1

    .line 885
    iget-object v2, v0, Lׅ/yq1;->f:Lׅ/nq1;

    .line 886
    .line 887
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 888
    .line 889
    .line 890
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 891
    .line 892
    const-string v3, "resampler_cutoff"

    .line 893
    .line 894
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 895
    .line 896
    .line 897
    move-result-object v1

    .line 898
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 899
    .line 900
    .line 901
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 902
    .line 903
    const-string v3, "dither"

    .line 904
    .line 905
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 906
    .line 907
    .line 908
    move-result-object v1

    .line 909
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 910
    .line 911
    .line 912
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 913
    .line 914
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 915
    .line 916
    .line 917
    move-result-object v1

    .line 918
    new-instance v2, Lׅ/si1;

    .line 919
    .line 920
    const/16 v3, 0x12

    .line 921
    .line 922
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 923
    .line 924
    .line 925
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 926
    .line 927
    .line 928
    return-void

    .line 929
    :pswitch_7
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 930
    .line 931
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 932
    .line 933
    .line 934
    move-result-object v1

    .line 935
    new-instance v2, Lׅ/si1;

    .line 936
    .line 937
    const/16 v3, 0xf

    .line 938
    .line 939
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 940
    .line 941
    .line 942
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 943
    .line 944
    .line 945
    return-void

    .line 946
    :pswitch_8
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 947
    .line 948
    const-string v2, "list_opts"

    .line 949
    .line 950
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 951
    .line 952
    .line 953
    move-result-object v1

    .line 954
    new-instance v2, Lׅ/ur1;

    .line 955
    .line 956
    invoke-direct {v2, v0, v6}, Lׅ/ur1;-><init>(Lׅ/lo1;I)V

    .line 957
    .line 958
    .line 959
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 960
    .line 961
    .line 962
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 963
    .line 964
    const-string v2, "msg"

    .line 965
    .line 966
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 967
    .line 968
    .line 969
    move-result-object v1

    .line 970
    const v2, 0x1010036

    .line 971
    .line 972
    .line 973
    filled-new-array {v2}, [I

    .line 974
    .line 975
    .line 976
    move-result-object v2

    .line 977
    invoke-virtual {v14, v2}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 978
    .line 979
    .line 980
    move-result-object v2

    .line 981
    const/high16 v3, -0x1000000

    .line 982
    .line 983
    invoke-virtual {v2, v6, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 984
    .line 985
    .line 986
    move-result v3

    .line 987
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 988
    .line 989
    .line 990
    const v2, 0x7f0806ec

    .line 991
    .line 992
    .line 993
    invoke-virtual {v14, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v2

    .line 997
    if-eqz v2, :cond_16

    .line 998
    .line 999
    goto :goto_9

    .line 1000
    :cond_16
    const-string v2, ""

    .line 1001
    .line 1002
    :goto_9
    new-instance v4, Lׅ/hc1;

    .line 1003
    .line 1004
    invoke-direct {v4, v14, v3}, Lׅ/hc1;-><init>(Landroid/content/Context;I)V

    .line 1005
    .line 1006
    .line 1007
    const/4 v3, 0x0

    .line 1008
    invoke-static {v14, v2, v6, v4, v3}, Lׅ/s21;->О(Landroid/content/Context;Ljava/lang/String;ILׅ/hc1;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v2

    .line 1012
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 1013
    .line 1014
    .line 1015
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1016
    .line 1017
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v1

    .line 1021
    new-instance v2, Lׅ/ur1;

    .line 1022
    .line 1023
    invoke-direct {v2, v0, v7}, Lׅ/ur1;-><init>(Lׅ/lo1;I)V

    .line 1024
    .line 1025
    .line 1026
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1027
    .line 1028
    .line 1029
    return-void

    .line 1030
    :pswitch_9
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1031
    .line 1032
    const-string v2, "process_cues"

    .line 1033
    .line 1034
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v1

    .line 1038
    new-instance v2, Lׅ/rr1;

    .line 1039
    .line 1040
    invoke-direct {v2, v0, v6}, Lׅ/rr1;-><init>(Lׅ/lo1;I)V

    .line 1041
    .line 1042
    .line 1043
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1044
    .line 1045
    .line 1046
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1047
    .line 1048
    const-string v2, "tag_encoding"

    .line 1049
    .line 1050
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v1

    .line 1054
    new-instance v2, Lׅ/rr1;

    .line 1055
    .line 1056
    invoke-direct {v2, v0, v15}, Lׅ/rr1;-><init>(Lׅ/lo1;I)V

    .line 1057
    .line 1058
    .line 1059
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1060
    .line 1061
    .line 1062
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1063
    .line 1064
    const-string v2, "m3u_utf8"

    .line 1065
    .line 1066
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v1

    .line 1070
    new-instance v2, Lׅ/rr1;

    .line 1071
    .line 1072
    invoke-direct {v2, v0, v7}, Lׅ/rr1;-><init>(Lׅ/lo1;I)V

    .line 1073
    .line 1074
    .line 1075
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1076
    .line 1077
    .line 1078
    const-string v1, "artists_split_chars"

    .line 1079
    .line 1080
    invoke-virtual {v0, v1}, Lׅ/lo1;->U(Ljava/lang/String;)V

    .line 1081
    .line 1082
    .line 1083
    const-string v1, "artists_split_ignore"

    .line 1084
    .line 1085
    invoke-virtual {v0, v1}, Lׅ/lo1;->U(Ljava/lang/String;)V

    .line 1086
    .line 1087
    .line 1088
    const-string v1, "composers_split_chars"

    .line 1089
    .line 1090
    invoke-virtual {v0, v1}, Lׅ/lo1;->U(Ljava/lang/String;)V

    .line 1091
    .line 1092
    .line 1093
    const-string v1, "genres_split_chars"

    .line 1094
    .line 1095
    invoke-virtual {v0, v1}, Lׅ/lo1;->U(Ljava/lang/String;)V

    .line 1096
    .line 1097
    .line 1098
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1099
    .line 1100
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v1

    .line 1104
    new-instance v2, Lׅ/si1;

    .line 1105
    .line 1106
    const/16 v3, 0xe

    .line 1107
    .line 1108
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 1109
    .line 1110
    .line 1111
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1112
    .line 1113
    .line 1114
    return-void

    .line 1115
    :pswitch_a
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1116
    .line 1117
    const-string v2, "queue_no_shuffle"

    .line 1118
    .line 1119
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1120
    .line 1121
    .line 1122
    move-result-object v1

    .line 1123
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1124
    .line 1125
    .line 1126
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1127
    .line 1128
    const-string v2, "queue_clear_on_add"

    .line 1129
    .line 1130
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v1

    .line 1134
    new-instance v2, Lׅ/ei;

    .line 1135
    .line 1136
    invoke-direct {v2, v10, v0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 1137
    .line 1138
    .line 1139
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1140
    .line 1141
    .line 1142
    check-cast v1, Landroid/preference/TwoStatePreference;

    .line 1143
    .line 1144
    invoke-virtual {v1}, Landroid/preference/TwoStatePreference;->isChecked()Z

    .line 1145
    .line 1146
    .line 1147
    move-result v1

    .line 1148
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1149
    .line 1150
    const-string v3, "queue_never_clear_on_add"

    .line 1151
    .line 1152
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v2

    .line 1156
    if-eqz v2, :cond_17

    .line 1157
    .line 1158
    xor-int/2addr v1, v7

    .line 1159
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 1160
    .line 1161
    .line 1162
    :cond_17
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1163
    .line 1164
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v1

    .line 1168
    new-instance v2, Lׅ/si1;

    .line 1169
    .line 1170
    const/16 v3, 0xd

    .line 1171
    .line 1172
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 1173
    .line 1174
    .line 1175
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1176
    .line 1177
    .line 1178
    return-void

    .line 1179
    :pswitch_b
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1180
    .line 1181
    const-string v2, "library_list_opts"

    .line 1182
    .line 1183
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1184
    .line 1185
    .line 1186
    move-result-object v1

    .line 1187
    new-instance v2, Lׅ/mr1;

    .line 1188
    .line 1189
    invoke-direct {v2, v0, v6}, Lׅ/mr1;-><init>(Lׅ/lo1;I)V

    .line 1190
    .line 1191
    .line 1192
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1193
    .line 1194
    .line 1195
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1196
    .line 1197
    const-string v2, "static_navbar"

    .line 1198
    .line 1199
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v1

    .line 1203
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1204
    .line 1205
    .line 1206
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1207
    .line 1208
    const-string v2, "navbar_seekbar"

    .line 1209
    .line 1210
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v1

    .line 1214
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1215
    .line 1216
    .line 1217
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1218
    .line 1219
    const-string v2, "headers_meta"

    .line 1220
    .line 1221
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v1

    .line 1225
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1226
    .line 1227
    .line 1228
    const-string v1, "list_header_buttons"

    .line 1229
    .line 1230
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1231
    .line 1232
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v1

    .line 1236
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1237
    .line 1238
    .line 1239
    const-string v1, "list_bottom_toolbar"

    .line 1240
    .line 1241
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1242
    .line 1243
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v1

    .line 1247
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1248
    .line 1249
    .line 1250
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1251
    .line 1252
    const-string v2, "az_scroll"

    .line 1253
    .line 1254
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v1

    .line 1258
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1259
    .line 1260
    .line 1261
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1262
    .line 1263
    const-string v2, "localized_az"

    .line 1264
    .line 1265
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1266
    .line 1267
    .line 1268
    move-result-object v1

    .line 1269
    invoke-virtual {v14}, Lcom/maxmpz/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 1270
    .line 1271
    .line 1272
    move-result-object v2

    .line 1273
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 1274
    .line 1275
    .line 1276
    move-result-object v2

    .line 1277
    iget-object v2, v2, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 1278
    .line 1279
    if-eqz v2, :cond_18

    .line 1280
    .line 1281
    const-string v3, "ru"

    .line 1282
    .line 1283
    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v2

    .line 1287
    invoke-virtual {v3, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1288
    .line 1289
    .line 1290
    move-result v2

    .line 1291
    if-eqz v2, :cond_18

    .line 1292
    .line 1293
    invoke-virtual {v1, v11}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1294
    .line 1295
    .line 1296
    goto :goto_a

    .line 1297
    :cond_18
    const-string v2, "pref_look_and_feel"

    .line 1298
    .line 1299
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1300
    .line 1301
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1302
    .line 1303
    .line 1304
    move-result-object v2

    .line 1305
    instance-of v3, v2, Landroid/preference/PreferenceGroup;

    .line 1306
    .line 1307
    if-eqz v3, :cond_19

    .line 1308
    .line 1309
    check-cast v2, Landroid/preference/PreferenceGroup;

    .line 1310
    .line 1311
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 1312
    .line 1313
    .line 1314
    :cond_19
    :goto_a
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1315
    .line 1316
    const-string v2, "no_sort_field"

    .line 1317
    .line 1318
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v1

    .line 1322
    new-instance v2, Lׅ/nr1;

    .line 1323
    .line 1324
    invoke-direct {v2, v0, v6}, Lׅ/nr1;-><init>(Lׅ/lo1;I)V

    .line 1325
    .line 1326
    .line 1327
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1328
    .line 1329
    .line 1330
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1331
    .line 1332
    const-string v2, "hier_files_zoom"

    .line 1333
    .line 1334
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v1

    .line 1338
    new-instance v2, Lׅ/nr1;

    .line 1339
    .line 1340
    invoke-direct {v2, v0, v7}, Lׅ/nr1;-><init>(Lׅ/lo1;I)V

    .line 1341
    .line 1342
    .line 1343
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1344
    .line 1345
    .line 1346
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1347
    .line 1348
    const-string v2, "show_cue_source"

    .line 1349
    .line 1350
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1351
    .line 1352
    .line 1353
    move-result-object v1

    .line 1354
    new-instance v2, Lׅ/nr1;

    .line 1355
    .line 1356
    invoke-direct {v2, v0, v15}, Lׅ/nr1;-><init>(Lׅ/lo1;I)V

    .line 1357
    .line 1358
    .line 1359
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1360
    .line 1361
    .line 1362
    const-string v1, "join_albums"

    .line 1363
    .line 1364
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1365
    .line 1366
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v1

    .line 1370
    new-instance v2, Lׅ/nr1;

    .line 1371
    .line 1372
    invoke-direct {v2, v0, v12}, Lׅ/nr1;-><init>(Lׅ/lo1;I)V

    .line 1373
    .line 1374
    .line 1375
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1376
    .line 1377
    .line 1378
    new-instance v1, Lׅ/nr1;

    .line 1379
    .line 1380
    invoke-direct {v1, v0, v13}, Lׅ/nr1;-><init>(Lׅ/lo1;I)V

    .line 1381
    .line 1382
    .line 1383
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1384
    .line 1385
    const-string v3, "hide_unknown_album"

    .line 1386
    .line 1387
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1388
    .line 1389
    .line 1390
    move-result-object v2

    .line 1391
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1392
    .line 1393
    .line 1394
    const-string v2, "hide_unknown_artist"

    .line 1395
    .line 1396
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1397
    .line 1398
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1399
    .line 1400
    .line 1401
    move-result-object v2

    .line 1402
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1403
    .line 1404
    .line 1405
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1406
    .line 1407
    const-string v3, "use_albumartist"

    .line 1408
    .line 1409
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v2

    .line 1413
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1414
    .line 1415
    .line 1416
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1417
    .line 1418
    const-string v3, "use_albumartist_albums"

    .line 1419
    .line 1420
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1421
    .line 1422
    .line 1423
    move-result-object v2

    .line 1424
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1425
    .line 1426
    .line 1427
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1428
    .line 1429
    const-string v3, "use_albumartist_albumartists"

    .line 1430
    .line 1431
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v2

    .line 1435
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1436
    .line 1437
    .line 1438
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1439
    .line 1440
    const-string v2, "title_filename"

    .line 1441
    .line 1442
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1443
    .line 1444
    .line 1445
    move-result-object v1

    .line 1446
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1447
    .line 1448
    .line 1449
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1450
    .line 1451
    const-string v2, "root_hier_immediate"

    .line 1452
    .line 1453
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1454
    .line 1455
    .line 1456
    move-result-object v1

    .line 1457
    new-instance v2, Lׅ/nr1;

    .line 1458
    .line 1459
    invoke-direct {v2, v0, v9}, Lׅ/nr1;-><init>(Lׅ/lo1;I)V

    .line 1460
    .line 1461
    .line 1462
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1463
    .line 1464
    .line 1465
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1466
    .line 1467
    const-string v2, "track_num_type"

    .line 1468
    .line 1469
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1470
    .line 1471
    .line 1472
    move-result-object v1

    .line 1473
    invoke-virtual {v1, v8}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1474
    .line 1475
    .line 1476
    const-string v1, "show_unsplit_cats"

    .line 1477
    .line 1478
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1479
    .line 1480
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v1

    .line 1484
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1485
    .line 1486
    .line 1487
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1488
    .line 1489
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1490
    .line 1491
    .line 1492
    move-result-object v1

    .line 1493
    new-instance v2, Lׅ/mr1;

    .line 1494
    .line 1495
    invoke-direct {v2, v0, v7}, Lׅ/mr1;-><init>(Lׅ/lo1;I)V

    .line 1496
    .line 1497
    .line 1498
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1499
    .line 1500
    .line 1501
    return-void

    .line 1502
    :pswitch_c
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1503
    .line 1504
    const-string v2, "fade_seek_ms"

    .line 1505
    .line 1506
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1507
    .line 1508
    .line 1509
    move-result-object v1

    .line 1510
    iget-object v2, v0, Lׅ/yq1;->d:Lׅ/vq1;

    .line 1511
    .line 1512
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1513
    .line 1514
    .line 1515
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1516
    .line 1517
    const-string v3, "fade_short_ms"

    .line 1518
    .line 1519
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1520
    .line 1521
    .line 1522
    move-result-object v1

    .line 1523
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1524
    .line 1525
    .line 1526
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1527
    .line 1528
    const-string v3, "crossfade_length_ms"

    .line 1529
    .line 1530
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1531
    .line 1532
    .line 1533
    move-result-object v1

    .line 1534
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1535
    .line 1536
    .line 1537
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1538
    .line 1539
    const-string v3, "gapless_preload_ms"

    .line 1540
    .line 1541
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1542
    .line 1543
    .line 1544
    move-result-object v1

    .line 1545
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1546
    .line 1547
    .line 1548
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1549
    .line 1550
    const-string v3, "crossfade_auto_advance"

    .line 1551
    .line 1552
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1553
    .line 1554
    .line 1555
    move-result-object v1

    .line 1556
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1557
    .line 1558
    .line 1559
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1560
    .line 1561
    const-string v3, "fade_manual_advance"

    .line 1562
    .line 1563
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1564
    .line 1565
    .line 1566
    move-result-object v1

    .line 1567
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1568
    .line 1569
    .line 1570
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1571
    .line 1572
    const-string v3, "fade_play_pause"

    .line 1573
    .line 1574
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v1

    .line 1578
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1579
    .line 1580
    .line 1581
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1582
    .line 1583
    const-string v3, "fade_seek"

    .line 1584
    .line 1585
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1586
    .line 1587
    .line 1588
    move-result-object v1

    .line 1589
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1590
    .line 1591
    .line 1592
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1593
    .line 1594
    const-string v3, "track_end_silence_ms"

    .line 1595
    .line 1596
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1597
    .line 1598
    .line 1599
    move-result-object v1

    .line 1600
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1601
    .line 1602
    .line 1603
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1604
    .line 1605
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v1

    .line 1609
    new-instance v2, Lׅ/si1;

    .line 1610
    .line 1611
    const/16 v3, 0x9

    .line 1612
    .line 1613
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 1614
    .line 1615
    .line 1616
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1617
    .line 1618
    .line 1619
    return-void

    .line 1620
    :pswitch_d
    const v1, 0x7f080561

    .line 1621
    .line 1622
    .line 1623
    invoke-virtual {v14, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1624
    .line 1625
    .line 1626
    move-result-object v1

    .line 1627
    invoke-virtual {v14, v1}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 1628
    .line 1629
    .line 1630
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1631
    .line 1632
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1633
    .line 1634
    .line 1635
    move-result-object v1

    .line 1636
    if-eqz v1, :cond_1a

    .line 1637
    .line 1638
    new-instance v2, Lׅ/si1;

    .line 1639
    .line 1640
    const/16 v3, 0x8

    .line 1641
    .line 1642
    invoke-direct {v2, v3, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 1643
    .line 1644
    .line 1645
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1646
    .line 1647
    .line 1648
    :cond_1a
    return-void

    .line 1649
    :pswitch_e
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1650
    .line 1651
    const-string v2, "volume_levels"

    .line 1652
    .line 1653
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1654
    .line 1655
    .line 1656
    move-result-object v1

    .line 1657
    check-cast v1, Lcom/maxmpz/audioplayer/preference/NumberListPreference;

    .line 1658
    .line 1659
    invoke-virtual {v0, v1}, Lׅ/lo1;->V(Lcom/maxmpz/audioplayer/preference/NumberListPreference;)V

    .line 1660
    .line 1661
    .line 1662
    new-instance v2, Lׅ/qp1;

    .line 1663
    .line 1664
    invoke-direct {v2, v0, v15, v1}, Lׅ/qp1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1665
    .line 1666
    .line 1667
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1668
    .line 1669
    .line 1670
    const-string v1, "volume_popup"

    .line 1671
    .line 1672
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1673
    .line 1674
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1675
    .line 1676
    .line 1677
    move-result-object v1

    .line 1678
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1679
    .line 1680
    const/16 v3, 0x15

    .line 1681
    .line 1682
    if-ne v2, v3, :cond_1b

    .line 1683
    .line 1684
    sget-object v2, Lׅ/p20;->f:Lׅ/pt1;

    .line 1685
    .line 1686
    iget v2, v2, Lׅ/zf0;->А:I

    .line 1687
    .line 1688
    if-lez v2, :cond_1b

    .line 1689
    .line 1690
    check-cast v1, Landroid/preference/TwoStatePreference;

    .line 1691
    .line 1692
    invoke-virtual {v1, v7}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 1693
    .line 1694
    .line 1695
    :cond_1b
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1696
    .line 1697
    const-string v2, "reset_eq_presets"

    .line 1698
    .line 1699
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1700
    .line 1701
    .line 1702
    move-result-object v1

    .line 1703
    new-instance v2, Lׅ/kq1;

    .line 1704
    .line 1705
    invoke-direct {v2, v0, v6}, Lׅ/kq1;-><init>(Lׅ/lo1;I)V

    .line 1706
    .line 1707
    .line 1708
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1709
    .line 1710
    .line 1711
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1712
    .line 1713
    const-string v2, "reset_reverb_presets"

    .line 1714
    .line 1715
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1716
    .line 1717
    .line 1718
    move-result-object v1

    .line 1719
    new-instance v2, Lׅ/kq1;

    .line 1720
    .line 1721
    invoke-direct {v2, v0, v7}, Lׅ/kq1;-><init>(Lׅ/lo1;I)V

    .line 1722
    .line 1723
    .line 1724
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1725
    .line 1726
    .line 1727
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1728
    .line 1729
    const-string v2, "allow_platform_fx"

    .line 1730
    .line 1731
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1732
    .line 1733
    .line 1734
    move-result-object v1

    .line 1735
    new-instance v2, Lׅ/lq1;

    .line 1736
    .line 1737
    invoke-direct {v2, v0, v6}, Lׅ/lq1;-><init>(Lׅ/lo1;I)V

    .line 1738
    .line 1739
    .line 1740
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1741
    .line 1742
    .line 1743
    new-instance v1, Lׅ/ul0;

    .line 1744
    .line 1745
    const/16 v3, 0x1c

    .line 1746
    .line 1747
    invoke-direct {v1, v3, v0}, Lׅ/ul0;-><init>(ILjava/lang/Object;)V

    .line 1748
    .line 1749
    .line 1750
    const-string v2, "mod_gain_mb"

    .line 1751
    .line 1752
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1753
    .line 1754
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1755
    .line 1756
    .line 1757
    move-result-object v2

    .line 1758
    check-cast v2, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;

    .line 1759
    .line 1760
    if-eqz v2, :cond_1c

    .line 1761
    .line 1762
    invoke-virtual {v2, v1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/kj1;)V

    .line 1763
    .line 1764
    .line 1765
    :cond_1c
    const-string v2, "mod_separation"

    .line 1766
    .line 1767
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1768
    .line 1769
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v2

    .line 1773
    check-cast v2, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;

    .line 1774
    .line 1775
    if-eqz v2, :cond_1d

    .line 1776
    .line 1777
    invoke-virtual {v2, v1}, Lcom/maxmpz/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/kj1;)V

    .line 1778
    .line 1779
    .line 1780
    :cond_1d
    const-string v1, "mod_interpolation"

    .line 1781
    .line 1782
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1783
    .line 1784
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1785
    .line 1786
    .line 1787
    move-result-object v1

    .line 1788
    check-cast v1, Lcom/maxmpz/audioplayer/preference/TagListPreference;

    .line 1789
    .line 1790
    if-eqz v1, :cond_1e

    .line 1791
    .line 1792
    new-instance v2, Lׅ/lq1;

    .line 1793
    .line 1794
    invoke-direct {v2, v0, v7}, Lׅ/lq1;-><init>(Lׅ/lo1;I)V

    .line 1795
    .line 1796
    .line 1797
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1798
    .line 1799
    .line 1800
    :cond_1e
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1801
    .line 1802
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1803
    .line 1804
    .line 1805
    move-result-object v1

    .line 1806
    new-instance v2, Lׅ/kq1;

    .line 1807
    .line 1808
    invoke-direct {v2, v0, v15}, Lׅ/kq1;-><init>(Lׅ/lo1;I)V

    .line 1809
    .line 1810
    .line 1811
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1812
    .line 1813
    .line 1814
    return-void

    .line 1815
    :pswitch_f
    const-string v1, "_number_of_bands_msg"

    .line 1816
    .line 1817
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1818
    .line 1819
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1820
    .line 1821
    .line 1822
    move-result-object v1

    .line 1823
    if-eqz v1, :cond_1f

    .line 1824
    .line 1825
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1826
    .line 1827
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 1828
    .line 1829
    .line 1830
    :cond_1f
    const-string v1, "equ_bands_num"

    .line 1831
    .line 1832
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1833
    .line 1834
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v1

    .line 1838
    new-instance v3, Lׅ/eq1;

    .line 1839
    .line 1840
    invoke-direct {v3, v0, v6}, Lׅ/eq1;-><init>(Lׅ/lo1;I)V

    .line 1841
    .line 1842
    .line 1843
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1844
    .line 1845
    .line 1846
    const-string v1, "equ_custom_bands"

    .line 1847
    .line 1848
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1849
    .line 1850
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1851
    .line 1852
    .line 1853
    move-result-object v1

    .line 1854
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1855
    .line 1856
    .line 1857
    new-instance v1, Lׅ/eq1;

    .line 1858
    .line 1859
    invoke-direct {v1, v0, v7}, Lׅ/eq1;-><init>(Lׅ/lo1;I)V

    .line 1860
    .line 1861
    .line 1862
    const-string v2, "equ_custom_bands_num"

    .line 1863
    .line 1864
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1865
    .line 1866
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1867
    .line 1868
    .line 1869
    move-result-object v2

    .line 1870
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1871
    .line 1872
    .line 1873
    const-string v2, "equ_custom_bands_first_fr"

    .line 1874
    .line 1875
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1876
    .line 1877
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1878
    .line 1879
    .line 1880
    move-result-object v2

    .line 1881
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1882
    .line 1883
    .line 1884
    const-string v2, "equ_custom_bands_last_fr"

    .line 1885
    .line 1886
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1887
    .line 1888
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1889
    .line 1890
    .line 1891
    move-result-object v2

    .line 1892
    invoke-virtual {v2, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1893
    .line 1894
    .line 1895
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1896
    .line 1897
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1898
    .line 1899
    .line 1900
    move-result-object v1

    .line 1901
    new-instance v2, Lׅ/si1;

    .line 1902
    .line 1903
    invoke-direct {v2, v10, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 1904
    .line 1905
    .line 1906
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1907
    .line 1908
    .line 1909
    return-void

    .line 1910
    :pswitch_10
    const-string v1, "use_stream3_player"

    .line 1911
    .line 1912
    iget-object v3, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1913
    .line 1914
    invoke-virtual {v3, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1915
    .line 1916
    .line 1917
    move-result-object v1

    .line 1918
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1919
    .line 1920
    .line 1921
    const-string v1, "usb_activity"

    .line 1922
    .line 1923
    iget-object v2, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1924
    .line 1925
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1926
    .line 1927
    .line 1928
    move-result-object v1

    .line 1929
    check-cast v1, Lcom/maxmpz/audioplayer/preference/MultilineSwitchPreference;

    .line 1930
    .line 1931
    invoke-virtual {v14}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1932
    .line 1933
    .line 1934
    move-result-object v2

    .line 1935
    new-instance v3, Landroid/content/ComponentName;

    .line 1936
    .line 1937
    invoke-virtual {v14}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 1938
    .line 1939
    .line 1940
    move-result-object v4

    .line 1941
    const-string v8, "com.maxmpz.audioplayer.USBMainActivity"

    .line 1942
    .line 1943
    invoke-direct {v3, v4, v8}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1944
    .line 1945
    .line 1946
    invoke-virtual {v2, v3}, Landroid/content/pm/PackageManager;->getComponentEnabledSetting(Landroid/content/ComponentName;)I

    .line 1947
    .line 1948
    .line 1949
    move-result v2

    .line 1950
    if-ne v2, v7, :cond_20

    .line 1951
    .line 1952
    const/4 v6, 0x1

    .line 1953
    :cond_20
    invoke-virtual {v1, v6}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 1954
    .line 1955
    .line 1956
    new-instance v2, Lׅ/ei;

    .line 1957
    .line 1958
    invoke-direct {v2, v13, v0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 1959
    .line 1960
    .line 1961
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1962
    .line 1963
    .line 1964
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1965
    .line 1966
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1967
    .line 1968
    .line 1969
    move-result-object v1

    .line 1970
    new-instance v2, Lׅ/si1;

    .line 1971
    .line 1972
    invoke-direct {v2, v9, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 1973
    .line 1974
    .line 1975
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1976
    .line 1977
    .line 1978
    return-void

    .line 1979
    :pswitch_11
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 1980
    .line 1981
    const-string v2, "af_short"

    .line 1982
    .line 1983
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1984
    .line 1985
    .line 1986
    move-result-object v1

    .line 1987
    new-instance v2, Lׅ/ei;

    .line 1988
    .line 1989
    invoke-direct {v2, v12, v0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 1990
    .line 1991
    .line 1992
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1993
    .line 1994
    .line 1995
    sget-object v1, Lׅ/p20;->i0:Lׅ/mt1;

    .line 1996
    .line 1997
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 1998
    .line 1999
    if-eqz v1, :cond_21

    .line 2000
    .line 2001
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2002
    .line 2003
    const-string v2, "pause_in_call"

    .line 2004
    .line 2005
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 2006
    .line 2007
    .line 2008
    move-result-object v1

    .line 2009
    move-object v2, v1

    .line 2010
    check-cast v2, Landroid/preference/TwoStatePreference;

    .line 2011
    .line 2012
    invoke-virtual {v2, v7}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 2013
    .line 2014
    .line 2015
    invoke-virtual {v1, v6}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 2016
    .line 2017
    .line 2018
    :cond_21
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2019
    .line 2020
    invoke-virtual {v1, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 2021
    .line 2022
    .line 2023
    move-result-object v1

    .line 2024
    new-instance v2, Lׅ/si1;

    .line 2025
    .line 2026
    invoke-direct {v2, v13, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 2027
    .line 2028
    .line 2029
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 2030
    .line 2031
    .line 2032
    :pswitch_12
    return-void

    .line 2033
    :pswitch_13
    const v1, 0x7f0803da

    .line 2034
    .line 2035
    .line 2036
    invoke-virtual {v14, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2037
    .line 2038
    .line 2039
    move-result-object v1

    .line 2040
    invoke-virtual {v14, v1}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 2041
    .line 2042
    .line 2043
    iget-object v1, v0, Lׅ/yq1;->y:Landroid/preference/PreferenceScreen;

    .line 2044
    .line 2045
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 2046
    .line 2047
    .line 2048
    move-result-object v1

    .line 2049
    new-instance v2, Lׅ/si1;

    .line 2050
    .line 2051
    invoke-direct {v2, v15, v0}, Lׅ/si1;-><init>(ILjava/lang/Object;)V

    .line 2052
    .line 2053
    .line 2054
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 2055
    .line 2056
    .line 2057
    return-void

    .line 2058
    nop

    .line 2059
    :pswitch_data_0
    .packed-switch 0x0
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

.method public Х()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/lo1;->l:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/yq1;->Х()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    const-class v1, Lcom/maxmpz/app/base/BaseApplication;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lcom/maxmpz/app/base/BaseApplication;->p(Z)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_0
    .end packed-switch
.end method

.method public х()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/lo1;->l:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/yq1;->х()V

    .line 7
    .line 8
    .line 9
    :sswitch_0
    return-void

    .line 10
    nop

    .line 11
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_0
        0x6 -> :sswitch_0
    .end sparse-switch
.end method
