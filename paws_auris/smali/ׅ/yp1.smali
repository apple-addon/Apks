.class public final Lׅ/yp1;
.super Lׅ/js1;
.source "_"


# instance fields
.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/is1;III)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/yp1;->j:I

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/js1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;Lׅ/is1;II)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final F()V
    .locals 0

    .line 1
    return-void
.end method

.method private final G()V
    .locals 0

    .line 1
    return-void
.end method

.method public static J(Lׅ/js1;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 2
    .line 3
    const v1, 0x7f080631

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    const v1, 0x7f080722

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    const v1, 0x7f0801b7

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    const v1, 0x7f080001

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    new-instance v7, Lׅ/rp1;

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    invoke-direct {v7, v0, v1}, Lׅ/rp1;-><init>(Lcom/auris/audioplayer/preference/SettingsActivity;I)V

    .line 35
    .line 36
    .line 37
    move-object v2, p0

    .line 38
    invoke-virtual/range {v2 .. v7}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private final M()V
    .locals 0

    .line 1
    return-void
.end method

.method private final N()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public I(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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

.method public L(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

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
    const-string v3, "com.auris.audioplayer.USBMainActivity"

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

.method public Q()V
    .locals 7

    .line 1
    sget-object v0, Lׅ/my0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {}, Lׅ/rs2;->X()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v4, p0, Lׅ/js1;->i:Lׅ/as1;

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
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_1
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    sget-object v2, Lׅ/b40;->G0:Lׅ/av1;

    .line 92
    .line 93
    iget v3, v2, Lׅ/qg0;->А:I

    .line 94
    .line 95
    if-eqz v3, :cond_6

    .line 96
    .line 97
    if-nez v0, :cond_7

    .line 98
    .line 99
    new-instance v0, Lcom/auris/audioplayer/preference/RawTextPreference;

    .line 100
    .line 101
    iget-object v3, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    invoke-direct {v0, v3, v4}, Lcom/auris/audioplayer/preference/RawTextPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v5}, Landroid/preference/Preference;->setOrder(I)V

    .line 108
    .line 109
    .line 110
    const v3, 0x7f0805c2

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
    invoke-virtual {v0, v6}, Lcom/auris/audioplayer/preference/RawTextPreference;->setZeroTopPad(Z)V

    .line 120
    .line 121
    .line 122
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    sget-boolean v1, Lׅ/j81;->В:Z

    .line 146
    .line 147
    if-nez v1, :cond_8

    .line 148
    .line 149
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 150
    .line 151
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_8
    iget v1, v2, Lׅ/qg0;->А:I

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

.method public R(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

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
    new-instance v0, Lׅ/dt1;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-direct {v0, p0, v1}, Lׅ/dt1;-><init>(Lׅ/yp1;I)V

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

.method public S(Lcom/auris/audioplayer/preference/NumberListPreference;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Lcom/auris/audioplayer/preference/NumberListPreference;->getValue()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f080766

    .line 6
    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "audio"

    .line 11
    .line 12
    iget-object v2, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 13
    .line 14
    invoke-virtual {v2, v0}, Lcom/auris/audioplayer/preference/SettingsActivity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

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
    const v4, 0x7f080960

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
    const v0, 0x7f0801a4

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v0, v5}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v2, v1, v0}, Lcom/auris/utils/AUtils;->o(Landroid/content/Context;ILjava/lang/Object;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p1, v0}, Lcom/auris/audioplayer/preference/PseudoAlertDialogPreference;->setSummary(Ljava/lang/CharSequence;)V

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

.method public final t()V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/yp1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 7
    .line 8
    const-string v1, "cc_button"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lׅ/ei;

    .line 15
    .line 16
    const/16 v2, 0xb

    .line 17
    .line 18
    invoke-direct {v1, v2, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 25
    .line 26
    const-string v1, "hint_5stars"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Lׅ/c40;->c:Lׅ/av1;

    .line 33
    .line 34
    iget v1, v1, Lׅ/qg0;->А:I

    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    if-eq v1, v2, :cond_0

    .line 38
    .line 39
    const/4 v3, 0x3

    .line 40
    if-eq v1, v3, :cond_0

    .line 41
    .line 42
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 48
    .line 49
    const-string v3, "rating_type"

    .line 50
    .line 51
    invoke-virtual {v1, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v3, Lׅ/dr1;

    .line 56
    .line 57
    const/4 v4, 0x4

    .line 58
    invoke-direct {v3, p0, v4, v0}, Lׅ/dr1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 62
    .line 63
    .line 64
    sget-object v0, Lׅ/dj0;->В:Ljava/nio/ByteBuffer;

    .line 65
    .line 66
    invoke-static {v0, v2}, Lׅ/ul1;->В(Ljava/nio/ByteBuffer;I)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    const/4 v2, 0x1

    .line 71
    if-lt v1, v2, :cond_1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    const/4 v1, 0x4

    .line 75
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-ne v0, v1, :cond_2

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const/4 v2, 0x0

    .line 83
    :goto_0
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 84
    .line 85
    const-string v1, "show_counter"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object v3, p0, Lׅ/js1;->h:Lׅ/as1;

    .line 92
    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    if-eqz v2, :cond_3

    .line 96
    .line 97
    invoke-virtual {p0, v1}, Lׅ/js1;->f(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_3
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 102
    .line 103
    .line 104
    const-string v0, "_counter_hint"

    .line 105
    .line 106
    invoke-virtual {p0, v0}, Lׅ/js1;->f(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :cond_4
    :goto_1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 110
    .line 111
    const-string v1, "anim_long_labels"

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 121
    .line 122
    const-string v1, "anim_long_labels_in_lists"

    .line 123
    .line 124
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 132
    .line 133
    const-string v1, "hide_menu"

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 143
    .line 144
    const-string v1, "main_lyrics_button"

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 151
    .line 152
    .line 153
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 154
    .line 155
    const-string v1, "long_skip_rewind"

    .line 156
    .line 157
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 162
    .line 163
    .line 164
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 165
    .line 166
    const-string v1, "sub_aa_buttons_no_gap"

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 173
    .line 174
    .line 175
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 176
    .line 177
    const-string v1, "restore_defaults"

    .line 178
    .line 179
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    new-instance v1, Lׅ/bk1;

    .line 184
    .line 185
    const/16 v2, 0x17

    .line 186
    .line 187
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :pswitch_0
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 195
    .line 196
    const-string v1, "notification_type"

    .line 197
    .line 198
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    new-instance v1, Lׅ/zt1;

    .line 203
    .line 204
    const/4 v2, 0x0

    .line 205
    invoke-direct {v1, p0, v2}, Lׅ/zt1;-><init>(Lׅ/yp1;I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Lׅ/yp1;->Q()V

    .line 212
    .line 213
    .line 214
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 215
    .line 216
    const-string v1, "status_lib"

    .line 217
    .line 218
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    iget-object v1, p0, Lׅ/js1;->i:Lׅ/as1;

    .line 223
    .line 224
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 225
    .line 226
    .line 227
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 228
    .line 229
    const-string v2, "notify_prio"

    .line 230
    .line 231
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    if-eqz v0, :cond_6

    .line 236
    .line 237
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 238
    .line 239
    const/16 v3, 0x1a

    .line 240
    .line 241
    if-lt v2, v3, :cond_5

    .line 242
    .line 243
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 244
    .line 245
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 246
    .line 247
    .line 248
    goto :goto_2

    .line 249
    :cond_5
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 250
    .line 251
    .line 252
    :cond_6
    :goto_2
    const-string v0, "notify_resume"

    .line 253
    .line 254
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 255
    .line 256
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    if-eqz v0, :cond_8

    .line 261
    .line 262
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 263
    .line 264
    const/16 v3, 0x1e

    .line 265
    .line 266
    if-ge v2, v3, :cond_7

    .line 267
    .line 268
    const-string v2, "notification_keeping"

    .line 269
    .line 270
    iget-object v3, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 271
    .line 272
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    check-cast v2, Landroid/preference/PreferenceCategory;

    .line 277
    .line 278
    if-eqz v2, :cond_8

    .line 279
    .line 280
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 281
    .line 282
    .line 283
    const-string v0, "_notify_resume_hint"

    .line 284
    .line 285
    iget-object v3, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 286
    .line 287
    invoke-virtual {v3, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    if-eqz v0, :cond_8

    .line 292
    .line 293
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 294
    .line 295
    .line 296
    goto :goto_3

    .line 297
    :cond_7
    new-instance v2, Lׅ/zt1;

    .line 298
    .line 299
    const/4 v3, 0x1

    .line 300
    invoke-direct {v2, p0, v3}, Lׅ/zt1;-><init>(Lׅ/yp1;I)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 304
    .line 305
    .line 306
    :cond_8
    :goto_3
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 307
    .line 308
    const-string v2, "notify_prefer_nav"

    .line 309
    .line 310
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    if-eqz v0, :cond_a

    .line 315
    .line 316
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 317
    .line 318
    const/16 v3, 0x21

    .line 319
    .line 320
    if-lt v2, v3, :cond_9

    .line 321
    .line 322
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 323
    .line 324
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 325
    .line 326
    .line 327
    goto :goto_4

    .line 328
    :cond_9
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 329
    .line 330
    .line 331
    :cond_a
    :goto_4
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 332
    .line 333
    const-string v1, "restore_defaults"

    .line 334
    .line 335
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    new-instance v1, Lׅ/bk1;

    .line 340
    .line 341
    const/16 v2, 0x16

    .line 342
    .line 343
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 347
    .line 348
    .line 349
    :pswitch_1
    return-void

    .line 350
    :pswitch_2
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 351
    .line 352
    const-string v1, "lang"

    .line 353
    .line 354
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    sget-object v1, Lׅ/c40;->Р:Lׅ/dv1;

    .line 359
    .line 360
    iget-object v1, v1, Lׅ/fy1;->А:Ljava/lang/String;

    .line 361
    .line 362
    invoke-static {v1}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    if-nez v2, :cond_c

    .line 367
    .line 368
    const-string v2, "en_US"

    .line 369
    .line 370
    invoke-virtual {v2, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 371
    .line 372
    .line 373
    move-result v1

    .line 374
    if-nez v1, :cond_c

    .line 375
    .line 376
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 377
    .line 378
    invoke-virtual {v1}, Lcom/auris/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    invoke-virtual {v2}, Landroid/content/res/Configuration;->getLayoutDirection()I

    .line 387
    .line 388
    .line 389
    move-result v2

    .line 390
    const/4 v3, 0x1

    .line 391
    const v4, 0x7f080575

    .line 392
    .line 393
    .line 394
    const v5, 0x7f080576

    .line 395
    .line 396
    .line 397
    if-ne v2, v3, :cond_b

    .line 398
    .line 399
    new-instance v2, Ljava/lang/StringBuilder;

    .line 400
    .line 401
    const-string v3, "("

    .line 402
    .line 403
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 411
    .line 412
    .line 413
    const-string v3, ") "

    .line 414
    .line 415
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v1

    .line 429
    goto :goto_5

    .line 430
    :cond_b
    new-instance v2, Ljava/lang/StringBuilder;

    .line 431
    .line 432
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v3

    .line 439
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 440
    .line 441
    .line 442
    const-string v3, " ("

    .line 443
    .line 444
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v1

    .line 451
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    const-string v1, ")"

    .line 455
    .line 456
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    :goto_5
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setTitle(Ljava/lang/CharSequence;)V

    .line 464
    .line 465
    .line 466
    :cond_c
    new-instance v1, Lׅ/tt1;

    .line 467
    .line 468
    const/4 v2, 0x0

    .line 469
    invoke-direct {v1, p0, v2}, Lׅ/tt1;-><init>(Lׅ/yp1;I)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 473
    .line 474
    .line 475
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 476
    .line 477
    const-string v1, "orientation"

    .line 478
    .line 479
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 480
    .line 481
    .line 482
    move-result-object v0

    .line 483
    iget-object v1, p0, Lׅ/js1;->g:Lׅ/as1;

    .line 484
    .line 485
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 486
    .line 487
    .line 488
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 489
    .line 490
    const-string v2, "start_at_lib"

    .line 491
    .line 492
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 493
    .line 494
    .line 495
    move-result-object v0

    .line 496
    if-eqz v0, :cond_d

    .line 497
    .line 498
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 499
    .line 500
    .line 501
    :cond_d
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 502
    .line 503
    const-string v2, "hide_status_bar"

    .line 504
    .line 505
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 510
    .line 511
    .line 512
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 513
    .line 514
    const-string v2, "keep_screen_on"

    .line 515
    .line 516
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 521
    .line 522
    .line 523
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 524
    .line 525
    const-string v2, "settings_theme"

    .line 526
    .line 527
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 528
    .line 529
    .line 530
    move-result-object v0

    .line 531
    new-instance v2, Lׅ/tt1;

    .line 532
    .line 533
    const/4 v3, 0x1

    .line 534
    invoke-direct {v2, p0, v3}, Lׅ/tt1;-><init>(Lׅ/yp1;I)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 538
    .line 539
    .line 540
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 541
    .line 542
    const-string v2, "anim_speed"

    .line 543
    .line 544
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 545
    .line 546
    .line 547
    move-result-object v0

    .line 548
    if-eqz v0, :cond_e

    .line 549
    .line 550
    iget-object v2, p0, Lׅ/js1;->h:Lׅ/as1;

    .line 551
    .line 552
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 553
    .line 554
    .line 555
    :cond_e
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 556
    .line 557
    const-string v2, "follow_night_mode"

    .line 558
    .line 559
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 560
    .line 561
    .line 562
    move-result-object v0

    .line 563
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 564
    .line 565
    const/16 v3, 0x1c

    .line 566
    .line 567
    if-ge v2, v3, :cond_f

    .line 568
    .line 569
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 570
    .line 571
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 572
    .line 573
    .line 574
    goto :goto_6

    .line 575
    :cond_f
    new-instance v2, Lׅ/tt1;

    .line 576
    .line 577
    const/4 v3, 0x2

    .line 578
    invoke-direct {v2, p0, v3}, Lׅ/tt1;-><init>(Lׅ/yp1;I)V

    .line 579
    .line 580
    .line 581
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 582
    .line 583
    .line 584
    :goto_6
    const-string v0, "settings_font"

    .line 585
    .line 586
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 587
    .line 588
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 589
    .line 590
    .line 591
    move-result-object v0

    .line 592
    new-instance v2, Lׅ/tt1;

    .line 593
    .line 594
    const/4 v3, 0x3

    .line 595
    invoke-direct {v2, p0, v3}, Lׅ/tt1;-><init>(Lׅ/yp1;I)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 599
    .line 600
    .line 601
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 602
    .line 603
    const-string v2, "stretch_overshoot"

    .line 604
    .line 605
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 606
    .line 607
    .line 608
    move-result-object v0

    .line 609
    if-eqz v0, :cond_10

    .line 610
    .line 611
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 612
    .line 613
    .line 614
    :cond_10
    const-string v0, "num_settings_tags"

    .line 615
    .line 616
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 617
    .line 618
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 619
    .line 620
    .line 621
    move-result-object v0

    .line 622
    new-instance v1, Lׅ/tt1;

    .line 623
    .line 624
    const/4 v2, 0x4

    .line 625
    invoke-direct {v1, p0, v2}, Lׅ/tt1;-><init>(Lׅ/yp1;I)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 629
    .line 630
    .line 631
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 632
    .line 633
    const-string v1, "restore_defaults"

    .line 634
    .line 635
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    new-instance v1, Lׅ/bk1;

    .line 640
    .line 641
    const/16 v2, 0x14

    .line 642
    .line 643
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 644
    .line 645
    .line 646
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 647
    .line 648
    .line 649
    return-void

    .line 650
    :pswitch_3
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 651
    .line 652
    const-string v1, "visit_crowdin"

    .line 653
    .line 654
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 655
    .line 656
    .line 657
    move-result-object v0

    .line 658
    if-eqz v0, :cond_11

    .line 659
    .line 660
    new-instance v1, Lׅ/bk1;

    .line 661
    .line 662
    const/16 v2, 0x13

    .line 663
    .line 664
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 668
    .line 669
    .line 670
    :cond_11
    return-void

    .line 671
    :pswitch_4
    const v0, 0x7f0805a5

    .line 672
    .line 673
    .line 674
    invoke-virtual {p0, v0}, Lׅ/js1;->r(I)V

    .line 675
    .line 676
    .line 677
    const-string v0, "clear_aa_cache"

    .line 678
    .line 679
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 680
    .line 681
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 682
    .line 683
    .line 684
    move-result-object v0

    .line 685
    new-instance v1, Lׅ/bk1;

    .line 686
    .line 687
    const/16 v2, 0x18

    .line 688
    .line 689
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 690
    .line 691
    .line 692
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 693
    .line 694
    .line 695
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 696
    .line 697
    const-string v1, "erase_and_rescan"

    .line 698
    .line 699
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 700
    .line 701
    .line 702
    move-result-object v0

    .line 703
    new-instance v1, Lׅ/hu1;

    .line 704
    .line 705
    const/4 v2, 0x0

    .line 706
    iget-object v3, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 707
    .line 708
    invoke-direct {v1, p0, v3, v2}, Lׅ/hu1;-><init>(Lׅ/js1;Lcom/auris/audioplayer/preference/SettingsActivity;I)V

    .line 709
    .line 710
    .line 711
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 712
    .line 713
    .line 714
    const-string v0, "vis_full_rescan"

    .line 715
    .line 716
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 717
    .line 718
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 719
    .line 720
    .line 721
    move-result-object v0

    .line 722
    new-instance v1, Lׅ/hu1;

    .line 723
    .line 724
    const/4 v2, 0x1

    .line 725
    invoke-direct {v1, p0, v3, v2}, Lׅ/hu1;-><init>(Lׅ/js1;Lcom/auris/audioplayer/preference/SettingsActivity;I)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 729
    .line 730
    .line 731
    return-void

    .line 732
    :pswitch_5
    new-instance v0, Lׅ/ei;

    .line 733
    .line 734
    const/16 v1, 0x9

    .line 735
    .line 736
    invoke-direct {v0, v1, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 737
    .line 738
    .line 739
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 740
    .line 741
    const-string v2, "rg_type"

    .line 742
    .line 743
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 744
    .line 745
    .line 746
    move-result-object v1

    .line 747
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 748
    .line 749
    .line 750
    sget-object v1, Lׅ/b40;->s:Lׅ/av1;

    .line 751
    .line 752
    iget v1, v1, Lׅ/qg0;->А:I

    .line 753
    .line 754
    if-eqz v1, :cond_12

    .line 755
    .line 756
    const/4 v1, 0x1

    .line 757
    goto :goto_7

    .line 758
    :cond_12
    const/4 v1, 0x0

    .line 759
    :goto_7
    invoke-virtual {p0, v1}, Lׅ/yp1;->I(Z)V

    .line 760
    .line 761
    .line 762
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 763
    .line 764
    const-string v2, "rg_source"

    .line 765
    .line 766
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 767
    .line 768
    .line 769
    move-result-object v1

    .line 770
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 771
    .line 772
    .line 773
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 774
    .line 775
    const-string v1, "rg_preamp_mb"

    .line 776
    .line 777
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 778
    .line 779
    .line 780
    move-result-object v0

    .line 781
    check-cast v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;

    .line 782
    .line 783
    new-instance v1, Lׅ/ot1;

    .line 784
    .line 785
    const/4 v2, 0x0

    .line 786
    invoke-direct {v1, p0, v2}, Lׅ/ot1;-><init>(Lׅ/yp1;I)V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/tk1;)V

    .line 790
    .line 791
    .line 792
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 793
    .line 794
    const-string v1, "rg_default_mb"

    .line 795
    .line 796
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    check-cast v0, Lcom/auris/audioplayer/preference/RoundKnobPreference;

    .line 801
    .line 802
    new-instance v1, Lׅ/ot1;

    .line 803
    .line 804
    const/4 v2, 0x1

    .line 805
    invoke-direct {v1, p0, v2}, Lׅ/ot1;-><init>(Lׅ/yp1;I)V

    .line 806
    .line 807
    .line 808
    invoke-virtual {v0, v1}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/tk1;)V

    .line 809
    .line 810
    .line 811
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 812
    .line 813
    const-string v1, "restore_defaults"

    .line 814
    .line 815
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 816
    .line 817
    .line 818
    move-result-object v0

    .line 819
    new-instance v1, Lׅ/bk1;

    .line 820
    .line 821
    const/16 v2, 0x12

    .line 822
    .line 823
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 824
    .line 825
    .line 826
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 827
    .line 828
    .line 829
    return-void

    .line 830
    :pswitch_6
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 831
    .line 832
    const-string v1, "resampler_type"

    .line 833
    .line 834
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    iget-object v1, p0, Lׅ/js1;->d:Lׅ/as1;

    .line 839
    .line 840
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 841
    .line 842
    .line 843
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 844
    .line 845
    const-string v2, "resampler_cutoff"

    .line 846
    .line 847
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 848
    .line 849
    .line 850
    move-result-object v0

    .line 851
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 852
    .line 853
    .line 854
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 855
    .line 856
    const-string v2, "dither"

    .line 857
    .line 858
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 859
    .line 860
    .line 861
    move-result-object v0

    .line 862
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 863
    .line 864
    .line 865
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 866
    .line 867
    const-string v1, "restore_defaults"

    .line 868
    .line 869
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 870
    .line 871
    .line 872
    move-result-object v0

    .line 873
    new-instance v1, Lׅ/bk1;

    .line 874
    .line 875
    const/16 v2, 0x11

    .line 876
    .line 877
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 878
    .line 879
    .line 880
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 881
    .line 882
    .line 883
    return-void

    .line 884
    :pswitch_7
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 885
    .line 886
    const-string v1, "restore_defaults"

    .line 887
    .line 888
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 889
    .line 890
    .line 891
    move-result-object v0

    .line 892
    new-instance v1, Lׅ/bk1;

    .line 893
    .line 894
    const/16 v2, 0xf

    .line 895
    .line 896
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 897
    .line 898
    .line 899
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 900
    .line 901
    .line 902
    return-void

    .line 903
    :pswitch_8
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 904
    .line 905
    const-string v1, "list_opts"

    .line 906
    .line 907
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 908
    .line 909
    .line 910
    move-result-object v0

    .line 911
    new-instance v1, Lׅ/gt1;

    .line 912
    .line 913
    const/4 v2, 0x0

    .line 914
    invoke-direct {v1, p0, v2}, Lׅ/gt1;-><init>(Lׅ/yp1;I)V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 918
    .line 919
    .line 920
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 921
    .line 922
    const-string v1, "msg"

    .line 923
    .line 924
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 925
    .line 926
    .line 927
    move-result-object v0

    .line 928
    const v1, 0x1010036

    .line 929
    .line 930
    .line 931
    filled-new-array {v1}, [I

    .line 932
    .line 933
    .line 934
    move-result-object v1

    .line 935
    iget-object v2, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 936
    .line 937
    invoke-virtual {v2, v1}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 938
    .line 939
    .line 940
    move-result-object v1

    .line 941
    const/high16 v3, -0x1000000

    .line 942
    .line 943
    const/4 v4, 0x0

    .line 944
    invoke-virtual {v1, v4, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 945
    .line 946
    .line 947
    move-result v3

    .line 948
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 949
    .line 950
    .line 951
    const v1, 0x7f080659

    .line 952
    .line 953
    .line 954
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 955
    .line 956
    .line 957
    move-result-object v1

    .line 958
    if-eqz v1, :cond_13

    .line 959
    .line 960
    goto :goto_8

    .line 961
    :cond_13
    const-string v1, ""

    .line 962
    .line 963
    :goto_8
    new-instance v5, Lׅ/oo0;

    .line 964
    .line 965
    invoke-direct {v5, v2, v3}, Lׅ/oo0;-><init>(Landroid/content/Context;I)V

    .line 966
    .line 967
    .line 968
    const/4 v3, 0x0

    .line 969
    invoke-static {v2, v1, v4, v5, v3}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 970
    .line 971
    .line 972
    move-result-object v1

    .line 973
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 974
    .line 975
    .line 976
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 977
    .line 978
    const-string v1, "restore_defaults"

    .line 979
    .line 980
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 981
    .line 982
    .line 983
    move-result-object v0

    .line 984
    new-instance v1, Lׅ/gt1;

    .line 985
    .line 986
    const/4 v2, 0x1

    .line 987
    invoke-direct {v1, p0, v2}, Lׅ/gt1;-><init>(Lׅ/yp1;I)V

    .line 988
    .line 989
    .line 990
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 991
    .line 992
    .line 993
    return-void

    .line 994
    :pswitch_9
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 995
    .line 996
    const-string v1, "process_cues"

    .line 997
    .line 998
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 999
    .line 1000
    .line 1001
    move-result-object v0

    .line 1002
    new-instance v1, Lׅ/dt1;

    .line 1003
    .line 1004
    const/4 v2, 0x0

    .line 1005
    invoke-direct {v1, p0, v2}, Lׅ/dt1;-><init>(Lׅ/yp1;I)V

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1009
    .line 1010
    .line 1011
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1012
    .line 1013
    const-string v1, "tag_encoding"

    .line 1014
    .line 1015
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v0

    .line 1019
    new-instance v1, Lׅ/dt1;

    .line 1020
    .line 1021
    const/4 v2, 0x2

    .line 1022
    invoke-direct {v1, p0, v2}, Lׅ/dt1;-><init>(Lׅ/yp1;I)V

    .line 1023
    .line 1024
    .line 1025
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1026
    .line 1027
    .line 1028
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1029
    .line 1030
    const-string v1, "m3u_utf8"

    .line 1031
    .line 1032
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v0

    .line 1036
    new-instance v1, Lׅ/dt1;

    .line 1037
    .line 1038
    const/4 v2, 0x1

    .line 1039
    invoke-direct {v1, p0, v2}, Lׅ/dt1;-><init>(Lׅ/yp1;I)V

    .line 1040
    .line 1041
    .line 1042
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1043
    .line 1044
    .line 1045
    const-string v0, "artists_split_chars"

    .line 1046
    .line 1047
    invoke-virtual {p0, v0}, Lׅ/yp1;->R(Ljava/lang/String;)V

    .line 1048
    .line 1049
    .line 1050
    const-string v0, "artists_split_ignore"

    .line 1051
    .line 1052
    invoke-virtual {p0, v0}, Lׅ/yp1;->R(Ljava/lang/String;)V

    .line 1053
    .line 1054
    .line 1055
    const-string v0, "composers_split_chars"

    .line 1056
    .line 1057
    invoke-virtual {p0, v0}, Lׅ/yp1;->R(Ljava/lang/String;)V

    .line 1058
    .line 1059
    .line 1060
    const-string v0, "genres_split_chars"

    .line 1061
    .line 1062
    invoke-virtual {p0, v0}, Lׅ/yp1;->R(Ljava/lang/String;)V

    .line 1063
    .line 1064
    .line 1065
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1066
    .line 1067
    const-string v1, "restore_defaults"

    .line 1068
    .line 1069
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v0

    .line 1073
    new-instance v1, Lׅ/bk1;

    .line 1074
    .line 1075
    const/16 v2, 0xe

    .line 1076
    .line 1077
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 1078
    .line 1079
    .line 1080
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1081
    .line 1082
    .line 1083
    return-void

    .line 1084
    :pswitch_a
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1085
    .line 1086
    const-string v1, "queue_no_shuffle"

    .line 1087
    .line 1088
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v0

    .line 1092
    iget-object v1, p0, Lׅ/js1;->f:Lׅ/as1;

    .line 1093
    .line 1094
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1095
    .line 1096
    .line 1097
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1098
    .line 1099
    const-string v1, "queue_clear_on_add"

    .line 1100
    .line 1101
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v0

    .line 1105
    new-instance v1, Lׅ/ei;

    .line 1106
    .line 1107
    const/4 v2, 0x7

    .line 1108
    invoke-direct {v1, v2, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 1109
    .line 1110
    .line 1111
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1112
    .line 1113
    .line 1114
    check-cast v0, Landroid/preference/TwoStatePreference;

    .line 1115
    .line 1116
    invoke-virtual {v0}, Landroid/preference/TwoStatePreference;->isChecked()Z

    .line 1117
    .line 1118
    .line 1119
    move-result v0

    .line 1120
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1121
    .line 1122
    const-string v2, "queue_never_clear_on_add"

    .line 1123
    .line 1124
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1125
    .line 1126
    .line 1127
    move-result-object v1

    .line 1128
    if-eqz v1, :cond_14

    .line 1129
    .line 1130
    xor-int/lit8 v0, v0, 0x1

    .line 1131
    .line 1132
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 1133
    .line 1134
    .line 1135
    :cond_14
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1136
    .line 1137
    const-string v1, "restore_defaults"

    .line 1138
    .line 1139
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v0

    .line 1143
    new-instance v1, Lׅ/bk1;

    .line 1144
    .line 1145
    const/16 v2, 0xd

    .line 1146
    .line 1147
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 1148
    .line 1149
    .line 1150
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1151
    .line 1152
    .line 1153
    return-void

    .line 1154
    :pswitch_b
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1155
    .line 1156
    const-string v1, "library_list_opts"

    .line 1157
    .line 1158
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1159
    .line 1160
    .line 1161
    move-result-object v0

    .line 1162
    new-instance v1, Lׅ/ys1;

    .line 1163
    .line 1164
    const/4 v2, 0x0

    .line 1165
    invoke-direct {v1, p0, v2}, Lׅ/ys1;-><init>(Lׅ/yp1;I)V

    .line 1166
    .line 1167
    .line 1168
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1169
    .line 1170
    .line 1171
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1172
    .line 1173
    const-string v1, "static_navbar"

    .line 1174
    .line 1175
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v0

    .line 1179
    iget-object v1, p0, Lׅ/js1;->g:Lׅ/as1;

    .line 1180
    .line 1181
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1182
    .line 1183
    .line 1184
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1185
    .line 1186
    const-string v2, "navbar_seekbar"

    .line 1187
    .line 1188
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v0

    .line 1192
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1193
    .line 1194
    .line 1195
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1196
    .line 1197
    const-string v2, "headers_meta"

    .line 1198
    .line 1199
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v0

    .line 1203
    iget-object v2, p0, Lׅ/js1;->h:Lׅ/as1;

    .line 1204
    .line 1205
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1206
    .line 1207
    .line 1208
    const-string v0, "list_header_buttons"

    .line 1209
    .line 1210
    iget-object v3, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1211
    .line 1212
    invoke-virtual {v3, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v0

    .line 1216
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1217
    .line 1218
    .line 1219
    const-string v0, "list_bottom_toolbar"

    .line 1220
    .line 1221
    iget-object v3, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1222
    .line 1223
    invoke-virtual {v3, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v0

    .line 1227
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1228
    .line 1229
    .line 1230
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1231
    .line 1232
    const-string v3, "az_scroll"

    .line 1233
    .line 1234
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v0

    .line 1238
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1239
    .line 1240
    .line 1241
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1242
    .line 1243
    const-string v3, "localized_az"

    .line 1244
    .line 1245
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v0

    .line 1249
    iget-object v3, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 1250
    .line 1251
    invoke-virtual {v3}, Lcom/auris/audioplayer/preference/SettingsActivity;->getResources()Landroid/content/res/Resources;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v3

    .line 1255
    invoke-virtual {v3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v3

    .line 1259
    iget-object v3, v3, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 1260
    .line 1261
    if-eqz v3, :cond_15

    .line 1262
    .line 1263
    const-string v4, "ru"

    .line 1264
    .line 1265
    invoke-virtual {v3}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 1266
    .line 1267
    .line 1268
    move-result-object v3

    .line 1269
    invoke-virtual {v4, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 1270
    .line 1271
    .line 1272
    move-result v3

    .line 1273
    if-eqz v3, :cond_15

    .line 1274
    .line 1275
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1276
    .line 1277
    .line 1278
    goto :goto_9

    .line 1279
    :cond_15
    const-string v2, "pref_look_and_feel"

    .line 1280
    .line 1281
    iget-object v3, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1282
    .line 1283
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1284
    .line 1285
    .line 1286
    move-result-object v2

    .line 1287
    instance-of v3, v2, Landroid/preference/PreferenceGroup;

    .line 1288
    .line 1289
    if-eqz v3, :cond_16

    .line 1290
    .line 1291
    check-cast v2, Landroid/preference/PreferenceGroup;

    .line 1292
    .line 1293
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 1294
    .line 1295
    .line 1296
    :cond_16
    :goto_9
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1297
    .line 1298
    const-string v2, "no_sort_field"

    .line 1299
    .line 1300
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v0

    .line 1304
    new-instance v2, Lׅ/zs1;

    .line 1305
    .line 1306
    const/4 v3, 0x0

    .line 1307
    invoke-direct {v2, p0, v3}, Lׅ/zs1;-><init>(Lׅ/yp1;I)V

    .line 1308
    .line 1309
    .line 1310
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1311
    .line 1312
    .line 1313
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1314
    .line 1315
    const-string v2, "hier_files_zoom"

    .line 1316
    .line 1317
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1318
    .line 1319
    .line 1320
    move-result-object v0

    .line 1321
    new-instance v2, Lׅ/zs1;

    .line 1322
    .line 1323
    const/4 v3, 0x1

    .line 1324
    invoke-direct {v2, p0, v3}, Lׅ/zs1;-><init>(Lׅ/yp1;I)V

    .line 1325
    .line 1326
    .line 1327
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1328
    .line 1329
    .line 1330
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1331
    .line 1332
    const-string v2, "show_cue_source"

    .line 1333
    .line 1334
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v0

    .line 1338
    new-instance v2, Lׅ/zs1;

    .line 1339
    .line 1340
    const/4 v3, 0x2

    .line 1341
    invoke-direct {v2, p0, v3}, Lׅ/zs1;-><init>(Lׅ/yp1;I)V

    .line 1342
    .line 1343
    .line 1344
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1345
    .line 1346
    .line 1347
    const-string v0, "join_albums"

    .line 1348
    .line 1349
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1350
    .line 1351
    invoke-virtual {v2, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v0

    .line 1355
    new-instance v2, Lׅ/zs1;

    .line 1356
    .line 1357
    const/4 v3, 0x3

    .line 1358
    invoke-direct {v2, p0, v3}, Lׅ/zs1;-><init>(Lׅ/yp1;I)V

    .line 1359
    .line 1360
    .line 1361
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1362
    .line 1363
    .line 1364
    new-instance v0, Lׅ/zs1;

    .line 1365
    .line 1366
    const/4 v2, 0x4

    .line 1367
    invoke-direct {v0, p0, v2}, Lׅ/zs1;-><init>(Lׅ/yp1;I)V

    .line 1368
    .line 1369
    .line 1370
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1371
    .line 1372
    const-string v3, "hide_unknown_album"

    .line 1373
    .line 1374
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v2

    .line 1378
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1379
    .line 1380
    .line 1381
    const-string v2, "hide_unknown_artist"

    .line 1382
    .line 1383
    iget-object v3, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1384
    .line 1385
    invoke-virtual {v3, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1386
    .line 1387
    .line 1388
    move-result-object v2

    .line 1389
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1390
    .line 1391
    .line 1392
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1393
    .line 1394
    const-string v3, "use_albumartist"

    .line 1395
    .line 1396
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1397
    .line 1398
    .line 1399
    move-result-object v2

    .line 1400
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1401
    .line 1402
    .line 1403
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1404
    .line 1405
    const-string v3, "use_albumartist_albums"

    .line 1406
    .line 1407
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v2

    .line 1411
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1412
    .line 1413
    .line 1414
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1415
    .line 1416
    const-string v3, "use_albumartist_albumartists"

    .line 1417
    .line 1418
    invoke-virtual {v2, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1419
    .line 1420
    .line 1421
    move-result-object v2

    .line 1422
    invoke-virtual {v2, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1423
    .line 1424
    .line 1425
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1426
    .line 1427
    const-string v2, "title_filename"

    .line 1428
    .line 1429
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1430
    .line 1431
    .line 1432
    move-result-object v0

    .line 1433
    iget-object v2, p0, Lׅ/js1;->f:Lׅ/as1;

    .line 1434
    .line 1435
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1436
    .line 1437
    .line 1438
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1439
    .line 1440
    const-string v3, "root_hier_immediate"

    .line 1441
    .line 1442
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1443
    .line 1444
    .line 1445
    move-result-object v0

    .line 1446
    new-instance v3, Lׅ/zs1;

    .line 1447
    .line 1448
    const/4 v4, 0x5

    .line 1449
    invoke-direct {v3, p0, v4}, Lׅ/zs1;-><init>(Lׅ/yp1;I)V

    .line 1450
    .line 1451
    .line 1452
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1453
    .line 1454
    .line 1455
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1456
    .line 1457
    const-string v3, "track_num_type"

    .line 1458
    .line 1459
    invoke-virtual {v0, v3}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1460
    .line 1461
    .line 1462
    move-result-object v0

    .line 1463
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1464
    .line 1465
    .line 1466
    const-string v0, "show_unsplit_cats"

    .line 1467
    .line 1468
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1469
    .line 1470
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1471
    .line 1472
    .line 1473
    move-result-object v0

    .line 1474
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1475
    .line 1476
    .line 1477
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1478
    .line 1479
    const-string v1, "restore_defaults"

    .line 1480
    .line 1481
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1482
    .line 1483
    .line 1484
    move-result-object v0

    .line 1485
    new-instance v1, Lׅ/ys1;

    .line 1486
    .line 1487
    const/4 v2, 0x1

    .line 1488
    invoke-direct {v1, p0, v2}, Lׅ/ys1;-><init>(Lׅ/yp1;I)V

    .line 1489
    .line 1490
    .line 1491
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1492
    .line 1493
    .line 1494
    return-void

    .line 1495
    :pswitch_c
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1496
    .line 1497
    const-string v1, "fade_seek_ms"

    .line 1498
    .line 1499
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1500
    .line 1501
    .line 1502
    move-result-object v0

    .line 1503
    iget-object v1, p0, Lׅ/js1;->a:Lׅ/gs1;

    .line 1504
    .line 1505
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1506
    .line 1507
    .line 1508
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1509
    .line 1510
    const-string v2, "fade_short_ms"

    .line 1511
    .line 1512
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1513
    .line 1514
    .line 1515
    move-result-object v0

    .line 1516
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1517
    .line 1518
    .line 1519
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1520
    .line 1521
    const-string v2, "crossfade_length_ms"

    .line 1522
    .line 1523
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1524
    .line 1525
    .line 1526
    move-result-object v0

    .line 1527
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1528
    .line 1529
    .line 1530
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1531
    .line 1532
    const-string v2, "gapless_preload_ms"

    .line 1533
    .line 1534
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v0

    .line 1538
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1539
    .line 1540
    .line 1541
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1542
    .line 1543
    const-string v2, "crossfade_auto_advance"

    .line 1544
    .line 1545
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1546
    .line 1547
    .line 1548
    move-result-object v0

    .line 1549
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1550
    .line 1551
    .line 1552
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1553
    .line 1554
    const-string v2, "fade_manual_advance"

    .line 1555
    .line 1556
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v0

    .line 1560
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1561
    .line 1562
    .line 1563
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1564
    .line 1565
    const-string v2, "fade_play_pause"

    .line 1566
    .line 1567
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1568
    .line 1569
    .line 1570
    move-result-object v0

    .line 1571
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1572
    .line 1573
    .line 1574
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1575
    .line 1576
    const-string v2, "fade_seek"

    .line 1577
    .line 1578
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1579
    .line 1580
    .line 1581
    move-result-object v0

    .line 1582
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1583
    .line 1584
    .line 1585
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1586
    .line 1587
    const-string v2, "track_end_silence_ms"

    .line 1588
    .line 1589
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1590
    .line 1591
    .line 1592
    move-result-object v0

    .line 1593
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1594
    .line 1595
    .line 1596
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1597
    .line 1598
    const-string v1, "restore_defaults"

    .line 1599
    .line 1600
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1601
    .line 1602
    .line 1603
    move-result-object v0

    .line 1604
    new-instance v1, Lׅ/bk1;

    .line 1605
    .line 1606
    const/16 v2, 0x9

    .line 1607
    .line 1608
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 1609
    .line 1610
    .line 1611
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1612
    .line 1613
    .line 1614
    return-void

    .line 1615
    :pswitch_d
    const v0, 0x7f0804d7

    .line 1616
    .line 1617
    .line 1618
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 1619
    .line 1620
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 1621
    .line 1622
    .line 1623
    move-result-object v0

    .line 1624
    invoke-virtual {v1, v0}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 1625
    .line 1626
    .line 1627
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1628
    .line 1629
    const-string v1, "get_support"

    .line 1630
    .line 1631
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1632
    .line 1633
    .line 1634
    move-result-object v0

    .line 1635
    if-eqz v0, :cond_17

    .line 1636
    .line 1637
    new-instance v1, Lׅ/bk1;

    .line 1638
    .line 1639
    const/16 v2, 0x8

    .line 1640
    .line 1641
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 1642
    .line 1643
    .line 1644
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1645
    .line 1646
    .line 1647
    :cond_17
    return-void

    .line 1648
    :pswitch_e
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1649
    .line 1650
    const-string v1, "volume_levels"

    .line 1651
    .line 1652
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1653
    .line 1654
    .line 1655
    move-result-object v0

    .line 1656
    check-cast v0, Lcom/auris/audioplayer/preference/NumberListPreference;

    .line 1657
    .line 1658
    invoke-virtual {p0, v0}, Lׅ/yp1;->S(Lcom/auris/audioplayer/preference/NumberListPreference;)V

    .line 1659
    .line 1660
    .line 1661
    new-instance v1, Lׅ/dr1;

    .line 1662
    .line 1663
    const/4 v2, 0x1

    .line 1664
    invoke-direct {v1, p0, v2, v0}, Lׅ/dr1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 1665
    .line 1666
    .line 1667
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1668
    .line 1669
    .line 1670
    const-string v0, "volume_popup"

    .line 1671
    .line 1672
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1673
    .line 1674
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1675
    .line 1676
    .line 1677
    move-result-object v0

    .line 1678
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1679
    .line 1680
    const/16 v2, 0x15

    .line 1681
    .line 1682
    if-ne v1, v2, :cond_18

    .line 1683
    .line 1684
    sget-object v1, Lׅ/b40;->e:Lׅ/av1;

    .line 1685
    .line 1686
    iget v1, v1, Lׅ/qg0;->А:I

    .line 1687
    .line 1688
    if-lez v1, :cond_18

    .line 1689
    .line 1690
    check-cast v0, Landroid/preference/TwoStatePreference;

    .line 1691
    .line 1692
    const/4 v1, 0x1

    .line 1693
    invoke-virtual {v0, v1}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 1694
    .line 1695
    .line 1696
    :cond_18
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1697
    .line 1698
    const-string v1, "reset_eq_presets"

    .line 1699
    .line 1700
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1701
    .line 1702
    .line 1703
    move-result-object v0

    .line 1704
    new-instance v1, Lׅ/xr1;

    .line 1705
    .line 1706
    const/4 v2, 0x0

    .line 1707
    invoke-direct {v1, p0, v2}, Lׅ/xr1;-><init>(Lׅ/yp1;I)V

    .line 1708
    .line 1709
    .line 1710
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1711
    .line 1712
    .line 1713
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1714
    .line 1715
    const-string v1, "reset_reverb_presets"

    .line 1716
    .line 1717
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1718
    .line 1719
    .line 1720
    move-result-object v0

    .line 1721
    new-instance v1, Lׅ/xr1;

    .line 1722
    .line 1723
    const/4 v2, 0x1

    .line 1724
    invoke-direct {v1, p0, v2}, Lׅ/xr1;-><init>(Lׅ/yp1;I)V

    .line 1725
    .line 1726
    .line 1727
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1728
    .line 1729
    .line 1730
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1731
    .line 1732
    const-string v1, "allow_platform_fx"

    .line 1733
    .line 1734
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1735
    .line 1736
    .line 1737
    move-result-object v0

    .line 1738
    new-instance v1, Lׅ/ei;

    .line 1739
    .line 1740
    const/4 v2, 0x5

    .line 1741
    invoke-direct {v1, v2, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 1742
    .line 1743
    .line 1744
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1745
    .line 1746
    .line 1747
    new-instance v0, Lׅ/ip1;

    .line 1748
    .line 1749
    const/4 v1, 0x3

    .line 1750
    invoke-direct {v0, v1, p0}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 1751
    .line 1752
    .line 1753
    const-string v1, "mod_gain_mb"

    .line 1754
    .line 1755
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1756
    .line 1757
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1758
    .line 1759
    .line 1760
    move-result-object v1

    .line 1761
    check-cast v1, Lcom/auris/audioplayer/preference/RoundKnobPreference;

    .line 1762
    .line 1763
    if-eqz v1, :cond_19

    .line 1764
    .line 1765
    invoke-virtual {v1, v0}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/tk1;)V

    .line 1766
    .line 1767
    .line 1768
    :cond_19
    const-string v1, "mod_separation"

    .line 1769
    .line 1770
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1771
    .line 1772
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1773
    .line 1774
    .line 1775
    move-result-object v1

    .line 1776
    check-cast v1, Lcom/auris/audioplayer/preference/RoundKnobPreference;

    .line 1777
    .line 1778
    if-eqz v1, :cond_1a

    .line 1779
    .line 1780
    invoke-virtual {v1, v0}, Lcom/auris/audioplayer/preference/RoundKnobPreference;->setOnProgressChangedListener(Lׅ/tk1;)V

    .line 1781
    .line 1782
    .line 1783
    :cond_1a
    const-string v0, "restore_defaults"

    .line 1784
    .line 1785
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1786
    .line 1787
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1788
    .line 1789
    .line 1790
    move-result-object v0

    .line 1791
    new-instance v1, Lׅ/xr1;

    .line 1792
    .line 1793
    const/4 v2, 0x2

    .line 1794
    invoke-direct {v1, p0, v2}, Lׅ/xr1;-><init>(Lׅ/yp1;I)V

    .line 1795
    .line 1796
    .line 1797
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1798
    .line 1799
    .line 1800
    return-void

    .line 1801
    :pswitch_f
    const-string v0, "_number_of_bands_msg"

    .line 1802
    .line 1803
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1804
    .line 1805
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1806
    .line 1807
    .line 1808
    move-result-object v0

    .line 1809
    if-eqz v0, :cond_1b

    .line 1810
    .line 1811
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1812
    .line 1813
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 1814
    .line 1815
    .line 1816
    :cond_1b
    const-string v0, "equ_bands_num"

    .line 1817
    .line 1818
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1819
    .line 1820
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1821
    .line 1822
    .line 1823
    move-result-object v0

    .line 1824
    new-instance v1, Lׅ/sr1;

    .line 1825
    .line 1826
    const/4 v2, 0x0

    .line 1827
    invoke-direct {v1, p0, v2}, Lׅ/sr1;-><init>(Lׅ/yp1;I)V

    .line 1828
    .line 1829
    .line 1830
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1831
    .line 1832
    .line 1833
    const-string v0, "equ_custom_bands"

    .line 1834
    .line 1835
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1836
    .line 1837
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1838
    .line 1839
    .line 1840
    move-result-object v0

    .line 1841
    iget-object v1, p0, Lׅ/js1;->e:Lׅ/as1;

    .line 1842
    .line 1843
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1844
    .line 1845
    .line 1846
    new-instance v0, Lׅ/sr1;

    .line 1847
    .line 1848
    const/4 v1, 0x1

    .line 1849
    invoke-direct {v0, p0, v1}, Lׅ/sr1;-><init>(Lׅ/yp1;I)V

    .line 1850
    .line 1851
    .line 1852
    const-string v1, "equ_custom_bands_num"

    .line 1853
    .line 1854
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1855
    .line 1856
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1857
    .line 1858
    .line 1859
    move-result-object v1

    .line 1860
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1861
    .line 1862
    .line 1863
    const-string v1, "equ_custom_bands_first_fr"

    .line 1864
    .line 1865
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1866
    .line 1867
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1868
    .line 1869
    .line 1870
    move-result-object v1

    .line 1871
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1872
    .line 1873
    .line 1874
    const-string v1, "equ_custom_bands_last_fr"

    .line 1875
    .line 1876
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1877
    .line 1878
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1879
    .line 1880
    .line 1881
    move-result-object v1

    .line 1882
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1883
    .line 1884
    .line 1885
    const-string v0, "restore_defaults"

    .line 1886
    .line 1887
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1888
    .line 1889
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1890
    .line 1891
    .line 1892
    move-result-object v0

    .line 1893
    new-instance v1, Lׅ/bk1;

    .line 1894
    .line 1895
    const/4 v2, 0x6

    .line 1896
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 1897
    .line 1898
    .line 1899
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1900
    .line 1901
    .line 1902
    return-void

    .line 1903
    :pswitch_10
    const-string v0, "use_stream3_player"

    .line 1904
    .line 1905
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1906
    .line 1907
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1908
    .line 1909
    .line 1910
    move-result-object v0

    .line 1911
    iget-object v1, p0, Lׅ/js1;->e:Lׅ/as1;

    .line 1912
    .line 1913
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1914
    .line 1915
    .line 1916
    const-string v0, "usb_activity"

    .line 1917
    .line 1918
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1919
    .line 1920
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1921
    .line 1922
    .line 1923
    move-result-object v0

    .line 1924
    check-cast v0, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;

    .line 1925
    .line 1926
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 1927
    .line 1928
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 1929
    .line 1930
    .line 1931
    move-result-object v2

    .line 1932
    new-instance v3, Landroid/content/ComponentName;

    .line 1933
    .line 1934
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 1935
    .line 1936
    .line 1937
    move-result-object v1

    .line 1938
    const-string v4, "com.auris.audioplayer.USBMainActivity"

    .line 1939
    .line 1940
    invoke-direct {v3, v1, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1941
    .line 1942
    .line 1943
    invoke-virtual {v2, v3}, Landroid/content/pm/PackageManager;->getComponentEnabledSetting(Landroid/content/ComponentName;)I

    .line 1944
    .line 1945
    .line 1946
    move-result v1

    .line 1947
    const/4 v2, 0x1

    .line 1948
    if-ne v1, v2, :cond_1c

    .line 1949
    .line 1950
    goto :goto_a

    .line 1951
    :cond_1c
    const/4 v2, 0x0

    .line 1952
    :goto_a
    invoke-virtual {v0, v2}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 1953
    .line 1954
    .line 1955
    new-instance v1, Lׅ/ei;

    .line 1956
    .line 1957
    const/4 v2, 0x4

    .line 1958
    invoke-direct {v1, v2, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 1959
    .line 1960
    .line 1961
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1962
    .line 1963
    .line 1964
    const-string v0, "restore_defaults"

    .line 1965
    .line 1966
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1967
    .line 1968
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v0

    .line 1972
    new-instance v1, Lׅ/bk1;

    .line 1973
    .line 1974
    const/4 v2, 0x5

    .line 1975
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 1976
    .line 1977
    .line 1978
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 1979
    .line 1980
    .line 1981
    return-void

    .line 1982
    :pswitch_11
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 1983
    .line 1984
    const-string v1, "af_short"

    .line 1985
    .line 1986
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 1987
    .line 1988
    .line 1989
    move-result-object v0

    .line 1990
    new-instance v1, Lׅ/ei;

    .line 1991
    .line 1992
    const/4 v2, 0x3

    .line 1993
    invoke-direct {v1, v2, p0}, Lׅ/ei;-><init>(ILjava/lang/Object;)V

    .line 1994
    .line 1995
    .line 1996
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 1997
    .line 1998
    .line 1999
    sget-object v0, Lׅ/b40;->h0:Lׅ/xu1;

    .line 2000
    .line 2001
    iget-boolean v0, v0, Lׅ/ih;->А:Z

    .line 2002
    .line 2003
    if-eqz v0, :cond_1d

    .line 2004
    .line 2005
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 2006
    .line 2007
    const-string v1, "pause_in_call"

    .line 2008
    .line 2009
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 2010
    .line 2011
    .line 2012
    move-result-object v0

    .line 2013
    move-object v1, v0

    .line 2014
    check-cast v1, Landroid/preference/TwoStatePreference;

    .line 2015
    .line 2016
    const/4 v2, 0x1

    .line 2017
    invoke-virtual {v1, v2}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 2018
    .line 2019
    .line 2020
    const/4 v1, 0x0

    .line 2021
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 2022
    .line 2023
    .line 2024
    :cond_1d
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 2025
    .line 2026
    const-string v1, "restore_defaults"

    .line 2027
    .line 2028
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 2029
    .line 2030
    .line 2031
    move-result-object v0

    .line 2032
    new-instance v1, Lׅ/bk1;

    .line 2033
    .line 2034
    const/4 v2, 0x4

    .line 2035
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 2036
    .line 2037
    .line 2038
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 2039
    .line 2040
    .line 2041
    :pswitch_12
    return-void

    .line 2042
    :pswitch_13
    const v0, 0x7f0803da

    .line 2043
    .line 2044
    .line 2045
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 2046
    .line 2047
    invoke-virtual {v1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 2048
    .line 2049
    .line 2050
    move-result-object v0

    .line 2051
    invoke-virtual {v1, v0}, Landroid/app/Activity;->setTitle(Ljava/lang/CharSequence;)V

    .line 2052
    .line 2053
    .line 2054
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 2055
    .line 2056
    const-string v1, "get_support"

    .line 2057
    .line 2058
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 2059
    .line 2060
    .line 2061
    move-result-object v0

    .line 2062
    new-instance v1, Lׅ/bk1;

    .line 2063
    .line 2064
    const/4 v2, 0x2

    .line 2065
    invoke-direct {v1, v2, p0}, Lׅ/bk1;-><init>(ILjava/lang/Object;)V

    .line 2066
    .line 2067
    .line 2068
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 2069
    .line 2070
    .line 2071
    return-void

    .line 2072
    nop

    .line 2073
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
    iget v0, p0, Lׅ/yp1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/js1;->Х()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    iget-object v0, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 11
    .line 12
    const-class v1, Lcom/auris/app/base/BaseApplication;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/auris/utils/AUtils;->c(Landroid/app/Activity;Ljava/lang/Class;)Landroid/app/Application;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/auris/app/base/BaseApplication;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {v0, v1}, Lcom/auris/app/base/BaseApplication;->P(Z)V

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

.method public с()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/yp1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/js1;->с()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-super {p0}, Lׅ/js1;->с()V

    .line 11
    .line 12
    .line 13
    sget-object v0, Lׅ/pv1;->B:Lׅ/pv1;

    .line 14
    .line 15
    sget v1, Lׅ/la1;->ActivityTheme_Black:I

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {v1, v2}, Lcom/auris/audioplayer/plugin/SkinInfo;->Х(ILjava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lׅ/zt;->А(Ljava/lang/String;)Lׅ/o30;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lׅ/o30;->Н()V

    .line 27
    .line 28
    .line 29
    sget v1, Lׅ/la1;->ActivityTheme_White:I

    .line 30
    .line 31
    invoke-static {v1, v2}, Lcom/auris/audioplayer/plugin/SkinInfo;->Х(ILjava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lׅ/zt;->А(Ljava/lang/String;)Lׅ/o30;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lׅ/o30;->Н()V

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

.method public х()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/yp1;->j:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lׅ/js1;->х()V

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
