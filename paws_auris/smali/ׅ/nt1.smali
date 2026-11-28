.class public final Lׅ/nt1;
.super Lׅ/js1;
.source "_"


# instance fields
.field public j:Ljava/lang/ref/WeakReference;

.field public final k:Lׅ/lt1;

.field public final l:Lׅ/q0;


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
    new-instance p1, Lׅ/lt1;

    .line 8
    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-direct {p1, p0, p2}, Lׅ/lt1;-><init>(Lׅ/nt1;I)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lׅ/nt1;->k:Lׅ/lt1;

    .line 14
    .line 15
    new-instance p1, Lׅ/q0;

    .line 16
    .line 17
    const/16 p2, 0x14

    .line 18
    .line 19
    invoke-direct {p1, p2, p0}, Lׅ/q0;-><init>(ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lׅ/nt1;->l:Lׅ/q0;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic F(Lׅ/nt1;Landroid/content/DialogInterface;)V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 8
    .line 9
    const-string v1, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceActivity;->checkSelfPermission(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p1, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 18
    .line 19
    filled-new-array {v1}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p1, p0}, Lcom/auris/widget/app/PseudoAlertDialog;->requestPermissions([Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p0}, Lׅ/nt1;->I()V

    .line 28
    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final G()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, ".load_ffmpeg_so_pref"

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->delete()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    const-string v1, "SettingsHelperMisc"

    .line 20
    .line 21
    const-string v2, ""

    .line 22
    .line 23
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final I()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/nt1;->j:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/auris/widget/app/PseudoAlertDialog;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v2, 0x17

    .line 19
    .line 20
    if-lt v1, v2, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Lׅ/js1;->x:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 23
    .line 24
    const-string v2, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceActivity;->checkSelfPermission(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    :goto_1
    return-void

    .line 33
    :cond_2
    const v1, 0x7f0809cd

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/auris/widget/app/PseudoAlertDialog;->toProgress(I)Lcom/auris/widget/PseudoAlertDialogAPI;

    .line 37
    .line 38
    .line 39
    new-instance v1, Ljava/lang/Thread;

    .line 40
    .line 41
    new-instance v2, Lׅ/us1;

    .line 42
    .line 43
    const/4 v3, 0x4

    .line 44
    invoke-direct {v2, p0, v3, v0}, Lׅ/us1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final J()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 9
    .line 10
    const-string v1, "long_volume_controls"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 17
    .line 18
    const-string v2, "android.permission.SET_VOLUME_KEY_LONG_PRESS_LISTENER"

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/preference/PreferenceActivity;->checkSelfPermission(Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    const v1, 0x7f080477

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setSummary(I)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const v1, 0x7f0803fe

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setSummary(I)V

    .line 41
    .line 42
    .line 43
    move-object v1, v0

    .line 44
    check-cast v1, Landroid/preference/SwitchPreference;

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-virtual {v1, v2}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 51
    .line 52
    .line 53
    :goto_0
    new-instance v1, Lׅ/it1;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct {v1, p0, v2}, Lׅ/it1;-><init>(Lׅ/nt1;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final O()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/nt1;->l:Lׅ/q0;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-super {p0}, Lׅ/js1;->O()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final o()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/nt1;->l:Lׅ/q0;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-super {p0}, Lׅ/js1;->o()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final t()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 2
    .line 3
    const-string v1, "mb_a_grid"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lׅ/nt1;->k:Lׅ/lt1;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 15
    .line 16
    const-string v2, "mb_a_aa_cats"

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 26
    .line 27
    const-string v2, "mb_a_aa_tracks"

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 34
    .line 35
    .line 36
    new-instance v0, Lׅ/lt1;

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-direct {v0, p0, v1}, Lׅ/lt1;-><init>(Lׅ/nt1;I)V

    .line 40
    .line 41
    .line 42
    const-string v1, "stream_timeout_ms"

    .line 43
    .line 44
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, Lׅ/mt1;

    .line 51
    .line 52
    invoke-direct {v2, p0, v0}, Lׅ/mt1;-><init>(Lׅ/nt1;Lׅ/lt1;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 56
    .line 57
    .line 58
    const-string v1, "stream_buffer_bytes"

    .line 59
    .line 60
    iget-object v2, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 61
    .line 62
    invoke-virtual {v2, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 67
    .line 68
    .line 69
    const-string v1, "user_agent"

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
    invoke-virtual {v1, v0}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 81
    .line 82
    const-string v1, "send_mediasession_q"

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    new-instance v1, Lׅ/lt1;

    .line 89
    .line 90
    const/4 v2, 0x2

    .line 91
    invoke-direct {v1, p0, v2}, Lׅ/lt1;-><init>(Lׅ/nt1;I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 95
    .line 96
    .line 97
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 98
    .line 99
    const/16 v1, 0x1a

    .line 100
    .line 101
    const/4 v2, 0x0

    .line 102
    iget-object v3, p0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 103
    .line 104
    if-ge v0, v1, :cond_0

    .line 105
    .line 106
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 107
    .line 108
    const-string v4, "volume_keys_long_press_cat"

    .line 109
    .line 110
    invoke-virtual {v1, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    if-eqz v1, :cond_1

    .line 115
    .line 116
    iget-object v4, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 117
    .line 118
    invoke-virtual {v4, v1}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_0
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 123
    .line 124
    const-string v4, "volume_keys_long_press_hint"

    .line 125
    .line 126
    invoke-virtual {v1, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    new-instance v4, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 133
    .line 134
    .line 135
    const v5, 0x7f0807a1

    .line 136
    .line 137
    .line 138
    invoke-virtual {v3, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v5, "<br><br><tt><small>adb shell pm grant "

    .line 146
    .line 147
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string v5, " android.permission.SET_VOLUME_KEY_LONG_PRESS_LISTENER</small></tt>"

    .line 158
    .line 159
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    const/4 v5, 0x0

    .line 167
    invoke-static {v3, v4, v5, v2, v2}, Lׅ/lp1;->H(Landroid/content/Context;Ljava/lang/String;ILׅ/oo0;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setSummary(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    new-instance v4, Lׅ/kt1;

    .line 175
    .line 176
    const/4 v5, 0x2

    .line 177
    invoke-direct {v4, p0, v5}, Lׅ/kt1;-><init>(Lׅ/nt1;I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0}, Lׅ/nt1;->J()V

    .line 184
    .line 185
    .line 186
    :cond_1
    :goto_0
    new-instance v1, Lׅ/it1;

    .line 187
    .line 188
    const/4 v4, 0x1

    .line 189
    invoke-direct {v1, p0, v4}, Lׅ/it1;-><init>(Lׅ/nt1;I)V

    .line 190
    .line 191
    .line 192
    iget-object v4, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 193
    .line 194
    const-string v5, "send_metachanged"

    .line 195
    .line 196
    invoke-virtual {v4, v5}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    invoke-virtual {v4, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 201
    .line 202
    .line 203
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 204
    .line 205
    const-string v4, "shutdown_intent"

    .line 206
    .line 207
    invoke-virtual {v1, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    new-instance v4, Lׅ/as1;

    .line 212
    .line 213
    const/4 v5, 0x1

    .line 214
    invoke-direct {v4, p0, v5}, Lׅ/as1;-><init>(Lׅ/js1;I)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1, v4}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 218
    .line 219
    .line 220
    iget-object v1, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 221
    .line 222
    const-string v4, "tweaks"

    .line 223
    .line 224
    invoke-virtual {v1, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    check-cast v1, Landroid/preference/PreferenceCategory;

    .line 229
    .line 230
    const-string v4, "op_framerate"

    .line 231
    .line 232
    iget-object v5, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 233
    .line 234
    invoke-virtual {v5, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    const/16 v5, 0x1d

    .line 239
    .line 240
    if-ge v0, v5, :cond_2

    .line 241
    .line 242
    invoke-virtual {v1, v4}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 243
    .line 244
    .line 245
    goto :goto_1

    .line 246
    :cond_2
    iget-object v6, p0, Lׅ/js1;->g:Lׅ/as1;

    .line 247
    .line 248
    invoke-virtual {v4, v6}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 249
    .line 250
    .line 251
    :goto_1
    const-string v4, "migrate_data_29"

    .line 252
    .line 253
    iget-object v6, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 254
    .line 255
    invoke-virtual {v6, v4}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    if-eq v0, v5, :cond_3

    .line 260
    .line 261
    invoke-virtual {v1, v4}, Landroid/preference/PreferenceGroup;->removePreference(Landroid/preference/Preference;)Z

    .line 262
    .line 263
    .line 264
    goto :goto_2

    .line 265
    :cond_3
    new-instance v0, Lׅ/kt1;

    .line 266
    .line 267
    const/4 v5, 0x0

    .line 268
    invoke-direct {v0, p0, v5}, Lׅ/kt1;-><init>(Lׅ/nt1;I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v4, v0}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 272
    .line 273
    .line 274
    :goto_2
    const-string v0, "load_user_so"

    .line 275
    .line 276
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    new-instance v4, Ljava/io/File;

    .line 281
    .line 282
    invoke-virtual {v3, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    const-string v5, "libffmpeg_neon.so"

    .line 287
    .line 288
    invoke-direct {v4, v2, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    check-cast v0, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;

    .line 292
    .line 293
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    invoke-virtual {v0, v2}, Lcom/auris/audioplayer/preference/MultilineSwitchPreference;->setSummary2(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    new-instance v2, Ljava/io/File;

    .line 301
    .line 302
    invoke-virtual {v3}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 303
    .line 304
    .line 305
    move-result-object v3

    .line 306
    const-string v4, ".load_ffmpeg_so_pref"

    .line 307
    .line 308
    invoke-direct {v2, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 312
    .line 313
    .line 314
    move-result v3

    .line 315
    invoke-virtual {v0, v3}, Landroid/preference/TwoStatePreference;->setChecked(Z)V

    .line 316
    .line 317
    .line 318
    new-instance v3, Lׅ/dr1;

    .line 319
    .line 320
    const/4 v4, 0x3

    .line 321
    invoke-direct {v3, p0, v4, v2}, Lׅ/dr1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v0, v3}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 325
    .line 326
    .line 327
    const-string v0, "use_wakelock"

    .line 328
    .line 329
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    new-instance v2, Lׅ/it1;

    .line 334
    .line 335
    const/4 v3, 0x2

    .line 336
    invoke-direct {v2, p0, v3}, Lׅ/it1;-><init>(Lׅ/nt1;I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, v2}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 340
    .line 341
    .line 342
    const-string v0, "override_region"

    .line 343
    .line 344
    invoke-virtual {v1, v0}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    if-eqz v0, :cond_4

    .line 349
    .line 350
    new-instance v1, Lׅ/it1;

    .line 351
    .line 352
    const/4 v2, 0x3

    .line 353
    invoke-direct {v1, p0, v2}, Lׅ/it1;-><init>(Lׅ/nt1;I)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceChangeListener(Landroid/preference/Preference$OnPreferenceChangeListener;)V

    .line 357
    .line 358
    .line 359
    :cond_4
    iget-object v0, p0, Lׅ/js1;->y:Landroid/preference/PreferenceScreen;

    .line 360
    .line 361
    const-string v1, "restore_defaults"

    .line 362
    .line 363
    invoke-virtual {v0, v1}, Landroid/preference/PreferenceGroup;->findPreference(Ljava/lang/CharSequence;)Landroid/preference/Preference;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    new-instance v1, Lׅ/kt1;

    .line 368
    .line 369
    const/4 v2, 0x1

    .line 370
    invoke-direct {v1, p0, v2}, Lׅ/kt1;-><init>(Lׅ/nt1;I)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, v1}, Landroid/preference/Preference;->setOnPreferenceClickListener(Landroid/preference/Preference$OnPreferenceClickListener;)V

    .line 374
    .line 375
    .line 376
    return-void
.end method

.method public final С()V
    .locals 4

    .line 1
    invoke-super {p0}, Lׅ/js1;->С()V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x1a

    .line 7
    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/nt1;->l:Lׅ/q0;

    .line 11
    .line 12
    const-wide/16 v1, 0x3e8

    .line 13
    .line 14
    iget-object v3, p0, Lׅ/js1;->B:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v3, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
